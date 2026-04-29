package io.agora.metachat;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatSceneInfo {
    public String mAssets;
    public MetachatAvatarInfo[] mAvatars;
    public String mDescription;
    public String mExtraInfo;
    public String mSceneConfig;
    public long mSceneId;
    public String mSceneLocalVersion;
    public String mSceneName;
    public String mScenePath;
    public String mSceneVersion;
    public String mThumbnailPath;

    public MetachatSceneInfo() {
        this.mSceneId = 0L;
        this.mSceneName = "";
        this.mThumbnailPath = "";
        this.mScenePath = "";
        this.mDescription = "";
        this.mSceneConfig = "";
        this.mAssets = "";
        this.mExtraInfo = "";
        this.mSceneVersion = "";
        this.mSceneLocalVersion = "";
        this.mAvatars = new MetachatAvatarInfo[0];
    }

    @CalledByNative
    public MetachatSceneInfo(long sceneId, String sceneName, String thumbnailPath, String scenePath, String description, String sceneConfig, String assets, String extraInfo, MetachatAvatarInfo[] avatars, String sceneVersion, String sceneLocalVersion) {
        this.mSceneId = sceneId;
        this.mSceneName = sceneName;
        this.mThumbnailPath = thumbnailPath;
        this.mScenePath = scenePath;
        this.mDescription = description;
        this.mSceneConfig = sceneConfig;
        this.mAssets = assets;
        this.mExtraInfo = extraInfo;
        this.mSceneVersion = sceneVersion;
        this.mSceneLocalVersion = sceneLocalVersion;
        this.mAvatars = avatars;
    }

    @CalledByNative
    public String getAssets() {
        return this.mAssets;
    }

    @CalledByNative
    public MetachatAvatarInfo[] getAvatars() {
        return this.mAvatars;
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
    public String getSceneConfig() {
        return this.mSceneConfig;
    }

    @CalledByNative
    public long getSceneId() {
        return this.mSceneId;
    }

    @CalledByNative
    public String getSceneLocalVersion() {
        return this.mSceneLocalVersion;
    }

    @CalledByNative
    public String getSceneName() {
        return this.mSceneName;
    }

    @CalledByNative
    public String getScenePath() {
        return this.mScenePath;
    }

    @CalledByNative
    public String getSceneVersion() {
        return this.mSceneVersion;
    }

    @CalledByNative
    public String getThumbnailPath() {
        return this.mThumbnailPath;
    }
}
