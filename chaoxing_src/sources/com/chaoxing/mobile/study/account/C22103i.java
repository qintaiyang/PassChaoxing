package com.chaoxing.mobile.study.account;

import ae.C0133a;
import android.content.Context;
import ax.C2815a;
import com.google.gson.Gson;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22103i {

    /* renamed from: a */
    public static final String f81556a = "login";

    /* renamed from: b */
    public static final String f81557b = "login_records";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.i$a */
    public class a extends C2815a<ArrayList<AccountRecord>> {
    }

    /* renamed from: a */
    public static void m88052a(Context context, AccountRecord record) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, record);
        SharedPreferencesC32779b.m133260k(context, "login").m133264h().edit().putString(f81557b, new Gson().m107913D(arrayList)).apply();
        SharedPreferencesC32779b.m133260k(context, "login").edit().remove(f81557b).apply();
    }

    /* renamed from: b */
    public static List<AccountRecord> m88053b(Context context) {
        String string = SharedPreferencesC32779b.m133260k(context, "login").m133264h().getString(f81557b, null);
        if (string == null) {
            string = SharedPreferencesC32779b.m133260k(context, "login").getString(f81557b, null);
        }
        List<AccountRecord> list = C33960f.m137137m(string) ? (List) C0133a.m638c(string, new a().m2969g()) : null;
        return list == null ? new ArrayList() : list;
    }

    /* renamed from: c */
    public static List<AccountRecord> m88054c(Context context) {
        ArrayList arrayList = new ArrayList();
        for (AccountRecord accountRecord : m88053b(context)) {
            if (m88055d(accountRecord.getAccount())) {
                arrayList.add(accountRecord);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static void m88056e(Context context) {
        SharedPreferencesC32779b.m133260k(context, "login").m133264h().edit().remove(f81557b).apply();
    }

    /* renamed from: d */
    public static boolean m88055d(String account) throws NumberFormatException {
        long j11;
        if (C33960f.m137127c(account) || account.trim().length() != 11) {
            return false;
        }
        try {
            j11 = Long.parseLong(account.trim());
        } catch (Exception unused) {
            j11 = 0;
        }
        if (j11 <= 0) {
            return false;
        }
        return true;
    }
}
