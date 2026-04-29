package com.chaoxing.study.settings.cache;

import android.os.Parcel;
import android.os.Parcelable;
import at.InterfaceC2800a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheItem implements Parcelable {
    public static final Parcelable.Creator<CacheItem> CREATOR = new C24849a();
    private boolean deleteInclusive;
    private InterfaceC2800a deletedCallback;
    private boolean details;
    private List<CacheFile> fileList;
    private String key;
    private long size;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheItem$a */
    public class C24849a implements Parcelable.Creator<CacheItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CacheItem createFromParcel(Parcel in2) {
            return new CacheItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CacheItem[] newArray(int size) {
            return new CacheItem[size];
        }
    }

    public CacheItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CacheItem(Parcel in2) {
        this.key = in2.readString();
        this.title = in2.readString();
        this.size = in2.readLong();
        this.fileList = in2.createTypedArrayList(CacheFile.CREATOR);
        this.details = in2.readByte() != 0;
        this.deleteInclusive = in2.readByte() != 0;
    }

    public InterfaceC2800a getDeletedCallback() {
        return this.deletedCallback;
    }

    public List<CacheFile> getFileList() {
        return this.fileList;
    }

    public String getKey() {
        return this.key;
    }

    public long getSize() {
        return this.size;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isDeleteInclusive() {
        return this.deleteInclusive;
    }

    public boolean isDetails() {
        return this.details;
    }

    public void setDeleteInclusive(boolean deleteInclusive) {
        this.deleteInclusive = deleteInclusive;
    }

    public void setDeletedCallback(InterfaceC2800a deletedCallback) {
        this.deletedCallback = deletedCallback;
    }

    public void setDetails(boolean details) {
        this.details = details;
    }

    public void setFileList(List<CacheFile> fileList) {
        this.fileList = fileList;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.key);
        parcel.writeString(this.title);
        parcel.writeLong(this.size);
        parcel.writeTypedList(this.fileList);
        parcel.writeByte(this.details ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.deleteInclusive ? (byte) 1 : (byte) 0);
    }
}
