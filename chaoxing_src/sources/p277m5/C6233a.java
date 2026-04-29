package p277m5;

import a5.b;
import android.app.Application;
import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6233a {

    /* renamed from: a */
    public static final String f19167a = "cx_ai_voice_deepseek";

    /* renamed from: b */
    public static final String f19168b = "ds_R1";

    /* renamed from: c */
    public static final Map<String, String> f19169c = new ConcurrentHashMap(1);

    /* renamed from: a */
    public static String m20724a(String uid) {
        try {
            return SharedPreferencesC5136g.m15555h(b.f().g(), f19167a).getString(uid, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m20725b() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        Map<String, String> map = f19169c;
        String str = map.get(uid);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strM20724a = m20724a(uid);
        if (TextUtils.isEmpty(strM20724a)) {
            strM20724a = UUID.randomUUID().toString();
            m20728e(uid, strM20724a);
        }
        map.put(uid, strM20724a);
        return strM20724a;
    }

    /* renamed from: c */
    public static boolean m20726c() {
        try {
            return SharedPreferencesC5136g.m15555h(b.f().g(), f19167a).getBoolean(m20727d(), false);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static String m20727d() {
        return AiAccountManager.m15657c().m15659d().getUid() + "_" + f19168b;
    }

    /* renamed from: e */
    public static void m20728e(String uid, String conversationId) {
        try {
            SharedPreferencesC5136g.m15555h(b.f().g(), f19167a).edit().putString(uid, conversationId).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public static void m20729f(boolean selected) {
        Application applicationG = b.f().g();
        AiAccountManager.m15657c().m15659d().getUid();
        try {
            SharedPreferencesC5136g.m15555h(applicationG, f19167a).edit().putBoolean(m20727d(), selected).apply();
        } catch (Exception unused) {
        }
    }
}
