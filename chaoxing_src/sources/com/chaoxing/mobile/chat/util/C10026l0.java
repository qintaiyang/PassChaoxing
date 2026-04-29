package com.chaoxing.mobile.chat.util;

import com.android.volley.DefaultRetryPolicy;
import com.chaoxing.mobile.chat.bean.VoiceToTextCacheBean;
import p740le.AbstractC37441f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10026l0 extends AbstractC37441f<String, VoiceToTextCacheBean> {

    /* renamed from: d */
    public static C10026l0 f33525d;

    /* renamed from: g */
    public static C10026l0 m38287g() {
        if (f33525d == null) {
            f33525d = new C10026l0(3000, DefaultRetryPolicy.DEFAULT_TIMEOUT_MS);
        }
        return f33525d;
    }

    public C10026l0(int maxCacheSize, int keepCacheSize) {
        super(maxCacheSize, keepCacheSize);
    }
}
