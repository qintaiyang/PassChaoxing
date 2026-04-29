package io.agora.metachat;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatAvatarInfo {
    public String mAssets;
    public String mAvatarCode;
    public long mAvatarId;
    public String mAvatarName;
    public String mAvatarPath;
    public String mDescription;
    public String mExtraInfo;
    public String mThumbnailPath;

    public MetachatAvatarInfo() {
        this.mAvatarId = 0L;
        this.mAvatarCode = "";
        this.mAvatarName = "";
        this.mDescription = "";
        this.mAvatarPath = "";
        this.mThumbnailPath = "";
        this.mAssets = "";
        this.mExtraInfo = "";
    }

    @CalledByNative
    public MetachatAvatarInfo(long avatarId, String avatarCode, String avatarName, String descript, String avatarPath, String thumbnailPath, String assets, String extraInfo) {
        this.mAvatarId = avatarId;
        this.mAvatarCode = avatarCode;
        this.mAvatarName = avatarName;
        this.mDescription = descript;
        this.mAvatarPath = avatarPath;
        this.mThumbnailPath = thumbnailPath;
        this.mAssets = assets;
        this.mExtraInfo = extraInfo;
    }

    @CalledByNative
    public String getAssets() {
        return this.mAssets;
    }

    @CalledByNative
    public String getAvatarCode() {
        return this.mAvatarCode;
    }

    @CalledByNative
    public long getAvatarId() {
        return this.mAvatarId;
    }

    @CalledByNative
    public String getAvatarName() {
        return this.mAvatarName;
    }

    @CalledByNative
    public String getAvatarPath() {
        return this.mAvatarPath;
    }

    @CalledByNative
    public String getDescription() {
        return this.mDescription;
    }

    @CalledByNative
    public String getExtraInfo() {
        return this.mExtraInfo;
    }

    @CalledByNative
    public String getThumbnailPath() {
        return this.mThumbnailPath;
    }
}
