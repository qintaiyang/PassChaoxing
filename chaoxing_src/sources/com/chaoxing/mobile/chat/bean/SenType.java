package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenType implements Parcelable {
    public static final Parcelable.Creator<SenType> CREATOR = new C8607a();

    /* renamed from: id */
    private int f28170id;
    private String msg;
    private List<MsgHref> msgHref;
    private String uuid;
    private String value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.SenType$a */
    public class C8607a implements Parcelable.Creator<SenType> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenType createFromParcel(Parcel source) {
            return new SenType(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenType[] newArray(int size) {
            return new SenType[size];
        }
    }

    public SenType() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SenType(Parcel in2) {
        this.f28170id = in2.readInt();
        this.msg = in2.readString();
        this.uuid = in2.readString();
        this.value = in2.readString();
        this.msgHref = in2.createTypedArrayList(MsgHref.CREATOR);
    }

    public int getId() {
        return this.f28170id;
    }

    public String getMsg() {
        return this.msg;
    }

    public List<MsgHref> getMsgHref() {
        return this.msgHref;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getValue() {
        return this.value;
    }

    public void setId(int id2) {
        this.f28170id = id2;
    }

    public void setMsg(String pMsg) {
        this.msg = pMsg;
    }

    public void setMsgHref(List<MsgHref> pMsgHref) {
        this.msgHref = pMsgHref;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28170id);
        dest.writeString(this.msg);
        dest.writeString(this.uuid);
        dest.writeString(this.value);
        dest.writeTypedList(this.msgHref);
    }

    public void readFromParcel(Parcel source) {
        this.f28170id = source.readInt();
        this.msg = source.readString();
        this.uuid = source.readString();
        this.value = source.readString();
        this.msgHref = source.createTypedArrayList(MsgHref.CREATOR);
    }
}
