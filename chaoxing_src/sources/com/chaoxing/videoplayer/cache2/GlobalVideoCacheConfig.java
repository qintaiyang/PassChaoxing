package com.chaoxing.videoplayer.cache2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GlobalVideoCacheConfig implements Parcelable {
    public static final Parcelable.Creator<GlobalVideoCacheConfig> CREATOR = new C24970a();
    private long cacheSizeKB;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.cache2.GlobalVideoCacheConfig$a */
    public class C24970a implements Parcelable.Creator<GlobalVideoCacheConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GlobalVideoCacheConfig createFromParcel(Parcel in2) {
            return new GlobalVideoCacheConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GlobalVideoCacheConfig[] newArray(int size) {
            return new GlobalVideoCacheConfig[size];
        }
    }

    public GlobalVideoCacheConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GlobalVideoCacheConfig(Parcel in2) {
        this.cacheSizeKB = in2.readLong();
    }

    public long getCacheSizeKB() {
        return this.cacheSizeKB;
    }

    public void setCacheSizeKB(long cacheSizeKB) {
        this.cacheSizeKB = cacheSizeKB;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeLong(this.cacheSizeKB);
    }
}
