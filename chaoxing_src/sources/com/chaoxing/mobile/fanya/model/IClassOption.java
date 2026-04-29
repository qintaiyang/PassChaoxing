package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IClassOption implements Parcelable {
    public static final Parcelable.Creator<IClassOption> CREATOR = new C12293a();
    private long insertTime;
    private String logData;
    private String uniqueId;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.IClassOption$a */
    public class C12293a implements Parcelable.Creator<IClassOption> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IClassOption createFromParcel(Parcel source) {
            return new IClassOption(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IClassOption[] newArray(int size) {
            return new IClassOption[size];
        }
    }

    public IClassOption() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IClassOption(Parcel in2) {
        this.userId = in2.readString();
        this.logData = in2.readString();
        this.uniqueId = in2.readString();
        this.insertTime = in2.readLong();
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getLogData() {
        return this.logData;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setLogData(String logData) {
        this.logData = logData;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.userId);
        dest.writeString(this.logData);
        dest.writeString(this.uniqueId);
        dest.writeLong(this.insertTime);
    }
}
