package com.reconova.facesdk.detect;

import android.content.Context;
import androidx.annotation.NonNull;
import com.reconova.facesdk.detect.bean.FaceDetectParam;
import com.reconova.facesdk.detect.bean.RwFaceRect;
import com.reconova.facesdk.model.RecoImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FaceDetector {
    private static final String TAG = "FaceDetector";
    private long handler;

    private native RwFaceRect[] detectFace(long j11, byte[] bArr, int i11, int i12, int i13);

    private native RwFaceRect[] detectFaceFast(long j11, byte[] bArr, int i11, int i12, int i13);

    private native int getErrorCode();

    private native String getVersion(long j11);

    private native long init(String str, String str2, Context context, String str3);

    private native int initParam(long j11, FaceDetectParam faceDetectParam);

    private native int release(long j11);

    public synchronized RwFaceRect[] detectFace(@NonNull RecoImage recoImage) throws Throwable {
        Throwable th2;
        try {
            try {
                long j11 = this.handler;
                if (j11 != 0) {
                    return detectFace(j11, recoImage.imagedata, recoImage.width, recoImage.height, recoImage.format);
                }
                try {
                    return new RwFaceRect[0];
                } catch (Throwable th3) {
                    th2 = th3;
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    public synchronized RwFaceRect[] detectFaceFast(@NonNull RecoImage recoImage) throws Throwable {
        Throwable th2;
        try {
            try {
                long j11 = this.handler;
                if (j11 != 0) {
                    return detectFaceFast(j11, recoImage.imagedata, recoImage.width, recoImage.height, recoImage.format);
                }
                try {
                    return new RwFaceRect[0];
                } catch (Throwable th3) {
                    th2 = th3;
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    public synchronized String getVersion() {
        long j11 = this.handler;
        if (j11 == 0) {
            return "";
        }
        return getVersion(j11);
    }

    public synchronized int initDetector(String str, String str2, Context context, String str3) {
        long jInit = init(str, str2, context, str3);
        this.handler = jInit;
        if (jInit != 0) {
            return 0;
        }
        return getErrorCode();
    }

    public synchronized boolean initParam(@NonNull FaceDetectParam faceDetectParam) {
        long j11 = this.handler;
        if (j11 == 0) {
            return false;
        }
        return initParam(j11, faceDetectParam) == 0;
    }

    public synchronized boolean releaseDetector() {
        long j11 = this.handler;
        if (j11 == 0) {
            return true;
        }
        int iRelease = release(j11);
        if (iRelease == 0) {
            this.handler = 0L;
        }
        return iRelease == 0;
    }

    static {
        System.loadLibrary("CrwFastFaceDetect");
        System.loadLibrary("FaceDetectJni");
    }
}
