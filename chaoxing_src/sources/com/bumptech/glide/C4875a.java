package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.C5038r;
import com.bumptech.glide.manager.InterfaceC5032l;
import com.bumptech.glide.manager.InterfaceC5039s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4875a implements C5038r.b {
    @Override // com.bumptech.glide.manager.C5038r.b
    @NonNull
    /* renamed from: a */
    public ComponentCallbacks2C4889k mo14077a(@NonNull ComponentCallbacks2C4877c glide, @NonNull InterfaceC5032l lifecycle, @NonNull InterfaceC5039s treeNode, @NonNull Context context) {
        return new com.fanzhou.glide.e(glide, lifecycle, treeNode, context);
    }
}
