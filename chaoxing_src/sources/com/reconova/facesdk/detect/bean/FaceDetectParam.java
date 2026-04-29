package com.reconova.facesdk.detect.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FaceDetectParam {
    public int Max_face;
    public int Min_face;
    public float factor;
    public int net1_BOXES;
    public float net1_TH;
    public int net2_BOXES;
    public float net2_TH;
    public float net3_TH;
    public int roi_Max_face;
    public int roi_Min_face;
    public float roi_net1_TH;
    public float roi_net2_TH;
    public float roi_net3_TH;
    public float scale;
    public float track_score;
    public int update_num;

    public static FaceDetectParam generateDefaultParam(int i11, int i12) {
        FaceDetectParam faceDetectParam = new FaceDetectParam();
        faceDetectParam.factor = 0.709f;
        faceDetectParam.scale = 2.0f;
        faceDetectParam.Min_face = i11;
        faceDetectParam.Max_face = i12;
        faceDetectParam.net1_BOXES = 20;
        faceDetectParam.net2_BOXES = 10;
        faceDetectParam.net1_TH = 0.8f;
        faceDetectParam.net2_TH = 0.8f;
        faceDetectParam.net3_TH = 0.8f;
        faceDetectParam.roi_Min_face = 150;
        faceDetectParam.roi_Max_face = 450;
        faceDetectParam.roi_net1_TH = 0.5f;
        faceDetectParam.roi_net2_TH = 0.5f;
        faceDetectParam.roi_net3_TH = 0.5f;
        faceDetectParam.track_score = 0.5f;
        return faceDetectParam;
    }
}
