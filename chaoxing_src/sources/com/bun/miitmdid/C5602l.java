package com.bun.miitmdid;

import android.content.Context;
import com.android.msasdk.FreemeIdsSupplier;
import com.android.msasdk.IConnect;

/* renamed from: com.bun.miitmdid.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5602l extends AbstractC5604m implements IConnect {

    /* renamed from: a */
    public Context f16633a;

    /* renamed from: b */
    public String f16634b;

    /* renamed from: c */
    public FreemeIdsSupplier f16635c;

    @Override // com.android.msasdk.IConnect
    public native void connectSuccess(boolean z11);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public C5602l(Context context) {
        this.f16633a = context;
    }
}
