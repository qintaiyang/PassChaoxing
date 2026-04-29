package com.iflytek.speech;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.InitListener;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.speech.aidl.ISpeechUnderstander;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SpeechUnderstanderAidl extends SpeechModuleAidl<ISpeechUnderstander> {
    public SpeechUnderstanderAidl(Context context, InitListener initListener) {
        super(context, initListener, UtilityConfig.ACTION_SPEECH_UNDERSTANDER);
    }

    public int cancel(SpeechUnderstanderListener speechUnderstanderListener) {
        I i11 = this.mService;
        if (i11 == 0) {
            return 21003;
        }
        if (speechUnderstanderListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        try {
            ((ISpeechUnderstander) i11).cancel(speechUnderstanderListener);
            return 0;
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        } catch (Exception e12) {
            e12.printStackTrace();
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        }
    }

    public boolean isUnderstanding() {
        try {
            I i11 = this.mService;
            if (i11 != 0) {
                return ((ISpeechUnderstander) i11).isUnderstanding();
            }
            return false;
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return false;
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public int startUnderstanding(SpeechUnderstanderListener speechUnderstanderListener) {
        I i11 = this.mService;
        if (i11 == 0) {
            return 21003;
        }
        if (speechUnderstanderListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        try {
            ((ISpeechUnderstander) i11).startUnderstanding(getIntent(), speechUnderstanderListener);
            return 0;
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        } catch (Exception e12) {
            e12.printStackTrace();
            return ErrorCode.ERROR_ENGINE_CALL_FAIL;
        }
    }

    public int stopUnderstanding(SpeechUnderstanderListener speechUnderstanderListener) {
        I i11 = this.mService;
        if (i11 == 0) {
            return 21003;
        }
        if (speechUnderstanderListener == null) {
            return ErrorCode.ERROR_INVALID_PARAM;
        }
        try {
            ((ISpeechUnderstander) i11).stopUnderstanding(speechUnderstanderListener);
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

    public int writeAudio(byte[] bArr, int i11, int i12) {
        if (SpeechUtility.getUtility().getServiceVersion() < 44) {
            return ErrorCode.ERROR_VERSION_LOWER;
        }
        if (this.mService == 0) {
            return 21003;
        }
        try {
            ((ISpeechUnderstander) this.mService).writeAudio(getIntent(), bArr, i11, i12);
            return 0;
        } catch (RemoteException e11) {
            DebugLog.LogE(e11);
            return 0;
        } catch (Exception e12) {
            e12.printStackTrace();
            return 0;
        }
    }
}
