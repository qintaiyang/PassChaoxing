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
import com.chaoxing.mobile.util.C22775j0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19729e extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public Context f72517a;

    /* renamed from: b */
    public TextView f72518b;

    /* renamed from: c */
    public TextView f72519c;

    /* renamed from: d */
    public TextView f72520d;

    /* renamed from: e */
    public TextView f72521e;

    /* renamed from: f */
    public a f72522f;

    /* renamed from: g */
    public View f72523g;

    /* renamed from: h */
    public View f72524h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.e$a */
    public interface a {
        /* renamed from: a */
        void mo77306a();

        /* renamed from: b */
        void mo77307b();

        /* renamed from: c */
        void mo77308c();

        /* renamed from: d */
        void mo77309d();
    }

    /* renamed from: a */
    public void m77713a(a onMenuItemClickListener) {
        this.f72522f = onMenuItemClickListener;
    }

    public ViewOnClickListenerC19729e(Context context) {
        this.f72517a = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.notify_reply_menu, (ViewGroup) null);
        this.f72523g = viewInflate;
        this.f72518b = (TextView) viewInflate.findViewById(C8207R.id.btn_save_reply);
        this.f72519c = (TextView) this.f72523g.findViewById(C8207R.id.btn_save_all);
        TextView textView = (TextView) this.f72523g.findViewById(C8207R.id.btn_save_relay);
        this.f72520d = textView;
        textView.setVisibility(8);
        this.f72521e = (TextView) this.f72523g.findViewById(C8207R.id.btnCancel);
        this.f72524h = this.f72523g.findViewById(C8207R.id.divider_replay_all);
        this.f72521e.setOnClickListener(this);
        this.f72518b.setOnClickListener(this);
        this.f72519c.setOnClickListener(this);
        this.f72520d.setOnClickListener(this);
        this.f72523g.setOnClickListener(this);
        setContentView(this.f72523g);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
        String strM91367f = C22775j0.m91367f(this.f72517a, "isShowReply", "0");
        if (!"1".equals(strM91367f) && !"2".equals(strM91367f)) {
            if ("2".equals(strM91367f)) {
                this.f72519c.setVisibility(0);
                this.f72518b.setVisibility(0);
                return;
            } else {
                this.f72519c.setVisibility(0);
                this.f72518b.setVisibility(0);
                return;
            }
        }
        this.f72519c.setVisibility(8);
        this.f72524h.setVisibility(8);
        this.f72518b.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f72518b)) {
            dismiss();
            a aVar = this.f72522f;
            if (aVar != null) {
                aVar.mo77307b();
            }
        } else if (v11.equals(this.f72521e)) {
            dismiss();
            a aVar2 = this.f72522f;
            if (aVar2 != null) {
                aVar2.mo77306a();
            }
        } else if (v11.equals(this.f72519c)) {
            dismiss();
            a aVar3 = this.f72522f;
            if (aVar3 != null) {
                aVar3.mo77309d();
            }
        } else if (v11.equals(this.f72520d)) {
            dismiss();
            a aVar4 = this.f72522f;
            if (aVar4 != null) {
                aVar4.mo77308c();
            }
        } else if (v11.equals(this.f72523g)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
