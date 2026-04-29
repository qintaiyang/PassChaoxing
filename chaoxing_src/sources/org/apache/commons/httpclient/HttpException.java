package org.apache.commons.httpclient;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpException extends IOException {
    static /* synthetic */ Class class$java$lang$Throwable;
    private final Throwable cause;
    private String reason;
    private int reasonCode;

    public HttpException() {
        this.reasonCode = 200;
        this.cause = null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() throws NoSuchMethodException, SecurityException {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public String getReason() {
        return this.reason;
    }

    public int getReasonCode() {
        return this.reasonCode;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) throws NoSuchMethodException, SecurityException {
        try {
            getClass().getMethod("getStackTrace", null);
            super.printStackTrace(printStream);
        } catch (Exception unused) {
            super.printStackTrace(printStream);
            if (this.cause != null) {
                printStream.print("Caused by: ");
                this.cause.printStackTrace(printStream);
            }
        }
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setReasonCode(int i11) {
        this.reasonCode = i11;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public HttpException(String str) {
        super(str);
        this.reasonCode = 200;
        this.cause = null;
    }

    public HttpException(String str, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(str);
        this.reasonCode = 200;
        this.cause = th2;
        try {
            Class<?> clsClass$ = class$java$lang$Throwable;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.Throwable");
                class$java$lang$Throwable = clsClass$;
            }
            Class<?>[] clsArr = {clsClass$};
            Class clsClass$2 = class$java$lang$Throwable;
            if (clsClass$2 == null) {
                clsClass$2 = class$("java.lang.Throwable");
                class$java$lang$Throwable = clsClass$2;
            }
            clsClass$2.getMethod("initCause", clsArr).invoke(this, th2);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) throws NoSuchMethodException, SecurityException {
        try {
            getClass().getMethod("getStackTrace", null);
            super.printStackTrace(printWriter);
        } catch (Exception unused) {
            super.printStackTrace(printWriter);
            if (this.cause != null) {
                printWriter.print("Caused by: ");
                this.cause.printStackTrace(printWriter);
            }
        }
    }
}
