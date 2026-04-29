package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WeekBean implements Parcelable {
    public static final Parcelable.Creator<WeekBean> CREATOR = new C19979a();
    private String name;
    private int select;
    private int weekFlag;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.WeekBean$a */
    public class C19979a implements Parcelable.Creator<WeekBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeekBean createFromParcel(Parcel in2) {
            return new WeekBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WeekBean[] newArray(int size) {
            return new WeekBean[size];
        }
    }

    public WeekBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeekBean(Parcel in2) {
        this.name = in2.readString();
        this.select = in2.readInt();
        this.weekFlag = in2.readInt();
    }

    public String getName() {
        return this.name;
    }

    public int getSelect() {
        return this.select;
    }

    public int getWeekFlag() {
        return this.weekFlag;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSelect(int select) {
        this.select = select;
    }

    public void setWeekFlag(int weekFlag) {
        this.weekFlag = weekFlag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeInt(this.select);
        dest.writeInt(this.weekFlag);
    }
}
