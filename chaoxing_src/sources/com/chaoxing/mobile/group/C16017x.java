package com.chaoxing.mobile.group;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16017x {

    /* renamed from: a */
    public static String f57224a = "1000";

    /* renamed from: b */
    public static String f57225b = "1001";

    /* renamed from: c */
    public static String f57226c = "1002";

    /* renamed from: d */
    public static String f57227d = "1003";

    /* renamed from: e */
    public static String f57228e = "1004";

    /* renamed from: f */
    public static String f57229f = "1005";

    /* renamed from: g */
    public static String f57230g = "1006";

    /* renamed from: h */
    public static String f57231h = "1007";

    /* renamed from: i */
    public static String f57232i = "1008";

    /* renamed from: j */
    public static String f57233j = "2000";

    /* renamed from: k */
    public static String f57234k = "2001";

    /* renamed from: l */
    public static String f57235l = "2002";

    /* renamed from: m */
    public static String f57236m = "2003";

    /* renamed from: n */
    public static String f57237n = "2004";

    /* renamed from: o */
    public static String f57238o = "2005";

    /* renamed from: p */
    public static String f57239p = "3000";

    /* renamed from: q */
    public static String f57240q = "3001";

    /* renamed from: a */
    public static String m62016a(String sid, String type, String name) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sid", sid);
            jSONObject.put("type", type);
            jSONObject.put("name", name);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }
}
