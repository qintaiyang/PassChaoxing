package com.iflytek.speech;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.speech.aidl.IWakeuper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VoiceWakeuperAidl extends SpeechModuleAidl<IWakeuper> {
    public static final String ARG_RES_PROVIDER_AUTHORITY = "content_provider_name";
    public static final String ARG_RES_TYPE = "engine_res_type";
    public static final String IVP_RES_ID = "ivp_res_id";
    public static final String IVP_USER_NAME = "ivp_user_name";
    public static final String IVW_AND_IVP = "ivw_and_ivp";
    public static final String IVW_FILES = "ivw_files";
    public static final String IVW_THRESHOLD = "ivw_threshold";
    public static final String IVW_WORD_ID = "ivw_word_id";
    public static final String PARAMS_SEPARATE = ";";
    public static final String PROVIDER_NAME = "com.iflytek.speech.SharedProvider";
    public static final int RES_FROM_ASSETS = 257;
    public static final int RES_FROM_CLIENT = 259;
    public static final int RES_SPECIFIED = 258;
    public static final String WAKEUP_RESULT_ID = "wakeup_result_id";
    public static final String WAKEUP_RESULT_SCORE = "wakeup_result_Score";

    public VoiceWakeuperAidl(Context context, InitListener initListener) {
        super(context, initListener, UtilityConfig.ACTION_SPEECH_WAKEUP);
    }

    public int cancel(WakeuperListener wakeuperListener) {
        I i11 = this.mService;
        if (i11 == 0) {
            return 21003;
        }
        if (wakeuperListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        try {
            ((IWakeuper) i11).cancel(wakeuperListener);
            return 0;
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        } catch (Exception e12) {
            e12.printStackTrace();
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        }
    }

    public boolean destroy() {
        I i11 = this.mService;
        if (i11 == 0) {
            return false;
        }
        try {
            ((IWakeuper) i11).destroy();
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return super.destory();
    }

    public boolean isListening() {
        try {
            return ((IWakeuper) this.mService).isListening();
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return false;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public int startListening(WakeuperListener wakeuperListener) {
        I i11 = this.mService;
        if (i11 == 0) {
            return 21003;
        }
        if (wakeuperListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        try {
            ((IWakeuper) i11).startListening(getIntent(), wakeuperListener);
            return 0;
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        } catch (Exception e12) {
            e12.printStackTrace();
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        }
    }

    @Override // com.iflytek.speech.SpeechModuleAidl, com.iflytek.speech.ISpeechModule
    public /* bridge */ /* synthetic */ boolean destory() {
        return super.destory();
    }

    @Override // com.iflytek.speech.SpeechModuleAidl, com.iflytek.speech.ISpeechModule
    public /* bridge */ /* synthetic */ Intent getIntent() {
        return super.getIntent();
    }

    @Override // com.iflytek.speech.SpeechModuleAidl, com.iflytek.speech.ISpeechModule
    public String getParameter(String str) {
        return super.getParameter(str);
    }

    @Override // com.iflytek.speech.SpeechModuleAidl
    public /* bridge */ /* synthetic */ boolean isActionInstalled(Context context, String str) {
        return super.isActionInstalled(context, str);
    }

    @Override // com.iflytek.speech.SpeechModuleAidl, com.iflytek.speech.ISpeechModule
    public /* bridge */ /* synthetic */ boolean isAvailable() {
        return super.isAvailable();
    }

    @Override // com.iflytek.speech.SpeechModuleAidl, com.iflytek.speech.ISpeechModule
    public int setParameter(String str, String str2) {
        return super.setParameter(str, str2);
    }
}
