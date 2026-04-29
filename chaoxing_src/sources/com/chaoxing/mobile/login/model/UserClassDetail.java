package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserClassDetail implements Parcelable {
    public static final Parcelable.Creator<UserClassDetail> CREATOR = new C16770a();
    private UserGroupItem group1;
    private UserGroupItem group2;
    private UserGroupItem group3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.UserClassDetail$a */
    public class C16770a implements Parcelable.Creator<UserClassDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserClassDetail createFromParcel(Parcel in2) {
            return new UserClassDetail(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserClassDetail[] newArray(int size) {
            return new UserClassDetail[size];
        }
    }

    public UserClassDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserClassDetail(Parcel in2) {
        this.group1 = (UserGroupItem) in2.readParcelable(UserGroupItem.class.getClassLoader());
        this.group2 = (UserGroupItem) in2.readParcelable(UserGroupItem.class.getClassLoader());
        this.group3 = (UserGroupItem) in2.readParcelable(UserGroupItem.class.getClassLoader());
    }

    public UserGroupItem getGroup1() {
        return this.group1;
    }

    public UserGroupItem getGroup2() {
        return this.group2;
    }

    public UserGroupItem getGroup3() {
        return this.group3;
    }

    public void setGroup1(UserGroupItem group1) {
        this.group1 = group1;
    }

    public void setGroup2(UserGroupItem group2) {
        this.group2 = group2;
    }

    public void setGroup3(UserGroupItem group3) {
        this.group3 = group3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.group1, flags);
        dest.writeParcelable(this.group2, flags);
        dest.writeParcelable(this.group3, flags);
    }
}
