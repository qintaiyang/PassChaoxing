package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FriendGroup implements Parcelable {
    public static final Parcelable.Creator<FriendGroup> CREATOR = new C24124a();
    private int cnt;

    /* renamed from: id */
    private String f90732id;
    private long inserttime;
    private String name;
    private int norder;
    private String uid;
    private long updatetime;
    private List<FriendId> users;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.FriendGroup$a */
    public class C24124a implements Parcelable.Creator<FriendGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendGroup createFromParcel(Parcel source) {
            return new FriendGroup(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendGroup[] newArray(int size) {
            return new FriendGroup[size];
        }
    }

    public FriendGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            FriendGroup friendGroup = (FriendGroup) o11;
            if (TextUtils.isEmpty(this.f90732id) && TextUtils.isEmpty(friendGroup.f90732id)) {
                return true;
            }
            String str = this.f90732id;
            String str2 = friendGroup.f90732id;
            if (str == null ? str2 == null : str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public FriendGroup(Parcel in2) {
        this.f90732id = in2.readString();
        this.name = in2.readString();
        this.uid = in2.readString();
        this.cnt = in2.readInt();
        this.norder = in2.readInt();
        this.updatetime = in2.readLong();
        this.inserttime = in2.readLong();
        this.users = in2.createTypedArrayList(FriendId.CREATOR);
    }

    public int getCnt() {
        return this.cnt;
    }

    public String getId() {
        return this.f90732id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public String getName() {
        return this.name;
    }

    public int getNorder() {
        return this.norder;
    }

    public String getUid() {
        return this.uid;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public List<FriendId> getUsers() {
        return this.users;
    }

    public int hashCode() {
        String str = this.f90732id;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setCnt(int cnt) {
        this.cnt = cnt;
    }

    public void setId(String id2) {
        this.f90732id = id2;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNorder(int norder) {
        this.norder = norder;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUpdatetime(long updatetime) {
        this.updatetime = updatetime;
    }

    public void setUsers(List<FriendId> users) {
        this.users = users;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f90732id);
        dest.writeString(this.name);
        dest.writeString(this.uid);
        dest.writeInt(this.cnt);
        dest.writeInt(this.norder);
        dest.writeLong(this.updatetime);
        dest.writeLong(this.inserttime);
        dest.writeTypedList(this.users);
    }
}
