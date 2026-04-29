package com.chaoxing.mobile.downloadcenter.download;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DownloadTask implements Parcelable {
    public static final Parcelable.Creator<DownloadTask> CREATOR = new C12042a();
    private int cateId;
    private String content;
    private int count;
    private volatile DownloadState downloadState;
    private String enclosure;
    private String enclosure1;
    private String fileName;
    private String filePath;
    private long finishedSize;

    /* renamed from: id */
    private String f41426id;
    private boolean isAllowDownOnNoWifi;
    private int percent;
    private int speed;
    private int sum;
    private String thumbnail;
    private String title;
    private long totalSize;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.download.DownloadTask$a */
    public class C12042a implements Parcelable.Creator<DownloadTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadTask createFromParcel(Parcel in2) {
            return new DownloadTask(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadTask[] newArray(int size) {
            return new DownloadTask[size];
        }
    }

    public DownloadTask() {
        this.downloadState = DownloadState.INITIALIZE;
        this.isAllowDownOnNoWifi = false;
        this.sum = 0;
        this.count = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadTask downloadTask = (DownloadTask) obj;
        String str = this.f41426id;
        if (str == null) {
            if (downloadTask.f41426id != null) {
                return false;
            }
        } else if (!str.equals(downloadTask.f41426id)) {
            return false;
        }
        return true;
    }

    public int getCateId() {
        return this.cateId;
    }

    public String getContent() {
        return this.content;
    }

    public int getCount() {
        return this.count;
    }

    public DownloadState getDownloadState() {
        return this.downloadState;
    }

    public String getEnclosure() {
        return this.enclosure;
    }

    public String getEnclosure1() {
        return this.enclosure1;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public long getFinishedSize() {
        return this.finishedSize;
    }

    public String getId() {
        return this.f41426id;
    }

    public int getPercent() {
        return this.percent;
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getSum() {
        return this.sum;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.fileName;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.filePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public boolean isAllowDownOnNoWifi() {
        return this.isAllowDownOnNoWifi;
    }

    public void setAllowDownOnNoWifi(boolean allowDownOnNoWifi) {
        this.isAllowDownOnNoWifi = allowDownOnNoWifi;
    }

    public void setCateId(int cateId) {
        this.cateId = cateId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public DownloadTask setCount(int count) {
        this.count = count;
        return this;
    }

    public DownloadTask setDownloadState(DownloadState downloadState) {
        this.downloadState = downloadState;
        return this;
    }

    public DownloadTask setEnclosure(String enclosure) {
        this.enclosure = enclosure;
        return this;
    }

    public DownloadTask setEnclosure1(String enclosure1) {
        this.enclosure1 = enclosure1;
        return this;
    }

    public DownloadTask setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    public DownloadTask setFilePath(String filePath) {
        this.filePath = filePath;
        return this;
    }

    public DownloadTask setFinishedSize(long finishedSize) {
        this.finishedSize = finishedSize;
        return this;
    }

    public DownloadTask setId(String id2) {
        this.f41426id = id2;
        return this;
    }

    public DownloadTask setPercent(int percent) {
        this.percent = percent;
        return this;
    }

    public DownloadTask setSpeed(int speed) {
        this.speed = speed;
        return this;
    }

    public DownloadTask setSum(int sum) {
        this.sum = sum;
        return this;
    }

    public DownloadTask setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
        return this;
    }

    public DownloadTask setTitle(String title) {
        this.title = title;
        return this;
    }

    public DownloadTask setTotalSize(long totalSize) {
        this.totalSize = totalSize;
        return this;
    }

    public DownloadTask setUrl(String url) {
        this.url = url;
        return this;
    }

    public String toString() {
        return "DownloadTask [url=" + this.url + ", finishedSize=" + this.finishedSize + ", totalSize=" + this.totalSize + ", dlPercent=" + this.percent + ", downloadState=" + this.downloadState + ", fileName=" + this.fileName + ", title=" + this.title + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.url);
        parcel.writeString(this.fileName);
        parcel.writeString(this.title);
        parcel.writeString(this.thumbnail);
        parcel.writeString(this.filePath);
        parcel.writeLong(this.finishedSize);
        parcel.writeLong(this.totalSize);
        parcel.writeInt(this.percent);
        parcel.writeInt(this.speed);
        parcel.writeString(this.enclosure);
        parcel.writeString(this.f41426id);
        parcel.writeByte(this.isAllowDownOnNoWifi ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.cateId);
        parcel.writeInt(this.sum);
        parcel.writeInt(this.count);
        parcel.writeString(this.enclosure1);
        parcel.writeString(this.content);
    }

    public DownloadTask(Parcel in2) {
        this.downloadState = DownloadState.INITIALIZE;
        this.isAllowDownOnNoWifi = false;
        this.sum = 0;
        this.count = 0;
        this.url = in2.readString();
        this.fileName = in2.readString();
        this.title = in2.readString();
        this.thumbnail = in2.readString();
        this.filePath = in2.readString();
        this.finishedSize = in2.readLong();
        this.totalSize = in2.readLong();
        this.percent = in2.readInt();
        this.speed = in2.readInt();
        this.enclosure = in2.readString();
        this.f41426id = in2.readString();
        this.isAllowDownOnNoWifi = in2.readByte() != 0;
        this.cateId = in2.readInt();
        this.sum = in2.readInt();
        this.count = in2.readInt();
        this.enclosure1 = in2.readString();
        this.content = in2.readString();
    }

    public DownloadTask(String id2, String url, String filePath, String fileName, String title, String thumbnail, int cateid) {
        this(id2, url, filePath, fileName, title, thumbnail, null, null, cateid);
    }

    public DownloadTask(String id2, String url, String filePath, String fileName, String title, String thumbnail, String enclosure, int cateid) {
        this(id2, url, filePath, fileName, title, thumbnail, enclosure, null, cateid);
    }

    public DownloadTask(String id2, String url, String filePath, String fileName, String title, String thumbnail, String enclosure, String enclosure1, int cateid) {
        this.downloadState = DownloadState.INITIALIZE;
        this.isAllowDownOnNoWifi = false;
        this.sum = 0;
        this.count = 0;
        this.url = url;
        this.fileName = fileName;
        this.title = title;
        this.thumbnail = thumbnail;
        this.filePath = filePath;
        this.enclosure = enclosure;
        this.f41426id = id2;
        this.cateId = cateid;
        this.enclosure1 = enclosure1;
    }
}
