package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.flower.UserFlowerData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ValidateMsgInfo implements Parcelable {
    public static final Parcelable.Creator<ValidateMsgInfo> CREATOR = new C24135a();
    private String alias;

    /* renamed from: id */
    private String f90737id;
    private long inserttime;
    private String msg;
    private String other;
    private String othername;
    private String otherschoolid;
    private String otherschoolname;
    private String pic;
    private String receiver;
    private String sender;
    private int status;
    private UserFlowerData userFlowerData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ValidateMsgInfo$a */
    public class C24135a implements Parcelable.Creator<ValidateMsgInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ValidateMsgInfo createFromParcel(Parcel source) {
            return new ValidateMsgInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ValidateMsgInfo[] newArray(int size) {
            return new ValidateMsgInfo[size];
        }
    }

    public ValidateMsgInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ValidateMsgInfo(Parcel in2) {
        this.f90737id = in2.readString();
        this.sender = in2.readString();
        this.receiver = in2.readString();
        this.msg = in2.readString();
        this.status = in2.readInt();
        this.inserttime = in2.readLong();
        this.alias = in2.readString();
        this.pic = in2.readString();
        this.other = in2.readString();
        this.othername = in2.readString();
        this.otherschoolid = in2.readString();
        this.otherschoolname = in2.readString();
        this.userFlowerData = (UserFlowerData) in2.readParcelable(UserFlowerData.class.getClassLoader());
    }

    public String getAlias() {
        return this.alias;
    }

    public String getId() {
        return this.f90737id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getOther() {
        return this.other;
    }

    public String getOthername() {
        return this.othername;
    }

    public String getOtherschoolid() {
        return this.otherschoolid;
    }

    public String getOtherschoolname() {
        return this.otherschoolname;
    }

    public String getPic() {
        return this.pic;
    }

    public String getReceiver() {
        return this.receiver;
    }

    public String getSender() {
        return this.sender;
    }

    public int getStatus() {
        return this.status;
    }

    public UserFlowerData getUserFlowerData() {
        return this.userFlowerData;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void setId(String id2) {
        this.f90737id = id2;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setOther(String other) {
        this.other = other;
    }

    public void setOthername(String othername) {
        this.othername = othername;
    }

    public void setOtherschoolid(String otherschoolid) {
        this.otherschoolid = otherschoolid;
    }

    public void setOtherschoolname(String otherschoolname) {
        this.otherschoolname = otherschoolname;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setUserFlowerData(UserFlowerData userFlowerData) {
        this.userFlowerData = userFlowerData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f90737id);
        dest.writeString(this.sender);
        dest.writeString(this.receiver);
        dest.writeString(this.msg);
        dest.writeInt(this.status);
        dest.writeLong(this.inserttime);
        dest.writeString(this.alias);
        dest.writeString(this.pic);
        dest.writeString(this.other);
        dest.writeString(this.othername);
        dest.writeString(this.otherschoolid);
        dest.writeString(this.otherschoolname);
        dest.writeParcelable(this.userFlowerData, flags);
    }
}
