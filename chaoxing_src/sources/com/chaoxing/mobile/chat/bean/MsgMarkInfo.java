package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgMarkInfo implements Parcelable {
    public static final Parcelable.Creator<MsgMarkInfo> CREATOR = new C8599a();
    private boolean isMarkShow;
    private String keyword;
    private String msgId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MsgMarkInfo$a */
    public class C8599a implements Parcelable.Creator<MsgMarkInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MsgMarkInfo createFromParcel(Parcel source) {
            return new MsgMarkInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsgMarkInfo[] newArray(int size) {
            return new MsgMarkInfo[size];
        }
    }

    public MsgMarkInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MsgMarkInfo(Parcel in2) {
        this.isMarkShow = in2.readByte() != 0;
        this.keyword = in2.readString();
        this.msgId = in2.readString();
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public boolean isMarkShow() {
        return this.isMarkShow;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setMarkShow(boolean markShow) {
        this.isMarkShow = markShow;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isMarkShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.keyword);
        parcel.writeString(this.msgId);
    }
}
