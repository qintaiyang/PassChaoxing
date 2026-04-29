package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class StatisticsParams implements Parcelable {
    public static final Parcelable.Creator<StatisticsParams> CREATOR = new C19975a();
    private float duration;
    private String name;
    private int number;
    private int orgId;
    private long time;
    private String title;
    private int type;
    private String uid;
    private int userCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.StatisticsParams$a */
    public class C19975a implements Parcelable.Creator<StatisticsParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StatisticsParams createFromParcel(Parcel source) {
            return new StatisticsParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StatisticsParams[] newArray(int size) {
            return new StatisticsParams[size];
        }
    }

    public StatisticsParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StatisticsParams(Parcel in2) {
        this.title = in2.readString();
        this.type = in2.readInt();
        this.orgId = in2.readInt();
        this.name = in2.readString();
        this.uid = in2.readString();
        this.userCount = in2.readInt();
        this.duration = in2.readFloat();
        this.number = in2.readInt();
        this.time = in2.readLong();
    }

    public float getDuration() {
        return this.duration;
    }

    public String getName() {
        return this.name;
    }

    public int getNumber() {
        return this.number;
    }

    public int getOrgId() {
        return this.orgId;
    }

    public long getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setOrgId(int orgId) {
        this.orgId = orgId;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUserCount(int userCount) {
        this.userCount = userCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeInt(this.orgId);
        dest.writeString(this.name);
        dest.writeString(this.uid);
        dest.writeInt(this.userCount);
        dest.writeFloat(this.duration);
        dest.writeInt(this.number);
        dest.writeLong(this.time);
    }
}
