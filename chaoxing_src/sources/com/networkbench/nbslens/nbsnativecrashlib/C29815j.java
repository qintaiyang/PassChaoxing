package com.networkbench.nbslens.nbsnativecrashlib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.nbslens.nbsnativecrashlib.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29815j {

    /* renamed from: b */
    private static int f112913b = 50;

    /* renamed from: a */
    private Thread f112914a;

    /* renamed from: a */
    public StringBuilder m120597a() {
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = this.f112914a.getStackTrace();
        int i11 = 0;
        for (int i12 = 0; i12 < stackTrace.length; i12++) {
            if (i11 >= f112913b) {
                sb2.append("... ");
                sb2.append(stackTrace.length - i12);
                sb2.append(" more\n");
                return sb2;
            }
            i11++;
            sb2.append("1##at " + stackTrace[i12] + "\n");
        }
        return sb2;
    }

    public C29815j(Thread thread) {
        if (thread != null) {
            this.f112914a = thread;
            return;
        }
        throw new IllegalArgumentException("error param");
    }
}
