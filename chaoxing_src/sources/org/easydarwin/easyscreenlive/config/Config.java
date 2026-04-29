package org.easydarwin.easyscreenlive.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.mipush.sdk.Constants;
import org.android.agoo.message.MessageService;
import org.easydarwin.easyscreenlive.screen_live.utils.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Config {
    public static final String DEFAULT_SERVER_PORT = "8554";
    public static final String DEFAULT_STREAM_ID = String.valueOf(12345);
    public static final String K_RESOLUTION = "k_resolution";
    public static final String LIVE_ARQ_ENABLE = "LIVE_ARQ_ENABLE";
    public static final String LIVE_BIT_RATE = "LIVE_BIT_RATE";
    public static final String LIVE_ENABLE_AUDIO_PUSH = "LIVE_ENABLE_AUDIO_PUSH";
    public static final String LIVE_ENABLE_FRAME = "LIVE_ENABLE_FRAME";
    public static final String LIVE_FEC_ENABLE = "LIVE_FEC_ENABLE";
    public static final String LIVE_FEC_GROUD_SIZE = "LIVE_FEC_GROUD_SIZE";
    public static final String LIVE_FEC_PARAM = "LIVE_FEC_PARAM";
    public static final String LIVE_MUL_PORT = "LIVE_MUL_PORT";
    public static final String LIVE_TYPE = "LIVE_TYPE";
    public static final String LIVE_TYPE_MULTICAST = "1";
    public static final String LIVE_TYPE_UNICAST = "0";
    public static final String PREF_NAME = "easy_pref";
    public static final String SERVER_PORT = "SERVER_PORT";
    public static final String STREAM_ID = "STREAM_ID";

    public static int getBitRate(Context context) {
        return Integer.parseInt(context.getSharedPreferences("config", 0).getString(LIVE_BIT_RATE, "4096"));
    }

    public static String getEnableArq(Context context) {
        return context.getSharedPreferences("config", 0).getString(LIVE_ARQ_ENABLE, "0");
    }

    public static String getEnableAudio(Context context) {
        return context.getSharedPreferences("config", 0).getString(LIVE_ENABLE_AUDIO_PUSH, "0");
    }

    public static int getEnableFrame(Context context) {
        return Integer.parseInt(context.getSharedPreferences("config", 0).getString(LIVE_ENABLE_FRAME, "0"));
    }

    public static String getEnablefec(Context context) {
        return context.getSharedPreferences("config", 0).getString(LIVE_FEC_ENABLE, "0");
    }

    public static int getFecGroudSize(Context context) {
        return Integer.parseInt(context.getSharedPreferences("config", 0).getString(LIVE_FEC_GROUD_SIZE, MessageService.MSG_DB_COMPLETE));
    }

    public static int getFecParam(Context context) {
        return Integer.parseInt(context.getSharedPreferences("config", 0).getString(LIVE_FEC_PARAM, "30"));
    }

    public static String getLiveType(Context context) {
        return context.getSharedPreferences("config", 0).getString(LIVE_TYPE, "0");
    }

    public static String getMulPort(Context context) {
        return context.getSharedPreferences("config", 0).getString(LIVE_MUL_PORT, "1234");
    }

    public static String getRtspPort(Context context) {
        return context.getSharedPreferences("config", 0).getString(SERVER_PORT, DEFAULT_SERVER_PORT);
    }

    public static String getStreamName(Context context) {
        return context.getSharedPreferences("config", 0).getString(STREAM_ID, DEFAULT_STREAM_ID);
    }

    public static void saveBitRate(Context context, int bitRate) {
        saveStringIntoPref(context, LIVE_BIT_RATE, "" + bitRate);
    }

    public static void saveEnableArq(Context context, String value) {
        saveStringIntoPref(context, LIVE_ARQ_ENABLE, value);
    }

    public static void saveEnableAudio(Context context, String value) {
        saveStringIntoPref(context, LIVE_ENABLE_AUDIO_PUSH, value);
    }

    public static void saveEnableFrame(Context context, String value) {
        saveStringIntoPref(context, LIVE_ENABLE_FRAME, value);
    }

    public static void saveEnablefec(Context context, String value) {
        saveStringIntoPref(context, LIVE_FEC_ENABLE, value);
    }

    public static void saveFecGroudSize(Context context, int groudSize) {
        saveStringIntoPref(context, LIVE_FEC_GROUD_SIZE, "" + groudSize);
    }

    public static void saveFecParam(Context context, int fecParam) {
        saveStringIntoPref(context, LIVE_FEC_PARAM, "" + fecParam);
    }

    public static void saveLiveType(Context context, String value) {
        saveStringIntoPref(context, LIVE_TYPE, value);
    }

    public static void saveMulPort(Context context, String value) {
        saveStringIntoPref(context, LIVE_MUL_PORT, value);
    }

    public static void saveRtspPort(Context context, String value) {
        saveStringIntoPref(context, SERVER_PORT, value);
    }

    public static void saveStreamName(Context context, String value) {
        saveStringIntoPref(context, STREAM_ID, value);
    }

    public static void saveStringIntoPref(Context context, String key, String value) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("config", 0).edit();
        editorEdit.putString(key, value);
        editorEdit.commit();
    }

    public static String getRtspUrl(Context context) {
        String streamName = getStreamName(context);
        return "rtsp://" + Util.getLocalIpAddress(context) + Constants.COLON_SEPARATOR + getRtspPort(context) + "/" + streamName;
    }
}
