package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5427h extends AbstractC5421b<AssetFileDescriptor> {
    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    /* renamed from: a */
    public Class<AssetFileDescriptor> mo17628a() {
        return AssetFileDescriptor.class;
    }

    public C5427h(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AbstractC5421b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo17635d(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC5421b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo17636e(AssetManager assetManager, String str) throws IOException {
        return assetManager.openFd(str);
    }
}
