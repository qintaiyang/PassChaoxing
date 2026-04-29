package com.baidu.platform.comapi.map;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5212l {

    /* renamed from: a */
    static boolean f15192a;

    /* renamed from: a */
    public static void m16497a(String str, String str2) {
        if (f15192a) {
            Log.d("MapTrace-" + str, "thread:" + Thread.currentThread().getName() + Constants.COLON_SEPARATOR + Thread.currentThread().getId() + "," + str2);
        }
    }
}
