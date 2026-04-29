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
/* renamed from: com.chaoxing.mobile.chat.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnClickListenerC10202c extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f34464a;

    /* renamed from: b */
    public TextView f34465b;

    /* renamed from: c */
    public TextView f34466c;

    /* renamed from: d */
    public a f34467d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.c$a */
    public interface a {
        /* renamed from: a */
        void mo35384a();

        /* renamed from: b */
        void mo35385b();
    }

    /* renamed from: a */
    public final void m38957a(View view) {
        this.f34464a = (TextView) view.findViewById(C8207R.id.tv_single);
        this.f34465b = (TextView) view.findViewById(C8207R.id.tv_combine);
        this.f34466c = (TextView) view.findViewById(C8207R.id.tv_cancel);
        this.f34464a.setOnClickListener(this);
        this.f34465b.setOnClickListener(this);
        this.f34466c.setOnClickListener(this);
    }

    /* renamed from: b */
    public void m38958b(a onItemClickListener) {
        this.f34467d = onItemClickListener;
    }

    public ViewOnClickListenerC10202c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_batch_forward_popup, (ViewGroup) null);
        m38957a(viewInflate);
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
        if (v11.equals(this.f34464a)) {
            dismiss();
            a aVar = this.f34467d;
            if (aVar != null) {
                aVar.mo35384a();
            }
        } else if (v11.equals(this.f34465b)) {
            dismiss();
            a aVar2 = this.f34467d;
            if (aVar2 != null) {
                aVar2.mo35385b();
            }
        } else if (v11.equals(this.f34466c)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
