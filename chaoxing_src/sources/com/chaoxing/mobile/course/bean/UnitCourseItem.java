package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.Clazz;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UnitCourseItem implements Parcelable {
    public static final Parcelable.Creator<UnitCourseItem> CREATOR = new C11553a();
    public static final int TYPE_CLAZZ = 256;
    public static final int TYPE_CLAZZ_LABEL = 257;
    public static final int TYPE_UNIT = 153;
    public static final int TYPE_UNIT_OPTIONS = 258;
    private Clazz clazz;
    private int type;
    private CourseUnit unit;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.UnitCourseItem$a */
    public class C11553a implements Parcelable.Creator<UnitCourseItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitCourseItem createFromParcel(Parcel source) {
            return new UnitCourseItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitCourseItem[] newArray(int size) {
            return new UnitCourseItem[size];
        }
    }

    public UnitCourseItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitCourseItem(Parcel in2) {
        this.type = in2.readInt();
        this.clazz = (Clazz) in2.readParcelable(Clazz.class.getClassLoader());
        this.unit = (CourseUnit) in2.readParcelable(CourseUnit.class.getClassLoader());
    }

    public Clazz getClazz() {
        return this.clazz;
    }

    public int getType() {
        return this.type;
    }

    public CourseUnit getUnit() {
        return this.unit;
    }

    public void setClazz(Clazz clazz) {
        this.clazz = clazz;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUnit(CourseUnit unit) {
        this.unit = unit;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeParcelable(this.clazz, flags);
        dest.writeParcelable(this.unit, flags);
    }
}
