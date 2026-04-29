package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.camera2.internal.compat.StreamConfigurationMapCompat;
import androidx.camera.camera2.internal.compat.workaround.ExcludedSupportedSizesContainer;
import androidx.camera.camera2.internal.compat.workaround.ExtraSupportedSurfaceCombinationsContainer;
import androidx.camera.camera2.internal.compat.workaround.ResolutionCorrector;
import androidx.camera.camera2.internal.compat.workaround.TargetAspectRatio;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.Logger;
import androidx.camera.core.ResolutionSelector;
import androidx.camera.core.impl.AttachedSurfaceInfo;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SurfaceCombination;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.SurfaceSizeDefinition;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.utils.AspectRatioUtil;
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
final class SupportedSurfaceCombination {
    private static final String TAG = "SupportedSurfaceCombination";
    private final Size mActiveArraySize;
    private final CamcorderProfileHelper mCamcorderProfileHelper;
    private final String mCameraId;
    private final CameraCharacteristicsCompat mCharacteristics;

    @NonNull
    private final DisplayInfoManager mDisplayInfoManager;
    private final ExcludedSupportedSizesContainer mExcludedSupportedSizesContainer;
    private final ExtraSupportedSurfaceCombinationsContainer mExtraSupportedSurfaceCombinationsContainer;
    private final int mHardwareLevel;
    private boolean mIsBurstCaptureSupported;
    private boolean mIsRawSupported;
    private final boolean mIsSensorLandscapeResolution;
    private final int mLensFacing;
    private final int mSensorOrientation;
    private final SupportedOutputSizesCollector mSupportedOutputSizesCollector;

    @VisibleForTesting
    SurfaceSizeDefinition mSurfaceSizeDefinition;
    private final List<SurfaceCombination> mSurfaceCombinations = new ArrayList();
    private final Map<Integer, Size> mMaxSizeCache = new HashMap();
    private final Map<Integer, List<Size>> mExcludedSizeListCache = new HashMap();
    private Map<Integer, Size[]> mOutputSizesCache = new HashMap();
    private final ResolutionCorrector mResolutionCorrector = new ResolutionCorrector();

    @Nullable
    private Size[] getCustomizedSupportSizesFromConfig(int i11, @NonNull ImageOutputConfig imageOutputConfig) {
        List<Pair<Integer, Size[]>> supportedResolutions = imageOutputConfig.getSupportedResolutions(null);
        if (supportedResolutions != null) {
            for (Pair<Integer, Size[]> pair : supportedResolutions) {
                if (((Integer) pair.first).intValue() == i11) {
                    return (Size[]) pair.second;
                }
            }
        }
        return null;
    }

    @Nullable
    private Size getTargetSize(@NonNull ImageOutputConfig imageOutputConfig) {
        return SupportedOutputSizesCollector.flipSizeByRotation(imageOutputConfig.getTargetResolution(null), imageOutputConfig.getTargetRotation(0), this.mLensFacing, this.mSensorOrientation);
    }

