package jm;

import com.chaoxing.study.account.AccountManager;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35161a {
    /* renamed from: a */
    public static String m139543a(String from) {
        if (C33960f.m137137m(from)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("_from_", from);
                return jSONObject.toString();
            } catch (JSONException e11) {
                e11.printStackTrace();
                return "";
            }
        }
        return "";
    }

    /* renamed from: b */
    public static String m139544b(String courseid, String classid, String ext) {
        JSONObject jSONObject;
        if (C33960f.m137137m(ext)) {
            try {
                jSONObject = new JSONObject(ext);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("courseid", courseid);
            jSONObject.put("classid", classid);
            jSONObject.put("uid", AccountManager.m97946E().m97969F().getPuid());
            return jSONObject.toString();
        } catch (JSONException e12) {
            e12.printStackTrace();
            return "";
        }
    }
}
