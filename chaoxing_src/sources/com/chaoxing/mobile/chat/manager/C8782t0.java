package com.chaoxing.mobile.chat.manager;

import android.text.TextUtils;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import de.C32535s;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1062wu.C41236a;
import p1062wu.C41238c;
import p1063wv.C41243d;
import p514df.C32545d0;
import p978u5.AbstractC40454m;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.C41630b;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8782t0 {

    /* renamed from: d */
    public static final String f29350d = "ChatRobotMessageManager";

    /* renamed from: e */
    public static volatile C8782t0 f29351e;

    /* renamed from: a */
    public String f29352a;

    /* renamed from: b */
    public ConcurrentHashMap<String, AbstractC40454m> f29353b = new ConcurrentHashMap<>();

    /* renamed from: c */
    public final c f29354c = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t0$a */
    public class a implements InterfaceC39534f<String> {
        public a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(C8782t0.f29350d, "questionToCustomerService onFailure" + t11.toString());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            C6335d.m22919d().m23008u().mo22909i(C8782t0.f29350d, "questionToCustomerService onResponse" + response.m160418h());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t0$b */
    public class b extends c {
        public b() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8782t0.c, com.chaoxing.aicore.persistent.message.MessageCenter.C5784b, com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: J4 */
        public void mo19343J4(AbstractC40454m message, MessageSetting setting) {
            if (!TextUtils.equals(message.m164499u(), C41238c.f149737a)) {
                return;
            }
            C6335d.m22919d().mo22909i(C8782t0.f29350d, " = onReceiveMessageUpdate = " + message.mo19406u0());
        }

        @Override // com.chaoxing.mobile.chat.manager.C8782t0.c, com.chaoxing.aicore.persistent.message.MessageCenter.C5784b, com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: K2 */
        public void mo19344K2(AbstractC40454m message) {
            if (TextUtils.equals(message.m164499u(), C41238c.f149737a)) {
                C6335d.m22919d().mo22909i(C8782t0.f29350d, message.m164478j() + " = " + message.m164497t() + " = onReceiveMessage =  = " + message.mo19406u0());
                String strM164478j = message.m164478j();
                C8782t0.this.m34087g(strM164478j, message);
                if (this.f29357a != null) {
                    EventBus.getDefault().post(new C32545d0(this.f29357a.conversationId()));
                }
                boolean zM166790b = C41238c.m166790b(message);
                if (!TextUtils.isEmpty(strM164478j) && zM166790b) {
                    C6335d.m22919d().mo22909i(C8782t0.f29350d, message.m164478j() + " = onReceiveMessage end =" + message);
                    EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
                    EMMessage message2 = EMClient.getInstance().chatManager().getMessage(message.m164478j());
                    if (message2 != null) {
                        message2.setAttribute(ChatRecordManager.f28231R, C41243d.m166798a().m107913D(C41236a.m166778m(message)));
                        eMChatManagerChatManager.updateMessage(message2);
                        C8782t0.this.f29352a = null;
                    }
                    C8782t0.this.m34088h();
                }
            }
        }
    }

    /* renamed from: d */
    public static C8782t0 m34083d() {
        if (f29351e == null) {
            synchronized (C8782t0.class) {
                try {
                    if (f29351e == null) {
                        f29351e = new C8782t0();
                    }
                } finally {
                }
            }
        }
        return f29351e;
    }

    /* renamed from: e */
    public AbstractC40454m m34085e(String id2) {
        return this.f29353b.get(id2);
    }

    /* renamed from: f */
    public final String m34086f(EMConversation conversation, EMMessage message, String from, String atToInfo, JSONObject replyInfoJson) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        eMMessageCreateReceiveMessage.setBody(new EMTextMessageBody("[智能回复]"));
        eMMessageCreateReceiveMessage.setUnread(false);
        eMMessageCreateReceiveMessage.setAttribute(ChatRecordManager.f28229P, message.getMsgId());
        eMMessageCreateReceiveMessage.setAttribute(ChatRecordManager.f28232S, true);
        eMMessageCreateReceiveMessage.setFrom(from);
        eMMessageCreateReceiveMessage.setAttribute("atToInfo", atToInfo);
        if (replyInfoJson != null) {
            eMMessageCreateReceiveMessage.setAttribute("replyInfo", replyInfoJson);
        }
        eMMessageCreateReceiveMessage.setTo(message.conversationId());
        eMMessageCreateReceiveMessage.setChatType(message.getChatType());
        EMMessage message2 = EMClient.getInstance().chatManager().getMessage(message.getMsgId());
        if (message2 != null) {
            eMMessageCreateReceiveMessage.setLocalTime(message2.getMsgTime() + 1);
            eMMessageCreateReceiveMessage.setMsgTime(message2.getMsgTime() + 1);
        } else {
            eMMessageCreateReceiveMessage.setLocalTime(message.getMsgTime() + C23470c.f86893b);
            eMMessageCreateReceiveMessage.setMsgTime(message.getMsgTime() + C23470c.f86893b);
        }
        String msgId = eMMessageCreateReceiveMessage.getMsgId();
        this.f29352a = msgId;
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        aiAnswerWaitMessageM19395o.m164465c0(AiPlatform.cx_chat);
        aiAnswerWaitMessageM19395o.m164458Y(msgId);
        m34087g(msgId, aiAnswerWaitMessageM19395o);
        if (conversation != null) {
            conversation.insertMessage(eMMessageCreateReceiveMessage);
        }
        return msgId;
    }

    /* renamed from: j */
    public void m34090j(EMConversation conversation, EMMessage msg, String robotId, String robotPuid, String robotTuid, String question) {
        String strM34086f;
        JSONObject jSONObject;
        ChatMsgReply chatMsgReplyM33734U0;
        String str = "";
        if (msg == null || TextUtils.isEmpty(question)) {
            C6335d.m22919d().m23008u().mo22907e(f29350d, "requestRobot msg || question is null= " + msg + " = " + question);
            return;
        }
        m34084b();
        this.f29354c.f29357a = conversation;
        C6335d.m22919d().m23008u().mo22909i(f29350d, "requestRobot..." + question);
        AiRobotConfig aiRobotConfigM18992g = new AiRobotConfig.C5686b().m18993h(C41630b.f151111a).m18994i(C41630b.f151112b).m18996k(robotId).m18992g();
        String string = null;
        try {
            String strM34082c = m34082c("");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("robotId", robotId);
            jSONObject2.put("robotUid", robotPuid);
            jSONObject2.put("robotTuid", robotTuid);
            jSONObject2.put("atToInfo", strM34082c);
            jSONObject2.put("to", msg.conversationId());
            jSONObject2.put("chatType", msg.getChatType() == EMMessage.ChatType.GroupChat ? 0 : 1);
            jSONObject2.put("questionMessageId", msg.getMsgId());
            try {
                chatMsgReplyM33734U0 = C8768q1.m33734U0(msg, null);
            } catch (Exception unused) {
            }
            if (chatMsgReplyM33734U0 != null) {
                jSONObject = new JSONObject(C41243d.m166798a().m107913D(chatMsgReplyM33734U0));
                try {
                    jSONObject2.put("replyInfo", jSONObject);
                } catch (Exception unused2) {
                }
            } else {
                jSONObject = null;
            }
            strM34086f = m34086f(conversation, msg, robotTuid, strM34082c, jSONObject);
            jSONObject2.put("tempMessageId", this.f29352a);
            try {
                EventBus.getDefault().post(new C32545d0(conversation.conversationId()));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("name", "chatRobotInfo");
                jSONObject3.put("value", jSONObject2);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject3);
                string = jSONArray.toString();
            } catch (JSONException unused3) {
                str = strM34086f;
                strM34086f = str;
                C41238c.m166793e(strM34086f, question, "@" + AccountManager.m97946E().m97969F().getName() + "：", string, aiRobotConfigM18992g);
            }
        } catch (JSONException unused4) {
        }
        C41238c.m166793e(strM34086f, question, "@" + AccountManager.m97946E().m97969F().getName() + "：", string, aiRobotConfigM18992g);
    }

    /* renamed from: c */
    public static String m34082c(String atToInfoStr) {
        try {
            Account accountM97969F = AccountManager.m97946E().m97969F();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new AtToInfo(accountM97969F.getUid(), accountM97969F.getName(), accountM97969F.getPuid()));
            return new JSONArray(C41243d.m166798a().m107913D(arrayList)).toString();
        } catch (Exception unused) {
            return atToInfoStr;
        }
    }

    /* renamed from: b */
    public final void m34084b() {
        MessageCenter.m19324q().m19331k(this.f29354c);
    }

    /* renamed from: g */
    public void m34087g(String id2, AbstractC40454m message) {
        if (!TextUtils.isEmpty(id2) && message != null) {
            this.f29353b.put(id2, message);
        }
    }

    /* renamed from: h */
    public final void m34088h() {
        MessageCenter.m19324q().m19342z(this.f29354c);
    }

    /* renamed from: i */
    public void m34089i(String id2) {
        if (!TextUtils.isEmpty(id2)) {
            this.f29353b.remove(id2);
        }
    }

    /* renamed from: k */
    public void m34091k(String question, String robotUid, String groupId) {
        String string;
        if (!TextUtils.isEmpty(question) && !TextUtils.isEmpty(robotUid)) {
            C6335d.m22919d().m23008u().mo22909i(f29350d, "questionToCustomerService...");
            String uid = AccountManager.m97946E().m97969F().getUid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String name = AccountManager.m97946E().m97969F().getName();
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new AtToInfo(uid, name, puid));
                string = new JSONArray(C41243d.m166798a().m107913D(arrayList)).toString();
            } catch (Exception e11) {
                e11.printStackTrace();
                string = "";
            }
            ((InterfaceC41629a) C32535s.m132430b().m135168c("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168581i0(question, puid, groupId, name, string, robotUid, "").mo160392i(new a());
            return;
        }
        C6335d.m22919d().m23008u().mo22907e(f29350d, "question || robotUid is null= " + question + " = " + robotUid);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t0$c */
    public static class c extends MessageCenter.C5784b {

        /* renamed from: a */
        public EMConversation f29357a;

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.C5784b, com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: K2 */
        public void mo19344K2(AbstractC40454m message) {
        }

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.C5784b, com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: m4 */
        public void mo19346m4(AiTipMessage message) {
        }

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.C5784b, com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: S8 */
        public void mo19345S8() {
        }

        @Override // com.chaoxing.aicore.persistent.message.MessageCenter.C5784b, com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
        /* renamed from: J4 */
        public void mo19343J4(AbstractC40454m message, MessageSetting setting) {
        }
    }
}
