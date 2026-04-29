package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.p294to.DeptUnit;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactDepartmentInfo implements Parcelable {
    public static final Parcelable.Creator<ContactDepartmentInfo> CREATOR = new C24118a();
    private List<ContactsDepartmentInfo> depts;
    private int lastPage;
    private long lastUpdateTime;
    private long lastValue;
    private String mcode;
    private long offsetValue;
    private int pageSize;
    private DeptUnit unit;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ContactDepartmentInfo$a */
    public class C24118a implements Parcelable.Creator<ContactDepartmentInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactDepartmentInfo createFromParcel(Parcel in2) {
            return new ContactDepartmentInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContactDepartmentInfo[] newArray(int size) {
            return new ContactDepartmentInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ContactsDepartmentInfo> getDepts() {
        return this.depts;
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public long getLastValue() {
        return this.lastValue;
    }

    public String getMcode() {
        return this.mcode;
    }

    public long getOffsetValue() {
        return this.offsetValue;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public DeptUnit getUnit() {
        return this.unit;
    }

    public void setDepts(List<ContactsDepartmentInfo> depts) {
        this.depts = depts;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setLastValue(long lastValue) {
        this.lastValue = lastValue;
    }

    public void setMcode(String mcode) {
        this.mcode = mcode;
    }

    public void setOffsetValue(long offsetValue) {
        this.offsetValue = offsetValue;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setUnit(DeptUnit unit) {
        this.unit = unit;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.depts);
        dest.writeParcelable(this.unit, flags);
        dest.writeLong(this.offsetValue);
        dest.writeString(this.mcode);
        dest.writeInt(this.lastPage);
        dest.writeInt(this.pageSize);
        dest.writeLong(this.lastUpdateTime);
    }

    public ContactDepartmentInfo(Parcel in2) {
        this.depts = in2.createTypedArrayList(ContactsDepartmentInfo.CREATOR);
        this.unit = (DeptUnit) in2.readParcelable(DeptUnit.class.getClassLoader());
        this.offsetValue = in2.readLong();
        this.mcode = in2.readString();
        this.lastPage = in2.readInt();
        this.pageSize = in2.readInt();
        this.lastUpdateTime = in2.readLong();
    }
}
