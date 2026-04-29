package io.agora.rtm.internal;

import android.content.Context;
import io.agora.common.annotation.NonNull;
import io.agora.rtm.RtmClient;
import io.agora.rtm.RtmClientListener;
import io.agora.rtm.RtmServiceContext;
import io.agora.rtm.jni.IRtmService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RtmManager {
    private static final String RTM_SDK_LIBRARY_NAME = "agora-rtm-sdk-jni";

    public static RtmClient createRtmInstance(@NonNull final Context context, @NonNull String str, @NonNull RtmClientListener rtmClientListener) throws Exception {
        return new RtmClientImpl(new RtmSdkContext() { // from class: io.agora.rtm.internal.RtmManager.1
            @Override // io.agora.rtm.internal.RtmSdkContext
            public String getConfigDir() {
                return AgoraSysUtils.getAppStorageDir(context);
            }

            @Override // io.agora.rtm.internal.RtmSdkContext
            public String getDataDir() {
                return AgoraSysUtils.getCacheDir(context);
            }

            @Override // io.agora.rtm.internal.RtmSdkContext
            public String getPluginDir() {
                return AgoraSysUtils.getNativeLibraryDir(context);
            }

            @Override // io.agora.rtm.internal.RtmSdkContext
            public String getDeviceId() {
                return AgoraSysUtils.getDeviceId();
            }

            @Override // io.agora.rtm.internal.RtmSdkContext
            public String getDeviceInfo() {
                return AgoraSysUtils.getDeviceInfo();
            }

            @Override // io.agora.rtm.internal.RtmSdkContext
            public String getSystemInfo() {
                return AgoraSysUtils.getSystemInfo();
            }
        }, str, rtmClientListener);
    }

    public static String getRtmSessionId(@NonNull RtmClient rtmClient) {
        return rtmClient == null ? "" : ((RtmClientImpl) rtmClient).GetSessionId();
    }

    public static void initializeNative() {
        RtmSdkContext.setLibraryName(RTM_SDK_LIBRARY_NAME);
    }

    public static int setRtmServiceContext(RtmServiceContext rtmServiceContext) {
        return IRtmService.setRtmServiceContext(rtmServiceContext);
    }
}