    @NonNull
    private Size[] doGetAllOutputSizesByFormat(int i11) {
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

    private Size fetchMaxSize(int i11) {
        Size size = this.mMaxSizeCache.get(Integer.valueOf(i11));
        if (size != null) {
            return size;
        }
        Size maxOutputSizeByFormat = getMaxOutputSizeByFormat(i11);
        this.mMaxSizeCache.put(Integer.valueOf(i11), maxOutputSizeByFormat);
        return maxOutputSizeByFormat;
    }

    private void generateSupportedCombinationList() {
        this.mSurfaceCombinations.addAll(GuaranteedConfigurationsUtil.generateSupportedCombinationList(this.mHardwareLevel, this.mIsRawSupported, this.mIsBurstCaptureSupported));
        this.mSurfaceCombinations.addAll(this.mExtraSupportedSurfaceCombinationsContainer.get(this.mCameraId, this.mHardwareLevel));
    }

    private void generateSurfaceSizeDefinition() {
        this.mSurfaceSizeDefinition = SurfaceSizeDefinition.create(new Size(640, 480), this.mDisplayInfoManager.getPreviewSize(), getRecordSize());
    }

    @NonNull
    private Size[] getAllOutputSizesByFormat(int i11) {
        Size[] sizeArr = this.mOutputSizesCache.get(Integer.valueOf(i11));
        if (sizeArr != null) {
            return sizeArr;
        }
        Size[] sizeArrDoGetAllOutputSizesByFormat = doGetAllOutputSizesByFormat(i11);
        this.mOutputSizesCache.put(Integer.valueOf(i11), sizeArrDoGetAllOutputSizesByFormat);
        return sizeArrDoGetAllOutputSizesByFormat;
    }

    @Nullable
    private Rational getAspectRatioGroupKeyOfTargetSize(@Nullable Size size, @NonNull List<Size> list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : SupportedOutputSizesCollector.getResolutionListGroupingAspectRatioKeys(list)) {
            if (AspectRatioUtil.hasMatchingAspectRatio(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    @NonNull
    private Size getRecordSize() throws NumberFormatException {
        try {
            int i11 = Integer.parseInt(this.mCameraId);
            CamcorderProfile camcorderProfile = this.mCamcorderProfileHelper.hasProfile(i11, 1) ? this.mCamcorderProfileHelper.get(i11, 1) : null;
            return camcorderProfile != null ? new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight) : getRecordSizeByHasProfile(i11);
        } catch (NumberFormatException unused) {
            return getRecordSizeFromStreamConfigurationMap();
        }
    }

    @NonNull
    private Size getRecordSizeByHasProfile(int i11) {
        Size size = SizeUtil.RESOLUTION_480P;
        CamcorderProfile camcorderProfile = this.mCamcorderProfileHelper.hasProfile(i11, 10) ? this.mCamcorderProfileHelper.get(i11, 10) : this.mCamcorderProfileHelper.hasProfile(i11, 8) ? this.mCamcorderProfileHelper.get(i11, 8) : this.mCamcorderProfileHelper.hasProfile(i11, 12) ? this.mCamcorderProfileHelper.get(i11, 12) : this.mCamcorderProfileHelper.hasProfile(i11, 6) ? this.mCamcorderProfileHelper.get(i11, 6) : this.mCamcorderProfileHelper.hasProfile(i11, 5) ? this.mCamcorderProfileHelper.get(i11, 5) : this.mCamcorderProfileHelper.hasProfile(i11, 4) ? this.mCamcorderProfileHelper.get(i11, 4) : null;
        return camcorderProfile != null ? new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight) : size;
    }

    @NonNull
    private Size getRecordSizeFromStreamConfigurationMap() {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        Size[] outputSizes = StreamConfigurationMapCompat.toStreamConfigurationMapCompat(streamConfigurationMap).getOutputSizes(MediaRecorder.class);
        if (outputSizes == null) {
            return SizeUtil.RESOLUTION_480P;
        }
        Arrays.sort(outputSizes, new CompareSizesByArea(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = SizeUtil.RESOLUTION_1080P;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return SizeUtil.RESOLUTION_480P;
    }

    private Rational getTargetAspectRatio(@NonNull ImageOutputConfig imageOutputConfig, @NonNull List<Size> list) {
        int i11 = new TargetAspectRatio().get(this.mCameraId, this.mCharacteristics);
        if (i11 == 0) {
            return this.mIsSensorLandscapeResolution ? AspectRatioUtil.ASPECT_RATIO_4_3 : AspectRatioUtil.ASPECT_RATIO_3_4;
        }
        if (i11 == 1) {
            return this.mIsSensorLandscapeResolution ? AspectRatioUtil.ASPECT_RATIO_16_9 : AspectRatioUtil.ASPECT_RATIO_9_16;
        }
        if (i11 == 2) {
            Size sizeFetchMaxSize = fetchMaxSize(256);
            return new Rational(sizeFetchMaxSize.getWidth(), sizeFetchMaxSize.getHeight());
        }
        if (i11 == 3) {
            if (imageOutputConfig.hasTargetAspectRatio()) {
                int targetAspectRatio = imageOutputConfig.getTargetAspectRatio();
                if (targetAspectRatio == 0) {
                    return this.mIsSensorLandscapeResolution ? AspectRatioUtil.ASPECT_RATIO_4_3 : AspectRatioUtil.ASPECT_RATIO_3_4;
                }
                if (targetAspectRatio == 1) {
                    return this.mIsSensorLandscapeResolution ? AspectRatioUtil.ASPECT_RATIO_16_9 : AspectRatioUtil.ASPECT_RATIO_9_16;
                }
                Logger.m1212e(TAG, "Undefined target aspect ratio: " + targetAspectRatio);
                return null;
            }
            Size targetSize = getTargetSize(imageOutputConfig);
            if (targetSize != null) {
                return getAspectRatioGroupKeyOfTargetSize(targetSize, list);
            }
        }
        return null;
    }

    private List<Integer> getUseCasesPriorityOrder(List<UseCaseConfig<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<UseCaseConfig<?>> it = list.iterator();
        while (it.hasNext()) {
            int surfaceOccupancyPriority = it.next().getSurfaceOccupancyPriority(0);
            if (!arrayList2.contains(Integer.valueOf(surfaceOccupancyPriority))) {
                arrayList2.add(Integer.valueOf(surfaceOccupancyPriority));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (UseCaseConfig<?> useCaseConfig : list) {
                if (iIntValue == useCaseConfig.getSurfaceOccupancyPriority(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(useCaseConfig)));
                }
            }
        }
        return arrayList;
    }

    private void refreshPreviewSize() {
        this.mDisplayInfoManager.refresh();
        if (this.mSurfaceSizeDefinition == null) {
            generateSurfaceSizeDefinition();
        } else {
            this.mSurfaceSizeDefinition = SurfaceSizeDefinition.create(this.mSurfaceSizeDefinition.getAnalysisSize(), this.mDisplayInfoManager.getPreviewSize(), this.mSurfaceSizeDefinition.getRecordSize());
        }
    }

    public boolean checkSupported(List<SurfaceConfig> list) {
        Iterator<SurfaceCombination> it = this.mSurfaceCombinations.iterator();
        boolean zIsSupported = false;
        while (it.hasNext() && !(zIsSupported = it.next().isSupported(list))) {
        }
        return zIsSupported;
    }

    public String getCameraId() {
        return this.mCameraId;
    }

    public boolean isBurstCaptureSupported() {
        return this.mIsBurstCaptureSupported;
    }

    public boolean isRawSupported() {
        return this.mIsRawSupported;
    }

    public SurfaceConfig transformSurfaceConfig(int i11, Size size) {
        return SurfaceConfig.transformSurfaceConfig(i11, size, this.mSurfaceSizeDefinition);
    }

    public SupportedSurfaceCombination(@NonNull Context context, @NonNull String str, @NonNull CameraManagerCompat cameraManagerCompat, @NonNull CamcorderProfileHelper camcorderProfileHelper) throws CameraUnavailableException {
        int iIntValue;
        Size size;
        this.mIsRawSupported = false;
        this.mIsBurstCaptureSupported = false;
        String str2 = (String) Preconditions.checkNotNull(str);
        this.mCameraId = str2;
        this.mCamcorderProfileHelper = (CamcorderProfileHelper) Preconditions.checkNotNull(camcorderProfileHelper);
        this.mExcludedSupportedSizesContainer = new ExcludedSupportedSizesContainer(str);
        this.mExtraSupportedSurfaceCombinationsContainer = new ExtraSupportedSurfaceCombinationsContainer();
        this.mDisplayInfoManager = DisplayInfoManager.getInstance(context);
        try {
            CameraCharacteristicsCompat cameraCharacteristicsCompat = cameraManagerCompat.getCameraCharacteristicsCompat(str2);
            this.mCharacteristics = cameraCharacteristicsCompat;
            Integer num = (Integer) cameraCharacteristicsCompat.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 2;
            }
            this.mHardwareLevel = iIntValue;
            this.mIsSensorLandscapeResolution = SupportedOutputSizesCollector.isSensorLandscapeResolution(cameraCharacteristicsCompat);
            int[] iArr = (int[]) cameraCharacteristicsCompat.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i11 : iArr) {
                    if (i11 == 3) {
                        this.mIsRawSupported = true;
                    } else if (i11 == 6) {
                        this.mIsBurstCaptureSupported = true;
                    }
                }
            }
            Rect rect = (Rect) this.mCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (rect != null) {
                size = new Size(rect.width(), rect.height());
            } else {
                size = null;
            }
            this.mActiveArraySize = size;
            this.mSensorOrientation = ((Integer) this.mCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            this.mLensFacing = ((Integer) this.mCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue();
            generateSupportedCombinationList();
            generateSurfaceSizeDefinition();
            checkCustomization();
            this.mSupportedOutputSizesCollector = new SupportedOutputSizesCollector(this.mCameraId, this.mCharacteristics, this.mDisplayInfoManager);
        } catch (CameraAccessExceptionCompat e11) {
            throw CameraUnavailableExceptionHelper.createFrom(e11);
        }
    }

    @NonNull
    private Size[] excludeProblematicSizesAndSort(@NonNull Size[] sizeArr, int i11) {
        List<Size> listFetchExcludedSizes = fetchExcludedSizes(i11);
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        arrayList.removeAll(listFetchExcludedSizes);
        Size[] sizeArr2 = (Size[]) arrayList.toArray(new Size[0]);
        Arrays.sort(sizeArr2, new CompareSizesByArea(true));
        return sizeArr2;
    }

    private List<List<Size>> getAllPossibleSizeArrangements(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(new ArrayList());
            }
            int size2 = size / list.get(0).size();
            int i12 = size;
            for (int i13 = 0; i13 < list.size(); i13++) {
                List<Size> list2 = list.get(i13);
                for (int i14 = 0; i14 < size; i14++) {
                    ((List) arrayList.get(i14)).add(list2.get((i14 % i12) / size2));
                }
                if (i13 < list.size() - 1) {
                    i12 = size2;
                    size2 /= list.get(i13 + 1).size();
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Failed to find supported resolutions.");
    }

    public Size getMaxOutputSizeByFormat(int i11) {
        return (Size) Collections.max(Arrays.asList(getAllOutputSizesByFormat(i11)), new CompareSizesByArea());
    }

    @NonNull
    public Map<UseCaseConfig<?>, Size> getSuggestedResolutions(@NonNull List<AttachedSurfaceInfo> list, @NonNull List<UseCaseConfig<?>> list2) {
        HashMap map;
        refreshPreviewSize();
        ArrayList arrayList = new ArrayList();
        Iterator<AttachedSurfaceInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSurfaceConfig());
        }
        Iterator<UseCaseConfig<?>> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(SurfaceConfig.transformSurfaceConfig(it2.next().getInputFormat(), new Size(640, 480), this.mSurfaceSizeDefinition));
        }
        if (checkSupported(arrayList)) {
            List<Integer> useCasesPriorityOrder = getUseCasesPriorityOrder(list2);
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it3 = useCasesPriorityOrder.iterator();
            while (it3.hasNext()) {
                arrayList2.add(getSupportedOutputSizes(list2.get(it3.next().intValue())));
            }
            Iterator<List<Size>> it4 = getAllPossibleSizeArrangements(arrayList2).iterator();
            while (true) {
                if (it4.hasNext()) {
                    List<Size> next = it4.next();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<AttachedSurfaceInfo> it5 = list.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(it5.next().getSurfaceConfig());
                    }
                    for (int i11 = 0; i11 < next.size(); i11++) {
                        arrayList3.add(SurfaceConfig.transformSurfaceConfig(list2.get(useCasesPriorityOrder.get(i11).intValue()).getInputFormat(), next.get(i11), this.mSurfaceSizeDefinition));
                    }
                    if (checkSupported(arrayList3)) {
                        map = new HashMap();
                        for (UseCaseConfig<?> useCaseConfig : list2) {
                            map.put(useCaseConfig, next.get(useCasesPriorityOrder.indexOf(Integer.valueOf(list2.indexOf(useCaseConfig)))));
                        }
                    }
                } else {
                    map = null;
                    break;
                }
            }
            if (map != null) {
                return map;
            }
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.mCameraId + " and Hardware level: " + this.mHardwareLevel + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.mCameraId + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + list2);
    }

