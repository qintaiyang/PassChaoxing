package p1144z3;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.InterfaceC5573e;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41852e<T> implements InterfaceC41863p<T> {

    /* renamed from: a */
    public final int f151901a;

    /* renamed from: b */
    public final int f151902b;

    /* renamed from: c */
    @Nullable
    public InterfaceC5573e f151903c;

    public AbstractC41852e() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC41852e(int i11, int i12) {
        if (C3116n.m5106w(i11, i12)) {
            this.f151901a = i11;
            this.f151902b = i12;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i11 + " and height: " + i12);
    }

    @Override // p1144z3.InterfaceC41863p
    @Nullable
    /* renamed from: e */
    public final InterfaceC5573e mo17498e() {
        return this.f151903c;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: g */
    public final void mo17500g(@NonNull InterfaceC41862o interfaceC41862o) {
        interfaceC41862o.mo5111d(this.f151901a, this.f151902b);
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: n */
    public final void mo17503n(@Nullable InterfaceC5573e interfaceC5573e) {
        this.f151903c = interfaceC5573e;
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStop() {
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: h */
    public final void mo17501h(@NonNull InterfaceC41862o interfaceC41862o) {
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: i */
    public void mo17502i(@Nullable Drawable drawable) {
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: o */
    public void mo5114o(@Nullable Drawable drawable) {
    }
}
