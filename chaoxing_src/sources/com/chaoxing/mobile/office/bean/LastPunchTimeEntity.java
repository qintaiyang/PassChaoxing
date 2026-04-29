package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LastPunchTimeEntity implements Parcelable {
    public static final Parcelable.Creator<LastPunchTimeEntity> CREATOR = new C19951a();
    private int fid;
    private long time;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.LastPunchTimeEntity$a */
    public class C19951a implements Parcelable.Creator<LastPunchTimeEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LastPunchTimeEntity createFromParcel(Parcel in2) {
            return new LastPunchTimeEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LastPunchTimeEntity[] newArray(int size) {
            return new LastPunchTimeEntity[size];
        }
    }

    public LastPunchTimeEntity(int fid, String uid) {
        this.fid = fid;
        this.uid = uid;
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
            LastPunchTimeEntity lastPunchTimeEntity = (LastPunchTimeEntity) o11;
            if (Integer.valueOf(this.fid).equals(Integer.valueOf(lastPunchTimeEntity.fid)) && Objects.equals(this.uid, lastPunchTimeEntity.uid)) {
                return true;
            }
        }
        return false;
    }

    public int getFid() {
        return this.fid;
    }

    public long getTime() {
        return this.time;
    }

    public String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.fid), this.uid);
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeString(this.uid);
        dest.writeLong(this.time);
    }

    public LastPunchTimeEntity(Parcel in2) {
        this.fid = in2.readInt();
        this.uid = in2.readString();
        this.time = in2.readLong();
    }
}
