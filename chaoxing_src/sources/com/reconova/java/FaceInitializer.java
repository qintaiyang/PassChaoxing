package com.reconova.java;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.aivoiceui.p209ui.share.ShareManager;
import com.chaoxing.android.log.C6335d;
import com.reconova.algorithm.RecoDetectProcessor;
import com.reconova.algorithm.RecoLiveRgbMsProcessor;
import com.reconova.facesdk.detect.bean.FaceDetectParam;
import com.reconova.utils.FileTool;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FaceInitializer {
    private static volatile FaceInitializer sInstance;
    private static final Map<String, String> sPkgMap;
    private volatile boolean mInitSuccess;
    private volatile boolean mLoading;
    private final Object mLock = new Object();

    static {
        HashMap map = new HashMap();
        sPkgMap = map;
        map.put(ShareManager.f18789f, "mWLh/RCBRnqcZ52O8PT8ds2tdS8iKvSvu+UW5xMMDQX+D01cCkcxrqgl2npgOKlqXPSEKxyUOZuapG7ykwZ4OwB7sG0hz3jQzX/GEzDGR1Zd21OkvFTKgyWrkQRGd3RSIhfJDUMYiW9in4quV+ZLikxnOy+uC0UdM1r0IhhZe0M=");
        map.put("com.chaoxing.mobile", "s6Z7faWqPq7UCk/w8ZXmug41D+IVLi1TABQQnrSo/ixWfRnd41X0PI2eyDu5CUIkQwVjGhNEkL/4/0+sUSXK4hRgNyH1mr/y5j3unh7GTB/rHq3tPnPTuf0LCar/BY/VeQHDYJqASmFuSZbaVn7qJMclcg5Hpia0MTfIe/InlMg=");
        map.put("com.chaoxing.fanya.aphone", "BNa2jxC3Gb3YjX9M0TAGWwhKY0ee9WAjgVsLRkL9IhQAYrj/T1j5BPk8BGCFxQ+lTv4kEkVlycWFI7OKMooaliyUs9WwqkQcpCzSs5p9aTIk6y+2Q5ACZH/LABJZQtl0ljE315K5PUpBpBbaIUAGtajvCKgWRhvGzlaHHXAkrwM=");
        map.put("com.chaoxing.mobile.publiclib", "AI1jR8KRAbXBEtCzP/y+RZW8DtHAO64dzMO69GB8TaqWKYt7xBWCj/8XYj6lKn2C74dk5jyTp8XrAGi6xy7Bt7lkowGBEP44T8MR8vdgEQvS3T7kDVaZR0j8NYnlOg+zb926xsfAnDlluqUvC3dejMselDO7rxgjUufgiYO8dGQ=");
        map.put("com.chaoxing.basicedustudy", "KGgaxmCTvtr9GjDPjwrc9hJVeJiNETrejKoi5JlgiMSfF97dX9Qkh/Om1Y2MgTwi3UgysA+Bbmfiqa1T+aQFamE6dIiPUSvkSBiU3zoK6/K0bAYTMa5/MbYOexkCe4p2iX465EeMepydiC7ns4HdOGvYLxaNvXOv4FbexLYVVfY=");
        map.put("com.chaoxing.hualionline", "DKt/9HY/w7iqr1IBD8spwKMBKf3L7tpRYR3Yc7pWb0/uf5077jhoBeayjOWITTzd56bGP9Z9q2aT62hJ1/8tJQbneAwtuaVB62mDr78Yt3U3Micj8+79f6p2aI348Lh/js8QLHimnBqmhd8HNBmEmA633RvOnMROgcftmfIJvwI=");
        map.put("com.chaoxing.dayijingcheng", "cuWOD+oDE80EPMH/8UQFzBERyC0B1k5Rkk6CBqGxFUuYx17ozv17etF4kUewjqluElAOjOgCmOCLAIAQGsbWtgle4SnY9zjq4HxitIVuqtk931cyPe9lHwIR9zHk2VRdmEMuW2BhjaEPvPbuDb6ec+ZTlwVtn/TDMYz0Koso07E=");
    }

    /* renamed from: a */
    public static /* synthetic */ void m121101a(FaceInitializer faceInitializer) {
        synchronized (faceInitializer.mLock) {
            RecoDetectProcessor.getInstance().detectRelease();
            CoordnationJniInf.getInstance().rwfinalize();
            RecoLiveRgbMsProcessor.getInstance().liveRelease();
            faceInitializer.mLoading = false;
            faceInitializer.mInitSuccess = false;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m121102b(FaceInitializer faceInitializer, Context context) {
        synchronized (faceInitializer.mLock) {
            try {
                boolean zInitFaceDetector = faceInitializer.initFaceDetector(context, false);
                if (!zInitFaceDetector) {
                    zInitFaceDetector = faceInitializer.initFaceDetector(context, true);
                }
                faceInitializer.mInitSuccess = zInitFaceDetector;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        faceInitializer.mLoading = false;
    }

    public static FaceInitializer get() {
        if (sInstance == null) {
            synchronized (FaceInitializer.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FaceInitializer();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private static String getPkgKey(Context context) {
        String str = sPkgMap.get(context.getPackageName());
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public boolean isInitSuccess() {
        return this.mInitSuccess;
    }

    public void release() {
        new Thread(new Runnable() { // from class: com.reconova.java.b
            @Override // java.lang.Runnable
            public final void run() {
                FaceInitializer.m121101a(this.f113461a);
            }
        }).start();
    }

    private FaceInitializer() {
    }

    private boolean initFaceDetector(Context context, boolean z11) throws IOException {
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "reconova");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        FileTool.deleteFiles(new File(absolutePath, "/assets/rw_models"));
        FileTool.copyAssetFiles2(applicationContext, absolutePath);
        File file2 = new File(file, "lic");
        if (z11 && file2.exists()) {
            FileTool.deleteFiles(file2);
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        String pkgKey = getPkgKey(applicationContext);
        int iInit = RecoDetectProcessor.getInstance().init(applicationContext, absolutePath, file2.getAbsolutePath(), pkgKey);
        int iRwNDynamicInit = CoordnationJniInf.getInstance().rwNDynamicInit(absolutePath, file2.getAbsolutePath(), applicationContext, pkgKey);
        int iInit2 = RecoLiveRgbMsProcessor.getInstance().init(applicationContext, absolutePath, file2.getAbsolutePath(), pkgKey);
        logInitState(iInit, iRwNDynamicInit, iInit2);
        if (iInit == 0 && iRwNDynamicInit == 0 && iInit2 == 0) {
            RecoDetectProcessor.getInstance().initParam(FaceDetectParam.generateDefaultParam(80, 800));
            return true;
        }
        return false;
    }

    private void logInitState(int i11, int i12, int i13) {
        try {
            C6335d.m22917b().m22960c("cx_face_init:fast:" + i11 + " coor:" + i12 + " LiveRgbMs:" + i13);
        } catch (Exception unused) {
        }
    }

    public void addPkgKey(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            sPkgMap.put(str, str2);
        }
    }

    public int getErrorCode() {
        return RecoLiveRgbMsProcessor.getInstance().getErrorCode();
    }

    public void init(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (!this.mLoading && !this.mInitSuccess) {
            this.mLoading = true;
            new Thread(new Runnable() { // from class: com.reconova.java.a
                @Override // java.lang.Runnable
                public final void run() {
                    FaceInitializer.m121102b(this.f113459a, applicationContext);
                }
            }).start();
        }
    }
}
