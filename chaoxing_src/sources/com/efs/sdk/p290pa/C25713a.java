package com.efs.sdk.p290pa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.pa.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25713a implements PAANRListener {

    /* renamed from: a */
    private PAFactory f98375a;

    /* renamed from: b */
    private PATraceListener f98376b;

    @Override // com.efs.sdk.p290pa.PAANRListener
    public final void anrStack(String str) {
        if (str == null || str.length() <= 200) {
            return;
        }
        C25722c.m105127a(this.f98375a, "patrace", str);
        PATraceListener pATraceListener = this.f98376b;
        if (pATraceListener != null) {
            pATraceListener.onAnrTrace();
        }
    }

    @Override // com.efs.sdk.p290pa.PAANRListener
    public final void unexcept(Object obj) {
        PATraceListener pATraceListener = this.f98376b;
        if (pATraceListener != null) {
            pATraceListener.onUnexcept(obj);
        }
    }

    public C25713a(PAFactory pAFactory) {
        this.f98375a = pAFactory;
        this.f98376b = pAFactory.getTraceListener();
        boolean zEnableTracer = pAFactory.getConfigManager().enableTracer();
        PATraceListener pATraceListener = this.f98376b;
        if (pATraceListener != null) {
            pATraceListener.onCheck(zEnableTracer);
        }
    }
}
