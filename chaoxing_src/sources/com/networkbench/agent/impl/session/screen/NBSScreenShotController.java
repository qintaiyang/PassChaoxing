package com.networkbench.agent.impl.session.screen;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.p403h.p404a.C29392h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSScreenShotController {
    private static final String TAG = "NBSAgent.NBSScreenShotController";

    @VisibleForTesting
    protected static final Map<ShotControllerType, NBSScreenShotController> controllersMap;
    protected long lastShotTime;
    private int shotThresold;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShotControllerType {
        SCREEN_SHOT_TYPE,
        GESTURE_SHOT_TYPE
    }

    static {
        HashMap map = new HashMap();
        controllersMap = map;
        map.put(ShotControllerType.SCREEN_SHOT_TYPE, new NBSScreenShotController(300));
        map.put(ShotControllerType.GESTURE_SHOT_TYPE, new NBSScreenShotController(0));
    }

    public static NBSScreenShotController getShotController(ShotControllerType shotControllerType) {
        return controllersMap.get(shotControllerType);
    }

    public NBSBitmapBean doShot(long j11, C29392h c29392h, String str) {
        if (C29705p.f112228q != 0 || !C29705p.m119822v().m119954m()) {
            Logger.debug(TAG, " doShot error  isRecord_enabled : " + C29705p.m119822v().m119954m());
            return null;
        }
        if (!NBSBitmapBeansControl.getInstance().getBitmapBeans().isReplayCanCollecion()) {
            Logger.warning(TAG, "replay can not collection");
            return null;
        }
        if (isOverShotThresold(System.currentTimeMillis())) {
            this.lastShotTime = System.currentTimeMillis();
            return realShot(j11, c29392h, str);
        }
        Logger.debug(TAG, "current shot time is small than thresold : 300ms , skip shot screen");
        return null;
    }

    public boolean isOverShotThresold(long j11) {
        int i11 = this.shotThresold;
        return i11 == 0 || j11 - this.lastShotTime > ((long) i11);
    }

    public NBSBitmapBean realShot(long j11, C29392h c29392h, String str) {
        Logger.debug(TAG, "do shot begin");
        return NBSScreenRecordTimer.storeBitmap(j11, c29392h, str);
    }

    @VisibleForTesting
    public NBSScreenShotController(int i11) {
        if (i11 > 0) {
            this.shotThresold = i11;
        }
    }
}
