package com.chaoxing.mobile.resource.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseUnitDataList implements Parcelable {
    public static final Parcelable.Creator<CourseUnitDataList> CREATOR = new C21085a();
    private String fid;
    private String personid;
    private String schoolName;
    public List<CourseUnit> selectlist;
    private int showunit;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CourseUnit implements Parcelable {
        public static final Parcelable.Creator<CourseUnit> CREATOR = new C21084a();
        private String fid;
        private String personId;
        private String schoolName;
        private int selected;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.bean.CourseUnitDataList$CourseUnit$a */
        public class C21084a implements Parcelable.Creator<CourseUnit> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CourseUnit createFromParcel(Parcel in2) {
                return new CourseUnit(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CourseUnit[] newArray(int size) {
                return new CourseUnit[size];
            }
        }

        public CourseUnit() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public CourseUnit(Parcel in2) {
            this.fid = in2.readString();
            this.personId = in2.readString();
            this.schoolName = in2.readString();
            this.selected = in2.readInt();
        }

        public String getFid() {
            return this.fid;
        }

        public String getPersonId() {
            return this.personId;
        }

        public String getSchoolName() {
            return this.schoolName;
        }

        public int isSelected() {
            return this.selected;
        }

        public void setFid(String fid) {
            this.fid = fid;
        }

        public void setPersonId(String personId) {
            this.personId = personId;
        }

        public void setSchoolName(String schoolName) {
            this.schoolName = schoolName;
        }

        public void setSelected(int selected) {
            this.selected = selected;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.fid);
            dest.writeString(this.personId);
            dest.writeString(this.schoolName);
            dest.writeInt(this.selected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.bean.CourseUnitDataList$a */
    public class C21085a implements Parcelable.Creator<CourseUnitDataList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseUnitDataList createFromParcel(Parcel in2) {
            return new CourseUnitDataList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseUnitDataList[] newArray(int size) {
            return new CourseUnitDataList[size];
        }
    }

    public CourseUnitDataList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseUnitDataList(Parcel in2) {
        this.fid = in2.readString();
        this.personid = in2.readString();
        this.schoolName = in2.readString();
        this.showunit = in2.readInt();
        this.selectlist = in2.createTypedArrayList(CourseUnit.CREATOR);
    }

    public String getFid() {
        return this.fid;
    }

    public String getPersonid() {
        return this.personid;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public List<CourseUnit> getSelectlist() {
        return this.selectlist;
    }

    public int getShowunit() {
        return this.showunit;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setPersonid(String personid) {
        this.personid = personid;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setSelectlist(List<CourseUnit> selectlist) {
        this.selectlist = selectlist;
    }

    public void setShowunit(int showunit) {
        this.showunit = showunit;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.personid);
        dest.writeString(this.schoolName);
        dest.writeInt(this.showunit);
        dest.writeTypedList(this.selectlist);
    }
}
