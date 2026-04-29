package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.io.IOException;
import java.nio.ByteBuffer;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5527m implements InterfaceC37616f<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final C5515g f16285a = new C5515g();

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull ByteBuffer byteBuffer, @NonNull C37615e c37615e) throws IOException {
        return true;
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        return this.f16285a.m18000c(ImageDecoder.createSource(byteBuffer), i11, i12, c37615e);
    }
}
