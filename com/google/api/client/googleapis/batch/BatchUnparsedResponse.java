/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.batch;

import com.google.api.client.googleapis.batch.BatchCallback;
import com.google.api.client.googleapis.batch.BatchRequest;
import com.google.api.client.http.BackOffPolicy;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpStatusCodes;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.ByteStreams;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
final class BatchUnparsedResponse {
    private final String boundary;
    private final List<BatchRequest.RequestInfo<?, ?>> requestInfos;
    private final InputStream inputStream;
    boolean hasNext = true;
    List<BatchRequest.RequestInfo<?, ?>> unsuccessfulRequestInfos = new ArrayList();
    boolean backOffRequired;
    private int contentId = 0;
    private final boolean retryAllowed;

    BatchUnparsedResponse(InputStream inputStream, String boundary, List<BatchRequest.RequestInfo<?, ?>> requestInfos, boolean retryAllowed) throws IOException {
        this.boundary = boundary;
        this.requestInfos = requestInfos;
        this.retryAllowed = retryAllowed;
        this.inputStream = inputStream;
        this.checkForFinalBoundary(this.readLine());
    }

    void parseNextResponse() throws IOException {
        InputStream body;
        String line;
        ++this.contentId;
        while ((line = this.readLine()) != null && !line.equals("")) {
        }
        String statusLine = this.readLine();
        String[] statusParts = statusLine.split(" ");
        int statusCode = Integer.parseInt(statusParts[1]);
        ArrayList<String> headerNames = new ArrayList<String>();
        ArrayList<String> headerValues = new ArrayList<String>();
        long contentLength = -1L;
        while ((line = this.readLine()) != null && !line.equals("")) {
            String[] headerParts = line.split(": ", 2);
            String headerName = headerParts[0];
            String headerValue = headerParts[1];
            headerNames.add(headerName);
            headerValues.add(headerValue);
            if (!"Content-Length".equalsIgnoreCase(headerName.trim())) continue;
            contentLength = Long.parseLong(headerValue);
        }
        if (contentLength == -1L) {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            while ((line = this.readRawLine()) != null && !line.startsWith(this.boundary)) {
                buffer.write(line.getBytes("ISO-8859-1"));
            }
            body = BatchUnparsedResponse.trimCrlf(buffer.toByteArray());
            line = BatchUnparsedResponse.trimCrlf(line);
        } else {
            body = new FilterInputStream(ByteStreams.limit(this.inputStream, contentLength)){

                public void close() {
                }
            };
        }
        HttpResponse response = this.getFakeResponse(statusCode, body, headerNames, headerValues);
        this.parseAndCallback(this.requestInfos.get(this.contentId - 1), statusCode, response);
        while (body.skip(contentLength) > 0L || body.read() != -1) {
        }
        if (contentLength != -1L) {
            line = this.readLine();
        }
        while (line != null && line.length() == 0) {
            line = this.readLine();
        }
        this.checkForFinalBoundary(line);
    }

    private <T, E> void parseAndCallback(BatchRequest.RequestInfo<T, E> requestInfo, int statusCode, HttpResponse response) throws IOException {
        BatchCallback callback = requestInfo.callback;
        HttpHeaders responseHeaders = response.getHeaders();
        HttpUnsuccessfulResponseHandler unsuccessfulResponseHandler = requestInfo.request.getUnsuccessfulResponseHandler();
        BackOffPolicy backOffPolicy = requestInfo.request.getBackOffPolicy();
        this.backOffRequired = false;
        if (HttpStatusCodes.isSuccess(statusCode)) {
            if (callback == null) {
                return;
            }
            Object parsed = this.getParsedDataClass(requestInfo.dataClass, response, requestInfo);
            callback.onSuccess(parsed, responseHeaders);
        } else {
            HttpContent content = requestInfo.request.getContent();
            boolean retrySupported = this.retryAllowed && (content == null || content.retrySupported());
            boolean errorHandled = false;
            boolean redirectRequest = false;
            if (unsuccessfulResponseHandler != null) {
                errorHandled = unsuccessfulResponseHandler.handleResponse(requestInfo.request, response, retrySupported);
            }
            if (!errorHandled) {
                if (requestInfo.request.handleRedirect(response.getStatusCode(), response.getHeaders())) {
                    redirectRequest = true;
                } else if (retrySupported && backOffPolicy != null && backOffPolicy.isBackOffRequired(response.getStatusCode())) {
                    this.backOffRequired = true;
                }
            }
            if (retrySupported && (errorHandled || this.backOffRequired || redirectRequest)) {
                this.unsuccessfulRequestInfos.add(requestInfo);
            } else {
                if (callback == null) {
                    return;
                }
                Object parsed = this.getParsedDataClass(requestInfo.errorClass, response, requestInfo);
                callback.onFailure(parsed, responseHeaders);
            }
        }
    }

