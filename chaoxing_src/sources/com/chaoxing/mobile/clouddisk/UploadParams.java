package com.chaoxing.mobile.clouddisk;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UploadParams implements Parcelable {
    public static final Parcelable.Creator<UploadParams> CREATOR = new C10290a();
    private boolean compressImage;
    private String destination;
    private String fid;
    private String folderId;
    private MirrorConfig mirrorConfig;
    private int mode;
    private String shareId;
    private String uploadConfig;
    private String uploadParams;
    private int yunPanType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.UploadParams$a */
    public class C10290a implements Parcelable.Creator<UploadParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadParams createFromParcel(Parcel in2) {
            return new UploadParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadParams[] newArray(int size) {
            return new UploadParams[size];
        }
    }

    public UploadParams() {
        this.compressImage = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDestination() {
        return this.destination;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public MirrorConfig getMirrorConfig() {
        return this.mirrorConfig;
    }

    public int getMode() {
        return this.mode;
    }

    public String getShareId() {
        return this.shareId;
    }

    public String getUploadConfig() {
        return this.uploadConfig;
    }

    public String getUploadParams() {
        return this.uploadParams;
    }

    public int getYunPanType() {
        return this.yunPanType;
    }

    public boolean isCompressImage() {
        return this.compressImage;
    }

    public void setCompressImage(boolean compressImage) {
        this.compressImage = compressImage;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public void setMirrorConfig(MirrorConfig mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public void setShareId(String shareId) {
        this.shareId = shareId;
    }

    public void setUploadConfig(String uploadConfig) {
        this.uploadConfig = uploadConfig;
    }

    public void setUploadParams(String uploadParams) {
        this.uploadParams = uploadParams;
    }

    public void setYunPanType(int yunPanType) {
        this.yunPanType = yunPanType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mode);
        parcel.writeString(this.destination);
        parcel.writeString(this.uploadConfig);
        parcel.writeString(this.uploadParams);
        parcel.writeString(this.folderId);
        parcel.writeString(this.shareId);
        parcel.writeString(this.fid);
        parcel.writeInt(this.yunPanType);
        parcel.writeParcelable(this.mirrorConfig, i11);
        parcel.writeByte(this.compressImage ? (byte) 1 : (byte) 0);
    }

    public UploadParams(Parcel in2) {
        this.compressImage = false;
        this.mode = in2.readInt();
        this.destination = in2.readString();
        this.uploadConfig = in2.readString();
        this.uploadParams = in2.readString();
        this.folderId = in2.readString();
        this.shareId = in2.readString();
        this.fid = in2.readString();
        this.yunPanType = in2.readInt();
        this.mirrorConfig = (MirrorConfig) in2.readParcelable(MirrorConfig.class.getClassLoader());
        this.compressImage = in2.readByte() != 0;
    }
}
