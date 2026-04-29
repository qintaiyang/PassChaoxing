package com.baidu.speech;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.speech.RecognitionService;
import android.util.AndroidRuntimeException;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.mobile.chat.C8560b;
import com.tencent.open.SocialConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33144d;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class VoiceRecognitionService extends RecognitionService {
    public static final int EVENT_ENGINE_SWITCH = 12;
    private static final int EVENT_ERROR = 11;
    private static final int EVENT_THIRD_DATA = 12;
    public static final String VERSION_NAME = "3.4.4.106";

    /* renamed from: internal, reason: collision with root package name */
    private boolean f152661internal;
    private EventManager mEventManagerAsr;
    private Bundle mFinalBundle;
    private boolean mLongSpeech;
    private MyListener mUsingListener;
    public static final String TAG = "VoiceRecognitionService";
    private static final Logger logger = Logger.getLogger(TAG);

    public class MyListener implements EventListener {
        RecognitionService.Callback mListener;

        public MyListener() {
        }

        @Override // com.baidu.speech.EventListener
        public void onEvent(String str, String str2, byte[] bArr, int i11, int i12) throws IllegalAccessException, NoSuchFieldException, RemoteException, SecurityException, IllegalArgumentException, InvocationTargetException {
            RecognitionService.Callback callback = this.mListener;
            if (callback == null) {
                return;
            }
            try {
                if (SpeechConstant.CALLBACK_EVENT_ASR_READY.equals(str)) {
                    callback.readyForSpeech(new Bundle());
                    return;
                }
                if (SpeechConstant.CALLBACK_EVENT_ASR_BEGIN.equals(str)) {
                    callback.beginningOfSpeech();
                    return;
                }
                if (SpeechConstant.CALLBACK_EVENT_ASR_AUDIO.equals(str)) {
                    callback.bufferReceived(bArr);
                    return;
                }
                if (SpeechConstant.CALLBACK_EVENT_ASR_VOLUME.equals(str)) {
                    callback.rmsChanged((float) new JSONObject(str2).optDouble(com.iflytek.cloud.SpeechConstant.VOLUME));
                    return;
                }
                if (SpeechConstant.CALLBACK_EVENT_ASR_END.equals(str)) {
                    callback.endOfSpeech();
                    return;
                }
                if (SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL.equals(str)) {
                    JSONObject jSONObject = new JSONObject(str2);
                    String strOptString = jSONObject.optString(com.iflytek.cloud.SpeechConstant.RESULT_TYPE);
                    Bundle bundleFromJson = VoiceRecognitionService.fromJson(jSONObject);
                    if (strOptString == null || strOptString == "") {
                        return;
                    }
                    if (strOptString.equals("partial_result")) {
                        callback.partialResults(bundleFromJson);
                        return;
                    }
                    if (strOptString.equals("final_result")) {
                        VoiceRecognitionService.this.mFinalBundle = bundleFromJson;
                        return;
                    } else {
                        if (strOptString.equals("third_result")) {
                            Bundle bundle = new Bundle();
                            bundle.putByteArray("third_data", bArr);
                            callbackOnEvent(callback, 12, bundle);
                            return;
                        }
                        return;
                    }
                }
                if (SpeechConstant.CALLBACK_EVENT_ASR_FINISH.equals(str)) {
                    JSONObject jSONObject2 = new JSONObject(str2);
                    int i13 = jSONObject2.getInt("error");
                    if (i13 != 0) {
                        callback.error(i13);
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("error", jSONObject2.getInt("sub_error"));
                        bundle2.putString(C8560b.f28065B, jSONObject2.getString(SocialConstants.PARAM_APP_DESC));
                        callbackOnEvent(callback, 11, bundle2);
                        return;
                    }
                    if (VoiceRecognitionService.this.mLongSpeech) {
                        return;
                    } else {
                        callback.results(VoiceRecognitionService.this.mFinalBundle);
                    }
                } else if (!SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH.equals(str)) {
                    return;
                } else {
                    callback.results(VoiceRecognitionService.this.mFinalBundle);
                }
                VoiceRecognitionService.this.mFinalBundle = null;
            } catch (RemoteException e11) {
                e = e11;
                e.printStackTrace();
            } catch (JSONException e12) {
                e = e12;
                e.printStackTrace();
            }
        }

        public void setCallbackListener(RecognitionService.Callback callback) {
            this.mListener = callback;
        }

        private final void callbackOnEvent(RecognitionService.Callback callback, int i11, Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
            try {
                Field declaredField = callback.getClass().getDeclaredField("mListener");
                declaredField.setAccessible(true);
                Class.forName("android.speech.IRecognitionListener").getMethod("onEvent", Integer.TYPE, Bundle.class).invoke(declaredField.get(callback), Integer.valueOf(i11), bundle);
            } catch (Exception e11) {
                e11.printStackTrace();
                VoiceRecognitionService.logger.log(Level.WARNING, "", (Throwable) e11);
            }
        }
    }

    private JSONObject convertIntentToJson(Intent intent) {
        HashMap map = new HashMap();
        intent.getStringExtra("a");
        Bundle extras = intent.getExtras();
        for (String str : extras.keySet()) {
            Object obj = extras.get(str);
            if (str.equals("args") && (obj instanceof String)) {
                for (String str2 : ((String) obj).split(C33144d.f127409i)) {
                    int iIndexOf = str2.trim().indexOf(" ");
                    if (iIndexOf < 0) {
                        iIndexOf = str2.indexOf("\t");
                    }
                    if (iIndexOf < 0) {
                        iIndexOf = str2.indexOf("=");
                    }
                    if (iIndexOf > 0) {
                        map.put(str2.substring(0, iIndexOf).trim(), str2.substring(iIndexOf + 1).trim());
                    }
                }
            } else {
                map.put(str, obj);
            }
        }
        return new JSONObject((Map) map);
    }

    public static Bundle fromJson(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String str = (String) itKeys.next();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            String strOptString = jSONObject.optString(str);
            int i11 = 0;
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() <= 0) {
                bundle.putStringArray(str, new String[0]);
            } else if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.optString(0) != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                while (i11 < jSONArrayOptJSONArray.length()) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i11));
                    i11++;
                }
                bundle.putStringArrayList(str, arrayList);
            } else if (jSONArrayOptJSONArray != null && !Double.isNaN(jSONArrayOptJSONArray.optDouble(0))) {
                double[] dArr = new double[jSONArrayOptJSONArray.length()];
                while (i11 < jSONArrayOptJSONArray.length()) {
                    dArr[i11] = jSONArrayOptJSONArray.optDouble(i11);
                    i11++;
                }
                bundle.putDoubleArray(str, dArr);
            } else if (strOptString != null) {
                bundle.putString(str, strOptString);
            }
        }
        return bundle;
    }

    public static String getSdkVersion() {
        return VERSION_NAME;
    }

    @Override // android.speech.RecognitionService
    public void onCancel(RecognitionService.Callback callback) {
        this.mEventManagerAsr.send("asr.cancel", "{}", null, 0, 0);
    }

    @Override // android.speech.RecognitionService, android.app.Service
    public void onDestroy() {
        this.mEventManagerAsr.send(SpeechConstant.ASR_KWS_UNLOAD_ENGINE, "{}", null, 0, 0);
        super.onDestroy();
    }

    @Override // android.speech.RecognitionService
    public void onStartListening(Intent intent, RecognitionService.Callback callback) {
        if (!intent.hasExtra(SpeechConstant.AUDIO_MILLS)) {
            intent.putExtra(SpeechConstant.AUDIO_MILLS, System.currentTimeMillis());
        }
        this.mLongSpeech = intent.getIntExtra(SpeechConstant.VAD_ENDPOINT_TIMEOUT, -1) == 0;
        JSONObject jSONObjectConvertIntentToJson = convertIntentToJson(intent);
        try {
            this.mUsingListener.setCallbackListener(callback);
            if (intent.getIntExtra(SpeechConstant.DECODER, 0) != 0) {
                this.mEventManagerAsr.send(SpeechConstant.ASR_KWS_LOAD_ENGINE, jSONObjectConvertIntentToJson.toString(4), null, 0, 0);
            }
            this.mEventManagerAsr.send(SpeechConstant.ASR_START, jSONObjectConvertIntentToJson.toString(4), null, 0, 0);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.speech.RecognitionService
    public void onStopListening(RecognitionService.Callback callback) {
        this.mEventManagerAsr.send(SpeechConstant.ASR_STOP, "{}", null, 0, 0);
    }

    @Override // android.app.Service
    public void onCreate() throws ClassNotFoundException {
        super.onCreate();
        synchronized (VoiceRecognitionService.class) {
            try {
                if (this.mEventManagerAsr == null) {
                    this.mEventManagerAsr = EventManagerFactory.create(getApplicationContext(), "asr");
                    MyListener myListener = new MyListener();
                    this.mUsingListener = myListener;
                    this.mEventManagerAsr.registerListener(myListener);
                    SpeechConstant.PUBLIC_DECODER = false;
                }
            } finally {
            }
        }
        logger.info(String.format("onCreate(), hashcode=%s", Integer.valueOf(hashCode())));
        try {
            Class.forName("com.baidu.android.voicedemo.SettingMore");
            this.f152661internal = true;
        } catch (Exception unused) {
        }
        logger.info("internal=" + this.f152661internal);
        try {
            if (getPackageManager().getServiceInfo(new ComponentName(getPackageName(), VoiceRecognitionService.class.getName()), 128).exported) {
                throw new AndroidRuntimeException(VoiceRecognitionService.class.getName() + ", 'android:exported' should be false, please modify AndroidManifest.xml");
            }
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
        }
    }
}
