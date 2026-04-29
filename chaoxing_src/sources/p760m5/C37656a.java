package p760m5;

import android.app.Application;
import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37656a {

    /* renamed from: a */
    public static final String f138700a = "cx_ai_voice_deepseek";

    /* renamed from: b */
    public static final String f138701b = "ds_R1";

    /* renamed from: c */
    public static final Map<String, String> f138702c = new ConcurrentHashMap(1);

    /* renamed from: a */
    public static String m154717a(String uid) {
        try {
            return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f138700a).getString(uid, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m154718b() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        Map<String, String> map = f138702c;
        String str = map.get(uid);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strM154717a = m154717a(uid);
        if (TextUtils.isEmpty(strM154717a)) {
            strM154717a = UUID.randomUUID().toString();
            m154721e(uid, strM154717a);
        }
        map.put(uid, strM154717a);
        return strM154717a;
    }

    /* renamed from: c */
    public static boolean m154719c() {
        try {
            return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f138700a).getBoolean(m154720d(), false);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static String m154720d() {
        return AiAccountManager.m18917c().m18919d().getUid() + "_" + f138701b;
    }

    /* renamed from: e */
    public static void m154721e(String uid, String conversationId) {
        try {
            SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), f138700a).edit().putString(uid, conversationId).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public static void m154722f(boolean selected) {
        Application applicationM385g = C0092b.m378f().m385g();
        AiAccountManager.m18917c().m18919d().getUid();
        try {
            SharedPreferencesC5662g.m18825h(applicationM385g, f138700a).edit().putBoolean(m154720d(), selected).apply();
        } catch (Exception unused) {
        }
    }
}
