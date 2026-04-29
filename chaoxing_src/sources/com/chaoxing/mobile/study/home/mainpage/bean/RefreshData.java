package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RefreshData implements Parcelable {
    public static final Parcelable.Creator<RefreshData> CREATOR = new C22250a();
    private long taskTimestamp;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RefreshData$a */
    public class C22250a implements Parcelable.Creator<RefreshData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RefreshData createFromParcel(Parcel in2) {
            return new RefreshData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RefreshData[] newArray(int size) {
            return new RefreshData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getTaskTimestamp() {
        return this.taskTimestamp;
    }

    public void setTaskTimestamp(long taskTimestamp) {
        this.taskTimestamp = taskTimestamp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.taskTimestamp);
    }

    public RefreshData(Parcel in2) {
        this.taskTimestamp = in2.readLong();
    }
}
