package com.chaoxing.mobile.study.home.mainpage2.school.p254db.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.TypeConverters;
import com.chaoxing.mobile.resource.Resource;
import p502d2.C32377b;
import p821on.C38258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TypeConverters({C38258a.class})
@Entity(primaryKeys = {"cata_id", C32377b.f125354h}, tableName = "school_app_cache")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolAppCache implements Parcelable {
    public static final Parcelable.Creator<SchoolAppCache> CREATOR = new C22486a();

    @NonNull
    @ColumnInfo(name = "cata_id")
    private String cataId;

    @ColumnInfo(name = "create_time")
    private long createTime;

    @NonNull
    @ColumnInfo(name = C32377b.f125354h)
    private String key;

    @ColumnInfo(name = "pid")
    private String pid;

    @ColumnInfo(name = "resource")
    private Resource resource;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "update_time")
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.db.model.SchoolAppCache$a */
    public class C22486a implements Parcelable.Creator<SchoolAppCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SchoolAppCache createFromParcel(Parcel in2) {
            return new SchoolAppCache(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SchoolAppCache[] newArray(int size) {
            return new SchoolAppCache[size];
        }
    }

    public SchoolAppCache(@NonNull String cataId, @NonNull String key) {
        this.cataId = cataId;
        this.key = key;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String getCataId() {
        return this.cataId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    @NonNull
    public String getKey() {
        return this.key;
    }

    public String getPid() {
        return this.pid;
    }

    public Resource getResource() {
        return this.resource;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setCataId(@NonNull String cataId) {
        this.cataId = cataId;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setKey(@NonNull String key) {
        this.key = key;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.cataId);
        dest.writeString(this.key);
        dest.writeString(this.pid);
        dest.writeString(this.title);
        dest.writeParcelable(this.resource, flags);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
    }

    public SchoolAppCache(Parcel in2) {
        this.cataId = in2.readString();
        this.key = in2.readString();
        this.pid = in2.readString();
        this.title = in2.readString();
        this.resource = (Resource) in2.readParcelable(Resource.class.getClassLoader());
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
    }
}
