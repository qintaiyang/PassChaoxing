package com.necer.utils;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.necer.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29101d {
    /* renamed from: a */
    public static Rect m116737a(int i11, int i12, Drawable drawable) {
        return new Rect(i11 - (drawable.getIntrinsicWidth() / 2), i12 - (drawable.getIntrinsicHeight() / 2), i11 + (drawable.getIntrinsicWidth() / 2), i12 + (drawable.getIntrinsicHeight() / 2));
    }
}
