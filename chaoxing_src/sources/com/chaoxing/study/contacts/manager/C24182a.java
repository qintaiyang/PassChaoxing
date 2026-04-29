package com.chaoxing.study.contacts.manager;

import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24182a {
    /* renamed from: a */
    public static ArrayList<ContactsDepartmentInfo> m98417a() {
        return m98418b(false);
    }

    /* renamed from: e */
    public static void m98421e() {
        m98418b(true);
    }

    /* renamed from: b */
    public static ArrayList<ContactsDepartmentInfo> m98418b(boolean removeCache) {
        return (ArrayList) C24186e.m98488f().m98493e("selectedContactsDepartmentInfoCache", removeCache);
    }

    /* renamed from: c */
    public static void m98419c(ArrayList<ContactsDepartmentInfo> list) {
        m98420d(list, 900000);
    }

    /* renamed from: d */
    public static void m98420d(ArrayList<ContactsDepartmentInfo> list, int keep) {
        C24186e.m98488f().m98490b("selectedContactsDepartmentInfoCache", list, keep);
    }
}
