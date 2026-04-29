package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeRecentlyHistoryInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeRecentlyHistoryInfo> CREATOR = new C19042a();
    List<NoticeRecentReceiverInfo> listAbsent;
    List<NoticeRecentReceiverInfo> listExist;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeRecentlyHistoryInfo$a */
    public class C19042a implements Parcelable.Creator<NoticeRecentlyHistoryInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeRecentlyHistoryInfo createFromParcel(Parcel source) {
            return new NoticeRecentlyHistoryInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeRecentlyHistoryInfo[] newArray(int size) {
            return new NoticeRecentlyHistoryInfo[size];
        }
    }

    public NoticeRecentlyHistoryInfo() {
        this.listExist = new ArrayList();
        this.listAbsent = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<NoticeRecentReceiverInfo> getListAbsent() {
        return this.listAbsent;
    }

    public List<NoticeRecentReceiverInfo> getListExist() {
        return this.listExist;
    }

    public void readFromParcel(Parcel source) {
        Parcelable.Creator<NoticeRecentReceiverInfo> creator = NoticeRecentReceiverInfo.CREATOR;
        this.listExist = source.createTypedArrayList(creator);
        this.listAbsent = source.createTypedArrayList(creator);
    }

    public void setListAbsent(List<NoticeRecentReceiverInfo> listAbsent) {
        this.listAbsent = listAbsent;
    }

    public void setListExist(List<NoticeRecentReceiverInfo> listExist) {
        this.listExist = listExist;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.listExist);
        dest.writeTypedList(this.listAbsent);
    }

    public NoticeRecentlyHistoryInfo(Parcel in2) {
        this.listExist = new ArrayList();
        this.listAbsent = new ArrayList();
        Parcelable.Creator<NoticeRecentReceiverInfo> creator = NoticeRecentReceiverInfo.CREATOR;
        this.listExist = in2.createTypedArrayList(creator);
        this.listAbsent = in2.createTypedArrayList(creator);
    }
}
