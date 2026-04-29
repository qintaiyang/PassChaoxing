package com.chaoxing.mobile.chat.manager;

import com.chaoxing.android.log.C6335d;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p514df.C32561l0;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8705d3 {

    /* renamed from: a */
    public static final String f28551a = "MsgReadSyncManager";

    /* renamed from: b */
    public static C8705d3 f28552b;

    /* renamed from: b */
    public static C8705d3 m33038b() {
        if (f28552b == null) {
            f28552b = new C8705d3();
        }
        return f28552b;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a9 A[PHI: r6
  0x00a9: PHI (r6v2 int) = (r6v1 int), (r6v3 int) binds: [B:14:0x0074, B:18:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object m33037a(EMConversation eMConversation, long j11, String str, int i11) {
        List<EMMessage> allMessages = eMConversation.getAllMessages();
        int size = allMessages.size();
        C6335d.m22919d().m23008u().mo22909i(f28551a, "makeAllMsgIsRead for..." + size);
        int size2 = allMessages.size() - 1;
        boolean z11 = false;
        int i12 = 0;
        while (true) {
            if (size2 < 0) {
                break;
            }
            EMMessage eMMessage = allMessages.get(size2);
            if (!z11 && eMMessage.getMsgTime() <= j11) {
                if (i12 == 0) {
                    int unreadMsgCount = eMConversation.getUnreadMsgCount();
                    C6335d.m22919d().m23008u().mo22909i(f28551a, str + "=mark markAllMessagesAsRead..." + unreadMsgCount);
                    if (unreadMsgCount > 0) {
                        eMConversation.markAllMessagesAsRead();
                    }
                } else {
                    z11 = true;
                    if (!eMMessage.isUnread()) {
                    }
                }
            } else if (!eMMessage.isUnread()) {
                i12++;
                if (z11) {
                    C6335d.m22919d().m23008u().mo22909i(f28551a, str + "=mark updateMessage..." + eMMessage.getMsgId());
                    eMConversation.markMessageAsRead(eMMessage.getMsgId());
                }
                if (i12 == i11) {
                    break;
                }
                if (size2 == 0) {
                    if (!eMMessage.isUnread() && size >= 500) {
                        int unreadMsgCount2 = eMConversation.getUnreadMsgCount();
                        if (unreadMsgCount2 > 0) {
                            eMConversation.markAllMessagesAsRead();
                        }
                        C6335d.m22919d().m23008u().mo22909i(f28551a, str + "=makeAllMsgIsRead >500..." + size + "=" + eMMessage.getMsgTime() + " ;unreadMsgCount = " + unreadMsgCount2);
                    } else {
                        allMessages = eMConversation.loadMoreMsgFromDB(eMMessage.getMsgId(), 50);
                        if (allMessages == null || allMessages.isEmpty()) {
                            break;
                        }
                        size2 = allMessages.size();
                        size += allMessages.size();
                        C6335d.m22919d().m23008u().mo22909i(f28551a, "makeAllMsgIsRead i=0..." + size);
                    }
                }
                size2--;
            }
        }
        EventBus.getDefault().post(new C32561l0());
        return null;
    }

    /* renamed from: c */
    public void m33039c(final String convId, EMConversation.EMConversationType type, final long msgTime) {
        C6335d.m22919d().m23008u().mo22909i(f28551a, "makeAllMsgIsRead..." + convId + "; = " + msgTime);
        final EMConversation conversation = EMClient.getInstance().chatManager().getConversation(convId, type);
        if (conversation == null) {
            C6335d.m22919d().m23008u().mo22909i(f28551a, "makeAllMsgIsRead emConversation == null");
            return;
        }
        final int unreadMsgCount = conversation.getUnreadMsgCount();
        if (unreadMsgCount == 0) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.c3
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8705d3.m33037a(conversation, msgTime, convId, unreadMsgCount);
            }
        }).execute();
    }
}
