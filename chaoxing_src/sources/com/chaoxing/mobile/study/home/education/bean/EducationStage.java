package com.chaoxing.mobile.study.home.education.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EducationStage implements Parcelable {
    public static final Parcelable.Creator<EducationStage> CREATOR = new C22132a();
    private String cateId;
    private String cateName;
    private List<EducationStage> child;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.bean.EducationStage$a */
    public class C22132a implements Parcelable.Creator<EducationStage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EducationStage createFromParcel(Parcel in2) {
            return new EducationStage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EducationStage[] newArray(int size) {
            return new EducationStage[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCateId() {
        return this.cateId;
    }

    public String getCateName() {
        return this.cateName;
    }

    public List<EducationStage> getChild() {
        return this.child;
    }

    public void setCateId(String cateId) {
        this.cateId = cateId;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    public void setChild(List<EducationStage> child) {
        this.child = child;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cateId);
        dest.writeString(this.cateName);
        dest.writeTypedList(this.child);
    }

    public EducationStage(Parcel in2) {
        this.cateId = in2.readString();
        this.cateName = in2.readString();
        this.child = in2.createTypedArrayList(CREATOR);
    }
}
