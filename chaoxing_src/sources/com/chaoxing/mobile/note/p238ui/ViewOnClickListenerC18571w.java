package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18571w extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f67324a;

    /* renamed from: b */
    public TextView f67325b;

    /* renamed from: c */
    public TextView f67326c;

    /* renamed from: d */
    public TextView f67327d;

    /* renamed from: e */
    public TextView f67328e;

    /* renamed from: f */
    public View f67329f;

    /* renamed from: g */
    public a f67330g;

    /* renamed from: h */
    public View f67331h;

    /* renamed from: i */
    public LessonOnlineManager f67332i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.w$a */
    public interface a {
        /* renamed from: W */
        void m73010W();

        /* renamed from: a */
        void m73011a();

        /* renamed from: b */
        void m73012b();

        /* renamed from: c */
        void m73013c();

        /* renamed from: d */
        void m73014d();
    }

    /* renamed from: a */
    public void m73009a(a onMenuItemClickListener) {
        this.f67330g = onMenuItemClickListener;
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x11, int y11) {
        LessonOnlineManager lessonOnlineManager = this.f67332i;
        if (lessonOnlineManager.f37205O != null) {
            if (lessonOnlineManager.f37209Q != null) {
                this.f67324a.setVisibility(0);
            } else {
                this.f67324a.setVisibility(8);
            }
            this.f67324a.setText(C8207R.string.course_online_exit_group);
            this.f67327d.setText(C8207R.string.course_online_end_group);
            this.f67325b.setText(C8207R.string.course_online_finish_group);
            this.f67327d.setVisibility(0);
            this.f67329f.setVisibility(0);
        } else {
            this.f67324a.setText(C8207R.string.course_online_leave_class);
            this.f67324a.setVisibility(0);
            this.f67327d.setText(C8207R.string.course_online_end_group);
            this.f67325b.setText(C8207R.string.ys_end_class);
            this.f67327d.setVisibility(8);
            this.f67329f.setVisibility(8);
        }
        super.showAtLocation(parent, gravity, x11, y11);
    }

    public ViewOnClickListenerC18571w(Context context) {
        super(context);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f67332i = LessonOnlineManager.m41732W3(context);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.meet_back_menu, (ViewGroup) null);
        this.f67331h = viewInflate;
        this.f67324a = (TextView) viewInflate.findViewById(C8207R.id.tv_leave);
        this.f67327d = (TextView) this.f67331h.findViewById(C8207R.id.tv_end_group);
        this.f67329f = this.f67331h.findViewById(C8207R.id.viewline);
        this.f67325b = (TextView) this.f67331h.findViewById(C8207R.id.tv_end);
        this.f67328e = (TextView) this.f67331h.findViewById(C8207R.id.tv_back);
        this.f67326c = (TextView) this.f67331h.findViewById(C8207R.id.tv_Cancel);
        this.f67324a.setOnClickListener(this);
        this.f67325b.setOnClickListener(this);
        this.f67327d.setOnClickListener(this);
        this.f67328e.setOnClickListener(this);
        this.f67326c.setOnClickListener(this);
        this.f67331h.setOnClickListener(this);
        setContentView(this.f67331h);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67324a)) {
            dismiss();
            a aVar = this.f67330g;
            if (aVar != null) {
                aVar.m73012b();
            }
        } else if (v11.equals(this.f67325b)) {
            dismiss();
            a aVar2 = this.f67330g;
            if (aVar2 != null) {
                aVar2.m73013c();
            }
        } else if (v11.equals(this.f67327d)) {
            dismiss();
            a aVar3 = this.f67330g;
            if (aVar3 != null) {
                aVar3.m73010W();
            }
        } else if (v11.equals(this.f67326c)) {
            dismiss();
            a aVar4 = this.f67330g;
            if (aVar4 != null) {
                aVar4.m73011a();
            }
        } else if (v11.equals(this.f67328e)) {
            dismiss();
            a aVar5 = this.f67330g;
            if (aVar5 != null) {
                aVar5.m73014d();
            }
        } else if (v11.equals(this.f67331h)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
