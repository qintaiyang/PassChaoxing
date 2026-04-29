package io.agora.metachat.internal;

import android.content.Context;
import android.util.Log;
import io.agora.metachat.IMetachatEventHandler;
import io.agora.metachat.IMetachatScene;
import io.agora.metachat.IMetachatSceneEventHandler;
import io.agora.metachat.IMetachatService;
import io.agora.metachat.MetachatConfig;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MetachatServiceImpl extends IMetachatService {
    private static final String TAG = "MetachatServiceImpl";
    private long mNativeHandle = 0;

    private native int nativeAddEventHandler(long nativeMetachatServiceAndroid, Object handler);

    private native int nativeCancelDownloadScene(long nativeMetachatServiceAndroid, long sceneId);

    private native int nativeCleanScene(long nativeMetachatServiceAndroid, long sceneId);

    private native long nativeCreateScene(long nativeMetachatServiceAndroid, String roomName, IMetachatSceneEventHandler eventHandler);

    private static native int nativeDestroy(long handle);

    private native int nativeDownloadScene(long nativeMetachatServiceAndroid, long sceneId);

    private native int nativeGetScenes(long nativeMetachatServiceAndroid);

    private native int nativeIsSceneDownloaded(long nativeMetachatServiceAndroid, long sceneId);

    private native long nativeObjectInit(MetachatConfig config, long rtcEngine);

    private native int nativeRemoveEventHandler(long nativeMetachatServiceAndroid, Object handler);

    @Override // io.agora.metachat.IMetachatService
    public int addEventHandler(IMetachatEventHandler eventHandler) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeAddEventHandler(j11, eventHandler);
    }

    @Override // io.agora.metachat.IMetachatService
    public int cancelDownloadScene(long sceneId) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeCancelDownloadScene(j11, sceneId);
    }

    @Override // io.agora.metachat.IMetachatService
    public int cleanScene(long sceneId) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeCleanScene(j11, sceneId);
    }

    @Override // io.agora.metachat.IMetachatService
    public IMetachatScene createScene(String roomName, IMetachatSceneEventHandler eventHandler) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return null;
        }
        return new MetachatSceneImpl(nativeCreateScene(j11, roomName, eventHandler));
    }

    @Override // io.agora.metachat.IMetachatService
    public int downloadScene(long sceneId) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeDownloadScene(j11, sceneId);
    }

    @Override // io.agora.metachat.IMetachatService
    public int getScenes() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeGetScenes(j11);
    }

    @Override // io.agora.metachat.IMetachatService
    public int initialize(MetachatConfig config) {
        if (config.mRtcEngine == null || config.mAppId.equals("")) {
            return -2;
        }
        if (config.mRtcEngine.loadExtensionProvider("agora_rtm_loader_extension") != 0) {
            Log.e(TAG, "Rtm extension is not loaded");
        }
        long jNativeObjectInit = nativeObjectInit(config, config.mRtcEngine.getNativeHandle());
        this.mNativeHandle = jNativeObjectInit;
        return jNativeObjectInit == 0 ? -7 : 0;
    }

    @Override // io.agora.metachat.IMetachatService
    public int isSceneDownloaded(long sceneId) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeIsSceneDownloaded(j11, sceneId);
    }

    @Override // io.agora.metachat.IMetachatService
    public int release() {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return 0;
        }
        nativeDestroy(j11);
        this.mNativeHandle = 0L;
        return 0;
    }

    @Override // io.agora.metachat.IMetachatService
    public int removeEventHandler(IMetachatEventHandler eventHandler) {
        long j11 = this.mNativeHandle;
        if (j11 == 0) {
            return -7;
        }
        return nativeRemoveEventHandler(j11, eventHandler);
    }

    @Override // io.agora.metachat.IMetachatService
    public String getLauncherVersion(Context ctx) throws IOException {
        if (ctx == null) {
            return new String("unknown");
        }
        try {
            InputStream inputStreamOpen = ctx.getAssets().open("LauncherVersion.txt", 3);
            byte[] bytes = new byte[inputStreamOpen.available()];
            if (inputStreamOpen.read(bytes) <= 0) {
                bytes = "unknown".getBytes();
            }
            inputStreamOpen.close();
            return new String(bytes, "UTF-8");
        } catch (IOException e11) {
            Log.e(TAG, "get launcher version failed, " + e11.getMessage());
            return "";
        }
    }
}
