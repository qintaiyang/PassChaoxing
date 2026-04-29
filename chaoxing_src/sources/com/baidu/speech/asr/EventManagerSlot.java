package com.baidu.speech.asr;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.speech.EventListener;
import com.baidu.speech.EventManager;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EventManagerSlot implements EventManager {
    private Context mContext;
    private SlotControl mSlotControl;
    private ArrayList<EventListener> listeners = new ArrayList<>();
    private Handler mHandler = new Handler(Looper.getMainLooper());

    @Override // com.baidu.speech.EventManager
    public void registerListener(EventListener eventListener) {
        if (eventListener != null) {
            this.listeners.add(eventListener);
        }
    }

    @Override // com.baidu.speech.EventManager
    public void unregisterListener(EventListener eventListener) {
        this.listeners.remove(eventListener);
    }

    public EventManagerSlot(Context context) {
        this.mContext = context;
        try {
            this.mSlotControl = new SlotControl(this.mContext);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.baidu.speech.EventManager
    public void send(String str, String str2, byte[] bArr, int i11, int i12) {
        SlotControl slotControl;
        if (!TextUtils.isEmpty(str) && (slotControl = this.mSlotControl) != null) {
            slotControl.setListener(new EventListener() { // from class: com.baidu.speech.asr.EventManagerSlot.1
                @Override // com.baidu.speech.EventListener
                public void onEvent(final String str3, final String str4, final byte[] bArr2, final int i13, final int i14) {
                    synchronized (EventManagerSlot.this.listeners) {
                        try {
                            Iterator it = EventManagerSlot.this.listeners.iterator();
                            while (it.hasNext()) {
                                final EventListener eventListener = (EventListener) it.next();
                                EventManagerSlot.this.mHandler.post(new Runnable() { // from class: com.baidu.speech.asr.EventManagerSlot.1.1
                                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NBSRunnableInstrumentation.preRunMethod(this);
                                        EventListener eventListener2 = eventListener;
                                        if (eventListener2 != null) {
                                            eventListener2.onEvent(str3, str4, bArr2, i13, i14);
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
            this.mSlotControl.postEvent(str, str2);
        }
    }
}
