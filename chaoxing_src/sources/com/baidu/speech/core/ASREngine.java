package com.baidu.speech.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.volley.DefaultRetryPolicy;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.speech.asr.ASRListener;
import com.baidu.speech.asr.EventContext;
import com.baidu.speech.asr.SpeechConstant;
import com.baidu.speech.audio.MicrophoneServer;
import com.baidu.speech.core.BDSParamBase;
import com.baidu.speech.core.BDSSDKLoader;
import com.baidu.speech.utils.AsrError;
import com.baidu.speech.utils.CommonParam;
import com.baidu.speech.utils.LogUtil;
import com.baidu.speech.utils.Policy;
import com.baidu.speech.utils.Utility;
import com.baidu.speech.utils.auth.OfflineParams;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sv.C40097a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ASREngine implements BDSSDKLoader.BDSCoreEventListener {
    private static String ASR_CMD_CANCEL = "asr.cancel";
    private static String ASR_CMD_CONFIG = "asr.config";
    private static String ASR_CMD_LOAD_ENGINE = "asr.kws.load";
    private static String ASR_CMD_START = "asr.start";
    private static String ASR_CMD_STOP = "asr.stop";
    private static String ASR_CMD_UNLOAD_ENGINE = "asr.kws.unload";
    private static String ASR_CMD_UPLOAD_CANCEL = "asr.upload.cancel";
    private static String ASR_CMD_UPLOAD_CONTRACT = "asr.upload.contract";
    private static String ASR_CMD_UPLOAD_WORDS = "asr.upload.words";
    private static String ASR_PARAM_KEY_ACCEPT_AUDIO_DATA = "asr_param_key_accept_audio_data.bool";
    private static String ASR_PARAM_KEY_API_SECRET_KEYS = "asr_param_key_api_secret_key.vector<string>";
    private static String ASR_PARAM_KEY_APP = "asr_param_key_app.string";
    private static String ASR_PARAM_KEY_AUDIO_FILE_PATH = "mic_audio_file_path.string";
    private static String ASR_PARAM_KEY_AUDIO_mills = "mic_audio_mills.string";
    private static String ASR_PARAM_KEY_BROWSER_USER_AGENT = "asr_param_key_browser_user_agent.string";
    private static String ASR_PARAM_KEY_BUA = "asr_param_key_bua.string";
    private static String ASR_PARAM_KEY_CHUNK_ENABLE = "asr_param_key_chunk_enable.bool";
    private static String ASR_PARAM_KEY_CHUNK_KEY = "asr_param_key_chunk_key.string";
    private static String ASR_PARAM_KEY_CHUNK_PARAM = "asr_param_key_chunk_param.string";
    private static String ASR_PARAM_KEY_CHUNK_TTS = "asr_param_key_chunk_tts.string";
    private static String ASR_PARAM_KEY_CITY_ID = "asr_param_key_city_id.int";
    private static String ASR_PARAM_KEY_COK = "asr_param_key_cok.string";
    private static String ASR_PARAM_KEY_COMPRESSION_TYPE = "asr_param_key_compression_type.int";
    private static String ASR_PARAM_KEY_DEV = "asr_param_key_dev.string";
    private static String ASR_PARAM_KEY_DISABLE_PUNCTUATION = "asr_param_key_disable_punctuation.bool";
    private static String ASR_PARAM_KEY_DNN_HEAD_SIL_DURATION = "asr_param_key_dnn_head_sil_duration.int";
    private static String ASR_PARAM_KEY_DNN_MIN_SP_DURATION = "asr_param_key_dnn_min_sp_duration.int";
    private static String ASR_PARAM_KEY_DNN_SIL_THRESHOLD = "asr_param_key_dnn_sil_threshold.float";
    private static String ASR_PARAM_KEY_DNN_SPEECH_THRESHOLD = "asr_param_key_dnn_speech_threshold.float";
    private static String ASR_PARAM_KEY_ENABLE_CONTACTS = "asr_param_key_enable_contacts.bool";
    private static String ASR_PARAM_KEY_ENABLE_DRC = "asr_param_key_enable_drc.bool";
    private static String ASR_PARAM_KEY_ENABLE_EARLY_RETURN = "asr_param_key_enable_early_return.bool";
    private static String ASR_PARAM_KEY_ENABLE_HTTPDNS = "asr_param_key_enable_httpdns.bool";
    private static String ASR_PARAM_KEY_ENABLE_LICENSE_DONE = "asr_param_key_enable_license_done.bool";
    private static String ASR_PARAM_KEY_ENABLE_LOCAL_VAD = "asr_param_key_enable_local_vad.bool";
    private static String ASR_PARAM_KEY_ENABLE_LONG_SPEECH = "asr_param_key_enable_long_speech.bool";
    private static String ASR_PARAM_KEY_ENABLE_MODEL_VAD = "asr_param_key_enable_model_vad.int";
    private static String ASR_PARAM_KEY_ENABLE_NLU = "asr_param_key_enable_nlu.bool";
    private static String ASR_PARAM_KEY_ENABLE_NUMBERFORMAT = "asr_param_key_enable_numberformat.bool";
    private static String ASR_PARAM_KEY_ENABLE_SERVER_VAD = "asr_param_key_enable_server_vad.bool";
    private static String ASR_PARAM_KEY_FRM = "asr_param_key_frm.string";
    private static String ASR_PARAM_KEY_GLB = "asr_param_key_glb.string";
    private static String ASR_PARAM_KEY_KWS_PROTOCOL = "asr_param_key_kws_protocol.int";
    private static String ASR_PARAM_KEY_LANGUAGE = "asr_param_key_language.int";
    private static String ASR_PARAM_KEY_LM_ID = "asr_param_key_lm_id.int";
    private static String ASR_PARAM_KEY_LTP = "asr_param_key_ltp.string";
    private static String ASR_PARAM_KEY_MAX_WAIT_DURATION = "asr_param_key_max_wait_duration.int";
    private static String ASR_PARAM_KEY_MODEL_VAD_DAT_FILE = "asr_param_key_model_vad_dat_file.string";
    private static String ASR_PARAM_KEY_MULTI_START_AND_END = "asr_param_key_multi_start_and_end.bool";
    private static String ASR_PARAM_KEY_NETWORK_STATUS = "asr_param_key_network_status.int";
    private static String ASR_PARAM_KEY_OFFLINE_APP_CODE = "offline_param_key_app_code.string";
    private static String ASR_PARAM_KEY_OFFLINE_ENGINE_DAT_FILE_PATH = "kws_param_key_dat_filepath.string";
    private static String ASR_PARAM_KEY_OFFLINE_ENGINE_GRAMMER_FILE_PATH = "kws_param_key_grammer_filepath.string";
    private static String ASR_PARAM_KEY_OFFLINE_ENGINE_TYPE = "kws_param_key_type.int";
    private static String ASR_PARAM_KEY_PAM = "asr_param_key_pam.string";
    private static String ASR_PARAM_KEY_PLATFORM = "asr_param_key_platform.string";
    private static String ASR_PARAM_KEY_PRODUCT_ID = "asr_param_key_product_id.string";
    private static String ASR_PARAM_KEY_PROPERTY_LIST = "asr_param_key_property_list.vector<int>";
    private static String ASR_PARAM_KEY_PROTOCOL = "asr_param_key_protocol.int";
    private static String ASR_PARAM_KEY_PU = "asr_param_key_pu.string";
    private static String ASR_PARAM_KEY_PUNCTUATION_EXT_MODE = "asr_param_key_punctuation_ext_mode.int";
    private static String ASR_PARAM_KEY_REALTIME_DATA = "asr_param_key_realtime_data.string";
    private static String ASR_PARAM_KEY_RSV = "asr_param_key_rsv.map<string,string>";
    private static String ASR_PARAM_KEY_SAMPLE_RATE = "asr_param_key_sample_rate.int";
    private static String ASR_PARAM_KEY_SDK_VERSION = "asr_param_key_sdk_version.string";
    private static String ASR_PARAM_KEY_SERVER_AGENT_URL = "asr_param_key_server_agent_url.string";
    private static String ASR_PARAM_KEY_SERVER_URL = "asr_param_key_server_url.string";
    private static String ASR_PARAM_KEY_START_TONE = "asr_param_key_start_tone.int";
    private static String ASR_PARAM_KEY_STC = "asr_param_key_stc.string";
    private static String ASR_PARAM_KEY_STRATEGY = "asr_param_key_strategy.int";
    private static String ASR_PARAM_KEY_TXT = "asr_param_key_txt.string";
    private static String ASR_PARAM_KEY_UID_STRING = "uid.string";
    private static String ASR_PARAM_KEY_VAD_ENABLE_LONG_PRESS = "vad_enable_long_press.bool";
    private static String ASR_PARAM_KEY_VAD_ENDPOINT_TIMEOUT = "asr_param_key_vad_endpoint_timeout.int";
    private static String BDS_ASR_OFFLINE_ENGINE_GRAMMER_SLOT = "kws_param_key_slot.string";
    private static String BDS_ASR_OFFLINE_ENGINE_TRIGGERED_WAKEUP_WORD = "kws_param_key_triggered_wakeup_word.string";
    private static String COMMON_PARAM_KEY_DEBUG_LOG_LEVEL = "common_param_key_debug_log_level.int";
    private static final boolean DEBUG = true;
    public static final int ERROR_AUDIO = 3;
    public static final int ERROR_CLIENT = 5;
    public static final int ERROR_INSUFFICIENT_PERMISSIONS = 9;
    public static final int ERROR_NETWORK = 2;
    public static final int ERROR_NETWORK_TIMEOUT = 1;
    public static final int ERROR_NO_MATCH = 7;
    public static final int ERROR_RECOGNIZER_BUSY = 8;
    public static final int ERROR_SERVER = 4;
    public static final int ERROR_SPEECH_TIMEOUT = 6;
    private static final int EVoiceRecognitionClientWorkStatusCancel = 7;
    private static final int EVoiceRecognitionClientWorkStatusChunkEnd = 14;
    private static final int EVoiceRecognitionClientWorkStatusChunkNlu = 13;
    private static final int EVoiceRecognitionClientWorkStatusChunkThirdData = 12;
    private static final int EVoiceRecognitionClientWorkStatusChunkTtsData = 19;
    private static final int EVoiceRecognitionClientWorkStatusEnd = 2;
    private static final int EVoiceRecognitionClientWorkStatusError = 8;
    private static final int EVoiceRecognitionClientWorkStatusExit = 18;
    private static final int EVoiceRecognitionClientWorkStatusFinish = 5;
    private static final int EVoiceRecognitionClientWorkStatusFlushData = 4;
    private static final int EVoiceRecognitionClientWorkStatusLOG = 11;
    private static final int EVoiceRecognitionClientWorkStatusLoaded = 9;
    private static final int EVoiceRecognitionClientWorkStatusLongSpeechEnd = 17;
    private static final int EVoiceRecognitionClientWorkStatusMeterLevel = 6;
    private static final int EVoiceRecognitionClientWorkStatusNewRecordData = 3;
    private static final int EVoiceRecognitionClientWorkStatusStart = 1;
    private static final int EVoiceRecognitionClientWorkStatusStartWorkIng = 0;
    private static final int EVoiceRecognitionClientWorkStatusUnLoaded = 10;
    private static String MIC_PARAM_KEY_SOCKET_PORT = "mic_param_key_socket_port.int";
    private static String OFFLINE_PARAM_KEY_APP_SN = "offline_param_key_app_sn.string";
    private static String OFFLINE_PARAM_KEY_LICENSE_FILE_PATH = "offline_param_key_license_filepath.string";
    private static final String TAG = "ASREngine";
    private static String UNIT_PARAM_BOT_SESSION_LIST = "bot_session_list.string";
    private static boolean hasBegin;
    private static boolean hasEnd;
    private static boolean hasPartialResult;
    static final MediaPlayer player = new MediaPlayer();
    private String mApp;
    private Context mContext;
    private EventContext mEventContext;
    private ASRListener mListener;
    private JSONObject mParams;
    private String mPlatform;
    private String mVersion;
    private BDSSDKLoader.BDSSDKInterface m_ASRcore;
    private Future<JSONObject> nlpFeature;
    private OfflineParams offlineParams;
    private StringBuffer unitThirdBufferData;
    private JSONObject usingSimpleNlp;
    private String mSerialNumber = "";
    private String mOutFile = null;
    private int mVolumeFeedbackCount = 0;
    private int mVolumeFreq = 5;
    private String mUserData = null;
    private boolean mFeedBackAudio = false;
    private boolean mEnableChunk = false;
    private boolean mEnableLogFeedBack = true;
    private boolean mEnableLongPress = false;
    private boolean mExceptioned = false;
    private boolean mIsWorking = false;
    private boolean mCalledStop = false;
    private String mLastRecognitionResult = "";
    private int mStreamType = -1;
    private int decodertemp = 0;
    private boolean isOfflineLast = false;
    private boolean enableLongSpeech = false;
    private boolean isUnitFirstPackage = true;
    private ExecutorService nluBuilderThread = Executors.newSingleThreadExecutor();
    private Map<String, JSONObject> mOriginNlp = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String generateErrorResult(int i11, int i12, String str) throws Exception {
        Log.isLoggable(TAG, 3);
        Log.d(TAG, "generateErrorResult errDomain = " + i11 + " errCode = " + i12);
        if (Utility.getWifiOr2gOr3G(this.mContext) == 0 && this.decodertemp == 0) {
            return generateErrorResult(2100, null);
        }
        if (AsrError.getDescFromCode(i12) == null && i11 != 10) {
            if (i11 == 20) {
                i12 = 1 == i12 ? AsrError.ERROR_AUDIO_VAD_INCORRECT : (2 != i12 || hasPartialResult) ? (3 != i12 || hasPartialResult) ? -1 : AsrError.ERROR_AUDIO_VAD_SPEAK_TOO_SHORT : AsrError.ERROR_AUDIO_VAD_NO_SPEECH;
            } else if (i11 == 30) {
                if (i12 == 1) {
                    i12 = 8001;
                } else if (i12 == 2) {
                    i12 = 2100;
                } else if (i12 == 3) {
                    i12 = 5003;
                } else if (i12 == 4) {
                    i12 = 5004;
                }
            } else if (i11 != 31) {
                if (i11 != 32) {
                    if (i11 == 33) {
                        if (i12 == -3001) {
                            i12 = 4001;
                        } else if (i12 == -3002) {
                            i12 = 4002;
                        } else if (i12 == -3003) {
                            i12 = 4003;
                        } else if (i12 == -3004) {
                            i12 = 4004;
                        } else if (i12 == -3005) {
                            i12 = 7001;
                        } else if (i12 == -3006) {
                            i12 = 6001;
                        }
                    } else if (i11 == 34) {
                        if (i12 == 1) {
                            i12 = 10001;
                        } else if (i12 == 2) {
                            i12 = 10002;
                        } else if (i12 == 3) {
                            i12 = 10003;
                        } else if (i12 == 4) {
                            i12 = 10004;
                        } else if (i12 == 5) {
                            i12 = 10005;
                        } else if (i12 == 6) {
                            if (this.decodertemp != 4) {
                                i12 = 10006;
                            }
                        } else if (i12 == 7) {
                            i12 = 10007;
                        } else if (i12 == 8) {
                            i12 = 10008;
                        } else if (i12 == 9) {
                            i12 = 10009;
                        } else if (i12 == 10) {
                            i12 = 10010;
                        } else if (i12 == 11) {
                            i12 = 10011;
                        } else if (i12 == 12 && !hasPartialResult) {
                            i12 = 10012;
                        }
                    }
                }
            }
        }
        return generateErrorResult(i12, str);
    }

    private int getLanguageFlag(String str) {
        if (str == null || str.equals("") || str.equals("cmn-Hans-CN")) {
            return 0;
        }
        if (str.equals("yue-Hans-CN")) {
            return 1;
        }
        if (str.equals("en-GB")) {
            return 2;
        }
        return str.equals("sichuan-Hans-CN") ? 3 : 0;
    }

    private BDSErrorDescription postEvent(BDSErrorDescription bDSErrorDescription, String str) {
        String str2;
        BDSMessage bDSMessage = new BDSMessage();
        bDSMessage.m_messageName = str;
        HashMap<String, BDSParamBase> map = new HashMap<>();
        bDSMessage.m_messageParams = map;
        map.put(ASR_PARAM_KEY_PLATFORM, BDSParamBase.objectParam(this.mPlatform, "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SDK_VERSION, BDSParamBase.objectParam(this.mVersion, "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_APP, BDSParamBase.objectParam(this.mApp, "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_NETWORK_STATUS, BDSParamBase.intParam(Utility.getWifiOr2gOr3G(this.mContext)));
        if ((str.equals(ASR_CMD_START) || str.equals(ASR_CMD_STOP) || str.equals(ASR_CMD_CANCEL)) && (str2 = this.mUserData) != null) {
            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_REALTIME_DATA, BDSParamBase.objectParam(str2, "java.lang.String"));
            this.mUserData = null;
        }
        if (str.equals(ASR_CMD_CONFIG)) {
            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_VAD_ENABLE_LONG_PRESS, BDSParamBase.boolParam(this.mEnableLongPress));
        }
        LogUtil.m16931v(TAG, " cmd:" + str + " msg:" + bDSMessage.toString());
        try {
            int iPostMessage = this.m_ASRcore.postMessage(bDSMessage);
            if (iPostMessage == 0) {
                if (str.equals(ASR_CMD_START)) {
                    this.mIsWorking = true;
                }
                if (str.equals(ASR_CMD_CANCEL)) {
                    this.mIsWorking = false;
                }
                return bDSErrorDescription;
            }
            BDSErrorDescription bDSErrorDescription2 = new BDSErrorDescription();
            bDSErrorDescription2.errorCode = -2;
            bDSErrorDescription2.errorDomain = 1;
            bDSErrorDescription2.errorDescription = "JNI: readyParamsAsrStart Call to Native layer returned error! err( " + iPostMessage + " )";
            return bDSErrorDescription2;
        } catch (Throwable th2) {
            th2.printStackTrace();
            BDSErrorDescription bDSErrorDescription3 = new BDSErrorDescription();
            bDSErrorDescription3.errorCode = -2;
            bDSErrorDescription3.errorDomain = 1;
            bDSErrorDescription3.errorDescription = "JNI: readyParamsAsrStart Call to Native layer returned error! err";
            return bDSErrorDescription3;
        }
    }

    private void updateUserData(String str) {
        if (str != null) {
            try {
                if (!str.equals("")) {
                    this.mUserData = new JSONObject(str).optString("realtime-data");
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.mUserData = null;
                return;
            }
        }
        this.mUserData = null;
    }

    private String adaptiveOfflineResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("origin_result");
            if (!jSONObject.has("raw_text")) {
                return str;
            }
            return new JSONObject(str).put("results_recognition", new JSONArray().put(jSONObject.getString("raw_text"))).toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return str;
        }
    }

    private void asrCallBack(BDSMessage bDSMessage, ASRListener aSRListener) throws Throwable {
        JSONObject jSONObject;
        boolean z11;
        boolean z12;
        if (bDSMessage.m_messageName.equals(SpeechConstant.ASR_CALLBACk_NAME)) {
            LogUtil.m16931v(TAG, "ASRCallBack :" + bDSMessage.toString());
            String strGenerateErrorResult = "";
            switch (((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_STATUS)).iValue) {
                case 0:
                    hasBegin = false;
                    hasPartialResult = false;
                    hasEnd = false;
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_READY, (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_RESULT)).iValue, null, 0, 0);
                    return;
                case 1:
                    this.mSerialNumber = (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_RESULT)).iValue;
                    HashMap map = new HashMap();
                    map.put("sn", this.mSerialNumber);
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_SERIALNUMBER, new JSONObject((Map) map).toString(), null, 0, 0);
                    if (hasBegin) {
                        return;
                    }
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_BEGIN, null, null, 0, 0);
                    hasBegin = true;
                    return;
                case 2:
                    if (!hasEnd) {
                        play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_END, -1)), false);
                        try {
                            String str = (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_RESULT)).iValue;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vad_silent_start", str);
                            aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_END, jSONObject2.toString(), null, 0, 0);
                            hasEnd = true;
                            hasBegin = true;
                            return;
                        } catch (JSONException e11) {
                            e = e11;
                            break;
                        }
                    } else {
                        return;
                    }
                case 3:
                    byte[] bArr = bDSMessage.m_messageData;
                    if (this.mFeedBackAudio && bArr != null) {
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_AUDIO, null, bArr, 0, bArr.length);
                    }
                    saveOutFile(bArr);
                    return;
                case 4:
                    hasPartialResult = true;
                    if (!hasBegin) {
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_BEGIN, null, null, 0, 0);
                        hasBegin = true;
                    }
                    String str2 = (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_RESULT)).iValue;
                    this.mLastRecognitionResult = str2;
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, generateChunkPartialResult(adaptiveOfflineResult(str2)), null, 0, 0);
                    return;
                case 5:
                    if (!hasEnd) {
                        play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_END, -1)), false);
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_END, null, null, 0, 0);
                        hasEnd = true;
                    }
                    play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_SUCCESS, -1)), false);
                    this.mLastRecognitionResult = "";
                    String strAdaptiveOfflineResult = adaptiveOfflineResult((String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_RESULT)).iValue);
                    try {
                        if (new JSONObject(strAdaptiveOfflineResult).optJSONArray("results_recognition").length() != 0) {
                            String strGenerateChunkFinalResult = generateChunkFinalResult(strAdaptiveOfflineResult);
                            if (this.mEnableChunk) {
                                aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, strGenerateChunkFinalResult, null, 0, 0, true);
                                if (this.isOfflineLast) {
                                    HashMap map2 = new HashMap();
                                    map2.put("error", 0);
                                    map2.put(SocialConstants.PARAM_APP_DESC, "Speech Recognize success.");
                                    HashMap map3 = new HashMap();
                                    map3.put("err_no", 0);
                                    map3.put("error", "Speech Recognize success.");
                                    map2.put("origin_result", new JSONObject((Map) map3));
                                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, new JSONObject((Map) map2).toString(), null, 0, 0);
                                    z11 = false;
                                    this.mIsWorking = false;
                                    this.isOfflineLast = false;
                                } else {
                                    if (this.enableLongSpeech) {
                                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateEndResult(strGenerateChunkFinalResult.replaceAll("^.*\"sn\": ?\"(.+)\".*$", "$1")), null, 0, 0);
                                    }
                                    z11 = false;
                                }
                            } else {
                                try {
                                    jSONObject = new JSONObject(strGenerateChunkFinalResult);
                                    jSONObject.put(SocialConstants.PARAM_APP_DESC, "success");
                                    jSONObject.put("error", 0);
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                    jSONObject = new JSONObject();
                                }
                                aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, jSONObject.toString(), null, 0, 0, true);
                                z11 = false;
                                this.mIsWorking = false;
                            }
                            hasPartialResult = z11;
                            return;
                        }
                    } catch (JSONException unused) {
                    }
                    play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_ERROR, -1)), false);
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("sn", this.mSerialNumber);
                        jSONObject4.put("error", 7);
                        jSONObject3.put(SocialConstants.PARAM_APP_DESC, "Speech Quality Problem");
                        jSONObject3.put("origin_result", jSONObject4);
                        jSONObject3.put("error", 7);
                        jSONObject3.put(SocialConstants.PARAM_APP_DESC, "Speech Quality Problem");
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, jSONObject3.toString(), null, 0, 0, true);
                        this.mIsWorking = false;
                        return;
                    } catch (Exception e13) {
                        e = e13;
                        break;
                    }
                case 6:
                    int i11 = this.mVolumeFeedbackCount + 1;
                    this.mVolumeFeedbackCount = i11;
                    if (i11 % this.mVolumeFreq != 0) {
                        return;
                    }
                    int i12 = ((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.strCALLBACK_ASR_LEVEL)).iValue / 100;
                    int iMin = (int) (Math.min(5000.0f, i12) / 50.0f);
                    HashMap map4 = new HashMap();
                    map4.put(com.iflytek.cloud.SpeechConstant.VOLUME, Integer.valueOf(i12));
                    map4.put("volume-percent", Integer.valueOf(iMin));
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_VOLUME, new JSONObject((Map) map4).toString(), null, 0, 0);
                    return;
                case 7:
                    play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_CANCEL, -1)), false);
                    aSRListener.onEvent("asr.cancel", null, null, 0, 0);
                    hasBegin = false;
                    return;
                case 8:
                    play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_ERROR, -1)), false);
                    hasBegin = false;
                    int i13 = ((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ERROR_DOMAIN)).iValue;
                    String str3 = (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ERROR_DESC)).iValue;
                    int i14 = ((BDSParamBase.BDSIntParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ERROR_CODE)).iValue;
                    Log.isLoggable(TAG, 3);
                    Log.e(TAG, "EVoiceRecognitionClientWorkStatusError errorDomain : " + i13 + " errorCode : " + i14 + " desc : " + str3 + " mLastRecognitionResult: " + this.mLastRecognitionResult);
                    if (this.mLastRecognitionResult.isEmpty() || i13 != 20 || i14 == 1 || !hasPartialResult) {
                        try {
                            strGenerateErrorResult = generateErrorResult(i13, i14, str3);
                        } catch (Exception unused2) {
                        }
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, strGenerateErrorResult, null, 0, 0);
                        this.mIsWorking = false;
                        return;
                    }
                    play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_END, -1)), false);
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_END, null, null, 0, 0);
                    if (this.mEnableChunk) {
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, generateChunkFinalResult(this.mLastRecognitionResult), null, 0, 0, true);
                        play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_SUCCESS, -1)), false);
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateEndResult(this.mSerialNumber), null, 0, 0);
                        z12 = false;
                    } else {
                        z12 = false;
                        play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_SUCCESS, -1)), false);
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, this.mLastRecognitionResult, null, 0, 0);
                    }
                    this.mIsWorking = z12;
                    return;
                case 9:
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_LOADED, null, null, 0, 0);
                    return;
                case 10:
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_UNLOADED, null, null, 0, 0);
                    return;
                case 11:
                    if (this.mEnableLogFeedBack) {
                        aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_LOG, (String) ((BDSParamBase.BDSObjectParam) bDSMessage.m_messageParams.get(SpeechConstant.CALLBACK_ASR_RESULT)).iValue, null, 0, 0);
                        return;
                    }
                    return;
                case 12:
                    if (this.mEnableChunk) {
                        String strGenerateThirdResult = generateThirdResult();
                        byte[] bArr2 = bDSMessage.m_messageData;
                        byte[] bArr3 = new byte[8];
                        for (int i15 = 0; i15 < 8; i15++) {
                            bArr3[i15] = bArr2[i15 + 4];
                        }
                        if (!checkThirdDataUnit(new String(bArr3))) {
                            if (bArr2 != null) {
                                aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, strGenerateThirdResult, bArr2, 0, bArr2.length);
                                return;
                            }
                            return;
                        } else {
                            LogUtil.m16921d(TAG, "unit data");
                            String unitString = getUnitString(bArr2, strGenerateThirdResult);
                            if (bArr2.length <= 12) {
                                aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_UNIT_FINISH, unitString, bArr2, 0, bArr2.length);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                case 13:
                    if (this.mEnableChunk) {
                        String strGenerateNluResult = generateNluResult();
                        byte[] bArr4 = bDSMessage.m_messageData;
                        if (bArr4 != null) {
                            aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, strGenerateNluResult, bArr4, 0, bArr4.length);
                            return;
                        }
                        return;
                    }
                    return;
                case 14:
                    if (this.enableLongSpeech) {
                        return;
                    }
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateEndResult(this.mSerialNumber), null, 0, 0);
                    this.mIsWorking = false;
                    play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_SUCCESS, -1)), false);
                    return;
                case 15:
                case 16:
                default:
                    return;
                case 17:
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH, null, null, 0, 0);
                    this.mIsWorking = false;
                    return;
                case 18:
                    aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, null, null, 0, 0);
                    return;
                case 19:
                    if (this.mEnableChunk) {
                        String strGenerateTtsResult = generateTtsResult();
                        byte[] bArr5 = bDSMessage.m_messageData;
                        if (bArr5 != null) {
                            aSRListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL, strGenerateTtsResult, bArr5, 0, bArr5.length);
                            return;
                        }
                        return;
                    }
                    return;
            }
            e.printStackTrace();
        }
    }

    private boolean checkThirdDataUnit(String str) {
        if (!str.contains("unit")) {
            return false;
        }
        LogUtil.m16921d(TAG, "unit data");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void clearOutFile() throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th2;
        IOException e11;
        String str = this.mOutFile;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(this.mOutFile);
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

    private void fillNlpResult(String str, JSONObject jSONObject) throws Exception {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        String str2;
        String str3;
        Future<JSONObject> future = this.nlpFeature;
        if (future != null) {
            this.usingSimpleNlp = future.get();
            this.nlpFeature = null;
        }
        if (this.usingSimpleNlp == null) {
            return;
        }
        char c11 = 0;
        if (jSONObject.optInt("error", 0) != 0 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("results_recognition")) == null || jSONArrayOptJSONArray.length() == 0) {
            return;
        }
        String strOptString = jSONArrayOptJSONArray.optString(0);
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(str) && strOptString.length() > str.length()) {
            strOptString = strOptString.substring(str.length());
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = this.usingSimpleNlp.getJSONObject("rules");
        Iterator itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String str4 = (String) itKeys.next();
            JSONArray jSONArray2 = jSONObject2.getJSONArray(str4);
            int i11 = 0;
            while (i11 < jSONArray2.length()) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                String string = jSONObject3.getString("pattern");
                JSONArray jSONArray3 = jSONObject3.getJSONArray("groups");
                Matcher matcher = Pattern.compile(string).matcher(strOptString);
                while (matcher.find()) {
                    JSONObject jSONObject4 = new JSONObject();
                    String[] strArrSplit = str4.split("\\.");
                    if (strArrSplit.length >= 2) {
                        str3 = strArrSplit[c11];
                        str2 = strArrSplit[1];
                    } else {
                        str2 = str4;
                        str3 = str2;
                    }
                    jSONObject4.put("domain", str3);
                    jSONObject4.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, str2);
                    jSONObject4.put("parser", "bsg");
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject4.put("object", jSONObject5);
                    int iGroupCount = matcher.groupCount();
                    int i12 = 0;
                    while (i12 < iGroupCount) {
                        String string2 = jSONArray3.getString(i12);
                        i12++;
                        jSONObject5.put(string2, matcher.group(i12));
                        jSONObject2 = jSONObject2;
                    }
                    jSONArray.put(jSONObject4);
                    c11 = 0;
                }
                i11++;
                c11 = 0;
            }
        }
        String str5 = (String) this.mEventContext.searchItemFromJson(new JSONObject(jSONObject.optString("origin_result")), "json_res");
        if (!TextUtils.isEmpty(str5) && (jSONArrayOptJSONArray2 = new JSONObject(str5).optJSONArray("results")) != null) {
            for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                jSONArray.put(jSONArrayOptJSONArray2.getJSONObject(i13));
            }
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("raw_text", strOptString);
        jSONObject6.put("results", jSONArray);
        jSONObject.put("results_nlu", jSONObject6);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:6:0x001c, B:8:0x0028, B:10:0x002e, B:12:0x0038, B:13:0x0040, B:22:0x0062, B:24:0x0069, B:26:0x0073, B:27:0x007a, B:35:0x00aa, B:37:0x00ae, B:39:0x00bb, B:41:0x00ca, B:47:0x00e5, B:49:0x011b, B:50:0x0121, B:28:0x007d, B:30:0x0083, B:32:0x008d, B:34:0x00a1, B:16:0x0048, B:18:0x004e, B:20:0x0058), top: B:54:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:6:0x001c, B:8:0x0028, B:10:0x002e, B:12:0x0038, B:13:0x0040, B:22:0x0062, B:24:0x0069, B:26:0x0073, B:27:0x007a, B:35:0x00aa, B:37:0x00ae, B:39:0x00bb, B:41:0x00ca, B:47:0x00e5, B:49:0x011b, B:50:0x0121, B:28:0x007d, B:30:0x0083, B:32:0x008d, B:34:0x00a1, B:16:0x0048, B:18:0x004e, B:20:0x0058), top: B:54:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:6:0x001c, B:8:0x0028, B:10:0x002e, B:12:0x0038, B:13:0x0040, B:22:0x0062, B:24:0x0069, B:26:0x0073, B:27:0x007a, B:35:0x00aa, B:37:0x00ae, B:39:0x00bb, B:41:0x00ca, B:47:0x00e5, B:49:0x011b, B:50:0x0121, B:28:0x007d, B:30:0x0083, B:32:0x008d, B:34:0x00a1, B:16:0x0048, B:18:0x004e, B:20:0x0058), top: B:54:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String generateChunkFinalResult(String str) {
        String nlpResult;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("origin_result");
            if (jSONObjectOptJSONObject == null) {
                nlpResult = "";
                strOptString = nlpResult;
            } else if (jSONObjectOptJSONObject.optJSONObject("result") == null) {
                strOptString = "";
                if (jSONObjectOptJSONObject.has("raw_text")) {
                    strOptString = jSONObjectOptJSONObject.optString("raw_text");
                    if (isIllegalResult(strOptString)) {
                        strOptString = strOptString.replace("1。00。", "");
                    }
                } else {
                    if (jSONObjectOptJSONObject.optJSONObject("result") != null && jSONObjectOptJSONObject.optJSONObject("result").optString("raw_text") != null && "KWS".equals(jSONObjectOptJSONObject.optJSONObject("result").optString("sn"))) {
                        strOptString = jSONObjectOptJSONObject.optJSONObject("result").optString("raw_text");
                    }
                    JSONObject jSONObject = this.mParams;
                    nlpResult = (jSONObject == null && ("enable".equals(jSONObject.optString("nlu")) || "enable-all".equals(this.mParams.optString("nlu")))) ? getNlpResult(this.mParams.optString("keyword"), new JSONObject(str)) : "";
                }
                this.isOfflineLast = true;
                JSONObject jSONObject2 = this.mParams;
                if (jSONObject2 == null) {
                }
            } else {
                if (jSONObjectOptJSONObject.optJSONObject("result").optJSONArray("word") != null) {
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONObject("result").optJSONArray("word");
                } else {
                    if (jSONObjectOptJSONObject.optJSONObject("content") != null && jSONObjectOptJSONObject.optJSONObject("content").optJSONArray(MapController.ITEM_LAYER_TAG) != null) {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONObject("content").optJSONArray(MapController.ITEM_LAYER_TAG);
                    }
                    strOptString = "";
                    if (jSONObjectOptJSONObject.has("raw_text")) {
                    }
                    this.isOfflineLast = true;
                    JSONObject jSONObject22 = this.mParams;
                    if (jSONObject22 == null) {
                    }
                }
                strOptString = jSONArrayOptJSONArray.optString(0);
                if (jSONObjectOptJSONObject.has("raw_text")) {
                }
                this.isOfflineLast = true;
                JSONObject jSONObject222 = this.mParams;
                if (jSONObject222 == null) {
                }
            }
            if (strOptString == null) {
                strOptString = "";
            }
            HashMap map = new HashMap();
            map.put(com.iflytek.cloud.SpeechConstant.RESULT_TYPE, "final_result");
            map.put("best_result", strOptString);
            map.put("origin_result", jSONObjectOptJSONObject);
            map.put("error", 0);
            map.put("results_recognition", new JSONArray().put(strOptString));
            if (!TextUtils.isEmpty(nlpResult)) {
                map.put("results_nlu", nlpResult);
            }
            return new JSONObject((Map) map).toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:6:0x0019, B:8:0x0025, B:10:0x002b, B:12:0x0035, B:13:0x003d, B:22:0x005f, B:24:0x0065, B:26:0x006f, B:35:0x00a5, B:37:0x00a9, B:39:0x00b9, B:44:0x00d1, B:46:0x0107, B:47:0x010d, B:27:0x0077, B:29:0x007d, B:31:0x0087, B:33:0x009b, B:16:0x0045, B:18:0x004b, B:20:0x0055), top: B:51:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:6:0x0019, B:8:0x0025, B:10:0x002b, B:12:0x0035, B:13:0x003d, B:22:0x005f, B:24:0x0065, B:26:0x006f, B:35:0x00a5, B:37:0x00a9, B:39:0x00b9, B:44:0x00d1, B:46:0x0107, B:47:0x010d, B:27:0x0077, B:29:0x007d, B:31:0x0087, B:33:0x009b, B:16:0x0045, B:18:0x004b, B:20:0x0055), top: B:51:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String generateChunkPartialResult(String str) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("origin_result");
            if (jSONObjectOptJSONObject == null) {
                strOptString = "";
            } else if (jSONObjectOptJSONObject.optJSONObject("result") == null) {
                strOptString = "";
                if (jSONObjectOptJSONObject.has("raw_text")) {
                    strOptString = jSONObjectOptJSONObject.optString("raw_text");
                    if (isIllegalResult(strOptString)) {
                        strOptString = strOptString.replace("1。00。", "");
                    }
                } else if (jSONObjectOptJSONObject.optJSONObject("result") != null && jSONObjectOptJSONObject.optJSONObject("result").optString("raw_text") != null && "KWS".equals(jSONObjectOptJSONObject.optJSONObject("result").optString("sn"))) {
                    strOptString = jSONObjectOptJSONObject.optJSONObject("result").optString("raw_text");
                }
            } else {
                if (jSONObjectOptJSONObject.optJSONObject("result").optJSONArray("word") != null) {
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONObject("result").optJSONArray("word");
                } else {
                    if (jSONObjectOptJSONObject.optJSONObject("content") != null && jSONObjectOptJSONObject.optJSONObject("content").optJSONArray(MapController.ITEM_LAYER_TAG) != null) {
                        jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONObject("content").optJSONArray(MapController.ITEM_LAYER_TAG);
                    }
                    strOptString = "";
                    if (jSONObjectOptJSONObject.has("raw_text")) {
                    }
                }
                strOptString = jSONArrayOptJSONArray.optString(0);
                if (jSONObjectOptJSONObject.has("raw_text")) {
                }
            }
            JSONObject jSONObject = this.mParams;
            String nlpResult = (jSONObject == null || !"enable-all".equals(jSONObject.optString("nlu"))) ? "" : getNlpResult(this.mParams.optString("keyword"), new JSONObject(str));
            if (strOptString == null) {
                strOptString = "";
            }
            HashMap map = new HashMap();
            map.put(com.iflytek.cloud.SpeechConstant.RESULT_TYPE, "partial_result");
            map.put("best_result", strOptString);
            map.put("origin_result", jSONObjectOptJSONObject);
            map.put("error", 0);
            map.put("results_recognition", new JSONArray().put(strOptString));
            if (!TextUtils.isEmpty(nlpResult)) {
                map.put("results_nlu", nlpResult);
            }
            return new JSONObject((Map) map).toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    private String generateEndResult(String str) {
        HashMap map = new HashMap();
        map.put("error", 0);
        map.put(SocialConstants.PARAM_APP_DESC, "Speech Recognize success.");
        HashMap map2 = new HashMap();
        map2.put("sn", str);
        map2.put("err_no", 0);
        map2.put("error", "Speech Recognize success.");
        map.put("origin_result", new JSONObject((Map) map2));
        return new JSONObject((Map) map).toString();
    }

    private String generateErrorResult(int i11, String str) throws Exception {
        String descFromCode;
        String descFromCode2 = "";
        if (str != null && str.contains("[") && str.contains("]")) {
            try {
                String strSubstring = str.substring(str.indexOf("["), str.length());
                try {
                    if (AsrError.getDescFromCode(i11) != null && !AsrError.getDescFromCode(i11).contains("null")) {
                        descFromCode2 = AsrError.getDescFromCode(i11);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                descFromCode = descFromCode2 + strSubstring;
            } catch (Exception e12) {
                e12.printStackTrace();
                descFromCode = descFromCode2;
            }
        } else {
            descFromCode = AsrError.getDescFromCode(i11);
        }
        int i12 = i11 / 1000;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sn", this.mSerialNumber);
        jSONObject2.put("error", i12);
        jSONObject2.put(SocialConstants.PARAM_APP_DESC, descFromCode);
        jSONObject2.put("sub_error", i11);
        jSONObject.put("origin_result", jSONObject2);
        jSONObject.put("error", i12);
        jSONObject.put(SocialConstants.PARAM_APP_DESC, descFromCode);
        jSONObject.put("sub_error", i11);
        return jSONObject.toString();
    }

    private String generateNluResult() {
        HashMap map = new HashMap();
        map.put(com.iflytek.cloud.SpeechConstant.RESULT_TYPE, "nlu_result");
        map.put("best_result", "");
        map.put("origin_result", "");
        return new JSONObject((Map) map).toString();
    }

    private String generateThirdResult() {
        HashMap map = new HashMap();
        map.put(com.iflytek.cloud.SpeechConstant.RESULT_TYPE, "third_result");
        map.put("best_result", "");
        map.put("origin_result", "");
        return new JSONObject((Map) map).toString();
    }

    private String generateTtsResult() {
        HashMap map = new HashMap();
        map.put(com.iflytek.cloud.SpeechConstant.RESULT_TYPE, "tts_result");
        map.put("best_result", "");
        map.put("origin_result", "");
        return new JSONObject((Map) map).toString();
    }

    private String getDefaultLicenseFilePath() {
        String str = this.mContext.getFilesDir().getAbsolutePath() + "/";
        String str2 = File.separator;
        if (str.endsWith(str2)) {
            return str + "asr_license";
        }
        return str + str2 + "asr_license";
    }

    private String getNlpResult(String str, JSONObject jSONObject) throws Exception {
        JSONArray jSONArrayOptJSONArray;
        String str2;
        String str3;
        Future<JSONObject> future = this.nlpFeature;
        if (future != null) {
            this.usingSimpleNlp = future.get();
            this.nlpFeature = null;
        }
        if (this.usingSimpleNlp == null) {
            return null;
        }
        char c11 = 0;
        if (jSONObject.optInt("error", 0) != 0 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("results_recognition")) == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        String strOptString = jSONArrayOptJSONArray.optString(0);
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(str) && strOptString.length() > str.length()) {
            strOptString = strOptString.substring(str.length());
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = this.usingSimpleNlp.getJSONObject("rules");
        Iterator itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String str4 = (String) itKeys.next();
            JSONArray jSONArray2 = jSONObject2.getJSONArray(str4);
            int i11 = 0;
            while (i11 < jSONArray2.length()) {
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                String string = jSONObject3.getString("pattern");
                JSONArray jSONArray3 = jSONObject3.getJSONArray("groups");
                Matcher matcher = Pattern.compile(string).matcher(strOptString);
                while (matcher.find()) {
                    JSONObject jSONObject4 = new JSONObject();
                    String[] strArrSplit = str4.split("\\.");
                    if (strArrSplit.length >= 2) {
                        str3 = strArrSplit[c11];
                        str2 = strArrSplit[1];
                    } else {
                        str2 = str4;
                        str3 = str2;
                    }
                    jSONObject4.put("domain", str3);
                    jSONObject4.put(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, str2);
                    jSONObject4.put("parser", "bsg");
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject4.put("object", jSONObject5);
                    int iGroupCount = matcher.groupCount();
                    int i12 = 0;
                    while (i12 < iGroupCount) {
                        String string2 = jSONArray3.getString(i12);
                        i12++;
                        jSONObject5.put(string2, matcher.group(i12));
                        jSONObject2 = jSONObject2;
                    }
                    jSONArray.put(jSONObject4);
                    c11 = 0;
                }
                i11++;
                c11 = 0;
            }
        }
        String str5 = (String) this.mEventContext.searchItemFromJson(new JSONObject(jSONObject.optString("origin_result")), "json_res");
        if (!TextUtils.isEmpty(str5)) {
            JSONArray jSONArray4 = (JSONArray) this.mEventContext.searchItemFromJson(new JSONObject(str5), "results");
            if (jSONArray4 != null) {
                for (int i13 = 0; i13 < jSONArray4.length(); i13++) {
                    jSONArray.put(jSONArray4.getJSONObject(i13));
                }
            }
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("raw_text", strOptString);
        jSONObject6.put("results", jSONArray);
        return jSONObject6.toString();
    }

    private int getSampleRateFlag(int i11) {
        if (i11 == 8000) {
            return 1;
        }
        return i11 == 16000 ? 2 : 0;
    }

    private String getUnitString(byte[] bArr, String str) {
        if (!this.isUnitFirstPackage) {
            str = new String(bArr);
            if (str.length() > 0) {
                str = str.substring(12, str.length());
            }
            this.unitThirdBufferData.append(str);
        }
        if (this.isUnitFirstPackage && bArr.length > 12) {
            this.isUnitFirstPackage = false;
            String str2 = new String(bArr);
            str = str2.substring(12, str2.length());
            this.unitThirdBufferData = new StringBuffer(str);
        }
        if (bArr.length > 12) {
            return str;
        }
        this.isUnitFirstPackage = true;
        return this.unitThirdBufferData.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(56:0|2|(6:4|(1:6)(1:7)|8|(1:10)(1:11)|12|(1:15))|16|(1:22)(1:21)|23|(4:25|(1:27)(1:28)|29|(1:31))|32|(1:35)|36|(1:38)|39|(1:41)(2:42|(1:44))|(1:46)|47|(4:(1:49)(2:51|(1:53)(44:54|(2:58|83)(18:59|(10:61|(1:63)(1:64)|65|(1:67)|68|(1:70)|71|(1:73)|74|(1:76))(2:77|(1:79)(2:80|(1:82)))|85|(1:87)|(1:89)|90|(1:92)|93|(1:95)|96|175|97|101|(1:103)|104|(3:106|(5:173|109|181|113|107)|179)|114|(25:120|122|(1:124)|125|(1:127)(1:128)|129|(1:131)(1:132)|133|(1:135)(1:137)|136|138|(1:140)|141|(1:145)|146|(1:148)(1:149)|(1:151)|152|(2:(1:159)(1:157)|158)|160|(1:162)|163|177|164|(2:166|167)(1:170))(26:121|117|122|(0)|125|(0)(0)|129|(0)(0)|133|(0)(0)|136|138|(0)|141|(2:143|145)|146|(0)(0)|(0)|152|(0)|160|(0)|163|177|164|(0)(0)))|84|85|(0)|(0)|90|(0)|93|(0)|96|175|97|101|(0)|104|(0)|114|(1:116)(26:118|120|122|(0)|125|(0)(0)|129|(0)(0)|133|(0)(0)|136|138|(0)|141|(0)|146|(0)(0)|(0)|152|(0)|160|(0)|163|177|164|(0)(0))|117|122|(0)|125|(0)(0)|129|(0)(0)|133|(0)(0)|136|138|(0)|141|(0)|146|(0)(0)|(0)|152|(0)|160|(0)|163|177|164|(0)(0)))|177|164|(0)(0))|50|85|(0)|(0)|90|(0)|93|(0)|96|175|97|101|(0)|104|(0)|114|(0)(0)|117|122|(0)|125|(0)(0)|129|(0)(0)|133|(0)(0)|136|138|(0)|141|(0)|146|(0)(0)|(0)|152|(0)|160|(0)|163|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x053b, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x053a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0600 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0818  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0864  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x08f2 A[Catch: all -> 0x0917, TRY_LEAVE, TryCatch #2 {all -> 0x0917, blocks: (B:164:0x08ea, B:166:0x08f2), top: B:177:0x08ea }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0919 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BDSErrorDescription initConfig(BDSErrorDescription bDSErrorDescription, JSONObject jSONObject) throws Exception {
        String str;
        String str2;
        String str3;
        HashMap<String, BDSParamBase> map;
        String str4;
        BDSParamBase bDSParamBaseIntParam;
        float f11;
        int iOptInt;
        String strOptString;
        String strOptString2;
        JSONArray jSONArrayOptJSONArray;
        Vector vector;
        Vector vector2;
        int iOptInt2;
        boolean zOptBoolean;
        String strOptString3;
        boolean zOptBoolean2;
        int iPostMessage;
        HashMap<String, BDSParamBase> map2;
        String str5;
        BDSParamBase bDSParamBaseIntParam2;
        BDSMessage bDSMessage = new BDSMessage();
        bDSMessage.m_messageName = ASR_CMD_CONFIG;
        bDSMessage.m_messageParams = new HashMap<>();
        ApplicationInfo applicationInfo = this.mContext.getPackageManager().getApplicationInfo(this.mContext.getPackageName(), 128);
        String strOptString4 = jSONObject.optString("decoder-server.pdt", jSONObject.optString("pid"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PRODUCT_ID, BDSParamBase.objectParam(strOptString4, "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_LM_ID, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.LMID, 0)));
        bDSMessage.m_messageParams.put(UNIT_PARAM_BOT_SESSION_LIST, BDSParamBase.objectParam(jSONObject.optString(UNIT_PARAM_BOT_SESSION_LIST, jSONObject.optString(SpeechConstant.BOT_SESSION_LIST)), "java.lang.String"));
        String strOptString5 = jSONObject.optString("decoder-server.agent.url", jSONObject.optString("agent.url", ""));
        if (TextUtils.isEmpty(strOptString4)) {
            Bundle bundle = applicationInfo.metaData;
            String string = bundle == null ? null : bundle.getString("com.baidu.speech.API_KEY");
            Bundle bundle2 = applicationInfo.metaData;
            String string2 = bundle2 == null ? "" : bundle2.getString("com.baidu.speech.SECRET_KEY");
            String strOptString6 = jSONObject.optString("key", jSONObject.optString("apikey", string));
            String strOptString7 = jSONObject.optString("secret", string2);
            if (strOptString6 != null && strOptString7 != null) {
                Vector vector3 = new Vector();
                vector3.add(strOptString6);
                vector3.add(strOptString7);
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_API_SECRET_KEYS, BDSParamBase.objectParam(vector3, "java.util.Vector;"));
            }
        }
        String strOptString8 = jSONObject.optString("decoder-server.fix-app", "");
        String strOptString9 = jSONObject.optString(SpeechConstant.APP_NAME, Policy.app(this.mContext));
        StringBuilder sb2 = new StringBuilder();
        sb2.append((strOptString8 == null || "".equals(strOptString8)) ? "" : strOptString8 + "/");
        sb2.append(strOptString9);
        String string3 = sb2.toString();
        this.mApp = string3;
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_APP, BDSParamBase.objectParam(string3, "java.lang.String"));
        if (!jSONObject.has("key")) {
            String str6 = applicationInfo.metaData == null ? null : applicationInfo.metaData.getString("com.baidu.speech.API_KEY") + "";
            if (!TextUtils.isEmpty(str6)) {
                jSONObject.put("key", str6);
            }
        }
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_KEY, BDSParamBase.objectParam(jSONObject.optString("decoder-server.key", jSONObject.optString("key", "")), "java.lang.String"));
        String strOptString10 = jSONObject.optString("appid", applicationInfo.metaData != null ? applicationInfo.metaData.getInt("com.baidu.speech.APP_ID") + "" : null);
        if (strOptString10 != null) {
            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_OFFLINE_APP_CODE, BDSParamBase.objectParam(strOptString10, "java.lang.String"));
        }
        int iOptInt3 = jSONObject.optInt(SpeechConstant.LOG_LEVEL, -1);
        if (Log.isLoggable(LogUtil.LOGTAG, 3)) {
            iOptInt3 = 5;
        } else if (Log.isLoggable(LogUtil.LOGTAG, 2)) {
            iOptInt3 = 6;
        }
        if (iOptInt3 != -1) {
            bDSMessage.m_messageParams.put(COMMON_PARAM_KEY_DEBUG_LOG_LEVEL, BDSParamBase.intParam(iOptInt3));
        }
        int iOptInt4 = jSONObject.optInt("basic.decoder", jSONObject.optInt(SpeechConstant.DECODER, 0));
        this.decodertemp = iOptInt4;
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_STRATEGY, BDSParamBase.intParam(iOptInt4));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SAMPLE_RATE, BDSParamBase.intParam(getSampleRateFlag(jSONObject.optInt("audio.sample", jSONObject.optInt(SpeechConstant.SAMPLE_RATE, 16000)))));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_LANGUAGE, BDSParamBase.intParam(getLanguageFlag(jSONObject.optString("decoder-offline.language", jSONObject.optString("language", "cmn-Hans-CN")))));
        String strOptString11 = jSONObject.optString(SpeechConstant.VAD, jSONObject.optString(SpeechConstant.VAD, SpeechConstant.VAD_DNN));
        Log.isLoggable(TAG, 3);
        Log.e(TAG, "VAD Model=" + strOptString11);
        String str7 = String.format("%s/%s", this.mContext.getApplicationInfo().nativeLibraryDir, "libbd_easr_s1_merge_normal_20151216.dat.so");
        String strOptString12 = jSONObject.optString(SpeechConstant.ASR_VAD_RES_FILE_PATH, jSONObject.optString("res-file", str7));
        try {
            if (strOptString11.equals(SpeechConstant.VAD_TOUCH)) {
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LOCAL_VAD, BDSParamBase.boolParam(false));
                str = str7;
                str2 = "res-file";
            } else if (strOptString11.equals("input")) {
                str = str7;
                str2 = "res-file";
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LOCAL_VAD, BDSParamBase.boolParam(true));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_MODEL_VAD, BDSParamBase.intParam(0));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_MODEL_VAD_DAT_FILE, BDSParamBase.objectParam(loadSourceFromUri(strOptString12), "java.lang.String"));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_VAD_ENDPOINT_TIMEOUT, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, jSONObject.optInt("vad.end-frame", DefaultRetryPolicy.DEFAULT_TIMEOUT_MS))));
            } else {
                str = str7;
                str2 = "res-file";
                if (strOptString11.equals(SpeechConstant.VAD_MODEL) || strOptString11.equals("model_vad")) {
                    str3 = "java.util.Vector;";
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LOCAL_VAD, BDSParamBase.boolParam(true));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_MODEL_VAD, BDSParamBase.intParam(1));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_MODEL_VAD_DAT_FILE, BDSParamBase.objectParam(loadSourceFromUri(strOptString12), "java.lang.String"));
                    int iOptInt5 = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, jSONObject.optInt("vad.end-frame", 0));
                    map = bDSMessage.m_messageParams;
                    str4 = ASR_PARAM_KEY_VAD_ENDPOINT_TIMEOUT;
                    bDSParamBaseIntParam = BDSParamBase.intParam(iOptInt5);
                } else {
                    if (strOptString11.equals(SpeechConstant.VAD_DNN)) {
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LOCAL_VAD, BDSParamBase.boolParam(true));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_MODEL_VAD, BDSParamBase.intParam(2));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_MODEL_VAD_DAT_FILE, BDSParamBase.objectParam(this.mContext.getApplicationInfo().nativeLibraryDir, "java.lang.String"));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_VAD_ENDPOINT_TIMEOUT, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, jSONObject.optInt("vad.end-frame", 0))));
                        str3 = "java.util.Vector;";
                        float fOptDouble = (float) jSONObject.optDouble("vad.speech-threshold", 0.0d);
                        if (fOptDouble > 0.0f) {
                            f11 = 0.0f;
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DNN_SPEECH_THRESHOLD, BDSParamBase.floatParam(fOptDouble));
                        } else {
                            f11 = 0.0f;
                        }
                        int iOptInt6 = jSONObject.optInt("vad.min-speech-duration", 0);
                        if (iOptInt6 > 0) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DNN_MIN_SP_DURATION, BDSParamBase.intParam(iOptInt6));
                        }
                        int iOptInt7 = jSONObject.optInt("vad.head-sil-duration", 0);
                        if (iOptInt7 > 0) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DNN_HEAD_SIL_DURATION, BDSParamBase.intParam(iOptInt7));
                        }
                        int iOptInt8 = jSONObject.optInt("vad.max-wait-duration", 0);
                        if (iOptInt8 > 0) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_MAX_WAIT_DURATION, BDSParamBase.intParam(iOptInt8));
                        }
                        float fOptDouble2 = (float) jSONObject.optDouble("vad.sil-threshold", 0.0d);
                        if (fOptDouble2 > f11) {
                            map = bDSMessage.m_messageParams;
                            str4 = ASR_PARAM_KEY_DNN_SIL_THRESHOLD;
                            bDSParamBaseIntParam = BDSParamBase.floatParam(fOptDouble2);
                        }
                    } else {
                        str3 = "java.util.Vector;";
                        if (strOptString11.equals(C40097a.c.f146144f)) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LOCAL_VAD, BDSParamBase.boolParam(true));
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_MODEL_VAD, BDSParamBase.intParam(0));
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_MODEL_VAD_DAT_FILE, BDSParamBase.objectParam(loadSourceFromUri(strOptString12), "java.lang.String"));
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_VAD_ENDPOINT_TIMEOUT, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, 1000)));
                        } else if (SpeechConstant.VAD_MFE.equals(strOptString11)) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LOCAL_VAD, BDSParamBase.boolParam(true));
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_MODEL_VAD, BDSParamBase.intParam(0));
                        }
                    }
                    jSONObject.has(SpeechConstant.AUDIO_SOURCE);
                    iOptInt = jSONObject.optInt("mic.volume-freq", 5);
                    this.mVolumeFreq = iOptInt;
                    if (iOptInt <= 0) {
                        this.mVolumeFreq = 1;
                    }
                    if (strOptString5 != "") {
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SERVER_AGENT_URL, BDSParamBase.objectParam(strOptString5, "java.lang.String"));
                    }
                    strOptString = jSONObject.optString(SpeechConstant.DEV, "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DEV, BDSParamBase.objectParam(strOptString, "java.lang.String"));
                    }
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_AUDIO_FILE_PATH, BDSParamBase.objectParam(jSONObject.optString("audio.file", jSONObject.optString(SpeechConstant.IN_FILE, "")), "java.lang.String"));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LICENSE_DONE, BDSParamBase.boolParam(jSONObject.optBoolean("device.license", false)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_AUDIO_mills, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.AUDIO_MILLS, ""), "java.lang.String"));
                    bDSMessage.m_messageParams.put(MIC_PARAM_KEY_SOCKET_PORT, BDSParamBase.intParam(jSONObject.optInt("audio.socketport")));
                    if (jSONObject.has("audio.stream-type")) {
                        this.mStreamType = jSONObject.optInt("audio.stream-type");
                        Log.isLoggable(TAG, 3);
                        Log.d(TAG, "audio stream type = " + this.mStreamType);
                    }
                    bDSMessage.m_messageParams.put("mic_accept_audio_volume.bool", BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_VOLUME, true)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_NETWORK_STATUS, BDSParamBase.intParam(Utility.getWifiOr2gOr3G(this.mContext)));
                    String strOptString13 = jSONObject.optString(SpeechConstant.URL, jSONObject.optString("url", "https://vop.baidu.com/v2"));
                    CommonParam.REQUEST_URL = new URL(strOptString13).getHost();
                    CommonParam.AGENT_URL = strOptString5;
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SERVER_URL, BDSParamBase.objectParam(strOptString13, "java.lang.String"));
                    strOptString2 = jSONObject.optString("decoder-server.uid", "");
                    jSONObject.optBoolean("inernational.bool", false);
                    if (TextUtils.isEmpty(strOptString2)) {
                        strOptString2 = Policy.uid(this.mContext);
                    }
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_UID_STRING, BDSParamBase.objectParam(strOptString2, "java.lang.String"));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_GLB, BDSParamBase.objectParam(jSONObject.optString("decoder-server.glb", UUID.randomUUID().toString()), "java.lang.String"));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_STC, BDSParamBase.objectParam(jSONObject.optString("decoder-server.stc"), "java.lang.String"));
                    String strOptString14 = jSONObject.optString("decoder-server.pfm", Policy.pfm(this.mContext));
                    this.mPlatform = strOptString14;
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PLATFORM, BDSParamBase.objectParam(strOptString14, "java.lang.String"));
                    String strOptString15 = jSONObject.optString("decoder-server.ver", Policy.ver(this.mContext));
                    this.mVersion = strOptString15;
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SDK_VERSION, BDSParamBase.objectParam(strOptString15, "java.lang.String"));
                    jSONArrayOptJSONArray = jSONObject.optJSONArray(SpeechConstant.PROP);
                    vector = new Vector();
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            try {
                                vector.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i11)));
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (!strOptString11.equals("input") && vector.size() > 0) {
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROPERTY_LIST, BDSParamBase.objectParam(vector, str3));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DISABLE_PUNCTUATION, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.disable-punctuation", jSONObject.optBoolean(SpeechConstant.DISABLE_PUNCTUATION, false))));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PUNCTUATION_EXT_MODE, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.ASR_PUNCTUATION_MODE, 0)));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_SERVER_VAD, BDSParamBase.boolParam(jSONObject.optBoolean("server-vad", true)));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_CONTACTS, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.contact", jSONObject.optBoolean(SpeechConstant.CONTACT, false))));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_EARLY_RETURN, BDSParamBase.boolParam(jSONObject.optBoolean("enable-early-return", false)));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NUMBERFORMAT, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ASR_ENABLE_NUMBERFORMAT, true)));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CITY_ID, BDSParamBase.intParam(jSONObject.optInt("cid")));
                        iOptInt2 = jSONObject.optInt("decoder-server.tts", jSONObject.optInt("tts", -1));
                        if (iOptInt2 != -1) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_TTS, BDSParamBase.objectParam(iOptInt2 + "", "java.lang.String"));
                        }
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_PARAM, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.PAM, ""), "java.lang.String"));
                        boolean z11 = 1 == jSONObject.optInt(SpeechConstant.DEC_TYPE, jSONObject.optInt("basic.dec-type", 1));
                        this.mEnableChunk = z11;
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_ENABLE, BDSParamBase.boolParam(z11));
                        boolean zEquals = jSONObject.optString("nlu", "disable").equals("enable");
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NLU, BDSParamBase.boolParam(zEquals));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-server.ptc", zEquals ? 305 : 1)));
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_KWS_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-offline.ptc", 0)));
                        this.enableLongSpeech = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, 1000) == 0 ? jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, true) : jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, false);
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LONG_SPEECH, BDSParamBase.boolParam(this.enableLongSpeech));
                        zOptBoolean = jSONObject.optBoolean("long-speech.multi-start-end", false);
                        if (zOptBoolean) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_MULTI_START_AND_END, BDSParamBase.boolParam(zOptBoolean));
                        }
                        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_HTTPDNS, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ENABLE_HTTPDNS, true)));
                        strOptString3 = jSONObject.optString("keyword");
                        if (strOptString3 != null && !strOptString3.equals("")) {
                            bDSMessage.m_messageParams.put(BDS_ASR_OFFLINE_ENGINE_TRIGGERED_WAKEUP_WORD, BDSParamBase.objectParam(strOptString3, "java.lang.String"));
                        }
                        String strOptString16 = jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_GRAMMER_FILE_PATH);
                        String strOptString17 = jSONObject.optString("decoder-offline.asr-base-file-path", jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_DAT_FILE_PATH, jSONObject.optString("kws.res-file", jSONObject.optString(str2, str))));
                        String strOptString18 = jSONObject.optString("decoder-offline.license-file-path", jSONObject.optString("license-file-path", jSONObject.optString("license")));
                        String strOptString19 = jSONObject.optString("decoder-offline.slot-data", jSONObject.optString(SpeechConstant.SLOT_DATA));
                        int i12 = !TextUtils.isEmpty(strOptString16) ? 2 : 0;
                        if (iOptInt4 != 0) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_OFFLINE_ENGINE_TYPE, BDSParamBase.intParam(i12));
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_OFFLINE_ENGINE_GRAMMER_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString16), "java.lang.String"));
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_OFFLINE_ENGINE_DAT_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString17), "java.lang.String"));
                            bDSMessage.m_messageParams.put(OFFLINE_PARAM_KEY_LICENSE_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString18), "java.lang.String"));
                            bDSMessage.m_messageParams.put(BDS_ASR_OFFLINE_ENGINE_GRAMMER_SLOT, BDSParamBase.objectParam(strOptString19, "java.lang.String"));
                        }
                        if (SpeechConstant.PUBLIC_DECODER) {
                            if (strOptString16 == null || strOptString16.equals("")) {
                                map2 = bDSMessage.m_messageParams;
                                str5 = ASR_PARAM_KEY_STRATEGY;
                                bDSParamBaseIntParam2 = BDSParamBase.intParam(iOptInt4);
                            } else {
                                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_STRATEGY, BDSParamBase.intParam(iOptInt4));
                                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_OFFLINE_ENGINE_DAT_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString17), "java.lang.String"));
                                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_OFFLINE_ENGINE_GRAMMER_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString16), "java.lang.String"));
                                bDSMessage.m_messageParams.put(OFFLINE_PARAM_KEY_LICENSE_FILE_PATH, BDSParamBase.objectParam(loadSourceFromUri(strOptString18), "java.lang.String"));
                                map2 = bDSMessage.m_messageParams;
                                str5 = BDS_ASR_OFFLINE_ENGINE_GRAMMER_SLOT;
                                bDSParamBaseIntParam2 = BDSParamBase.objectParam(strOptString19, "java.lang.String");
                            }
                            map2.put(str5, bDSParamBaseIntParam2);
                        }
                        this.mOutFile = jSONObject.optString("audio.outfile", jSONObject.optString(SpeechConstant.OUT_FILE));
                        this.mEnableLogFeedBack = jSONObject.optBoolean("feedback-log", false);
                        zOptBoolean2 = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_DATA, false);
                        this.mFeedBackAudio = zOptBoolean2;
                        if (zOptBoolean2) {
                            bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ACCEPT_AUDIO_DATA, BDSParamBase.boolParam(zOptBoolean2));
                        }
                        iPostMessage = this.m_ASRcore.postMessage(bDSMessage);
                        if (iPostMessage == 0) {
                            return bDSErrorDescription;
                        }
                        BDSErrorDescription bDSErrorDescription2 = new BDSErrorDescription();
                        bDSErrorDescription2.errorCode = -2;
                        bDSErrorDescription2.errorDomain = 1;
                        bDSErrorDescription2.errorDescription = "JNI: initConfig Call to Native layer returned error! err( " + iPostMessage + " )";
                        return bDSErrorDescription2;
                    }
                    vector2 = new Vector();
                    vector2.add(20000);
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROPERTY_LIST, BDSParamBase.objectParam(vector2, str3));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DISABLE_PUNCTUATION, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.disable-punctuation", jSONObject.optBoolean(SpeechConstant.DISABLE_PUNCTUATION, false))));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PUNCTUATION_EXT_MODE, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.ASR_PUNCTUATION_MODE, 0)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_SERVER_VAD, BDSParamBase.boolParam(jSONObject.optBoolean("server-vad", true)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_CONTACTS, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.contact", jSONObject.optBoolean(SpeechConstant.CONTACT, false))));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_EARLY_RETURN, BDSParamBase.boolParam(jSONObject.optBoolean("enable-early-return", false)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NUMBERFORMAT, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ASR_ENABLE_NUMBERFORMAT, true)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CITY_ID, BDSParamBase.intParam(jSONObject.optInt("cid")));
                    iOptInt2 = jSONObject.optInt("decoder-server.tts", jSONObject.optInt("tts", -1));
                    if (iOptInt2 != -1) {
                    }
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_PARAM, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.PAM, ""), "java.lang.String"));
                    if (1 == jSONObject.optInt(SpeechConstant.DEC_TYPE, jSONObject.optInt("basic.dec-type", 1))) {
                    }
                    this.mEnableChunk = z11;
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_ENABLE, BDSParamBase.boolParam(z11));
                    boolean zEquals2 = jSONObject.optString("nlu", "disable").equals("enable");
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NLU, BDSParamBase.boolParam(zEquals2));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-server.ptc", zEquals2 ? 305 : 1)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_KWS_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-offline.ptc", 0)));
                    this.enableLongSpeech = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, 1000) == 0 ? jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, true) : jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, false);
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LONG_SPEECH, BDSParamBase.boolParam(this.enableLongSpeech));
                    zOptBoolean = jSONObject.optBoolean("long-speech.multi-start-end", false);
                    if (zOptBoolean) {
                    }
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_HTTPDNS, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ENABLE_HTTPDNS, true)));
                    strOptString3 = jSONObject.optString("keyword");
                    if (strOptString3 != null) {
                        bDSMessage.m_messageParams.put(BDS_ASR_OFFLINE_ENGINE_TRIGGERED_WAKEUP_WORD, BDSParamBase.objectParam(strOptString3, "java.lang.String"));
                    }
                    String strOptString162 = jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_GRAMMER_FILE_PATH);
                    String strOptString172 = jSONObject.optString("decoder-offline.asr-base-file-path", jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_DAT_FILE_PATH, jSONObject.optString("kws.res-file", jSONObject.optString(str2, str))));
                    String strOptString182 = jSONObject.optString("decoder-offline.license-file-path", jSONObject.optString("license-file-path", jSONObject.optString("license")));
                    String strOptString192 = jSONObject.optString("decoder-offline.slot-data", jSONObject.optString(SpeechConstant.SLOT_DATA));
                    if (!TextUtils.isEmpty(strOptString162)) {
                    }
                    if (iOptInt4 != 0) {
                    }
                    if (SpeechConstant.PUBLIC_DECODER) {
                    }
                    this.mOutFile = jSONObject.optString("audio.outfile", jSONObject.optString(SpeechConstant.OUT_FILE));
                    this.mEnableLogFeedBack = jSONObject.optBoolean("feedback-log", false);
                    zOptBoolean2 = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_DATA, false);
                    this.mFeedBackAudio = zOptBoolean2;
                    if (zOptBoolean2) {
                    }
                    iPostMessage = this.m_ASRcore.postMessage(bDSMessage);
                    if (iPostMessage == 0) {
                    }
                }
                map.put(str4, bDSParamBaseIntParam);
                jSONObject.has(SpeechConstant.AUDIO_SOURCE);
                iOptInt = jSONObject.optInt("mic.volume-freq", 5);
                this.mVolumeFreq = iOptInt;
                if (iOptInt <= 0) {
                }
                if (strOptString5 != "") {
                }
                strOptString = jSONObject.optString(SpeechConstant.DEV, "");
                if (!TextUtils.isEmpty(strOptString)) {
                }
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_AUDIO_FILE_PATH, BDSParamBase.objectParam(jSONObject.optString("audio.file", jSONObject.optString(SpeechConstant.IN_FILE, "")), "java.lang.String"));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LICENSE_DONE, BDSParamBase.boolParam(jSONObject.optBoolean("device.license", false)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_AUDIO_mills, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.AUDIO_MILLS, ""), "java.lang.String"));
                bDSMessage.m_messageParams.put(MIC_PARAM_KEY_SOCKET_PORT, BDSParamBase.intParam(jSONObject.optInt("audio.socketport")));
                if (jSONObject.has("audio.stream-type")) {
                }
                bDSMessage.m_messageParams.put("mic_accept_audio_volume.bool", BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_VOLUME, true)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_NETWORK_STATUS, BDSParamBase.intParam(Utility.getWifiOr2gOr3G(this.mContext)));
                String strOptString132 = jSONObject.optString(SpeechConstant.URL, jSONObject.optString("url", "https://vop.baidu.com/v2"));
                CommonParam.REQUEST_URL = new URL(strOptString132).getHost();
                CommonParam.AGENT_URL = strOptString5;
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SERVER_URL, BDSParamBase.objectParam(strOptString132, "java.lang.String"));
                strOptString2 = jSONObject.optString("decoder-server.uid", "");
                jSONObject.optBoolean("inernational.bool", false);
                if (TextUtils.isEmpty(strOptString2)) {
                }
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_UID_STRING, BDSParamBase.objectParam(strOptString2, "java.lang.String"));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_GLB, BDSParamBase.objectParam(jSONObject.optString("decoder-server.glb", UUID.randomUUID().toString()), "java.lang.String"));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_STC, BDSParamBase.objectParam(jSONObject.optString("decoder-server.stc"), "java.lang.String"));
                String strOptString142 = jSONObject.optString("decoder-server.pfm", Policy.pfm(this.mContext));
                this.mPlatform = strOptString142;
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PLATFORM, BDSParamBase.objectParam(strOptString142, "java.lang.String"));
                String strOptString152 = jSONObject.optString("decoder-server.ver", Policy.ver(this.mContext));
                this.mVersion = strOptString152;
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SDK_VERSION, BDSParamBase.objectParam(strOptString152, "java.lang.String"));
                jSONArrayOptJSONArray = jSONObject.optJSONArray(SpeechConstant.PROP);
                vector = new Vector();
                if (jSONArrayOptJSONArray != null) {
                }
                if (strOptString11.equals("input")) {
                    vector2 = new Vector();
                } else {
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROPERTY_LIST, BDSParamBase.objectParam(vector, str3));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DISABLE_PUNCTUATION, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.disable-punctuation", jSONObject.optBoolean(SpeechConstant.DISABLE_PUNCTUATION, false))));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PUNCTUATION_EXT_MODE, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.ASR_PUNCTUATION_MODE, 0)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_SERVER_VAD, BDSParamBase.boolParam(jSONObject.optBoolean("server-vad", true)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_CONTACTS, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.contact", jSONObject.optBoolean(SpeechConstant.CONTACT, false))));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_EARLY_RETURN, BDSParamBase.boolParam(jSONObject.optBoolean("enable-early-return", false)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NUMBERFORMAT, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ASR_ENABLE_NUMBERFORMAT, true)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CITY_ID, BDSParamBase.intParam(jSONObject.optInt("cid")));
                    iOptInt2 = jSONObject.optInt("decoder-server.tts", jSONObject.optInt("tts", -1));
                    if (iOptInt2 != -1) {
                    }
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_PARAM, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.PAM, ""), "java.lang.String"));
                    if (1 == jSONObject.optInt(SpeechConstant.DEC_TYPE, jSONObject.optInt("basic.dec-type", 1))) {
                    }
                    this.mEnableChunk = z11;
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_ENABLE, BDSParamBase.boolParam(z11));
                    boolean zEquals22 = jSONObject.optString("nlu", "disable").equals("enable");
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NLU, BDSParamBase.boolParam(zEquals22));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-server.ptc", zEquals22 ? 305 : 1)));
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_KWS_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-offline.ptc", 0)));
                    this.enableLongSpeech = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, 1000) == 0 ? jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, true) : jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, false);
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LONG_SPEECH, BDSParamBase.boolParam(this.enableLongSpeech));
                    zOptBoolean = jSONObject.optBoolean("long-speech.multi-start-end", false);
                    if (zOptBoolean) {
                    }
                    bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_HTTPDNS, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ENABLE_HTTPDNS, true)));
                    strOptString3 = jSONObject.optString("keyword");
                    if (strOptString3 != null) {
                    }
                    String strOptString1622 = jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_GRAMMER_FILE_PATH);
                    String strOptString1722 = jSONObject.optString("decoder-offline.asr-base-file-path", jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_DAT_FILE_PATH, jSONObject.optString("kws.res-file", jSONObject.optString(str2, str))));
                    String strOptString1822 = jSONObject.optString("decoder-offline.license-file-path", jSONObject.optString("license-file-path", jSONObject.optString("license")));
                    String strOptString1922 = jSONObject.optString("decoder-offline.slot-data", jSONObject.optString(SpeechConstant.SLOT_DATA));
                    if (!TextUtils.isEmpty(strOptString1622)) {
                    }
                    if (iOptInt4 != 0) {
                    }
                    if (SpeechConstant.PUBLIC_DECODER) {
                    }
                    this.mOutFile = jSONObject.optString("audio.outfile", jSONObject.optString(SpeechConstant.OUT_FILE));
                    this.mEnableLogFeedBack = jSONObject.optBoolean("feedback-log", false);
                    zOptBoolean2 = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_DATA, false);
                    this.mFeedBackAudio = zOptBoolean2;
                    if (zOptBoolean2) {
                    }
                    iPostMessage = this.m_ASRcore.postMessage(bDSMessage);
                    if (iPostMessage == 0) {
                    }
                }
                vector2.add(20000);
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROPERTY_LIST, BDSParamBase.objectParam(vector2, str3));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DISABLE_PUNCTUATION, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.disable-punctuation", jSONObject.optBoolean(SpeechConstant.DISABLE_PUNCTUATION, false))));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PUNCTUATION_EXT_MODE, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.ASR_PUNCTUATION_MODE, 0)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_SERVER_VAD, BDSParamBase.boolParam(jSONObject.optBoolean("server-vad", true)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_CONTACTS, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.contact", jSONObject.optBoolean(SpeechConstant.CONTACT, false))));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_EARLY_RETURN, BDSParamBase.boolParam(jSONObject.optBoolean("enable-early-return", false)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NUMBERFORMAT, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ASR_ENABLE_NUMBERFORMAT, true)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CITY_ID, BDSParamBase.intParam(jSONObject.optInt("cid")));
                iOptInt2 = jSONObject.optInt("decoder-server.tts", jSONObject.optInt("tts", -1));
                if (iOptInt2 != -1) {
                }
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_PARAM, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.PAM, ""), "java.lang.String"));
                if (1 == jSONObject.optInt(SpeechConstant.DEC_TYPE, jSONObject.optInt("basic.dec-type", 1))) {
                }
                this.mEnableChunk = z11;
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_ENABLE, BDSParamBase.boolParam(z11));
                boolean zEquals222 = jSONObject.optString("nlu", "disable").equals("enable");
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NLU, BDSParamBase.boolParam(zEquals222));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-server.ptc", zEquals222 ? 305 : 1)));
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_KWS_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-offline.ptc", 0)));
                this.enableLongSpeech = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, 1000) == 0 ? jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, true) : jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, false);
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LONG_SPEECH, BDSParamBase.boolParam(this.enableLongSpeech));
                zOptBoolean = jSONObject.optBoolean("long-speech.multi-start-end", false);
                if (zOptBoolean) {
                }
                bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_HTTPDNS, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ENABLE_HTTPDNS, true)));
                strOptString3 = jSONObject.optString("keyword");
                if (strOptString3 != null) {
                }
                String strOptString16222 = jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_GRAMMER_FILE_PATH);
                String strOptString17222 = jSONObject.optString("decoder-offline.asr-base-file-path", jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_DAT_FILE_PATH, jSONObject.optString("kws.res-file", jSONObject.optString(str2, str))));
                String strOptString18222 = jSONObject.optString("decoder-offline.license-file-path", jSONObject.optString("license-file-path", jSONObject.optString("license")));
                String strOptString19222 = jSONObject.optString("decoder-offline.slot-data", jSONObject.optString(SpeechConstant.SLOT_DATA));
                if (!TextUtils.isEmpty(strOptString16222)) {
                }
                if (iOptInt4 != 0) {
                }
                if (SpeechConstant.PUBLIC_DECODER) {
                }
                this.mOutFile = jSONObject.optString("audio.outfile", jSONObject.optString(SpeechConstant.OUT_FILE));
                this.mEnableLogFeedBack = jSONObject.optBoolean("feedback-log", false);
                zOptBoolean2 = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_DATA, false);
                this.mFeedBackAudio = zOptBoolean2;
                if (zOptBoolean2) {
                }
                iPostMessage = this.m_ASRcore.postMessage(bDSMessage);
                if (iPostMessage == 0) {
                }
            }
            iPostMessage = this.m_ASRcore.postMessage(bDSMessage);
            if (iPostMessage == 0) {
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            BDSErrorDescription bDSErrorDescription3 = new BDSErrorDescription();
            bDSErrorDescription3.errorCode = -2;
            bDSErrorDescription3.errorDomain = 1;
            bDSErrorDescription3.errorDescription = "JNI: initConfig Call to Native layer returned error! err";
            return bDSErrorDescription3;
        }
        str3 = "java.util.Vector;";
        jSONObject.has(SpeechConstant.AUDIO_SOURCE);
        iOptInt = jSONObject.optInt("mic.volume-freq", 5);
        this.mVolumeFreq = iOptInt;
        if (iOptInt <= 0) {
        }
        if (strOptString5 != "") {
        }
        strOptString = jSONObject.optString(SpeechConstant.DEV, "");
        if (!TextUtils.isEmpty(strOptString)) {
        }
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_AUDIO_FILE_PATH, BDSParamBase.objectParam(jSONObject.optString("audio.file", jSONObject.optString(SpeechConstant.IN_FILE, "")), "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LICENSE_DONE, BDSParamBase.boolParam(jSONObject.optBoolean("device.license", false)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_AUDIO_mills, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.AUDIO_MILLS, ""), "java.lang.String"));
        bDSMessage.m_messageParams.put(MIC_PARAM_KEY_SOCKET_PORT, BDSParamBase.intParam(jSONObject.optInt("audio.socketport")));
        if (jSONObject.has("audio.stream-type")) {
        }
        bDSMessage.m_messageParams.put("mic_accept_audio_volume.bool", BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_VOLUME, true)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_NETWORK_STATUS, BDSParamBase.intParam(Utility.getWifiOr2gOr3G(this.mContext)));
        String strOptString1322 = jSONObject.optString(SpeechConstant.URL, jSONObject.optString("url", "https://vop.baidu.com/v2"));
        CommonParam.REQUEST_URL = new URL(strOptString1322).getHost();
        CommonParam.AGENT_URL = strOptString5;
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SERVER_URL, BDSParamBase.objectParam(strOptString1322, "java.lang.String"));
        strOptString2 = jSONObject.optString("decoder-server.uid", "");
        jSONObject.optBoolean("inernational.bool", false);
        if (TextUtils.isEmpty(strOptString2)) {
        }
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_UID_STRING, BDSParamBase.objectParam(strOptString2, "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_GLB, BDSParamBase.objectParam(jSONObject.optString("decoder-server.glb", UUID.randomUUID().toString()), "java.lang.String"));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_STC, BDSParamBase.objectParam(jSONObject.optString("decoder-server.stc"), "java.lang.String"));
        String strOptString1422 = jSONObject.optString("decoder-server.pfm", Policy.pfm(this.mContext));
        this.mPlatform = strOptString1422;
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PLATFORM, BDSParamBase.objectParam(strOptString1422, "java.lang.String"));
        String strOptString1522 = jSONObject.optString("decoder-server.ver", Policy.ver(this.mContext));
        this.mVersion = strOptString1522;
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_SDK_VERSION, BDSParamBase.objectParam(strOptString1522, "java.lang.String"));
        jSONArrayOptJSONArray = jSONObject.optJSONArray(SpeechConstant.PROP);
        vector = new Vector();
        if (jSONArrayOptJSONArray != null) {
        }
        if (strOptString11.equals("input")) {
        }
        vector2.add(20000);
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROPERTY_LIST, BDSParamBase.objectParam(vector2, str3));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_DISABLE_PUNCTUATION, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.disable-punctuation", jSONObject.optBoolean(SpeechConstant.DISABLE_PUNCTUATION, false))));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PUNCTUATION_EXT_MODE, BDSParamBase.intParam(jSONObject.optInt(SpeechConstant.ASR_PUNCTUATION_MODE, 0)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_SERVER_VAD, BDSParamBase.boolParam(jSONObject.optBoolean("server-vad", true)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_CONTACTS, BDSParamBase.boolParam(jSONObject.optBoolean("decoder-server-fun.contact", jSONObject.optBoolean(SpeechConstant.CONTACT, false))));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_EARLY_RETURN, BDSParamBase.boolParam(jSONObject.optBoolean("enable-early-return", false)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NUMBERFORMAT, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ASR_ENABLE_NUMBERFORMAT, true)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CITY_ID, BDSParamBase.intParam(jSONObject.optInt("cid")));
        iOptInt2 = jSONObject.optInt("decoder-server.tts", jSONObject.optInt("tts", -1));
        if (iOptInt2 != -1) {
        }
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_PARAM, BDSParamBase.objectParam(jSONObject.optString(SpeechConstant.PAM, ""), "java.lang.String"));
        if (1 == jSONObject.optInt(SpeechConstant.DEC_TYPE, jSONObject.optInt("basic.dec-type", 1))) {
        }
        this.mEnableChunk = z11;
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_CHUNK_ENABLE, BDSParamBase.boolParam(z11));
        boolean zEquals2222 = jSONObject.optString("nlu", "disable").equals("enable");
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_NLU, BDSParamBase.boolParam(zEquals2222));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-server.ptc", zEquals2222 ? 305 : 1)));
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_KWS_PROTOCOL, BDSParamBase.intParam(jSONObject.optInt("decoder-offline.ptc", 0)));
        this.enableLongSpeech = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, 1000) == 0 ? jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, true) : jSONObject.optBoolean(SpeechConstant.BDS_ASR_ENABLE_LONG_SPEECH, false);
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_LONG_SPEECH, BDSParamBase.boolParam(this.enableLongSpeech));
        zOptBoolean = jSONObject.optBoolean("long-speech.multi-start-end", false);
        if (zOptBoolean) {
        }
        bDSMessage.m_messageParams.put(ASR_PARAM_KEY_ENABLE_HTTPDNS, BDSParamBase.boolParam(jSONObject.optBoolean(SpeechConstant.ENABLE_HTTPDNS, true)));
        strOptString3 = jSONObject.optString("keyword");
        if (strOptString3 != null) {
        }
        String strOptString162222 = jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_GRAMMER_FILE_PATH);
        String strOptString172222 = jSONObject.optString("decoder-offline.asr-base-file-path", jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_DAT_FILE_PATH, jSONObject.optString("kws.res-file", jSONObject.optString(str2, str))));
        String strOptString182222 = jSONObject.optString("decoder-offline.license-file-path", jSONObject.optString("license-file-path", jSONObject.optString("license")));
        String strOptString192222 = jSONObject.optString("decoder-offline.slot-data", jSONObject.optString(SpeechConstant.SLOT_DATA));
        if (!TextUtils.isEmpty(strOptString162222)) {
        }
        if (iOptInt4 != 0) {
        }
        if (SpeechConstant.PUBLIC_DECODER) {
        }
        this.mOutFile = jSONObject.optString("audio.outfile", jSONObject.optString(SpeechConstant.OUT_FILE));
        this.mEnableLogFeedBack = jSONObject.optBoolean("feedback-log", false);
        zOptBoolean2 = jSONObject.optBoolean(SpeechConstant.ACCEPT_AUDIO_DATA, false);
        this.mFeedBackAudio = zOptBoolean2;
        if (zOptBoolean2) {
        }
    }

    private void initGrammer(String str) throws Exception {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString(SpeechConstant.ASR_OFFLINE_ENGINE_GRAMMER_FILE_PATH);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        final JSONObject jSONObjectLoadJsonFromUri = this.mOriginNlp.get(strOptString);
        if (jSONObjectLoadJsonFromUri == null) {
            try {
                jSONObjectLoadJsonFromUri = this.mEventContext.loadJsonFromUri(strOptString, false, true);
            } catch (Exception unused) {
                Log.i(TAG, "bad grammar(as base64): " + strOptString);
            }
        }
        if (jSONObjectLoadJsonFromUri == null) {
            try {
                jSONObjectLoadJsonFromUri = this.mEventContext.loadJsonFromUri(strOptString, false, false);
            } catch (Exception unused2) {
                Log.i(TAG, "bad grammar(as text): " + strOptString);
            }
        }
        if (jSONObjectLoadJsonFromUri != null && this.mOriginNlp.get(strOptString) == null) {
            this.mOriginNlp.put(strOptString, jSONObjectLoadJsonFromUri);
        }
        if (jSONObjectLoadJsonFromUri != null) {
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(SpeechConstant.SLOT_DATA);
            if (jSONObjectOptJSONObject == null) {
                String strOptString2 = jSONObject.optString(SpeechConstant.SLOT_DATA);
                if (!TextUtils.isEmpty(strOptString2)) {
                    jSONObjectOptJSONObject = new JSONObject(strOptString2);
                }
            }
            this.nlpFeature = this.nluBuilderThread.submit(new Callable<JSONObject>() { // from class: com.baidu.speech.core.ASREngine.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ JSONObject call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    JSONObject jSONObjectCall2 = call2();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return jSONObjectCall2;
                }

                @Override // java.util.concurrent.Callable
                /* renamed from: call, reason: avoid collision after fix types in other method */
                public JSONObject call2() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ASREngine.resetNlpGrammar(ASREngine.this.mEventContext, jSONObjectLoadJsonFromUri, jSONObjectOptJSONObject);
                    JSONObject jSONObject2 = jSONObjectLoadJsonFromUri;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return jSONObject2;
                }
            });
        }
    }

    private boolean isIllegalResult(String str) {
        return str != null && str.contains("1。00。");
    }

    private void loadGrammar(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if ("enable".equals(jSONObject.optString("nlu")) || "enable-all".equals(jSONObject.optString("nlu"))) {
                initGrammer(str);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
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
                    File file = new File(this.mContext.getFilesDir().getAbsolutePath() + strGroup2);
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

    private int parseDecoder(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.optInt("basic.decoder", jSONObject.optInt(SpeechConstant.DECODER));
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    private void play(Context context, Object obj, boolean z11) throws IllegalStateException, InterruptedException, Resources.NotFoundException, IOException, SecurityException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof Integer) || ((Integer) obj).intValue() > 0) {
            try {
                String str = "" + obj;
                if (str.matches("^(0x)?\\d+$")) {
                    MediaPlayer mediaPlayer = player;
                    mediaPlayer.reset();
                    AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(Integer.parseInt(str));
                    mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                    assetFileDescriptorOpenRawResourceFd.close();
                    int i11 = this.mStreamType;
                    if (i11 >= 0) {
                        mediaPlayer.setAudioStreamType(i11);
                    }
                    mediaPlayer.prepare();
                } else {
                    MediaPlayer mediaPlayer2 = player;
                    mediaPlayer2.reset();
                    mediaPlayer2.setDataSource(context, Uri.parse(str));
                    int i12 = this.mStreamType;
                    if (i12 >= 0) {
                        mediaPlayer2.setAudioStreamType(i12);
                    }
                    mediaPlayer2.prepare();
                }
                player.start();
                if (z11) {
                    while (player.isPlaying()) {
                        try {
                            Thread.sleep(1L);
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                            return;
                        }
                    }
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    private void saveOutFile(byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        String str = this.mOutFile;
        if (str == null || str.equals("") || bArr == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(this.mOutFile, true);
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

    /* JADX WARN: Removed duplicated region for block: B:92:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BDSErrorDescription postEvent(String str, String str2) {
        JSONObject jSONObject;
        LogUtil.m16931v(TAG, " postEvent params: cmd:" + str + " params:" + str2);
        if (str == null || str.equals("")) {
            BDSErrorDescription bDSErrorDescription = new BDSErrorDescription();
            bDSErrorDescription.errorCode = -1;
            bDSErrorDescription.errorDomain = 1;
            bDSErrorDescription.errorDescription = "ASR param can not empty!";
            return bDSErrorDescription;
        }
        BDSErrorDescription bDSErrorDescriptionInitConfig = null;
        if (str.equals(ASR_CMD_START)) {
            if (this.mIsWorking) {
                try {
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateErrorResult(8001, null), null, 0, 0);
                    return null;
                } catch (Exception unused) {
                }
            }
            if (parseDecoder(str2) == 0 && Utility.getWifiOr2gOr3G(this.mContext) == 0) {
                try {
                    play(this.mContext, Integer.valueOf(new JSONObject(str2).optInt(SpeechConstant.SOUND_ERROR, -1)), false);
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateErrorResult(2100, null), null, 0, 0);
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, generateErrorResult(2100, null), null, 0, 0);
                    this.mIsWorking = false;
                } catch (Exception unused2) {
                }
                return null;
            }
            if (!Utility.checkPermission(this.mContext, "android.permission.INTERNET")) {
                try {
                    play(this.mContext, Integer.valueOf(new JSONObject(str2).optInt(SpeechConstant.SOUND_ERROR, -1)), false);
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateErrorResult(AsrError.ERROR_NETWORK_NOT_GRANTED, null), null, 0, 0);
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, generateErrorResult(AsrError.ERROR_NETWORK_NOT_GRANTED, null), null, 0, 0);
                    this.mIsWorking = false;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                return null;
            }
            if (!Utility.checkPermission(this.mContext, "android.permission.RECORD_AUDIO")) {
                try {
                    play(this.mContext, Integer.valueOf(new JSONObject(str2).optInt(SpeechConstant.SOUND_ERROR, -1)), false);
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, generateErrorResult(9001, null), null, 0, 0);
                    this.mListener.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, generateErrorResult(9001, null), null, 0, 0);
                    this.mIsWorking = false;
                    return null;
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            loadGrammar(str2);
        }
        if (str.equals(ASR_CMD_START)) {
            this.mCalledStop = false;
        }
        if (str.equals(ASR_CMD_STOP)) {
            updateUserData(str2);
            this.mCalledStop = true;
        }
        if (str.equals(ASR_CMD_START) || str.equals(ASR_CMD_STOP) || str.equals(ASR_CMD_CANCEL)) {
            updateUserData(str2);
        }
        if (str.equals(ASR_CMD_START) || str.equals(ASR_CMD_LOAD_ENGINE)) {
            try {
                this.mParams = new JSONObject(str2);
            } catch (Exception unused3) {
                this.mParams = new JSONObject();
            }
            if (str.equals(ASR_CMD_START)) {
                play(this.mContext, Integer.valueOf(this.mParams.optInt(SpeechConstant.SOUND_START, -1)), this.mParams.optBoolean("audio.sound-sync", true));
                try {
                    if (!this.mParams.has("audio.socketport")) {
                        this.mParams.put("audio.socketport", MicrophoneServer.create(this.mParams.optString(SpeechConstant.IN_FILE), this.mParams.has(SpeechConstant.AUDIO_SOURCE) ? this.mParams.optInt(SpeechConstant.AUDIO_SOURCE) : 1));
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            } else {
                loadGrammar(str2);
            }
            try {
                bDSErrorDescriptionInitConfig = initConfig(null, this.mParams);
                if (str.equals(ASR_CMD_START)) {
                    clearOutFile();
                }
                if (this.mExceptioned) {
                    return bDSErrorDescriptionInitConfig;
                }
            } catch (Exception unused4) {
            }
            if (bDSErrorDescriptionInitConfig != null) {
                return bDSErrorDescriptionInitConfig;
            }
        }
        if (str.equals(ASR_CMD_CONFIG)) {
            if (str2 != null) {
                try {
                } catch (Exception e14) {
                    e14.printStackTrace();
                    jSONObject = new JSONObject();
                }
                if (str2.equals("")) {
                    jSONObject = new JSONObject();
                    if (jSONObject.has("vad_enable_long_press.bool")) {
                        this.mEnableLongPress = jSONObject.optBoolean("vad_enable_long_press.bool", true);
                    }
                } else {
                    jSONObject = new JSONObject(str2);
                    if (jSONObject.has("vad_enable_long_press.bool")) {
                    }
                }
            } else {
                jSONObject = new JSONObject();
                if (jSONObject.has("vad_enable_long_press.bool")) {
                }
            }
        }
        return postEvent(bDSErrorDescriptionInitConfig, str);
    }

    @Override // com.baidu.speech.core.BDSSDKLoader.BDSCoreEventListener
    public void receiveCoreEvent(BDSMessage bDSMessage, BDSSDKLoader.BDSSDKInterface bDSSDKInterface) throws Throwable {
        ASRListener aSRListener = this.mListener;
        if (aSRListener == null || bDSMessage == null) {
            return;
        }
        asrCallBack(bDSMessage, aSRListener);
    }

    public void setListener(ASRListener aSRListener) {
        this.mListener = aSRListener;
    }

    public ASREngine(Context context) throws Exception {
        this.mContext = null;
        this.mContext = context;
        this.mEventContext = new EventContext(context);
        BDSSDKLoader.loadLibraries();
        try {
            BDSSDKLoader.BDSSDKInterface sDKObjectForSDKType = BDSSDKLoader.getSDKObjectForSDKType("ASRCore", this.mContext);
            this.m_ASRcore = sDKObjectForSDKType;
            if (sDKObjectForSDKType != null) {
                if (sDKObjectForSDKType.instanceInitialized()) {
                    this.m_ASRcore.setListener(this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void resetNlpGrammar(EventContext eventContext, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        System.currentTimeMillis();
        if (jSONObject2 != null) {
            JSONObject jSONObject3 = jSONObject.getJSONObject("slots");
            Iterator itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                jSONObject3.put(str, jSONObject2.getJSONArray(str));
            }
        }
        HashMap map = new HashMap();
        JSONObject jSONObject4 = jSONObject.getJSONObject("slots");
        Iterator itKeys2 = jSONObject4.keys();
        while (itKeys2.hasNext()) {
            String str2 = (String) itKeys2.next();
            JSONArray jSONArray = jSONObject4.getJSONArray(str2);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (!string.equals(".+")) {
                    string = string.replaceAll("[\u0000-/]|[:-@]|[\\[-`]|[{-\u00ad]", "");
                }
                arrayList.add(string);
            }
            map.put(String.format("<%s>", str2), String.format("(%s)", eventContext.join(arrayList, "|")));
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("rules");
        Iterator itKeys3 = jSONObject5.keys();
        while (itKeys3.hasNext()) {
            JSONArray jSONArray2 = jSONObject5.getJSONArray((String) itKeys3.next());
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                JSONObject jSONObject6 = jSONArray2.getJSONObject(i12);
                String string2 = jSONObject6.getString("origin");
                for (Map.Entry entry : map.entrySet()) {
                    string2 = string2.replaceAll((String) entry.getKey(), (String) entry.getValue());
                }
                jSONObject6.put("pattern", "^" + string2 + "$");
            }
        }
    }
}
