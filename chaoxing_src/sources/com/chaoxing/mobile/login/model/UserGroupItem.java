package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserGroupItem implements Parcelable {
    public static final Parcelable.Creator<UserGroupItem> CREATOR = new C16772a();
    private String groupname;

    /* renamed from: id */
    private int f59670id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.UserGroupItem$a */
    public class C16772a implements Parcelable.Creator<UserGroupItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserGroupItem createFromParcel(Parcel in2) {
            return new UserGroupItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserGroupItem[] newArray(int size) {
            return new UserGroupItem[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getGroupname() {
        return this.groupname;
    }

    public int getId() {
        return this.f59670id;
    }

    public void setGroupname(String groupname) {
        this.groupname = groupname;
    }

    public void setId(int id2) {
        this.f59670id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f59670id);
        dest.writeString(this.groupname);
    }

    public UserGroupItem(Parcel in2) {
        this.f59670id = in2.readInt();
        this.groupname = in2.readString();
    }
}
