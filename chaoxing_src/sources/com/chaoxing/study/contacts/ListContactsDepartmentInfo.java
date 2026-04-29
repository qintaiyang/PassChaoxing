package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.p294to.DeptPh;
import com.fanzhou.p294to.DeptUnit;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ListContactsDepartmentInfo implements Parcelable {
    public static final Parcelable.Creator<ListContactsDepartmentInfo> CREATOR = new C24129a();
    private List<ContactsDepartmentInfo> depts;
    private long lastUpdateTime;
    private String mcode;

    /* renamed from: ph */
    private DeptPh f90733ph;
    private DeptUnit unit;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ListContactsDepartmentInfo$a */
    public class C24129a implements Parcelable.Creator<ListContactsDepartmentInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListContactsDepartmentInfo createFromParcel(Parcel source) {
            return new ListContactsDepartmentInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ListContactsDepartmentInfo[] newArray(int size) {
            return new ListContactsDepartmentInfo[size];
        }
    }

    public ListContactsDepartmentInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ListContactsDepartmentInfo(Parcel in2) {
        this.depts = in2.createTypedArrayList(ContactsDepartmentInfo.CREATOR);
        this.unit = (DeptUnit) in2.readParcelable(DeptUnit.class.getClassLoader());
        this.lastUpdateTime = in2.readLong();
        this.mcode = in2.readString();
        this.f90733ph = (DeptPh) in2.readParcelable(DeptPh.class.getClassLoader());
    }

    public List<ContactsDepartmentInfo> getDepts() {
        return this.depts;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public String getMcode() {
        return this.mcode;
    }

    public DeptPh getPh() {
        return this.f90733ph;
    }

    public DeptUnit getUnit() {
        return this.unit;
    }

    public void readFromParcel(Parcel source) {
        this.depts = source.createTypedArrayList(ContactsDepartmentInfo.CREATOR);
        this.unit = (DeptUnit) source.readParcelable(DeptUnit.class.getClassLoader());
        this.lastUpdateTime = source.readLong();
        this.mcode = source.readString();
        this.f90733ph = (DeptPh) source.readParcelable(DeptPh.class.getClassLoader());
    }

    public void setDepts(List<ContactsDepartmentInfo> pDepts) {
        this.depts = pDepts;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setMcode(String pMcode) {
        this.mcode = pMcode;
    }

    public void setPh(DeptPh pPh) {
        this.f90733ph = pPh;
    }

    public void setUnit(DeptUnit pUnit) {
        this.unit = pUnit;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.depts);
        dest.writeParcelable(this.unit, flags);
        dest.writeLong(this.lastUpdateTime);
        dest.writeString(this.mcode);
        dest.writeParcelable(this.f90733ph, flags);
    }
}
