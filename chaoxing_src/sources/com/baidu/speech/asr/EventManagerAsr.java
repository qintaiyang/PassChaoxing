package com.baidu.speech.asr;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.speech.EventListener;
import com.baidu.speech.EventManager;
import com.baidu.speech.core.ASREngine;
import com.baidu.speech.utils.LogUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EventManagerAsr implements EventManager, ASRListener {
    private static final String TAG = "EventManagerAsr";
    private static final String VERSION = "3.4.4.106";
    private Exception initException;
    private ASREngine mEnginer;
    private Context mcontext;
    private ArrayList<EventListener> listeners = new ArrayList<>();
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private ArrayList<ASRMessage> mMessageQueue = new ArrayList<>();

    @Override // com.baidu.speech.asr.ASRListener
    public void onEvent(String str, String str2, byte[] bArr, int i11, int i12) {
        onEvent(str, str2, bArr, i11, i12, false);
    }

    public static final String getSDKVersion() {
        return "3.4.4.106";
    }

    private void updateMessageQueue(ASRMessage aSRMessage) {
        synchronized (this.mMessageQueue) {
            try {
                if (aSRMessage.mIsVip) {
                    this.mMessageQueue.clear();
                }
                this.mMessageQueue.add(aSRMessage);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.baidu.speech.asr.ASRListener
    public void onEvent(String str, String str2, byte[] bArr, int i11, int i12, boolean z11) {
        final ASRMessage aSRMessageRemove;
        AnalysisInterceptor.getInstance(this.mcontext).onEvent(str, str2, bArr, i11, i12, z11);
        updateMessageQueue(new ASRMessage(str, str2, bArr, i11, i12, z11));
        synchronized (this.listeners) {
            synchronized (this.mMessageQueue) {
                if (this.mMessageQueue.size() > 0 && (aSRMessageRemove = this.mMessageQueue.remove(0)) != null) {
                    Iterator<EventListener> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        final EventListener next = it.next();
                        this.mHandler.post(new Runnable() { // from class: com.baidu.speech.asr.EventManagerAsr.2
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                if (next != null) {
                                    LogUtil.m16931v(EventManagerAsr.TAG, "onEvent mCommand : " + aSRMessageRemove.mCommand + " onEvent mParam : " + aSRMessageRemove.mParam);
                                    EventListener eventListener = next;
                                    ASRMessage aSRMessage = aSRMessageRemove;
                                    eventListener.onEvent(aSRMessage.mCommand, aSRMessage.mParam, aSRMessage.mData, aSRMessage.mOffset, aSRMessage.mLength);
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // com.baidu.speech.EventManager
    public void registerListener(EventListener eventListener) {
        if (eventListener == null || this.listeners.contains(eventListener)) {
            return;
        }
        this.listeners.add(eventListener);
    }

    @Override // com.baidu.speech.EventManager
    public void send(String str, String str2, byte[] bArr, int i11, int i12) {
        LogUtil.m16931v(TAG, "send cmd : " + str + " send params : " + str2);
        AnalysisInterceptor.getInstance(this.mcontext).send(str, str2, bArr, i11, i12);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals(SpeechConstant.ASR_START) && this.initException != null) {
            Iterator<EventListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                final EventListener next = it.next();
                this.mHandler.post(new Runnable() { // from class: com.baidu.speech.asr.EventManagerAsr.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (next != null) {
                            LogUtil.m16931v(EventManagerAsr.TAG, "onEvent mCommand : asr.finish and asr.exit  onEvent mParam : " + EventManagerAsr.this.initException.getMessage());
                            next.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_FINISH, EventManagerAsr.this.initException.getMessage(), null, 0, 0);
                            next.onEvent(SpeechConstant.CALLBACK_EVENT_ASR_EXIT, EventManagerAsr.this.initException.getMessage(), null, 0, 0);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
        ASREngine aSREngine = this.mEnginer;
        if (aSREngine != null) {
            aSREngine.setListener(this);
            this.mEnginer.postEvent(str, str2);
        }
    }

    @Override // com.baidu.speech.EventManager
    public void unregisterListener(EventListener eventListener) {
        this.listeners.remove(eventListener);
    }

    public EventManagerAsr(Context context) {
        this.initException = null;
        this.mcontext = context;
        try {
            this.mEnginer = new ASREngine(context);
            this.mMessageQueue.clear();
        } catch (Exception e11) {
            e11.printStackTrace();
            this.initException = e11;
        }
    }
}
