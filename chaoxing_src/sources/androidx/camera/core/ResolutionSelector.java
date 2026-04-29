package androidx.camera.core;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.SizeCoordinate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ResolutionSelector {
    private final boolean mIsHighResolutionEnabled;

    @Nullable
    private final Size mMaxResolution;
    private final int mPreferredAspectRatio;

    @Nullable
    private final Size mPreferredResolution;
    private final SizeCoordinate mSizeCoordinate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {
        private boolean mIsHighResolutionEnabled;

        @Nullable
        private Size mMaxResolution;
        private int mPreferredAspectRatio;

        @Nullable
        private Size mPreferredResolution;

        @NonNull
        private SizeCoordinate mSizeCoordinate;

        public Builder() {
            this.mPreferredAspectRatio = 0;
            this.mPreferredResolution = null;
            this.mSizeCoordinate = SizeCoordinate.CAMERA_SENSOR;
            this.mMaxResolution = null;
            this.mIsHighResolutionEnabled = false;
        }

        @NonNull
        public static Builder fromSelector(@NonNull ResolutionSelector resolutionSelector) {
            return new Builder(resolutionSelector);
        }

        @NonNull
        public ResolutionSelector build() {
            return new ResolutionSelector(this.mPreferredAspectRatio, this.mPreferredResolution, this.mSizeCoordinate, this.mMaxResolution, this.mIsHighResolutionEnabled);
        }

        @NonNull
        public Builder setHighResolutionEnabled(boolean z11) {
            this.mIsHighResolutionEnabled = z11;
            return this;
        }

        @NonNull
        public Builder setMaxResolution(@NonNull Size size) {
            this.mMaxResolution = size;
            return this;
        }

        @NonNull
        public Builder setPreferredAspectRatio(int i11) {
            this.mPreferredAspectRatio = i11;
            return this;
        }

        @NonNull
        public Builder setPreferredResolution(@NonNull Size size) {
            this.mPreferredResolution = size;
            this.mSizeCoordinate = SizeCoordinate.CAMERA_SENSOR;
            return this;
        }

        @NonNull
        public Builder setPreferredResolutionByViewSize(@NonNull Size size) {
            this.mPreferredResolution = size;
            this.mSizeCoordinate = SizeCoordinate.ANDROID_VIEW;
            return this;
        }

        private Builder(@NonNull ResolutionSelector resolutionSelector) {
            this.mPreferredAspectRatio = 0;
            this.mPreferredResolution = null;
            this.mSizeCoordinate = SizeCoordinate.CAMERA_SENSOR;
            this.mMaxResolution = null;
            this.mIsHighResolutionEnabled = false;
            this.mPreferredAspectRatio = resolutionSelector.getPreferredAspectRatio();
            this.mPreferredResolution = resolutionSelector.getPreferredResolution();
            this.mSizeCoordinate = resolutionSelector.getSizeCoordinate();
            this.mMaxResolution = resolutionSelector.getMaxResolution();
            this.mIsHighResolutionEnabled = resolutionSelector.isHighResolutionEnabled();
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size getMaxResolution() {
        return this.mMaxResolution;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public int getPreferredAspectRatio() {
        return this.mPreferredAspectRatio;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size getPreferredResolution() {
        return this.mPreferredResolution;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SizeCoordinate getSizeCoordinate() {
        return this.mSizeCoordinate;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isHighResolutionEnabled() {
        return this.mIsHighResolutionEnabled;
    }

    public ResolutionSelector(int i11, @Nullable Size size, @NonNull SizeCoordinate sizeCoordinate, @Nullable Size size2, boolean z11) {
        this.mPreferredAspectRatio = i11;
        this.mPreferredResolution = size;
        this.mSizeCoordinate = sizeCoordinate;
        this.mMaxResolution = size2;
        this.mIsHighResolutionEnabled = z11;
    }
}
