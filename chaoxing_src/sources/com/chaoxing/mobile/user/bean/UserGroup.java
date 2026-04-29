package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserGroup implements Parcelable {
    public static final Parcelable.Creator<UserGroup> CREATOR = new C22732a();
    private int cnt;

    /* renamed from: id */
    private long f83990id;
    private long inserttime;
    private String name;
    private int norder;
    private String uid;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.UserGroup$a */
    public class C22732a implements Parcelable.Creator<UserGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserGroup createFromParcel(Parcel parcel) {
            return new UserGroup(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserGroup[] newArray(int i11) {
            return new UserGroup[i11];
        }
    }

    public UserGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserGroup(Parcel parcel) {
        this.norder = parcel.readInt();
        this.uid = parcel.readString();
        this.updatetime = parcel.readLong();
        this.f83990id = parcel.readLong();
        this.cnt = parcel.readInt();
        this.inserttime = parcel.readLong();
        this.name = parcel.readString();
    }

    public int getCnt() {
        return this.cnt;
    }

    public long getId() {
        return this.f83990id;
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

    public void setCnt(int i11) {
        this.cnt = i11;
    }

    public void setId(long j11) {
        this.f83990id = j11;
    }

    public void setInserttime(long j11) {
        this.inserttime = j11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNorder(int i11) {
        this.norder = i11;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUpdatetime(long j11) {
        this.updatetime = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.norder);
        parcel.writeString(this.uid);
        parcel.writeLong(this.updatetime);
        parcel.writeLong(this.f83990id);
        parcel.writeInt(this.cnt);
        parcel.writeLong(this.inserttime);
        parcel.writeString(this.name);
    }
}
