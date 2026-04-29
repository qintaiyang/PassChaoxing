package com.chaoxing.videoplayer.cache2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheConfig implements Parcelable {
    public static final int CACHE = 1;
    public static final int CACHE_ONETIME = 2;
    public static final Parcelable.Creator<CacheConfig> CREATOR = new C24968a();
    public static final int NO_CACHE = 0;
    private int cacheMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.cache2.CacheConfig$a */
    public class C24968a implements Parcelable.Creator<CacheConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CacheConfig createFromParcel(Parcel in2) {
            return new CacheConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CacheConfig[] newArray(int size) {
            return new CacheConfig[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.videoplayer.cache2.CacheConfig$b */
    public @interface InterfaceC24969b {
    }

    private CacheConfig(int cacheMode) {
        this.cacheMode = cacheMode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static CacheConfig defaultCache() {
        return new CacheConfig(1);
    }

    public static CacheConfig noCache() {
        return new CacheConfig(0);
    }

    public static CacheConfig oneTimeCache() {
        return new CacheConfig(2);
    }

    public boolean enableCache() {
        return this.cacheMode > 0;
    }

    public int getCacheMode() {
        return this.cacheMode;
    }

    public void setCacheMode(int cacheMode) {
        this.cacheMode = cacheMode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.cacheMode);
    }

    public CacheConfig(Parcel in2) {
        this.cacheMode = 0;
        this.cacheMode = in2.readInt();
    }
}
