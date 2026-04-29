package p411z3;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.InterfaceC5047e;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7891e<T> implements InterfaceC7902p<T> {

    /* renamed from: a */
    public final int f24627a;

    /* renamed from: b */
    public final int f24628b;

    /* renamed from: c */
    @Nullable
    public InterfaceC5047e f24629c;

    public AbstractC7891e() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public AbstractC7891e(int i9, int i10) {
        if (C2671n.m2175w(i9, i10)) {
            this.f24627a = i9;
            this.f24628b = i10;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i9 + " and height: " + i10);
    }

    @Override // p411z3.InterfaceC7902p
    @Nullable
    /* renamed from: e */
    public final InterfaceC5047e mo14228e() {
        return this.f24629c;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: g */
    public final void mo14230g(@NonNull InterfaceC7901o interfaceC7901o) {
        interfaceC7901o.mo2180d(this.f24627a, this.f24628b);
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: n */
    public final void mo14233n(@Nullable InterfaceC5047e interfaceC5047e) {
        this.f24629c = interfaceC5047e;
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStop() {
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: h */
    public final void mo14231h(@NonNull InterfaceC7901o interfaceC7901o) {
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: i */
    public void mo14232i(@Nullable Drawable drawable) {
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: o */
    public void mo2183o(@Nullable Drawable drawable) {
    }
}
