package com.chaoxing.mobile.chat.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.PacketReceiveInfo;
import com.chaoxing.mobile.chat.manager.C8740k3;
import com.chaoxing.mobile.chat.p217ui.OpenRedPacketActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import junit.framework.C35212b;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10014f0 {

    /* renamed from: a */
    public static String f33497a = "<font color=\"#fb9d3b\">红包</font>";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.f0$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ Context f33498a;

        /* renamed from: b */
        public final /* synthetic */ ChatMessageTip f33499b;

        public a(final Context val$context, final ChatMessageTip val$chatMessageTip) {
            this.f33498a = val$context;
            this.f33499b = val$chatMessageTip;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C10014f0.m38229h(this.f33498a, this.f33499b.getId());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-287429);
        }
    }

    /* renamed from: f */
    public static void m38227f(Context context, String redPacketId) {
        m38228g(context, redPacketId, 0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.f0$b */
    public class b extends ClickableSpan {
        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-287429);
        }
    }

    /* renamed from: b */
    public static EMMessage m38223b(PacketReceiveInfo packetReceiveInfo, String groupId) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("红包");
        String str = "你领取了自己发的" + f33497a;
        if (packetReceiveInfo.getReceiveOver() == 1) {
            str = str + "，你的红包已被领完";
        }
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg(str);
        chatMessageTip.setType(1);
        chatMessageTip.setId(packetReceiveInfo.getPacketId());
        try {
            eMMessageCreateReceiveMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(packetReceiveInfo.getReceiveId());
        eMMessageCreateReceiveMessage.setTo(groupId);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateReceiveMessage.setMsgTime(System.currentTimeMillis());
        return eMMessageCreateReceiveMessage;
    }

    /* renamed from: c */
    public static EMMessage m38224c(EMMessage message, PacketReceiveInfo packetReceiveInfo) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("红包");
        String receiveName = packetReceiveInfo.getReceiveName();
        if (receiveName.length() > 10) {
            receiveName = receiveName.substring(0, 9) + C35212b.f133044f;
        }
        String str = (receiveName + "领取了你的") + f33497a;
        if (packetReceiveInfo.getReceiveOver() == 1) {
            str = str + "，你的红包已被领完";
        }
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg(str);
        chatMessageTip.setType(1);
        chatMessageTip.setId(packetReceiveInfo.getPacketId());
        try {
            eMMessageCreateReceiveMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.setMsgId(message.getMsgId());
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(message.getFrom());
        if (message.getChatType() != EMMessage.ChatType.Chat) {
            eMMessageCreateReceiveMessage.setTo(message.getTo());
        }
        eMMessageCreateReceiveMessage.setChatType(message.getChatType());
        eMMessageCreateReceiveMessage.setMsgTime(message.getMsgTime());
        return eMMessageCreateReceiveMessage;
    }

    /* renamed from: e */
    public static Spannable m38226e(String tip) {
        int iIndexOf = tip.indexOf(f33497a);
        if (iIndexOf < 0) {
            return new SpannableString(tip);
        }
        SpannableString spannableString = new SpannableString(tip.replace(f33497a, "红包"));
        spannableString.setSpan(new b(), iIndexOf, iIndexOf + 2, 33);
        return spannableString;
    }

    /* renamed from: h */
    public static void m38229h(Context context, String id2) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87132kb(id2, 0));
        webViewerParams.setUseClientTool(3);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static Spannable m38225d(final Context context, final ChatMessageTip chatMessageTip) {
        String msg = chatMessageTip.getMsg();
        int iIndexOf = msg.indexOf(f33497a);
        SpannableString spannableString = new SpannableString(msg.replace(f33497a, "红包"));
        spannableString.setSpan(new a(context, chatMessageTip), iIndexOf, iIndexOf + 2, 33);
        return spannableString;
    }

    /* renamed from: g */
    public static void m38228g(Context context, String redPacketId, int from) {
        if (C8740k3.m33515a(context).m33516b(redPacketId) != 0) {
            m38229h(context, redPacketId);
            return;
        }
        Intent intent = new Intent(context, (Class<?>) OpenRedPacketActivity.class);
        intent.putExtra("redPacketId", redPacketId);
        if (from > 0) {
            intent.putExtra(C10883e.f36843a, from);
        }
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }
}
