package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AtMeMessage implements Parcelable {
    public static final Parcelable.Creator<AtMeMessage> CREATOR = new C13492a();
    private int count;
    private String name;
    private int uid;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.AtMeMessage$a */
    public class C13492a implements Parcelable.Creator<AtMeMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtMeMessage createFromParcel(Parcel in2) {
            return new AtMeMessage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AtMeMessage[] newArray(int size) {
            return new AtMeMessage[size];
        }
    }

    public AtMeMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AtMeMessage(Parcel in2) {
        this.count = in2.readInt();
        this.name = in2.readString();
        this.uid = in2.readInt();
        this.updateTime = in2.readLong();
    }

    public int getCount() {
        return this.count;
    }

    public String getName() {
        return this.name;
    }

    public int getUid() {
        return this.uid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.count);
        parcel.writeString(this.name);
        parcel.writeInt(this.uid);
        parcel.writeLong(this.updateTime);
    }
}
