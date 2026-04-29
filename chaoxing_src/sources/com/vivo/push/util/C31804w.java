package com.vivo.push.util;

import android.os.UserHandle;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31804w {

    /* renamed from: a */
    private static int f121691a = -1;

    /* renamed from: a */
    public static int m128156a() throws NoSuchMethodException, SecurityException {
        int i11 = f121691a;
        if (i11 != -1) {
            return i11;
        }
        try {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("myUserId", null);
            declaredMethod.setAccessible(true);
            f121691a = ((Integer) declaredMethod.invoke(null, null)).intValue();
            C31802u.m128151d("MultiUserManager", "getMyUserId = " + f121691a);
            return f121691a;
        } catch (Exception e11) {
            C31802u.m128134a("MultiUserManager", "getMyUserId error " + e11.getMessage());
            return 0;
        }
    }
}
