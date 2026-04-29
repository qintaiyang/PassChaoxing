package com.chaoxing.mobile.notify.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.widget.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19731g extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f72530a;

    /* renamed from: b */
    public TextView f72531b;

    /* renamed from: c */
    public TextView f72532c;

    /* renamed from: d */
    public a f72533d;

    /* renamed from: e */
    public View f72534e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.g$a */
    public interface a {
        /* renamed from: a */
        void mo75445a();

        /* renamed from: b */
        void mo75446b();

        /* renamed from: c */
        void mo75447c();
    }

    /* renamed from: a */
    public void m77715a(String text) {
        C6784m.m24777m(this.f72531b, text);
    }

    /* renamed from: b */
    public void m77716b(a onMenuItemClickListener) {
        this.f72533d = onMenuItemClickListener;
    }

    public ViewOnClickListenerC19731g(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.create_notice_editdraft_menu, (ViewGroup) null);
        this.f72534e = viewInflate;
        this.f72530a = (TextView) viewInflate.findViewById(C8207R.id.btnGive_up);
        this.f72531b = (TextView) this.f72534e.findViewById(C8207R.id.btnSave_draft);
        this.f72532c = (TextView) this.f72534e.findViewById(C8207R.id.btnCancel);
        this.f72530a.setOnClickListener(this);
        this.f72531b.setOnClickListener(this);
        this.f72532c.setOnClickListener(this);
        this.f72534e.setOnClickListener(this);
        setContentView(this.f72534e);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f72530a)) {
            dismiss();
            a aVar = this.f72533d;
            if (aVar != null) {
                aVar.mo75447c();
            }
        } else if (v11.equals(this.f72531b)) {
            dismiss();
            a aVar2 = this.f72533d;
            if (aVar2 != null) {
                aVar2.mo75446b();
            }
        } else if (v11.equals(this.f72532c)) {
            dismiss();
            a aVar3 = this.f72533d;
            if (aVar3 != null) {
                aVar3.mo75445a();
            }
        } else if (v11.equals(this.f72534e)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
