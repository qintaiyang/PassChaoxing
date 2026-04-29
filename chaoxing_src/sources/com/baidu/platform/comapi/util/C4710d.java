package com.baidu.platform.comapi.util;

import android.graphics.Color;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4710d {
    /* renamed from: a */
    public static int[] m13280a(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            iArr2[i9] = Color.argb(Color.alpha(iArr[i9]), Color.blue(iArr[i9]), Color.green(iArr[i9]), Color.red(iArr[i9]));
        }
        return iArr2;
    }
}
