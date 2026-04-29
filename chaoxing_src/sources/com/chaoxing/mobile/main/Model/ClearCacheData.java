package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClearCacheData implements Parcelable {
    public static final Parcelable.Creator<ClearCacheData> CREATOR = new C16879a();
    private ClearCacheItem courseCache;
    private long downloadSize;
    private boolean isClearDownload;
    private boolean isClearSystem;
    private ClearCacheItem shelfCache;
    private ClearCacheItem subjectCache;
    private long systemSize;
    private long totalSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.ClearCacheData$a */
    public class C16879a implements Parcelable.Creator<ClearCacheData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClearCacheData createFromParcel(Parcel in2) {
            return new ClearCacheData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClearCacheData[] newArray(int size) {
            return new ClearCacheData[size];
        }
    }

    public ClearCacheData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClearCacheData(Parcel in2) {
        this.totalSize = in2.readLong();
        this.systemSize = in2.readLong();
        this.downloadSize = in2.readLong();
        this.isClearSystem = in2.readByte() != 0;
        this.isClearDownload = in2.readByte() != 0;
        this.courseCache = (ClearCacheItem) in2.readParcelable(ClearCacheItem.class.getClassLoader());
        this.subjectCache = (ClearCacheItem) in2.readParcelable(ClearCacheItem.class.getClassLoader());
        this.shelfCache = (ClearCacheItem) in2.readParcelable(ClearCacheItem.class.getClassLoader());
    }

    public ClearCacheItem getCourseCache() {
        return this.courseCache;
    }

    public long getDownloadSize() {
        return this.downloadSize;
    }

    public ClearCacheItem getShelfCache() {
        return this.shelfCache;
    }

    public ClearCacheItem getSubjectCache() {
        return this.subjectCache;
    }

    public long getSystemSize() {
        return this.systemSize;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public boolean isClearDownload() {
        return this.isClearDownload;
    }

    public boolean isClearSystem() {
        return this.isClearSystem;
    }

    public void setClearDownload(boolean clearDownload) {
        this.isClearDownload = clearDownload;
    }

    public void setClearSystem(boolean clearSystem) {
        this.isClearSystem = clearSystem;
    }

    public void setCourseCache(ClearCacheItem courseCache) {
        this.courseCache = courseCache;
    }

    public void setDownloadSize(long downloadSize) {
        this.downloadSize = downloadSize;
    }

    public void setShelfCache(ClearCacheItem shelfCache) {
        this.shelfCache = shelfCache;
    }

    public void setSubjectCache(ClearCacheItem subjectCache) {
        this.subjectCache = subjectCache;
    }

    public void setSystemSize(long systemSize) {
        this.systemSize = systemSize;
    }

    public void setTotalSize(long totalSize) {
        this.totalSize = totalSize;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.totalSize);
        parcel.writeLong(this.systemSize);
        parcel.writeLong(this.downloadSize);
        parcel.writeByte(this.isClearSystem ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isClearDownload ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.courseCache, i11);
        parcel.writeParcelable(this.subjectCache, i11);
        parcel.writeParcelable(this.shelfCache, i11);
    }
}
