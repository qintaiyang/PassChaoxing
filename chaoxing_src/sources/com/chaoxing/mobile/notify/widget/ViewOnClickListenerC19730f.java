package com.chaoxing.mobile.notify.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.widget.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19730f extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f72525a;

    /* renamed from: b */
    public TextView f72526b;

    /* renamed from: c */
    public TextView f72527c;

    /* renamed from: d */
    public a f72528d;

    /* renamed from: e */
    public View f72529e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.f$a */
    public interface a {
        /* renamed from: a */
        void mo57225a();

        /* renamed from: b */
        void mo57226b();

        /* renamed from: c */
        void mo57227c();
    }

    /* renamed from: a */
    public void m77714a(a onMenuItemClickListener) {
        this.f72528d = onMenuItemClickListener;
    }

    public ViewOnClickListenerC19730f(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.create_notice_draft_menu, (ViewGroup) null);
        this.f72529e = viewInflate;
        this.f72525a = (TextView) viewInflate.findViewById(C8207R.id.btnGive_up);
        this.f72526b = (TextView) this.f72529e.findViewById(C8207R.id.btnSave_draft);
        this.f72527c = (TextView) this.f72529e.findViewById(C8207R.id.btnCancel);
        this.f72525a.setOnClickListener(this);
        this.f72526b.setOnClickListener(this);
        this.f72527c.setOnClickListener(this);
        this.f72529e.setOnClickListener(this);
        setContentView(this.f72529e);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f72525a)) {
            dismiss();
            a aVar = this.f72528d;
            if (aVar != null) {
                aVar.mo57227c();
            }
        } else if (v11.equals(this.f72526b)) {
            dismiss();
            a aVar2 = this.f72528d;
            if (aVar2 != null) {
                aVar2.mo57226b();
            }
        } else if (v11.equals(this.f72527c)) {
            dismiss();
            a aVar3 = this.f72528d;
            if (aVar3 != null) {
                aVar3.mo57225a();
            }
        } else if (v11.equals(this.f72529e)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
