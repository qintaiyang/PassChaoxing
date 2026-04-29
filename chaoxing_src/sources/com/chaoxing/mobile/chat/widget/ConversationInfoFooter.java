package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.study.account.AccountManager;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationInfoFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f33928a;

    /* renamed from: b */
    public View f33929b;

    /* renamed from: c */
    public InterfaceC10129c f33930c;

    /* renamed from: d */
    public EMGroup f33931d;

    /* renamed from: e */
    public TextView f33932e;

    /* renamed from: f */
    public View f33933f;

    /* renamed from: g */
    public TextView f33934g;

    /* renamed from: h */
    public View f33935h;

    /* renamed from: i */
    public View f33936i;

    /* renamed from: j */
    public TextView f33937j;

    /* renamed from: k */
    public String f33938k;

    /* renamed from: l */
    public boolean f33939l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationInfoFooter$a */
    public class ViewOnClickListenerC10127a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f33940a;

        /* renamed from: b */
        public final /* synthetic */ boolean f33941b;

        public ViewOnClickListenerC10127a(final EMGroup val$groupInfo, final boolean val$isGroupOwner) {
            this.f33940a = val$groupInfo;
            this.f33941b = val$isGroupOwner;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ConversationInfoFooter.this.f33930c != null) {
                ConversationInfoFooter.this.f33930c.mo35857G(this.f33940a, this.f33941b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationInfoFooter$b */
    public class ViewOnClickListenerC10128b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f33943a;

        public ViewOnClickListenerC10128b(final EMGroup val$groupInfo) {
            this.f33943a = val$groupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ConversationInfoFooter.this.f33930c != null) {
                ConversationInfoFooter.this.f33930c.mo35862R(this.f33943a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ConversationInfoFooter$c */
    public interface InterfaceC10129c {
        /* renamed from: G */
        void mo35857G(EMGroup groupInfo, boolean dismiss);

        /* renamed from: R */
        void mo35862R(EMGroup groupInfo);
    }

    public ConversationInfoFooter(Context context) {
        super(context);
        this.f33939l = true;
        m38604b(context);
    }

    /* renamed from: b */
    public final void m38604b(Context context) {
        this.f33928a = context;
        this.f33929b = LayoutInflater.from(context).inflate(C8207R.layout.view_conversation_info_footer, (ViewGroup) null);
        addView(this.f33929b, new RelativeLayout.LayoutParams(-1, -2));
        m38605c(this.f33929b);
        this.f33938k = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: c */
    public final void m38605c(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.btnQuitGroup);
        this.f33932e = textView;
        textView.setVisibility(8);
        this.f33933f = view.findViewById(C8207R.id.rlDismissGroup);
        this.f33934g = (TextView) view.findViewById(C8207R.id.btnDismissGroup);
        this.f33935h = view.findViewById(C8207R.id.v_member_more);
        View viewFindViewById = view.findViewById(C8207R.id.vLoadFooter);
        this.f33936i = viewFindViewById;
        this.f33937j = (TextView) viewFindViewById.findViewById(C8207R.id.tv_loading);
        this.f33936i.findViewById(C8207R.id.head_progressBar).setVisibility(8);
        this.f33937j.setText(view.getContext().getString(C8207R.string.list_end));
        this.f33936i.setVisibility(8);
    }

    /* renamed from: d */
    public void m38606d(boolean allowQuit) {
        this.f33939l = allowQuit;
        this.f33932e.setVisibility(allowQuit ? 0 : 8);
    }

    public void setFootViewVisible(boolean visible) {
        C6784m.m24778n(this.f33933f, visible ? 0 : 8);
        C6784m.m24778n(this.f33932e, visible ? 0 : 8);
    }

    public void setGroupData(final EMGroup groupInfo) {
        Context context;
        int i11;
        CurrentUserAuth currentUserAuthM66321e;
        Context context2;
        int i12;
        if (groupInfo == null) {
            return;
        }
        this.f33931d = groupInfo;
        boolean zEquals = groupInfo.getOwner().equals(this.f33938k);
        boolean zM33757l1 = C8768q1.m33757l1(groupInfo);
        boolean zM33775t1 = C8768q1.m33775t1(groupInfo);
        if (zM33757l1) {
            if (zEquals) {
                this.f33932e.setVisibility(0);
            } else {
                this.f33932e.setVisibility(this.f33939l ? 0 : 8);
            }
        } else if (!zM33775t1 || zEquals) {
            this.f33932e.setVisibility(0);
        } else {
            this.f33932e.setVisibility(8);
        }
        if (zEquals) {
            TextView textView = this.f33932e;
            if (zM33757l1) {
                context2 = this.f33928a;
                i12 = C8207R.string.grouplist_Dismiss;
            } else {
                context2 = this.f33928a;
                i12 = C8207R.string.pcenter_wechat_dismiss;
            }
            textView.setText(context2.getString(i12));
        } else {
            TextView textView2 = this.f33932e;
            if (zM33757l1) {
                context = this.f33928a;
                i11 = C8207R.string.grouplist_Quit;
            } else {
                context = this.f33928a;
                i11 = C8207R.string.pcenter_wechat_quite;
            }
            textView2.setText(context.getString(i11));
        }
        this.f33932e.setOnClickListener(new ViewOnClickListenerC10127a(groupInfo, zEquals));
        if (zEquals || (currentUserAuthM66321e = C17116d.m66319d().m66321e()) == null || currentUserAuthM66321e.getRole() != 1) {
            return;
        }
        this.f33933f.setVisibility(0);
        this.f33934g.setOnClickListener(new ViewOnClickListenerC10128b(groupInfo));
    }

    public void setGroupInfoFooterListener(InterfaceC10129c groupInfoFooterListener) {
        this.f33930c = groupInfoFooterListener;
    }

    public ConversationInfoFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33939l = true;
        m38604b(context);
    }

    public ConversationInfoFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f33939l = true;
        m38604b(context);
    }
}
