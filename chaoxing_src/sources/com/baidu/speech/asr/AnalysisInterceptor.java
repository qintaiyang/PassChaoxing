package com.baidu.speech.asr;

import android.content.Context;
import android.util.Log;
import com.baidu.speech.EventListener;
import com.baidu.speech.EventManager;
import com.baidu.speech.utils.analysis.Analysis;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AnalysisInterceptor implements EventManager, ASRListener {
    private static final boolean DEBUG = false;
    private static final String TAG = "Analysis";
    private static AnalysisInterceptor instance;
    private final Context context;
    private Analysis.Item usingAnalysisItem;

    @Override // com.baidu.speech.asr.ASRListener
    public void onEvent(String str, String str2, byte[] bArr, int i11, int i12) {
    }

    public static synchronized AnalysisInterceptor getInstance(Context context) {
        try {
            if (instance == null) {
                instance = new AnalysisInterceptor(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    @Override // com.baidu.speech.asr.ASRListener
    public void onEvent(String str, String str2, byte[] bArr, int i11, int i12, boolean z11) {
        try {
            if (SpeechConstant.CALLBACK_EVENT_ASR_READY.equals(str)) {
                JSONObject jSONObject = new JSONObject(str2);
                this.usingAnalysisItem.pid = jSONObject.getInt("pid");
                this.usingAnalysisItem.decoder = jSONObject.optInt("decoder-server.decoder", jSONObject.optInt(SpeechConstant.DECODER, 0));
            }
            if (SpeechConstant.CALLBACK_EVENT_ASR_FINISH.equals(str)) {
                JSONObject jSONObject2 = new JSONObject(str2);
                this.usingAnalysisItem.error_code = jSONObject2.optInt("sub_error", 0);
            }
            if (SpeechConstant.CALLBACK_EVENT_ASR_EXIT.equals(str)) {
                Analysis.log(this.context, this.usingAnalysisItem);
                Analysis.asyncUploadAll(this.context);
            }
        } catch (Exception e11) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "", e11);
            }
            e11.printStackTrace();
        }
    }

    @Override // com.baidu.speech.EventManager
    public void send(String str, String str2, byte[] bArr, int i11, int i12) {
        try {
            if (SpeechConstant.ASR_START.equals(str)) {
                JSONObject jSONObject = new JSONObject(str2);
                int iOptInt = jSONObject.optInt("appid", 0);
                Analysis.Item item = new Analysis.Item();
                this.usingAnalysisItem = item;
                item.appId = iOptInt;
                item.pkg = this.context.getPackageName();
                this.usingAnalysisItem.time = System.currentTimeMillis();
                int iOptInt2 = jSONObject.optInt(SpeechConstant.VAD_ENDPOINT_TIMEOUT, -1);
                this.usingAnalysisItem.type = iOptInt2 == 0 ? Analysis.Item.TYPE_ASR_LONGSPEECH : Analysis.Item.TYPE_NORMAL;
            }
            if (SpeechConstant.WAKEUP_START.equals(str)) {
                JSONObject jSONObject2 = new JSONObject(str2);
                Analysis.Item item2 = new Analysis.Item();
                item2.pid = 0;
                item2.error_code = 0;
                item2.appId = jSONObject2.getInt("appid");
                item2.time = System.currentTimeMillis();
                item2.pkg = this.context.getPackageName();
                item2.type = Analysis.Item.TYPE_WAKEUP;
                Analysis.log(this.context, item2);
                Analysis.asyncUploadAll(this.context);
            }
        } catch (Exception e11) {
            if (Log.isLoggable(TAG, 3)) {
                Log.w(TAG, "", e11);
            }
            e11.printStackTrace();
        }
    }

    public AnalysisInterceptor(Context context) {
        this.context = context;
    }

    @Override // com.baidu.speech.EventManager
    public void registerListener(EventListener eventListener) {
    }

    @Override // com.baidu.speech.EventManager
    public void unregisterListener(EventListener eventListener) {
    }
}
