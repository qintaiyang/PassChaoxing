package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ChatRecordSearchActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationPersonFooter extends RelativeLayout implements View.OnClickListener {

    /* renamed from: l */
    public static final String f34009l = "ConversationPersonFooter";

    /* renamed from: a */
    public Context f34010a;

    /* renamed from: b */
    public View f34011b;

    /* renamed from: c */
    public InterfaceC10145b f34012c;

    /* renamed from: d */
    public TextView f34013d;

    /* renamed from: e */
    public C35189c f34014e;

    /* renamed from: f */
    public ContactPersonInfo f34015f;

    /* renamed from: g */
    public String f34016g;

    /* renamed from: h */
    public C8768q1 f34017h;

    /* renamed from: i */
    public ViewGroup f34018i;

    /* renamed from: j */
    public ViewGroup f34019j;

    /* renamed from: k */
    public Handler f34020k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationPersonFooter$a */
    public class DialogInterfaceOnClickListenerC10144a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10144a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationPersonFooter.this.m38667b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationPersonFooter$b */
    public interface InterfaceC10145b {
        /* renamed from: s */
        void m38672s();
    }

    public ConversationPersonFooter(Context context) {
        super(context);
        this.f34020k = new Handler();
        m38668c(context);
    }

    /* renamed from: b */
    public final void m38667b() {
        String uid = this.f34015f.getUid();
        if (!TextUtils.isEmpty(uid) && EMClient.getInstance().chatManager().getConversation(uid, EMConversation.EMConversationType.Chat) != null) {
            C6335d.m22919d().m23008u().mo22909i(f34009l, "deleteConversation clearChatRecord");
            C8717g0.m33263a0(getContext(), uid);
        }
        C6518a.m23606k(getContext(), "聊天记录已清空").m23623s();
    }

    /* renamed from: c */
    public void m38668c(Context context) {
        this.f34010a = context;
        this.f34017h = C8768q1.m33733O0(context);
        this.f34014e = C35189c.m139842N(this.f34010a);
        this.f34011b = LayoutInflater.from(context).inflate(C8207R.layout.view_conversation_person_footer, (ViewGroup) null);
        addView(this.f34011b, new RelativeLayout.LayoutParams(-1, -2));
        m38669d(this.f34011b);
        this.f34016g = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: d */
    public void m38669d(View view) {
        this.f34013d = (TextView) view.findViewById(C8207R.id.tvClearChatRecord);
        this.f34019j = (ViewGroup) view.findViewById(C8207R.id.vgClearChatRecord);
        this.f34018i = (ViewGroup) view.findViewById(C8207R.id.vgSearchChatRecord);
        this.f34013d.setOnClickListener(this);
        ViewGroup viewGroup = this.f34018i;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
    }

    /* renamed from: e */
    public final void m38670e() {
        Intent intent = new Intent(getContext(), (Class<?>) ChatRecordSearchActivity.class);
        intent.putExtra("conversationId", this.f34015f.getUid());
        getContext().startActivity(intent);
    }

    /* renamed from: f */
    public final void m38671f() {
        CustomerDialog customerDialog = new CustomerDialog(this.f34010a);
        customerDialog.m24883z(C8207R.string.comment_clear_message).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC10144a()).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    public void setConversationOperateListener(InterfaceC10145b conversationOperateListener) {
        this.f34012c = conversationOperateListener;
    }

    public void setPersonData(final ContactPersonInfo personInfo) {
        if (personInfo == null) {
            return;
        }
        this.f34015f = personInfo;
        this.f34019j.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f34013d) {
            m38671f();
        } else if (v11 == this.f34018i) {
            m38670e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public ConversationPersonFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34020k = new Handler();
        m38668c(context);
    }

    public ConversationPersonFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f34020k = new Handler();
        m38668c(context);
    }
}
