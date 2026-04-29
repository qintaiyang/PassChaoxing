package com.chaoxing.mobile.personalinfo.dynamic;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TabDataCounter implements Parcelable {
    public static final Parcelable.Creator<TabDataCounter> CREATOR = new C20331a();
    private int subjectCount;
    private int zhiVideoCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.TabDataCounter$a */
    public class C20331a implements Parcelable.Creator<TabDataCounter> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TabDataCounter createFromParcel(Parcel in2) {
            return new TabDataCounter(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TabDataCounter[] newArray(int size) {
            return new TabDataCounter[size];
        }
    }

    public TabDataCounter() {
        this.zhiVideoCount = -1;
        this.subjectCount = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSubjectCount() {
        return this.subjectCount;
    }

    public int getZhiVideoCount() {
        return this.zhiVideoCount;
    }

    public void setSubjectCount(int subjectCount) {
        this.subjectCount = subjectCount;
    }

    public void setZhiVideoCount(int zhiVideoCount) {
        this.zhiVideoCount = zhiVideoCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.zhiVideoCount);
        dest.writeInt(this.subjectCount);
    }

    public TabDataCounter(Parcel in2) {
        this.zhiVideoCount = -1;
        this.subjectCount = -1;
        this.zhiVideoCount = in2.readInt();
        this.subjectCount = in2.readInt();
    }
}
