package com.chaoxing.study.account;

import ae.C0133a;
import android.content.Context;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.MsInfo;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33966l;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24061c {

    /* renamed from: a */
    public static final String f90633a = "lib_account";

    /* renamed from: b */
    public static final String f90634b = "account_puid";

    /* renamed from: c */
    public static final String f90635c = "account_json";

    /* renamed from: d */
    public static final String f90636d = "microservice_account_json_";

    /* renamed from: e */
    public static final String f90637e = "last_login_time";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.c$a */
    public class a implements InterfaceC33966l<Account> {

        /* renamed from: a */
        public final /* synthetic */ String f90638a;

        public a(String str) {
            this.f90638a = str;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Account run() throws Throwable {
            return (Account) C0133a.m637b(this.f90638a, Account.class);
        }
    }

    /* renamed from: a */
    public static void m98072a(Context context) {
        SharedPreferencesC32779b.m133260k(context, f90633a).edit().clear().apply();
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().clear().apply();
    }

    /* renamed from: b */
    public static void m98073b(Context context) {
        SharedPreferencesC32779b.m133260k(context, f90633a).edit().remove(f90634b).apply();
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().remove(f90634b).apply();
    }

    /* renamed from: c */
    public static void m98074c(Context context) {
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().remove(f90637e).apply();
    }

    /* renamed from: d */
    public static void m98075d(Context context, String str) {
        SharedPreferencesC32779b.m133260k(context, f90633a).edit().remove(f90636d + str).apply();
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().remove(f90636d + str).apply();
    }

    /* renamed from: g */
    public static String m98078g(Context context) {
        String string = SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().getString(f90635c, null);
        return string != null ? string : SharedPreferencesC32779b.m133260k(context, f90633a).getString(f90635c, null);
    }

    /* renamed from: h */
    public static String m98079h(Context context) {
        String string = SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().getString(f90634b, null);
        return string != null ? string : SharedPreferencesC32779b.m133260k(context, f90633a).getString(f90634b, null);
    }

    /* renamed from: i */
    public static MsInfo m98080i(Context context, String str) {
        String string = SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().getString(f90636d + str, null);
        if (string == null) {
            string = SharedPreferencesC32779b.m133260k(context, f90633a).getString(f90636d + str, null);
        }
        MsInfo msInfo = C33960f.m137137m(string) ? (MsInfo) C0133a.m637b(string, MsInfo.class) : null;
        return msInfo == null ? new MsInfo() : msInfo;
    }

    /* renamed from: j */
    public static long m98081j(Context context) {
        return SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().getLong(f90637e, 0L);
    }

    /* renamed from: k */
    public static void m98082k(Context context, String str) {
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().putString(f90635c, str).apply();
        SharedPreferencesC32779b.m133260k(context, f90633a).edit().remove(f90635c).apply();
    }

    /* renamed from: l */
    public static void m98083l(Context context, String str) {
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().putString(f90634b, str).apply();
        SharedPreferencesC32779b.m133260k(context, f90633a).edit().remove(f90634b).apply();
    }

    /* renamed from: m */
    public static void m98084m(Context context, long j11) {
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().putLong(f90637e, j11).apply();
    }

    /* renamed from: n */
    public static void m98085n(Context context, String str, String str2) {
        SharedPreferencesC32779b.m133260k(context, f90633a).m133264h().edit().putString(f90636d + str, str2).apply();
        SharedPreferencesC32779b.m133260k(context, f90633a).edit().remove(f90636d + str).apply();
    }

    /* renamed from: e */
    public static Account m98076e(Context context) {
        return m98077f(m98078g(context));
    }

    /* renamed from: f */
    public static Account m98077f(String str) {
        if (C33960f.m137127c(str)) {
            return null;
        }
        return (Account) C33968n.m137220a(null, new a(str));
    }
}
