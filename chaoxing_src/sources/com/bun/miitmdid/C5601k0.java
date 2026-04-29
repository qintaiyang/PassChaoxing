package com.bun.miitmdid;

import android.content.Context;
import com.bun.lib.MsaIdInterface;

/* renamed from: com.bun.miitmdid.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5601k0 extends AbstractC5604m {

    /* renamed from: a */
    public Context f16629a;

    /* renamed from: b */
    public String f16630b;

    /* renamed from: c */
    public C5595h0 f16631c;

    /* renamed from: com.bun.miitmdid.k0$a */
    public class a implements InterfaceC5597i0 {
        @Override // com.bun.miitmdid.InterfaceC5597i0
        /* renamed from: a */
        public native void mo18436a(MsaIdInterface msaIdInterface);

        public a() {
        }
    }

    public C5601k0(Context context) {
        C5605m0.m18447c("ZteProvider", "ZteProvider(Context)");
        this.f16629a = context;
        this.f16630b = context.getPackageName();
        try {
        } catch (Exception unused) {
            C5605m0.m18448d("ZteProvider", "Constructor: MsaService not found");
        }
        if (context.getPackageManager().getPackageInfo("com.mdid.msa", 0) == null) {
            C5605m0.m18448d("ZteProvider", "Constructor: getPackageInfo is null");
            throw new NullPointerException("Constructor: getPackageInfo is null");
        }
        try {
            C5595h0.m18429a(this.f16629a, this.f16630b);
            C5605m0.m18447c("ZteProvider", "Constructor: MsaService start success");
        } catch (Exception e11) {
            C5605m0.m18446b("ZteProvider", "Constructor: MsaService start Exception: " + e11.getMessage());
        }
    }

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public void doStart() {
        C5605m0.m18447c("ZteProvider", "doStart()");
        try {
            this.f16629a = checkContext(this.f16629a);
            doAsyncCallBefore();
            C5595h0 c5595h0 = new C5595h0(this.f16629a, new a());
            this.f16631c = c5595h0;
            c5595h0.m18431a(this.f16630b);
            C5605m0.m18447c("ZteProvider", "doStart: BindService success");
            doAsyncCallAfter();
        } catch (Exception e11) {
            C5605m0.m18448d("ZteProvider", "doStart: Exception: " + e11.getMessage());
            cleanCache();
            onSupportCache();
        }
    }

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public void shutDown() {
        C5595h0 c5595h0 = this.f16631c;
        if (c5595h0 != null) {
            c5595h0.m18435e();
        }
    }
}
