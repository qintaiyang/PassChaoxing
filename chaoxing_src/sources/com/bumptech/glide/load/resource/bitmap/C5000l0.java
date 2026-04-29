package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import p028c4.C2671n;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5000l0 implements InterfaceC6227f<Bitmap, Bitmap> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.l0$a */
    public static final class a implements InterfaceC4956s<Bitmap> {

        /* renamed from: a */
        public final Bitmap f14557a;

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        @NonNull
        /* renamed from: a */
        public Class<Bitmap> mo14610a() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f14557a;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        public int getSize() {
            return C2671n.m2160h(this.f14557a);
        }

        public a(@NonNull Bitmap bitmap) {
            this.f14557a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC4956s
        public void recycle() {
        }
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull Bitmap bitmap, @NonNull C6226e c6226e) {
        return true;
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull Bitmap bitmap, int i9, int i10, @NonNull C6226e c6226e) {
        return new a(bitmap);
    }
}
