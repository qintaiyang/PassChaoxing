package p790ns;

import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24186e;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ns.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38006a {
    /* renamed from: a */
    public static ArrayList<ContactPersonInfo> m156579a() {
        return m156580b(false);
    }

    /* renamed from: e */
    public static void m156583e() {
        m156580b(true);
    }

    /* renamed from: b */
    public static ArrayList<ContactPersonInfo> m156580b(boolean removeCache) {
        return (ArrayList) C24186e.m98488f().m98493e("selectedMyAttentionItemsCache", removeCache);
    }

    /* renamed from: c */
    public static void m156581c(ArrayList<ContactPersonInfo> list) {
        m156582d(list, 900000);
    }

    /* renamed from: d */
    public static void m156582d(ArrayList<ContactPersonInfo> list, int keep) {
        C24186e.m98488f().m98490b("selectedMyAttentionItemsCache", list, keep);
    }
}
