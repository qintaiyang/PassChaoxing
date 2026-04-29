package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4906m extends AbstractC4895b<InputStream> {
    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14358a() {
        return InputStream.class;
    }

    public C4906m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC4895b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo14365d(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC4895b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputStream mo14366e(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
