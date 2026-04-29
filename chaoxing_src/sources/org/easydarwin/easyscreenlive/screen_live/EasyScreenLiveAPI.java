package org.easydarwin.easyscreenlive.screen_live;

import android.os.Message;
import android.view.SurfaceView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EasyScreenLiveAPI {
    public static LiveRtspConfig liveRtspConfig = new LiveRtspConfig();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EASY_PUSH_SERVICE_STATUS {
        public static final int STATUS_LEISURE = 0;
        public static final int STATUS_PUSH_CAMREA_BACK = 2;
        public static final int STATUS_PUSH_CAMREA_FRONT = 3;
        public static final int STATUS_PUSH_SCREEN = 1;
    }

    public static void setEnablePushAudio(boolean isEnable) {
        if (isEnable) {
            CapScreenService.sendCmd(5);
        } else {
            CapScreenService.sendCmd(6);
        }
    }

    public static int startPush(LiveRtspConfig config, SurfaceView mSurfaceView) {
        liveRtspConfig.intConfig(config);
        if (getPushStatus() == 0) {
            int i11 = liveRtspConfig.pushdev;
            if (i11 == 0 || i11 == 1) {
                CapScreenService.sendCmd(1);
            } else if (i11 == 2) {
                Message message = new Message();
                message.what = 3;
                message.obj = mSurfaceView;
                CapScreenService.sendMsg(message);
            } else if (i11 == 3) {
                Message message2 = new Message();
                message2.what = 2;
                message2.obj = mSurfaceView;
                CapScreenService.sendMsg(message2);
            }
        } else {
            CapScreenService.sendCmd(0);
        }
        return 0;
    }

    private EasyScreenLiveAPI() {
    }

    public static int getPushStatus() {
        return ScreenLiveManager.getPushServiceStatus();
    }

    public static int stopPush() {
        C6335d.m22919d().mo22907e("xxx", "===== stop push");
        if (ScreenLiveManager.getPushServiceStatus() != 0) {
            CapScreenService.sendCmd(0);
        }
        return 0;
    }
}
