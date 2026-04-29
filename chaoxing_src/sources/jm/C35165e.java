package jm;

import android.text.TextUtils;
import com.chaoxing.library.app.C8104e;
import ie.C33960f;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p050bq.C3012b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jm.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C35165e {
    /* renamed from: a */
    public static boolean m139664a(Map<String, String> analyzeMap) {
        return analyzeMap != null && "hp".equals(analyzeMap.get("cxanalyzetag"));
    }

    /* renamed from: g */
    public static void m139670g(String cataid, String key) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        if (C33960f.m137137m(string)) {
            C3012b.m4572b(C8104e.m30969l().m30979m(), "25003", System.currentTimeMillis(), string);
        }
    }

    /* renamed from: h */
    public static void m139671h(String cataid, String key) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        if (C33960f.m137137m(string)) {
            C3012b.m4572b(C8104e.m30969l().m30979m(), "25004", System.currentTimeMillis(), string);
        }
    }

    /* renamed from: k */
    public static void m139674k(String cataid, String key, String uuid) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            if (!TextUtils.isEmpty(uuid)) {
                jSONObject.put("uuid", uuid);
            }
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        if (C33960f.m137137m(string)) {
            C3012b.m4572b(C8104e.m30969l().m30979m(), "25002", System.currentTimeMillis(), string);
        }
    }

    /* renamed from: l */
    public static void m139675l(String cataid, String key, String uuid) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            if (!TextUtils.isEmpty(uuid)) {
                jSONObject.put("uuid", uuid);
            }
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        if (C33960f.m137137m(string)) {
            C3012b.m4572b(C8104e.m30969l().m30979m(), "25005", System.currentTimeMillis(), string);
        }
    }

    /* renamed from: n */
    public static void m139677n(String cataid, String key, String rid) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            if (!C33960f.m137137m(rid)) {
                rid = "";
            }
            jSONObject.put("rid", rid);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        if (C33960f.m137137m(string)) {
            C3012b.m4572b(C8104e.m30969l().m30979m(), "25001", System.currentTimeMillis(), string);
        }
    }

    /* renamed from: v */
    public static void m139685v(String cataid, String key) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        C3012b.m4572b(C8104e.m30969l().m30979m(), "11001", System.currentTimeMillis(), string);
    }

    /* renamed from: w */
    public static void m139686w(String cataid, String key) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        C3012b.m4572b(C8104e.m30969l().m30979m(), "11003", System.currentTimeMillis(), string);
    }

    /* renamed from: x */
    public static void m139687x(String cataid, String key) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cataid", cataid);
            jSONObject.put("key", key);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = null;
        }
        C3012b.m4572b(C8104e.m30969l().m30979m(), "11002", System.currentTimeMillis(), string);
    }

    /* renamed from: A */
    public static void m139662A() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "20062", "微应用-全部-置顶-学生课表", System.currentTimeMillis());
    }

    /* renamed from: B */
    public static void m139663B() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "20061", "微应用-全部-置顶-教师课表", System.currentTimeMillis());
    }

    /* renamed from: b */
    public static void m139665b() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2033", "首页-切换单位首页", System.currentTimeMillis());
    }

    /* renamed from: c */
    public static void m139666c() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2002", "微应用", System.currentTimeMillis());
    }

    /* renamed from: d */
    public static void m139667d() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2999", "首页", System.currentTimeMillis());
    }

    /* renamed from: e */
    public static void m139668e() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2502", "首页-活动", System.currentTimeMillis());
    }

    /* renamed from: f */
    public static void m139669f() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2501", "首页-关注", System.currentTimeMillis());
    }

    /* renamed from: i */
    public static void m139672i() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2000", "邀请码", System.currentTimeMillis());
    }

    /* renamed from: j */
    public static void m139673j() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2506", "首页-常用-我的课程", System.currentTimeMillis());
    }

    /* renamed from: m */
    public static void m139676m() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2500", "首页-常用", System.currentTimeMillis());
    }

    /* renamed from: o */
    public static void m139678o() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2001", "扫一扫", System.currentTimeMillis());
    }

    /* renamed from: p */
    public static void m139679p() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2508", "首页-常用-学生课表", System.currentTimeMillis());
    }

    /* renamed from: q */
    public static void m139680q() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2507", "首页-常用-教师课表", System.currentTimeMillis());
    }

    /* renamed from: r */
    public static void m139681r() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2503", "首页-知视频", System.currentTimeMillis());
    }

    /* renamed from: s */
    public static void m139682s() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2030", "首页-微读书", System.currentTimeMillis());
    }

    /* renamed from: t */
    public static void m139683t() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2031", "首页-微读书-加关注", System.currentTimeMillis());
    }

    /* renamed from: u */
    public static void m139684u() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2032", "首页-微读书-打开微读书笔记", System.currentTimeMillis());
    }

    /* renamed from: y */
    public static void m139688y() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2005", "微应用-全部-置顶-我的课程", System.currentTimeMillis());
    }

    /* renamed from: z */
    public static void m139689z() {
        C3012b.m4573c(C8104e.m30969l().m30979m(), "2007", "微应用-全部-置顶-考试", System.currentTimeMillis());
    }
}
