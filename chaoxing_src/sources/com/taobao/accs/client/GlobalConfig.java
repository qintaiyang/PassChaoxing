package com.taobao.accs.client;

import android.content.Context;
import com.taobao.accs.ChannelService;
import com.taobao.accs.IProcessName;
import com.taobao.accs.client.AccsConfig;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30265t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GlobalConfig {
    public static AccsConfig.ACCS_GROUP mGroup = AccsConfig.ACCS_GROUP.OPEN;
    public static boolean enableCookie = true;
    private static boolean enableJobHeartbeat = false;
    private static boolean enableAlarmHeartbeat = false;
    private static int sReportThirdTokenDelay = 10;

    public static int getReportThirdTokenDelay() {
        return sReportThirdTokenDelay;
    }

    public static boolean isAlarmHeartbeatEnable() {
        return enableAlarmHeartbeat;
    }

    public static boolean isJobHeartbeatEnable() {
        return enableJobHeartbeat;
    }

    public static void setChannelProcessName(String str) {
        C30191a.f114824d = str;
    }

    public static void setChannelReuse(boolean z11, AccsConfig.ACCS_GROUP accs_group) {
        GlobalClientInfo.f114810d = z11;
        mGroup = accs_group;
    }

    public static void setControlFrameMaxRetry(int i11) {
        Message.CONTROL_MAX_RETRY_TIMES = i11;
    }

    public static void setCurrProcessNameImpl(IProcessName iProcessName) {
        C30191a.f114825e = iProcessName;
    }

    public static void setMainProcessName(String str) {
        C30191a.f114823c = str;
    }

    public static void setReportThirdTokenDelay(int i11) {
        if (i11 < 0) {
            sReportThirdTokenDelay = 0;
        } else {
            sReportThirdTokenDelay = Math.min(i11, 10);
        }
    }

    public static void setAlarmHeartbeatEnable(boolean z11) {
        ALog.m122465d("GlobalConfig", "setAlarmHeartbeatEnable", "enable", Boolean.valueOf(z11));
        enableAlarmHeartbeat = z11;
    }

    public static void setEnableForeground(Context context, boolean z11) {
        int i11 = 0;
        ALog.m122468i("GlobalConfig", "setEnableForeground", "enable", Boolean.valueOf(z11));
        if (z11) {
            i11 = 21;
        }
        C30265t.m122562a(context, ChannelService.SUPPORT_FOREGROUND_VERSION_KEY, i11);
    }

    public static void setJobHeartbeatEnable(boolean z11) {
        ALog.m122465d("GlobalConfig", "setJobHeartBeatEnable", "enable", Boolean.valueOf(z11));
        enableJobHeartbeat = z11;
    }
}
