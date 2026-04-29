package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class UseCaseGroup {

    @NonNull
    private final List<CameraEffect> mEffects;

    @NonNull
    private final List<UseCase> mUseCases;

    @Nullable
    private final ViewPort mViewPort;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {
        private static final List<Integer> SUPPORTED_TARGETS = Arrays.asList(1, 4);
        private ViewPort mViewPort;
        private final List<UseCase> mUseCases = new ArrayList();
        private final List<CameraEffect> mEffects = new ArrayList();

        private void checkEffectTargets() {
            HashMap map = new HashMap();
            for (CameraEffect cameraEffect : this.mEffects) {
                int targets = cameraEffect.getTargets();
                if (!SUPPORTED_TARGETS.contains(Integer.valueOf(targets))) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Target %s is not in the supported list %s.", getHumanReadableTargets(targets), getHumanReadableSupportedTargets()));
                }
                if (map.containsKey(Integer.valueOf(cameraEffect.getTargets()))) {
                    Locale locale = Locale.US;
                    CameraEffect cameraEffect2 = (CameraEffect) map.get(Integer.valueOf(cameraEffect.getTargets()));
                    Objects.requireNonNull(cameraEffect2);
                    throw new IllegalArgumentException(String.format(locale, "%s and %s contain duplicate targets %s.", cameraEffect2.getClass().getName(), cameraEffect.getClass().getName(), getHumanReadableTargets(targets)));
                }
                map.put(Integer.valueOf(cameraEffect.getTargets()), cameraEffect);
            }
        }

        public static String getHumanReadableSupportedTargets() {
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = SUPPORTED_TARGETS.iterator();
            while (it.hasNext()) {
                arrayList.add(getHumanReadableTargets(it.next().intValue()));
            }
            return "[" + C0643f1.m1241a(", ", arrayList) + "]";
        }

        public static String getHumanReadableTargets(int i11) {
            ArrayList arrayList = new ArrayList();
            if ((i11 & 4) != 0) {
                arrayList.add("IMAGE_CAPTURE");
            }
            if ((i11 & 1) != 0) {
                arrayList.add("PREVIEW");
            }
            if ((i11 & 2) != 0) {
                arrayList.add("VIDEO_CAPTURE");
            }
            return C0643f1.m1241a("|", arrayList);
        }

        @NonNull
        public Builder addEffect(@NonNull CameraEffect cameraEffect) {
            this.mEffects.add(cameraEffect);
            return this;
        }

        @NonNull
        public Builder addUseCase(@NonNull UseCase useCase) {
            this.mUseCases.add(useCase);
            return this;
        }

        @NonNull
        public UseCaseGroup build() {
            Preconditions.checkArgument(!this.mUseCases.isEmpty(), "UseCase must not be empty.");
            checkEffectTargets();
            return new UseCaseGroup(this.mViewPort, this.mUseCases, this.mEffects);
        }

        @NonNull
        public Builder setViewPort(@NonNull ViewPort viewPort) {
            this.mViewPort = viewPort;
            return this;
        }
    }

    @NonNull
    public List<CameraEffect> getEffects() {
        return this.mEffects;
    }

    @NonNull
    public List<UseCase> getUseCases() {
        return this.mUseCases;
    }

    @Nullable
    public ViewPort getViewPort() {
        return this.mViewPort;
    }

    public UseCaseGroup(@Nullable ViewPort viewPort, @NonNull List<UseCase> list, @NonNull List<CameraEffect> list2) {
        this.mViewPort = viewPort;
        this.mUseCases = list;
        this.mEffects = list2;
    }
}
