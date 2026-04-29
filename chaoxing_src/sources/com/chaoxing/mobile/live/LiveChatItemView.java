package com.chaoxing.mobile.live;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.live.LiveChatItemView;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.CXIMException;
import com.ndk.cxim.CXIMMessage;
import com.ndk.cxim.messageBody.CXIMMessageBody;
import com.ndk.cxim.messageBody.CXIMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ga.C33328b;
import org.greenrobot.eventbus.EventBus;
import p629hj.C33640c;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class LiveChatItemView extends RelativeLayout {

    /* renamed from: a */
    public TextView f58715a;

    /* renamed from: b */
    public RoundedImageView f58716b;

    /* renamed from: c */
    public TextView f58717c;

    /* renamed from: d */
    public TextView f58718d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveChatItemView$a */
    public class C16455a implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ CXIMMessage f58719a;

        public C16455a(final CXIMMessage val$item) {
            this.f58719a = val$item;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
            LiveChatItemView.this.f58717c.setText(this.f58719a.getSendUid());
            LiveChatItemView.this.f58716b.setImageDrawable(LiveChatItemView.this.getContext().getResources().getDrawable(C8207R.drawable.ic_default_image));
        }

        /* renamed from: c */
        public static /* synthetic */ void m63634c(C16455a c16455a, ContactPersonInfo contactPersonInfo, View view) {
            c16455a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            LiveChatItemView.this.m63628k(contactPersonInfo);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: d */
        public static /* synthetic */ void m63635d(C16455a c16455a, ContactPersonInfo contactPersonInfo, View view) {
            c16455a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            LiveChatItemView.this.m63628k(contactPersonInfo);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(final ContactPersonInfo personInfo) {
            String name = personInfo.getName();
            if (C26117w.m106865q(name)) {
                name = this.f58719a.getSendUid();
            }
            LiveChatItemView.this.f58717c.setText(name);
            LiveChatItemView.this.f58717c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveChatItemView.C16455a.m63634c(this.f59596a, personInfo, view);
                }
            });
            C26119y.m106942q(LiveChatItemView.this.getContext(), personInfo.getPic(), LiveChatItemView.this.f58716b, C8207R.drawable.ic_default_image);
            LiveChatItemView.this.f58716b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveChatItemView.C16455a.m63635d(this.f59613a, personInfo, view);
                }
            });
        }
    }

    public LiveChatItemView(Context context) {
        super(context);
        m63627j();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m63630m(LiveChatMessage message) {
        CXIMMessageBody[] messageBodys;
        String stringAttribute;
        final String stringAttribute2 = "";
        final CXIMMessage cximMessage = message.getCximMessage();
        if (cximMessage == null || cximMessage.getMessageType() != CXIMDefines.CXMessagetype.MT_Chat || (messageBodys = cximMessage.getMessageBodys()) == null) {
            return;
        }
        String textContent = ((CXIMTextMessageBody) messageBodys[0]).getTextContent();
        if (C16605b.m64568e(textContent.toString())) {
            this.f58718d.setText(C16605b.m64567d(getContext(), textContent.toString()));
            this.f58718d.getBackground().setAlpha(0);
        } else {
            this.f58718d.setText(SmileUtils.getSmiledText(getContext(), textContent));
            this.f58718d.getBackground().setAlpha(255);
        }
        try {
            stringAttribute = cximMessage.getStringAttribute(C41199a.f149530c);
        } catch (CXIMException e11) {
            e = e11;
            stringAttribute = "";
        }
        try {
            stringAttribute2 = cximMessage.getStringAttribute("puid");
        } catch (CXIMException e12) {
            e = e12;
            e.printStackTrace();
            if (!TextUtils.isEmpty(stringAttribute)) {
            }
        }
        if (!TextUtils.isEmpty(stringAttribute)) {
            this.f58717c.setText(cximMessage.getSendUid());
            C24197p.m98584k(getContext()).m98588m(InterfaceC24198n.f91165t, cximMessage.getSendUid(), new C16455a(cximMessage));
            return;
        }
        this.f58717c.setText(stringAttribute);
        this.f58717c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveChatItemView.m63618a(this.f59512a, cximMessage, stringAttribute2, view);
            }
        });
        if (TextUtils.isEmpty(stringAttribute2)) {
            this.f58716b.setImageDrawable(getContext().getResources().getDrawable(C8207R.drawable.ic_default_image));
        } else {
            C26119y.m106942q(getContext(), InterfaceC8509b.f27855n + stringAttribute2 + "_80", this.f58716b, C8207R.drawable.ic_default_image);
        }
        this.f58716b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveChatItemView.m63623f(this.f59587a, cximMessage, stringAttribute2, view);
            }
        });
    }

    public LiveChatItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m63627j();
    }

    /* renamed from: a */
    public static /* synthetic */ void m63618a(LiveChatItemView liveChatItemView, CXIMMessage cXIMMessage, String str, View view) {
        liveChatItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        liveChatItemView.m63629l(cXIMMessage.getSendUid(), str);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f */
    public static /* synthetic */ void m63623f(LiveChatItemView liveChatItemView, CXIMMessage cXIMMessage, String str, View view) {
        liveChatItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        liveChatItemView.m63629l(cXIMMessage.getSendUid(), str);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j */
    public final void m63627j() {
        View.inflate(getContext(), C8207R.layout.item_live_cxim_view, this);
        setPadding((int) C6514d.m23592a(getContext(), 10.0f), 0, (int) C6514d.m23592a(getContext(), 10.0f), 0);
        this.f58715a = (TextView) findViewById(C8207R.id.time);
        this.f58716b = (RoundedImageView) findViewById(C8207R.id.avatar);
        this.f58717c = (TextView) findViewById(C8207R.id.name);
        this.f58718d = (TextView) findViewById(C8207R.id.content);
    }

    /* renamed from: k */
    public final void m63628k(ContactPersonInfo personInfo) {
        if (C33328b.m135101a(getContext())) {
            m63632o(personInfo);
            EventBus.getDefault().post(new C33640c());
        } else if (!C16651j3.m64712f(getContext())) {
            m63632o(personInfo);
        } else {
            new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.t
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LiveChatItemView liveChatItemView = this.f59496a;
                    liveChatItemView.getContext().startActivity(C33328b.m135102b(liveChatItemView.getContext()));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.u
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C16651j3.m64720n(this.f59500a.getContext(), false);
                }
            }).setCancelable(false).show();
        }
    }

    /* renamed from: l */
    public final void m63629l(String uid, String puid) {
        if (C33328b.m135101a(getContext())) {
            m63633p(uid, puid);
            EventBus.getDefault().post(new C33640c());
        } else if (!C16651j3.m64712f(getContext())) {
            m63633p(uid, puid);
        } else {
            new AlertDialog.Builder(getContext()).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.r
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LiveChatItemView liveChatItemView = this.f59477a;
                    liveChatItemView.getContext().startActivity(C33328b.m135102b(liveChatItemView.getContext()));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.s
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    C16651j3.m64720n(this.f59485a.getContext(), false);
                }
            }).setCancelable(false).show();
        }
    }

    /* renamed from: n */
    public void m63631n(LiveChatMessage message) {
        if (message.isShowTime()) {
            this.f58715a.setVisibility(0);
            this.f58715a.setText(C10025l.m38269b(message.getCximMessage().getMessageTimestamp(), message.isFirstTimeToday()));
        } else {
            this.f58715a.setVisibility(8);
        }
    }

    /* renamed from: o */
    public final void m63632o(ContactPersonInfo contactPersonInfo) {
        Intent intentM101055b = C24702w.m101055b(getContext(), contactPersonInfo.getPuid(), contactPersonInfo.getUid());
        intentM101055b.putExtra("showUnit", TextUtils.equals("source", "zhuanti") ? 1 : 0);
        getContext().startActivity(intentM101055b);
    }

    /* renamed from: p */
    public final void m63633p(String uid, String puid) {
        getContext().startActivity(C24702w.m101055b(getContext(), puid, uid));
    }

    public LiveChatItemView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m63627j();
    }
}
