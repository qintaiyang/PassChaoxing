package cn.fly.commons.p046cc;

import java.io.PrintStream;
import java.io.PrintWriter;

/* renamed from: cn.fly.commons.cc.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2851u extends RuntimeException {
    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStream.println("" + getMessage());
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printWriter.println("" + getMessage());
    }

    public C2851u(String str, Throwable th) {
        super(str, th);
    }
}
