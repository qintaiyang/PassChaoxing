package com.chaoxing.videoplayer.cache2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import bw.C3029b;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = C3029b.f3314i)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoCache implements Parcelable {
    public static final Parcelable.Creator<VideoCache> CREATOR = new C24971a();

    @Ignore
    private CacheConfig cacheConfig;

    @ColumnInfo(name = "cacheDir")
    private String cacheDir;

    @NonNull
    @PrimaryKey
    @ColumnInfo(name = "cacheId")
    private String cacheId;

    @Ignore
    private String clarity;

    @ColumnInfo(name = C41381a.f150575i)
    private long createTime;

    @ColumnInfo(name = "data")
    private String data;

    @ColumnInfo(name = "objectId")
    private String objectId;

    @ColumnInfo(name = "updateTime")
    private long updateTime;

    @ColumnInfo(name = "url")
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.cache2.VideoCache$a */
    public class C24971a implements Parcelable.Creator<VideoCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoCache createFromParcel(Parcel in2) {
            return new VideoCache(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoCache[] newArray(int size) {
            return new VideoCache[size];
        }
    }

    public VideoCache() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoCache(Parcel in2) {
        this.cacheId = in2.readString();
        this.url = in2.readString();
        this.objectId = in2.readString();
        this.clarity = in2.readString();
        this.data = in2.readString();
        this.cacheDir = in2.readString();
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.cacheConfig = (CacheConfig) in2.readParcelable(CacheConfig.class.getClassLoader());
    }

    public CacheConfig getCacheConfig() {
        return this.cacheConfig;
    }

    public String getCacheDir() {
        return this.cacheDir;
    }

    public String getCacheId() {
        return this.cacheId;
    }

    public String getClarity() {
        return this.clarity;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getData() {
        return this.data;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCacheConfig(CacheConfig cacheConfig) {
        this.cacheConfig = cacheConfig;
    }

    public void setCacheDir(String cacheDir) {
        this.cacheDir = cacheDir;
    }

    public void setCacheId(String cacheId) {
        this.cacheId = cacheId;
    }

    public void setClarity(String clarity) {
        this.clarity = clarity;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.cacheId);
        dest.writeString(this.url);
        dest.writeString(this.objectId);
        dest.writeString(this.clarity);
        dest.writeString(this.data);
        dest.writeString(this.cacheDir);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
        dest.writeParcelable(this.cacheConfig, flags);
    }
}
