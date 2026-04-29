package com.sensetime.senseid;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SenseidIdsApi {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Callback {
        void onComplete(int i11, String str);

        void onUpdate(int i11, Message message);
    }

    public static native String getVersion();

    public native int initialize(SenseidIdsApi senseidIdsApi, LabelId labelId, String str, String str2, String str3, Callback callback);

    public native int input(Frame frame);

    public native void release();

    static {
        System.loadLibrary("senseid_ids");
        System.loadLibrary("belt_ids_jni");
    }
}
