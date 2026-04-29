package com.chaoxing.study.contacts;

import com.chaoxing.android.log.C6335d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24178k {

    /* renamed from: a */
    public static final String f90982a = "ContactsPersonHelper";

    /* renamed from: b */
    public static C24178k f90983b;

    /* renamed from: b */
    public static C24178k m98396b() {
        if (f90983b == null) {
            f90983b = new C24178k();
        }
        return f90983b;
    }

    /* renamed from: a */
    public ArrayList<ContactPersonGroup> m98397a(List<ContactPersonInfo> list_person, boolean isGroupByLetter) {
        ArrayList<ContactPersonGroup> arrayList = new ArrayList<>();
        if (isGroupByLetter) {
            arrayList.addAll(C24173f.m98389c(list_person));
        } else {
            ContactPersonGroup contactPersonGroup = new ContactPersonGroup((String) null);
            contactPersonGroup.setPersonList(new ArrayList<>(list_person));
            arrayList.add(contactPersonGroup);
        }
        C6335d.m22919d().m23008u().mo22909i(f90982a, "getContactPersonGroups lt=" + arrayList.size() + ",is=" + isGroupByLetter);
        return arrayList;
    }
}
