package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitConfig implements Parcelable {
    public static final Parcelable.Creator<UnitConfig> CREATOR = new C22728a();
    private long fid;
    private String name;
    private int showCollegeClass;
    private String showUserFids;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.UnitConfig$a */
    public class C22728a implements Parcelable.Creator<UnitConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitConfig createFromParcel(Parcel parcel) {
            return new UnitConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitConfig[] newArray(int i11) {
            return new UnitConfig[i11];
        }
    }

    public UnitConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitConfig(Parcel parcel) {
        this.fid = parcel.readLong();
        this.name = parcel.readString();
        this.showCollegeClass = parcel.readInt();
        this.showUserFids = parcel.readString();
    }

    public long getFid() {
        return this.fid;
    }

    public String getName() {
        return this.name;
    }

    public int getShowCollegeClass() {
        return this.showCollegeClass;
    }

    public String getShowUserFids() {
        return this.showUserFids;
    }

    public void setFid(long j11) {
        this.fid = j11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setShowCollegeClass(int i11) {
        this.showCollegeClass = i11;
    }

    public void setShowUserFids(String str) {
        this.showUserFids = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeLong(this.fid);
        parcel.writeString(this.name);
        parcel.writeInt(this.showCollegeClass);
        parcel.writeString(this.showUserFids);
    }
}
