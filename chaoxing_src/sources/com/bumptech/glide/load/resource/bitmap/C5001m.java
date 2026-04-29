package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.io.IOException;
import java.nio.ByteBuffer;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5001m implements InterfaceC6227f<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final C4989g f14558a = new C4989g();

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull ByteBuffer byteBuffer, @NonNull C6226e c6226e) throws IOException {
        return true;
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull ByteBuffer byteBuffer, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        return this.f14558a.m14730c(ImageDecoder.createSource(byteBuffer), i9, i10, c6226e);
    }
}
