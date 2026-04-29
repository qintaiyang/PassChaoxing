package com.chaoxing.study.account.old;

import ae.C0133a;
import android.content.Context;
import ax.C2815a;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.old.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24100a {

    /* renamed from: a */
    public static final String f90675a = "local_cookie";

    /* renamed from: b */
    public static final String f90676b = "cookie_domain_";

    /* renamed from: c */
    public static final String f90677c = "chaoxing.com";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.old.a$a */
    public class a extends C2815a<LinkedHashMap<String, String>> {
    }

    /* renamed from: a */
    public static void m98155a(Context context) {
        SharedPreferencesC32779b.m133260k(context, f90675a).edit().clear().apply();
    }

    /* renamed from: b */
    public static List<String> m98156b(Context context) {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList = new ArrayList();
        try {
            String string = SharedPreferencesC32779b.m133260k(context, f90675a).getString("cookie_domain_chaoxing.com", null);
            if (C33960f.m137137m(string) && (linkedHashMap = (LinkedHashMap) C0133a.m638c(string, new a().m2969g())) != null) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }
}
