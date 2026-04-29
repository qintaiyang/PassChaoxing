package com.sensetime.senseid.api;

import androidx.annotation.Keep;
import com.sensetime.senseid.Frame;
import com.sensetime.senseid.LabelId;
import com.sensetime.senseid.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface SenseidApiInterface {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public interface Callback {
        void onComplete(int i11, String str);

        void onUpdate(int i11, Message message);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public interface LogCallback {
        void onLog(String str);
    }

    void cancel();

    String getVersion();

    int initialize(LabelId labelId, String str, String str2, String str3, boolean z11);

    void input(Frame frame);

    void onLogConfig(boolean z11, LogCallback logCallback);

    void release();

    void setCallback(Callback callback);

    void start();
}
