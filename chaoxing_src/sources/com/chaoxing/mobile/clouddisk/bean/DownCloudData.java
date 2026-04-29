package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "cloud_down")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DownCloudData implements Parcelable, Comparable<DownCloudData> {
    public static final Parcelable.Creator<DownCloudData> CREATOR = new C10327a();
    private String content;
    private long downSize;
    private int downState;

    /* renamed from: id */
    @NonNull
    @PrimaryKey
    private String f34961id;
    private long lastInsertTime;
    private String localPath;
    private String name;
    private String objectId;
    private String puid;
    private String remoteUrl;
    private String resId;

    @Ignore
    private String speed;
    private long totalSize;
    private int type;

    @Ignore
    private int viewType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DownState {
        STATE_PREPARE,
        STATE_DOWNLOADING,
        STATE_PAUSE,
        STATE_COMPLETE,
        STATE_ERROR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DownType {
        TYPE_PERSONAL_CLOUD,
        TYPE_PERSONAL_CLOUD_MIRROR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.DownCloudData$a */
    public class C10327a implements Parcelable.Creator<DownCloudData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownCloudData createFromParcel(Parcel in2) {
            return new DownCloudData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownCloudData[] newArray(int size) {
            return new DownCloudData[size];
        }
    }

    public DownCloudData() {
        this.type = DownType.TYPE_PERSONAL_CLOUD.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(DownCloudData rhs) {
        long j11 = this.lastInsertTime;
        long j12 = rhs.lastInsertTime;
        return (j11 != j12 && j11 > j12) ? -1 : 0;
    }

    public String getContent() {
        return this.content;
    }

    public long getDownSize() {
        return this.downSize;
    }

    public int getDownState() {
        return this.downState;
    }

    @NonNull
    public String getId() {
        return this.f34961id;
    }

    public long getLastInsertTime() {
        return this.lastInsertTime;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getName() {
        return this.name;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getRemoteUrl() {
        return this.remoteUrl;
    }

    public String getResId() {
        return this.resId;
    }

    public String getSpeed() {
        return this.speed;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public int getType() {
        return this.type;
    }

    public int getViewType() {
        return this.viewType;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDownSize(long downSize) {
        this.downSize = downSize;
    }

    public void setDownState(int downState) {
        this.downState = downState;
    }

    public void setId(@NonNull String id2) {
        this.f34961id = id2;
    }

    public void setLastInsertTime(long lastInsertTime) {
        this.lastInsertTime = lastInsertTime;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRemoteUrl(String remoteUrl) {
        this.remoteUrl = remoteUrl;
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }

    public void setTotalSize(long totalSize) {
        this.totalSize = totalSize;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f34961id);
        dest.writeInt(this.type);
        dest.writeString(this.resId);
        dest.writeString(this.objectId);
        dest.writeString(this.localPath);
        dest.writeString(this.name);
        dest.writeInt(this.downState);
        dest.writeLong(this.totalSize);
        dest.writeLong(this.downSize);
        dest.writeInt(this.viewType);
        dest.writeString(this.speed);
        dest.writeString(this.puid);
        dest.writeLong(this.lastInsertTime);
        dest.writeString(this.remoteUrl);
        dest.writeString(this.content);
    }

    public DownCloudData(Parcel in2) {
        this.type = DownType.TYPE_PERSONAL_CLOUD.ordinal();
        this.f34961id = in2.readString();
        this.type = in2.readInt();
        this.resId = in2.readString();
        this.objectId = in2.readString();
        this.localPath = in2.readString();
        this.name = in2.readString();
        this.downState = in2.readInt();
        this.totalSize = in2.readLong();
        this.downSize = in2.readLong();
        this.viewType = in2.readInt();
        this.speed = in2.readString();
        this.puid = in2.readString();
        this.lastInsertTime = in2.readLong();
        this.remoteUrl = in2.readString();
        this.content = in2.readString();
    }
}
