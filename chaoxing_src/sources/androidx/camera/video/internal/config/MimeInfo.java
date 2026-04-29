package androidx.camera.video.internal.config;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.CamcorderProfileProxy;
import androidx.camera.video.internal.config.AutoValue_MimeInfo;
import androidx.camera.video.internal.encoder.EncoderConfig;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC40103c
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class MimeInfo {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c.a
    public static abstract class Builder {
        @NonNull
        public abstract MimeInfo build();

        @NonNull
        public abstract Builder setCompatibleCamcorderProfile(@Nullable CamcorderProfileProxy camcorderProfileProxy);

        @NonNull
        public abstract Builder setMimeType(@NonNull String str);

        @NonNull
        public abstract Builder setProfile(int i11);
    }

    @Nullable
    public abstract CamcorderProfileProxy getCompatibleCamcorderProfile();

    @NonNull
    public abstract String getMimeType();

    public abstract int getProfile();

    @NonNull
    public static Builder builder(@NonNull String str) {
        return new AutoValue_MimeInfo.Builder().setMimeType(str).setProfile(EncoderConfig.CODEC_PROFILE_NONE);
    }
}
