package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MSAttendanceBean implements Parcelable {
    public static final Parcelable.Creator<MSAttendanceBean> CREATOR = new C19960a();
    private String name;
    private int number;
    private int show;
    private int type;
    private int userCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.MSAttendanceBean$a */
    public class C19960a implements Parcelable.Creator<MSAttendanceBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MSAttendanceBean createFromParcel(Parcel in2) {
            return new MSAttendanceBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MSAttendanceBean[] newArray(int size) {
            return new MSAttendanceBean[size];
        }
    }

    public MSAttendanceBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MSAttendanceBean(Parcel in2) {
        this.type = in2.readInt();
        this.name = in2.readString();
        this.userCount = in2.readInt();
        this.number = in2.readInt();
        this.show = in2.readInt();
    }

    public String getName() {
        return this.name;
    }

    public int getNumber() {
        return this.number;
    }

    public int getShow() {
        return this.show;
    }

    public int getType() {
        return this.type;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setShow(int show) {
        this.show = show;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUserCount(int userCount) {
        this.userCount = userCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeString(this.name);
        dest.writeInt(this.userCount);
        dest.writeInt(this.number);
        dest.writeInt(this.show);
    }
}
