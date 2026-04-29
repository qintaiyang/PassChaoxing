package com.baidu.speech.asr;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.speech.EventListener;
import com.baidu.speech.EventManager;
import com.baidu.speech.utils.LogUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EventManagerWp implements EventManager {
    private static final String TAG = "EventManagerWp";
    private static final String version = "1.1.0.20161226";
    private Exception initException;
    private Context mContext;
    private WakeUpControl mEnginer;
    private ArrayList<EventListener> listeners = new ArrayList<>();
    private Handler mHandler = new Handler(Looper.getMainLooper());

    public static final String getSDKVersion() {
        return version;
    }

    @Override // com.baidu.speech.EventManager
    public void registerListener(EventListener eventListener) {
        if (eventListener == null || this.listeners.contains(eventListener)) {
            return;
        }
        this.listeners.add(eventListener);
    }

    @Override // com.baidu.speech.EventManager
    public void send(String str, String str2, byte[] bArr, int i11, int i12) throws Throwable {
        LogUtil.m16931v(TAG, "send cmd : " + str + " send params : " + str2);
        AnalysisInterceptor.getInstance(this.mContext).send(str, str2, bArr, i11, i12);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (SpeechConstant.WAKEUP_START.equals(str) && this.initException != null) {
            Iterator<EventListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                final EventListener next = it.next();
                this.mHandler.post(new Runnable() { // from class: com.baidu.speech.asr.EventManagerWp.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (next != null) {
                            LogUtil.m16931v(EventManagerWp.TAG, "onEvent mCommand : wp.error and wp.exit  onEvent mParam : " + EventManagerWp.this.initException.getMessage());
                            next.onEvent(SpeechConstant.CALLBACK_EVENT_WAKEUP_ERROR, EventManagerWp.this.initException.getMessage(), null, 0, 0);
                            next.onEvent(SpeechConstant.CALLBACK_EVENT_WAKEUP_STOPED, EventManagerWp.this.initException.getMessage(), null, 0, 0);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
        WakeUpControl wakeUpControl = this.mEnginer;
        if (wakeUpControl == null || str == null) {
            return;
        }
        wakeUpControl.setListener(new EventListener() { // from class: com.baidu.speech.asr.EventManagerWp.2
            @Override // com.baidu.speech.EventListener
            public void onEvent(final String str3, final String str4, final byte[] bArr2, final int i13, final int i14) {
                synchronized (EventManagerWp.this.listeners) {
                    try {
                        Iterator it2 = EventManagerWp.this.listeners.iterator();
                        while (it2.hasNext()) {
                            final EventListener eventListener = (EventListener) it2.next();
                            EventManagerWp.this.mHandler.post(new Runnable() { // from class: com.baidu.speech.asr.EventManagerWp.2.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    if (eventListener != null) {
                                        LogUtil.m16931v(EventManagerWp.TAG, "onEvent mCommand : " + str3 + " onEvent mParam : " + str4);
                                        eventListener.onEvent(str3, str4, bArr2, i13, i14);
                                        AnalysisInterceptor.getInstance(EventManagerWp.this.mContext).onEvent(str3, str4, bArr2, i13, i14, false);
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
        this.mEnginer.postEvent(str, str2);
    }

    @Override // com.baidu.speech.EventManager
    public void unregisterListener(EventListener eventListener) {
        this.listeners.remove(eventListener);
    }

    public EventManagerWp(Context context) {
        this.initException = null;
        this.mContext = context;
        try {
            this.mEnginer = new WakeUpControl(context);
        } catch (Exception e11) {
            e11.printStackTrace();
            this.initException = e11;
        }
    }
}
