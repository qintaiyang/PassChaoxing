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
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18565u extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f67252a;

    /* renamed from: b */
    public TextView f67253b;

    /* renamed from: c */
    public TextView f67254c;

    /* renamed from: d */
    public TextView f67255d;

    /* renamed from: e */
    public a f67256e;

    /* renamed from: f */
    public View f67257f;

    /* renamed from: g */
    public TextView f67258g;

    /* renamed from: h */
    public View f67259h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.u$a */
    public interface a {
        /* renamed from: a */
        void mo70335a();

        /* renamed from: d */
        void mo70336d();

        /* renamed from: e */
        void mo70337e();

        /* renamed from: f */
        void mo70338f();

        /* renamed from: g */
        void mo70339g();
    }

    /* renamed from: b */
    public void m72961b(int color) {
        this.f67252a.setTextColor(color);
    }

    /* renamed from: c */
    public void m72962c(a onMenuItemClickListener) {
        this.f67256e = onMenuItemClickListener;
    }

    /* renamed from: e */
    public void m72964e(int color) {
        this.f67253b.setTextColor(color);
    }

    /* renamed from: g */
    public void m72966g(int color) {
        this.f67258g.setTextColor(color);
    }

    public ViewOnClickListenerC18565u(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.heji_add_unit_menu, (ViewGroup) null);
        this.f67257f = viewInflate;
        this.f67252a = (TextView) viewInflate.findViewById(C8207R.id.tv_text_one);
        this.f67253b = (TextView) this.f67257f.findViewById(C8207R.id.tv_two);
        this.f67254c = (TextView) this.f67257f.findViewById(C8207R.id.tv_text_third);
        this.f67259h = this.f67257f.findViewById(C8207R.id.thirdline);
        this.f67254c.setVisibility(8);
        this.f67259h.setVisibility(8);
        this.f67255d = (TextView) this.f67257f.findViewById(C8207R.id.tv_Cancel);
        TextView textView = (TextView) this.f67257f.findViewById(C8207R.id.tip);
        this.f67258g = textView;
        textView.setOnClickListener(this);
        this.f67252a.setOnClickListener(this);
        this.f67253b.setOnClickListener(this);
        this.f67254c.setOnClickListener(this);
        this.f67255d.setOnClickListener(this);
        this.f67257f.setOnClickListener(this);
        setContentView(this.f67257f);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    /* renamed from: a */
    public void m72960a(String text) {
        if (C26117w.m106867s(text)) {
            this.f67252a.setVisibility(8);
        } else {
            this.f67252a.setVisibility(0);
            this.f67252a.setText(text);
        }
    }

    /* renamed from: d */
    public void m72963d(String text) {
        if (C26117w.m106867s(text)) {
            this.f67253b.setVisibility(8);
        } else {
            this.f67253b.setVisibility(0);
            this.f67253b.setText(text);
        }
    }

    /* renamed from: f */
    public void m72965f(String text) {
        if (C26117w.m106867s(text)) {
            this.f67254c.setVisibility(8);
            this.f67259h.setVisibility(8);
        } else {
            this.f67254c.setVisibility(0);
            this.f67259h.setVisibility(0);
            this.f67254c.setText(text);
        }
    }

    /* renamed from: h */
    public void m72967h(String text) {
        if (C26117w.m106867s(text)) {
            this.f67258g.setVisibility(8);
        } else {
            this.f67258g.setVisibility(0);
            this.f67258g.setText(text);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67252a)) {
            dismiss();
            a aVar = this.f67256e;
            if (aVar != null) {
                aVar.mo70338f();
            }
        } else if (v11.equals(this.f67258g)) {
            dismiss();
            a aVar2 = this.f67256e;
            if (aVar2 != null) {
                aVar2.mo70336d();
            }
        } else if (v11.equals(this.f67253b)) {
            dismiss();
            a aVar3 = this.f67256e;
            if (aVar3 != null) {
                aVar3.mo70337e();
            }
        } else if (v11.equals(this.f67255d)) {
            dismiss();
            a aVar4 = this.f67256e;
            if (aVar4 != null) {
                aVar4.mo70335a();
            }
        } else if (v11.equals(this.f67257f)) {
            dismiss();
        } else if (v11.equals(this.f67254c)) {
            dismiss();
            a aVar5 = this.f67256e;
            if (aVar5 != null) {
                aVar5.mo70339g();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
