package com.chaoxing.mobile.statistic;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class YunPanAnalysis implements Parcelable {
    public static final Parcelable.Creator<YunPanAnalysis> CREATOR = new C22028a();
    private int bookFrom;
    private String ext;
    private String objectId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.statistic.YunPanAnalysis$a */
    public class C22028a implements Parcelable.Creator<YunPanAnalysis> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public YunPanAnalysis createFromParcel(Parcel in2) {
            return new YunPanAnalysis(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public YunPanAnalysis[] newArray(int size) {
            return new YunPanAnalysis[size];
        }
    }

    public YunPanAnalysis() {
        this.bookFrom = 4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBookFrom() {
        return this.bookFrom;
    }

    public String getExt() {
        return this.ext;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public void setBookFrom(int bookFrom) {
        this.bookFrom = bookFrom;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.objectId);
        dest.writeInt(this.bookFrom);
        dest.writeString(this.ext);
    }

    public YunPanAnalysis(Parcel in2) {
        this.bookFrom = 4;
        this.objectId = in2.readString();
        this.bookFrom = in2.readInt();
        this.ext = in2.readString();
    }
}
