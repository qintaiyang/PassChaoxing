package com.chaoxing.mobile.chat.manager;

import android.os.Bundle;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8766q {
    /* renamed from: a */
    public static ArrayList<ContactPersonInfo> m33719a(Bundle args) {
        return args == null ? new ArrayList<>() : m33720b(args.getParcelableArrayList("selectedItems"), args.getParcelableArrayList("selectedPersonItems"));
    }

    /* renamed from: b */
    public static ArrayList<ContactPersonInfo> m33720b(List<ConversationInfo> listGroup, List<ContactPersonInfo> listPerson) {
        HashSet hashSet = new HashSet();
        if (listGroup != null) {
            for (int i11 = 0; i11 < listGroup.size(); i11++) {
                EMGroup eMGroupM33298n0 = C8717g0.m33298n0(listGroup.get(i11).getId());
                if (eMGroupM33298n0 != null) {
                    ArrayList arrayList = new ArrayList(eMGroupM33298n0.getAdminList());
                    arrayList.addAll(eMGroupM33298n0.getMembers());
                    if (arrayList.size() > 0) {
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                            contactPersonInfo.setUid((String) arrayList.get(i12));
                            hashSet.add(contactPersonInfo);
                        }
                    }
                }
            }
        }
        if (listPerson != null) {
            hashSet.addAll(listPerson);
        }
        return new ArrayList<>(hashSet);
    }
}
