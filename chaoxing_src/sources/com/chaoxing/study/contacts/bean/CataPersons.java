package com.chaoxing.study.contacts.bean;

import android.text.TextUtils;
import com.chaoxing.study.contacts.ContactPersonInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CataPersons implements Serializable {
    private List<ContactPersonInfo> innerUsers;
    private List<ContactPersonInfo> otherUsers;
    private List<ContactPersonInfo> ownerUsers;

    public void updateCata() {
        List<ContactPersonInfo> list = this.innerUsers;
        if (list != null) {
            Iterator<ContactPersonInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().setCata(1);
            }
        }
        List<ContactPersonInfo> list2 = this.ownerUsers;
        if (list2 != null) {
            Iterator<ContactPersonInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().setCata(2);
            }
        }
        List<ContactPersonInfo> list3 = this.otherUsers;
        if (list3 != null) {
            Iterator<ContactPersonInfo> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().setCata(4);
            }
        }
    }

    public List<ContactPersonInfo> getAllUserList() {
        ArrayList arrayList = new ArrayList();
        List<ContactPersonInfo> list = this.innerUsers;
        if (list != null) {
            arrayList.addAll(list);
        }
        List<ContactPersonInfo> list2 = this.ownerUsers;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        List<ContactPersonInfo> list3 = this.otherUsers;
        if (list3 != null) {
            arrayList.addAll(list3);
        }
        return arrayList;
    }

    public List<ContactPersonInfo> getInnerUsers() {
        return this.innerUsers;
    }

    public List<ContactPersonInfo> getOtherUsers() {
        return this.otherUsers;
    }

    public List<ContactPersonInfo> getOwnerUsers() {
        return this.ownerUsers;
    }

    public void setInnerUsers(List<ContactPersonInfo> innerUsers) {
        this.innerUsers = innerUsers;
    }

    public void setOtherUsers(List<ContactPersonInfo> otherUsers) {
        this.otherUsers = otherUsers;
    }

    public void setOwnerUsers(List<ContactPersonInfo> ownerUsers) {
        this.ownerUsers = ownerUsers;
    }

    public void updateCata(String fid) {
        List<ContactPersonInfo> list = this.innerUsers;
        if (list != null) {
            for (ContactPersonInfo contactPersonInfo : list) {
                if (TextUtils.equals("-1", fid)) {
                    contactPersonInfo.setCata(2);
                } else {
                    contactPersonInfo.setCata(1);
                }
            }
        }
        List<ContactPersonInfo> list2 = this.ownerUsers;
        if (list2 != null) {
            Iterator<ContactPersonInfo> it = list2.iterator();
            while (it.hasNext()) {
                it.next().setCata(2);
            }
        }
        List<ContactPersonInfo> list3 = this.otherUsers;
        if (list3 != null) {
            Iterator<ContactPersonInfo> it2 = list3.iterator();
            while (it2.hasNext()) {
                it2.next().setCata(4);
            }
        }
    }
}
