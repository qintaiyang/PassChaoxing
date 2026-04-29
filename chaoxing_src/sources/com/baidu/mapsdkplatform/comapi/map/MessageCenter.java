package com.baidu.mapsdkplatform.comapi.map;

import android.os.Handler;
import com.baidu.platform.comjni.engine.MessageProxy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageCenter {
    public static void registMessage(int i11, Handler handler) {
        MessageProxy.registerMessageHandler(i11, handler);
    }

    public static void unregistMessage(int i11, Handler handler) {
        MessageProxy.unRegisterMessageHandler(i11, handler);
    }
}
