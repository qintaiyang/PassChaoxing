package com.chaoxing.study.contacts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24173f {
    /* renamed from: b */
    public static List<ContactPersonInfo> m98388b(List<ContactPersonGroup> listGroup) {
        ArrayList arrayList = new ArrayList();
        if (listGroup != null) {
            Iterator<ContactPersonGroup> it = listGroup.iterator();
            while (it.hasNext()) {
                Iterator<ContactPersonInfo> it2 = it.next().getPersonList().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static ArrayList<ContactPersonGroup> m98389c(List<ContactPersonInfo> personList) {
        ArrayList<ContactPersonGroup> arrayList = new ArrayList<>();
        for (ContactPersonInfo contactPersonInfo : personList) {
            String headPinyin = contactPersonInfo.getHeadPinyin();
            ContactPersonGroup contactPersonGroupM98387a = m98387a(arrayList, headPinyin);
            if (contactPersonGroupM98387a == null) {
                contactPersonGroupM98387a = new ContactPersonGroup(headPinyin);
                arrayList.add(contactPersonGroupM98387a);
            }
            contactPersonGroupM98387a.addPersonInfo(contactPersonInfo);
        }
        Iterator<ContactPersonGroup> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().sortPersonInfo();
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public static ContactPersonGroup m98387a(ArrayList<ContactPersonGroup> listGroup, String headPinyin) {
        Iterator<ContactPersonGroup> it = listGroup.iterator();
        while (it.hasNext()) {
            ContactPersonGroup next = it.next();
            if (headPinyin.equals(next.getHeadPinyin())) {
                return next;
            }
        }
        return null;
    }
}
