package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.C5564r;
import com.bumptech.glide.manager.InterfaceC5558l;
import com.bumptech.glide.manager.InterfaceC5565s;
import com.fanzhou.glide.C25829e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5401a implements C5564r.b {
    @Override // com.bumptech.glide.manager.C5564r.b
    @NonNull
    /* renamed from: a */
    public ComponentCallbacks2C5415k mo17347a(@NonNull ComponentCallbacks2C5403c glide, @NonNull InterfaceC5558l lifecycle, @NonNull InterfaceC5565s treeNode, @NonNull Context context) {
        return new C25829e(glide, lifecycle, treeNode, context);
    }
}
