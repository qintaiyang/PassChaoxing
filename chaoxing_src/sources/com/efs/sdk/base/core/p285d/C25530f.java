package com.efs.sdk.base.core.p285d;

import com.efs.sdk.base.core.controller.ControllerCenter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25530f {

    /* renamed from: a */
    public C25527c f97233a;

    /* renamed from: b */
    public ControllerCenter f97234b;

    /* renamed from: c */
    public HandlerC25528d f97235c;

    /* renamed from: d */
    public HandlerC25531g f97236d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.d.f$a */
    public static class a {

        /* renamed from: a */
        private static final C25530f f97237a = new C25530f(0);
    }

    public /* synthetic */ C25530f(byte b11) {
        this();
    }

    /* renamed from: a */
    public final void m104346a(String str, String str2, String str3) {
        this.f97236d.m104348a(str, str2, str3);
    }

    private C25530f() {
        this.f97233a = new C25527c();
        this.f97235c = new HandlerC25528d();
        this.f97236d = new HandlerC25531g();
    }

    /* renamed from: a */
    public final void m104344a(int i11) {
        ControllerCenter controllerCenter = this.f97234b;
        if (controllerCenter != null) {
            controllerCenter.send(m104343a("flow_limit", i11));
        }
    }

    /* renamed from: a */
    public final void m104345a(int i11, String str) {
        if (this.f97234b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            C25526b c25526bM104343a = m104343a("flow_limit_type", i11);
            c25526bM104343a.put("code", str);
            this.f97234b.send(c25526bM104343a);
        }
    }

    /* renamed from: a */
    public final C25526b m104343a(String str, int i11) {
        C25526b c25526b = new C25526b("efs_core", str, this.f97233a.f97227c);
        c25526b.put("cver", Integer.valueOf(i11));
        return c25526b;
    }
}
