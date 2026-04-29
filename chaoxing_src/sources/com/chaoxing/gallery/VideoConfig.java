package com.chaoxing.gallery;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoConfig implements Parcelable {
    public static final Parcelable.Creator<VideoConfig> CREATOR = new C7442a();
    public static final long DEFAULT_LIMIT_SIZE = 209715200;
    public long maxLimitSize;
    public boolean supportLimitSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.VideoConfig$a */
    public class C7442a implements Parcelable.Creator<VideoConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoConfig createFromParcel(Parcel parcel) {
            return new VideoConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoConfig[] newArray(int i11) {
            return new VideoConfig[i11];
        }
    }

    private VideoConfig() {
        this.maxLimitSize = 209715200L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static VideoConfig create(boolean z11) {
        VideoConfig videoConfig = new VideoConfig();
        videoConfig.supportLimitSize = z11;
        return videoConfig;
    }

    public VideoConfig setMaxLimitSize(long j11) {
        this.maxLimitSize = j11;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.supportLimitSize ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.maxLimitSize);
    }

    public VideoConfig(Parcel parcel) {
        this.maxLimitSize = 209715200L;
        this.supportLimitSize = parcel.readByte() != 0;
        this.maxLimitSize = parcel.readLong();
    }
}
