package com.hyphenate.chat;

import android.text.TextUtils;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.adapter.EMAConversation;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.util.EMLog;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMConversation extends EMBase<EMAConversation> {
    private static final int LIST_SIZE = 512;
    private static final String TAG = "conversation";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMConversationType {
        Chat,
        GroupChat,
        ChatRoom
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMMarkType {
        MARK_0,
        MARK_1,
        MARK_2,
        MARK_3,
        MARK_4,
        MARK_5,
        MARK_6,
        MARK_7,
        MARK_8,
        MARK_9,
        MARK_10,
        MARK_11,
        MARK_12,
        MARK_13,
        MARK_14,
        MARK_15,
        MARK_16,
        MARK_17,
        MARK_18,
        MARK_19
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMMessageSearchScope {
        CONTENT,
        EXT,
        ALL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMSearchDirection {
        UP,
        DOWN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MessageCache {
        TreeMap<Long, Object> sortedMessages = new TreeMap<>(new MessageComparator());
        Map<String, EMMessage> messages = new HashMap();
        Map<String, Long> idTimeMap = new HashMap();
        boolean hasDuplicateTime = false;
        final boolean sortByServerTime = EMClient.getInstance().getChatConfigPrivate().m113016r().isSortMessageByServerTime();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class MessageComparator implements Comparator<Long> {
            public MessageComparator() {
            }

            @Override // java.util.Comparator
            public int compare(Long l11, Long l12) {
                long jLongValue = l11.longValue() - l12.longValue();
                if (jLongValue > 0) {
                    return 1;
                }
                return jLongValue == 0 ? 0 : -1;
            }
        }

        private synchronized void removeMessageByTime(String str, long j11) {
            Object obj;
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        if (this.hasDuplicateTime && this.sortedMessages.containsKey(Long.valueOf(j11)) && (obj = this.sortedMessages.get(Long.valueOf(j11))) != null && (obj instanceof List)) {
                            List list = (List) obj;
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                EMMessage eMMessage = (EMMessage) it.next();
                                if (eMMessage != null && eMMessage.getMsgId() != null && eMMessage.getMsgId().equals(str)) {
                                    list.remove(eMMessage);
                                    break;
                                }
                            }
                        } else {
                            this.sortedMessages.remove(Long.valueOf(j11));
                        }
                    }
                } finally {
                }
            }
        }

        public synchronized void addMessage(EMMessage eMMessage) {
            if (eMMessage != null) {
                try {
                    if (eMMessage.emaObject != 0 && eMMessage.getMsgTime() != 0 && eMMessage.getMsgTime() != -1 && eMMessage.getMsgId() != null && !eMMessage.getMsgId().isEmpty() && eMMessage.getType() != EMMessage.Type.CMD) {
                        String msgId = eMMessage.getMsgId();
                        if (this.messages.containsKey(msgId)) {
                            Long l11 = this.idTimeMap.get(msgId);
                            if (l11 != null) {
                                removeMessageByTime(msgId, l11.longValue());
                            }
                            this.messages.remove(msgId);
                            this.idTimeMap.remove(msgId);
                        }
                        long msgTime = this.sortByServerTime ? eMMessage.getMsgTime() : eMMessage.localTime();
                        if (this.sortedMessages.containsKey(Long.valueOf(msgTime))) {
                            this.hasDuplicateTime = true;
                            Object obj = this.sortedMessages.get(Long.valueOf(msgTime));
                            if (obj != null) {
                                if (obj instanceof EMMessage) {
                                    EMMessage eMMessage2 = (EMMessage) obj;
                                    if (TextUtils.equals(eMMessage2.getMsgId(), eMMessage.getMsgId())) {
                                        return;
                                    }
                                    LinkedList linkedList = new LinkedList();
                                    linkedList.add(eMMessage2);
                                    linkedList.add(eMMessage);
                                    this.sortedMessages.put(Long.valueOf(msgTime), linkedList);
                                } else if (obj instanceof List) {
                                    ((List) obj).add(eMMessage);
                                }
                            }
                        } else {
                            this.sortedMessages.put(Long.valueOf(msgTime), eMMessage);
                        }
                        this.messages.put(msgId, eMMessage);
                        this.idTimeMap.put(msgId, Long.valueOf(msgTime));
                    }
                } finally {
                }
            }
        }

        public synchronized void addMessages(List<EMMessage> list) {
            Iterator<EMMessage> it = list.iterator();
            while (it.hasNext()) {
                addMessage(it.next());
            }
        }

        public synchronized void clear() {
            this.sortedMessages.clear();
            this.messages.clear();
            this.idTimeMap.clear();
        }

        public synchronized List<EMMessage> getAllMessages() {
            ArrayList arrayList;
            try {
                arrayList = new ArrayList();
                if (this.hasDuplicateTime) {
                    for (Object obj : this.sortedMessages.values()) {
                        if (obj != null) {
                            if (obj instanceof List) {
                                arrayList.addAll((List) obj);
                            } else {
                                arrayList.add((EMMessage) obj);
                            }
                        }
                    }
                } else {
                    Iterator<Object> it = this.sortedMessages.values().iterator();
                    while (it.hasNext()) {
                        arrayList.add((EMMessage) it.next());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return arrayList;
        }

        public synchronized EMMessage getLastMessage() {
            if (this.sortedMessages.isEmpty()) {
                return null;
            }
            Object value = this.sortedMessages.lastEntry().getValue();
            if (value == null) {
                return null;
            }
            if (value instanceof EMMessage) {
                return (EMMessage) value;
            }
            if (!(value instanceof List)) {
                return null;
            }
            List list = (List) value;
            if (list.size() <= 0) {
                return null;
            }
            return (EMMessage) list.get(list.size() - 1);
        }

        public synchronized EMMessage getMessage(String str) {
            if (str != null) {
                if (!str.isEmpty()) {
                    return this.messages.get(str);
                }
            }
            return null;
        }

        public synchronized boolean isEmpty() {
            return this.sortedMessages.isEmpty();
        }

        public synchronized void removeMessage(String str) {
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        if (this.messages.get(str) != null) {
                            Long l11 = this.idTimeMap.get(str);
                            if (l11 != null) {
                                removeMessageByTime(str, l11.longValue());
                                this.idTimeMap.remove(str);
                            }
                            this.messages.remove(str);
                        }
                    }
                } finally {
                }
            }
        }

        public synchronized void removeMessages(long j11, long j12) {
            if (j11 > j12) {
                EMLog.m113211e(EMConversation.TAG, " removeMessages error: startTime > endTime");
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Long l11 : this.sortedMessages.keySet()) {
                if (l11.longValue() >= j11 && l11.longValue() <= j12) {
                    Object obj = this.sortedMessages.get(l11);
                    if (obj != null && (obj instanceof List)) {
                        for (EMMessage eMMessage : (List) obj) {
                            if (eMMessage != null && eMMessage.getMsgId() != null) {
                                arrayList.add(eMMessage.getMsgId());
                            }
                        }
                    } else if (obj != null && (obj instanceof EMMessage)) {
                        arrayList.add(((EMMessage) obj).getMsgId());
                    }
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                removeMessage((String) arrayList.get(i11));
            }
        }

        public synchronized void replaceMsgId(String str, String str2) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    EMMessage eMMessage = this.messages.get(str);
                    if (eMMessage != null) {
                        Long l11 = this.idTimeMap.get(str);
                        if (l11 != null) {
                            Object obj = this.sortedMessages.get(l11);
                            this.sortedMessages.remove(l11);
                            this.idTimeMap.remove(str);
                            long msgTime = this.sortByServerTime ? eMMessage.getMsgTime() : eMMessage.localTime();
                            this.sortedMessages.put(Long.valueOf(msgTime), obj);
                            this.idTimeMap.put(str2, Long.valueOf(msgTime));
                        }
                        this.messages.remove(str);
                        this.messages.put(str2, eMMessage);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getAllMsgCount() {
        return ((EMAConversation) this.emaObject).messagesCount();
    }

    public List<EMMessage> loadMoreMsgFromDB(String str, int i11) {
        return loadMoreMsgFromDB(str, i11, EMSearchDirection.UP);
    }

    public void removeMessagesFromServer(List<String> list, EMCallBack eMCallBack) {
        EMClient.getInstance().chatManager().removeMessagesFromServer(conversationId(), getType(), list, eMCallBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> searchMsgFromDB(long j11, int i11, EMSearchDirection eMSearchDirection) {
        List<EMAMessage> listSearchMessages = ((EMAConversation) this.emaObject).searchMessages(j11, i11, eMSearchDirection == EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = listSearchMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : listSearchMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMConversation$1 */
    public static /* synthetic */ class C280141 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$ChatType;

        static {
            int[] iArr = new int[EMMessage.ChatType.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$ChatType = iArr;
            try {
                iArr[EMMessage.ChatType.GroupChat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$ChatType[EMMessage.ChatType.ChatRoom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static EMConversationType msgType2ConversationType(String str, EMMessage.ChatType chatType) {
        int i11 = C280141.$SwitchMap$com$hyphenate$chat$EMMessage$ChatType[chatType.ordinal()];
        return i11 != 1 ? i11 != 2 ? EMConversationType.Chat : EMConversationType.ChatRoom : EMConversationType.GroupChat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean appendMessage(EMMessage eMMessage) {
        EMLog.m113210d(TAG, "appendMessage msg: {msgId:" + eMMessage.getMsgId() + " conversation:" + eMMessage.conversationId() + " unread:" + eMMessage.isUnread() + C37850f.f139769d);
        boolean zAppendMessage = ((EMAConversation) this.emaObject).appendMessage((EMAMessage) eMMessage.emaObject);
        if (zAppendMessage) {
            getCache().addMessage(eMMessage);
        }
        return zAppendMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void clearAllMessages() {
        ((EMAConversation) this.emaObject).clearAllMessages();
        getCache().clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String conversationId() {
        return ((EMAConversation) this.emaObject).conversationId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getAllMsgCount(long j11, long j12) {
        return ((EMAConversation) this.emaObject).messagesCount(j11, j12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getExtField() {
        return ((EMAConversation) this.emaObject).extField();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessage getLatestMessageFromOthers() {
        EMAMessage eMAMessageLatestMessageFromOthers = ((EMAConversation) this.emaObject).latestMessageFromOthers();
        EMMessage eMMessage = eMAMessageLatestMessageFromOthers == null ? null : new EMMessage(eMAMessageLatestMessageFromOthers);
        getCache().addMessage(eMMessage);
        return eMMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessage getMessage(String str, boolean z11) {
        EMLog.m113210d(TAG, "getMessage messageId: " + str + " markAsRead: " + z11);
        EMMessage message = getCache().getMessage(str);
        if (message == null) {
            EMAMessage eMAMessageLoadMessage = ((EMAConversation) this.emaObject).loadMessage(str);
            if (eMAMessageLoadMessage == null) {
                return null;
            }
            message = new EMMessage(eMAMessageLoadMessage);
        }
        ((EMAConversation) this.emaObject).markMessageAsRead(str, z11);
        return message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getPinnedTime() {
        return ((EMAConversation) this.emaObject).getPinnedTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMConversationType getType() {
        EMAConversation.EMAConversationType eMAConversationType_getType = ((EMAConversation) this.emaObject)._getType();
        return eMAConversationType_getType == EMAConversation.EMAConversationType.CHAT ? EMConversationType.Chat : eMAConversationType_getType == EMAConversation.EMAConversationType.GROUPCHAT ? EMConversationType.GroupChat : eMAConversationType_getType == EMAConversation.EMAConversationType.CHATROOM ? EMConversationType.ChatRoom : EMConversationType.Chat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getUnreadMsgCount() {
        return ((EMAConversation) this.emaObject).unreadMessagesCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean insertMessage(EMMessage eMMessage) {
        EMLog.m113210d(TAG, "insertMessage msg: {msgId:" + eMMessage.getMsgId() + " conversation:" + eMMessage.conversationId() + " unread:" + eMMessage.isUnread() + C37850f.f139769d);
        boolean zInsertMessage = ((EMAConversation) this.emaObject).insertMessage((EMAMessage) eMMessage.emaObject);
        if (zInsertMessage) {
            getCache().addMessage(eMMessage);
        }
        return zInsertMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isChatThread() {
        return ((EMAConversation) this.emaObject).isChatThread();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isPinned() {
        return ((EMAConversation) this.emaObject).isPinned();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> loadMoreMsgFromDB(String str, int i11, EMSearchDirection eMSearchDirection) {
        List<EMAMessage> listLoadMoreMessages = ((EMAConversation) this.emaObject).loadMoreMessages(str, i11, eMSearchDirection == EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        ArrayList arrayList = new ArrayList();
        for (EMAMessage eMAMessage : listLoadMoreMessages) {
            if (eMAMessage != null) {
                arrayList.add(new EMMessage(eMAMessage));
            }
        }
        getCache().addMessages(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void markAllMessagesAsRead() {
        ((EMAConversation) this.emaObject).markAllMessagesAsRead(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void markMessageAsRead(String str) {
        ((EMAConversation) this.emaObject).markMessageAsRead(str, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set<EMMarkType> marks() {
        long jMarks = ((EMAConversation) this.emaObject).marks();
        HashSet hashSet = new HashSet();
        int i11 = 0;
        do {
            if ((1 & jMarks) > 0) {
                hashSet.add(EMMarkType.values()[i11]);
            }
            i11++;
            jMarks >>= 1;
        } while (jMarks > 0);
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> pinnedMessages() {
        List<EMAMessage> listPinnedMessages = ((EMAConversation) this.emaObject).pinnedMessages();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < listPinnedMessages.size(); i11++) {
            arrayList.add(new EMMessage(listPinnedMessages.get(i11)));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeMessage(String str) {
        EMLog.m113210d(TAG, "remove msg from conversation: " + str);
        ((EMAConversation) this.emaObject)._removeMessage(str);
        getCache().removeMessage(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean removeMessages(long j11, long j12) {
        EMLog.m113210d(TAG, "remove msgs from conversation by startTime: " + j11 + " ,endTime: " + j12);
        boolean z_removeMessage = ((EMAConversation) this.emaObject)._removeMessage(j11, j12);
        if (z_removeMessage) {
            getCache().removeMessages(j11, j12);
        }
        return z_removeMessage;
    }

    public void removeMessagesFromServer(long j11, EMCallBack eMCallBack) {
        EMClient.getInstance().chatManager().removeMessagesFromServer(conversationId(), getType(), j11, eMCallBack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> searchCustomMsgFromDB(String str, long j11, int i11, String str2, EMSearchDirection eMSearchDirection) {
        List<EMAMessage> listSearchCustomMessages = ((EMAConversation) this.emaObject).searchCustomMessages(str, j11, i11, str2, eMSearchDirection == EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
        List<EMMessage> linkedList = listSearchCustomMessages.size() > 512 ? new LinkedList<>() : new ArrayList<>();
        for (EMAMessage eMAMessage : listSearchCustomMessages) {
            if (eMAMessage != null) {
                linkedList.add(new EMMessage(eMAMessage));
            }
        }
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean updateMessage(EMMessage eMMessage) {
        EMLog.m113210d(TAG, "updateMessage msg{ msgId:" + eMMessage.getMsgId() + " conversation:" + eMMessage.conversationId() + " unread:" + eMMessage.isUnread() + C37850f.f139769d);
        boolean zUpdateMessage = ((EMAConversation) this.emaObject).updateMessage((EMAMessage) eMMessage.emaObject);
        if (zUpdateMessage) {
            getCache().addMessage(eMMessage);
        }
        return zUpdateMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMConversation(EMAConversation eMAConversation) {
        this.emaObject = eMAConversation;
    }

    public void clear() {
        getCache().clear();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> getAllMessages() {
        if (getCache().isEmpty()) {
            EMAMessage eMAMessageLatestMessage = ((EMAConversation) this.emaObject).latestMessage();
            ArrayList arrayList = new ArrayList();
            if (eMAMessageLatestMessage != null) {
                arrayList.add(new EMMessage(eMAMessageLatestMessage));
            }
            getCache().addMessages(arrayList);
        }
        return getCache().getAllMessages();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageCache getCache() {
        MessageCache messageCache;
        synchronized (EMClient.getInstance().chatManager().caches) {
            try {
                messageCache = EMClient.getInstance().chatManager().caches.get(((EMAConversation) this.emaObject).conversationId());
                if (messageCache == null) {
                    messageCache = new MessageCache();
                }
                EMClient.getInstance().chatManager().caches.put(((EMAConversation) this.emaObject).conversationId(), messageCache);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return messageCache;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMMessage getLastMessage() {
        EMMessage eMMessage;
        if (getCache().isEmpty()) {
            EMAMessage eMAMessageLatestMessage = ((EMAConversation) this.emaObject).latestMessage();
            if (eMAMessageLatestMessage == null) {
                eMMessage = null;
            } else {
                eMMessage = new EMMessage(eMAMessageLatestMessage);
            }
            getCache().addMessage(eMMessage);
            return eMMessage;
        }
        return getCache().getLastMessage();
    }

    public String getMessageAttachmentPath() {
        return EMClient.getInstance().getChatConfigPrivate().m113001k() + "/" + EMClient.getInstance().getCurrentUser() + "/" + conversationId();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public boolean isGroup() {
        EMConversationType type = getType();
        if (!isChatThread()) {
            if (type == EMConversationType.GroupChat || type == EMConversationType.ChatRoom) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMPushManager.EMPushRemindType pushRemindType() {
        return EMPushManager.EMPushRemindType.values()[((EMAConversation) this.emaObject).remindType()];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setExtField(String str) {
        if (!isChatThread()) {
            ((EMAConversation) this.emaObject)._setExtField(str);
        }
    }

    public List<EMMessage> searchMsgFromDB(EMMessage.Type type, long j11, int i11, String str, EMSearchDirection eMSearchDirection) {
        return searchMsgFromDB(EnumSet.of(type), j11, i11, str, eMSearchDirection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> searchMsgFromDB(Set<EMMessage.Type> set, long j11, int i11, String str, EMSearchDirection eMSearchDirection) {
        int i12;
        List<EMMessage> arrayList;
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
        List<EMAMessage> listSearchMessages = ((EMAConversation) this.emaObject).searchMessages(i12, j11, i11, str, eMSearchDirection == EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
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

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> searchMsgFromDB(String str, long j11, int i11, String str2, EMSearchDirection eMSearchDirection) {
        List<EMMessage> arrayList;
        List<EMAMessage> listSearchMessages = ((EMAConversation) this.emaObject).searchMessages(str, j11, i11, str2, eMSearchDirection == EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN);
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

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> searchMsgFromDB(String str, long j11, int i11, String str2, EMSearchDirection eMSearchDirection, EMMessageSearchScope eMMessageSearchScope) {
        List<EMMessage> arrayList;
        List<EMAMessage> listSearchMessages = ((EMAConversation) this.emaObject).searchMessages(str, j11, i11, str2, (eMSearchDirection == EMSearchDirection.UP ? EMAConversation.EMASearchDirection.UP : EMAConversation.EMASearchDirection.DOWN).ordinal(), eMMessageSearchScope.ordinal());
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

    /* JADX WARN: Multi-variable type inference failed */
    public List<EMMessage> searchMsgFromDB(long j11, long j12, int i11) {
        List<EMMessage> arrayList;
        List<EMAMessage> listSearchMessages = ((EMAConversation) this.emaObject).searchMessages(j11, j12, i11);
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
