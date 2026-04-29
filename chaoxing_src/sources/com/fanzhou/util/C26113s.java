package com.fanzhou.util;

import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3734b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26113s {

    /* renamed from: a */
    public static int f100239a = 4096;

    /* renamed from: a */
    public static boolean m106797a(String url) {
        if (url != null && ((url.startsWith("http") || url.startsWith("https")) && url.indexOf(HttpConstant.SCHEME_SPLIT) != -1)) {
            String strSubstring = url.startsWith("https") ? url.substring(url.indexOf(HttpConstant.SCHEME_SPLIT) + 4) : url.substring(url.indexOf(HttpConstant.SCHEME_SPLIT) + 3);
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            if (strSubstring.length() > 3 && strSubstring.indexOf(C3734b.f7400h) >= 0) {
                return true;
            }
        }
        return false;
    }
}
