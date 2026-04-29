package com.hyphenate.chat;

import com.hyphenate.EMCallBack;
import com.hyphenate.EMPresenceListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAPresence;
import com.hyphenate.chat.adapter.EMAPresenceManager;
import com.hyphenate.chat.adapter.EMAPresenceManagerListener;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMPresenceManager {
    EMAPresenceManager emaObject;
    private EMAPresenceManagerListener listenerImpl;
    private final String TAG = getClass().getSimpleName();
    private List<EMPresenceListener> listeners = new CopyOnWriteArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public List<EMPresence> convertToEMPresence(List<EMAPresence> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(new EMPresence(list.get(i11)));
        }
        return arrayList;
    }

    public void addListener(EMPresenceListener eMPresenceListener) {
        if (this.listeners.contains(eMPresenceListener)) {
            return;
        }
        this.listeners.add(eMPresenceListener);
    }

    public void clearListeners() {
        this.listeners.clear();
    }

    public void removeListener(EMPresenceListener eMPresenceListener) {
        if (eMPresenceListener != null) {
            this.listeners.remove(eMPresenceListener);
        }
    }

    public EMPresenceManager(EMAPresenceManager eMAPresenceManager) {
        EMAPresenceManagerListener eMAPresenceManagerListener = new EMAPresenceManagerListener() { // from class: com.hyphenate.chat.EMPresenceManager.1
            @Override // com.hyphenate.chat.adapter.EMAPresenceManagerListener, com.hyphenate.chat.adapter.EMAPresenceManagerListenerInterface
            public void onPresenceUpdated(List<EMAPresence> list) {
                synchronized (EMPresenceManager.this.listeners) {
                    Iterator it = EMPresenceManager.this.listeners.iterator();
                    while (it.hasNext()) {
                        try {
                            ((EMPresenceListener) it.next()).onPresenceUpdated(EMPresenceManager.this.convertToEMPresence(list));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            EMLog.m113211e(EMPresenceManager.this.TAG, "EMPresenceManager->listenerImpl:onPresenceUpdated() Error:" + e11.getMessage());
                        }
                    }
                }
            }
        };
        this.listenerImpl = eMAPresenceManagerListener;
        this.emaObject = eMAPresenceManager;
        eMAPresenceManager.addListener(eMAPresenceManagerListener);
    }

    public void fetchPresenceStatus(final List<String> list, final EMValueCallBack<List<EMPresence>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAError = new EMAError();
                List<EMAPresence> listFetchPresenceStatus = EMPresenceManager.this.emaObject.fetchPresenceStatus(list, eMAError);
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(EMPresenceManager.this.convertToEMPresence(listFetchPresenceStatus));
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void fetchSubscribedMembers(final int i11, final int i12, final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAError = new EMAError();
                List<String> listFetchSubscribedMembers = EMPresenceManager.this.emaObject.fetchSubscribedMembers(i11, i12, eMAError);
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(listFetchSubscribedMembers);
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void publishPresence(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAError = new EMAError();
                EMPresenceManager.this.emaObject.publishPresence(str, eMAError);
                if (eMAError.errCode() == 0) {
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void subscribePresences(final List<String> list, final long j11, final EMValueCallBack<List<EMPresence>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAError = new EMAError();
                List<EMAPresence> listSubscribePresences = EMPresenceManager.this.emaObject.subscribePresences(list, j11, eMAError);
                if (eMAError.errCode() == 0) {
                    eMValueCallBack.onSuccess(EMPresenceManager.this.convertToEMPresence(listSubscribePresences));
                } else {
                    eMValueCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void unsubscribePresences(final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPresenceManager.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAError = new EMAError();
                EMPresenceManager.this.emaObject.unsubscribePresences(list, eMAError);
                if (eMAError.errCode() == 0) {
                    eMCallBack.onSuccess();
                } else {
                    eMCallBack.onError(eMAError.errCode(), eMAError.errMsg());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
