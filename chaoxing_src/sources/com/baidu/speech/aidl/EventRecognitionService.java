package com.baidu.speech.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.baidu.speech.aidl.EventManager;
import com.baidu.speech.aidl.EventManagerFactory;
import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EventRecognitionService extends Service {
    private static final String TAG = "EventRecognitionService";
    private long startTime = 0;
    private boolean asrUsing = false;
    private boolean wpUsing = false;
    private int RESTART_TIME = DateTimeConstants.MILLIS_PER_HOUR;
    private IBinder iBinder = new EventManagerFactory.Stub() { // from class: com.baidu.speech.aidl.EventRecognitionService.1
        @Override // com.baidu.speech.aidl.EventManagerFactory
        public EventManager create(String str) throws RemoteException {
            EventManager.Stub stub = new EventManager.Stub(str) { // from class: com.baidu.speech.aidl.EventRecognitionService.1.1
                com.baidu.speech.EventManager impl;
                public ArrayList<EventListenerProxy> usingLis = new ArrayList<>();
                final /* synthetic */ String val$name;

                {
                    this.val$name = str;
                    this.impl = com.baidu.speech.EventManagerFactory.create(EventRecognitionService.this.getApplicationContext(), str, false);
                }

                @Override // com.baidu.speech.aidl.EventManager
                public void registerListener(EventListener eventListener) throws RemoteException {
                    EventListenerProxy eventListenerProxy = EventRecognitionService.this.new EventListenerProxy(eventListener);
                    unregisterListener(eventListener);
                    this.usingLis.add(eventListenerProxy);
                    this.impl.registerListener(eventListenerProxy);
                }

                @Override // com.baidu.speech.aidl.EventManager
                public void send(String str2, String str3, byte[] bArr, int i11, int i12) throws RemoteException {
                    if (SpeechConstant.ASR_START.equals(str2) || SpeechConstant.ASR_KWS_LOAD_ENGINE.equals(str2)) {
                        EventRecognitionService.this.asrUsing = true;
                    } else if (SpeechConstant.WAKEUP_START.equals(str2)) {
                        EventRecognitionService.this.wpUsing = true;
                    }
                    this.impl.send(str2, str3, bArr, i11, i12);
                }

                @Override // com.baidu.speech.aidl.EventManager
                public void unregisterListener(EventListener eventListener) throws RemoteException {
                    Iterator<EventListenerProxy> it = this.usingLis.iterator();
                    while (it.hasNext()) {
                        this.impl.unregisterListener(it.next());
                    }
                    this.usingLis.clear();
                }
            };
            EventRecognitionService.this.startTime = System.currentTimeMillis();
            return stub;
        }
    };

    public class EventListenerProxy implements com.baidu.speech.EventListener {
        private EventListener listener;

        public EventListenerProxy(EventListener eventListener) {
            this.listener = eventListener;
        }

        @Override // com.baidu.speech.EventListener
        public void onEvent(String str, String str2, byte[] bArr, int i11, int i12) {
            boolean z11;
            String str3;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() - EventRecognitionService.this.startTime;
                if (bArr == null) {
                    bArr = new byte[0];
                }
                byte[] bArr2 = bArr;
                if (SpeechConstant.CALLBACK_EVENT_ASR_EXIT.equals(str)) {
                    EventRecognitionService.this.asrUsing = false;
                } else if (SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED.equals(str)) {
                    EventRecognitionService.this.wpUsing = false;
                }
                if (!EventRecognitionService.this.asrUsing && !EventRecognitionService.this.wpUsing) {
                    if (jCurrentTimeMillis > EventRecognitionService.this.RESTART_TIME) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    try {
                        if (str2 == null) {
                            str3 = "{}";
                        } else {
                            str3 = str2;
                        }
                        JSONObject jSONObject = new JSONObject(str3);
                        jSONObject.put("_free", z11);
                        str2 = jSONObject.toString();
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    this.listener.onEvent(str, str2, bArr2, i11, i12);
                    if (z11) {
                        Log.d(EventRecognitionService.TAG, "wake up idle, exit!");
                        System.exit(0);
                        return;
                    }
                    return;
                }
                this.listener.onEvent(str, str2, bArr2, i11, i12);
            } catch (RemoteException e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.iBinder;
    }

    public EventRecognitionService() {
        new Handler().postDelayed(new Runnable() { // from class: com.baidu.speech.aidl.EventRecognitionService.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 5000L);
    }
}
