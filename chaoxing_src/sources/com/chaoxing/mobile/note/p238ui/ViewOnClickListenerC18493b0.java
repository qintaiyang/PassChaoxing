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
/* renamed from: com.chaoxing.mobile.note.ui.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18493b0 extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f66563a;

    /* renamed from: b */
    public TextView f66564b;

    /* renamed from: c */
    public TextView f66565c;

    /* renamed from: d */
    public a f66566d;

    /* renamed from: e */
    public View f66567e;

    /* renamed from: f */
    public TextView f66568f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.b0$a */
    public interface a {
        /* renamed from: a */
        void mo54128a();

        /* renamed from: b */
        void mo54129b();

        /* renamed from: c */
        void mo54130c();

        /* renamed from: d */
        void mo54131d();
    }

    /* renamed from: b */
    public void m72526b(int color) {
        this.f66563a.setTextColor(color);
    }

    /* renamed from: c */
    public void m72527c(a onMenuItemClickListener) {
        this.f66566d = onMenuItemClickListener;
    }

    /* renamed from: e */
    public void m72529e(int color) {
        this.f66564b.setTextColor(color);
    }

    /* renamed from: g */
    public void m72531g(int color) {
        this.f66568f.setTextColor(color);
    }

    public ViewOnClickListenerC18493b0(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.create_note_menu, (ViewGroup) null);
        this.f66567e = viewInflate;
        this.f66563a = (TextView) viewInflate.findViewById(C8207R.id.tv_text_one);
        this.f66564b = (TextView) this.f66567e.findViewById(C8207R.id.tv_two);
        this.f66565c = (TextView) this.f66567e.findViewById(C8207R.id.tv_Cancel);
        TextView textView = (TextView) this.f66567e.findViewById(C8207R.id.tip);
        this.f66568f = textView;
        textView.setOnClickListener(this);
        this.f66563a.setOnClickListener(this);
        this.f66564b.setOnClickListener(this);
        this.f66565c.setOnClickListener(this);
        this.f66567e.setOnClickListener(this);
        setContentView(this.f66567e);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    /* renamed from: a */
    public void m72525a(String text) {
        if (C26117w.m106867s(text)) {
            this.f66563a.setVisibility(8);
        } else {
            this.f66563a.setVisibility(0);
            this.f66563a.setText(text);
        }
    }

    /* renamed from: d */
    public void m72528d(String text) {
        if (C26117w.m106867s(text)) {
            this.f66564b.setVisibility(8);
        } else {
            this.f66564b.setVisibility(0);
            this.f66564b.setText(text);
        }
    }

    /* renamed from: f */
    public void m72530f(String text) {
        if (C26117w.m106867s(text)) {
            this.f66565c.setVisibility(8);
        } else {
            this.f66565c.setVisibility(0);
            this.f66565c.setText(text);
        }
    }

    /* renamed from: h */
    public void m72532h(String text) {
        if (C26117w.m106867s(text)) {
            this.f66568f.setVisibility(8);
        } else {
            this.f66568f.setVisibility(0);
            this.f66568f.setText(text);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f66563a)) {
            dismiss();
            a aVar = this.f66566d;
            if (aVar != null) {
                aVar.mo54130c();
            }
        } else if (v11.equals(this.f66568f)) {
            dismiss();
            a aVar2 = this.f66566d;
            if (aVar2 != null) {
                aVar2.mo54131d();
            }
        } else if (v11.equals(this.f66564b)) {
            dismiss();
            a aVar3 = this.f66566d;
            if (aVar3 != null) {
                aVar3.mo54129b();
            }
        } else if (v11.equals(this.f66565c)) {
            dismiss();
            a aVar4 = this.f66566d;
            if (aVar4 != null) {
                aVar4.mo54128a();
            }
        } else if (v11.equals(this.f66567e)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
