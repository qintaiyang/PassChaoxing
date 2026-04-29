package com.chaoxing.mobile.notify.bean;

import com.chaoxing.study.contacts.ContactPersonInfo;
import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeDetailsPersonnel implements Serializable {
    private ArrayList<NoticePersonnelInfo> datas;
    private ArrayList<NoticePersonnelInfo> tocc;
    private ArrayList<ContactPersonInfo> users;

    public ArrayList<NoticePersonnelInfo> getDatas() {
        return this.datas;
    }

    public ArrayList<NoticePersonnelInfo> getTocc() {
        return this.tocc;
    }

    public ArrayList<ContactPersonInfo> getUsers() {
        return this.users;
    }

    public void setDatas(ArrayList<NoticePersonnelInfo> datas) {
        this.datas = datas;
    }

    public void setTocc(ArrayList<NoticePersonnelInfo> tocc) {
        this.tocc = tocc;
    }

    public void setUsers(ArrayList<ContactPersonInfo> users) {
        this.users = users;
    }
}
