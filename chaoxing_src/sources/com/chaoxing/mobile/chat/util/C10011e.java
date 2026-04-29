package com.chaoxing.mobile.chat.util;

import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10011e {
    /* renamed from: d */
    public static EMMessage m38200d(EMMessage cmdMsg, String tipStr) {
        return m38201e(cmdMsg, tipStr, 0);
    }

    /* renamed from: e */
    public static EMMessage m38201e(EMMessage cmdMsg, String tipStr, int textColor) {
        return m38197a(0, cmdMsg, tipStr, textColor);
    }

    /* renamed from: j */
    public static void m38206j(EMMessage cmdMsg, String tipStr, long msgTime) {
        m38207k(cmdMsg, tipStr, msgTime, 0);
    }

    /* renamed from: k */
    public static void m38207k(EMMessage cmdMsg, String tipStr, long msgTime, int textColor) {
        m38202f(0, cmdMsg, tipStr, msgTime, textColor);
    }

    /* renamed from: a */
    public static EMMessage m38197a(int type, EMMessage cmdMsg, String tipStr, int textColor) {
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg(tipStr);
        chatMessageTip.setType(type);
        chatMessageTip.setTextColor(textColor);
        return m38198b(cmdMsg, chatMessageTip);
    }

    /* renamed from: l */
    public static void m38208l(int type, EMMessage message, String tip) {
        if (message == null) {
            return;
        }
        message.setStatus(EMMessage.Status.FAIL);
        message.setMsgTime(System.currentTimeMillis());
        m38202f(type, message, tip, 0L, -499359);
    }

    /* renamed from: b */
    public static EMMessage m38198b(EMMessage cmdMsg, ChatMessageTip chatMessageTip) {
        EMMessage eMMessageCreateSendMessage;
        if (cmdMsg.direct() == EMMessage.Direct.RECEIVE) {
            eMMessageCreateSendMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        } else {
            eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        }
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        try {
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setFrom(cmdMsg.getFrom());
        eMMessageCreateSendMessage.setChatType(cmdMsg.getChatType());
        eMMessageCreateSendMessage.setMsgTime(System.currentTimeMillis());
        if (eMMessageCreateSendMessage.getChatType() != EMMessage.ChatType.Chat || eMMessageCreateSendMessage.direct() != EMMessage.Direct.RECEIVE) {
            eMMessageCreateSendMessage.setTo(cmdMsg.getTo());
        }
        return eMMessageCreateSendMessage;
    }

    /* renamed from: c */
    public static EMMessage m38199c(EMMessage emMessage, ChatMessageTip chatMessageTip, boolean isLimit) {
        EMMessage eMMessageCreateSendMessage;
        long jCurrentTimeMillis;
        if (emMessage.direct() == EMMessage.Direct.RECEIVE) {
            eMMessageCreateSendMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        } else {
            eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        }
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        try {
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setFrom(emMessage.getFrom());
        eMMessageCreateSendMessage.setChatType(emMessage.getChatType());
        if (isLimit) {
            jCurrentTimeMillis = emMessage.getMsgTime() + 1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        eMMessageCreateSendMessage.setMsgTime(jCurrentTimeMillis);
        if (eMMessageCreateSendMessage.getChatType() != EMMessage.ChatType.Chat || eMMessageCreateSendMessage.direct() != EMMessage.Direct.RECEIVE) {
            eMMessageCreateSendMessage.setTo(emMessage.getTo());
        }
        return eMMessageCreateSendMessage;
    }

    /* renamed from: f */
    public static void m38202f(int type, EMMessage cmdMsg, String tipStr, long msgTime, int textColor) {
        EMMessage eMMessageM38197a = m38197a(type, cmdMsg, tipStr, textColor);
        if (msgTime > 0) {
            eMMessageM38197a.setMsgTime(msgTime);
        }
        eMMessageM38197a.setLocalTime(cmdMsg.localTime());
        C8717g0.m33237I0(eMMessageM38197a);
    }

    /* renamed from: g */
    public static void m38203g(EMMessage cmdMsg, ChatMessageTip tip) {
        C8717g0.m33237I0(m38198b(cmdMsg, tip));
    }

    /* renamed from: h */
    public static void m38204h(EMMessage msg, ChatMessageTip tip, boolean isLimit) {
        C8717g0.m33237I0(m38199c(msg, tip, isLimit));
    }

    /* renamed from: i */
    public static void m38205i(EMMessage cmdMsg, String tipStr) {
        C8717g0.m33237I0(m38200d(cmdMsg, tipStr));
    }
}
