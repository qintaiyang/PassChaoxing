package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ASLateEarlyParams implements Parcelable {
    public static final Parcelable.Creator<ASLateEarlyParams> CREATOR = new C19928a();
    private int count;
    private boolean dailyEntry;
    private int hour;
    private boolean lateEntry;
    private int min;
    private int orgId;
    private long time;
    private String uName;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.ASLateEarlyParams$a */
    public class C19928a implements Parcelable.Creator<ASLateEarlyParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ASLateEarlyParams createFromParcel(Parcel in2) {
            return new ASLateEarlyParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ASLateEarlyParams[] newArray(int size) {
            return new ASLateEarlyParams[size];
        }
    }

    public ASLateEarlyParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ASLateEarlyParams(Parcel in2) {
        this.lateEntry = in2.readByte() != 0;
        this.time = in2.readLong();
        this.orgId = in2.readInt();
        this.dailyEntry = in2.readByte() != 0;
        this.uid = in2.readString();
        this.uName = in2.readString();
        this.hour = in2.readInt();
        this.min = in2.readInt();
        this.count = in2.readInt();
    }

    public int getCount() {
        return this.count;
    }

    public int getHour() {
        return this.hour;
    }

    public int getMin() {
        return this.min;
    }

    public int getOrgId() {
        return this.orgId;
    }

    public long getTime() {
        return this.time;
    }

    public String getUid() {
        return this.uid;
    }

    public String getuName() {
        return this.uName;
    }

    public boolean isDailyEntry() {
        return this.dailyEntry;
    }

    public boolean isLateEntry() {
        return this.lateEntry;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setDailyEntry(boolean dailyEntry) {
        this.dailyEntry = dailyEntry;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public void setLateEntry(boolean lateEntry) {
        this.lateEntry = lateEntry;
    }

    public void setMin(int min) {
        this.min = min;
    }

    public void setOrgId(int orgId) {
        this.orgId = orgId;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.lateEntry ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.time);
        parcel.writeInt(this.orgId);
        parcel.writeByte(this.dailyEntry ? (byte) 1 : (byte) 0);
        parcel.writeString(this.uid);
        parcel.writeString(this.uName);
        parcel.writeInt(this.hour);
        parcel.writeInt(this.min);
        parcel.writeInt(this.count);
    }
}
