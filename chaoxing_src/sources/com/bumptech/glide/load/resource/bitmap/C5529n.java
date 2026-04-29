package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.security.MessageDigest;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5529n extends AbstractC5519i {

    /* renamed from: c */
    public static final String f16286c = "com.bumptech.glide.load.resource.bitmap.CenterCrop";

    /* renamed from: d */
    public static final byte[] f16287d = f16286c.getBytes(InterfaceC37612b.f138636b);

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f16287d);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        return obj instanceof C5529n;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC5519i
    /* renamed from: c */
    public Bitmap mo17964c(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        return C5524k0.m18024b(interfaceC5447e, bitmap, i11, i12);
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return -599754482;
    }
}
