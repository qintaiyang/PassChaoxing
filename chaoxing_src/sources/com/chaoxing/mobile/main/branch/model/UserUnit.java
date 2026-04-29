package com.chaoxing.mobile.main.branch.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserUnit implements Parcelable {
    public static final Parcelable.Creator<UserUnit> CREATOR = new C16954a();
    private List<UserUnitItem> configList;
    private List<Unit> fidDetailList;
    private List<Integer> fidList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.model.UserUnit$a */
    public class C16954a implements Parcelable.Creator<UserUnit> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserUnit createFromParcel(Parcel in2) {
            return new UserUnit(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserUnit[] newArray(int size) {
            return new UserUnit[size];
        }
    }

    public UserUnit() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserUnit(Parcel in2) {
        this.configList = in2.createTypedArrayList(UserUnitItem.CREATOR);
        this.fidDetailList = in2.createTypedArrayList(Unit.CREATOR);
    }

    public List<UserUnitItem> getConfigList() {
        return this.configList;
    }

    public List<Unit> getFidDetailList() {
        return this.fidDetailList;
    }

    public List<Integer> getFidList() {
        return this.fidList;
    }

    public void setConfigList(List<UserUnitItem> configList) {
        this.configList = configList;
    }

    public void setFidDetailList(List<Unit> fidDetailList) {
        this.fidDetailList = fidDetailList;
    }

    public void setFidList(List<Integer> fidList) {
        this.fidList = fidList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.configList);
        dest.writeTypedList(this.fidDetailList);
    }
}
