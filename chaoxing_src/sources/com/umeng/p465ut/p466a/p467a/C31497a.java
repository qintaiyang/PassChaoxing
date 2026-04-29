package com.umeng.p465ut.p466a.p467a;

import android.content.Context;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.p465ut.p466a.C31496a;
import com.umeng.p465ut.p470b.p471a.p472a.C31514d;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31497a {
    /* renamed from: a */
    public static String m127242a(String str) {
        String appkey;
        Context contextM127238a = C31496a.m127236a().m127238a();
        if (contextM127238a == null) {
            return "";
        }
        try {
            appkey = UMUtils.getAppkey(contextM127238a);
        } catch (Throwable unused) {
            appkey = "";
        }
        return C31514d.m127281d(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", C31496a.m127236a().m127239a(), m127243a(str, "", appkey, contextM127238a.getPackageName())));
    }

    /* renamed from: a */
    private static String m127243a(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("audid", str2);
        map.put("utdid", str);
        map.put("appkey", str3);
        map.put("appName", str4);
        return new JSONObject((Map) C31514d.m127280a(map)).toString();
    }
}
