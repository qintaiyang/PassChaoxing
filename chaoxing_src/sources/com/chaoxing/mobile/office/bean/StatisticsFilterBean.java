package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class StatisticsFilterBean implements Parcelable {
    public static final Parcelable.Creator<StatisticsFilterBean> CREATOR = new C19974a();
    private int duty;
    private String name;
    private String punchName;
    private int select;
    private int seq;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.StatisticsFilterBean$a */
    public class C19974a implements Parcelable.Creator<StatisticsFilterBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StatisticsFilterBean createFromParcel(Parcel in2) {
            return new StatisticsFilterBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StatisticsFilterBean[] newArray(int size) {
            return new StatisticsFilterBean[size];
        }
    }

    public StatisticsFilterBean(int seq, int duty, String name) {
        this.seq = seq;
        this.duty = duty;
        this.name = name;
        this.select = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDuty() {
        return this.duty;
    }

    public String getName() {
        return this.name;
    }

    public String getPunchName() {
        return this.punchName;
    }

    public int getSelect() {
        return this.select;
    }

    public int getSeq() {
        return this.seq;
    }

    public void setDuty(int duty) {
        this.duty = duty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPunchName(String punchName) {
        this.punchName = punchName;
    }

    public void setSelect(int select) {
        this.select = select;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeInt(this.select);
        dest.writeInt(this.seq);
        dest.writeInt(this.duty);
        dest.writeString(this.punchName);
    }

    public StatisticsFilterBean(int seq, int duty, String name, String punchName) {
        this.seq = seq;
        this.duty = duty;
        this.name = name;
        this.select = 0;
        this.punchName = punchName;
    }

    public StatisticsFilterBean(Parcel in2) {
        this.name = in2.readString();
        this.select = in2.readInt();
        this.seq = in2.readInt();
        this.duty = in2.readInt();
        this.punchName = in2.readString();
    }
}
