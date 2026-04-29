package com.reconova.facesdk.liveRgbV2;

import android.content.Context;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.reconova.facesdk.liveRgbV2.bean.RgbLiveResult;
import com.reconova.facesdk.model.RecoImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LiveRgbMsDetector {
    private static final String TAG = "LiveRgbMsDetector";
    private long handler;

    private native String getCodeVersion(long j11);

    private native int getErrorCode();

    private native String getModelVersion(long j11);

    private native long init(String str, String str2, Context context, String str3);

    private native RgbLiveResult predict(long j11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f11);

    private native int release(long j11);

    private native int setNumberThreads(long j11, int i11);

    public synchronized String getVersion() {
        if (this.handler == 0) {
            return "";
        }
        return getCodeVersion(this.handler) + " " + getModelVersion(this.handler);
    }

    public synchronized int initLive(String str, String str2, Context context, String str3) {
        long jInit = init(str, str2, context, str3);
        this.handler = jInit;
        if (jInit != 0) {
            return 0;
        }
        return getErrorCode();
    }

    public synchronized RgbLiveResult livePredict(@NonNull RecoImage recoImage, @NonNull Rect rect, float f11) {
        long j11 = this.handler;
        if (j11 != 0) {
            return predict(j11, recoImage.imagedata, recoImage.width, recoImage.height, recoImage.format, rect.left, rect.top, rect.width(), rect.height(), f11);
        }
        RgbLiveResult rgbLiveResult = new RgbLiveResult();
        rgbLiveResult.err = -1;
        return rgbLiveResult;
    }

    public synchronized boolean releaseLive() {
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

    public synchronized Integer setNumberThreads(int i11) {
        long j11 = this.handler;
        if (j11 == 0) {
            return -1;
        }
        return Integer.valueOf(setNumberThreads(j11, i11));
    }

    static {
        System.loadLibrary("rwSpoofVis");
        System.loadLibrary("LiveRgbMsJni");
    }
}
