package com.chaoxing.study.contacts.blacklist.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "BlackedPersonEntity")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BlackedPersonEntity implements Parcelable {
    public static final Parcelable.Creator<BlackedPersonEntity> CREATOR = new C24162a();
    private int deleted;
    private String desc;
    private String fullPinyin;
    private String name;
    private String pic;
    private String simplepinyin;

    @NonNull
    @PrimaryKey
    private String thePuid;
    private int type;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity$a */
    public class C24162a implements Parcelable.Creator<BlackedPersonEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlackedPersonEntity createFromParcel(Parcel in2) {
            return new BlackedPersonEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BlackedPersonEntity[] newArray(int size) {
            return new BlackedPersonEntity[size];
        }
    }

    public BlackedPersonEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BlackedPersonEntity(Parcel in2) {
        this.deleted = in2.readInt();
        this.desc = in2.readString();
        this.fullPinyin = in2.readString();
        this.name = in2.readString();
        this.pic = in2.readString();
        this.simplepinyin = in2.readString();
        this.thePuid = in2.readString();
        this.type = in2.readInt();
        this.updateTime = in2.readLong();
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getFullPinyin() {
        return this.fullPinyin;
    }

    public String getName() {
        return this.name;
    }

    public String getPic() {
        return this.pic;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public String getThePuid() {
        return this.thePuid;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setDeleted(int deleted) {
        this.deleted = deleted;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setFullPinyin(String fullPinyin) {
        this.fullPinyin = fullPinyin;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setSimplepinyin(String simplepinyin) {
        this.simplepinyin = simplepinyin;
    }

    public void setThePuid(String thePuid) {
        this.thePuid = thePuid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.deleted);
        dest.writeString(this.desc);
        dest.writeString(this.fullPinyin);
        dest.writeString(this.name);
        dest.writeString(this.pic);
        dest.writeString(this.simplepinyin);
        dest.writeString(this.thePuid);
        dest.writeInt(this.type);
        dest.writeLong(this.updateTime);
    }
}
