package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.io.IOException;
import java.io.InputStream;
import p028c4.C2658a;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4984d0 implements InterfaceC6227f<InputStream, Bitmap> {

    /* renamed from: a */
    public final C4989g f14518a = new C4989g();

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull InputStream inputStream, @NonNull C6226e c6226e) throws IOException {
        return true;
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull InputStream inputStream, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        return this.f14518a.m14730c(ImageDecoder.createSource(C2658a.m2104b(inputStream)), i9, i10, c6226e);
    }
}
