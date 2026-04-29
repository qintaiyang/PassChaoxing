package com.chaoxing.mobile.main.branch.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserUnitItem implements Parcelable {
    public static final Parcelable.Creator<UserUnitItem> CREATOR = new C16955a();
    private int fid;
    private String name;
    private int showCollegeClass;
    private String showUserFids;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.model.UserUnitItem$a */
    public class C16955a implements Parcelable.Creator<UserUnitItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserUnitItem createFromParcel(Parcel in2) {
            return new UserUnitItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserUnitItem[] newArray(int size) {
            return new UserUnitItem[size];
        }
    }

    public UserUnitItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserUnitItem(Parcel in2) {
        this.fid = in2.readInt();
        this.name = in2.readString();
        this.showCollegeClass = in2.readInt();
        this.showUserFids = in2.readString();
    }

    public int getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public int getShowCollegeClass() {
        return this.showCollegeClass;
    }

    public String getShowUserFids() {
        return this.showUserFids;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShowCollegeClass(int showCollegeClass) {
        this.showCollegeClass = showCollegeClass;
    }

    public void setShowUserFids(String showUserFids) {
        this.showUserFids = showUserFids;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeString(this.name);
        dest.writeInt(this.showCollegeClass);
        dest.writeString(this.showUserFids);
    }
}
