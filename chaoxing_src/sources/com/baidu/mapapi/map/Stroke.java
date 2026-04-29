package com.baidu.mapapi.map;

import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class Stroke {
    public final int color;
    public final int strokeWidth;

    /* renamed from: a */
    public Bundle m14477a(Bundle bundle) {
        bundle.putInt("width", this.strokeWidth);
        Overlay.m14458d(this.color, bundle);
        return bundle;
    }

    public Stroke(int i11, int i12) {
        this.strokeWidth = i11 <= 0 ? 5 : i11;
        this.color = i12;
    }
}
