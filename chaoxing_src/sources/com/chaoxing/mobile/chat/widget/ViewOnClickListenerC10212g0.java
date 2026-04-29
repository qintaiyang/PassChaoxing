package com.chaoxing.mobile.chat.widget;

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
/* renamed from: com.chaoxing.mobile.chat.widget.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnClickListenerC10212g0 extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f34548a;

    /* renamed from: b */
    public TextView f34549b;

    /* renamed from: c */
    public TextView f34550c;

    /* renamed from: d */
    public a f34551d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.g0$a */
    public interface a {
        /* renamed from: a */
        void mo39005a();

        /* renamed from: b */
        void mo39006b();
    }

    /* renamed from: a */
    public final void m39003a(View view) {
        this.f34548a = (TextView) view.findViewById(C8207R.id.tv_person);
        this.f34549b = (TextView) view.findViewById(C8207R.id.tv_group_chat);
        this.f34550c = (TextView) view.findViewById(C8207R.id.tv_cancel);
        this.f34548a.setOnClickListener(this);
        this.f34549b.setOnClickListener(this);
        this.f34550c.setOnClickListener(this);
    }

    /* renamed from: b */
    public void m39004b(a onItemClickListener) {
        this.f34551d = onItemClickListener;
    }

    public ViewOnClickListenerC10212g0(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_create_red_packet_pop, (ViewGroup) null);
        m39003a(viewInflate);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f34548a)) {
            dismiss();
            a aVar = this.f34551d;
            if (aVar != null) {
                aVar.mo39005a();
            }
        } else if (v11.equals(this.f34549b)) {
            dismiss();
            a aVar2 = this.f34551d;
            if (aVar2 != null) {
                aVar2.mo39006b();
            }
        } else if (v11.equals(this.f34550c)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
