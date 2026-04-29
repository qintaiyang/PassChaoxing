package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SourceConfig implements Parcelable {
    public static final Parcelable.Creator<SourceConfig> CREATOR = new C5758a();
    private String belongSchoolId;
    private String clazzId;
    private String courseId;
    private String cpi;
    private String labelId;
    private String labelName;
    private String unitId;

    /* renamed from: ut */
    private String f16992ut;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.SourceConfig$a */
    public class C5758a implements Parcelable.Creator<SourceConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SourceConfig createFromParcel(Parcel in2) {
            return new SourceConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SourceConfig[] newArray(int size) {
            return new SourceConfig[size];
        }
    }

    public SourceConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SourceConfig(Parcel in2) {
        this.courseId = in2.readString();
        this.belongSchoolId = in2.readString();
        this.clazzId = in2.readString();
        this.cpi = in2.readString();
        this.f16992ut = in2.readString();
        this.unitId = in2.readString();
        this.labelName = in2.readString();
        this.labelId = in2.readString();
    }

    public String getBelongSchoolId() {
        return this.belongSchoolId;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCpi() {
        return this.cpi;
    }

    public String getLabelId() {
        return this.labelId;
    }

    public String getLabelName() {
        return this.labelName;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public String getUt() {
        return this.f16992ut;
    }

    public void setBelongSchoolId(String belongSchoolId) {
        this.belongSchoolId = belongSchoolId;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCpi(String cpi) {
        this.cpi = cpi;
    }

    public void setLabelId(String labelId) {
        this.labelId = labelId;
    }

    public void setLabelName(String labelName) {
        this.labelName = labelName;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setUt(String ut2) {
        this.f16992ut = ut2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.courseId);
        parcel.writeString(this.belongSchoolId);
        parcel.writeString(this.clazzId);
        parcel.writeString(this.cpi);
        parcel.writeString(this.f16992ut);
        parcel.writeString(this.unitId);
        parcel.writeString(this.labelName);
        parcel.writeString(this.labelId);
    }
}
