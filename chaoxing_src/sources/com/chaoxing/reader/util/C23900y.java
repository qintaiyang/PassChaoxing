package com.chaoxing.reader.util;

import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23900y {
    /* renamed from: b */
    public static String[] m97277b(int number) {
        if (number < 1) {
            return null;
        }
        String[] strArr = new String[number];
        for (int i11 = 0; i11 < number; i11++) {
            strArr[i11] = m97276a();
        }
        return strArr;
    }

    /* renamed from: a */
    public static String m97276a() {
        return UUID.randomUUID().toString().replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }
}
