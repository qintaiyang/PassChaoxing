package p1074x5;

import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41309b {

    /* renamed from: a */
    public static final String f150036a = "cx_ai_voice_setting";

    /* renamed from: b */
    public static final String f150037b = "voice_permission_auto_request";

    /* renamed from: c */
    public static final String f150038c = "voice_wake_float";

    /* renamed from: d */
    public static final String f150039d = "voice_wake_enable";

    /* renamed from: e */
    public static final String f150040e = "voice_wake_speak";

    /* renamed from: f */
    public static final String f150041f = "voice_timbre";

    /* renamed from: g */
    public static final String f150042g = "voice_profile";

    /* renamed from: a */
    public static String m167126a() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_voice_setting_" + uid;
        }
        return f150036a;
    }

    /* renamed from: b */
    public static int m167127b() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).getInt(f150042g, 0);
    }

    /* renamed from: c */
    public static int m167128c() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).getInt(f150041f, 0);
    }

    /* renamed from: d */
    public static boolean m167129d() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).getBoolean(f150037b, true);
    }

    /* renamed from: e */
    public static boolean m167130e() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).getBoolean(f150038c, true);
    }

    /* renamed from: f */
    public static boolean m167131f() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).getBoolean(f150040e, false);
    }

    /* renamed from: g */
    public static boolean m167132g() {
        return SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).getBoolean(f150039d, false);
    }

    /* renamed from: h */
    public static void m167133h(boolean request) {
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).edit().putBoolean(f150037b, request).apply();
    }

    /* renamed from: i */
    public static void m167134i(boolean enable) {
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).edit().putBoolean(f150038c, enable).apply();
    }

    /* renamed from: j */
    public static void m167135j(int profile) {
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).edit().putInt(f150042g, profile).apply();
    }

    /* renamed from: k */
    public static void m167136k(boolean enable) {
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).edit().putBoolean(f150040e, enable).apply();
    }

    /* renamed from: l */
    public static void m167137l(int timbre) {
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).edit().putInt(f150041f, timbre).apply();
    }

    /* renamed from: m */
    public static void m167138m(boolean enable) {
        SharedPreferencesC5662g.m18825h(C0092b.m378f().m385g(), m167126a()).edit().putBoolean(f150039d, enable).apply();
    }
}
