package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitLimit implements Parcelable {
    public static final Parcelable.Creator<UnitLimit> CREATOR = new C8609a();
    private int msgNum;
    private String msgNumMsg;
    private int msgNumTime;
    private int msgPerson;
    private String msgPersonMsg;
    private int msgPersonTime;
    private int msgQR;
    private String msgQRMsg;
    private int msgQRTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.UnitLimit$a */
    public class C8609a implements Parcelable.Creator<UnitLimit> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitLimit createFromParcel(Parcel in2) {
            return new UnitLimit(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitLimit[] newArray(int size) {
            return new UnitLimit[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMsgNum() {
        return this.msgNum;
    }

    public String getMsgNumMsg() {
        return this.msgNumMsg;
    }

    public int getMsgNumTime() {
        return this.msgNumTime;
    }

    public int getMsgPerson() {
        return this.msgPerson;
    }

    public String getMsgPersonMsg() {
        return this.msgPersonMsg;
    }

    public int getMsgPersonTime() {
        return this.msgPersonTime;
    }

    public int getMsgQR() {
        return this.msgQR;
    }

    public String getMsgQRMsg() {
        return this.msgQRMsg;
    }

    public int getMsgQRTime() {
        return this.msgQRTime;
    }

    public void setMsgNum(int msgNum) {
        this.msgNum = msgNum;
    }

    public void setMsgNumMsg(String msgNumMsg) {
        this.msgNumMsg = msgNumMsg;
    }

    public void setMsgNumTime(int msgNumTime) {
        this.msgNumTime = msgNumTime;
    }

    public void setMsgPerson(int msgPerson) {
        this.msgPerson = msgPerson;
    }

    public void setMsgPersonMsg(String msgPersonMsg) {
        this.msgPersonMsg = msgPersonMsg;
    }

    public void setMsgPersonTime(int msgPersonTime) {
        this.msgPersonTime = msgPersonTime;
    }

    public void setMsgQR(int msgQR) {
        this.msgQR = msgQR;
    }

    public void setMsgQRMsg(String msgQRMsg) {
        this.msgQRMsg = msgQRMsg;
    }

    public void setMsgQRTime(int msgQRTime) {
        this.msgQRTime = msgQRTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.msgNum);
        dest.writeInt(this.msgNumTime);
        dest.writeString(this.msgNumMsg);
        dest.writeInt(this.msgPerson);
        dest.writeString(this.msgPersonMsg);
        dest.writeInt(this.msgPersonTime);
        dest.writeInt(this.msgQR);
        dest.writeString(this.msgQRMsg);
        dest.writeInt(this.msgQRTime);
    }

    public UnitLimit(Parcel in2) {
        this.msgNum = in2.readInt();
        this.msgNumTime = in2.readInt();
        this.msgNumMsg = in2.readString();
        this.msgPerson = in2.readInt();
        this.msgPersonMsg = in2.readString();
        this.msgPersonTime = in2.readInt();
        this.msgQR = in2.readInt();
        this.msgQRMsg = in2.readString();
        this.msgQRTime = in2.readInt();
    }
}
