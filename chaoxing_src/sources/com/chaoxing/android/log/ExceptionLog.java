package com.chaoxing.android.log;

import androidx.annotation.Nullable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ExceptionLog extends Log {
    public final String stackTrace;

    public ExceptionLog(@Nullable String str) {
        this.stackTrace = str;
    }

    @Nullable
    public static String printStackTrace(@Nullable Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    @Override // com.chaoxing.android.log.Log
    @Nullable
    public String string() {
        return this.stackTrace;
    }

    public ExceptionLog(@Nullable Throwable th2) {
        this.stackTrace = printStackTrace(th2);
    }
}
