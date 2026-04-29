package com.meizu.p367t;

import anet.channel.request.Request;
import com.android.volley.toolbox.HttpClientStack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29022d {
    /* renamed from: b */
    public static boolean m116293b(String str) {
        return "POST".equals(str) || Request.Method.PUT.equals(str) || HttpClientStack.HttpPatch.METHOD_NAME.equals(str) || "PROPPATCH".equals(str) || "REPORT".equals(str);
    }

    /* renamed from: a */
    public static boolean m116292a(String str) {
        if (!m116293b(str) && !Request.Method.OPTION.equals(str) && !Request.Method.DELETE.equals(str) && !"PROPFIND".equals(str) && !"MKCOL".equals(str) && !"LOCK".equals(str)) {
            return false;
        }
        return true;
    }
}
