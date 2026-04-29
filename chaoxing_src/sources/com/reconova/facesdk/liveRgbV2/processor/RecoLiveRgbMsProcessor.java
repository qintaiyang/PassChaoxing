package com.reconova.facesdk.liveRgbV2.processor;

import android.content.Context;
import android.graphics.Rect;
import com.reconova.facesdk.liveRgbV2.LiveRgbMsDetector;
import com.reconova.facesdk.liveRgbV2.bean.RgbLiveResult;
import com.reconova.facesdk.model.RecoImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RecoLiveRgbMsProcessor {
    private static RecoLiveRgbMsProcessor sProcessor;
    private LiveRgbMsDetector liveDetector;

    public static RecoLiveRgbMsProcessor getInstance() {
        if (sProcessor == null) {
            sProcessor = new RecoLiveRgbMsProcessor();
        }
        return sProcessor;
    }

    public String getVersion() {
        return this.liveDetector.getVersion();
    }

    public int init(Context context, String str, String str2) {
        String str3 = str + "/assets/";
        return this.liveDetector.initLive(str3 + "rw_models/", str3, context, str2);
    }

    public void liveRelease() {
        this.liveDetector.releaseLive();
    }

    public RgbLiveResult predict(RecoImage recoImage, Rect rect, float f11) {
        return this.liveDetector.livePredict(recoImage, rect, f11);
    }

    private RecoLiveRgbMsProcessor() {
        this.liveDetector = null;
        this.liveDetector = new LiveRgbMsDetector();
    }
}
