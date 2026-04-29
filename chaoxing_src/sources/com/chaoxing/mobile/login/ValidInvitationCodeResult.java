package com.chaoxing.mobile.login;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ValidInvitationCodeResult implements Serializable {
    private String accountkey;
    private int bizType;
    private String des;
    private String field;
    private String invitecode;
    private int loginid;
    private String newdxfid;
    private int newfid;
    private String newfname;
    private ValidateCodeParams params;
    private int toolbarType;
    private String url;

    public void setInvitecode() {
        this.invitecode = this.invitecode;
    }

    public String getAccountkey() {
        return this.accountkey;
    }

    public int getBizType() {
        return this.bizType;
    }

    public String getDes() {
        return this.des;
    }

    public String getField() {
        return this.field;
    }

    public String getInvitecode() {
        return this.invitecode;
    }

    public int getLoginid() {
        return this.loginid;
    }

    public String getNewdxfid() {
        return this.newdxfid;
    }

    public int getNewfid() {
        return this.newfid;
    }

    public String getNewfname() {
        return this.newfname;
    }

    public ValidateCodeParams getParams() {
        return this.params;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAccountkey(String accountkey) {
        this.accountkey = accountkey;
    }

    public void setBizType(int bizType) {
        this.bizType = bizType;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public void setField(String field) {
        this.field = field;
    }

    public void setInvitecode(String invitecode) {
        this.invitecode = invitecode;
    }

    public void setLoginid(int loginid) {
        this.loginid = loginid;
    }

    public void setNewdxfid(String newdxfid) {
        this.newdxfid = newdxfid;
    }

    public void setNewfid(int newfid) {
        this.newfid = newfid;
    }

    public void setNewfname(String newfname) {
        this.newfname = newfname;
    }

    public void setParams(ValidateCodeParams params) {
        this.params = params;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
