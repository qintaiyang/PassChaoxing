package com.networkbench.agent.impl.session.screen;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p403h.p404a.C29392h;
import com.networkbench.agent.impl.session.screen.NBSScreenShotController;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSScreenRecordTimer implements Runnable {
    private static final String TAG = "NBSAgent.NBSScreenRecordTimer";

    public static NBSBitmapBean storeBitmap(long j11, C29392h c29392h, String str) {
        NBSBitmapBean nBSBitmapBean = new NBSBitmapBean(j11, c29392h);
        nBSBitmapBean.setSessionID(str);
        NBSScreenRecordingUtil.getScreenRecordBitmap(nBSBitmapBean);
        return nBSBitmapBean;
    }

    public static void storeBitmapDelay(long j11) {
        if (Build.VERSION.SDK_INT < 26) {
            Logger.debug(TAG, "os version is small 8.0, skip screen shot");
            return;
        }
        Logger.debug(TAG, "storeBitmapDelay   delayTime :" + j11);
        NBSBitmapBeansControl.getInstance().getSessionIdRefresh();
        if (C29705p.f112228q == 0 && C29705p.m119822v().m119954m()) {
            try {
                new Handler(Looper.getMainLooper()).postDelayed(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.session.screen.NBSScreenRecordTimer.1
                    @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                    public void tryCatchRun() {
                        try {
                            NBSScreenShotController.getShotController(NBSScreenShotController.ShotControllerType.SCREEN_SHOT_TYPE).doShot(System.currentTimeMillis(), null, null);
                        } catch (Throwable th2) {
                            C29245h.m117490q("NBSScreenRecordTimer  storeBitmapDelay has an error : " + th2.getMessage());
                        }
                    }
                }, j11);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
    }
}
