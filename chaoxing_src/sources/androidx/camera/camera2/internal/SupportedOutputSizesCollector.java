package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.StreamConfigurationMapCompat;
import androidx.camera.camera2.internal.compat.workaround.ExcludedSupportedSizesContainer;
import androidx.camera.camera2.internal.compat.workaround.ResolutionCorrector;
import androidx.camera.camera2.internal.compat.workaround.TargetAspectRatio;
import androidx.camera.core.Logger;
import androidx.camera.core.ResolutionSelector;
import androidx.camera.core.impl.SizeCoordinate;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.utils.AspectRatioUtil;
import androidx.camera.core.impl.utils.CameraOrientationUtil;
import androidx.camera.core.impl.utils.CompareSizesByArea;
import androidx.camera.core.internal.utils.SizeUtil;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class SupportedOutputSizesCollector {
    private static final String TAG = "SupportedOutputSizesCollector";
    private final Size mActiveArraySize;
    private final String mCameraId;

    @NonNull
    private final CameraCharacteristicsCompat mCharacteristics;

    @NonNull
    private final DisplayInfoManager mDisplayInfoManager;
    private final ExcludedSupportedSizesContainer mExcludedSupportedSizesContainer;
    private final boolean mIsSensorLandscapeResolution;
    private final int mLensFacing;
    private final int mSensorOrientation;
    private final ResolutionCorrector mResolutionCorrector = new ResolutionCorrector();
    private final Map<Integer, Size[]> mOutputSizesCache = new HashMap();
    private final Map<Integer, Size[]> mHighResolutionOutputSizesCache = new HashMap();
    private final Map<Integer, Size> mMaxSizeCache = new HashMap();
    private final Map<Integer, List<Size>> mExcludedSizeListCache = new HashMap();
    private final boolean mIsBurstCaptureSupported = isBurstCaptureSupported();

    @NonNull
    private List<Size> collectResolutionCandidateList(@NonNull ResolutionSelector resolutionSelector, int i11, boolean z11, @Nullable Size[] sizeArr) {
        if (sizeArr == null) {
            sizeArr = getAllOutputSizesByFormat(i11, !z11 && resolutionSelector.isHighResolutionEnabled());
        }
        Arrays.sort(sizeArr, new CompareSizesByArea(true));
        List<Size> listAsList = Arrays.asList(sizeArr);
        if (listAsList.isEmpty()) {
            throw new IllegalArgumentException("Resolution candidate list is empty when collecting by the settings!");
        }
        return listAsList;
    }

    private Size getMaxNormalOutputSizeByFormat(int i11) {
        return SizeUtil.getMaxSize(Arrays.asList(getAllOutputSizesByFormat(i11, false)));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(23)
    public static class Api23Impl {
        private Api23Impl() {
        }

        @DoNotInline
        public static Size[] getHighResolutionOutputSizes(StreamConfigurationMap streamConfigurationMap, int i11) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i11);
        }
    }

    private boolean canResolutionBeMovedToHead(@NonNull Size size) {
        int i11 = new TargetAspectRatio().get(this.mCameraId, this.mCharacteristics);
        if (i11 == 0) {
            return AspectRatioUtil.hasMatchingAspectRatio(size, AspectRatioUtil.ASPECT_RATIO_4_3);
        }
        if (i11 == 1) {
            return AspectRatioUtil.hasMatchingAspectRatio(size, AspectRatioUtil.ASPECT_RATIO_16_9);
        }
        if (i11 != 2) {
            return true;
        }
        Size sizeFetchMaxNormalOutputSize = fetchMaxNormalOutputSize(256);
        return AspectRatioUtil.hasMatchingAspectRatio(size, new Rational(sizeFetchMaxNormalOutputSize.getWidth(), sizeFetchMaxNormalOutputSize.getHeight()));
    }

    @Nullable
    private Size[] doGetHighResolutionOutputSizesByFormat(int i11) {
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            return Api23Impl.getHighResolutionOutputSizes(streamConfigurationMap, i11);
        }
        throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
    }

    @NonNull
    private Size[] doGetOutputSizesByFormat(int i11) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        Size[] outputSizes = StreamConfigurationMapCompat.toStreamConfigurationMapCompat(streamConfigurationMap).getOutputSizes(i11);
        if (outputSizes != null) {
            return outputSizes;
        }
        throw new IllegalArgumentException("Can not get supported output size for the format: " + i11);
    }

    @NonNull
    private List<Size> fetchExcludedSizes(int i11) {
        List<Size> list = this.mExcludedSizeListCache.get(Integer.valueOf(i11));
        if (list != null) {
            return list;
        }
        List<Size> list2 = this.mExcludedSupportedSizesContainer.get(i11);
        this.mExcludedSizeListCache.put(Integer.valueOf(i11), list2);
        return list2;
    }

    private Size fetchMaxNormalOutputSize(int i11) {
        Size size = this.mMaxSizeCache.get(Integer.valueOf(i11));
        if (size != null) {
            return size;
        }
        Size maxNormalOutputSizeByFormat = getMaxNormalOutputSizeByFormat(i11);
        this.mMaxSizeCache.put(Integer.valueOf(i11), maxNormalOutputSizeByFormat);
        return maxNormalOutputSizeByFormat;
    }

    @Nullable
    public static Size flipSizeByRotation(@Nullable Size size, int i11, int i12, int i13) {
        return (size == null || !isRotationNeeded(i11, i12, i13)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    @NonNull
    private Size[] getAllOutputSizesByFormat(int i11, boolean z11) {
        Size[] sizeArrDoGetHighResolutionOutputSizesByFormat;
        Size[] sizeArrDoGetOutputSizesByFormat = this.mOutputSizesCache.get(Integer.valueOf(i11));
        if (sizeArrDoGetOutputSizesByFormat == null) {
            sizeArrDoGetOutputSizesByFormat = doGetOutputSizesByFormat(i11);
            this.mOutputSizesCache.put(Integer.valueOf(i11), sizeArrDoGetOutputSizesByFormat);
        }
        if (z11 && this.mIsBurstCaptureSupported) {
            sizeArrDoGetHighResolutionOutputSizesByFormat = this.mHighResolutionOutputSizesCache.get(Integer.valueOf(i11));
            if (sizeArrDoGetHighResolutionOutputSizesByFormat == null && !this.mHighResolutionOutputSizesCache.containsKey(Integer.valueOf(i11))) {
                sizeArrDoGetHighResolutionOutputSizesByFormat = doGetHighResolutionOutputSizesByFormat(i11);
                this.mHighResolutionOutputSizesCache.put(Integer.valueOf(i11), sizeArrDoGetHighResolutionOutputSizesByFormat);
            }
        } else {
            sizeArrDoGetHighResolutionOutputSizesByFormat = null;
        }
        if (sizeArrDoGetHighResolutionOutputSizesByFormat == null) {
            return sizeArrDoGetOutputSizesByFormat;
        }
        Size[] sizeArr = (Size[]) Arrays.copyOf(sizeArrDoGetHighResolutionOutputSizesByFormat, sizeArrDoGetHighResolutionOutputSizesByFormat.length + sizeArrDoGetOutputSizesByFormat.length);
        System.arraycopy(sizeArrDoGetOutputSizesByFormat, 0, sizeArr, sizeArrDoGetHighResolutionOutputSizesByFormat.length, sizeArrDoGetOutputSizesByFormat.length);
        return sizeArr;
    }

    @NonNull
    public static List<Rational> getResolutionListGroupingAspectRatioKeys(@NonNull List<Size> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AspectRatioUtil.ASPECT_RATIO_4_3);
        arrayList.add(AspectRatioUtil.ASPECT_RATIO_16_9);
        for (Size size : list) {
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                    if (AspectRatioUtil.hasMatchingAspectRatio(size, (Rational) it.next())) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    @Nullable
    private Rational getTargetAspectRatioFromQuirk() {
        int i11 = new TargetAspectRatio().get(this.mCameraId, this.mCharacteristics);
        if (i11 == 0) {
            return this.mIsSensorLandscapeResolution ? AspectRatioUtil.ASPECT_RATIO_4_3 : AspectRatioUtil.ASPECT_RATIO_3_4;
        }
        if (i11 == 1) {
            return this.mIsSensorLandscapeResolution ? AspectRatioUtil.ASPECT_RATIO_16_9 : AspectRatioUtil.ASPECT_RATIO_9_16;
        }
        if (i11 != 2) {
            return null;
        }
        Size sizeFetchMaxNormalOutputSize = fetchMaxNormalOutputSize(256);
        return new Rational(sizeFetchMaxNormalOutputSize.getWidth(), sizeFetchMaxNormalOutputSize.getHeight());
    }

    public static Map<Rational, List<Size>> groupSizesByAspectRatio(List<Size> list) {
        HashMap map = new HashMap();
        Iterator<Rational> it = getResolutionListGroupingAspectRatioKeys(list).iterator();
        while (it.hasNext()) {
            map.put(it.next(), new ArrayList());
        }
        for (Size size : list) {
            for (Rational rational : map.keySet()) {
                if (AspectRatioUtil.hasMatchingAspectRatio(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    private boolean isBurstCaptureSupported() {
        int[] iArr = (int[]) this.mCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isSensorLandscapeResolution(@NonNull CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        Size size = (Size) cameraCharacteristicsCompat.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        return size == null || size.getWidth() >= size.getHeight();
    }

    public static void removeSupportedSizesByMiniBoundingSize(List<Size> list, Size size) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = -1;
        for (int i12 = 0; i12 < list.size(); i12++) {
            Size size2 = list.get(i12);
            if (size2.getWidth() < size.getWidth() || size2.getHeight() < size.getHeight()) {
                if (i11 >= 0) {
                    arrayList.remove(list.get(i11));
                }
                list.removeAll(arrayList);
            } else {
                if (i11 >= 0) {
                    arrayList.add(list.get(i11));
                }
                i11 = i12;
            }
        }
        list.removeAll(arrayList);
    }

    public SupportedOutputSizesCollector(@NonNull String str, @NonNull CameraCharacteristicsCompat cameraCharacteristicsCompat, @NonNull DisplayInfoManager displayInfoManager) {
        Size size;
        this.mCameraId = str;
        this.mCharacteristics = cameraCharacteristicsCompat;
        this.mDisplayInfoManager = displayInfoManager;
        this.mExcludedSupportedSizesContainer = new ExcludedSupportedSizesContainer(str);
        this.mIsSensorLandscapeResolution = isSensorLandscapeResolution(cameraCharacteristicsCompat);
        Rect rect = (Rect) cameraCharacteristicsCompat.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect != null) {
            size = new Size(rect.width(), rect.height());
        } else {
            size = null;
        }
        this.mActiveArraySize = size;
        this.mSensorOrientation = ((Integer) cameraCharacteristicsCompat.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        this.mLensFacing = ((Integer) cameraCharacteristicsCompat.get(CameraCharacteristics.LENS_FACING)).intValue();
    }

    @NonNull
    private List<Size> excludeProblematicSizes(@NonNull List<Size> list, int i11) {
        list.removeAll(fetchExcludedSizes(i11));
        return list;
    }

    private List<Size> filterOutResolutionCandidateListBySettings(@NonNull List<Size> list, @NonNull ResolutionSelector resolutionSelector, int i11) {
        ArrayList arrayList;
        Size maxResolution = resolutionSelector.getMaxResolution();
        if (maxResolution == null) {
            arrayList = new ArrayList(list);
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Size size : list) {
                if (!SizeUtil.isLongerInAnyEdge(size, maxResolution)) {
                    arrayList2.add(size);
                }
            }
            arrayList = arrayList2;
        }
        List<Size> listExcludeProblematicSizes = excludeProblematicSizes(arrayList, i11);
        if (!listExcludeProblematicSizes.isEmpty()) {
            return listExcludeProblematicSizes;
        }
        throw new IllegalArgumentException("Resolution candidate list is empty after filtering out by the settings!");
    }

    @Nullable
    private Rational getTargetAspectRatioByResolutionSelector(@NonNull ResolutionSelector resolutionSelector) {
        Rational targetAspectRatioFromQuirk = getTargetAspectRatioFromQuirk();
        if (targetAspectRatioFromQuirk == null) {
            int preferredAspectRatio = resolutionSelector.getPreferredAspectRatio();
            if (preferredAspectRatio != 0) {
                if (preferredAspectRatio != 1) {
                    Logger.m1212e(TAG, "Undefined target aspect ratio: " + preferredAspectRatio);
                    return targetAspectRatioFromQuirk;
                }
                if (this.mIsSensorLandscapeResolution) {
                    return AspectRatioUtil.ASPECT_RATIO_16_9;
                }
                return AspectRatioUtil.ASPECT_RATIO_9_16;
            }
            if (this.mIsSensorLandscapeResolution) {
                return AspectRatioUtil.ASPECT_RATIO_4_3;
            }
            return AspectRatioUtil.ASPECT_RATIO_3_4;
        }
        return targetAspectRatioFromQuirk;
    }

    @Nullable
    public static Size getTargetSizeByResolutionSelector(@NonNull ResolutionSelector resolutionSelector, int i11, int i12, int i13) {
        Size preferredResolution = resolutionSelector.getPreferredResolution();
        if (resolutionSelector.getSizeCoordinate() == SizeCoordinate.ANDROID_VIEW) {
            return flipSizeByRotation(preferredResolution, i11, i13, i12);
        }
        return preferredResolution;
    }

    private static boolean isRotationNeeded(int i11, int i12, int i13) {
        boolean z11;
        int iSurfaceRotationToDegrees = CameraOrientationUtil.surfaceRotationToDegrees(i11);
        if (1 == i12) {
            z11 = true;
        } else {
            z11 = false;
        }
        int relativeImageRotation = CameraOrientationUtil.getRelativeImageRotation(iSurfaceRotationToDegrees, i13, z11);
        if (relativeImageRotation != 90 && relativeImageRotation != 270) {
            return false;
        }
        return true;
    }

    @NonNull
    private List<Size> sortResolutionCandidateListByResolutionSelector(@NonNull List<Size> list, @NonNull ResolutionSelector resolutionSelector, int i11, @Nullable Size size) {
        Rational targetAspectRatioByResolutionSelector = getTargetAspectRatioByResolutionSelector(resolutionSelector);
        Preconditions.checkNotNull(targetAspectRatioByResolutionSelector, "ResolutionSelector should also have aspect ratio value.");
        Size targetSizeByResolutionSelector = getTargetSizeByResolutionSelector(resolutionSelector, i11, this.mSensorOrientation, this.mLensFacing);
        List<Size> listSortResolutionCandidateListByTargetAspectRatioAndSize = sortResolutionCandidateListByTargetAspectRatioAndSize(list, targetAspectRatioByResolutionSelector, size);
        if (listSortResolutionCandidateListByTargetAspectRatioAndSize.contains(targetSizeByResolutionSelector) && canResolutionBeMovedToHead(targetSizeByResolutionSelector)) {
            listSortResolutionCandidateListByTargetAspectRatioAndSize.remove(targetSizeByResolutionSelector);
            listSortResolutionCandidateListByTargetAspectRatioAndSize.add(0, targetSizeByResolutionSelector);
        }
        return listSortResolutionCandidateListByTargetAspectRatioAndSize;
    }

    @NonNull
    private List<Size> sortResolutionCandidateListByTargetAspectRatioAndSize(@NonNull List<Size> list, @NonNull Rational rational, @Nullable Size size) {
        Rational rational2;
        Map<Rational, List<Size>> mapGroupSizesByAspectRatio = groupSizesByAspectRatio(list);
        if (size != null) {
            Iterator<Rational> it = mapGroupSizesByAspectRatio.keySet().iterator();
            while (it.hasNext()) {
                removeSupportedSizesByMiniBoundingSize(mapGroupSizesByAspectRatio.get(it.next()), size);
            }
        }
        ArrayList arrayList = new ArrayList(mapGroupSizesByAspectRatio.keySet());
        if (this.mActiveArraySize != null) {
            rational2 = new Rational(this.mActiveArraySize.getWidth(), this.mActiveArraySize.getHeight());
        } else {
            rational2 = null;
        }
        Collections.sort(arrayList, new AspectRatioUtil.CompareAspectRatiosByMappingAreaInFullFovAspectRatioSpace(rational, rational2));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            for (Size size2 : mapGroupSizesByAspectRatio.get((Rational) it2.next())) {
                if (!arrayList2.contains(size2)) {
                    arrayList2.add(size2);
                }
            }
        }
        return arrayList2;
    }

    @NonNull
    public List<Size> getSupportedOutputSizes(@NonNull ResolutionSelector resolutionSelector, int i11, @Nullable Size size, boolean z11, @Nullable Size[] sizeArr) {
        return this.mResolutionCorrector.insertOrPrioritize(SurfaceConfig.getConfigType(i11), sortResolutionCandidateListByResolutionSelector(filterOutResolutionCandidateListBySettings(collectResolutionCandidateList(resolutionSelector, i11, z11, sizeArr), resolutionSelector, i11), resolutionSelector, this.mDisplayInfoManager.getMaxSizeDisplay().getRotation(), size));
    }
}
