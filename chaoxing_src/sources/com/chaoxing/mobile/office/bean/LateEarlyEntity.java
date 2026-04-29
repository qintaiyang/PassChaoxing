package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LateEarlyEntity implements Parcelable {
    public static final Parcelable.Creator<LateEarlyEntity> CREATOR = new C19952a();
    private String checked;
    private long hours;
    private long minutes;
    private String schedule;
    private int times;
    private String uid;
    private String username;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LateEarlyEntity$a */
    public class C19952a implements Parcelable.Creator<LateEarlyEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LateEarlyEntity createFromParcel(Parcel in2) {
            return new LateEarlyEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LateEarlyEntity[] newArray(int size) {
            return new LateEarlyEntity[size];
        }
    }

    public LateEarlyEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LateEarlyEntity(Parcel in2) {
        this.username = in2.readString();
        this.uid = in2.readString();
        this.schedule = in2.readString();
        this.checked = in2.readString();
        this.hours = in2.readLong();
        this.minutes = in2.readLong();
        this.times = in2.readInt();
    }

    public String getChecked() {
        return this.checked;
    }

    public long getHours() {
        return this.hours;
    }

    public long getMinutes() {
        return this.minutes;
    }

    public String getSchedule() {
        return this.schedule;
    }

    public int getTimes() {
        return this.times;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUsername() {
        return this.username;
    }

    public void setChecked(String checked) {
        this.checked = checked;
    }

    public void setHours(long hours) {
        this.hours = hours;
    }

    public void setMinutes(long minutes) {
        this.minutes = minutes;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public void setTimes(int times) {
        this.times = times;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.username);
        dest.writeString(this.uid);
        dest.writeString(this.schedule);
        dest.writeString(this.checked);
        dest.writeLong(this.hours);
        dest.writeLong(this.minutes);
        dest.writeInt(this.times);
    }
}
