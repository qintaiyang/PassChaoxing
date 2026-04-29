package com.chaoxing.study.contacts.bean;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TRoleInfoDataList<T> extends TRoleGroupDataList<T> implements Serializable {
    private List<T> roleList;

    public List<T> getRoleList() {
        return this.roleList;
    }

    public void setRoleList(List<T> roleList) {
        this.roleList = roleList;
    }
}
