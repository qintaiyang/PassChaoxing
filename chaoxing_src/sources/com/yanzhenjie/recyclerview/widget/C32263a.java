package com.yanzhenjie.recyclerview.widget;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.annotation.ColorInt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yanzhenjie.recyclerview.widget.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32263a extends C32264b {
    public C32263a(int i11, int i12, int i13) {
        super(new ColorDrawable(m131514e(i11)), i12, i13);
    }

    @ColorInt
    /* renamed from: e */
    public static int m131514e(@ColorInt int i11) {
        if (Color.alpha(i11) == 0) {
            return i11;
        }
        return Color.argb(255, Color.red(i11), Color.green(i11), Color.blue(i11));
    }
}
