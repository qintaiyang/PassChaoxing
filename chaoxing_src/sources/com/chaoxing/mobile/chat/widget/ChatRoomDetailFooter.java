package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.study.account.AccountManager;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRoomDetailFooter extends RelativeLayout {

    /* renamed from: a */
    public Context f33771a;

    /* renamed from: b */
    public View f33772b;

    /* renamed from: c */
    public InterfaceC10094c f33773c;

    /* renamed from: d */
    public EMGroup f33774d;

    /* renamed from: e */
    public Button f33775e;

    /* renamed from: f */
    public View f33776f;

    /* renamed from: g */
    public Button f33777g;

    /* renamed from: h */
    public View f33778h;

    /* renamed from: i */
    public View f33779i;

    /* renamed from: j */
    public TextView f33780j;

    /* renamed from: k */
    public String f33781k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailFooter$a */
    public class ViewOnClickListenerC10092a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f33782a;

        /* renamed from: b */
        public final /* synthetic */ boolean f33783b;

        public ViewOnClickListenerC10092a(final EMGroup val$groupInfo, final boolean val$isGroupOwner) {
            this.f33782a = val$groupInfo;
            this.f33783b = val$isGroupOwner;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatRoomDetailFooter.this.f33773c != null) {
                ChatRoomDetailFooter.this.f33773c.mo34760G(this.f33782a, this.f33783b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailFooter$b */
    public class ViewOnClickListenerC10093b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f33785a;

        public ViewOnClickListenerC10093b(final EMGroup val$groupInfo) {
            this.f33785a = val$groupInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatRoomDetailFooter.this.f33773c != null) {
                ChatRoomDetailFooter.this.f33773c.mo34766R(this.f33785a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRoomDetailFooter$c */
    public interface InterfaceC10094c {
        /* renamed from: G */
        void mo34760G(EMGroup groupInfo, boolean dismiss);

        /* renamed from: R */
        void mo34766R(EMGroup groupInfo);
    }

    public ChatRoomDetailFooter(Context context) {
        super(context);
        m38507c(context);
    }

    /* renamed from: c */
    public final void m38507c(Context context) {
        this.f33771a = context;
        this.f33772b = LayoutInflater.from(context).inflate(C8207R.layout.view_chat_room_footer, (ViewGroup) null);
        addView(this.f33772b, new RelativeLayout.LayoutParams(-1, -2));
        m38508d(this.f33772b);
        this.f33781k = AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: d */
    public final void m38508d(View view) {
        Button button = (Button) view.findViewById(C8207R.id.btnQuitGroup);
        this.f33775e = button;
        button.setVisibility(8);
        this.f33776f = view.findViewById(C8207R.id.rlDismissGroup);
        this.f33777g = (Button) view.findViewById(C8207R.id.btnDismissGroup);
        this.f33778h = view.findViewById(C8207R.id.v_member_more);
        View viewFindViewById = view.findViewById(C8207R.id.vLoadFooter);
        this.f33779i = viewFindViewById;
        this.f33780j = (TextView) viewFindViewById.findViewById(C8207R.id.tv_loading);
        this.f33779i.findViewById(C8207R.id.head_progressBar).setVisibility(8);
        this.f33780j.setText(view.getContext().getString(C8207R.string.list_end));
        this.f33779i.setVisibility(8);
    }

    public void setGroupData(final EMGroup groupInfo) {
        CurrentUserAuth currentUserAuthM66321e;
        if (groupInfo == null) {
            return;
        }
        this.f33774d = groupInfo;
        boolean zEquals = groupInfo.getOwner().equals(this.f33781k);
        this.f33775e.setVisibility(8);
        if (zEquals) {
            this.f33775e.setText(this.f33771a.getString(C8207R.string.pcenter_wechat_dismiss));
        } else {
            this.f33775e.setText(this.f33771a.getString(C8207R.string.pcenter_wechat_quite));
        }
        this.f33775e.setOnClickListener(new ViewOnClickListenerC10092a(groupInfo, zEquals));
        if (zEquals || (currentUserAuthM66321e = C17116d.m66319d().m66321e()) == null || currentUserAuthM66321e.getRole() != 1) {
            return;
        }
        this.f33776f.setVisibility(0);
        this.f33777g.setOnClickListener(new ViewOnClickListenerC10093b(groupInfo));
    }

    public void setGroupInfoFooterListener(InterfaceC10094c groupInfoFooterListener) {
        this.f33773c = groupInfoFooterListener;
    }

    public ChatRoomDetailFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38507c(context);
    }

    public ChatRoomDetailFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m38507c(context);
    }

    /* renamed from: b */
    public final void m38506b() {
    }
}
