package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p058c4.C3116n;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5504a0 extends AbstractC5519i {

    /* renamed from: g */
    public static final String f16202g = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";

    /* renamed from: h */
    public static final byte[] f16203h = f16202g.getBytes(InterfaceC37612b.f138636b);

    /* renamed from: c */
    public final float f16204c;

    /* renamed from: d */
    public final float f16205d;

    /* renamed from: e */
    public final float f16206e;

    /* renamed from: f */
    public final float f16207f;

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f16203h);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f16204c).putFloat(this.f16205d).putFloat(this.f16206e).putFloat(this.f16207f).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.AbstractC5519i
    /* renamed from: c */
    public Bitmap mo17964c(@NonNull InterfaceC5447e interfaceC5447e, @NonNull Bitmap bitmap, int i11, int i12) {
        return C5524k0.m18038p(interfaceC5447e, bitmap, this.f16204c, this.f16205d, this.f16206e, this.f16207f);
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C5504a0) {
            C5504a0 c5504a0 = (C5504a0) obj;
            if (this.f16204c == c5504a0.f16204c && this.f16205d == c5504a0.f16205d && this.f16206e == c5504a0.f16206e && this.f16207f == c5504a0.f16207f) {
                return true;
            }
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return C3116n.m5097n(this.f16207f, C3116n.m5097n(this.f16206e, C3116n.m5097n(this.f16205d, C3116n.m5099p(-2013597734, C3116n.m5096m(this.f16204c)))));
    }

    public C5504a0(float f11, float f12, float f13, float f14) {
        this.f16204c = f11;
        this.f16205d = f12;
        this.f16206e = f13;
        this.f16207f = f14;
    }
}
