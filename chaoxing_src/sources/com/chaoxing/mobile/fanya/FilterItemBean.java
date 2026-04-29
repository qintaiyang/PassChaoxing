package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FilterItemBean implements Parcelable {
    public static final Parcelable.Creator<FilterItemBean> CREATOR = new C12238a();
    private int activeType;
    private String courseId;
    private int filterType;
    private boolean isChecked;
    private String name;
    private int timeType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.FilterItemBean$a */
    public class C12238a implements Parcelable.Creator<FilterItemBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FilterItemBean createFromParcel(Parcel source) {
            return new FilterItemBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterItemBean[] newArray(int size) {
            return new FilterItemBean[size];
        }
    }

    public FilterItemBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FilterItemBean(Parcel in2) {
        this.name = in2.readString();
        this.activeType = in2.readInt();
        this.filterType = in2.readInt();
        this.timeType = in2.readInt();
        this.courseId = in2.readString();
        this.isChecked = in2.readByte() != 0;
    }

    public int getActiveType() {
        return this.activeType;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public int getFilterType() {
        return this.filterType;
    }

    public String getName() {
        return this.name;
    }

    public int getTimeType() {
        return this.timeType;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setActiveType(int activeType) {
        this.activeType = activeType;
    }

    public void setChecked(boolean checked) {
        this.isChecked = checked;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setFilterType(int filterType) {
        this.filterType = filterType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTimeType(int timeType) {
        this.timeType = timeType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeInt(this.activeType);
        parcel.writeInt(this.filterType);
        parcel.writeInt(this.timeType);
        parcel.writeString(this.courseId);
        parcel.writeByte(this.isChecked ? (byte) 1 : (byte) 0);
    }
}
