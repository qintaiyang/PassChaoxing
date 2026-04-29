package com.reconova.java;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class InfoHolder {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MatchResult {
        static final double NO_FACE_IN_FIRST_IMG = -1.0d;
        static final double NO_FACE_IN_SECOND_IMG = -2.0d;
        public boolean result;
        public double similarity;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RecoParams {
        static RecoParams sRecoParams = new RecoParams();
        public boolean bHandFast = true;
        public float face_detect_threshold = 0.9f;
        public int search_topK = 3;
        public float search_threshold = 0.0f;
        public float moving_vel_x = 1.0f;
        public float moving_vel_y = 1.0f;
        public float moving_acc = 0.1f;
        public float hand_threshold = 0.5f;
        public float mouse_click_time_interval = 1.5f;
        public boolean bFilterFHandWaving = false;
        public float filterHandWavingTime = 0.0f;
    }
}
