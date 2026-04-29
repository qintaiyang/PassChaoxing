package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.notify.NotifyHistory;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeRecentReceiverDataInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeRecentReceiverDataInfo> CREATOR = new C19040a();
    private List<NotifyHistory> addResult;
    private List<NotifyHistory> delResult;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeRecentReceiverDataInfo$a */
    public class C19040a implements Parcelable.Creator<NoticeRecentReceiverDataInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeRecentReceiverDataInfo createFromParcel(Parcel source) {
            return new NoticeRecentReceiverDataInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeRecentReceiverDataInfo[] newArray(int size) {
            return new NoticeRecentReceiverDataInfo[size];
        }
    }

    public NoticeRecentReceiverDataInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeRecentReceiverDataInfo(Parcel in2) {
        Parcelable.Creator<NotifyHistory> creator = NotifyHistory.CREATOR;
        this.addResult = in2.createTypedArrayList(creator);
        this.delResult = in2.createTypedArrayList(creator);
    }

    public List<NotifyHistory> getAddResult() {
        return this.addResult;
    }

    public List<NotifyHistory> getDelResult() {
        return this.delResult;
    }

    public void readFromParcel(Parcel source) {
        Parcelable.Creator<NotifyHistory> creator = NotifyHistory.CREATOR;
        this.addResult = source.createTypedArrayList(creator);
        this.delResult = source.createTypedArrayList(creator);
    }

    public void setAddResult(List<NotifyHistory> addResult) {
        this.addResult = addResult;
    }

    public void setDelResult(List<NotifyHistory> delResult) {
        this.delResult = delResult;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.addResult);
        dest.writeTypedList(this.delResult);
    }
}
