package com.chaoxing.mobile.resource.flower;

import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21122e {
    /* renamed from: a */
    public static String m83445a(List<String> puidList) {
        String str = "";
        if (puidList == null) {
            return "";
        }
        Iterator<String> it = puidList.iterator();
        while (it.hasNext()) {
            str = str + it.next() + ",";
        }
        return !C33960f.m137127c(str) ? str.substring(0, str.length() - 1) : str;
    }

    /* renamed from: b */
    public static String m83446b(List<ContactPersonInfo> persons) {
        String str = "";
        if (persons == null) {
            return "";
        }
        for (ContactPersonInfo contactPersonInfo : persons) {
            if (!C33960f.m137127c(contactPersonInfo.getPuid())) {
                str = str + contactPersonInfo.getPuid() + ",";
            }
        }
        return !C33960f.m137127c(str) ? str.substring(0, str.length() - 1) : str;
    }

    /* renamed from: c */
    public static void m83447c(List<ContactPersonInfo> mListData, List<UserFlower> listFlowerData) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList(mListData);
        for (UserFlower userFlower : listFlowerData) {
            for (ContactPersonInfo contactPersonInfo : arrayList) {
                if (C26117w.m106852d(contactPersonInfo.getUid(), userFlower.getUid()) || C26117w.m106852d(contactPersonInfo.getPuid(), userFlower.getPuid())) {
                    if (C26117w.m106865q(contactPersonInfo.getPuid())) {
                        contactPersonInfo.setPuid(userFlower.getPuid());
                    }
                    if (C26117w.m106865q(contactPersonInfo.getUid())) {
                        contactPersonInfo.setUid(userFlower.getUid());
                    }
                    contactPersonInfo.setUserFlowerData(userFlower.getCount());
                }
            }
        }
    }
}
