package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.io.IOException;
import java.nio.ByteBuffer;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5523k implements InterfaceC37616f<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final C5539v f16270a;

    @Override // p758m3.InterfaceC37616f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        return this.f16270a.m18079h(byteBuffer, i11, i12, c37615e);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull ByteBuffer byteBuffer, @NonNull C37615e c37615e) {
        return this.f16270a.m18085t(byteBuffer);
    }

    public C5523k(C5539v c5539v) {
        this.f16270a = c5539v;
    }
}
