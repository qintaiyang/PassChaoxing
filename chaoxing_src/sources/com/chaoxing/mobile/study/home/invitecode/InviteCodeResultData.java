package com.chaoxing.mobile.study.home.invitecode;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.login.ValidateCodeParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeResultData implements Parcelable {
    public static final Parcelable.Creator<InviteCodeResultData> CREATOR = new C22158a();
    private int abandonFlag;
    private String accountkey;
    private int bizType;
    private String des;
    private String field;
    private InviteCode homeConfig;
    private String invitecode;
    private int loginid;
    private String newdxfid;
    private int newfid;
    private String newfname;
    private ValidateCodeParams params;
    private int toolbarType;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeResultData$a */
    public class C22158a implements Parcelable.Creator<InviteCodeResultData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteCodeResultData createFromParcel(Parcel source) {
            return new InviteCodeResultData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InviteCodeResultData[] newArray(int size) {
            return new InviteCodeResultData[size];
        }
    }

    public InviteCodeResultData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InviteCodeResultData(Parcel in2) {
        this.homeConfig = (InviteCode) in2.readParcelable(InviteCode.class.getClassLoader());
        this.accountkey = in2.readString();
        this.invitecode = in2.readString();
        this.loginid = in2.readInt();
        this.newdxfid = in2.readString();
        this.newfid = in2.readInt();
        this.newfname = in2.readString();
        this.des = in2.readString();
        this.field = in2.readString();
        this.url = in2.readString();
        this.abandonFlag = in2.readInt();
        this.toolbarType = in2.readInt();
        this.bizType = in2.readInt();
        this.params = (ValidateCodeParams) in2.readParcelable(ValidateCodeParams.class.getClassLoader());
    }

    public int getAbandonFlag() {
        return this.abandonFlag;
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

    public InviteCode getHomeConfig() {
        return this.homeConfig;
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

    public void setAbandonFlag(int abandonFlag) {
        this.abandonFlag = abandonFlag;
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

    public void setHomeConfig(InviteCode homeConfig) {
        this.homeConfig = homeConfig;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.homeConfig, flags);
        dest.writeString(this.accountkey);
        dest.writeString(this.invitecode);
        dest.writeInt(this.loginid);
        dest.writeString(this.newdxfid);
        dest.writeInt(this.newfid);
        dest.writeString(this.newfname);
        dest.writeString(this.des);
        dest.writeString(this.field);
        dest.writeString(this.url);
        dest.writeInt(this.abandonFlag);
        dest.writeInt(this.toolbarType);
        dest.writeInt(this.bizType);
        dest.writeParcelable(this.params, flags);
    }
}
