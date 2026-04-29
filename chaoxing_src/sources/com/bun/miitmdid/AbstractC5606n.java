package com.bun.miitmdid;

/* renamed from: com.bun.miitmdid.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5606n extends AbstractC5608o {

    /* renamed from: b */
    public String f16641b = "";

    /* renamed from: c */
    public String f16642c = "";

    /* renamed from: d */
    public String f16643d = "";

    /* renamed from: e */
    public boolean f16644e = false;

    /* renamed from: f */
    public boolean f16645f = false;

    /* renamed from: a */
    public C5592g f16640a = mo18389b();

    /* renamed from: b */
    public abstract C5592g mo18389b();

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native String getAAID();

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native String getOAID();

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native String getVAID();

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isLimited();

    @Override // com.bun.miitmdid.interfaces.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native boolean isSync();

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();
}
