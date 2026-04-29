package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RaiseHandsPerson implements Parcelable {
    public static final Parcelable.Creator<RaiseHandsPerson> CREATOR = new C11266a();
    private String groupName;
    private String handName;
    private String handPuid;
    private long raiseHandsTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.RaiseHandsPerson$a */
    public class C11266a implements Parcelable.Creator<RaiseHandsPerson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RaiseHandsPerson createFromParcel(Parcel in2) {
            return new RaiseHandsPerson(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RaiseHandsPerson[] newArray(int size) {
            return new RaiseHandsPerson[size];
        }
    }

    public RaiseHandsPerson() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RaiseHandsPerson(String handPuid, String handName, String groupName, long raiseHandsTime) {
        this.handPuid = handPuid;
        this.handName = handName;
        this.groupName = groupName;
        this.raiseHandsTime = raiseHandsTime;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.handPuid, ((RaiseHandsPerson) o11).handPuid);
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getHandName() {
        return this.handName;
    }

    public String getHandPuid() {
        return this.handPuid;
    }

    public long getRaiseHandsTime() {
        return this.raiseHandsTime;
    }

    public int hashCode() {
        return Objects.hash(this.handPuid);
    }

    public void setHandName(String handName) {
        this.handName = handName;
    }

    public void setHandPuid(String handPuid) {
        this.handPuid = handPuid;
    }

    public void setRaiseHandsTime(long raiseHandsTime) {
        this.raiseHandsTime = raiseHandsTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.handPuid);
        dest.writeString(this.handName);
        dest.writeString(this.groupName);
        dest.writeLong(this.raiseHandsTime);
    }

    public RaiseHandsPerson(Parcel in2) {
        this.handPuid = in2.readString();
        this.handName = in2.readString();
        this.groupName = in2.readString();
        this.raiseHandsTime = in2.readLong();
    }
}
