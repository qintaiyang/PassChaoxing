package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "praiseTable")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PraiseItem implements Parcelable {
    public static final Parcelable.Creator<PraiseItem> CREATOR = new C22242a();

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private long f81996id;
    private String puid;
    private long recommendId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.PraiseItem$a */
    public class C22242a implements Parcelable.Creator<PraiseItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PraiseItem createFromParcel(Parcel in2) {
            return new PraiseItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PraiseItem[] newArray(int size) {
            return new PraiseItem[size];
        }
    }

    public PraiseItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PraiseItem(Parcel in2) {
        this.f81996id = in2.readLong();
        this.recommendId = in2.readLong();
        this.puid = in2.readString();
    }

    public long getId() {
        return this.f81996id;
    }

    public String getPuid() {
        return this.puid;
    }

    public long getRecommendId() {
        return this.recommendId;
    }

    public void setId(long id2) {
        this.f81996id = id2;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRecommendId(long recommendId) {
        this.recommendId = recommendId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f81996id);
        dest.writeLong(this.recommendId);
        dest.writeString(this.puid);
    }
}
