package com.chaoxing.aivoiceui.p176ui;

import android.text.TextUtils;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5465a {

    /* renamed from: a */
    public static final HashMap<String, MultiPlatformAgent> f16005a = new HashMap<>();

    /* renamed from: a */
    public static MultiPlatformAgent m17318a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return f16005a.remove(str);
        }
        return null;
    }

    /* renamed from: b */
    public static void m17319b(String str, MultiPlatformAgent multiPlatformAgent) {
        if (!TextUtils.isEmpty(str) && multiPlatformAgent != null) {
            f16005a.put(str, multiPlatformAgent);
        }
    }
}
