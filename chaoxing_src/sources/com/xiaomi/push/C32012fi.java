package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fi */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32012fi extends Exception {

    /* renamed from: a */
    private C32021fr f122737a;

    /* renamed from: a */
    private C32022fs f122738a;

    /* renamed from: a */
    private Throwable f122739a;

    public C32012fi() {
        this.f122737a = null;
        this.f122738a = null;
        this.f122739a = null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    /* renamed from: a */
    public Throwable m129695a() {
        return this.f122739a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f122739a != null) {
            printStream.println("Nested Exception: ");
            this.f122739a.printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb2.append(message);
            sb2.append(": ");
        }
        C32022fs c32022fs = this.f122738a;
        if (c32022fs != null) {
            sb2.append(c32022fs);
        }
        C32021fr c32021fr = this.f122737a;
        if (c32021fr != null) {
            sb2.append(c32021fr);
        }
        if (this.f122739a != null) {
            sb2.append("\n  -- caused by: ");
            sb2.append(this.f122739a);
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        C32021fr c32021fr;
        C32022fs c32022fs;
        String message = super.getMessage();
        if (message == null && (c32022fs = this.f122738a) != null) {
            return c32022fs.toString();
        }
        if (message == null && (c32021fr = this.f122737a) != null) {
            return c32021fr.toString();
        }
        return message;
    }

    public C32012fi(String str) {
        super(str);
        this.f122737a = null;
        this.f122738a = null;
        this.f122739a = null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f122739a != null) {
            printWriter.println("Nested Exception: ");
            this.f122739a.printStackTrace(printWriter);
        }
    }

    public C32012fi(Throwable th2) {
        this.f122737a = null;
        this.f122738a = null;
        this.f122739a = th2;
    }

    public C32012fi(C32021fr c32021fr) {
        this.f122738a = null;
        this.f122739a = null;
        this.f122737a = c32021fr;
    }

    public C32012fi(String str, Throwable th2) {
        super(str);
        this.f122737a = null;
        this.f122738a = null;
        this.f122739a = th2;
    }
}
