package com.bun.miitmdid;

/* renamed from: com.bun.miitmdid.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5080n extends AbstractC5082o {

    /* renamed from: b */
    public String f14914b = "";

    /* renamed from: c */
    public String f14915c = "";

    /* renamed from: d */
    public String f14916d = "";

    /* renamed from: e */
    public boolean f14917e = false;

    /* renamed from: f */
    public boolean f14918f = false;

    /* renamed from: a */
    public C5066g f14913a = mo15119b();

    /* renamed from: b */
    public abstract C5066g mo15119b();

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