    @NonNull
    @VisibleForTesting
    public List<Size> getSupportedOutputSizes(@NonNull UseCaseConfig<?> useCaseConfig) {
        int inputFormat = useCaseConfig.getInputFormat();
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) useCaseConfig;
        Rational rational = null;
        ResolutionSelector resolutionSelector = imageOutputConfig.getResolutionSelector(null);
        if (resolutionSelector != null) {
            Size defaultResolution = imageOutputConfig.getDefaultResolution(null);
            if (resolutionSelector.getPreferredResolution() != null) {
                defaultResolution = SupportedOutputSizesCollector.getTargetSizeByResolutionSelector(resolutionSelector, this.mDisplayInfoManager.getMaxSizeDisplay().getRotation(), this.mSensorOrientation, this.mLensFacing);
            }
            return this.mSupportedOutputSizesCollector.getSupportedOutputSizes(resolutionSelector, inputFormat, defaultResolution, useCaseConfig.isHigResolutionDisabled(false), getCustomizedSupportSizesFromConfig(inputFormat, imageOutputConfig));
        }
        Size[] customizedSupportSizesFromConfig = getCustomizedSupportSizesFromConfig(inputFormat, imageOutputConfig);
        if (customizedSupportSizesFromConfig == null) {
            customizedSupportSizesFromConfig = getAllOutputSizesByFormat(inputFormat);
        }
        Size[] sizeArrExcludeProblematicSizesAndSort = excludeProblematicSizesAndSort(customizedSupportSizesFromConfig, inputFormat);
        ArrayList arrayList = new ArrayList();
        Size maxResolution = imageOutputConfig.getMaxResolution(null);
        Size maxOutputSizeByFormat = getMaxOutputSizeByFormat(inputFormat);
        if (maxResolution == null || SizeUtil.getArea(maxOutputSizeByFormat) < SizeUtil.getArea(maxResolution)) {
            maxResolution = maxOutputSizeByFormat;
        }
        Arrays.sort(sizeArrExcludeProblematicSizesAndSort, new CompareSizesByArea(true));
        Size targetSize = getTargetSize(imageOutputConfig);
        Size size = SizeUtil.RESOLUTION_VGA;
        int area = SizeUtil.getArea(size);
        if (SizeUtil.getArea(maxResolution) < area) {
            size = SizeUtil.RESOLUTION_ZERO;
        } else if (targetSize != null && SizeUtil.getArea(targetSize) < area) {
            size = targetSize;
        }
        for (Size size2 : sizeArrExcludeProblematicSizesAndSort) {
            if (SizeUtil.getArea(size2) <= SizeUtil.getArea(maxResolution) && SizeUtil.getArea(size2) >= SizeUtil.getArea(size) && !arrayList.contains(size2)) {
                arrayList.add(size2);
            }
        }
        if (!arrayList.isEmpty()) {
            Rational targetAspectRatio = getTargetAspectRatio(imageOutputConfig, arrayList);
            if (targetSize == null) {
                targetSize = imageOutputConfig.getDefaultResolution(null);
            }
            ArrayList arrayList2 = new ArrayList();
            new HashMap();
            if (targetAspectRatio == null) {
                arrayList2.addAll(arrayList);
                if (targetSize != null) {
                    SupportedOutputSizesCollector.removeSupportedSizesByMiniBoundingSize(arrayList2, targetSize);
                }
            } else {
                Map<Rational, List<Size>> mapGroupSizesByAspectRatio = SupportedOutputSizesCollector.groupSizesByAspectRatio(arrayList);
                if (targetSize != null) {
                    Iterator<Rational> it = mapGroupSizesByAspectRatio.keySet().iterator();
                    while (it.hasNext()) {
                        SupportedOutputSizesCollector.removeSupportedSizesByMiniBoundingSize(mapGroupSizesByAspectRatio.get(it.next()), targetSize);
                    }
                }
                ArrayList arrayList3 = new ArrayList(mapGroupSizesByAspectRatio.keySet());
                if (this.mActiveArraySize != null) {
                    rational = new Rational(this.mActiveArraySize.getWidth(), this.mActiveArraySize.getHeight());
                }
                Collections.sort(arrayList3, new AspectRatioUtil.CompareAspectRatiosByMappingAreaInFullFovAspectRatioSpace(targetAspectRatio, rational));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    for (Size size3 : mapGroupSizesByAspectRatio.get((Rational) it2.next())) {
                        if (!arrayList2.contains(size3)) {
                            arrayList2.add(size3);
                        }
                    }
                }
            }
            return this.mResolutionCorrector.insertOrPrioritize(SurfaceConfig.getConfigType(useCaseConfig.getInputFormat()), arrayList2);
        }
        throw new IllegalArgumentException("Can not get supported output size under supported maximum for the format: " + inputFormat);
    }

    private void checkCustomization() {
    }
}
