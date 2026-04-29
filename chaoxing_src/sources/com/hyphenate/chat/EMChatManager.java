package com.hyphenate.chat;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.huawei.hms.support.api.push.PushException;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMConversationListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.chat.adapter.EMAChatManager;
import com.hyphenate.chat.adapter.EMAChatManagerListener;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.EMAConversationFilter;
import com.hyphenate.chat.adapter.EMACustomConversationFilter;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAFetchMessageOption;
import com.hyphenate.chat.adapter.EMAGroupReadAck;
import com.hyphenate.chat.adapter.EMAMessageReaction;
import com.hyphenate.chat.adapter.EMAMessageReactionChange;
import com.hyphenate.chat.adapter.EMAReactionManager;
import com.hyphenate.chat.adapter.EMAReactionManagerListener;
import com.hyphenate.chat.adapter.EMARecallTuple;
import com.hyphenate.chat.adapter.message.EMAFileMessageBody;
import com.hyphenate.chat.adapter.message.EMAImageMessageBody;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.chat.adapter.message.EMAMessageBody;
import com.hyphenate.chat.adapter.message.EMAMessagePinInfo;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.notification.core.C28159b;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.ImageUtils;
import com.hyphenate.util.PathUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import p638hy.C33716a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMChatManager {
    private static final String INTERNAL_ACTION_PREFIX = "em_";
    private static final int LIST_SIZE = 512;
    private static final String TAG = "EMChatManager";
    EMAChatManager emaObject;
    EMAReactionManager emaReactionObject;
    EMClient mClient;
    Map<String, EMConversation.MessageCache> caches = new Hashtable();
    private List<EMMessageListener> messageListeners = new CopyOnWriteArrayList();
    private List<EMConversationListener> conversationListeners = Collections.synchronizedList(new ArrayList());
    EMAChatManagerListener chatManagerListenerImpl = new EMAChatManagerListener() { // from class: com.hyphenate.chat.EMChatManager.1
        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessageAttachmentsStatusChanged(EMAMessage eMAMessage, EMAError eMAError) {
            try {
                EMMessage eMMessage = new EMMessage(eMAMessage);
                Iterator it = EMChatManager.this.messageListeners.iterator();
                while (it.hasNext()) {
                    ((EMMessageListener) it.next()).onMessageChanged(eMMessage, null);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessageContentChanged(final EMAMessage eMAMessage, final String str, final long j11) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.13
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMMessage eMMessage = new EMMessage(eMAMessage);
                    EMConversation conversation = EMChatManager.this.getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getFrom(), eMMessage.getChatType()), false);
                    if (conversation != null) {
                        if (eMMessage.getType() != EMMessage.Type.CMD) {
                            conversation.getCache().removeMessage(eMMessage.getMsgId());
                            conversation.getCache().addMessage(eMMessage);
                        }
                    } else {
                        EMLog.m113210d(EMChatManager.TAG, "onMessageContentChanged:no conversation");
                    }
                    for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                        try {
                            EMLog.m113210d(EMChatManager.TAG, "onMessageContentChanged： " + eMMessageListener);
                            eMMessageListener.onMessageContentChanged(eMMessage, str, j11);
                        } catch (Exception e11) {
                            EMLog.m113210d(EMChatManager.TAG, "onMessageContentChanged has problem: " + e11.getMessage());
                            e11.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessageIdChanged(String str, String str2, String str3) {
            EMAMessage message = EMChatManager.this.emaObject.getMessage(str3);
            if (message != null) {
                EMChatManager.this.deleteImageScaledPath(message);
            }
            EMConversation conversation = EMChatManager.this.getConversation(str);
            if (conversation != null) {
                conversation.getCache().replaceMsgId(str2, str3);
            }
            EMMessage message2 = EMChatManager.this.getMessage(str3);
            if (message2 == null || !message2.isContentReplaced()) {
                return;
            }
            message2.body = null;
            message2.getBody();
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessagePinChanged(final String str, final String str2, final int i11, final EMAMessagePinInfo eMAMessagePinInfo) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.14
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onMessagePinChanged");
                    Iterator it = EMChatManager.this.messageListeners.iterator();
                    while (it.hasNext()) {
                        try {
                            ((EMMessageListener) it.next()).onMessagePinChanged(str, str2, EMMessagePinInfo.PinOperation.values()[i11], new EMMessagePinInfo(eMAMessagePinInfo));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onMessageStatusChanged(final EMAMessage eMAMessage, EMAError eMAError) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        EMMessage eMMessage = new EMMessage(eMAMessage);
                        Iterator it = EMChatManager.this.messageListeners.iterator();
                        while (it.hasNext()) {
                            ((EMMessageListener) it.next()).onMessageChanged(eMMessage, null);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveCmdMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new EMMessage((EMAMessage) it.next()));
                    }
                    try {
                        Iterator it2 = EMChatManager.this.messageListeners.iterator();
                        while (it2.hasNext()) {
                            ((EMMessageListener) it2.next()).onCmdMessageReceived(arrayList);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveHasDeliveredAcks(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.7
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new EMMessage((EMAMessage) it.next()));
                    }
                    try {
                        Iterator it2 = EMChatManager.this.messageListeners.iterator();
                        while (it2.hasNext()) {
                            ((EMMessageListener) it2.next()).onMessageDelivered(arrayList);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveHasReadAcks(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.6
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new EMMessage((EMAMessage) it.next()));
                    }
                    try {
                        Iterator it2 = EMChatManager.this.messageListeners.iterator();
                        while (it2.hasNext()) {
                            ((EMMessageListener) it2.next()).onMessageRead(arrayList);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ArrayList<EMMessage> arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new EMMessage((EMAMessage) it.next()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (EMMessage eMMessage : arrayList) {
                        EMConversation conversation = EMChatManager.this.getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getFrom(), eMMessage.getChatType()), false);
                        if (conversation == null) {
                            EMLog.m113210d(EMChatManager.TAG, "no conversation");
                        } else {
                            if (eMMessage.getType() != EMMessage.Type.CMD && !eMMessage.isBroadcast()) {
                                conversation.getCache().addMessage(eMMessage);
                            }
                            arrayList2.add(eMMessage);
                        }
                    }
                    if (arrayList2.size() <= 0) {
                        EMLog.m113210d(EMChatManager.TAG, "no remainingMsgs");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                        try {
                            EMLog.m113210d(EMChatManager.TAG, "onMessageReceived： " + eMMessageListener);
                            eMMessageListener.onMessageReceived(arrayList2);
                        } catch (Exception e11) {
                            EMLog.m113210d(EMChatManager.TAG, "onMessageReceived has problem: " + e11.getMessage());
                            e11.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceivePrivateMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.10
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onPrivateMessages");
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C28159b.m113142a().m113154a(new EMMessage((EMAMessage) it.next()));
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveReadAckForConversation(final String str, final String str2) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.8
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    EMConversation conversation;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onReceiveConversationHasReadAcks");
                    synchronized (EMChatManager.this.conversationListeners) {
                        try {
                            if (!TextUtils.equals(str, EMClient.getInstance().getCurrentUser()) && (conversation = EMClient.getInstance().chatManager().getConversation(str)) != null) {
                                conversation.loadMoreMsgFromDB(null, conversation.getAllMessages().size());
                            }
                            try {
                                Iterator it = EMChatManager.this.conversationListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConversationListener) it.next()).onConversationRead(str, str2);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveReadAcksForGroupMessage(final List<EMAGroupReadAck> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.11
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onReceiveReadAcksForGroupMessage");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new EMGroupReadAck((EMAGroupReadAck) it.next()));
                    }
                    try {
                        Iterator it2 = EMChatManager.this.messageListeners.iterator();
                        while (it2.hasNext()) {
                            ((EMMessageListener) it2.next()).onGroupMessageRead(arrayList);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveRecallMessages(final List<EMAMessage> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ArrayList arrayList = new ArrayList();
                    for (EMAMessage eMAMessage : list) {
                        arrayList.add(new EMMessage(eMAMessage));
                        EMChatManager.this.getConversation(eMAMessage.conversationId()).getCache().removeMessage(eMAMessage.msgId());
                    }
                    try {
                        Iterator it = EMChatManager.this.messageListeners.iterator();
                        while (it.hasNext()) {
                            ((EMMessageListener) it.next()).onMessageRecalled(arrayList);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onReceiveRecallMessagesWithExt(final List<EMARecallTuple> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (EMARecallTuple eMARecallTuple : list) {
                            String recallBy = eMARecallTuple.getRecallBy();
                            String recallMessageId = eMARecallTuple.getRecallMessageId();
                            String recallExt = eMARecallTuple.getRecallExt();
                            EMMessage recallMessage = eMARecallTuple.getRecallMessage();
                            String conversationId = eMARecallTuple.getConversationId();
                            if (recallMessage != null) {
                                arrayList2.add(recallMessage);
                                EMChatManager.this.getConversation(recallMessage.conversationId()).getCache().removeMessage(recallMessage.getMsgId());
                            }
                            arrayList.add(new EMRecallMessageInfo(recallBy, recallMessageId, recallMessage, recallExt, conversationId));
                        }
                        try {
                            for (EMMessageListener eMMessageListener : EMChatManager.this.messageListeners) {
                                eMMessageListener.onMessageRecalledWithExt(arrayList);
                                eMMessageListener.onMessageRecalled(arrayList2);
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onUpdateConversationList(List<EMAConversation> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.9
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onUpdateConversationList");
                    synchronized (EMChatManager.this.conversationListeners) {
                        try {
                            try {
                                Iterator it = EMChatManager.this.conversationListeners.iterator();
                                while (it.hasNext()) {
                                    ((EMConversationListener) it.next()).onConversationUpdate();
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        } catch (Throwable th2) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }

        @Override // com.hyphenate.chat.adapter.EMAChatManagerListener, com.hyphenate.chat.adapter.EMAChatManagerListenerInterface
        public void onUpdateGroupAcks() {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.1.12
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onUpdateGroupAcks");
                    try {
                        Iterator it = EMChatManager.this.messageListeners.iterator();
                        while (it.hasNext()) {
                            ((EMMessageListener) it.next()).onReadAckForGroupMessageUpdated();
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    };
    EMAReactionManagerListener mReactionManagerListenerImpl = new EMAReactionManagerListener() { // from class: com.hyphenate.chat.EMChatManager.2
        @Override // com.hyphenate.chat.adapter.EMAReactionManagerListener, com.hyphenate.chat.adapter.EMAReactionManagerListenerInterface
        public void onMessageReactionDidChange(final List<EMAMessageReactionChange> list) {
            EMChatManager.this.mClient.executeOnMainQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.2.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EMLog.m113210d(EMChatManager.TAG, "onMessageReactionDidChange");
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new EMMessageReactionChange((EMAMessageReactionChange) it.next()));
                    }
                    Iterator it2 = EMChatManager.this.messageListeners.iterator();
                    while (it2.hasNext()) {
                        try {
                            ((EMMessageListener) it2.next()).onReactionChanged(arrayList);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    };

    public EMChatManager() {
    }

    @Deprecated
    public void asyncFetchConversationsFromServer(final EMValueCallBack<Map<String, EMConversation>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Map<String, EMConversation> mapFetchConversationsFromServer = EMChatManager.this.fetchConversationsFromServer();
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(mapFetchConversationsFromServer);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public void asyncFetchHistoryMessage(final String str, final EMConversation.EMConversationType eMConversationType, final int i11, final String str2, final EMValueCallBack<EMCursorResult<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult<EMMessage> eMCursorResultFetchHistoryMessages = EMChatManager.this.fetchHistoryMessages(str, eMConversationType, i11, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(eMCursorResultFetchHistoryMessages);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncRecallMessage(final EMMessage eMMessage, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatManager.this.recallMessage(eMMessage);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void clearCaches(String str, long j11) {
        if (!this.caches.containsKey(str) || this.caches.get(str) == null || this.caches.get(str).getAllMessages().size() <= 0) {
            return;
        }
        for (EMMessage eMMessage : this.caches.get(str).getAllMessages()) {
            if (eMMessage.getMsgTime() <= j11) {
                this.caches.get(str).removeMessage(eMMessage.getMsgId());
            }
        }
    }

    @Deprecated
    public Map<String, EMConversation> fetchConversationsFromServer() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMAConversation> listFetchConversationsFromServer = this.emaObject.fetchConversationsFromServer(eMAError);
        handleError(eMAError);
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : listFetchConversationsFromServer) {
            EMConversation eMConversation = new EMConversation(eMAConversation);
            EMAMessage eMAMessageLatestMessage = eMAConversation.latestMessage();
            if (eMAMessageLatestMessage != null) {
                eMConversation.insertMessage(new EMMessage(eMAMessageLatestMessage));
            }
            hashtable.put(eMAConversation.conversationId(), eMConversation);
        }
        return hashtable;
    }

    @Deprecated
    public EMCursorResult<EMMessage> fetchHistoryMessages(String str, EMConversation.EMConversationType eMConversationType, int i11, String str2) throws HyphenateException {
        return fetchHistoryMessages(str, eMConversationType, i11, str2, EMConversation.EMSearchDirection.UP);
    }

    public EMConversation getConversation(String str) {
        EMAConversation eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHAT, false, false);
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.GROUPCHAT, false, false);
        }
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.GROUPCHAT, false, true);
        }
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHATROOM, false, false);
        }
        if (eMAConversationConversationWithType == null) {
            eMAConversationConversationWithType = this.emaObject.conversationWithType(str, EMAConversation.EMAConversationType.CHATROOM, false, true);
        }
        if (eMAConversationConversationWithType == null) {
            return null;
        }
        return new EMConversation(eMAConversationConversationWithType);
    }

    public EMMessage getMessage(String str) {
        synchronized (this.caches) {
            try {
                Iterator<EMConversation.MessageCache> it = this.caches.values().iterator();
                while (it.hasNext()) {
                    EMMessage message = it.next().getMessage(str);
                    if (message != null) {
                        return message;
                    }
                }
                EMAMessage message2 = this.emaObject.getMessage(str);
                if (message2 == null) {
                    return null;
                }
                return new EMMessage(message2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void importMessages(List<EMMessage> list) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<EMMessage> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((EMAMessage) it.next().emaObject);
            }
            EMClient.getInstance().getChatConfigPrivate().m112977c(arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void loadAllConversationsFromDB() {
        this.emaObject.loadAllConversationsFromDB();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void recallMessage(EMMessage eMMessage) throws HyphenateException {
        EMAError eMAError = new EMAError();
        if (eMMessage == null) {
            throw new HyphenateException(500, "The message was not found");
        }
        this.emaObject.recallMessage((EMAMessage) eMMessage.emaObject, "", eMAError);
        handleError(eMAError);
        EMConversation conversation = getConversation(eMMessage.getTo(), EMConversation.msgType2ConversationType(eMMessage.getMsgId(), eMMessage.getChatType()), true, eMMessage.isChatThreadMessage());
        if (conversation != null) {
            conversation.getCache().removeMessage(eMMessage.getMsgId());
        }
    }

    public void removeMessagesFromServer(final String str, final EMConversation.EMConversationType eMConversationType, final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.19
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAErrorDeleteRoamMsgFromServerById = EMChatManager.this.emaObject.deleteRoamMsgFromServerById(str, eMConversationType, list);
                if (eMAErrorDeleteRoamMsgFromServerById.errCode() == 0) {
                    EMChatManager.this.clearCaches(str, list);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } else {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(eMAErrorDeleteRoamMsgFromServerById.errCode(), eMAErrorDeleteRoamMsgFromServerById.errMsg());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public List<EMMessage> searchMsgFromDB(@NonNull EMMessage.Type type, long j11, int i11, String str, EMConversation.EMSearchDirection eMSearchDirection) {
        return searchMsgFromDB(EnumSet.of(type), j11, i11, str, eMSearchDirection);
    }

    public void setVoiceMessageListened(EMMessage eMMessage) {
        eMMessage.setListened(true);
        updateMessage(eMMessage);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMChatManager$21 */
    public static /* synthetic */ class C2791521 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType;
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$ChatType;

        static {
            int[] iArr = new int[EMMessage.ChatType.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$ChatType = iArr;
            try {
                iArr[EMMessage.ChatType.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.GroupChat.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.ChatRoom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[EMConversation.EMConversationType.values().length];
            $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType = iArr2;
            try {
                iArr2[EMConversation.EMConversationType.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[EMConversation.EMConversationType.GroupChat.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[EMConversation.EMConversationType.ChatRoom.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void checkContentAttachmentExist(EMMessage eMMessage) {
        String str;
        List<EMAMessageBody> listBodies = ((EMAMessage) eMMessage.emaObject).bodies();
        if (listBodies == null || listBodies.isEmpty()) {
            return;
        }
        for (EMAMessageBody eMAMessageBody : listBodies) {
            int iType = eMAMessageBody.type();
            if (iType == 1 || iType == 2 || iType == 4 || iType == 5) {
                EMAFileMessageBody eMAFileMessageBody = (EMAFileMessageBody) eMAMessageBody;
                String localUrl = eMAFileMessageBody.getLocalUrl();
                EMLog.m113210d(TAG, "download before check path = " + localUrl);
                if (!TextUtils.isEmpty(localUrl)) {
                    if (!localUrl.contains("/Android/data/" + this.mClient.getContext().getPackageName() + "/")) {
                    }
                }
                String strDisplayName = eMAFileMessageBody.displayName();
                int iType2 = eMAMessageBody.type();
                if (iType2 == 1) {
                    str = PathUtil.getInstance().getImagePath() + File.separator + strDisplayName;
                } else if (iType2 == 2) {
                    str = PathUtil.getInstance().getVideoPath() + File.separator + strDisplayName;
                } else if (iType2 == 4) {
                    str = PathUtil.getInstance().getVoicePath() + File.separator + strDisplayName;
                } else if (iType2 != 5) {
                    str = null;
                } else {
                    str = PathUtil.getInstance().getFilePath() + File.separator + strDisplayName;
                }
                if (!TextUtils.isEmpty(str)) {
                    eMAFileMessageBody.setLocalPath(str);
                    updateMessage(eMMessage);
                    EMLog.m113210d(TAG, "download:create new path , path is " + str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void deleteImageScaledPath(EMAMessage eMAMessage) {
        if (eMAMessage != null && eMAMessage.bodies().size() > 0) {
            EMAMessageBody eMAMessageBody = eMAMessage.bodies().get(0);
            if (eMAMessageBody instanceof EMAImageMessageBody) {
                EMAImageMessageBody eMAImageMessageBody = (EMAImageMessageBody) eMAMessageBody;
                String originalLocalPath = eMAImageMessageBody.getOriginalLocalPath();
                if (EMFileHelper.getInstance().isFileExist(originalLocalPath)) {
                    String localUrl = eMAImageMessageBody.getLocalUrl();
                    EMLog.m113210d(TAG, "origin: + " + originalLocalPath + ", scale:" + localUrl);
                    if (localUrl != null && !localUrl.equals(originalLocalPath)) {
                        EMLog.m113210d(TAG, "Deleted the scale image file: " + EMFileHelper.getInstance().deletePrivateFile(localUrl) + " the scale image file path: " + localUrl);
                    }
                    eMAImageMessageBody.setLocalPath(originalLocalPath);
                    EMConversation conversation = getConversation(eMAMessage.conversationId());
                    if (conversation != null) {
                        ((EMAConversation) conversation.emaObject).updateMessage(eMAMessage);
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m112916j(EMChatManager eMChatManager, EMCustomConversationFilter eMCustomConversationFilter, boolean z11, EMValueCallBack eMValueCallBack) {
        EMACustomConversationFilter eMACustomConversationFilter;
        if (eMCustomConversationFilter != null) {
            eMChatManager.getClass();
            eMACustomConversationFilter = new EMACustomConversationFilter(eMCustomConversationFilter);
        } else {
            eMACustomConversationFilter = null;
        }
        List<EMAConversation> listLoadConversationsWithFilter = eMChatManager.emaObject.loadConversationsWithFilter(eMACustomConversationFilter, z11);
        ArrayList arrayList = new ArrayList();
        Iterator<EMAConversation> it = listLoadConversationsWithFilter.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMConversation(it.next()));
        }
        if (eMValueCallBack != null) {
            eMValueCallBack.onSuccess(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageSendCallback(final EMMessage eMMessage, final EMConversation eMConversation, final String str) {
        if (eMMessage == null) {
            return;
        }
        eMMessage.setInnerCallback(new EMCallBack() { // from class: com.hyphenate.chat.EMChatManager.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                EMChatManager.this.deleteImageScaledPath((EMAMessage) eMMessage.emaObject);
                EMConversation eMConversation2 = eMConversation;
                if (eMConversation2 != null) {
                    eMConversation2.getCache().replaceMsgId(str, eMMessage.getMsgId());
                }
            }

            @Override // com.hyphenate.EMCallBack
            public /* synthetic */ void onProgress(int i11, String str2) {
                C33716a.m136556a(this, i11, str2);
            }

            @Override // com.hyphenate.EMCallBack
            public void onError(int i11, String str2) {
            }
        });
    }

    public void ackConversationRead(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.sendReadAckForConversation(str, eMAError);
        handleError(eMAError);
    }

    public void addConversationListener(EMConversationListener eMConversationListener) {
        if (this.conversationListeners.contains(eMConversationListener)) {
            return;
        }
        this.conversationListeners.add(eMConversationListener);
    }

    public void addMessageListener(EMMessageListener eMMessageListener) {
        if (eMMessageListener == null) {
            EMLog.m113210d(TAG, "addMessageListener: listener is null");
            return;
        }
        if (this.messageListeners.contains(eMMessageListener)) {
            return;
        }
        EMLog.m113210d(TAG, "add message listener: " + eMMessageListener);
        this.messageListeners.add(eMMessageListener);
    }

    public void addReaction(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaReactionObject.addReaction(str, str2, eMAError);
        handleError(eMAError);
    }

    public void asyncAddConversationMark(@NonNull final List<String> list, @NonNull final EMConversation.EMMarkType eMMarkType, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.j
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112914h(this.f105585a, list, eMMarkType, eMCallBack);
            }
        });
    }

    public void asyncDeleteAllMsgsAndConversations(final boolean z11, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.e
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112922p(this.f105563a, z11, eMCallBack);
            }
        });
    }

    @Deprecated
    public void asyncFetchConversationsFromServer(final int i11, final int i12, final EMValueCallBack<Map<String, EMConversation>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Map<String, EMConversation> mapFetchConversationsFromServer = EMChatManager.this.fetchConversationsFromServer(i11, i12);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(mapFetchConversationsFromServer);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public void asyncFetchHistoryMessage(final String str, final EMConversation.EMConversationType eMConversationType, final int i11, final String str2, final EMConversation.EMSearchDirection eMSearchDirection, final EMValueCallBack<EMCursorResult<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult<EMMessage> eMCursorResultFetchHistoryMessages = EMChatManager.this.fetchHistoryMessages(str, eMConversationType, i11, str2, eMSearchDirection);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(eMCursorResultFetchHistoryMessages);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchPinnedConversationsFromServer(final int i11, final String str, final EMValueCallBack<EMCursorResult<EMConversation>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.a
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112918l(this.f105500a, i11, str, eMValueCallBack);
            }
        });
    }

    public void asyncFilterConversationsFromDB(final EMCustomConversationFilter eMCustomConversationFilter, final boolean z11, final EMValueCallBack<List<EMConversation>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.l
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112916j(this.f105593a, eMCustomConversationFilter, z11, eMValueCallBack);
            }
        });
    }

    public void asyncGetConversationsFromServerWithCursor(@NonNull final String str, @NonNull final EMConversationFilter eMConversationFilter, final EMValueCallBack<EMCursorResult<EMConversation>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.n
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112915i(this.f105601a, str, eMConversationFilter, eMValueCallBack);
            }
        });
    }

    public void asyncGetPinnedMessagesFromServer(@NonNull final String str, final EMValueCallBack<List<EMMessage>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.d
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112921o(this.f105560a, str, eMValueCallBack);
            }
        });
    }

    public void asyncPinConversation(final String str, final boolean z11, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.b
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112908b(this.f105509a, str, z11, eMCallBack);
            }
        });
    }

    public void asyncPinMessage(@NonNull final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.c
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112909c(this.f105517a, str, eMCallBack);
            }
        });
    }

    public void asyncRecallMessage(final EMMessage eMMessage, final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatManager.this.recallMessage(eMMessage, str);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncRemoveConversationMark(@NonNull final List<String> list, @NonNull final EMConversation.EMMarkType eMMarkType, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.f
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112919m(this.f105569a, list, eMMarkType, eMCallBack);
            }
        });
    }

    public void asyncUnPinMessage(@NonNull final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.p
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112911e(this.f105611a, str, eMCallBack);
            }
        });
    }

    public void cleanConversationsMemoryCache() {
        this.emaObject.cleanConversationsMemoryCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void downloadAttachment(EMMessage eMMessage) {
        if (eMMessage == null) {
            return;
        }
        eMMessage.makeCallbackStrong();
        checkContentAttachmentExist(eMMessage);
        this.emaObject.downloadMessageAttachments((EMAMessage) eMMessage.emaObject);
    }

    public EMCursorResult<EMGroupReadAck> fetchGroupReadAcks(String str, int i11, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMGroupReadAck> eMCursorResult = new EMCursorResult<>();
        EMMessage message = getMessage(str);
        if (message.getChatType() != EMMessage.ChatType.GroupChat || !message.isNeedGroupAck()) {
            EMLog.m113211e(TAG, "not group msg or don't need ack");
            return eMCursorResult;
        }
        EMCursorResult<EMAGroupReadAck> eMCursorResultFetchGroupReadAcks = this.emaObject.fetchGroupReadAcks(str, message.conversationId(), eMAError, i11, str2);
        handleError(eMAError);
        eMCursorResult.setCursor(eMCursorResultFetchGroupReadAcks.getCursor());
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) eMCursorResultFetchGroupReadAcks.getData()).iterator();
        while (it.hasNext()) {
            arrayList.add(new EMGroupReadAck((EMAGroupReadAck) it.next()));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    @Deprecated
    public EMCursorResult<EMMessage> fetchHistoryMessages(String str, EMConversation.EMConversationType eMConversationType, int i11, String str2, EMConversation.EMSearchDirection eMSearchDirection) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAMessage> eMCursorResultFetchHistoryMessages = this.emaObject.fetchHistoryMessages(str, eMConversationType.ordinal(), i11, str2, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN, eMAError);
        handleError(eMAError);
        EMCursorResult<EMMessage> eMCursorResult = new EMCursorResult<>();
        eMCursorResult.setCursor(eMCursorResultFetchHistoryMessages.getCursor());
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) eMCursorResultFetchHistoryMessages.getData()).iterator();
        while (it.hasNext()) {
            arrayList.add(new EMMessage((EMAMessage) it.next()));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    public void fetchSupportLanguages(final EMValueCallBack<List<EMLanguage>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.17
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    ArrayList arrayList = new ArrayList();
                    EMAError eMAError = new EMAError();
                    List<List<String>> listFetchSupportLanguages = EMChatManager.this.emaObject.fetchSupportLanguages(eMAError);
                    EMChatManager.this.handleError(eMAError);
                    for (List<String> list : listFetchSupportLanguages) {
                        arrayList.add(new EMLanguage(list.get(0), list.get(1), list.get(2)));
                    }
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(arrayList);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public Map<String, EMConversation> getAllConversations() {
        List<EMAConversation> conversations = this.emaObject.getConversations();
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : conversations) {
            hashtable.put(eMAConversation.conversationId(), new EMConversation(eMAConversation));
        }
        return hashtable;
    }

    public List<EMConversation> getAllConversationsBySort() {
        List<EMAConversation> allConversationsBySort = this.emaObject.getAllConversationsBySort();
        ArrayList arrayList = new ArrayList();
        Iterator<EMAConversation> it = allConversationsBySort.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMConversation(it.next()));
        }
        return arrayList;
    }

    public List<EMConversation> getConversationsByType(EMConversation.EMConversationType eMConversationType) {
        List<EMAConversation> conversations = this.emaObject.getConversations();
        ArrayList arrayList = new ArrayList();
        for (EMAConversation eMAConversation : conversations) {
            if (eMConversationType.ordinal() == eMAConversation._getType().ordinal()) {
                arrayList.add(new EMConversation(eMAConversation));
            }
        }
        return arrayList;
    }

    public EMCursorResult<EMMessageReaction> getReactionDetail(String str, String str2, String str3, int i11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAMessageReaction> reactionDetail = this.emaReactionObject.getReactionDetail(str, str2, str3, i11, eMAError);
        handleError(eMAError);
        EMCursorResult<EMMessageReaction> eMCursorResult = new EMCursorResult<>();
        eMCursorResult.setCursor(reactionDetail.getCursor());
        if (reactionDetail.getData() != null) {
            ArrayList arrayList = new ArrayList(((List) reactionDetail.getData()).size());
            for (EMAMessageReaction eMAMessageReaction : (List) reactionDetail.getData()) {
                if (eMAMessageReaction != null) {
                    arrayList.add(new EMMessageReaction(eMAMessageReaction));
                }
            }
            eMCursorResult.setData(arrayList);
        }
        return eMCursorResult;
    }

    public Map<String, List<EMMessageReaction>> getReactionList(List<String> list, EMMessage.ChatType chatType, String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        String str2 = "chat";
        if (EMMessage.ChatType.Chat != chatType && EMMessage.ChatType.GroupChat == chatType) {
            str2 = "groupchat";
        }
        Map<String, List<EMAMessageReaction>> reactionList = this.emaReactionObject.getReactionList(list, str2, str, eMAError);
        handleError(eMAError);
        HashMap map = new HashMap(reactionList.size());
        if (reactionList.size() > 0) {
            for (Map.Entry<String, List<EMAMessageReaction>> entry : reactionList.entrySet()) {
                ArrayList arrayList = new ArrayList(entry.getValue().size());
                for (EMAMessageReaction eMAMessageReaction : entry.getValue()) {
                    if (eMAMessageReaction != null) {
                        arrayList.add(new EMMessageReaction(eMAMessageReaction));
                    }
                }
                map.put(entry.getKey(), arrayList);
            }
        }
        return map;
    }

    public int getUnreadMessageCount() {
        int iUnreadMessagesCount = 0;
        for (EMAConversation eMAConversation : this.emaObject.getConversations()) {
            if (eMAConversation._getType() != EMAConversation.EMAConversationType.CHATROOM) {
                iUnreadMessagesCount += eMAConversation.unreadMessagesCount();
            }
        }
        return iUnreadMessagesCount;
    }

    public void loadAllConversations() {
        this.emaObject.loadAllConversationsFromDB();
    }

    public boolean markAllConversationsAsRead() {
        try {
            EMAError eMAError = new EMAError();
            this.emaObject.markAllConversationsAsRead(eMAError);
            handleError(eMAError);
            return true;
        } catch (HyphenateException e11) {
            EMLog.m113211e(TAG, "markAllConversationsAsRead failed: " + e11.getErrorCode() + " - " + e11.getDescription());
            return false;
        }
    }

    public void onLogout() {
        this.caches.clear();
    }

    public void removeConversationListener(EMConversationListener eMConversationListener) {
        if (eMConversationListener == null) {
            return;
        }
        this.conversationListeners.remove(eMConversationListener);
    }

    public void removeMessageListener(EMMessageListener eMMessageListener) {
        if (eMMessageListener == null) {
            return;
        }
        this.messageListeners.remove(eMMessageListener);
    }

    public void removeMessagesFromServer(final String str, final EMConversation.EMConversationType eMConversationType, final long j11, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.20
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAError eMAErrorDeleteRoamMsgFromServerByTime = EMChatManager.this.emaObject.deleteRoamMsgFromServerByTime(str, eMConversationType, j11);
                if (eMAErrorDeleteRoamMsgFromServerByTime.errCode() == 0) {
                    EMChatManager.this.clearCaches(str, j11);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } else {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(eMAErrorDeleteRoamMsgFromServerByTime.errCode(), eMAErrorDeleteRoamMsgFromServerByTime.errMsg());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void removeReaction(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaReactionObject.removeReaction(str, str2, eMAError);
        handleError(eMAError);
    }

    public void reportMessage(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.reportMessage(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    public List<EMMessage> searchMsgFromDB(Set<EMMessage.Type> set, long j11, int i11, String str, EMConversation.EMSearchDirection eMSearchDirection) {
        int i12;
        int iOrdinal = 0;
        if (set == null || set.size() <= 0) {
            i12 = 0;
        } else {
            Iterator<EMMessage.Type> it = set.iterator();
            while (it.hasNext()) {
                iOrdinal |= 1 << it.next().ordinal();
            }
            i12 = iOrdinal;
        }
        List<EMAMessage> listSearchMessages = this.emaObject.searchMessages(i12, j11, i11, str, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = listSearchMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : listSearchMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    public void translateMessage(final EMMessage eMMessage, final List<String> list, final EMValueCallBack<EMMessage> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.18
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMAMessage eMAMessageTranslateMessage = EMChatManager.this.emaObject.translateMessage((EMAMessage) eMMessage.emaObject, list, eMAError);
                    EMChatManager.this.handleError(eMAError);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(new EMMessage(eMAMessageTranslateMessage));
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public boolean updateParticipant(String str, String str2) {
        return this.emaObject.updateParticipant(str, str2);
    }

    /* renamed from: a */
    public static /* synthetic */ void m112907a(EMChatManager eMChatManager, String str, String str2, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        try {
            eMChatManager.removeReaction(str, str2);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            EMLog.m113211e(TAG, "asyncRemoveReaction error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m112908b(EMChatManager eMChatManager, String str, boolean z11, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        EMAError eMAError = new EMAError();
        eMChatManager.emaObject.pinConversation(str, z11, eMAError);
        try {
            eMChatManager.handleError(eMAError);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m112909c(EMChatManager eMChatManager, String str, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        if (TextUtils.isEmpty(str)) {
            EMLog.m113211e(TAG, "asyncPinMessage error code:110,error message:messageId is empty");
            eMCallBack.onError(110, "messageId is empty");
            return;
        }
        try {
            EMAError eMAError = new EMAError();
            eMChatManager.emaObject.pinMessage(str, true, eMAError);
            eMChatManager.handleError(eMAError);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncPinMessage error code:" + e11.getErrorCode() + ",error msg:" + e11.getDescription());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m112910d(EMChatManager eMChatManager, EMMessage eMMessage, EMValueCallBack eMValueCallBack) {
        eMChatManager.getClass();
        if (eMMessage == null) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(110, "Message cannot be null.");
                return;
            }
            return;
        }
        if (eMMessage.getType() != EMMessage.Type.COMBINE) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(110, "Only combine message are supported.");
                return;
            }
            return;
        }
        EMAError eMAError = new EMAError();
        List<EMAMessage> listDownloadCombineMessages = eMChatManager.emaObject.downloadCombineMessages((EMAMessage) eMMessage.emaObject, eMAError);
        try {
            eMChatManager.handleError(eMAError);
            ArrayList arrayList = new ArrayList();
            Iterator<EMAMessage> it = listDownloadCombineMessages.iterator();
            while (it.hasNext()) {
                arrayList.add(new EMMessage(it.next()));
            }
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(arrayList);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m112911e(EMChatManager eMChatManager, String str, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        if (TextUtils.isEmpty(str)) {
            EMLog.m113211e(TAG, "asyncPinMessage error code:110,error message:messageId is empty");
            eMCallBack.onError(110, "messageId is empty");
            return;
        }
        try {
            EMAError eMAError = new EMAError();
            eMChatManager.emaObject.pinMessage(str, false, eMAError);
            eMChatManager.handleError(eMAError);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncPinMessage error code:" + e11.getErrorCode() + ",error msg:" + e11.getDescription());
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m112912f(EMChatManager eMChatManager, int i11, String str, EMValueCallBack eMValueCallBack) {
        eMChatManager.getClass();
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAConversation> eMCursorResultFetchConversationsFromServerWithCursor = eMChatManager.emaObject.fetchConversationsFromServerWithCursor(i11, str, eMAError);
        try {
            eMChatManager.handleError(eMAError);
            EMCursorResult eMCursorResult = new EMCursorResult();
            eMCursorResult.setCursor(eMCursorResultFetchConversationsFromServerWithCursor.getCursor());
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) eMCursorResultFetchConversationsFromServerWithCursor.getData()).iterator();
            while (it.hasNext()) {
                arrayList.add(new EMConversation((EMAConversation) it.next()));
            }
            eMCursorResult.setData(arrayList);
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(eMCursorResult);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m112913g(EMChatManager eMChatManager, String str, String str2, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        try {
            eMChatManager.addReaction(str, str2);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            EMLog.m113211e(TAG, "asyncAddReaction error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m112914h(EMChatManager eMChatManager, List list, EMConversation.EMMarkType eMMarkType, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        try {
            EMAError eMAError = new EMAError();
            eMChatManager.emaObject.addConversationMark(list, eMMarkType.ordinal(), eMAError);
            eMChatManager.handleError(eMAError);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncAddConversationMark error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() == 0) {
        } else {
            throw new HyphenateException(eMAError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static /* synthetic */ void m112915i(EMChatManager eMChatManager, String str, EMConversationFilter eMConversationFilter, EMValueCallBack eMValueCallBack) {
        eMChatManager.getClass();
        try {
            EMAError eMAError = new EMAError();
            EMCursorResult<EMAConversation> conversationsFromServerWithCursor = eMChatManager.emaObject.getConversationsFromServerWithCursor(str, (EMAConversationFilter) eMConversationFilter.emaObject, eMAError);
            eMChatManager.handleError(eMAError);
            List list = (List) conversationsFromServerWithCursor.getData();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (list.get(i11) != null) {
                    arrayList.add(new EMConversation((EMAConversation) list.get(i11)));
                }
            }
            EMCursorResult eMCursorResult = new EMCursorResult();
            eMCursorResult.setCursor(conversationsFromServerWithCursor.getCursor());
            eMCursorResult.setData(arrayList);
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(eMCursorResult);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncGetConversationsFromServerWithCursor error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m112917k(EMChatManager eMChatManager, EMValueCallBack eMValueCallBack, List list, EMMessage.ChatType chatType, String str) {
        eMChatManager.getClass();
        if (eMValueCallBack != null) {
            try {
                eMValueCallBack.onSuccess(eMChatManager.getReactionList(list, chatType, str));
            } catch (HyphenateException e11) {
                EMLog.m113211e(TAG, "asyncGetReactionList error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m112918l(EMChatManager eMChatManager, int i11, String str, EMValueCallBack eMValueCallBack) {
        eMChatManager.getClass();
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAConversation> eMCursorResultFetchPinnedConversationsFromServer = eMChatManager.emaObject.fetchPinnedConversationsFromServer(i11, str, eMAError);
        try {
            eMChatManager.handleError(eMAError);
            EMCursorResult eMCursorResult = new EMCursorResult();
            eMCursorResult.setCursor(eMCursorResultFetchPinnedConversationsFromServer.getCursor());
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) eMCursorResultFetchPinnedConversationsFromServer.getData()).iterator();
            while (it.hasNext()) {
                arrayList.add(new EMConversation((EMAConversation) it.next()));
            }
            eMCursorResult.setData(arrayList);
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(eMCursorResult);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: m */
    public static /* synthetic */ void m112919m(EMChatManager eMChatManager, List list, EMConversation.EMMarkType eMMarkType, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        try {
            EMAError eMAError = new EMAError();
            eMChatManager.emaObject.removeConversationMark(list, eMMarkType.ordinal(), eMAError);
            eMChatManager.handleError(eMAError);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncRemoveConversationMark error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
        }
    }

    /* renamed from: n */
    public static /* synthetic */ void m112920n(EMChatManager eMChatManager, EMValueCallBack eMValueCallBack, String str, String str2, String str3, int i11) {
        eMChatManager.getClass();
        if (eMValueCallBack != null) {
            try {
                eMValueCallBack.onSuccess(eMChatManager.getReactionDetail(str, str2, str3, i11));
            } catch (HyphenateException e11) {
                EMLog.m113211e(TAG, "asyncGetReactionDetail error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m112921o(EMChatManager eMChatManager, String str, EMValueCallBack eMValueCallBack) {
        eMChatManager.getClass();
        if (TextUtils.isEmpty(str)) {
            EMLog.m113211e(TAG, "asyncGetPinnedMessagesFromServer error code:110,error message:conversationId is empty");
            eMValueCallBack.onError(110, "conversationId is empty");
            return;
        }
        try {
            EMAError eMAError = new EMAError();
            List<EMAMessage> pinnedMessagesFromServer = eMChatManager.emaObject.getPinnedMessagesFromServer(str, eMAError);
            eMChatManager.handleError(eMAError);
            if (eMValueCallBack != null) {
                ArrayList arrayList = new ArrayList();
                for (EMAMessage eMAMessage : pinnedMessagesFromServer) {
                    if (eMAMessage != null) {
                        arrayList.add(new EMMessage(eMAMessage));
                    }
                }
                eMValueCallBack.onSuccess(arrayList);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncGetPinnedMessagesFromServer error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
        }
    }

    /* renamed from: p */
    public static /* synthetic */ void m112922p(EMChatManager eMChatManager, boolean z11, EMCallBack eMCallBack) {
        eMChatManager.getClass();
        try {
            EMAError eMAError = new EMAError();
            eMChatManager.emaObject.asyncDeleteAllMsgsAndConversations(z11, eMAError);
            eMChatManager.handleError(eMAError);
            eMChatManager.caches.clear();
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                return;
            }
            EMLog.m113211e(TAG, "asyncDeleteAllMsgsAndConversations error code:" + e11.getErrorCode() + ",error message:" + e11.getDescription());
        }
    }

    public void ackGroupMessageRead(String str, String str2, String str3) throws HyphenateException {
        if (!EMClient.getInstance().getChatConfigPrivate().m113016r().getRequireAck()) {
            EMLog.m113210d(TAG, "chat option reqire ack set to false. skip send out ask msg read");
            return;
        }
        EMAMessage message = this.emaObject.getMessage(str2);
        if (message != null) {
            if (message.isNeedGroupAck()) {
                this.emaObject.sendReadAckForGroupMessage(message, str3);
            } else {
                EMLog.m113210d(TAG, "normal group message, do not ack it");
            }
        }
    }

    public void ackMessageRead(String str, String str2) throws HyphenateException {
        if (!EMClient.getInstance().getChatConfigPrivate().m113016r().getRequireAck()) {
            EMLog.m113210d(TAG, "As the chat option SetRequireAck is set to false, the read receipt is not sent.");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            EMLog.m113211e(TAG, "The to parameter cannot be null.");
            return;
        }
        EMAMessage message = this.emaObject.getMessage(str2);
        if (message != null) {
            this.emaObject.sendReadAckForMessage(message);
            return;
        }
        EMAMessage eMAMessageCreateReceiveMessage = EMAMessage.createReceiveMessage("", EMMessage.self(), null, EMMessage.ChatType.Chat.ordinal());
        eMAMessageCreateReceiveMessage.setMsgId(str2);
        eMAMessageCreateReceiveMessage.setFrom(str);
        eMAMessageCreateReceiveMessage.setConversationId(str);
        this.emaObject.sendReadAckForMessage(eMAMessageCreateReceiveMessage);
    }

    public void asyncAddReaction(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.i
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112913g(this.f105581a, str, str2, eMCallBack);
            }
        });
    }

    public void asyncFetchConversationsFromServer(final int i11, final String str, final EMValueCallBack<EMCursorResult<EMConversation>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.m
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112912f(this.f105597a, i11, str, eMValueCallBack);
            }
        });
    }

    public void asyncFetchGroupReadAcks(final String str, final int i11, final String str2, final EMValueCallBack<EMCursorResult<EMGroupReadAck>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult<EMGroupReadAck> eMCursorResultFetchGroupReadAcks = EMChatManager.this.fetchGroupReadAcks(str, i11, str2);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(eMCursorResultFetchGroupReadAcks);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchHistoryMessages(final String str, final EMConversation.EMConversationType eMConversationType, final int i11, final String str2, final EMFetchMessageOption eMFetchMessageOption, final EMValueCallBack<EMCursorResult<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.14
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMCursorResult eMCursorResultFetchHistoryMessages = EMChatManager.this.fetchHistoryMessages(str, eMConversationType, i11, str2, eMFetchMessageOption);
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onSuccess(eMCursorResultFetchHistoryMessages);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                    if (eMValueCallBack3 != null) {
                        eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetReactionDetail(final String str, final String str2, final String str3, final int i11, final EMValueCallBack<EMCursorResult<EMMessageReaction>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.o
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112920n(this.f105605a, eMValueCallBack, str, str2, str3, i11);
            }
        });
    }

    public void asyncGetReactionList(final List<String> list, final EMMessage.ChatType chatType, final String str, final EMValueCallBack<Map<String, List<EMMessageReaction>>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.h
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112917k(this.f105576a, eMValueCallBack, list, chatType, str);
            }
        });
    }

    public void asyncModifyMessage(final String str, final EMMessageBody eMMessageBody, final EMValueCallBack<EMMessage> eMValueCallBack) {
        if (!TextUtils.isEmpty(str) && eMMessageBody != null) {
            this.mClient.executeOnSendQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.7
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        EMAError eMAError = new EMAError();
                        EMAMessage eMAMessageModifyMessage = EMChatManager.this.emaObject.modifyMessage(str, (EMAMessageBody) eMMessageBody.emaObject, eMAError);
                        EMChatManager.this.handleError(eMAError);
                        EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                        if (eMValueCallBack2 != null) {
                            if (eMAMessageModifyMessage != null) {
                                eMValueCallBack2.onSuccess(new EMMessage(eMAMessageModifyMessage));
                            } else {
                                eMValueCallBack2.onError(1, "emaMessage is empty");
                            }
                        }
                    } catch (HyphenateException e11) {
                        EMValueCallBack eMValueCallBack3 = eMValueCallBack;
                        if (eMValueCallBack3 != null) {
                            eMValueCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else if (eMValueCallBack != null) {
            eMValueCallBack.onError(1, "messageId or messageBody is empty");
        }
    }

    public void asyncRemoveReaction(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.k
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112907a(this.f105589a, str, str2, eMCallBack);
            }
        });
    }

    public void asyncReportMessage(final String str, final String str2, final String str3, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.16
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMChatManager.this.reportMessage(str, str2, str3);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public boolean deleteConversation(String str, boolean z11) {
        EMConversation conversation = getConversation(str);
        if (conversation == null) {
            return false;
        }
        if (!z11) {
            conversation.clear();
        } else {
            conversation.clearAllMessages();
        }
        this.emaObject.removeConversation(str, z11, conversation.isChatThread());
        return true;
    }

    public void deleteConversationFromServer(final String str, final EMConversation.EMConversationType eMConversationType, final boolean z11, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMAConversation.EMAConversationType eMAConversationType = EMAConversation.EMAConversationType.CHAT;
                int i11 = C2791521.$SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[eMConversationType.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            eMAConversationType = EMAConversation.EMAConversationType.CHATROOM;
                        }
                    } else {
                        eMAConversationType = EMAConversation.EMAConversationType.GROUPCHAT;
                    }
                }
                EMAError eMAErrorDeleteConversationFromServer = EMChatManager.this.emaObject.deleteConversationFromServer(str, eMAConversationType, z11);
                if (eMAErrorDeleteConversationFromServer.errCode() == 0) {
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } else {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(eMAErrorDeleteConversationFromServer.errCode(), eMAErrorDeleteConversationFromServer.errMsg());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void deleteMessagesBeforeTimestamp(final long j11, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.15
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (EMChatManager.this.emaObject.removeMessagesBeforeTimestamp(j11)) {
                    for (EMConversation.MessageCache messageCache : EMChatManager.this.caches.values()) {
                        for (EMMessage eMMessage : messageCache.getAllMessages()) {
                            if (eMMessage.getMsgTime() < j11) {
                                messageCache.removeMessage(eMMessage.getMsgId());
                            }
                        }
                    }
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } else {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(3, "Database operation failed");
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void downloadAndParseCombineMessage(final EMMessage eMMessage, final EMValueCallBack<List<EMMessage>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.g
            @Override // java.lang.Runnable
            public final void run() {
                EMChatManager.m112910d(this.f105573a, eMMessage, eMValueCallBack);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void downloadThumbnail(EMMessage eMMessage) {
        eMMessage.makeCallbackStrong();
        this.emaObject.downloadMessageThumbnail((EMAMessage) eMMessage.emaObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void saveMessage(EMMessage eMMessage) {
        EMConversation.EMConversationType eMConversationType;
        EMMessage.ChatType chatType = eMMessage.getChatType();
        EMConversation.EMConversationType eMConversationType2 = EMConversation.EMConversationType.Chat;
        int i11 = C2791521.$SwitchMap$com$hyphenate$chat$EMMessage$ChatType[chatType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    eMConversationType = EMConversation.EMConversationType.ChatRoom;
                }
            } else {
                eMConversationType = EMConversation.EMConversationType.GroupChat;
            }
        } else {
            eMConversationType = eMConversationType2;
        }
        String to2 = eMMessage.getTo();
        if (eMConversationType == eMConversationType2 && eMMessage.direct() == EMMessage.Direct.RECEIVE) {
            to2 = eMMessage.getFrom();
        }
        if (eMMessage.getType() == EMMessage.Type.CMD) {
            return;
        }
        EMConversation conversation = getConversation(to2, eMConversationType, true, eMMessage.isChatThreadMessage());
        if (conversation == null) {
            EMLog.m113211e(TAG, "Failed to save message because conversation is null, convId: " + to2);
            return;
        }
        conversation.insertMessage(eMMessage);
    }

    public void sendMessage(final EMMessage eMMessage) {
        boolean z11;
        eMMessage.makeCallbackStrong();
        if (eMMessage.getType() != EMMessage.Type.CMD) {
            z11 = true;
        } else {
            z11 = false;
        }
        final EMConversation conversation = getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(eMMessage.getTo(), eMMessage.getChatType()), z11, eMMessage.isChatThreadMessage());
        if (conversation != null) {
            if (conversation.getCache().getMessage(eMMessage.getMsgId()) == null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                EMMessage lastMessage = conversation.getLastMessage();
                if (lastMessage != null && jCurrentTimeMillis < lastMessage.getMsgTime()) {
                    jCurrentTimeMillis = lastMessage.getMsgTime();
                }
                eMMessage.setMsgTime(jCurrentTimeMillis + 1);
            }
            conversation.getCache().addMessage(eMMessage);
        }
        this.mClient.executeOnSendQueue(new Runnable() { // from class: com.hyphenate.chat.EMChatManager.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = 1;
                try {
                    if (EMChatManager.this.mClient.getOptions().getAutoTransferMessageAttachments()) {
                        String str = "File not exists or can not be read";
                        String str2 = "Message body can not be null";
                        int i12 = 401;
                        if (eMMessage.getType() == EMMessage.Type.IMAGE) {
                            eMMessage.setStatus(EMMessage.Status.INPROGRESS);
                            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) eMMessage.getBody();
                            if (eMImageMessageBody == null) {
                                new Object(i11, str2, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = eMMessage;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(i11, str2);
                                        }
                                    }
                                };
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            String localUrl = eMImageMessageBody.getLocalUrl();
                            if (TextUtils.isEmpty(eMImageMessageBody.getRemoteUrl()) && !EMFileHelper.getInstance().isFileExist(localUrl)) {
                                new Object(i12, str, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = eMMessage;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(i12, str);
                                        }
                                    }
                                };
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            if (!eMImageMessageBody.isSendOriginalImage() && EMFileHelper.getInstance().isFileExist(localUrl)) {
                                String scaledImageByUri = ImageUtils.getScaledImageByUri(EMChatManager.this.mClient.getContext(), localUrl);
                                if (!TextUtils.equals(scaledImageByUri, localUrl)) {
                                    eMImageMessageBody.setOriginalLocalPath(localUrl);
                                    long fileLength = EMFileHelper.getInstance().getFileLength(localUrl);
                                    long fileLength2 = EMFileHelper.getInstance().getFileLength(scaledImageByUri);
                                    if (fileLength == 0) {
                                        EMLog.m113210d(EMChatManager.TAG, "original image size:" + fileLength);
                                        new Object(i12, "original image size is 0", eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                            final /* synthetic */ EMMessage val$msg;

                                            {
                                                this.val$msg = eMMessage;
                                                EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                                if (eMCallbackHolder != null) {
                                                    eMCallbackHolder.onError(i12, str);
                                                }
                                            }
                                        };
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    EMLog.m113210d(EMChatManager.TAG, "original image size:" + fileLength + " scaled image size:" + fileLength2 + " ratio:" + ((int) (fileLength2 / fileLength)) + C34306j.f129810a);
                                    eMImageMessageBody.setLocalUrl(EMFileHelper.getInstance().formatInUri(scaledImageByUri));
                                    eMImageMessageBody.setFileLength(fileLength2);
                                    localUrl = scaledImageByUri;
                                }
                                eMImageMessageBody.setFileName(EMFileHelper.getInstance().getFilename(localUrl));
                            }
                            BitmapFactory.Options bitmapOptions = ImageUtils.getBitmapOptions(EMChatManager.this.mClient.getContext(), localUrl);
                            if (bitmapOptions != null) {
                                eMImageMessageBody.setSize(bitmapOptions.outWidth, bitmapOptions.outHeight);
                            }
                        } else if (eMMessage.getType() == EMMessage.Type.VIDEO) {
                            eMMessage.setStatus(EMMessage.Status.INPROGRESS);
                            EMVideoMessageBody eMVideoMessageBody = (EMVideoMessageBody) eMMessage.getBody();
                            if (eMVideoMessageBody == null) {
                                new Object(i11, str2, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = eMMessage;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(i11, str2);
                                        }
                                    }
                                };
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            Uri localUri = eMVideoMessageBody.getLocalUri();
                            if (TextUtils.isEmpty(eMVideoMessageBody.getRemoteUrl()) && !EMFileHelper.getInstance().isFileExist(localUri)) {
                                new Object(i12, str, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                                    final /* synthetic */ EMMessage val$msg;

                                    {
                                        this.val$msg = eMMessage;
                                        EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                                        if (eMCallbackHolder != null) {
                                            eMCallbackHolder.onError(i12, str);
                                        }
                                    }
                                };
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            } else {
                                String filePath = EMFileHelper.getInstance().getFilePath(eMVideoMessageBody.getLocalThumbUri());
                                if (!TextUtils.isEmpty(filePath)) {
                                    BitmapFactory.Options bitmapOptions2 = ImageUtils.getBitmapOptions(filePath);
                                    eMVideoMessageBody.setThumbnailSize(bitmapOptions2.outWidth, bitmapOptions2.outHeight);
                                }
                            }
                        }
                    }
                    EMChatManager.this.setMessageSendCallback(eMMessage, conversation, eMMessage.getMsgId());
                    EMChatManager.this.emaObject.sendMessage((EMAMessage) eMMessage.emaObject);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    new Object(i11, PushException.EXCEPTION_SEND_FAILED, eMMessage) { // from class: com.hyphenate.chat.EMChatManager.1HandleError
                        final /* synthetic */ EMMessage val$msg;

                        {
                            this.val$msg = eMMessage;
                            EMMessage.EMCallbackHolder eMCallbackHolder = eMMessage.messageStatusCallBack;
                            if (eMCallbackHolder != null) {
                                eMCallbackHolder.onError(i11, str);
                            }
                        }
                    };
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public boolean updateMessage(EMMessage eMMessage) {
        String to2;
        if (eMMessage.direct() == EMMessage.Direct.RECEIVE) {
            to2 = eMMessage.getFrom();
        } else {
            to2 = eMMessage.getTo();
        }
        if (eMMessage.getType() == EMMessage.Type.CMD) {
            return false;
        }
        return getConversation(eMMessage.conversationId(), EMConversation.msgType2ConversationType(to2, eMMessage.getChatType()), true, eMMessage.isChatThreadMessage()).updateMessage(eMMessage);
    }

    public void clearCaches(String str, List<String> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (String str2 : list) {
            if (this.caches.containsKey(str) && this.caches.get(str) != null) {
                this.caches.get(str).removeMessage(str2);
            }
        }
    }

    public EMChatManager(EMClient eMClient, EMAChatManager eMAChatManager, EMAReactionManager eMAReactionManager) {
        this.mClient = eMClient;
        this.emaObject = eMAChatManager;
        eMAChatManager.addListener(this.chatManagerListenerImpl);
        this.emaReactionObject = eMAReactionManager;
        eMAReactionManager.addListener(this.mReactionManagerListenerImpl);
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType) {
        EMConversation conversation = getConversation(str, eMConversationType, false);
        return conversation == null ? getConversation(str, eMConversationType, false, true) : conversation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void recallMessage(EMMessage eMMessage, String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        if (eMMessage != null) {
            this.emaObject.recallMessage((EMAMessage) eMMessage.emaObject, str, eMAError);
            handleError(eMAError);
            EMConversation conversation = getConversation(eMMessage.getTo(), EMConversation.msgType2ConversationType(eMMessage.getMsgId(), eMMessage.getChatType()), true, eMMessage.isChatThreadMessage());
            if (conversation != null) {
                conversation.getCache().removeMessage(eMMessage.getMsgId());
                return;
            }
            return;
        }
        throw new HyphenateException(500, "The message was not found");
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType, boolean z11) {
        EMConversation conversation = getConversation(str, eMConversationType, z11, false);
        return conversation == null ? getConversation(str, eMConversationType, z11, true) : conversation;
    }

    public EMMessage getMessage(long j11) {
        EMAMessage message = this.emaObject.getMessage(j11);
        if (message == null) {
            return null;
        }
        return new EMMessage(message);
    }

    public Map<String, EMConversation> fetchConversationsFromServer(int i11, int i12) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMAConversation> listFetchConversationsFromServerWithPage = this.emaObject.fetchConversationsFromServerWithPage(eMAError, i11, i12);
        handleError(eMAError);
        Hashtable hashtable = new Hashtable();
        for (EMAConversation eMAConversation : listFetchConversationsFromServerWithPage) {
            EMConversation eMConversation = new EMConversation(eMAConversation);
            EMAMessage eMAMessageLatestMessage = eMAConversation.latestMessage();
            if (eMAMessageLatestMessage != null) {
                eMConversation.insertMessage(new EMMessage(eMAMessageLatestMessage));
            }
            hashtable.put(eMAConversation.conversationId(), eMConversation);
        }
        return hashtable;
    }

    public EMConversation getConversation(String str, EMConversation.EMConversationType eMConversationType, boolean z11, boolean z12) {
        EMAConversation.EMAConversationType eMAConversationType = EMAConversation.EMAConversationType.CHAT;
        int i11 = C2791521.$SwitchMap$com$hyphenate$chat$EMConversation$EMConversationType[eMConversationType.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                eMAConversationType = EMAConversation.EMAConversationType.GROUPCHAT;
            } else if (i11 == 3) {
                eMAConversationType = EMAConversation.EMAConversationType.CHATROOM;
            }
        }
        EMAConversation eMAConversationConversationWithType = this.emaObject.conversationWithType(str, eMAConversationType, z11, z12);
        if (eMAConversationConversationWithType == null) {
            return null;
        }
        Log.d(TAG, "convID:" + eMAConversationConversationWithType.conversationId());
        return new EMConversation(eMAConversationConversationWithType);
    }

    public List<EMMessage> searchMsgFromDB(String str, long j11, int i11, String str2, EMConversation.EMSearchDirection eMSearchDirection) {
        List<EMMessage> arrayList;
        List<EMAMessage> listSearchMessages = this.emaObject.searchMessages(str, j11, i11, str2, eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        if (listSearchMessages.size() > 512) {
            arrayList = new LinkedList<>();
        } else {
            arrayList = new ArrayList<>();
        }
        for (EMAMessage eMAMessage : listSearchMessages) {
            if (eMAMessage != null) {
                arrayList.add(new EMMessage(eMAMessage));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public EMCursorResult<EMMessage> fetchHistoryMessages(String str, EMConversation.EMConversationType eMConversationType, int i11, String str2, EMFetchMessageOption eMFetchMessageOption) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMAMessage> eMCursorResultFetchHistoryMessages = this.emaObject.fetchHistoryMessages(str, eMConversationType.ordinal(), i11, str2, eMFetchMessageOption == null ? new EMAFetchMessageOption() : (EMAFetchMessageOption) eMFetchMessageOption.emaObject, eMAError);
        handleError(eMAError);
        EMCursorResult<EMMessage> eMCursorResult = new EMCursorResult<>();
        eMCursorResult.setCursor(eMCursorResultFetchHistoryMessages.getCursor());
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) eMCursorResultFetchHistoryMessages.getData()).iterator();
        while (it.hasNext()) {
            arrayList.add(new EMMessage((EMAMessage) it.next()));
        }
        eMCursorResult.setData(arrayList);
        return eMCursorResult;
    }

    public List<EMMessage> searchMsgFromDB(String str, long j11, int i11, String str2, EMConversation.EMSearchDirection eMSearchDirection, EMConversation.EMMessageSearchScope eMMessageSearchScope) {
        List<EMMessage> arrayList;
        List<EMAMessage> listSearchMessages = this.emaObject.searchMessages(str, j11, i11, str2, (eMSearchDirection == EMConversation.EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN).ordinal(), eMMessageSearchScope.ordinal());
        if (listSearchMessages.size() > 512) {
            arrayList = new LinkedList<>();
        } else {
            arrayList = new ArrayList<>();
        }
        for (EMAMessage eMAMessage : listSearchMessages) {
            if (eMAMessage != null) {
                arrayList.add(new EMMessage(eMAMessage));
            }
        }
        return arrayList;
    }
}
