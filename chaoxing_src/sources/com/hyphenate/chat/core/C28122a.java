package com.hyphenate.chat.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.hyphenate.chat.EMClient;
import com.hyphenate.push.EMPushType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.chat.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28122a {

    /* renamed from: b */
    private static final String f105541b = "hyphenate.sdk.pref";

    /* renamed from: c */
    private static SharedPreferences f105542c = null;

    /* renamed from: d */
    private static SharedPreferences.Editor f105543d = null;

    /* renamed from: e */
    private static C28122a f105544e = null;

    /* renamed from: f */
    private static String f105545f = "shared_key_ddversion";

    /* renamed from: g */
    private static String f105546g = "shared_key_ddxml";

    /* renamed from: h */
    private static String f105547h = "shared_key_ddtime";

    /* renamed from: i */
    private static String f105548i = "valid_before";

    /* renamed from: j */
    private static String f105549j = "scheduled_logout_time";

    /* renamed from: k */
    private static String f105550k = "shared_key_fcm_id";

    /* renamed from: l */
    private static String f105551l = "push_flag";

    /* renamed from: m */
    private static String f105552m = "huawei_app_id";

    /* renamed from: n */
    private static String f105553n = "huawei_hms_token";

    /* renamed from: o */
    private static String f105554o = "push_token_";

    /* renamed from: p */
    private static final String f105555p = "sdk_push_token";

    /* renamed from: q */
    private static final String f105556q = "sdk_notifier_name";

    /* renamed from: a */
    private long f105557a = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.core.a$a */
    public static class a {

        /* renamed from: a */
        String f105558a;

        /* renamed from: b */
        long f105559b;

        public a() {
        }

        /* renamed from: a */
        public a m113067a(String str) {
            this.f105558a = str;
            return this;
        }

        public a(String str, long j11) {
            this.f105558a = str;
            this.f105559b = j11;
        }

        /* renamed from: a */
        public long m113065a() {
            return this.f105559b;
        }

        /* renamed from: b */
        public String m113068b() {
            if (this.f105559b <= 0) {
                this.f105558a = null;
            }
            return this.f105558a;
        }

        /* renamed from: a */
        public a m113066a(long j11) {
            this.f105559b = j11;
            return this;
        }
    }

    /* renamed from: a */
    public void m113036a(String str) {
        f105543d.putString(f105546g, str);
        f105543d.commit();
    }

    /* renamed from: b */
    public void m113041b(String str) {
        f105543d.putString(f105545f, str);
        f105543d.commit();
    }

    /* renamed from: c */
    public long m113042c() {
        return f105542c.getLong(f105548i, -1L);
    }

    /* renamed from: d */
    public String m113045d() {
        return f105542c.getString(f105545f, "");
    }

    /* renamed from: e */
    public String m113047e() {
        return f105542c.getString("debugAppkey", null);
    }

    /* renamed from: f */
    public String m113049f() {
        return f105542c.getString("debugIM", null);
    }

    /* renamed from: g */
    public String m113051g() {
        return f105542c.getString("debugMode", null);
    }

    /* renamed from: h */
    public String m113053h() {
        return f105542c.getString("debugRest", null);
    }

    /* renamed from: i */
    public String m113055i() {
        return f105542c.getString(f105550k, null);
    }

    /* renamed from: l */
    public static synchronized C28122a m113031l() {
        try {
            if (f105544e == null) {
                f105544e = new C28122a(EMClient.getInstance().getContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f105544e;
    }

    /* renamed from: c */
    public void m113043c(long j11) {
        this.f105557a = j11;
        f105543d.putLong(f105549j, j11);
        f105543d.commit();
    }

    /* renamed from: d */
    public void m113046d(String str) {
        f105543d.putString(f105550k, str);
        f105543d.commit();
    }

    /* renamed from: e */
    public void m113048e(String str) {
        f105543d.putString(f105553n, str);
        f105543d.commit();
    }

    /* renamed from: f */
    public void m113050f(String str) {
        f105543d.putString(f105552m, str);
        f105543d.commit();
    }

    /* renamed from: g */
    public void m113052g(String str) {
        f105543d.putString(f105551l, str);
        f105543d.commit();
    }

    /* renamed from: h */
    public void m113054h(String str) {
        f105543d.putString(f105556q, str);
        f105543d.commit();
    }

    /* renamed from: i */
    public void m113056i(String str) {
        f105543d.putString(f105555p, str);
        f105543d.commit();
    }

    /* renamed from: j */
    public String m113057j() {
        return f105542c.getString(f105553n, null);
    }

    /* renamed from: k */
    public String m113058k() {
        return f105542c.getString(f105552m, null);
    }

    /* renamed from: m */
    public long m113059m() {
        long j11 = this.f105557a;
        if (j11 != 0) {
            return j11;
        }
        long j12 = f105542c.getLong(f105549j, -1L);
        this.f105557a = j12;
        return j12;
    }

    /* renamed from: n */
    public String m113060n() {
        return f105542c.getString(f105551l, null);
    }

    /* renamed from: o */
    public String m113061o() {
        return f105542c.getString(f105556q, null);
    }

    /* renamed from: p */
    public String m113062p() {
        return f105542c.getString(f105555p, null);
    }

    /* renamed from: q */
    public boolean m113063q() {
        if (this.f105557a != 0) {
            return true;
        }
        return f105542c.contains(f105549j);
    }

    @SuppressLint({"CommitPrefEdits"})
    private C28122a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f105541b, 0);
        f105542c = sharedPreferences;
        f105543d = sharedPreferences.edit();
    }

    /* renamed from: a */
    public void m113034a(long j11) {
        f105543d.putLong(f105547h, j11);
        f105543d.commit();
    }

    /* renamed from: b */
    public void m113040b(long j11) {
        f105543d.putLong(f105548i, j11);
        f105543d.commit();
    }

    /* renamed from: r */
    public void m113064r() {
        if (m113063q()) {
            this.f105557a = 0L;
            f105543d.remove(f105549j);
            f105543d.commit();
        }
    }

    /* renamed from: a */
    public String m113032a() {
        return f105542c.getString(f105546g, "");
    }

    /* renamed from: b */
    public long m113039b() {
        return f105542c.getLong(f105547h, -1L);
    }

    /* renamed from: c */
    public void m113044c(String str) {
        f105543d.putString("debugAppkey", str);
        f105543d.commit();
    }

    /* renamed from: a */
    public void m113037a(String str, String str2) {
        if (str == null && str2 == null) {
            f105543d.remove("debugIM");
            f105543d.remove("debugRest");
        } else {
            f105543d.putString("debugIM", str);
            f105543d.putString("debugRest", str2);
        }
        f105543d.commit();
    }

    /* renamed from: a */
    public void m113038a(boolean z11) {
        f105543d.putString("debugMode", String.valueOf(z11));
        f105543d.commit();
    }

    /* renamed from: a */
    public void m113035a(EMPushType eMPushType, String str) {
        f105543d.putString(f105554o + eMPushType.toString(), str);
        f105543d.commit();
    }

    /* renamed from: a */
    public String m113033a(EMPushType eMPushType) {
        return f105542c.getString(f105554o + eMPushType.toString(), null);
    }
}
