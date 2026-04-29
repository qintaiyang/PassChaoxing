package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSelectSendTypeInfoList implements Parcelable {
    public static final Parcelable.Creator<NoticeSelectSendTypeInfoList> CREATOR = new C19044a();
    private int checked;
    private String sendName;
    private int sendType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeSelectSendTypeInfoList$a */
    public class C19044a implements Parcelable.Creator<NoticeSelectSendTypeInfoList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeSelectSendTypeInfoList createFromParcel(Parcel source) {
            return new NoticeSelectSendTypeInfoList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeSelectSendTypeInfoList[] newArray(int size) {
            return new NoticeSelectSendTypeInfoList[size];
        }
    }

    public NoticeSelectSendTypeInfoList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeSelectSendTypeInfoList(Parcel in2) {
        this.sendName = in2.readString();
        this.sendType = in2.readInt();
        this.checked = in2.readInt();
    }

    public int getChecked() {
        return this.checked;
    }

    public String getSendName() {
        return this.sendName;
    }

    public int getSendType() {
        return this.sendType;
    }

    public void setChecked(int checked) {
        this.checked = checked;
    }

    public void setSendName(String sendName) {
        this.sendName = sendName;
    }

    public void setSendType(int sendType) {
        this.sendType = sendType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.sendName);
        dest.writeInt(this.sendType);
        dest.writeInt(this.checked);
    }

    public void readFromParcel(Parcel source) {
        this.sendName = source.readString();
        this.sendType = source.readInt();
        this.checked = source.readInt();
    }
}
