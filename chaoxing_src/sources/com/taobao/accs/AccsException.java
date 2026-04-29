package com.taobao.accs;

import java.io.PrintStream;
import java.io.PrintWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AccsException extends Exception {
    private int mErrorCode;

    public AccsException(int i11) {
        this.mErrorCode = i11;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("errorCode = " + this.mErrorCode);
        super.printStackTrace(printStream);
    }

    public AccsException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("errorCode = " + this.mErrorCode);
        super.printStackTrace(printWriter);
    }

    public AccsException(String str, int i11) {
        super(str);
        this.mErrorCode = i11;
    }

    public AccsException(String str, Throwable th2, int i11) {
        super(str, th2);
        this.mErrorCode = i11;
    }

    public AccsException(Throwable th2, int i11) {
        super(th2);
        this.mErrorCode = i11;
    }
}
