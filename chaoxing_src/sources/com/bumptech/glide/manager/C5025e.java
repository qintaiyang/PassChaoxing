package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.InterfaceC5023c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5025e implements InterfaceC5023c {

    /* renamed from: a */
    public final Context f14643a;

    /* renamed from: b */
    public final InterfaceC5023c.a f14644b;

    /* renamed from: a */
    public final void m14886a() {
        C5041u.m14939a(this.f14643a).m14943d(this.f14644b);
    }

    /* renamed from: c */
    public final void m14887c() {
        C5041u.m14939a(this.f14643a).m14944f(this.f14644b);
    }

    public C5025e(@NonNull Context context, @NonNull InterfaceC5023c.a aVar) {
        this.f14643a = context.getApplicationContext();
        this.f14644b = aVar;
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStart() {
        m14886a();
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onStop() {
        m14887c();
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public void onDestroy() {
    }
}
