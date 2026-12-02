/*
 * Decompiled with CFR 0.152.
 */
package net.hbr;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.api.client.http.ByteArrayContent;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpBackOffUnsuccessfulResponseHandler;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestFactory;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.UrlEncodedContent;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.util.ExponentialBackOff;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.hbr.MainClassKt;
import net.hbr.MercariAccessTokenResponse;
import net.hbr.MercariTokenResponse;
import org.apache.poi.util.IOUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J0\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lnet/hbr/Mercari;", "", "()V", "API_ENDPOINT", "", "TOKEN_FILE_NAME", "accessToken", "mercariClientVersion", "", "refreshToken", "uuid", "createRefreshToken", "getAccessTokenByRefreshToken", "invoke", "path", "isGet", "", "params", "Ljava/util/HashMap;", "invokeProtobuf", "body", "", "mercariResearchExcel"})
public final class Mercari {
    private static String refreshToken;
    private static String uuid;
    private static String accessToken;
    private static final String TOKEN_FILE_NAME = ".mercari_token";
    private static final String API_ENDPOINT = "https://api.mercari.jp/";
    private static int mercariClientVersion;
    public static final Mercari INSTANCE;

    @Nullable
    public final String invoke(@NotNull String path, boolean isGet, @NotNull HashMap<String, String> params) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(params, "params");
        HttpRequestFactory fac = new NetHttpTransport().createRequestFactory();
        GenericUrl url = new GenericUrl(API_ENDPOINT + path);
        String string = url.toString();
        boolean bl = false;
        System.out.println((Object)string);
        HttpRequest rq = null;
        if (isGet) {
            Map $this$forEach$iv = params;
            boolean $i$f$forEach = false;
            Map map2 = $this$forEach$iv;
            boolean bl2 = false;
            Iterator iterator2 = map2.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry element$iv;
                Map.Entry it = element$iv = iterator2.next();
                boolean bl3 = false;
                url.put((String)it.getKey(), it.getValue());
            }
            HttpRequest httpRequest = fac.buildGetRequest(url);
            Intrinsics.checkExpressionValueIsNotNull(httpRequest, "fac.buildGetRequest(url)");
            rq = httpRequest;
        } else {
            UrlEncodedContent content = new UrlEncodedContent(params);
            HttpRequest httpRequest = fac.buildPostRequest(url, content);
            Intrinsics.checkExpressionValueIsNotNull(httpRequest, "fac.buildPostRequest(url, content)");
            rq = httpRequest;
        }
        HttpHeaders headers = rq.getHeaders();
        headers.setUserAgent("Mercari_r/" + mercariClientVersion + " (iOS 13.4.1; ja-JP; iPhone8,1)");
        headers.set("x-app-version", mercariClientVersion);
        headers.set("x-platform", "ios");
        CharSequence $i$f$forEach = accessToken;
        boolean bl4 = false;
        if ($i$f$forEach.length() > 0) {
            // empty if block
        }
        HttpHeaders httpHeaders = headers;
        Intrinsics.checkExpressionValueIsNotNull(httpHeaders, "headers");
        httpHeaders.setAuthorization(accessToken);
        $i$f$forEach = headers.toString();
        bl4 = false;
        System.out.println($i$f$forEach);
        HttpResponse r = null;
        try {
            HttpResponse httpResponse = rq.execute();
            Intrinsics.checkExpressionValueIsNotNull(httpResponse, "rq.execute()");
            r = httpResponse;
            return r.parseAsString();
        }
        catch (HttpResponseException e) {
            String string2 = e.getStatusMessage();
            boolean bl5 = false;
            System.out.println((Object)string2);
            return e.getContent();
        }
    }

    @Nullable
    public static /* synthetic */ String invoke$default(Mercari mercari, String string, boolean bl, HashMap hashMap, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        if ((n & 4) != 0) {
            boolean bl2 = false;
            hashMap = new HashMap();
        }
        return mercari.invoke(string, bl, hashMap);
    }

    @Nullable
    public final Object invokeProtobuf(@NotNull String path, @NotNull byte[] body) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(body, "body");
        HttpRequestFactory fac = new NetHttpTransport().createRequestFactory();
        GenericUrl url = new GenericUrl(API_ENDPOINT + path);
        String string = url.toString();
        boolean bl = false;
        System.out.println((Object)string);
        HttpRequest rq = null;
        ByteArrayContent content = new ByteArrayContent("application/protobuf", body);
        HttpRequest httpRequest = fac.buildPostRequest(url, content);
        Intrinsics.checkExpressionValueIsNotNull(httpRequest, "fac.buildPostRequest(url, content)");
        rq = httpRequest;
        rq.setUnsuccessfulResponseHandler(new HttpBackOffUnsuccessfulResponseHandler(new ExponentialBackOff()));
        HttpHeaders headers = rq.getHeaders();
        headers.setUserAgent("Mercari_r/" + mercariClientVersion + " (iOS 13.4.1; ja-JP; iPhone8,1)");
        headers.set("x-app-version", mercariClientVersion);
        headers.set("x-platform", "ios");
        CharSequence charSequence = accessToken;
        boolean bl2 = false;
        if (charSequence.length() > 0) {
            // empty if block
        }
        HttpHeaders httpHeaders = headers;
        Intrinsics.checkExpressionValueIsNotNull(httpHeaders, "headers");
        httpHeaders.setAuthorization(accessToken);
        charSequence = headers.toString();
        bl2 = false;
        System.out.println(charSequence);
        HttpResponse r = null;
        try {
            HttpResponse httpResponse = rq.execute();
            Intrinsics.checkExpressionValueIsNotNull(httpResponse, "rq.execute()");
            r = httpResponse;
            return r;
        }
        catch (HttpResponseException e) {
            String string2 = e.getStatusMessage();
            boolean bl3 = false;
            System.out.println((Object)string2);
            return e.getContent();
        }
    }

    private final String createRefreshToken() {
        String r = this.invoke("auth/refresh_token", false, MapsKt.hashMapOf(TuplesKt.to("uuid", uuid)));
        MercariTokenResponse obj = new ObjectMapper().readValue(r, MercariTokenResponse.class);
        refreshToken = String.valueOf(obj.getData().get("refresh_token"));
        return refreshToken;
    }

    private final String getAccessTokenByRefreshToken() {
        String r = this.invoke("auth/access_token", false, MapsKt.hashMapOf(TuplesKt.to("uuid", uuid), TuplesKt.to("refresh_token", refreshToken)));
        MercariAccessTokenResponse obj = new ObjectMapper().readValue(r, MercariAccessTokenResponse.class);
        accessToken = String.valueOf(obj.getData().get("access_token"));
        return accessToken;
    }

    private Mercari() {
    }

    static {
        Mercari mercari;
        INSTANCE = mercari = new Mercari();
        refreshToken = "";
        uuid = "";
        accessToken = "";
        TOKEN_FILE_NAME = TOKEN_FILE_NAME;
        mercariClientVersion = 223006;
        File f = new File(TOKEN_FILE_NAME);
        if (f.exists()) {
            MainClassKt.getLogger().debug("file read.");
            byte[] byArray = IOUtils.toByteArray(new FileInputStream(TOKEN_FILE_NAME));
            Intrinsics.checkExpressionValueIsNotNull(byArray, "IOUtils.toByteArray(File\u2026Stream(\".mercari_token\"))");
            byte[] byArray2 = byArray;
            boolean bl = false;
            String buf = new String(byArray2, Charsets.UTF_8);
            MainClassKt.getLogger().debug("content {}", (Object)buf);
            List b = StringsKt.split$default((CharSequence)buf, new String[]{","}, false, 0, 6, null);
            uuid = (String)b.get(0);
            refreshToken = (String)b.get(1);
        } else {
            MainClassKt.getLogger().debug("token file not found. create token");
            String string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
            uuid = string;
            mercari.createRefreshToken();
            MainClassKt.getLogger().info("mercari token init. uuid : {}, refresh_token : {}", (Object)uuid, (Object)refreshToken);
            FileWriter fw = new FileWriter(f);
            fw.write(uuid + ',' + refreshToken);
            fw.flush();
            fw.close();
        }
        MainClassKt.getLogger().debug("access token : {}", (Object)mercari.getAccessTokenByRefreshToken());
    }
}

