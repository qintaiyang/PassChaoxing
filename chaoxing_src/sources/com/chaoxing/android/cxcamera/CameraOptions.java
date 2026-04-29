package com.chaoxing.android.cxcamera;

import android.hardware.Camera;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ba.C2934b;
import com.alipay.sdk.widget.C4504d;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraOptions implements Parcelable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final Parcelable.Creator<CameraOptions> CREATOR = new C6158a();
    private static final int MAX_PICTURE_PIXELS = 12192768;
    private static final int MAX_PREVIEW_PIXELS = 6000000;
    private static final int MAX_VIDEO_PIXELS = 2073600;
    private static final int MIN_PICTURE_PIXELS = 1166400;
    private static final int MIN_PREVIEW_PIXELS = 518400;
    private static final int MIN_VIDEO_PIXELS = 518400;
    private static final String TAG = "SizeSelector";
    private final CaptureType captureType;
    private final int facing;
    private final String flashMode;
    private final int maxPicturePixels;
    private final int maxPreviewPixels;
    private final int maxVideoPixels;
    private final int minPicturePixels;
    private final int minPreviewPixels;
    private final int minVideoPixels;
    private final List<Size> preferredPictureSizeList;
    private final List<Size> preferredVideoSizeList;
    private final AspectRatio targetAspectRatio;
    public final int targetPreviewPixels;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraOptions$a */
    public class C6158a implements Parcelable.Creator<CameraOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CameraOptions createFromParcel(Parcel parcel) {
            return new CameraOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraOptions[] newArray(int i11) {
            return new CameraOptions[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraOptions$b */
    public class C6159b implements Comparator<Size> {
        public C6159b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            return Integer.signum((size2.getWidth() * size2.getHeight()) - (size.getWidth() * size.getHeight()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraOptions$c */
    public class C6160c implements Comparator<Size> {
        public C6160c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            return Integer.signum((size2.getWidth() * size2.getHeight()) - (size.getWidth() * size.getHeight()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraOptions$d */
    public class C6161d implements Comparator<Size> {
        public C6161d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Size size, Size size2) {
            return Integer.signum((size2.getWidth() * size2.getHeight()) - (size.getWidth() * size.getHeight()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraOptions$e */
    public static class C6162e {

        /* renamed from: a */
        public int f18929a;

        /* renamed from: b */
        public CaptureType f18930b;

        /* renamed from: c */
        public AspectRatio f18931c;

        /* renamed from: d */
        public int f18932d;

        /* renamed from: e */
        public String f18933e;

        /* renamed from: f */
        public int f18934f;

        /* renamed from: g */
        public int f18935g;

        /* renamed from: h */
        public int f18936h;

        /* renamed from: i */
        public int f18937i;

        /* renamed from: j */
        public int f18938j;

        /* renamed from: k */
        public int f18939k;

        /* renamed from: l */
        public List<Size> f18940l;

        /* renamed from: m */
        public List<Size> f18941m;

        public C6162e() {
            this.f18929a = 0;
            this.f18930b = CaptureType.PICTURE;
            this.f18933e = "auto";
            this.f18934f = 518400;
            this.f18935g = CameraOptions.MAX_PREVIEW_PIXELS;
            this.f18936h = CameraOptions.MIN_PICTURE_PIXELS;
            this.f18937i = 12192768;
            this.f18938j = 518400;
            this.f18939k = CameraOptions.MAX_VIDEO_PIXELS;
            this.f18940l = new ArrayList();
            this.f18941m = new ArrayList();
        }

        /* renamed from: A */
        public C6162e m22215A(@NonNull AspectRatio aspectRatio) {
            this.f18931c = aspectRatio;
            return this;
        }

        /* renamed from: B */
        public C6162e m22216B(int i11) {
            this.f18932d = i11;
            return this;
        }

        /* renamed from: m */
        public C6162e m22217m(@NonNull Size size) {
            AspectRatio aspectRatio = new AspectRatio(size.getWidth(), size.getHeight());
            Iterator<Size> it = this.f18940l.iterator();
            while (it.hasNext()) {
                Size next = it.next();
                AspectRatio aspectRatio2 = new AspectRatio(next.getWidth(), next.getHeight());
                if (aspectRatio2.ratioWidth == aspectRatio.ratioWidth && aspectRatio2.ratioHeight == aspectRatio.ratioHeight) {
                    it.remove();
                }
            }
            this.f18940l.add(size);
            return this;
        }

        /* renamed from: n */
        public C6162e m22218n(@NonNull Size size) {
            AspectRatio aspectRatio = new AspectRatio(size.getWidth(), size.getHeight());
            Iterator<Size> it = this.f18941m.iterator();
            while (it.hasNext()) {
                Size next = it.next();
                AspectRatio aspectRatio2 = new AspectRatio(next.getWidth(), next.getHeight());
                if (aspectRatio2.ratioWidth == aspectRatio.ratioWidth && aspectRatio2.ratioHeight == aspectRatio.ratioHeight) {
                    it.remove();
                }
            }
            this.f18941m.add(size);
            return this;
        }

        /* renamed from: o */
        public CameraOptions m22219o() {
            return new CameraOptions(this, null);
        }

        /* renamed from: p */
        public C6162e m22220p(@NonNull CaptureType captureType) {
            this.f18930b = captureType;
            return this;
        }

        /* renamed from: q */
        public C6162e m22221q(int i11) {
            this.f18929a = i11;
            return this;
        }

        /* renamed from: r */
        public C6162e m22222r(@Nullable String str) {
            this.f18933e = str;
            return this;
        }

        /* renamed from: s */
        public C6162e m22223s(int i11) {
            this.f18937i = i11;
            return this;
        }

        /* renamed from: t */
        public C6162e m22224t(int i11) {
            this.f18935g = i11;
            return this;
        }

        /* renamed from: u */
        public C6162e m22225u(int i11) {
            this.f18939k = i11;
            return this;
        }

        /* renamed from: v */
        public C6162e m22226v(int i11) {
            this.f18936h = i11;
            return this;
        }

        /* renamed from: w */
        public C6162e m22227w(int i11) {
            this.f18934f = i11;
            return this;
        }

        /* renamed from: x */
        public C6162e m22228x(int i11) {
            this.f18938j = i11;
            return this;
        }

        /* renamed from: y */
        public C6162e m22229y(@NonNull List<Size> list) {
            this.f18940l.clear();
            this.f18940l.addAll(list);
            return this;
        }

        /* renamed from: z */
        public C6162e m22230z(@NonNull List<Size> list) {
            this.f18941m.clear();
            this.f18941m.addAll(list);
            return this;
        }

        public C6162e(@NonNull AspectRatio aspectRatio) {
            this.f18929a = 0;
            this.f18930b = CaptureType.PICTURE;
            this.f18933e = "auto";
            this.f18934f = 518400;
            this.f18935g = CameraOptions.MAX_PREVIEW_PIXELS;
            this.f18936h = CameraOptions.MIN_PICTURE_PIXELS;
            this.f18937i = 12192768;
            this.f18938j = 518400;
            this.f18939k = CameraOptions.MAX_VIDEO_PIXELS;
            this.f18940l = new ArrayList();
            this.f18941m = new ArrayList();
            this.f18931c = aspectRatio;
        }

        public C6162e(CameraOptions cameraOptions) {
            this.f18929a = 0;
            this.f18930b = CaptureType.PICTURE;
            this.f18933e = "auto";
            this.f18934f = 518400;
            this.f18935g = CameraOptions.MAX_PREVIEW_PIXELS;
            this.f18936h = CameraOptions.MIN_PICTURE_PIXELS;
            this.f18937i = 12192768;
            this.f18938j = 518400;
            this.f18939k = CameraOptions.MAX_VIDEO_PIXELS;
            this.f18940l = new ArrayList();
            this.f18941m = new ArrayList();
            this.f18929a = cameraOptions.facing;
            this.f18931c = cameraOptions.targetAspectRatio;
            this.f18932d = cameraOptions.targetPreviewPixels;
            this.f18930b = cameraOptions.captureType;
            this.f18933e = cameraOptions.flashMode;
            this.f18934f = cameraOptions.minPreviewPixels;
            this.f18935g = cameraOptions.maxPreviewPixels;
            this.f18936h = cameraOptions.minPicturePixels;
            this.f18937i = cameraOptions.maxPicturePixels;
            this.f18938j = cameraOptions.minVideoPixels;
            this.f18939k = cameraOptions.maxVideoPixels;
            this.f18940l = new ArrayList(cameraOptions.preferredPictureSizeList);
            this.f18941m = new ArrayList(cameraOptions.preferredVideoSizeList);
        }
    }

    public /* synthetic */ CameraOptions(C6162e c6162e, C6158a c6158a) {
        this(c6162e);
    }

    @NonNull
    public Size choosePictureSize(@NonNull Camera.Parameters parameters) {
        Size size;
        Size next;
        Size next2;
        Size sizeChoosePreviewSize = choosePreviewSize(parameters, false);
        AspectRatio aspectRatio = new AspectRatio(sizeChoosePreviewSize.getWidth(), sizeChoosePreviewSize.getHeight());
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        List<Size> arrayList = new ArrayList<>();
        for (Camera.Size size2 : supportedPictureSizes) {
            arrayList.add(new Size(size2.width, size2.height));
        }
        Collections.sort(arrayList, new C6160c());
        printSizeList("设备支持的图片尺寸：", arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Size> it = arrayList.iterator();
        while (it.hasNext()) {
            Size next3 = it.next();
            int width = next3.getWidth() * next3.getHeight();
            int i11 = this.maxPicturePixels;
            if (i11 > 0 && width > i11) {
                arrayList3.add(next3);
                it.remove();
            } else if (width < this.minPicturePixels) {
                arrayList2.add(next3);
                it.remove();
            }
        }
        printSizeList("符合大小的图片尺寸：", arrayList);
        if (arrayList.isEmpty()) {
            if (arrayList3.isEmpty()) {
                arrayList.addAll(arrayList2);
            } else {
                arrayList.addAll(arrayList3);
            }
        }
        Iterator<Size> it2 = this.preferredPictureSizeList.iterator();
        while (true) {
            size = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (new AspectRatio(next.getWidth(), next.getHeight()).equals(aspectRatio)) {
                break;
            }
        }
        if (next != null) {
            Iterator<Size> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                next2 = it3.next();
                if (next2.getWidth() == next.getWidth() && next2.getHeight() == next.getHeight()) {
                    break;
                }
            }
            next2 = null;
        } else {
            next2 = null;
        }
        if (next2 == null) {
            Iterator<Size> it4 = arrayList.iterator();
            float f11 = Float.POSITIVE_INFINITY;
            while (true) {
                if (!it4.hasNext()) {
                    next2 = size;
                    break;
                }
                Size next4 = it4.next();
                AspectRatio aspectRatio2 = new AspectRatio(next4.getWidth(), next4.getHeight());
                if (aspectRatio2.equals(aspectRatio)) {
                    next2 = next4;
                    break;
                }
                float fAbs = Math.abs(aspectRatio2.ratio - aspectRatio.ratio);
                if (fAbs < f11) {
                    size = next4;
                    f11 = fAbs;
                }
            }
        }
        if (next2 != null) {
            AspectRatio aspectRatio3 = new AspectRatio(next2.getWidth(), next2.getHeight());
            C2934b.m4126j().m4162i(TAG).m4159f("选定的图片尺寸: " + next2 + "(" + aspectRatio3.ratioWidth + Constants.COLON_SEPARATOR + aspectRatio3.ratioHeight + ")");
        }
        return next2;
    }

    @NonNull
    public Size choosePreviewSize(@NonNull Camera.Parameters parameters) {
        return choosePreviewSize(parameters, true);
    }

    @NonNull
    public Size chooseVideoSize(@NonNull Camera.Parameters parameters) {
        Size size;
        Size next;
        Size next2;
        Size sizeChoosePreviewSize = choosePreviewSize(parameters, false);
        AspectRatio aspectRatio = new AspectRatio(sizeChoosePreviewSize.getWidth(), sizeChoosePreviewSize.getHeight());
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        List<Size> arrayList = new ArrayList<>();
        for (Camera.Size size2 : supportedVideoSizes) {
            arrayList.add(new Size(size2.width, size2.height));
        }
        Collections.sort(arrayList, new C6161d());
        printSizeList("设备支持的视频尺寸：", arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Size> it = arrayList.iterator();
        while (it.hasNext()) {
            Size next3 = it.next();
            int width = next3.getWidth() * next3.getHeight();
            int i11 = this.maxVideoPixels;
            if (i11 > 0 && width > i11) {
                arrayList3.add(next3);
                it.remove();
            } else if (width < this.minVideoPixels) {
                arrayList2.add(next3);
                it.remove();
            }
        }
        printSizeList("符合大小的视频尺寸：", arrayList);
        if (arrayList.isEmpty()) {
            if (arrayList2.isEmpty()) {
                arrayList.addAll(arrayList3);
            } else {
                arrayList.addAll(arrayList2);
            }
        }
        Iterator<Size> it2 = this.preferredVideoSizeList.iterator();
        while (true) {
            size = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (new AspectRatio(next.getWidth(), next.getHeight()).equals(aspectRatio)) {
                break;
            }
        }
        if (next != null) {
            Iterator<Size> it3 = arrayList.iterator();
            while (it3.hasNext()) {
                next2 = it3.next();
                if (next2.getWidth() == next.getWidth() && next2.getHeight() == next.getHeight()) {
                    break;
                }
            }
            next2 = null;
        } else {
            next2 = null;
        }
        if (next2 == null) {
            Iterator<Size> it4 = arrayList.iterator();
            float f11 = Float.POSITIVE_INFINITY;
            while (true) {
                if (!it4.hasNext()) {
                    next2 = size;
                    break;
                }
                Size next4 = it4.next();
                AspectRatio aspectRatio2 = new AspectRatio(next4.getWidth(), next4.getHeight());
                if (aspectRatio2.equals(aspectRatio)) {
                    next2 = next4;
                    break;
                }
                float fAbs = Math.abs(aspectRatio2.ratio - aspectRatio.ratio);
                if (fAbs < f11) {
                    size = next4;
                    f11 = fAbs;
                }
            }
        }
        if (next2 != null) {
            AspectRatio aspectRatio3 = new AspectRatio(next2.getWidth(), next2.getHeight());
            C2934b.m4126j().m4162i(TAG).m4159f("选定的视频尺寸: " + next2 + "(" + aspectRatio3.ratioWidth + Constants.COLON_SEPARATOR + aspectRatio3.ratioHeight + ")");
        }
        return next2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CameraOptions(C6162e c6162e) {
        ArrayList arrayList = new ArrayList();
        this.preferredPictureSizeList = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.preferredVideoSizeList = arrayList2;
        this.facing = c6162e.f18929a;
        this.captureType = c6162e.f18930b;
        this.targetAspectRatio = c6162e.f18931c;
        this.targetPreviewPixels = c6162e.f18932d;
        this.flashMode = c6162e.f18933e;
        this.minPreviewPixels = c6162e.f18934f;
        this.maxPreviewPixels = c6162e.f18935g;
        this.minPicturePixels = c6162e.f18936h;
        this.maxPicturePixels = c6162e.f18937i;
        this.minVideoPixels = c6162e.f18938j;
        this.maxVideoPixels = c6162e.f18939k;
        arrayList.addAll(c6162e.f18940l);
        arrayList2.addAll(c6162e.f18941m);
        C2934b.m4126j().m4162i(TAG).m4159f(toString());
    }

    @NonNull
    private AspectRatio calcPreviewAspectRatio() {
        ArrayList arrayList = new ArrayList();
        CaptureType captureType = this.captureType;
        if (captureType == CaptureType.PICTURE) {
            arrayList.addAll(this.preferredPictureSizeList);
        } else if (captureType == CaptureType.VIDEO) {
            arrayList.addAll(this.preferredVideoSizeList);
        } else if (captureType == CaptureType.MIXED) {
            for (Size size : this.preferredPictureSizeList) {
                AspectRatio aspectRatio = new AspectRatio(size.getWidth(), size.getHeight());
                Iterator<Size> it = this.preferredVideoSizeList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Size next = it.next();
                        if (new AspectRatio(next.getWidth(), next.getHeight()).equals(aspectRatio)) {
                            arrayList.add(next);
                            break;
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        AspectRatio aspectRatio2 = null;
        float f11 = Float.POSITIVE_INFINITY;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Size size2 = (Size) it2.next();
            AspectRatio aspectRatio3 = new AspectRatio(size2.getWidth(), size2.getHeight());
            if (aspectRatio3.equals(this.targetAspectRatio)) {
                aspectRatio2 = aspectRatio3;
                break;
            }
            float fAbs = Math.abs(aspectRatio3.ratio - this.targetAspectRatio.ratio);
            if (fAbs < f11) {
                f11 = fAbs;
                aspectRatio2 = aspectRatio3;
            }
        }
        return aspectRatio2 != null ? aspectRatio2 : this.targetAspectRatio;
    }

    @NonNull
    private Size choosePreviewSize(@NonNull Camera.Parameters parameters, boolean z11) {
        int i11;
        int iAbs;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedPreviewSizes) {
            arrayList.add(new Size(size.width, size.height));
        }
        Collections.sort(arrayList, new C6159b());
        if (z11) {
            printSizeList("设备支持的预览尺寸：", arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<Size> it = arrayList.iterator();
        while (it.hasNext()) {
            Size next = it.next();
            int width = next.getWidth() * next.getHeight();
            int i12 = this.maxPreviewPixels;
            if (i12 > 0 && width > i12) {
                arrayList3.add(next);
                it.remove();
            } else if (width < this.minPreviewPixels) {
                arrayList2.add(next);
                it.remove();
            }
        }
        if (z11) {
            printSizeList("符合大小的预览尺寸：", arrayList);
        }
        Size size2 = null;
        Size size3 = arrayList.isEmpty() ? !arrayList3.isEmpty() ? (Size) arrayList3.get(arrayList3.size() - 1) : (Size) arrayList2.get(0) : null;
        if (size3 == null) {
            AspectRatio aspectRatioCalcPreviewAspectRatio = calcPreviewAspectRatio();
            if (z11) {
                C2934b.m4126j().m4162i(TAG).m4159f("previewSize宽高比：" + aspectRatioCalcPreviewAspectRatio);
            }
            int i13 = this.targetPreviewPixels;
            if (i13 > 0 && (i11 = this.maxPreviewPixels) > 0 && i13 < i11) {
                Size size4 = null;
                int i14 = Integer.MAX_VALUE;
                for (Size size5 : arrayList) {
                    if (new AspectRatio(size5.getWidth(), size5.getHeight()).equals(aspectRatioCalcPreviewAspectRatio) && (iAbs = Math.abs((size5.getWidth() * size5.getHeight()) - this.targetPreviewPixels)) < i14) {
                        size4 = size5;
                        i14 = iAbs;
                    }
                }
                size3 = size4;
            }
            if (size3 == null) {
                Iterator<Size> it2 = arrayList.iterator();
                float f11 = Float.POSITIVE_INFINITY;
                while (true) {
                    if (!it2.hasNext()) {
                        size3 = size2;
                        break;
                    }
                    Size next2 = it2.next();
                    AspectRatio aspectRatio = new AspectRatio(next2.getWidth(), next2.getHeight());
                    if (aspectRatio.equals(aspectRatioCalcPreviewAspectRatio)) {
                        size3 = next2;
                        break;
                    }
                    float fAbs = Math.abs(aspectRatio.ratio - aspectRatioCalcPreviewAspectRatio.ratio);
                    if (fAbs < f11) {
                        size2 = next2;
                        f11 = fAbs;
                    }
                }
            }
        }
        if (size3 != null) {
            AspectRatio aspectRatio2 = new AspectRatio(size3.getWidth(), size3.getHeight());
            if (z11) {
                C2934b.m4126j().m4162i(TAG).m4159f("选定的预览尺寸: " + size3 + "(" + aspectRatio2.ratioWidth + Constants.COLON_SEPARATOR + aspectRatio2.ratioHeight + ")");
            }
        }
        return size3;
    }

    private void printSizeList(String str, List<Size> list) {
        StringBuilder sb2 = new StringBuilder(str);
        for (int i11 = 0; i11 < list.size(); i11++) {
            Size size = list.get(i11);
            AspectRatio aspectRatio = new AspectRatio(size.getWidth(), size.getHeight());
            sb2.append(size + "(" + aspectRatio.ratioWidth + Constants.COLON_SEPARATOR + aspectRatio.ratioHeight + ")");
            if (i11 < list.size() - 1) {
                sb2.append(", ");
            }
        }
        C2934b.m4126j().m4162i(TAG).m4159f(sb2.toString());
    }

    @NonNull
    public CaptureType getCaptureType() {
        return this.captureType;
    }

    public int getFacing() {
        return this.facing;
    }

    @Nullable
    public String getFlashMode() {
        return this.flashMode;
    }

    public int getMaxPicturePixels() {
        return this.maxPicturePixels;
    }

    public int getMaxPreviewPixels() {
        return this.maxPreviewPixels;
    }

    public int getMaxVideoPixels() {
        return this.maxVideoPixels;
    }

    public int getMinPicturePixels() {
        return this.minPicturePixels;
    }

    public int getMinPreviewPixels() {
        return this.minPreviewPixels;
    }

    public int getMinVideoPixels() {
        return this.minVideoPixels;
    }

    @NonNull
    public List<Size> getPreferredPictureSizeList() {
        return new ArrayList(this.preferredPictureSizeList);
    }

    @NonNull
    public List<Size> getPreferredVideoSizeList() {
        return new ArrayList(this.preferredVideoSizeList);
    }

    public AspectRatio getTargetAspectRatio() {
        return this.targetAspectRatio;
    }

    public int getTargetPreviewPixels() {
        return this.targetPreviewPixels;
    }

    public C6162e newBuilder() {
        return new C6162e(this);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Size> it = this.preferredPictureSizeList.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            sb2.append(it.next());
            if (it.hasNext()) {
                str = ", ";
            }
            sb2.append(str);
        }
        sb2.append("]");
        StringBuilder sb3 = new StringBuilder("[");
        Iterator<Size> it2 = this.preferredVideoSizeList.iterator();
        while (it2.hasNext()) {
            sb3.append(it2.next());
            sb3.append(it2.hasNext() ? ", " : "");
        }
        sb3.append("]");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("CameraOptions: \nfacing: ");
        sb4.append(this.facing == 1 ? "front" : C4504d.f9767u);
        sb4.append("\ncaptureType: ");
        sb4.append(this.captureType);
        sb4.append("\ntargetAspectRatio: ");
        sb4.append(this.targetAspectRatio);
        sb4.append("\ntargetPreviewPixels: ");
        sb4.append(this.targetPreviewPixels);
        sb4.append("\nflashMode: ");
        sb4.append(this.flashMode);
        sb4.append("\nminPreviewPixels: ");
        sb4.append(this.minPreviewPixels);
        sb4.append("\nmaxPreviewPixels: ");
        sb4.append(this.maxPreviewPixels);
        sb4.append("\nminPicturePixels: ");
        sb4.append(this.minPicturePixels);
        sb4.append("\nmaxPicturePixels: ");
        sb4.append(this.maxPicturePixels);
        sb4.append("\nminVideoPixels: ");
        sb4.append(this.minVideoPixels);
        sb4.append("\nmaxVideoPixels: ");
        sb4.append(this.maxVideoPixels);
        sb4.append("\ntargetAspectRatio: ");
        sb4.append(this.targetAspectRatio);
        sb4.append("\npreferredPictureSizeList: ");
        sb4.append((Object) sb2);
        sb4.append("\npreferredVideoSizeList: ");
        sb4.append((Object) sb3);
        return sb4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.facing);
        parcel.writeString(this.captureType.name());
        parcel.writeParcelable(this.targetAspectRatio, i11);
        parcel.writeInt(this.targetPreviewPixels);
        parcel.writeString(this.flashMode);
        parcel.writeInt(this.minPreviewPixels);
        parcel.writeInt(this.maxPreviewPixels);
        parcel.writeInt(this.minPicturePixels);
        parcel.writeInt(this.maxPicturePixels);
        parcel.writeInt(this.minVideoPixels);
        parcel.writeInt(this.maxVideoPixels);
    }

    public CameraOptions(Parcel parcel) {
        this.preferredPictureSizeList = new ArrayList();
        this.preferredVideoSizeList = new ArrayList();
        this.facing = parcel.readInt();
        this.captureType = CaptureType.valueOf(parcel.readString());
        this.targetAspectRatio = (AspectRatio) parcel.readParcelable(AspectRatio.class.getClassLoader());
        this.targetPreviewPixels = parcel.readInt();
        this.flashMode = parcel.readString();
        this.minPreviewPixels = parcel.readInt();
        this.maxPreviewPixels = parcel.readInt();
        this.minPicturePixels = parcel.readInt();
        this.maxPicturePixels = parcel.readInt();
        this.minVideoPixels = parcel.readInt();
        this.maxVideoPixels = parcel.readInt();
    }
}
