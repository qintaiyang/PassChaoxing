package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import p058c4.C3116n;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5526l0 implements InterfaceC37616f<Bitmap, Bitmap> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.l0$a */
    public static final class a implements InterfaceC5482s<Bitmap> {

        /* renamed from: a */
        public final Bitmap f16284a;

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        @NonNull
        /* renamed from: a */
        public Class<Bitmap> mo17880a() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f16284a;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        public int getSize() {
            return C3116n.m5091h(this.f16284a);
        }

        public a(@NonNull Bitmap bitmap) {
            this.f16284a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC5482s
        public void recycle() {
        }
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull Bitmap bitmap, @NonNull C37615e c37615e) {
        return true;
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull Bitmap bitmap, int i11, int i12, @NonNull C37615e c37615e) {
        return new a(bitmap);
    }
}
