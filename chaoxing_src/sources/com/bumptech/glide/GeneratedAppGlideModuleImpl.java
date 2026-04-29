package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.fanzhou.glide.OkhttpGlideModule;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* renamed from: a */
    public final OkhttpGlideModule f15618a = new OkhttpGlideModule();

    @Override // p1072x3.AbstractC41286a, p1072x3.InterfaceC41287b
    /* renamed from: a */
    public void mo17317a(@NonNull Context context, @NonNull C5404d builder) {
        this.f15618a.mo17317a(context, builder);
    }

    @Override // p1072x3.AbstractC41289d, p1072x3.InterfaceC41291f
    /* renamed from: b */
    public void mo17318b(@NonNull Context context, @NonNull ComponentCallbacks2C5403c glide, @NonNull Registry registry) {
        this.f15618a.mo17318b(context, glide, registry);
    }

    @Override // p1072x3.AbstractC41286a
    /* renamed from: c */
    public boolean mo17319c() {
        return this.f15618a.mo17319c();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* renamed from: d */
    public Set<Class<?>> mo17315d() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public C5401a mo17316e() {
        return new C5401a();
    }

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.fanzhou.glide.OkhttpGlideModule");
        }
    }
}
