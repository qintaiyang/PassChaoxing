package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.umeng.analytics.MobclickAgent;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32545d0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8722h0 extends C10880b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.h0$a */
    public class a implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f28855a;

        /* renamed from: b */
        public final /* synthetic */ EMCallBack f28856b;

        public a(final EMMessage val$message, final EMCallBack val$emCallBack) {
            this.f28855a = val$message;
            this.f28856b = val$emCallBack;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String s11) {
            EMCallBack eMCallBack = this.f28856b;
            if (eMCallBack != null) {
                eMCallBack.onError(i11, s11);
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String s11) {
            EMCallBack eMCallBack = this.f28856b;
            if (eMCallBack != null) {
                eMCallBack.onProgress(i11, s11);
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            ChattingActivity.m35007Ea(C8722h0.this.f36805a, this.f28855a);
            EMCallBack eMCallBack = this.f28856b;
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
            C8717g0.m33310t0().m33340O1(this.f28855a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.h0$b */
    public class b implements EMCallBack {

        /* renamed from: a */
        public String f28858a;

        public b(String conversationId) {
            this.f28858a = conversationId;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22935D("sendAttachments onError = " + error + " ; code = " + code);
            EventBus.getDefault().post(new C32545d0(this.f28858a));
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22935D("sendAttachments onSuccess....");
            EventBus.getDefault().post(new C32545d0(this.f28858a));
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* renamed from: e */
    public boolean m33444e(String toChatUsername, boolean isGoupChat, Attachment attachment, EMCallBack emCallBack) {
        EMMessage eMMessageM33442c;
        if (attachment == null) {
            return false;
        }
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course == null) {
                return false;
            }
            if (att_chat_course.getMsgStatus() == 1) {
                if (att_chat_course.getType() == 2) {
                    String title = att_chat_course.getTitle();
                    if (!TextUtils.isEmpty(att_chat_course.getSubTitle())) {
                        title = title + "\n" + att_chat_course.getSubTitle();
                    }
                    eMMessageM33442c = m33441b(toChatUsername, title);
                } else {
                    eMMessageM33442c = m33442c(toChatUsername, attachment);
                }
                C8717g0.m33237I0(eMMessageM33442c);
                return true;
            }
        }
        return m33445f(toChatUsername, isGoupChat, C41243d.m166798a().m107913D(attachment), C8280a.m31748c(attachment), emCallBack);
    }

    /* renamed from: g */
    public boolean m33446g(String toChatUsername, boolean isGoupChat, List<Attachment> attachmentLIst) {
        if (attachmentLIst == null || attachmentLIst.isEmpty()) {
            return false;
        }
        Iterator<Attachment> it = attachmentLIst.iterator();
        boolean z11 = true;
        while (it.hasNext()) {
            if (!m33443d(toChatUsername, isGoupChat, it.next())) {
                z11 = false;
            }
        }
        return z11;
    }

    /* renamed from: h */
    public boolean m33447h(String toChatUsername, boolean isGoupChat, final EMMessage message) {
        return m33448i(toChatUsername, isGoupChat, message, null);
    }

    /* renamed from: b */
    public static EMMessage m33441b(String toChatUsername, String text) {
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg(text);
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        try {
            eMMessageCreateReceiveMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageCreateReceiveMessage.setTo(toChatUsername);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateReceiveMessage.setMsgTime(System.currentTimeMillis());
        return eMMessageCreateReceiveMessage;
    }

    /* renamed from: c */
    public static EMMessage m33442c(String toChatUsername, Attachment attachment) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("欢迎使用");
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageCreateSendMessage.setTo(toChatUsername);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.setMsgTime(System.currentTimeMillis());
        return eMMessageCreateSendMessage;
    }

    /* renamed from: d */
    public boolean m33443d(String toChatUsername, boolean isGoupChat, Attachment attachment) {
        return m33444e(toChatUsername, isGoupChat, attachment, new b(toChatUsername));
    }

    /* renamed from: f */
    public boolean m33445f(String toChatUsername, boolean isGoupChat, String attachmentStr, String attType, EMCallBack emCallBack) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("[" + attType + "]"));
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(attachmentStr));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return m33448i(toChatUsername, isGoupChat, eMMessageCreateSendMessage, emCallBack);
    }

    /* renamed from: i */
    public boolean m33448i(String toChatUsername, boolean isGoupChat, final EMMessage message, final EMCallBack emCallBack) {
        if (isGoupChat) {
            message.setChatType(EMMessage.ChatType.GroupChat);
        }
        message.setTo(toChatUsername);
        message.setStatus(EMMessage.Status.INPROGRESS);
        if (message.getBody() instanceof EMImageMessageBody) {
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) message.getBody();
            if (!eMImageMessageBody.isSendOriginalImage()) {
                eMImageMessageBody.setLocalUrl(C22802x.m91555t(eMImageMessageBody.getLocalUrl()));
            }
            eMImageMessageBody.setSendOriginalImage(true);
        }
        message.setMessageStatusCallback(new a(message, emCallBack));
        message.setAttribute("fromPuid", AccountManager.m97946E().m97969F().getPuid());
        if (C8717g0.m33293l1()) {
            if (emCallBack != null) {
                emCallBack.onError(-100, C6759c.m24571b(C8207R.string.message_error_user_type_0));
            }
            C10011e.m38208l(31, message, C6759c.m24571b(C8207R.string.message_error_user_type_0));
            return false;
        }
        ChatRecordManager.m32615r1(this.f36805a, message);
        C10008c0.m38184i().m38191n(message);
        MobclickAgent.onEvent(this.f36805a, "sendMessage");
        return true;
    }

    public C8722h0(Context mContext) {
        super(mContext);
    }
}
