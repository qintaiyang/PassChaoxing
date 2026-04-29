package com.bun.miitmdid;

import android.content.Context;
import com.hihonor.ads.identifier.AdvertisingIdClient;

/* renamed from: com.bun.miitmdid.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5086q extends AbstractC5080n {

    /* renamed from: g */
    public Context f14934g;

    /* renamed from: h */
    public AdvertisingIdClient.Info f14935h;

    @Override // com.bun.miitmdid.AbstractC5080n
    /* renamed from: b */
    public native C5066g mo15119b();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getAAID();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getOAID();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getVAID();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isLimited();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IIdProvider
    public native boolean isSync();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public C5086q(Context context) {
        this.f14934g = checkContext(context);
        C5079m0.m15177c("HonorProvider", "enter into HonorProvider");
    }
}
