package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.bean.ChatMsgBody;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.manager.C8727i0;
import com.chaoxing.mobile.chat.manager.C8804x2;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10032q;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.ChatRecordItemView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import p1063wv.C41243d;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TextMessageView extends LinearLayout {

    /* renamed from: a */
    public TextView f34290a;

    /* renamed from: b */
    public RelativeLayout f34291b;

    /* renamed from: c */
    public TextView f34292c;

    /* renamed from: d */
    public TextView f34293d;

    /* renamed from: e */
    public TextView f34294e;

    /* renamed from: f */
    public ImageMessageReplyView f34295f;

    /* renamed from: g */
    public View f34296g;

    /* renamed from: h */
    public InterfaceC8612c f34297h;

    /* renamed from: i */
    public EMMessage f34298i;

    /* renamed from: j */
    public boolean f34299j;

    /* renamed from: k */
    public int f34300k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.TextMessageView$a */
    public class ViewOnClickListenerC10174a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f34301a;

        public ViewOnClickListenerC10174a(final String val$msgId) {
            this.f34301a = val$msgId;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TextMessageView.this.f34297h != null) {
                TextMessageView.this.f34297h.mo32477R1(this.f34301a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.TextMessageView$b */
    public class ViewOnClickListenerC10175b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f34303a;

        public ViewOnClickListenerC10175b(final String val$msgId) {
            this.f34303a = val$msgId;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TextMessageView.this.f34297h != null) {
                TextMessageView.this.f34297h.mo32477R1(this.f34303a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.TextMessageView$c */
    public class C10176c implements Observer<File> {

        /* renamed from: a */
        public final /* synthetic */ String f34305a;

        public C10176c(final String val$imageId) {
            this.f34305a = val$imageId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable File file) {
            C8804x2.m34256h().m34257g(this.f34305a, EMMessage.Status.SUCCESS.ordinal());
            if (file != null && TextMessageView.this.f34297h != null) {
                TextMessageView.this.f34297h.notifyDataSetChanged();
            }
        }
    }

    public TextMessageView(Context context) {
        super(context);
    }

    public TextMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: d */
    public void m38858d(ChatRecordItemView.C10070h0 callBack) {
        String messageTo;
        EMMessage eMMessage = this.f34298i;
        if (eMMessage == null) {
            C6335d.m22919d().mo22954v("emMessage is null");
            return;
        }
        String stringAttribute = eMMessage.getStringAttribute("replyInfo", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            m38859e();
            return;
        }
        ChatMsgReply chatMsgReplyM153793e = C8727i0.m33466g().m153793e(this.f34298i.getMsgId());
        if (chatMsgReplyM153793e == null) {
            chatMsgReplyM153793e = (ChatMsgReply) C41243d.m166798a().m107935r(stringAttribute, ChatMsgReply.class);
        }
        if (chatMsgReplyM153793e == null) {
            m38859e();
            return;
        }
        C8727i0.m33466g().mo38185a(this.f34298i.getMsgId(), chatMsgReplyM153793e);
        this.f34291b.setVisibility(0);
        this.f34296g.setVisibility(0);
        ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(chatMsgReplyM153793e.getUid());
        String showName = contactPersonInfoM139874Q != null ? contactPersonInfoM139874Q.getShowName() : null;
        if (TextUtils.isEmpty(showName)) {
            showName = chatMsgReplyM153793e.getName();
        }
        this.f34292c.setText(showName);
        this.f34293d.setText(C22785o0.m91434a(chatMsgReplyM153793e.getTimestamp()));
        ChatMsgBody body = chatMsgReplyM153793e.getBody();
        this.f34294e.setVisibility(8);
        this.f34295f.setVisibility(8);
        if (body.isText()) {
            this.f34294e.setText(SmileUtils.getSmiledText(getContext(), chatMsgReplyM153793e.getBody().getContent(), 0));
            this.f34294e.setVisibility(0);
            this.f34291b.setOnClickListener(new ViewOnClickListenerC10174a(chatMsgReplyM153793e.getMessageId()));
            return;
        }
        if (chatMsgReplyM153793e.isGroup()) {
            messageTo = chatMsgReplyM153793e.getMessageGroupId();
        } else {
            String uid = AccountManager.m97946E().m97969F().getUid();
            String messageFrom = chatMsgReplyM153793e.getMessageFrom();
            messageTo = !TextUtils.equals(uid, messageFrom) ? messageFrom : chatMsgReplyM153793e.getMessageTo();
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(messageTo);
        if (conversation == null) {
            this.f34294e.setText(SmileUtils.getSmiledText(getContext(), chatMsgReplyM153793e.getBody().getContent(), 0));
            this.f34294e.setVisibility(0);
            this.f34291b.setOnClickListener(null);
            return;
        }
        EMMessage message = conversation.getMessage(chatMsgReplyM153793e.getMessageId(), true);
        if (message == null) {
            this.f34294e.setText(SmileUtils.getSmiledText(getContext(), body.getContent(), 0));
            this.f34294e.setVisibility(0);
            this.f34291b.setOnClickListener(null);
            return;
        }
        if (message.getType() == EMMessage.Type.IMAGE) {
            this.f34295f.setVisibility(0);
            if (this.f34298i.direct() == EMMessage.Direct.RECEIVE) {
                this.f34295f.f34159e.setBackgroundResource(C8207R.drawable.chat_im_att_bg_white);
            } else {
                this.f34295f.f34159e.setBackgroundResource(C8207R.drawable.chat_im_att_bg_blue);
            }
            m38857c(message, callBack);
        } else {
            this.f34294e.setText(SmileUtils.getSmiledText(getContext(), body.getContent(), 0));
            this.f34294e.setVisibility(0);
        }
        this.f34291b.setOnClickListener(new ViewOnClickListenerC10175b(chatMsgReplyM153793e.getMessageId()));
    }

    /* renamed from: e */
    public final void m38859e() {
        this.f34291b.setVisibility(8);
        this.f34296g.setVisibility(8);
    }

    /* renamed from: f */
    public boolean m38860f() {
        return this.f34299j;
    }

    public InterfaceC8612c getChatRecordCallback() {
        return this.f34297h;
    }

    public EMConversation getEMConversation() {
        InterfaceC8612c interfaceC8612c = this.f34297h;
        if (interfaceC8612c == null) {
            return null;
        }
        return interfaceC8612c.mo32493r4();
    }

    public EMMessage getEMMessage() {
        return this.f34298i;
    }

    /* renamed from: h */
    public final boolean m38862h(EMMessage message, EMImageMessageBody imgBody) {
        this.f34295f.setGifIconVisibility(8);
        long longAttribute = message.getLongAttribute("gifFileSize", 0L);
        if (longAttribute > 0) {
            String localUrl = imgBody.getLocalUrl();
            File file = !TextUtils.isEmpty(localUrl) ? new File(localUrl) : null;
            if (file == null || !file.isFile()) {
                localUrl = C10013f.m38218b(getEMConversation(), imgBody.getRemoteUrl());
                if (!TextUtils.isEmpty(localUrl)) {
                    file = new File(localUrl);
                }
            }
            if (file != null && file.isFile()) {
                if (localUrl.equals(this.f34295f.getTag())) {
                    return true;
                }
                m38863i(message, imgBody.getThumbnailUrl(), localUrl);
                return true;
            }
            this.f34295f.setGifIconVisibility(0);
            String str = "gif_" + this.f34298i.getMsgId();
            if (longAttribute < 1048576) {
                m38856b(str, localUrl, imgBody.getRemoteUrl());
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m38863i(final EMMessage message, final String url, final String localPath) {
        this.f34295f.setOnClickListener(null);
        this.f34295f.setChatRecordCallback(this.f34297h);
        return this.f34295f.m38786j(message, url, localPath, true);
    }

    public void setChatRecordCallback(InterfaceC8612c chatRecordCallback) {
        this.f34297h = chatRecordCallback;
    }

    public void setEMMessage(EMMessage emMessage) {
        this.f34298i = emMessage;
    }

    public void setFromUserInGroupNow(boolean fromUserInGroupNow) {
        this.f34299j = fromUserInGroupNow;
    }

    /* renamed from: b */
    public final void m38856b(String imageId, String imagePath, String remoteUrl) {
        LiveData<File> liveDataM91550o = C22802x.m91550o(getContext(), imagePath, remoteUrl);
        if (liveDataM91550o != null) {
            liveDataM91550o.observeForever(new C10176c(imageId));
        }
    }

    /* renamed from: c */
    public final void m38857c(final EMMessage message, ChatRecordItemView.C10070h0 callBack) {
        EMMessageBody body = message.getBody();
        if (body instanceof EMImageMessageBody) {
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) body;
            String thumbnailUrl = eMImageMessageBody.getThumbnailUrl();
            if (message.direct() == EMMessage.Direct.RECEIVE) {
                if (!m38862h(message, eMImageMessageBody)) {
                    message.setMessageStatusCallback(callBack);
                    String strThumbnailLocalPath = eMImageMessageBody.thumbnailLocalPath();
                    if (TextUtils.isEmpty(strThumbnailLocalPath)) {
                        strThumbnailLocalPath = C10032q.m38317b(thumbnailUrl);
                    }
                    if (!strThumbnailLocalPath.equals(this.f34295f.getTag())) {
                        m38863i(message, eMImageMessageBody.getThumbnailUrl(), strThumbnailLocalPath);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!m38862h(message, eMImageMessageBody)) {
                String strThumbnailLocalPath2 = eMImageMessageBody.thumbnailLocalPath();
                if (!TextUtils.isEmpty(strThumbnailLocalPath2) && !new File(strThumbnailLocalPath2).isFile()) {
                    strThumbnailLocalPath2 = null;
                }
                if (TextUtils.isEmpty(strThumbnailLocalPath2)) {
                    strThumbnailLocalPath2 = eMImageMessageBody.getLocalUrl();
                }
                if (TextUtils.isEmpty(strThumbnailLocalPath2)) {
                    strThumbnailLocalPath2 = C3030c.m4697f(thumbnailUrl);
                }
                if (!strThumbnailLocalPath2.equals(this.f34295f.getTag())) {
                    m38863i(message, thumbnailUrl, strThumbnailLocalPath2);
                }
            }
        }
    }

    /* renamed from: g */
    public boolean m38861g(String userID, EMGroup emGroup) {
        C6335d.m22919d().m23008u().mo22935D("isFromUserInGroupNow.. userID = " + userID);
        if (!TextUtils.isEmpty(userID) && emGroup != null) {
            boolean zContains = emGroup.getMembers().contains(userID);
            this.f34299j = zContains;
            return zContains;
        }
        this.f34299j = false;
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        TextView textView;
        super.onFinishInflate();
        this.f34290a = (TextView) findViewById(C8207R.id.tv_text_message);
        float fM23592a = C6514d.m23592a(getContext(), 138.0f);
        try {
            fM23592a = (C6514d.m23592a(getContext(), 50.0f) * getContext().getResources().getConfiguration().fontScale) + C6514d.m23592a(getContext(), 88.0f);
        } catch (Exception unused) {
        }
        this.f34300k = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - fM23592a);
        if (getResources().getConfiguration().orientation == 1 && (textView = this.f34290a) != null) {
            textView.setMaxWidth(this.f34300k);
        }
        this.f34291b = (RelativeLayout) findViewById(C8207R.id.rl_reply_msg);
        this.f34292c = (TextView) findViewById(C8207R.id.tv_reply_msg_name);
        this.f34293d = (TextView) findViewById(C8207R.id.tv_reply_msg_time);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_reply_msg_content);
        this.f34294e = textView2;
        textView2.setMaxWidth(this.f34300k);
        this.f34295f = (ImageMessageReplyView) findViewById(C8207R.id.v_image_message_reply);
        this.f34296g = findViewById(C8207R.id.view_dash_line);
    }
}
