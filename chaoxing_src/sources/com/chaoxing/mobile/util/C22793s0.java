package com.chaoxing.mobile.util;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22793s0 {
    /* renamed from: a */
    public static boolean m91459a(String email) {
        if (TextUtils.isEmpty(email) || !Pattern.matches("^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", email)) {
            return false;
        }
        return true;
    }
}
