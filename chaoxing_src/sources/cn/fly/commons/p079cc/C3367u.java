package cn.fly.commons.p079cc;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: cn.fly.commons.cc.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3367u extends RuntimeException {
    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("" + getMessage());
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("" + getMessage());
    }

    public C3367u(String str, Throwable th2) {
        super(str, th2);
    }
}
