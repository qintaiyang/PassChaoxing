package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.InterfaceC5549c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5551e implements InterfaceC5549c {

    /* renamed from: a */
    public final Context f16370a;

    /* renamed from: b */
    public final InterfaceC5549c.a f16371b;

    /* renamed from: a */
    public final void m18156a() {
        C5567u.m18209a(this.f16370a).m18213d(this.f16371b);
    }

    /* renamed from: c */
    public final void m18157c() {
        C5567u.m18209a(this.f16370a).m18214f(this.f16371b);
    }

    public C5551e(@NonNull Context context, @NonNull InterfaceC5549c.a aVar) {
        this.f16370a = context.getApplicationContext();
        this.f16371b = aVar;
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStart() {
        m18156a();
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onStop() {
        m18157c();
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public void onDestroy() {
    }
}
