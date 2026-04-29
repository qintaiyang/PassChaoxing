package com.sensetime.senseid.api;

import com.sensetime.senseid.Frame;
import com.sensetime.senseid.LabelId;
import com.sensetime.senseid.Message;
import com.sensetime.senseid.SenseidIdsApi;
import com.sensetime.senseid.api.SenseidApiInterface;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SenseidApi implements SenseidApiInterface, SenseidIdsApi.Callback, SenseidApiInterface.LogCallback {
    private static SenseidApi senseidApi;
    private SenseidApiInterface.Callback callback;
    private SenseidApiInterface.LogCallback logCallback;
    private boolean isStart = false;
    private boolean isShowLog = false;
    private final SenseidIdsApi senseidIdsApi = new SenseidIdsApi();

    private native boolean checkRoot(boolean z11);

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native void cancel();

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native int initialize(LabelId labelId, String str, String str2, String str3, boolean z11);

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native void input(Frame frame);

    @Override // com.sensetime.senseid.SenseidIdsApi.Callback
    public native void onComplete(int i11, String str);

    @Override // com.sensetime.senseid.api.SenseidApiInterface.LogCallback
    public native void onLog(String str);

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native void onLogConfig(boolean z11, SenseidApiInterface.LogCallback logCallback);

    @Override // com.sensetime.senseid.SenseidIdsApi.Callback
    public native void onUpdate(int i11, Message message);

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native void release();

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native void setCallback(SenseidApiInterface.Callback callback);

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public native void start();

    static {
        System.loadLibrary("nllvm1728704369104");
    }

    @Override // com.sensetime.senseid.api.SenseidApiInterface
    public String getVersion() {
        return SenseidIdsApi.getVersion();
    }
}
