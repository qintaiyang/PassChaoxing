package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseUnit implements Parcelable {
    public static final Parcelable.Creator<CourseUnit> CREATOR = new C11527a();
    private List<HeaderItem> childList;
    private boolean isFold;
    private String unitId;
    private String unitName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.CourseUnit$a */
    public class C11527a implements Parcelable.Creator<CourseUnit> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseUnit createFromParcel(Parcel source) {
            return new CourseUnit(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseUnit[] newArray(int size) {
            return new CourseUnit[size];
        }
    }

    public CourseUnit(String unitId, String unitName) {
        this.unitId = unitId;
        this.unitName = unitName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<HeaderItem> getChildList() {
        return this.childList;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public String getUnitName() {
        return this.unitName;
    }

    public boolean isFold() {
        return this.isFold;
    }

    public void setChildList(List<HeaderItem> childList) {
        this.childList = childList;
    }

    public void setFold(boolean fold) {
        this.isFold = fold;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.unitId);
        parcel.writeString(this.unitName);
        parcel.writeByte(this.isFold ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.childList);
    }

    public CourseUnit() {
    }

    public CourseUnit(Parcel in2) {
        this.unitId = in2.readString();
        this.unitName = in2.readString();
        this.isFold = in2.readByte() != 0;
        this.childList = in2.createTypedArrayList(HeaderItem.CREATOR);
    }
}
