package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CustomerServiceInfo implements Parcelable {
    public static final Parcelable.Creator<CustomerServiceInfo> CREATOR = new C8576a();
    private String avatar;
    private String channel;
    private String cvsMsgNum;
    private String cvsNum;
    private String disable;

    /* renamed from: id */
    private String f28154id;
    private String isSelect;
    private String qaNum;
    private String qfx;
    private String qkg;
    private String robotId;
    private String robotName;
    private String robotNickname;
    private String robotTitle;
    private String robotUid;
    private String unitId;
    private String visitorNum;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.CustomerServiceInfo$a */
    public class C8576a implements Parcelable.Creator<CustomerServiceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CustomerServiceInfo createFromParcel(Parcel in2) {
            return new CustomerServiceInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomerServiceInfo[] newArray(int size) {
            return new CustomerServiceInfo[size];
        }
    }

    public CustomerServiceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        CustomerServiceInfo customerServiceInfo = (CustomerServiceInfo) o11;
        return TextUtils.equals(this.robotId, customerServiceInfo.robotId) || TextUtils.equals(this.robotUid, customerServiceInfo.robotUid);
    }

    public CustomerServiceInfo(Parcel in2) {
        this.f28154id = in2.readString();
        this.robotId = in2.readString();
        this.robotNickname = in2.readString();
        this.robotName = in2.readString();
        this.robotTitle = in2.readString();
        this.avatar = in2.readString();
        this.channel = in2.readString();
        this.robotUid = in2.readString();
        this.visitorNum = in2.readString();
        this.cvsNum = in2.readString();
        this.cvsMsgNum = in2.readString();
        this.qaNum = in2.readString();
        this.unitId = in2.readString();
        this.disable = in2.readString();
        this.isSelect = in2.readString();
        this.qkg = in2.readString();
        this.qfx = in2.readString();
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getCvsMsgNum() {
        return this.cvsMsgNum;
    }

    public String getCvsNum() {
        return this.cvsNum;
    }

    public String getDisable() {
        return this.disable;
    }

    public String getId() {
        return this.f28154id;
    }

    public String getIsSelect() {
        return this.isSelect;
    }

    public String getQaNum() {
        return this.qaNum;
    }

    public String getQfx() {
        return this.qfx;
    }

    public String getQkg() {
        return this.qkg;
    }

    public String getRobotId() {
        return this.robotId;
    }

    public String getRobotName() {
        return this.robotName;
    }

    public String getRobotNickname() {
        return this.robotNickname;
    }

    public String getRobotTitle() {
        return this.robotTitle;
    }

    public String getRobotUid() {
        return this.robotUid;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public String getVisitorNum() {
        return this.visitorNum;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setCvsMsgNum(String cvsMsgNum) {
        this.cvsMsgNum = cvsMsgNum;
    }

    public void setCvsNum(String cvsNum) {
        this.cvsNum = cvsNum;
    }

    public void setDisable(String disable) {
        this.disable = disable;
    }

    public void setId(String id2) {
        this.f28154id = id2;
    }

    public void setIsSelect(String isSelect) {
        this.isSelect = isSelect;
    }

    public void setQaNum(String qaNum) {
        this.qaNum = qaNum;
    }

    public void setQfx(String qfx) {
        this.qfx = qfx;
    }

    public void setQkg(String qkg) {
        this.qkg = qkg;
    }

    public void setRobotId(String robotId) {
        this.robotId = robotId;
    }

    public void setRobotName(String robotName) {
        this.robotName = robotName;
    }

    public void setRobotNickname(String robotNickname) {
        this.robotNickname = robotNickname;
    }

    public void setRobotTitle(String robotTitle) {
        this.robotTitle = robotTitle;
    }

    public void setRobotUid(String robotUid) {
        this.robotUid = robotUid;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setVisitorNum(String visitorNum) {
        this.visitorNum = visitorNum;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28154id);
        dest.writeString(this.robotId);
        dest.writeString(this.robotNickname);
        dest.writeString(this.robotName);
        dest.writeString(this.robotTitle);
        dest.writeString(this.avatar);
        dest.writeString(this.channel);
        dest.writeString(this.robotUid);
        dest.writeString(this.visitorNum);
        dest.writeString(this.cvsNum);
        dest.writeString(this.cvsMsgNum);
        dest.writeString(this.qaNum);
        dest.writeString(this.unitId);
        dest.writeString(this.disable);
        dest.writeString(this.isSelect);
        dest.writeString(this.qkg);
        dest.writeString(this.qfx);
    }
}
