package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgReadUserInfo implements Parcelable {
    public static final Parcelable.Creator<MsgReadUserInfo> CREATOR = new C8600a();
    private String fromPuid;
    private String fromUid;
    private long time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MsgReadUserInfo$a */
    public class C8600a implements Parcelable.Creator<MsgReadUserInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MsgReadUserInfo createFromParcel(Parcel source) {
            return new MsgReadUserInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsgReadUserInfo[] newArray(int size) {
            return new MsgReadUserInfo[size];
        }
    }

    public MsgReadUserInfo() {
        this.time = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFromPuid() {
        return this.fromPuid;
    }

    public String getFromUid() {
        return this.fromUid;
    }

    public long getTime() {
        return this.time;
    }

    public void setFromPuid(String fromPuid) {
        this.fromPuid = fromPuid;
    }

    public void setFromUid(String fromUid) {
        this.fromUid = fromUid;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fromUid);
        dest.writeString(this.fromPuid);
        dest.writeLong(this.time);
    }

    public MsgReadUserInfo(Parcel in2) {
        this.time = -1L;
        this.fromUid = in2.readString();
        this.fromPuid = in2.readString();
        this.time = in2.readLong();
    }
}
