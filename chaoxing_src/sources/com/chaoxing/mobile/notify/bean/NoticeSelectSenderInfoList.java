package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSelectSenderInfoList implements Parcelable {
    public static final Parcelable.Creator<NoticeSelectSenderInfoList> CREATOR = new C19046a();
    private List<NoticeSelectSendTypeInfoList> sendTypes;
    private List<NoticeSelectSenderInfo> senderIdentity;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeSelectSenderInfoList$a */
    public class C19046a implements Parcelable.Creator<NoticeSelectSenderInfoList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeSelectSenderInfoList createFromParcel(Parcel source) {
            return new NoticeSelectSenderInfoList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeSelectSenderInfoList[] newArray(int size) {
            return new NoticeSelectSenderInfoList[size];
        }
    }

    public NoticeSelectSenderInfoList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeSelectSenderInfoList(Parcel in2) {
        this.senderIdentity = in2.createTypedArrayList(NoticeSelectSenderInfo.CREATOR);
        this.sendTypes = in2.createTypedArrayList(NoticeSelectSendTypeInfoList.CREATOR);
    }

    public List<NoticeSelectSendTypeInfoList> getSendTypes() {
        return this.sendTypes;
    }

    public List<NoticeSelectSenderInfo> getSenderIdentity() {
        return this.senderIdentity;
    }

    public void readFromParcel(Parcel source) {
        this.senderIdentity = source.createTypedArrayList(NoticeSelectSenderInfo.CREATOR);
        this.sendTypes = source.createTypedArrayList(NoticeSelectSendTypeInfoList.CREATOR);
    }

    public void setSendTypes(List<NoticeSelectSendTypeInfoList> sendTypes) {
        this.sendTypes = sendTypes;
    }

    public void setSenderIdentity(List<NoticeSelectSenderInfo> senderIdentity) {
        this.senderIdentity = senderIdentity;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.senderIdentity);
        dest.writeTypedList(this.sendTypes);
    }
}
