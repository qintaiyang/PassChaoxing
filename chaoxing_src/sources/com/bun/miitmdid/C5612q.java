package com.bun.miitmdid;

import android.content.Context;
import com.hihonor.ads.identifier.AdvertisingIdClient;

/* renamed from: com.bun.miitmdid.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5612q extends AbstractC5606n {

    /* renamed from: g */
    public Context f16661g;

    /* renamed from: h */
    public AdvertisingIdClient.Info f16662h;

    @Override // com.bun.miitmdid.AbstractC5606n
    /* renamed from: b */
    public native C5592g mo18389b();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getAAID();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getOAID();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native String getVAID();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isLimited();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IIdProvider
    public native boolean isSync();

    @Override // com.bun.miitmdid.AbstractC5606n, com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public C5612q(Context context) {
        this.f16661g = checkContext(context);
        C5605m0.m18447c("HonorProvider", "enter into HonorProvider");
    }
}
