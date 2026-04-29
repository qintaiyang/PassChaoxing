package com.baidu.speech.asr;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.baidu.speech.EventListener;
import com.baidu.speech.audio.MicrophoneServer;
import com.baidu.speech.core.BDSErrorDescription;
import com.baidu.speech.core.BDSMessage;
import com.baidu.speech.core.BDSParamBase;
import com.baidu.speech.core.BDSSDKLoader;
import com.baidu.speech.utils.AsrError;
import com.baidu.speech.utils.LogUtil;
import com.baidu.speech.utils.Policy;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WakeUpControl implements BDSSDKLoader.BDSCoreEventListener {
    private static String ASR_PARAM_KEY_OFFLINE_APP_CODE = "offline_param_key_app_code.string";
    private static String ASR_PARAM_KEY_PLATFORM = "asr_param_key_platform.string";
    private static String ASR_PARAM_KEY_SDK_VERSION = "asr_param_key_sdk_version.string";
    private static String COMMON_PARAM_KEY_DEBUG_LOG_LEVEL = "common_param_key_debug_log_level.int";
    private static final int EWakeupEngineWorkStatusError = 6;
    private static final int EWakeupEngineWorkStatusLoaded = 3;
    private static final int EWakeupEngineWorkStatusNewData = 7;
    private static final int EWakeupEngineWorkStatusReadyed = 1;
    private static final int EWakeupEngineWorkStatusStarted = 0;
    private static final int EWakeupEngineWorkStatusStopped = 2;
    private static final int EWakeupEngineWorkStatusTriggered = 5;
    private static final int EWakeupEngineWorkStatusUnLoaded = 4;
    private static String MIC_PARAM_KEY_AUDIO_FILE_PATH = "mic_audio_file_path.string";
    private static String MIC_PARAM_KEY_SOCKET_PORT = "mic_param_key_socket_port.int";
    private static String OFFLINE_PARAM_KEY_LICENSE_FILE_PATH = "offline_param_key_license_filepath.string";
    private static final String TAG = "WakeUpControl";
    private static String WAK_CMD_CONFIG = "wak.config";
    private static String WAK_CMD_DATA = "wak.data";
    private static String WAK_CMD_LOAD_ENGINE = "wak.load";
    private static String WAK_CMD_START = "wak.start";
    private static String WAK_CMD_STOP = "wak.stop";
    private static String WAK_CMD_UNLOAD_ENGINE = "wak.unload";
    private static String WP_PARAM_KEY_ENABLE_MODEL_VAD = "wakeup_param_key_mode.int";
    private static String WP_PARAM_KEY_ENABLE_VAD = "wakeup_param_key_enable_vad.bool";
    private static String WP_PARAM_KEY_VAD_DAT_FILE_PATH = "wakeup_param_key_vad_dat_file_path.string";
    private static String WP_PARAM_KEY_WAKEUP_ACCEPT_AUDIO_DATA = "wakeup_param_key_accept_audio_data.bool";
    private static String WP_PARAM_KEY_WAKEUP_DAT_FILE_PATH = "wakeup_param_key_dat_filepath.string";
    private static String WP_PARAM_KEY_WAKEUP_KWD = "wakeup_param_key_kwd.bool";
    private static String WP_PARAM_KEY_WAKEUP_MODE = "wakeup_param_key_mode.int";
    private static String WP_PARAM_KEY_WAKEUP_WORDS = "wakeup_param_key_words.vector<string>";
    private static String WP_PARAM_KEY_WAKEUP_WORDS_FILE_PATH = "wakeup_param_key_words_filepath.string";
    private Context context;
    private boolean mFeedBackAudio;
    private EventListener mListener;
    private JSONObject mParams;
    private BDSSDKLoader.BDSSDKInterface m_Wakeupcore;
    private String outFile = null;
    private boolean mIsWorking = false;

    public enum DebugLogLevel {
        EVRDebugLogLevelOff,
        EVRDebugLogLevelFatal,
        EVRDebugLogLevelError,
        EVRDebugLogLevelWarning,
        EVRDebugLogLevelInformation,
        EVRDebugLogLevelDebug,
        EVRDebugLogLevelTrace
    }

    private String generateErrorResult(int i11) {
        String descFromCode = AsrError.getDescFromCode(i11);
        int i12 = i11 / 1000;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error", i12);
            jSONObject.put(SocialConstants.PARAM_APP_DESC, descFromCode);
            jSONObject.put("sub_error", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    private BDSErrorDescription postEvent(BDSErrorDescription bDSErrorDescription, String str) {
        BDSMessage bDSMessage = new BDSMessage();
        if (str.contains("wp")) {
            bDSMessage.m_messageName = str.replace("wp", "wak");
        } else {
            bDSMessage.m_messageName = str;
        }
        bDSMessage.m_messageParams = new HashMap<>();
        this.mParams.optString(SpeechConstant.APP_NAME, Policy.app(this.context));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PLATFORM, BDSParamBase.objectParam("Android", "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SDK_VERSION, BDSParamBase.objectParam("C++ ASR core", "java.lang.String"));
        LogUtil.m16931v(TAG, " wakeup postEvent to c++  cmd:" + str + " Message:" + bDSMessage.toString());
        try {
            if (this.m_Wakeupcore.postMessage(bDSMessage) == 0) {
                return bDSErrorDescription;
            }
            BDSErrorDescription bDSErrorDescription2 = new BDSErrorDescription();
            bDSErrorDescription2.errorCode = -2;
            bDSErrorDescription2.errorDomain = 1;
            bDSErrorDescription2.errorDescription = "JNI: readyParamsAsrStart Call to Native layer returned error! err";
            return bDSErrorDescription2;
        } catch (Throwable th2) {
            th2.printStackTrace();
            BDSErrorDescription bDSErrorDescription3 = new BDSErrorDescription();
            bDSErrorDescription3.errorCode = -2;
            bDSErrorDescription3.errorDomain = 1;
            bDSErrorDescription3.errorDescription = "JNI: readyParamsWpStart Call to Native layer returned error! err";
            return bDSErrorDescription3;
        }
    }

    private void asrCallBack(BDSMessage bDSMessage, EventListener eventListener) throws Throwable {
        EventListener eventListener2;
        int i11;
        int i12;
        String str;
        String string;
        String strGenerateErrorResult;
        if (bDSMessage.m_messageName.equals(SpeechConstant.WAKEUP_CALLBACK_NAME)) {
            int i13 = ((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_WAK_STATUS)).iValue;
            LogUtil.m16931v(TAG, "WPCallBack:" + bDSMessage.toString());
            if (i13 == 0) {
                eventListener2 = eventListener;
                i11 = 0;
                i12 = 0;
                str = SpeechConstant.CALLBACK_EVENT_WAKEUP_STARTED;
            } else if (i13 == 1) {
                eventListener2 = eventListener;
                i11 = 0;
                i12 = 0;
                str = SpeechConstant.CALLBACK_EVENT_WAKEUP_READY;
            } else {
                if (i13 != 2) {
                    if (i13 == 5) {
                        eventListener2 = eventListener;
                        String str2 = (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_WAK_RESULT)).iValue;
                        HashMap map = new HashMap();
                        map.put("word", str2);
                        map.put(Constants.KEY_ERROR_CODE, 0);
                        map.put("errorDesc", "wakup success");
                        string = new JSONObject((Map) map).toString();
                        i11 = 0;
                        i12 = 0;
                        str = SpeechConstant.CALLBACK_EVENT_WAKEUP_SUCCESS;
                    } else {
                        if (i13 != 6) {
                            if (i13 != 7) {
                                return;
                            }
                            byte[] bArr = bDSMessage.m_messageData;
                            if (this.mFeedBackAudio && bArr != null) {
                                eventListener.onEvent(SpeechConstant.CALLBACK_EVENT_WAKEUP_AUDIO, null, bArr, 0, bArr.length);
                            }
                            saveOutFile(bArr);
                            return;
                        }
                        eventListener2 = eventListener;
                        this.mIsWorking = false;
                        int i14 = ((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ERROR_DOMAIN)).iValue;
                        try {
                            strGenerateErrorResult = generateErrorResult(i14, ((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ERROR_CODE)).iValue);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            strGenerateErrorResult = "";
                        }
                        string = strGenerateErrorResult;
                        i11 = 0;
                        i12 = 0;
                        str = SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR;
                    }
                    eventListener2.onEvent(str, string, null, i11, i12);
                }
                eventListener2 = eventListener;
                this.mIsWorking = false;
                i11 = 0;
                i12 = 0;
                str = SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED;
            }
            string = null;
            eventListener2.onEvent(str, string, null, i11, i12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void clearOutFile() throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th2;
        IOException e11;
        String str = this.outFile;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(this.outFile);
            try {
                try {
                    fileOutputStream.write("".getBytes());
                } catch (IOException e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    if (fileOutputStream == null) {
                        return;
                    }
                    fileOutputStream.close();
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (IOException e14) {
            fileOutputStream = null;
            e11 = e14;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th2 = th4;
            if (fileOutputStream != null) {
            }
            throw th2;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String generateErrorResult(int i11, int i12) {
        if (AsrError.getDescFromCode(i12) == null) {
            if (i11 == 38) {
                i12 = 1 == i12 ? 11001 : 2 == i12 ? 11002 : 3 == i12 ? 11003 : 4 == i12 ? 11004 : 5 == i12 ? 11005 : 6 == i12 ? 11006 : 7 == i12 ? AsrError.ERROR_WAKEUP_MEM_ALLOC_FAIL : 8 == i12 ? AsrError.ERROR_WAKEUP_ENGINE_RESET_FAIL : 9 == i12 ? AsrError.ERROR_WAKEUP_ENGINE_FREE_FAIL : 10 == i12 ? AsrError.ERROR_WAKEUP_ENGINE_NOT_SUPPORT : 11 == i12 ? AsrError.ERROR_WAKEUP_RECOGNIZE_FAIL : -1;
            } else if (i11 == 20 && 1 == i12) {
                i12 = AsrError.ERROR_AUDIO_VAD_INCORRECT;
            }
        }
        return generateErrorResult(i12);
    }

    private BDSErrorDescription initWp(BDSErrorDescription bDSErrorDescription, JSONObject jSONObject) throws PackageManager.NameNotFoundException {
        HashMap<String, BDSParamBase> map;
        String str;
        BDSParamBase bDSParamBaseBoolParam;
        String str2 = null;
        try {
            ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                str2 = applicationInfo.metaData.getInt("com.baidu.speech.APP_ID") + "";
            }
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
        }
        String strOptString = jSONObject.optString("appid", str2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(SpeechConstant.WP_WORDS);
        Vector vector = new Vector();
        if (jSONArrayOptJSONArray != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                try {
                    vector.add(jSONArrayOptJSONArray.getString(i11));
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
        }
        String strOptString2 = jSONObject.optString(SpeechConstant.WP_DAT_FILEPATH, jSONObject.optString("wp.res-file", jSONObject.optString("res-file", String.format("%s/%s", this.context.getApplicationInfo().nativeLibraryDir, "libbd_easr_s1_merge_normal_20151216.dat.so"))));
        String strOptString3 = jSONObject.optString("wp.kws-file", jSONObject.optString(SpeechConstant.WP_WORDS_FILE));
        String strOptString4 = jSONObject.optString(SpeechConstant.IN_FILE);
        String strOptString5 = jSONObject.optString("decoder-offline.license-file-path", jSONObject.optString("license-file-path", jSONObject.optString("license")));
        int iOptInt = jSONObject.optInt(SpeechConstant.LOG_LEVEL, -1);
        if (Log.isLoggable(LogUtil.LOGTAG, 3)) {
            iOptInt = 5;
        } else if (Log.isLoggable(LogUtil.LOGTAG, 2)) {
            iOptInt = 6;
        }
        this.mFeedBackAudio = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_DATA, false);
        this.outFile = jSONObject.optString(SpeechConstant.OUT_FILE);
        BDSMessage bDSMessage = new BDSMessage();
        bDSMessage.m_messageName = WAK_CMD_CONFIG;
        HashMap<String, BDSParamBase> map2 = new HashMap<>();
        bDSMessage.m_messageParams = map2;
        map2.put(ASR_PARAM_KEY_OFFLINE_APP_CODE, BDSParamBase.objectParam(strOptString, "java.lang.String"));
        bDSMessage.m_messageParams.put(WP_PARAM_KEY_WAKEUP_DAT_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString2), "java.lang.String"));
        bDSMessage.m_messageParams.put(WP_PARAM_KEY_WAKEUP_WORDS, BDSParamBase.objectParam(vector, "java.util.Vector;"));
        bDSMessage.m_messageParams.put(WP_PARAM_KEY_WAKEUP_WORDS_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString3), "java.lang.String"));
        bDSMessage.m_messageParams.put(OFFLINE_PARAM_KEY_LICENSE_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString5), "java.lang.String"));
        bDSMessage.m_messageParams.put(MIC_PARAM_KEY_AUDIO_FILE_PATH, BDSParamBase.objectParam(strOptString4, "java.lang.String"));
        if (jSONObject.optBoolean(SpeechConstant.WP_VAD_ENABLE, false)) {
            bDSMessage.m_messageParams.put(WP_PARAM_KEY_ENABLE_VAD, BDSParamBase.boolParam(true));
            bDSMessage.m_messageParams.put(WP_PARAM_KEY_ENABLE_MODEL_VAD, BDSParamBase.intParam(2));
            map = bDSMessage.m_messageParams;
            str = WP_PARAM_KEY_VAD_DAT_FILE_PATH;
            bDSParamBaseBoolParam = BDSParamBase.objectParam(this.context.getApplicationInfo().nativeLibraryDir, "java.lang.String");
        } else {
            map = bDSMessage.m_messageParams;
            str = WP_PARAM_KEY_ENABLE_VAD;
            bDSParamBaseBoolParam = BDSParamBase.boolParam(false);
        }
        map.put(str, bDSParamBaseBoolParam);
        if (jSONObject.optBoolean("wp.kwd_enable", false)) {
            bDSMessage.m_messageParams.put(WP_PARAM_KEY_WAKEUP_KWD, BDSParamBase.boolParam(true));
        }
        bDSMessage.m_messageParams.put(MIC_PARAM_KEY_SOCKET_PORT, BDSParamBase.intParam(jSONObject.optInt("audio.socketport")));
        if (iOptInt != -1) {
            bDSMessage.m_messageParams.put(COMMON_PARAM_KEY_DEBUG_LOG_LEVEL, BDSParamBase.intParam(iOptInt));
        }
        bDSMessage.m_messageParams.put(WP_PARAM_KEY_WAKEUP_ACCEPT_AUDIO_DATA, BDSParamBase.boolParam(this.mFeedBackAudio));
        boolean zOptBoolean = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_VOLUME, true);
        if (!zOptBoolean) {
            bDSMessage.m_messageParams.put("mic_accept_audio_volume.bool", BDSParamBase.boolParam(zOptBoolean));
        }
        int iOptInt2 = jSONObject.optInt("wp.mode", 0);
        if (iOptInt2 > 0) {
            bDSMessage.m_messageParams.put(WP_PARAM_KEY_WAKEUP_MODE, BDSParamBase.intParam(iOptInt2));
        }
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PLATFORM, BDSParamBase.objectParam("Android", "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SDK_VERSION, BDSParamBase.objectParam("C++ ASR core", "java.lang.String"));
        try {
            int iPostMessage = this.m_Wakeupcore.postMessage(bDSMessage);
            if (iPostMessage == 0) {
                return bDSErrorDescription;
            }
            BDSErrorDescription bDSErrorDescription2 = new BDSErrorDescription();
            bDSErrorDescription2.errorCode = -2;
            bDSErrorDescription2.errorDomain = 1;
            bDSErrorDescription2.errorDescription = "JNI: readyParamsWpStart Call to Native layer returned error! err( " + iPostMessage + " )";
            return bDSErrorDescription2;
        } catch (Throwable th2) {
            th2.printStackTrace();
            BDSErrorDescription bDSErrorDescription3 = new BDSErrorDescription();
            bDSErrorDescription3.errorCode = -2;
            bDSErrorDescription3.errorDomain = 1;
            bDSErrorDescription3.errorDescription = "JNI: readyParamsWpStart Call to Native layer returned error! err";
            return bDSErrorDescription3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String loadSourceFromUri(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        InputStream inputStream;
        InputStream resourceAsStream;
        InputStream inputStream2 = null;
        if (str == null || str.equals("")) {
            return null;
        }
        if (new File(str).exists()) {
            return str;
        }
        try {
            Matcher matcher = Pattern.compile("(.*?)://(.*)").matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                if (strGroup.equalsIgnoreCase("file")) {
                    resourceAsStream = new FileInputStream(strGroup2);
                } else if (strGroup.equalsIgnoreCase("asset") || strGroup.equalsIgnoreCase("assets")) {
                    String str2 = strGroup2.startsWith("/") ? "" : "/";
                    resourceAsStream = getClass().getResourceAsStream("/assets" + str2 + strGroup2);
                } else {
                    resourceAsStream = strGroup.equalsIgnoreCase(Constants.SEND_TYPE_RES) ? getClass().getResourceAsStream(strGroup2) : null;
                }
                try {
                    if (resourceAsStream == null) {
                        throw new IOException("bad data source");
                    }
                    byte[] bArr = new byte[1024];
                    File file = new File(this.context.getFilesDir().getAbsolutePath() + strGroup2);
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                    while (true) {
                        try {
                            int i11 = resourceAsStream.read(bArr);
                            if (i11 <= 0) {
                                break;
                            }
                            randomAccessFile2.write(bArr, 0, i11);
                        } catch (Exception e11) {
                            InputStream inputStream3 = resourceAsStream;
                            randomAccessFile = randomAccessFile2;
                            e = e11;
                            inputStream = inputStream3;
                            try {
                                e.printStackTrace();
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                }
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream2 = inputStream;
                                if (inputStream2 != null) {
                                    try {
                                        inputStream2.close();
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                if (randomAccessFile != null) {
                                    throw th;
                                }
                                try {
                                    randomAccessFile.close();
                                    throw th;
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            InputStream inputStream4 = resourceAsStream;
                            randomAccessFile = randomAccessFile2;
                            th = th3;
                            inputStream2 = inputStream4;
                            if (inputStream2 != null) {
                            }
                            if (randomAccessFile != null) {
                            }
                        }
                    }
                    String absolutePath = file.getAbsolutePath();
                    try {
                        resourceAsStream.close();
                    } catch (Exception e16) {
                        e16.printStackTrace();
                    }
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                    return absolutePath;
                } catch (Exception e18) {
                    e = e18;
                    inputStream = resourceAsStream;
                    randomAccessFile = null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream2 = resourceAsStream;
                    randomAccessFile = null;
                }
            }
        } catch (Exception e19) {
            e = e19;
            randomAccessFile = null;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            randomAccessFile = null;
        }
        return null;
    }

    private void saveOutFile(byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        String str = this.outFile;
        if (str == null || str.equals("") || bArr == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(this.outFile, true);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (IOException e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            throw th;
        }
    }

    public BDSErrorDescription postEvent(String str, String str2) throws Throwable {
        BDSErrorDescription bDSErrorDescription;
        LogUtil.m16931v(TAG, " wakeup postEvent  cmd:" + str + " params:" + str2);
        try {
        } catch (Throwable th2) {
            th2.printStackTrace();
            bDSErrorDescription = new BDSErrorDescription();
        }
        if (!this.m_Wakeupcore.instanceInitialized()) {
            bDSErrorDescription = new BDSErrorDescription();
            bDSErrorDescription.errorCode = -1;
            bDSErrorDescription.errorDomain = 1;
            bDSErrorDescription.errorDescription = "JNI: ASR Core native layer is not initialized!";
            return bDSErrorDescription;
        }
        if (str2 != null) {
            try {
                if (str2.equals("")) {
                    this.mParams = new JSONObject();
                } else {
                    this.mParams = new JSONObject(str2);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                this.mParams = new JSONObject();
            }
        } else {
            this.mParams = new JSONObject();
        }
        if (str.equals(SpeechConstant.WAKEUP_START)) {
            if (this.mIsWorking) {
                return null;
            }
            this.mIsWorking = true;
            try {
                if (!this.mParams.has("audio.socketport")) {
                    this.mParams.put("audio.socketport", MicrophoneServer.create(this.mParams.optString(SpeechConstant.IN_FILE), this.mParams.has(SpeechConstant.AUDIO_SOURCE) ? this.mParams.optInt(SpeechConstant.AUDIO_SOURCE) : 1));
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            initWp(null, this.mParams);
            postEvent((BDSErrorDescription) null, WAK_CMD_LOAD_ENGINE);
            clearOutFile();
        } else if (str.equals(SpeechConstant.WAKEUP_STOP)) {
            postEvent((BDSErrorDescription) null, WAK_CMD_UNLOAD_ENGINE);
        }
        return postEvent((BDSErrorDescription) null, str);
    }

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSCoreEventListener
    public void receiveCoreEvent(BDSMessage bDSMessage, BDSSDKLoader.BDSSDKInterface bDSSDKInterface) throws Throwable {
        EventListener eventListener = this.mListener;
        if (eventListener == null || bDSMessage == null) {
            return;
        }
        asrCallBack(bDSMessage, eventListener);
    }

    public void setListener(EventListener eventListener) {
        this.mListener = eventListener;
    }

    public WakeUpControl(Context context) throws Exception {
        this.context = context;
        BDSSDKLoader.loadLibraries();
        try {
            BDSSDKLoader.BDSSDKInterface sDKObjectForSDKType = BDSSDKLoader.getSDKObjectForSDKType("WakeupCore", context);
            this.m_Wakeupcore = sDKObjectForSDKType;
            if (sDKObjectForSDKType != null) {
                if (sDKObjectForSDKType.instanceInitialized()) {
                    this.m_Wakeupcore.setListener(this);
                    return;
                }
                throw new Exception("Failed initialize ASR Core native layer");
            }
            throw new Exception("ASR core support is not linked in package");
        } catch (Throwable th2) {
            th2.printStackTrace();
            throw new Exception("Can't found ASR Core native method");
        }
    }

    private File getDiskCacheDir(Context context) {
        return context.getCacheDir();
    }
}
