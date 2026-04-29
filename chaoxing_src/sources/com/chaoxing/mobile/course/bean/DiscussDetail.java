package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DiscussDetail implements Parcelable {
    public static final Parcelable.Creator<DiscussDetail> CREATOR = new C11542a();
    private int status;
    private Long timeLong;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.DiscussDetail$a */
    public class C11542a implements Parcelable.Creator<DiscussDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiscussDetail createFromParcel(Parcel source) {
            return new DiscussDetail(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DiscussDetail[] newArray(int size) {
            return new DiscussDetail[size];
        }
    }

    public DiscussDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DiscussDetail(Parcel in2) {
        this.timeLong = (Long) in2.readValue(Long.class.getClassLoader());
        this.status = in2.readInt();
    }

    public int getStatus() {
        return this.status;
    }

    public Long getTimeLong() {
        return this.timeLong;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTimeLong(Long timeLong) {
        this.timeLong = timeLong;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeValue(this.timeLong);
        dest.writeInt(this.status);
    }
}
