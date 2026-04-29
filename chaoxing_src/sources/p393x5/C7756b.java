package p393x5;

import a5.b;
import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7756b {

    /* renamed from: a */
    public static final String f23807a = "cx_ai_voice_setting";

    /* renamed from: b */
    public static final String f23808b = "voice_permission_auto_request";

    /* renamed from: c */
    public static final String f23809c = "voice_wake_float";

    /* renamed from: d */
    public static final String f23810d = "voice_wake_enable";

    /* renamed from: e */
    public static final String f23811e = "voice_wake_speak";

    /* renamed from: f */
    public static final String f23812f = "voice_timbre";

    /* renamed from: g */
    public static final String f23813g = "voice_profile";

    /* renamed from: a */
    public static String m25383a() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_voice_setting_" + uid;
        }
        return f23807a;
    }

    /* renamed from: b */
    public static int m25384b() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).getInt(f23813g, 0);
    }

    /* renamed from: c */
    public static int m25385c() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).getInt(f23812f, 0);
    }

    /* renamed from: d */
    public static boolean m25386d() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).getBoolean(f23808b, true);
    }

    /* renamed from: e */
    public static boolean m25387e() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).getBoolean(f23809c, true);
    }

    /* renamed from: f */
    public static boolean m25388f() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).getBoolean(f23811e, false);
    }

    /* renamed from: g */
    public static boolean m25389g() {
        return SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).getBoolean(f23810d, false);
    }

    /* renamed from: h */
    public static void m25390h(boolean request) {
        SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).edit().putBoolean(f23808b, request).apply();
    }

    /* renamed from: i */
    public static void m25391i(boolean enable) {
        SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).edit().putBoolean(f23809c, enable).apply();
    }

    /* renamed from: j */
    public static void m25392j(int profile) {
        SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).edit().putInt(f23813g, profile).apply();
    }

    /* renamed from: k */
    public static void m25393k(boolean enable) {
        SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).edit().putBoolean(f23811e, enable).apply();
    }

    /* renamed from: l */
    public static void m25394l(int timbre) {
        SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).edit().putInt(f23812f, timbre).apply();
    }

    /* renamed from: m */
    public static void m25395m(boolean enable) {
        SharedPreferencesC5136g.m15555h(b.f().g(), m25383a()).edit().putBoolean(f23810d, enable).apply();
    }
}
