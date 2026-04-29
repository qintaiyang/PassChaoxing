package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicGroup implements Parcelable {
    public static final Parcelable.Creator<DynamicGroup> CREATOR = new C13502a();

    /* renamed from: id */
    private int f46440id;
    private String introduce;
    private boolean isJoin;
    private String logo;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicGroup$a */
    public class C13502a implements Parcelable.Creator<DynamicGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicGroup createFromParcel(Parcel in2) {
            return new DynamicGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicGroup[] newArray(int size) {
            return new DynamicGroup[size];
        }
    }

    public DynamicGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicGroup(Parcel in2) {
        this.f46440id = in2.readInt();
        this.logo = in2.readString();
        this.name = in2.readString();
        this.introduce = in2.readString();
        this.isJoin = in2.readByte() == 1;
    }

    public int getId() {
        return this.f46440id;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public boolean isJoin() {
        return this.isJoin;
    }

    public void setId(int id2) {
        this.f46440id = id2;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public void setJoin(boolean join) {
        this.isJoin = join;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f46440id);
        parcel.writeString(this.logo);
        parcel.writeString(this.name);
        parcel.writeString(this.introduce);
        parcel.writeByte(this.isJoin ? (byte) 1 : (byte) 0);
    }
}
