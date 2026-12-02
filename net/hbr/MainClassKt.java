/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javafx.application.Application
 */
package net.hbr;

import java.text.SimpleDateFormat;
import java.util.Date;
import javafx.application.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.hbr.MainClassKt;
import net.hbr.MainPanel;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(mv={1, 1, 15}, bv={1, 0, 3}, k=2, d1={"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0013\u001a\u00020\u0014\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\"\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\"\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u0001X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0003\u00a8\u0006\u0015"}, d2={"SEARCH_CONDITION_FILENAME", "", "getSEARCH_CONDITION_FILENAME", "()Ljava/lang/String;", "logger", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "getLogger", "()Lorg/slf4j/Logger;", "setLogger", "(Lorg/slf4j/Logger;)V", "runUntil", "", "getRunUntil", "()J", "setRunUntil", "(J)V", "runUntilString", "getRunUntilString", "main", "", "mercariResearchExcel"})
public final class MainClassKt {
    @NotNull
    private static final String SEARCH_CONDITION_FILENAME = "search_conditions.xlsx";
    private static Logger logger;
    private static long runUntil;
    @NotNull
    private static final String runUntilString = "2024-01-01 12:00:00";

    @NotNull
    public static final String getSEARCH_CONDITION_FILENAME() {
        return SEARCH_CONDITION_FILENAME;
    }

    public static final Logger getLogger() {
        return logger;
    }

    public static final void setLogger(Logger logger2) {
        logger = logger2;
    }

    public static final long getRunUntil() {
        return runUntil;
    }

    public static final void setRunUntil(long l) {
        runUntil = l;
    }

    @NotNull
    public static final String getRunUntilString() {
        return runUntilString;
    }

    public static final void main() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = sdf.parse(runUntilString);
        Intrinsics.checkExpressionValueIsNotNull(date, "sdf.parse(runUntilString)");
        Date formatDate = date;
        runUntil = formatDate.getTime() / (long)1000;
        try {
            Application.launch(MainPanel.class, (String[])new String[0]);
        }
        catch (Exception e) {
            logger.error("application exception", e);
            int n = 1;
            boolean bl = false;
            System.exit(n);
            throw (Throwable)new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    public static /* synthetic */ void main(String[] stringArray) {
        MainClassKt.main();
    }

    static {
        SEARCH_CONDITION_FILENAME = SEARCH_CONDITION_FILENAME;
        logger = LoggerFactory.getLogger(logger.1.INSTANCE.getClass().getName());
        runUntilString = runUntilString;
    }
}

