package com.chaoxing.mobile.chat.p217ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8710e3;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.ui.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnClickListenerC9957r3 extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public Context f33285a;

    /* renamed from: b */
    public LifecycleOwner f33286b;

    /* renamed from: c */
    public TextView f33287c;

    /* renamed from: d */
    public TextView f33288d;

    /* renamed from: e */
    public TextView f33289e;

    /* renamed from: f */
    public TextView f33290f;

    /* renamed from: g */
    public TextView f33291g;

    /* renamed from: h */
    public a f33292h;

    /* renamed from: i */
    public View f33293i;

    /* renamed from: j */
    public TextView f33294j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.r3$a */
    public interface a {
        /* renamed from: a */
        void mo37282a();

        /* renamed from: b */
        void mo37283b();

        /* renamed from: c */
        void mo37284c();

        /* renamed from: d */
        void mo37285d();
    }

    /* renamed from: b */
    public final void m38070b() {
        if (!C33960f.m137136l(this.f33285a)) {
            C6518a.m23605j(this.f33285a, C25727R.string.message_no_network).m23623s();
        } else if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            C8710e3.m33117d(this.f33285a).m33118e().observe(this.f33286b, new Observer() { // from class: com.chaoxing.mobile.chat.ui.q3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ViewOnClickListenerC9957r3.m38069a(this.f33279a, (NoticeSendAuthInfo) obj);
                }
            });
        }
    }

    /* renamed from: c */
    public void m38071c(a onMenuItemClickListener) {
        this.f33292h = onMenuItemClickListener;
    }

    public ViewOnClickListenerC9957r3(Context context, LifecycleOwner owner) {
        this.f33285a = context;
        this.f33286b = owner;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.menu_unread_remind, (ViewGroup) null);
        this.f33293i = viewInflate;
        this.f33287c = (TextView) viewInflate.findViewById(C8207R.id.btn_remind_email);
        this.f33288d = (TextView) this.f33293i.findViewById(C8207R.id.btn_remind_sms);
        this.f33289e = (TextView) this.f33293i.findViewById(C8207R.id.btn_remind_phone);
        this.f33290f = (TextView) this.f33293i.findViewById(C8207R.id.btn_remind_in_app);
        this.f33291g = (TextView) this.f33293i.findViewById(C8207R.id.btnCancel);
        this.f33294j = (TextView) this.f33293i.findViewById(C8207R.id.tv_no_right);
        this.f33287c.setOnClickListener(this);
        this.f33288d.setOnClickListener(this);
        this.f33289e.setOnClickListener(this);
        this.f33290f.setOnClickListener(this);
        this.f33294j.setOnClickListener(this);
        this.f33291g.setOnClickListener(this);
        this.f33293i.setOnClickListener(this);
        m38070b();
        setContentView(this.f33293i);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    /* renamed from: a */
    public static /* synthetic */ void m38069a(ViewOnClickListenerC9957r3 viewOnClickListenerC9957r3, NoticeSendAuthInfo noticeSendAuthInfo) {
        viewOnClickListenerC9957r3.getClass();
        if (noticeSendAuthInfo != null) {
            if (noticeSendAuthInfo.getShowEmailRemindSet() == 1) {
                viewOnClickListenerC9957r3.f33287c.setVisibility(0);
            }
            if (noticeSendAuthInfo.getShowSmsRemindSet() == 1) {
                viewOnClickListenerC9957r3.f33288d.setVisibility(0);
            }
            if (noticeSendAuthInfo.getShowVoiceRemindSet() == 1) {
                viewOnClickListenerC9957r3.f33289e.setVisibility(0);
            }
            if (noticeSendAuthInfo.getShowAppRemindSet() == 1) {
                viewOnClickListenerC9957r3.f33290f.setVisibility(0);
            }
            if (!noticeSendAuthInfo.isShowRemindSet()) {
                viewOnClickListenerC9957r3.f33294j.setVisibility(0);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f33287c)) {
            dismiss();
            a aVar = this.f33292h;
            if (aVar != null) {
                aVar.mo37285d();
            }
        } else if (v11.equals(this.f33288d)) {
            dismiss();
            a aVar2 = this.f33292h;
            if (aVar2 != null) {
                aVar2.mo37282a();
            }
        } else if (v11.equals(this.f33289e)) {
            dismiss();
            a aVar3 = this.f33292h;
            if (aVar3 != null) {
                aVar3.mo37283b();
            }
        } else if (v11.equals(this.f33290f)) {
            dismiss();
            a aVar4 = this.f33292h;
            if (aVar4 != null) {
                aVar4.mo37284c();
            }
        } else if (v11.equals(this.f33294j) || v11.equals(this.f33291g) || v11.equals(this.f33293i)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
