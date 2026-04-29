package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "QRcodeToChatLimiteEntity")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class QRcodeToChatLimiteEntity implements Parcelable {
    public static final Parcelable.Creator<QRcodeToChatLimiteEntity> CREATOR = new C8603a();

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private long f28167id;
    private long sendTime;
    private String toUid;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.QRcodeToChatLimiteEntity$a */
    public class C8603a implements Parcelable.Creator<QRcodeToChatLimiteEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public QRcodeToChatLimiteEntity createFromParcel(Parcel in2) {
            return new QRcodeToChatLimiteEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public QRcodeToChatLimiteEntity[] newArray(int size) {
            return new QRcodeToChatLimiteEntity[size];
        }
    }

    public QRcodeToChatLimiteEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public QRcodeToChatLimiteEntity(Parcel in2) {
        this.f28167id = in2.readLong();
        this.uid = in2.readString();
        this.toUid = in2.readString();
        this.sendTime = in2.readLong();
    }

    public long getId() {
        return this.f28167id;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public String getToUid() {
        return this.toUid;
    }

    public String getUid() {
        return this.uid;
    }

    public void setId(long id2) {
        this.f28167id = id2;
    }

    public void setSendTime(long sendTime) {
        this.sendTime = sendTime;
    }

    public void setToUid(String toUid) {
        this.toUid = toUid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f28167id);
        dest.writeString(this.uid);
        dest.writeString(this.toUid);
        dest.writeLong(this.sendTime);
    }
}
