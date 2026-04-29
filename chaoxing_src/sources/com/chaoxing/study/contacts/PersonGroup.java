package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonGroup implements Parcelable {
    public static final Parcelable.Creator<PersonGroup> CREATOR = new C24131a();
    private int cnt;

    /* renamed from: id */
    private int f90734id;
    private long inserttime;
    private String name;
    private int norder;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.PersonGroup$a */
    public class C24131a implements Parcelable.Creator<PersonGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PersonGroup createFromParcel(Parcel source) {
            return new PersonGroup(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersonGroup[] newArray(int size) {
            return new PersonGroup[size];
        }
    }

    public PersonGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PersonGroup(Parcel in2) {
        this.f90734id = in2.readInt();
        this.name = in2.readString();
        this.cnt = in2.readInt();
        this.inserttime = in2.readLong();
        this.updatetime = in2.readLong();
        this.norder = in2.readInt();
    }

    public int getCnt() {
        return this.cnt;
    }

    public int getId() {
        return this.f90734id;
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

    public long getUpdatetime() {
        return this.updatetime;
    }

    public void setCnt(int cnt) {
        this.cnt = cnt;
    }

    public void setId(int id2) {
        this.f90734id = id2;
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

    public void setUpdatetime(long updatetime) {
        this.updatetime = updatetime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f90734id);
        dest.writeString(this.name);
        dest.writeInt(this.cnt);
        dest.writeLong(this.inserttime);
        dest.writeLong(this.updatetime);
        dest.writeInt(this.norder);
    }
}
