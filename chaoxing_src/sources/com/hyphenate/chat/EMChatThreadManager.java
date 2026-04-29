package com.hyphenate.chat;

import com.hyphenate.EMCallBack;
import com.hyphenate.EMChatThreadChangeListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMChatThreadEvent;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAThreadInfo;
import com.hyphenate.chat.adapter.EMAThreadManager;
import com.hyphenate.chat.adapter.EMAThreadManagerListener;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMChatThreadManager {
    private static String TAG = "EMChatThreadManager";
    EMAThreadManager emaObject;
    EMClient mClient;
    private EMAThreadManagerListener listenerImpl = new EMAThreadManagerListener() { // from class: com.hyphenate.chat.EMChatThreadManager.12
        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onLeaveThread(EMAThreadInfo eMAThreadInfo, int i11) {
            synchronized (EMChatThreadManager.this.threadChangeListeners) {
                try {
                    for (EMChatThreadChangeListener eMChatThreadChangeListener : EMChatThreadManager.this.threadChangeListeners) {
                        try {
                            if (i11 == EMAThreadInfo.LeaveReason.BE_KICKED.ordinal()) {
                                eMChatThreadChangeListener.onChatThreadUserRemoved(new EMChatThreadEvent(eMAThreadInfo));
                            } else {
                                eMChatThreadChangeListener.onChatThreadDestroyed(new EMChatThreadEvent(eMAThreadInfo));
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onThreadNotifyChange(EMAThreadInfo eMAThreadInfo) {
            synchronized (EMChatThreadManager.this.threadChangeListeners) {
                try {
                    for (EMChatThreadChangeListener eMChatThreadChangeListener : EMChatThreadManager.this.threadChangeListeners) {
                        try {
                            int i11 = C2796913.$SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[eMAThreadInfo.getType().ordinal()];
                            if (i11 == 1) {
                                eMChatThreadChangeListener.onChatThreadCreated(new EMChatThreadEvent(eMAThreadInfo));
                            } else if (i11 == 2 || i11 == 3) {
                                eMChatThreadChangeListener.onChatThreadUpdated(new EMChatThreadEvent(eMAThreadInfo));
                            } else if (i11 == 4) {
                                eMChatThreadChangeListener.onChatThreadDestroyed(new EMChatThreadEvent(eMAThreadInfo));
                            }
                        } catch (Exception e11) {
                            EMLog.m113211e(EMChatThreadManager.TAG, e11.getMessage());
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onMemberExited(EMAThreadInfo eMAThreadInfo) {
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onMemberJoined(EMAThreadInfo eMAThreadInfo) {
        }

        @Override // com.hyphenate.chat.adapter.EMAThreadManagerListener, com.hyphenate.chat.adapter.EMAThreadManagerListenerInterface
        public void onThreadNameUpdated(EMAThreadInfo eMAThreadInfo) {
        }
    };
    List<EMChatThreadChangeListener> threadChangeListeners = Collections.synchronizedList(new ArrayList());

    public void createChatThread(final String str, final String str2, final String str3, final EMValueCallBack<EMChatThread> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThread eMChatThreadCreateChatThread = EMChatThreadManager.this.createChatThread(str, str2, str3);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(eMChatThreadCreateChatThread);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "createChatThread error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void destroyChatThread(final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThreadManager.this.destroyChatThread(str);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "destroyChatThread error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getChatThreadFromServer(final String str, final EMValueCallBack<EMChatThread> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThread chatThreadFromServer = EMChatThreadManager.this.getChatThreadFromServer(str);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(chatThreadFromServer);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "getChatThreadFromServer error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getChatThreadLatestMessage(final List<String> list, final EMValueCallBack<Map<String, EMMessage>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.q
            @Override // java.lang.Runnable
            public final void run() {
                EMChatThreadManager.m112923a(this.f105614a, list, eMValueCallBack);
            }
        });
    }

    public void getChatThreadMembers(final String str, final int i11, final String str2, final EMValueCallBack<EMCursorResult<String>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult chatThreadMembers = EMChatThreadManager.this.getChatThreadMembers(str, i11, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(chatThreadMembers);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "getThreadMembers error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getChatThreadsFromServer(final String str, final int i11, final String str2, final EMValueCallBack<EMCursorResult<EMChatThread>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult chatThreadsFromServer = EMChatThreadManager.this.getChatThreadsFromServer(str, i11, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(chatThreadsFromServer);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "getThreadsFromServer error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getJoinedChatThreadsFromServer(final int i11, final String str, final EMValueCallBack<EMCursorResult<EMChatThread>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult joinedChatThreadsFromServer = EMChatThreadManager.this.getJoinedChatThreadsFromServer(i11, str);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(joinedChatThreadsFromServer);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "getJoinedThreadsFromServer error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void joinChatThread(final String str, final EMValueCallBack<EMChatThread> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThread eMChatThreadJoinChatThread = EMChatThreadManager.this.joinChatThread(str);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(eMChatThreadJoinChatThread);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "joinChatThread error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void leaveChatThread(final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThreadManager.this.leaveChatThread(str);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "leaveChatThread error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void removeMemberFromChatThread(final String str, final String str2, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThreadManager.this.removeMemberFromChatThread(str, str2);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "removeMemberFromThread error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void updateChatThreadName(final String str, final String str2, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatThreadManager.this.updateChatThreadName(str, str2);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "changeChatThreadName error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMChatThreadManager$13 */
    public static /* synthetic */ class C2796913 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE;

        static {
            int[] iArr = new int[EMChatThreadEvent.TYPE.values().length];
            $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE = iArr;
            try {
                iArr[EMChatThreadEvent.TYPE.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[EMChatThreadEvent.TYPE.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[EMChatThreadEvent.TYPE.UPDATE_MSG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMChatThreadEvent$TYPE[EMChatThreadEvent.TYPE.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMChatThread createChatThread(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAThreadInfo eMAThreadInfoCreateThread = this.emaObject.createThread(str, str2, str3, eMAError);
        handleError(eMAError);
        return new EMChatThread(eMAThreadInfoCreateThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyChatThread(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.destroyThread(str, eMAError);
        handleError(eMAError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMChatThread getChatThreadFromServer(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAThreadInfo threadFromServer = this.emaObject.getThreadFromServer(str, eMAError);
        handleError(eMAError);
        return new EMChatThread(threadFromServer);
    }

    private Map<String, EMMessage> getChatThreadLatestMessage(List<String> list) throws HyphenateException {
        EMAError eMAError = new EMAError();
        Map<String, EMAMessage> threadsLatestMessage = this.emaObject.getThreadsLatestMessage(list, eMAError);
        handleError(eMAError);
        HashMap map = new HashMap();
        for (Map.Entry<String, EMAMessage> entry : threadsLatestMessage.entrySet()) {
            map.put(entry.getKey(), new EMMessage(entry.getValue()));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<String> getChatThreadMembers(String str, int i11, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<String> eMCursorResultFetchThreadMembers = this.emaObject.fetchThreadMembers(str, i11, str2, eMAError);
        handleError(eMAError);
        return eMCursorResultFetchThreadMembers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<EMChatThread> getChatThreadsFromServer(String str, int i11, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAThreadInfo> threadsFromServer = this.emaObject.getThreadsFromServer(str, i11, str2, eMAError);
        handleError(eMAError);
        EMCursorResult<EMChatThread> eMCursorResult = new EMCursorResult<>();
        ArrayList arrayList = new ArrayList();
        List list = (List) threadsFromServer.getData();
        for (int i12 = 0; i12 < list.size(); i12++) {
            arrayList.add(new EMChatThread((EMAThreadInfo) list.get(i12)));
        }
        eMCursorResult.setData(arrayList);
        eMCursorResult.setCursor(threadsFromServer.getCursor());
        return eMCursorResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<EMChatThread> getJoinedChatThreadsFromServer(int i11, String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAThreadInfo> joinedThreadsFromServer = this.emaObject.getJoinedThreadsFromServer(i11, str, eMAError);
        handleError(eMAError);
        EMCursorResult<EMChatThread> eMCursorResult = new EMCursorResult<>();
        ArrayList arrayList = new ArrayList();
        List list = (List) joinedThreadsFromServer.getData();
        for (int i12 = 0; i12 < list.size(); i12++) {
            arrayList.add(new EMChatThread((EMAThreadInfo) list.get(i12)));
        }
        eMCursorResult.setData(arrayList);
        eMCursorResult.setCursor(joinedThreadsFromServer.getCursor());
        return eMCursorResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMChatThread joinChatThread(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAThreadInfo eMAThreadInfoJoinThread = this.emaObject.joinThread(str, eMAError);
        handleError(eMAError);
        return new EMChatThread(eMAThreadInfoJoinThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void leaveChatThread(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.leaveThread(str, eMAError);
        handleError(eMAError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMemberFromChatThread(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.removeMemberFromThread(str, str2, eMAError);
        handleError(eMAError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateChatThreadName(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.updateChatThreadName(str, str2, eMAError);
        handleError(eMAError);
    }

    public void addChatThreadChangeListener(EMChatThreadChangeListener eMChatThreadChangeListener) {
        if (eMChatThreadChangeListener == null || this.threadChangeListeners.contains(eMChatThreadChangeListener)) {
            return;
        }
        this.threadChangeListeners.add(eMChatThreadChangeListener);
    }

    public void removeChatThreadChangeListener(EMChatThreadChangeListener eMChatThreadChangeListener) {
        if (eMChatThreadChangeListener == null || !this.threadChangeListeners.contains(eMChatThreadChangeListener)) {
            return;
        }
        this.threadChangeListeners.remove(eMChatThreadChangeListener);
    }

    public EMChatThreadManager(EMClient eMClient, EMAThreadManager eMAThreadManager) {
        this.emaObject = eMAThreadManager;
        this.mClient = eMClient;
        this.emaObject.addListener(this.listenerImpl);
        EMClient.getInstance().chatManager();
    }

    /* renamed from: a */
    public static /* synthetic */ void m112923a(EMChatThreadManager eMChatThreadManager, List list, EMValueCallBack eMValueCallBack) {
        eMChatThreadManager.getClass();
        try {
            Map<String, EMMessage> chatThreadLatestMessage = eMChatThreadManager.getChatThreadLatestMessage(list);
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(chatThreadLatestMessage);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    private void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() == 0) {
        } else {
            throw new HyphenateException(eMAError);
        }
    }

    public void getJoinedChatThreadsFromServer(final String str, final int i11, final String str2, final EMValueCallBack<EMCursorResult<EMChatThread>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatThreadManager.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult joinedChatThreadsFromServer = EMChatThreadManager.this.getJoinedChatThreadsFromServer(str, i11, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(joinedChatThreadsFromServer);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 == null) {
                        EMLog.m113211e(EMChatThreadManager.TAG, "getJoinedThreadsFromServer error: " + e11.getErrorCode() + " " + e11.getDescription());
                    } else {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EMCursorResult<EMChatThread> getJoinedChatThreadsFromServer(String str, int i11, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAThreadInfo> joinedThreadsFromServer = this.emaObject.getJoinedThreadsFromServer(str, i11, str2, eMAError);
        handleError(eMAError);
        EMCursorResult<EMChatThread> eMCursorResult = new EMCursorResult<>();
        ArrayList arrayList = new ArrayList();
        List list = (List) joinedThreadsFromServer.getData();
        for (int i12 = 0; i12 < list.size(); i12++) {
            arrayList.add(new EMChatThread((EMAThreadInfo) list.get(i12)));
        }
        eMCursorResult.setData(arrayList);
        eMCursorResult.setCursor(joinedThreadsFromServer.getCursor());
        return eMCursorResult;
    }
}
