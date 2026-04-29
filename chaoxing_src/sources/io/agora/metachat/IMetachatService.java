package io.agora.metachat;

import android.content.Context;
import io.agora.metachat.internal.MetachatServiceImpl;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class IMetachatService {
    private static IMetachatService mInstance;

    public abstract int addEventHandler(IMetachatEventHandler eventHandler);

    public abstract int cancelDownloadScene(long sceneId);

    public abstract int cleanScene(long sceneId);

    public abstract IMetachatScene createScene(String roomName, IMetachatSceneEventHandler eventHandler);

    public abstract int downloadScene(long sceneId);

    public abstract String getLauncherVersion(Context ctx);

    public abstract int getScenes();

    public abstract int initialize(MetachatConfig cfg);

    public abstract int isSceneDownloaded(long sceneId);

    public abstract int release();

    public abstract int removeEventHandler(IMetachatEventHandler eventHandler);

    public static synchronized IMetachatService create() {
        try {
            if (mInstance == null) {
                mInstance = new MetachatServiceImpl();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mInstance;
    }

    public static synchronized void destroy() {
        IMetachatService iMetachatService = mInstance;
        if (iMetachatService == null) {
            return;
        }
        iMetachatService.release();
        mInstance = null;
    }
}
