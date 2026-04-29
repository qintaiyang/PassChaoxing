package com.chaoxing.study.settings.cache;

import android.os.Parcel;
import android.os.Parcelable;
import at.InterfaceC2801b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheFile implements Parcelable {
    public static final Parcelable.Creator<CacheFile> CREATOR = new C24824a();
    private InterfaceC2801b clearExecutor;
    private String name;
    private String path;
    private long size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFile$a */
    public class C24824a implements Parcelable.Creator<CacheFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CacheFile createFromParcel(Parcel in2) {
            return new CacheFile(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CacheFile[] newArray(int size) {
            return new CacheFile[size];
        }
    }

    public CacheFile() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CacheFile(Parcel in2) {
        this.name = in2.readString();
        this.path = in2.readString();
        this.size = in2.readLong();
    }

    public InterfaceC2801b getClearExecutor() {
        return this.clearExecutor;
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
        return this.path;
    }

    public long getSize() {
        return this.size;
    }

    public void setClearExecutor(InterfaceC2801b clearExecutor) {
        this.clearExecutor = clearExecutor;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setSize(long size) {
        this.size = size;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.path);
        dest.writeLong(this.size);
    }
}
