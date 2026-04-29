package io.agora.metachat;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatUserAvatarConfig {
    public String mAvatarCode = "";
    public boolean mLocalVisible = false;
    public boolean mRemoteVisible = false;
    public boolean mSyncPosition = false;

    @CalledByNative
    public String getAvatarCode() {
        return this.mAvatarCode;
    }

    @CalledByNative
    public boolean getLocalVisible() {
        return this.mLocalVisible;
    }

    @CalledByNative
    public boolean getRemoteVisible() {
        return this.mRemoteVisible;
    }

    @CalledByNative
    public boolean getSyncPosition() {
        return this.mSyncPosition;
    }
}
