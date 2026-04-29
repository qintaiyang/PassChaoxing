package com.landicorp.robert.comm.setting;

import com.landicorp.robert.comm.control.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CSettingFactory {
    public static final String LOG_FILENAME = "I-CSettingFactory.txt";
    private static final String PATH_RESOURCE_STRING = "com/landicorp/robert/comm/setting/CommParams.xml";
    private static final String TAG_AUDIO_STRING = "audio";

    public static CSetting create() {
        return new CSetting();
    }

    public static CSetting create(AudioCommParam audioCommParam) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "create argument = " + audioCommParam);
        if (audioCommParam == null) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "create path = " + PATH_RESOURCE_STRING);
            audioCommParam = (AudioCommParam) new CommParamLoader("audio").LoadFromResource(PATH_RESOURCE_STRING);
        }
        CSetting cSetting = new CSetting(audioCommParam);
        Logger.shareInstance().writeLog(LOG_FILENAME, "create setting = " + cSetting);
        return cSetting;
    }
}
