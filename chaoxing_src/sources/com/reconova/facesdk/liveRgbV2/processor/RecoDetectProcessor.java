package com.reconova.facesdk.liveRgbV2.processor;

import android.content.Context;
import com.reconova.facesdk.detect.FaceDetector;
import com.reconova.facesdk.detect.bean.FaceDetectParam;
import com.reconova.facesdk.detect.bean.RwFaceRect;
import com.reconova.facesdk.model.RecoImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RecoDetectProcessor {
    private static RecoDetectProcessor sProcessor;
    private FaceDetector faceDetector;

    public static RecoDetectProcessor getInstance() {
        if (sProcessor == null) {
            sProcessor = new RecoDetectProcessor();
        }
        return sProcessor;
    }

    public RwFaceRect[] detectFace(RecoImage recoImage) {
        return this.faceDetector.detectFace(recoImage);
    }

    public RwFaceRect[] detectFaceFast(RecoImage recoImage) {
        return this.faceDetector.detectFaceFast(recoImage);
    }

    public void detectRelease() {
        this.faceDetector.releaseDetector();
    }

    public String getVersion() {
        return this.faceDetector.getVersion();
    }

    public int init(Context context, String str, String str2) {
        String str3 = str + "/assets/";
        return this.faceDetector.initDetector(str3 + "rw_models/", str3, context, str2);
    }

    public boolean initParam(FaceDetectParam faceDetectParam) {
        return this.faceDetector.initParam(faceDetectParam);
    }

    private RecoDetectProcessor() {
        this.faceDetector = null;
        this.faceDetector = new FaceDetector();
    }
}
