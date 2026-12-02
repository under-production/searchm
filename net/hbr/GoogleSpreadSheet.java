/*
 * Decompiled with CFR 0.152.
 */
package net.hbr;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import net.hbr.GoogleSpreadSheet;
import net.hbr.MainClassKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=1, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000e0\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/hbr/GoogleSpreadSheet;", "", "()V", "APPLICATION_NAME", "", "CREDENTIALS_FILE_PATH", "JSON_FACTORY", "Lcom/google/api/client/json/jackson2/JacksonFactory;", "kotlin.jvm.PlatformType", "SCOPES", "", "getGoogleCredentialFromFile", "Lcom/google/api/client/googleapis/auth/oauth2/GoogleCredential;", "getRowDataFromSheet", "", "mercariResearchExcel"})
public final class GoogleSpreadSheet {
    private static final List<String> SCOPES;
    private static final JacksonFactory JSON_FACTORY;
    private static final String APPLICATION_NAME = "Google Sheets API Java Quickstart";
    private static final String CREDENTIALS_FILE_PATH = "/satou-mercari-tools-f03c5e9874a4.json";
    public static final GoogleSpreadSheet INSTANCE;

    @NotNull
    public final List<List<Object>> getRowDataFromSheet() {
        NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
        String spreadsheetId = "1wy26KVPl9gLVQxNUMqjuqyR1nnTRnUvHk2kxSFYL4Uo";
        String range = "sheet1!B2:B5";
        Sheets service = new Sheets.Builder(HTTP_TRANSPORT, JSON_FACTORY, this.getGoogleCredentialFromFile()).setApplicationName(APPLICATION_NAME).build();
        ValueRange response = (ValueRange)service.spreadsheets().values().get(spreadsheetId, range).execute();
        List<List<Object>> values2 = response.getValues();
        if (values2 == null || values2.isEmpty()) {
            MainClassKt.getLogger().error("No data found.");
            boolean bl = false;
            return new ArrayList();
        }
        return values2;
    }

    @Nullable
    public final GoogleCredential getGoogleCredentialFromFile() {
        InputStream inputStream = getGoogleCredentialFromFile.instr.1.INSTANCE.getClass().getResourceAsStream(CREDENTIALS_FILE_PATH);
        if (inputStream == null) {
            throw (Throwable)new FileNotFoundException("Resource not found: " + CREDENTIALS_FILE_PATH);
        }
        InputStream instr2 = inputStream;
        GoogleCredential credential = GoogleCredential.fromStream(instr2).createScoped((Collection<String>)SCOPES);
        credential.refreshToken();
        return credential;
    }

    private GoogleSpreadSheet() {
    }

    static {
        GoogleSpreadSheet googleSpreadSheet;
        INSTANCE = googleSpreadSheet = new GoogleSpreadSheet();
        SCOPES = CollectionsKt.listOf("https://www.googleapis.com/auth/spreadsheets", "https://www.googleapis.com/auth/documents.readonly");
        JSON_FACTORY = JacksonFactory.getDefaultInstance();
        APPLICATION_NAME = APPLICATION_NAME;
        CREDENTIALS_FILE_PATH = CREDENTIALS_FILE_PATH;
    }
}

