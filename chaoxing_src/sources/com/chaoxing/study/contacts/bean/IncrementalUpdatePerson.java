package com.chaoxing.study.contacts.bean;

import com.chaoxing.study.contacts.ContactPersonInfo;
import java.io.Serializable;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class IncrementalUpdatePerson implements Serializable {
    private String category;
    private int deptid;
    private int fid;
    private String ppath;
    private String puid;
    private String puids;
    private int rootDeptid;
    private String type;
    private String uid;
    private String uids;
    private ContactPersonInfo user;
    private Map<String, ContactPersonInfo> users;

    public String getCategory() {
        return this.category;
    }

    public int getDeptid() {
        return this.deptid;
    }

    public int getFid() {
        return this.fid;
    }

    public String getPpath() {
        return this.ppath;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getPuids() {
        return this.puids;
    }

    public int getRootDeptid() {
        return this.rootDeptid;
    }

    public String getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUids() {
        return this.uids;
    }

    public ContactPersonInfo getUser() {
        return this.user;
    }

    public Map<String, ContactPersonInfo> getUsers() {
        return this.users;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setPpath(String pPpath) {
        this.ppath = pPpath;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setPuids(String puids) {
        this.puids = puids;
    }

    public void setRootDeptid(int rootDeptid) {
        this.rootDeptid = rootDeptid;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUids(String uids) {
        this.uids = uids;
    }

    public void setUser(ContactPersonInfo user) {
        this.user = user;
    }

    public void setUsers(Map<String, ContactPersonInfo> users) {
        this.users = users;
    }
}
