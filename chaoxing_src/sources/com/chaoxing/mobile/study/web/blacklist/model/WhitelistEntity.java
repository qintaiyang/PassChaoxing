package com.chaoxing.mobile.study.web.blacklist.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "WhitelistEntity")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WhitelistEntity implements Parcelable {
    public static final Parcelable.Creator<WhitelistEntity> CREATOR = new C22676a();
    private String blackData;

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private long f83788id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity$a */
    public class C22676a implements Parcelable.Creator<WhitelistEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WhitelistEntity createFromParcel(Parcel in2) {
            return new WhitelistEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WhitelistEntity[] newArray(int size) {
            return new WhitelistEntity[size];
        }
    }

    public WhitelistEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WhitelistEntity(Parcel in2) {
        this.f83788id = in2.readLong();
        this.blackData = in2.readString();
    }

    public String getBlackData() {
        return this.blackData;
    }

    public long getId() {
        return this.f83788id;
    }

    public void setBlackData(String blackData) {
        this.blackData = blackData;
    }

    public void setId(long id2) {
        this.f83788id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f83788id);
        dest.writeString(this.blackData);
    }

    @Ignore
    public WhitelistEntity(long id2, String blackData) {
        this.f83788id = id2;
        this.blackData = blackData;
    }
}
