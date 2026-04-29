package com.chaoxing.study.mine;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.DeptDesc;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.Unit;
import com.chaoxing.mobile.main.branch.model.UserUnitItem;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitDept implements Parcelable {
    public static final Parcelable.Creator<UnitDept> CREATOR = new C24670a();
    private List<UserUnitClass> clazzList;
    private DeptDesc dept;
    private int type;
    private Unit unit;
    private UserUnitItem userUnit;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDept$a */
    public class C24670a implements Parcelable.Creator<UnitDept> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitDept createFromParcel(Parcel in2) {
            return new UnitDept(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitDept[] newArray(int size) {
            return new UnitDept[size];
        }
    }

    public UnitDept() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitDept(Parcel in2) {
        this.unit = (Unit) in2.readParcelable(Unit.class.getClassLoader());
        this.userUnit = (UserUnitItem) in2.readParcelable(UserUnitItem.class.getClassLoader());
        this.type = in2.readInt();
        this.dept = (DeptDesc) in2.readParcelable(DeptDesc.class.getClassLoader());
        this.clazzList = in2.createTypedArrayList(UserUnitClass.CREATOR);
    }

    public List<UserUnitClass> getClazzList() {
        return this.clazzList;
    }

    public DeptDesc getDept() {
        return this.dept;
    }

    public int getType() {
        return this.type;
    }

    public Unit getUnit() {
        return this.unit;
    }

    public UserUnitItem getUserUnit() {
        return this.userUnit;
    }

    public void setClazzList(List<UserUnitClass> clazzList) {
        this.clazzList = clazzList;
    }

    public void setDept(DeptDesc dept) {
        this.dept = dept;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public void setUserUnit(UserUnitItem userUnit) {
        this.userUnit = userUnit;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.unit, flags);
        dest.writeParcelable(this.userUnit, flags);
        dest.writeInt(this.type);
        dest.writeParcelable(this.dept, flags);
        dest.writeTypedList(this.clazzList);
    }
}
