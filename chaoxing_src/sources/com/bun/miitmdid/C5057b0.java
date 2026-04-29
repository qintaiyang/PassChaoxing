package com.bun.miitmdid;

import android.content.Context;

/* renamed from: com.bun.miitmdid.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5057b0 extends AbstractC5080n {

    /* renamed from: g */
    public Context f14830g;

    /* renamed from: h */
    public Class<?> f14831h;

    /* renamed from: i */
    public Object f14832i;

    @Override // com.bun.miitmdid.AbstractC5080n
    /* renamed from: b */
    public native C5066g mo15119b();

    @Override // com.bun.miitmdid.AbstractC5080n, com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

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

    public C5057b0(Context context) {
        this.f14830g = checkContext(context);
    }
}
