package com.chaoxing.mobile.chat.manager;

import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.bean.InviteExt;
import com.chaoxing.mobile.chat.util.C10033r;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.EMFetchMessageOption;
import com.hyphenate.chat.EMMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import p514df.C32561l0;
import p514df.C32574s;
import p638hy.C33722g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8734j2 {

    /* renamed from: a */
    public static final String f28900a = "FetchEMMessageManager";

    /* renamed from: b */
    public static final String f28901b = "KEY_NEED_LOAD_MESSAGE";

    /* renamed from: c */
    public static final int f28902c = 50;

    /* renamed from: d */
    public static volatile C8734j2 f28903d;

    /* renamed from: e */
    public static Map<String, EMMessage> f28904e = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.j2$a */
    public class a extends Thread {
        final /* synthetic */ String val$chatMsgTip;
        final /* synthetic */ EMMessage val$emMessage;

        public a(final String val$chatMsgTip, final EMMessage val$emMessage) {
            this.val$chatMsgTip = val$chatMsgTip;
            this.val$emMessage = val$emMessage;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                InviteExt inviteExt = (InviteExt) C10033r.m38320g().m38325h(((ChatMessageTip) C10033r.m38320g().m38325h(this.val$chatMsgTip, ChatMessageTip.class)).getInviteExt(), InviteExt.class);
                if (inviteExt == null || inviteExt.getMessageIds().isEmpty()) {
                    C8734j2.this.m33483g(this.val$emMessage);
                } else {
                    C8734j2.this.m33481d(this.val$emMessage, inviteExt.getMessageIds());
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(C8734j2.f28900a, "JSONObject e", e11);
                C8734j2.this.m33483g(this.val$emMessage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.j2$b */
    public class b implements EMValueCallBack<EMCursorResult<EMMessage>> {

        /* renamed from: a */
        public final /* synthetic */ List f28905a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f28906b;

        public b(final List val$needMessageIds, final EMMessage val$message) {
            this.f28905a = val$needMessageIds;
            this.f28906b = val$message;
        }

        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMCursorResult<EMMessage> value) {
            List<EMMessage> list;
            C6335d.m22919d().m23008u().mo22909i(C8734j2.f28900a, "asyncFetchHistoryMessage...onSuccess = ");
            if (value != null && (list = (List) value.getData()) != null) {
                ArrayList arrayList = new ArrayList();
                for (EMMessage eMMessage : list) {
                    if (this.f28905a.contains(eMMessage.getMsgId())) {
                        arrayList.add(eMMessage);
                    }
                }
                if (arrayList.size() > 0) {
                    C6335d.m22919d().m23008u().mo22909i(C8734j2.f28900a, "asyncFetchHistoryMessage...importMessages = " + arrayList.size());
                    EMClient.getInstance().chatManager().importMessages(arrayList);
                    EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.f28906b.conversationId());
                    if (conversation != null) {
                        conversation.markAllMessagesAsRead();
                    }
                }
            }
            this.f28906b.setAttribute(C8734j2.f28901b, false);
            C8734j2.this.m33483g(this.f28906b);
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32574s(this.f28906b.conversationId()));
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int i11, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C8734j2.f28900a, "asyncFetchHistoryMessages onError = " + i11 + " = " + s11);
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }
    }

    /* renamed from: c */
    public synchronized void m33480c(EMMessage message) {
        if (message != null) {
            if (!f28904e.containsKey(message.getMsgId())) {
                f28904e.put(message.getMsgId(), message);
                m33482f(message);
            }
        }
    }

    /* renamed from: f */
    public synchronized void m33482f(EMMessage emMessage) {
        if (emMessage != null) {
            String stringAttribute = emMessage.getStringAttribute(C8560b.f28090a, null);
            if (!TextUtils.isEmpty(stringAttribute)) {
                new a(stringAttribute, emMessage).start();
            }
        }
    }

    /* renamed from: e */
    public static C8734j2 m33479e() {
        if (f28903d == null) {
            synchronized (C8734j2.class) {
                try {
                    if (f28903d == null) {
                        f28903d = new C8734j2();
                    }
                } finally {
                }
            }
        }
        return f28903d;
    }

    /* renamed from: d */
    public final void m33481d(EMMessage message, List<String> needMessageIds) {
        if (message == null || needMessageIds == null || needMessageIds.isEmpty()) {
            C6335d.m22919d().m23008u().mo22909i(f28900a, "asyncFetchHistoryMessages null");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28900a, "asyncFetchHistoryMessage..." + message.getMsgId() + " = " + needMessageIds.size());
        EMFetchMessageOption eMFetchMessageOption = new EMFetchMessageOption();
        eMFetchMessageOption.setDirection(EMConversation.EMSearchDirection.UP);
        eMFetchMessageOption.setIsSave(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(EMMessage.Type.TXT);
        arrayList.add(EMMessage.Type.IMAGE);
        arrayList.add(EMMessage.Type.VIDEO);
        arrayList.add(EMMessage.Type.LOCATION);
        arrayList.add(EMMessage.Type.VOICE);
        arrayList.add(EMMessage.Type.FILE);
        arrayList.add(EMMessage.Type.COMBINE);
        arrayList.add(EMMessage.Type.CUSTOM);
        eMFetchMessageOption.setMsgTypes(arrayList);
        EMClient.getInstance().chatManager().asyncFetchHistoryMessages(message.conversationId(), EMConversation.EMConversationType.GroupChat, 50, message.getMsgId(), eMFetchMessageOption, new b(needMessageIds, message));
    }

    /* renamed from: g */
    public final void m33483g(EMMessage emMessage) {
        if (emMessage != null) {
            emMessage.setAttribute(f28901b, false);
            f28904e.remove(emMessage.getMsgId());
        }
    }
}
