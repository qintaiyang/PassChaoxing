package androidx.camera.video;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CamcorderProfileProxy;
import androidx.camera.video.FallbackStrategy;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class QualitySelector {
    private static final String TAG = "QualitySelector";
    private final FallbackStrategy mFallbackStrategy;
    private final List<Quality> mPreferredQualityList;

    private static void checkQualityConstantsOrThrow(@NonNull List<Quality> list) {
        for (Quality quality : list) {
            Preconditions.checkArgument(Quality.containsQuality(quality), "qualities contain invalid quality: " + quality);
        }
    }

    @NonNull
    public static QualitySelector from(@NonNull Quality quality) {
        return from(quality, FallbackStrategy.NONE);
    }

    @NonNull
    public static QualitySelector fromOrderedList(@NonNull List<Quality> list) {
        return fromOrderedList(list, FallbackStrategy.NONE);
    }

    @NonNull
    public static QualitySelector from(@NonNull Quality quality, @NonNull FallbackStrategy fallbackStrategy) {
        Preconditions.checkNotNull(quality, "quality cannot be null");
        Preconditions.checkNotNull(fallbackStrategy, "fallbackStrategy cannot be null");
        checkQualityConstantsOrThrow(quality);
        return new QualitySelector(Arrays.asList(quality), fallbackStrategy);
    }

    @NonNull
    public static QualitySelector fromOrderedList(@NonNull List<Quality> list, @NonNull FallbackStrategy fallbackStrategy) {
        Preconditions.checkNotNull(list, "qualities cannot be null");
        Preconditions.checkNotNull(fallbackStrategy, "fallbackStrategy cannot be null");
        Preconditions.checkArgument(!list.isEmpty(), "qualities cannot be empty");
        checkQualityConstantsOrThrow(list);
        return new QualitySelector(list, fallbackStrategy);
    }

    @NonNull
    public String toString() {
        return "QualitySelector{preferredQualities=" + this.mPreferredQualityList + ", fallbackStrategy=" + this.mFallbackStrategy + C37850f.f139769d;
    }

    public QualitySelector(@NonNull List<Quality> list, @NonNull FallbackStrategy fallbackStrategy) {
        boolean z11;
        if (list.isEmpty() && fallbackStrategy == FallbackStrategy.NONE) {
            z11 = false;
        } else {
            z11 = true;
        }
        Preconditions.checkArgument(z11, "No preferred quality and fallback strategy.");
        this.mPreferredQualityList = Collections.unmodifiableList(new ArrayList(list));
        this.mFallbackStrategy = fallbackStrategy;
    }

    private void addByFallbackStrategy(@NonNull List<Quality> list, @NonNull Set<Quality> set) {
        Quality fallbackQuality;
        if (!list.isEmpty() && !set.containsAll(list)) {
            Logger.m1210d(TAG, "Select quality by fallbackStrategy = " + this.mFallbackStrategy);
            FallbackStrategy fallbackStrategy = this.mFallbackStrategy;
            if (fallbackStrategy != FallbackStrategy.NONE) {
                Preconditions.checkState(fallbackStrategy instanceof FallbackStrategy.RuleStrategy, "Currently only support type RuleStrategy");
                FallbackStrategy.RuleStrategy ruleStrategy = (FallbackStrategy.RuleStrategy) this.mFallbackStrategy;
                List<Quality> sortedQualities = Quality.getSortedQualities();
                boolean z11 = false;
                if (ruleStrategy.getFallbackQuality() == Quality.HIGHEST) {
                    fallbackQuality = sortedQualities.get(0);
                } else if (ruleStrategy.getFallbackQuality() == Quality.LOWEST) {
                    fallbackQuality = sortedQualities.get(sortedQualities.size() - 1);
                } else {
                    fallbackQuality = ruleStrategy.getFallbackQuality();
                }
                int iIndexOf = sortedQualities.indexOf(fallbackQuality);
                if (iIndexOf != -1) {
                    z11 = true;
                }
                Preconditions.checkState(z11);
                ArrayList arrayList = new ArrayList();
                for (int i11 = iIndexOf - 1; i11 >= 0; i11--) {
                    Quality quality = sortedQualities.get(i11);
                    if (list.contains(quality)) {
                        arrayList.add(quality);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i12 = iIndexOf + 1; i12 < sortedQualities.size(); i12++) {
                    Quality quality2 = sortedQualities.get(i12);
                    if (list.contains(quality2)) {
                        arrayList2.add(quality2);
                    }
                }
                Logger.m1210d(TAG, "sizeSortedQualities = " + sortedQualities + ", fallback quality = " + fallbackQuality + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
                int fallbackRule = ruleStrategy.getFallbackRule();
                if (fallbackRule != 0) {
                    if (fallbackRule != 1) {
                        if (fallbackRule != 2) {
                            if (fallbackRule != 3) {
                                if (fallbackRule == 4) {
                                    set.addAll(arrayList2);
                                    return;
                                }
                                throw new AssertionError("Unhandled fallback strategy: " + this.mFallbackStrategy);
                            }
                            set.addAll(arrayList2);
                            set.addAll(arrayList);
                            return;
                        }
                        set.addAll(arrayList);
                        return;
                    }
                    set.addAll(arrayList);
                    set.addAll(arrayList2);
                }
            }
        }
    }

    private static void checkQualityConstantsOrThrow(@NonNull Quality quality) {
        Preconditions.checkArgument(Quality.containsQuality(quality), "Invalid quality: " + quality);
    }

    @Nullable
    public static Size getResolution(@NonNull CameraInfo cameraInfo, @NonNull Quality quality) {
        checkQualityConstantsOrThrow(quality);
        CamcorderProfileProxy profile = VideoCapabilities.from(cameraInfo).getProfile(quality);
        if (profile != null) {
            return new Size(profile.getVideoFrameWidth(), profile.getVideoFrameHeight());
        }
        return null;
    }

    @NonNull
    public static List<Quality> getSupportedQualities(@NonNull CameraInfo cameraInfo) {
        return VideoCapabilities.from(cameraInfo).getSupportedQualities();
    }

    public static boolean isQualitySupported(@NonNull CameraInfo cameraInfo, @NonNull Quality quality) {
        return VideoCapabilities.from(cameraInfo).isQualitySupported(quality);
    }

    @NonNull
    public List<Quality> getPrioritizedQualities(@NonNull CameraInfo cameraInfo) {
        List<Quality> supportedQualities = VideoCapabilities.from(cameraInfo).getSupportedQualities();
        if (supportedQualities.isEmpty()) {
            Logger.m1216w(TAG, "No supported quality on the device.");
            return new ArrayList();
        }
        Logger.m1210d(TAG, "supportedQualities = " + supportedQualities);
        Set<Quality> linkedHashSet = new LinkedHashSet<>();
        Iterator<Quality> it = this.mPreferredQualityList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Quality next = it.next();
            if (next == Quality.HIGHEST) {
                linkedHashSet.addAll(supportedQualities);
                break;
            }
            if (next == Quality.LOWEST) {
                ArrayList arrayList = new ArrayList(supportedQualities);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            }
            if (supportedQualities.contains(next)) {
                linkedHashSet.add(next);
            } else {
                Logger.m1216w(TAG, "quality is not supported and will be ignored: " + next);
            }
        }
        addByFallbackStrategy(supportedQualities, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }
}