    private <A, T, E> A getParsedDataClass(Class<A> dataClass, HttpResponse response, BatchRequest.RequestInfo<T, E> requestInfo) throws IOException {
        if (dataClass == Void.class) {
            return null;
        }
        return requestInfo.request.getParser().parseAndClose(response.getContent(), response.getContentCharset(), dataClass);
    }

    private HttpResponse getFakeResponse(int statusCode, InputStream partContent, List<String> headerNames, List<String> headerValues) throws IOException {
        HttpRequest request = new FakeResponseHttpTransport(statusCode, partContent, headerNames, headerValues).createRequestFactory().buildPostRequest(new GenericUrl("http://google.com/"), null);
        request.setLoggingEnabled(false);
        request.setThrowExceptionOnExecuteError(false);
        return request.execute();
    }

    private String readRawLine() throws IOException {
        int b = this.inputStream.read();
        if (b == -1) {
            return null;
        }
        StringBuilder buffer = new StringBuilder();
        while (b != -1) {
            buffer.append((char)b);
            if (b == 10) break;
            b = this.inputStream.read();
        }
        return buffer.toString();
    }

    private String readLine() throws IOException {
        return BatchUnparsedResponse.trimCrlf(this.readRawLine());
    }

    private static String trimCrlf(String input) {
        if (input.endsWith("\r\n")) {
            return input.substring(0, input.length() - 2);
        }
        if (input.endsWith("\n")) {
            return input.substring(0, input.length() - 1);
        }
        return input;
    }

    private static InputStream trimCrlf(byte[] bytes) {
        int length = bytes.length;
        if (length > 0 && bytes[length - 1] == 10) {
            --length;
        }
        if (length > 0 && bytes[length - 1] == 13) {
            --length;
        }
        return new ByteArrayInputStream(bytes, 0, length);
    }

    private void checkForFinalBoundary(String boundaryLine) throws IOException {
        if (boundaryLine.equals(String.valueOf(this.boundary).concat("--"))) {
            this.hasNext = false;
            this.inputStream.close();
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    private static class FakeLowLevelHttpResponse
    extends LowLevelHttpResponse {
        private InputStream partContent;
        private int statusCode;
        private List<String> headerNames = new ArrayList<String>();
        private List<String> headerValues = new ArrayList<String>();

        FakeLowLevelHttpResponse(InputStream partContent, int statusCode, List<String> headerNames, List<String> headerValues) {
            this.partContent = partContent;
            this.statusCode = statusCode;
            this.headerNames = headerNames;
            this.headerValues = headerValues;
        }

        @Override
        public InputStream getContent() {
            return this.partContent;
        }

        @Override
        public int getStatusCode() {
            return this.statusCode;
        }

        @Override
        public String getContentEncoding() {
            return null;
        }

        @Override
        public long getContentLength() {
            return 0L;
        }

        @Override
        public String getContentType() {
            return null;
        }

        @Override
        public String getStatusLine() {
            return null;
        }

        @Override
        public String getReasonPhrase() {
            return null;
        }

        @Override
        public int getHeaderCount() {
            return this.headerNames.size();
        }

        @Override
        public String getHeaderName(int index) {
            return this.headerNames.get(index);
        }

        @Override
        public String getHeaderValue(int index) {
            return this.headerValues.get(index);
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    private static class FakeLowLevelHttpRequest
    extends LowLevelHttpRequest {
        private InputStream partContent;
        private int statusCode;
        private List<String> headerNames;
        private List<String> headerValues;

        FakeLowLevelHttpRequest(InputStream partContent, int statusCode, List<String> headerNames, List<String> headerValues) {
            this.partContent = partContent;
            this.statusCode = statusCode;
            this.headerNames = headerNames;
            this.headerValues = headerValues;
        }

        @Override
        public void addHeader(String name, String value) {
        }

        @Override
        public LowLevelHttpResponse execute() {
            FakeLowLevelHttpResponse response = new FakeLowLevelHttpResponse(this.partContent, this.statusCode, this.headerNames, this.headerValues);
            return response;
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    private static class FakeResponseHttpTransport
    extends HttpTransport {
        private int statusCode;
        private InputStream partContent;
        private List<String> headerNames;
        private List<String> headerValues;

        FakeResponseHttpTransport(int statusCode, InputStream partContent, List<String> headerNames, List<String> headerValues) {
            this.statusCode = statusCode;
            this.partContent = partContent;
            this.headerNames = headerNames;
            this.headerValues = headerValues;
        }

        @Override
        protected LowLevelHttpRequest buildRequest(String method, String url) {
            return new FakeLowLevelHttpRequest(this.partContent, this.statusCode, this.headerNames, this.headerValues);
        }
    }
}

