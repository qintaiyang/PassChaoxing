package com.chaoxing.mobile.study.web.blacklist.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "BlacklistEntity")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BlacklistEntity implements Parcelable {
    public static final Parcelable.Creator<BlacklistEntity> CREATOR = new C22675a();
    private String blackData;

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private long f83787id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity$a */
    public class C22675a implements Parcelable.Creator<BlacklistEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlacklistEntity createFromParcel(Parcel in2) {
            return new BlacklistEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BlacklistEntity[] newArray(int size) {
            return new BlacklistEntity[size];
        }
    }

    public BlacklistEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BlacklistEntity(Parcel in2) {
        this.f83787id = in2.readLong();
        this.blackData = in2.readString();
    }

    public String getBlackData() {
        return this.blackData;
    }

    public long getId() {
        return this.f83787id;
    }

    public void setBlackData(String blackData) {
        this.blackData = blackData;
    }

    public void setId(long id2) {
        this.f83787id = id2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f83787id);
        dest.writeString(this.blackData);
    }
}
