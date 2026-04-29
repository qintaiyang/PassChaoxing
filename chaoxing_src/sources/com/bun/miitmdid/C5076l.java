package com.bun.miitmdid;

import android.content.Context;
import com.android.msasdk.FreemeIdsSupplier;
import com.android.msasdk.IConnect;

/* renamed from: com.bun.miitmdid.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5076l extends AbstractC5078m implements IConnect {

    /* renamed from: a */
    public Context f14906a;

    /* renamed from: b */
    public String f14907b;

    /* renamed from: c */
    public FreemeIdsSupplier f14908c;

    @Override // com.android.msasdk.IConnect
    public native void connectSuccess(boolean z9);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public C5076l(Context context) {
        this.f14906a = context;
    }
}
