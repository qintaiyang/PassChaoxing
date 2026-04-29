package com.bun.miitmdid;

import android.content.Context;
import com.bun.lib.MsaIdInterface;

/* renamed from: com.bun.miitmdid.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5075k0 extends AbstractC5078m {

    /* renamed from: a */
    public Context f14902a;

    /* renamed from: b */
    public String f14903b;

    /* renamed from: c */
    public C5069h0 f14904c;

    /* renamed from: com.bun.miitmdid.k0$a */
    public class a implements InterfaceC5071i0 {
        @Override // com.bun.miitmdid.InterfaceC5071i0
        /* renamed from: a */
        public native void mo15166a(MsaIdInterface msaIdInterface);

        public a() {
        }
    }

    public C5075k0(Context context) {
        C5079m0.m15177c("ZteProvider", "ZteProvider(Context)");
        this.f14902a = context;
        this.f14903b = context.getPackageName();
        try {
        } catch (Exception unused) {
            C5079m0.m15178d("ZteProvider", "Constructor: MsaService not found");
        }
        if (context.getPackageManager().getPackageInfo("com.mdid.msa", 0) == null) {
            C5079m0.m15178d("ZteProvider", "Constructor: getPackageInfo is null");
            throw new NullPointerException("Constructor: getPackageInfo is null");
        }
        try {
            C5069h0.m15159a(this.f14902a, this.f14903b);
            C5079m0.m15177c("ZteProvider", "Constructor: MsaService start success");
        } catch (Exception e10) {
            C5079m0.m15176b("ZteProvider", "Constructor: MsaService start Exception: " + e10.getMessage());
        }
    }

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public void doStart() {
        C5079m0.m15177c("ZteProvider", "doStart()");
        try {
            this.f14902a = checkContext(this.f14902a);
            doAsyncCallBefore();
            C5069h0 c5069h0 = new C5069h0(this.f14902a, new a());
            this.f14904c = c5069h0;
            c5069h0.m15161a(this.f14903b);
            C5079m0.m15177c("ZteProvider", "doStart: BindService success");
            doAsyncCallAfter();
        } catch (Exception e10) {
            C5079m0.m15178d("ZteProvider", "doStart: Exception: " + e10.getMessage());
            cleanCache();
            onSupportCache();
        }
    }

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public void shutDown() {
        C5069h0 c5069h0 = this.f14904c;
        if (c5069h0 != null) {
            c5069h0.m15165e();
        }
    }
}
