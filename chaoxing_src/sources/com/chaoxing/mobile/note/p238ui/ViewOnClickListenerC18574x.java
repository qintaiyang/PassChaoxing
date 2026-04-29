package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18574x extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f67335a;

    /* renamed from: b */
    public TextView f67336b;

    /* renamed from: c */
    public TextView f67337c;

    /* renamed from: d */
    public TextView f67338d;

    /* renamed from: e */
    public TextView f67339e;

    /* renamed from: f */
    public View f67340f;

    /* renamed from: g */
    public a f67341g;

    /* renamed from: h */
    public View f67342h;

    /* renamed from: i */
    public LessonOnlineManager f67343i;

    /* renamed from: j */
    public RelativeLayout f67344j;

    /* renamed from: k */
    public RelativeLayout f67345k;

    /* renamed from: l */
    public TextView f67346l;

    /* renamed from: m */
    public TextView f67347m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.x$a */
    public interface a {
        /* renamed from: W */
        void mo42725W();

        /* renamed from: a */
        void mo42726a();

        /* renamed from: b */
        void mo42727b();

        /* renamed from: c */
        void mo42728c();
    }

    /* renamed from: a */
    public void m73015a(a onMenuItemClickListener) {
        this.f67341g = onMenuItemClickListener;
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x11, int y11) {
        if (this.f67343i.f37205O != null) {
            this.f67339e.setVisibility(8);
            if (this.f67343i.f37209Q != null) {
                this.f67344j.setVisibility(0);
            } else {
                this.f67344j.setVisibility(8);
            }
            this.f67335a.setTextColor(-50384);
            this.f67335a.setText(C8207R.string.course_online_exit_group);
            if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                this.f67338d.setText(C8207R.string.course_online_end_group);
                this.f67336b.setText(C8207R.string.course_online_finish_group);
                this.f67338d.setVisibility(0);
            } else {
                this.f67336b.setText(C8207R.string.course_online_leave_class_text);
                this.f67338d.setVisibility(8);
            }
            this.f67346l.setVisibility(8);
            this.f67347m.setVisibility(8);
            this.f67340f.setVisibility(0);
        } else {
            this.f67339e.setVisibility(0);
            this.f67335a.setTextColor(-13421773);
            this.f67335a.setText(C8207R.string.course_online_leave);
            this.f67344j.setVisibility(0);
            this.f67338d.setText(C8207R.string.course_online_end_group);
            this.f67338d.setVisibility(8);
            this.f67336b.setText(C8207R.string.ys_end);
            if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                this.f67345k.setVisibility(0);
                this.f67346l.setVisibility(0);
                this.f67347m.setVisibility(0);
            } else {
                this.f67339e.setVisibility(8);
                this.f67345k.setVisibility(8);
            }
            this.f67340f.setVisibility(8);
        }
        super.showAtLocation(parent, gravity, x11, y11);
    }

    public ViewOnClickListenerC18574x(Context context) {
        super(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f67343i = LessonOnlineManager.m41732W3(context);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.meet_end_menu, (ViewGroup) null);
        this.f67342h = viewInflate;
        this.f67339e = (TextView) viewInflate.findViewById(C8207R.id.tip);
        this.f67335a = (TextView) this.f67342h.findViewById(C8207R.id.tv_leave);
        this.f67344j = (RelativeLayout) this.f67342h.findViewById(C8207R.id.rl_leave);
        this.f67338d = (TextView) this.f67342h.findViewById(C8207R.id.tv_end_group);
        this.f67340f = this.f67342h.findViewById(C8207R.id.viewline);
        this.f67336b = (TextView) this.f67342h.findViewById(C8207R.id.tv_end);
        this.f67345k = (RelativeLayout) this.f67342h.findViewById(C8207R.id.rl_end);
        this.f67337c = (TextView) this.f67342h.findViewById(C8207R.id.tv_Cancel);
        this.f67346l = (TextView) this.f67342h.findViewById(C8207R.id.tvLeaveTip);
        this.f67347m = (TextView) this.f67342h.findViewById(C8207R.id.tvEndTip);
        this.f67344j.setOnClickListener(this);
        this.f67345k.setOnClickListener(this);
        this.f67338d.setOnClickListener(this);
        this.f67337c.setOnClickListener(this);
        this.f67342h.setOnClickListener(this);
        setContentView(this.f67342h);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67344j)) {
            dismiss();
            a aVar = this.f67341g;
            if (aVar != null) {
                aVar.mo42727b();
            }
        } else if (v11.equals(this.f67345k)) {
            dismiss();
            a aVar2 = this.f67341g;
            if (aVar2 != null) {
                aVar2.mo42728c();
            }
        } else if (v11.equals(this.f67338d)) {
            dismiss();
            a aVar3 = this.f67341g;
            if (aVar3 != null) {
                aVar3.mo42725W();
            }
        } else if (v11.equals(this.f67337c)) {
            dismiss();
            a aVar4 = this.f67341g;
            if (aVar4 != null) {
                aVar4.mo42726a();
            }
        } else if (v11.equals(this.f67342h)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
