package com.chaoxing.facedetection.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CollectConfig implements Parcelable {
    public static final Parcelable.Creator<CollectConfig> CREATOR = new C6872a();
    public static final String TAG = "collect_config";
    public static final int TIMEOUT_COLLECT = 2;
    public static final int TIMEOUT_RETRY = 1;
    private int collectStep;
    private int collectTimeoutType;
    private int collectType;
    private boolean isForceOpenUpload;
    private boolean isSupportOpenUpload;
    private int model;
    private String uploadTips;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.bean.CollectConfig$a */
    public class C6872a implements Parcelable.Creator<CollectConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CollectConfig createFromParcel(Parcel parcel) {
            return new CollectConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CollectConfig[] newArray(int i11) {
            return new CollectConfig[i11];
        }
    }

    public CollectConfig() {
        this.collectStep = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCollectStep() {
        return this.collectStep;
    }

    public int getCollectTimeoutType() {
        return this.collectTimeoutType;
    }

    public int getCollectType() {
        return this.collectType;
    }

    public int getModel() {
        return this.model;
    }

    public String getUploadTips() {
        return this.uploadTips;
    }

    public boolean isForceOpenUpload() {
        return this.isForceOpenUpload;
    }

    public boolean isSupportOpenUpload() {
        return this.isSupportOpenUpload;
    }

    public void setCollectStep(int i11) {
        this.collectStep = i11;
    }

    public void setCollectTimeoutType(int i11) {
        this.collectTimeoutType = i11;
    }

    public void setCollectType(int i11) {
        this.collectType = i11;
    }

    public void setForceOpenUpload(boolean z11) {
        this.isForceOpenUpload = z11;
    }

    public void setModel(int i11) {
        this.model = i11;
    }

    public void setSupportOpenUpload(boolean z11) {
        this.isSupportOpenUpload = z11;
    }

    public void setUploadTips(String str) {
        this.uploadTips = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.model);
        parcel.writeInt(this.collectType);
        parcel.writeInt(this.collectStep);
        parcel.writeInt(this.collectTimeoutType);
        parcel.writeByte(this.isSupportOpenUpload ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isForceOpenUpload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.uploadTips);
    }

    public CollectConfig(Parcel parcel) {
        this.collectStep = 1;
        this.model = parcel.readInt();
        this.collectType = parcel.readInt();
        this.collectStep = parcel.readInt();
        this.collectTimeoutType = parcel.readInt();
        this.isSupportOpenUpload = parcel.readByte() != 0;
        this.isForceOpenUpload = parcel.readByte() != 0;
        this.uploadTips = parcel.readString();
    }
}
