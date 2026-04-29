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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18549p0 extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public a f67035a;

    /* renamed from: b */
    public View f67036b;

    /* renamed from: c */
    public RelativeLayout f67037c;

    /* renamed from: d */
    public RelativeLayout f67038d;

    /* renamed from: e */
    public TextView f67039e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.p0$a */
    public interface a {
        /* renamed from: a */
        void m72825a();

        /* renamed from: b */
        void m72826b();

        void onCancel();
    }

    /* renamed from: a */
    public void m72824a(a onMenuItemClickListener) {
        this.f67035a = onMenuItemClickListener;
    }

    public ViewOnClickListenerC18549p0(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.note_heji_add_menu, (ViewGroup) null);
        this.f67036b = viewInflate;
        this.f67037c = (RelativeLayout) viewInflate.findViewById(C8207R.id.rl_new);
        this.f67038d = (RelativeLayout) this.f67036b.findViewById(C8207R.id.rl_Add);
        this.f67039e = (TextView) this.f67036b.findViewById(C8207R.id.tvCancel);
        this.f67037c.setOnClickListener(this);
        this.f67038d.setOnClickListener(this);
        this.f67039e.setOnClickListener(this);
        this.f67036b.setOnClickListener(this);
        setContentView(this.f67036b);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67037c)) {
            dismiss();
            a aVar = this.f67035a;
            if (aVar != null) {
                aVar.m72825a();
            }
        } else if (v11.equals(this.f67038d)) {
            dismiss();
            a aVar2 = this.f67035a;
            if (aVar2 != null) {
                aVar2.m72826b();
            }
        } else if (v11.equals(this.f67039e)) {
            dismiss();
            a aVar3 = this.f67035a;
            if (aVar3 != null) {
                aVar3.onCancel();
            }
        } else if (v11.equals(this.f67036b)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
