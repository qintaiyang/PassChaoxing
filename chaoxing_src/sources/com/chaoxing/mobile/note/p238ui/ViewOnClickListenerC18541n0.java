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
/* renamed from: com.chaoxing.mobile.note.ui.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18541n0 extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public a f66998a;

    /* renamed from: b */
    public View f66999b;

    /* renamed from: c */
    public RelativeLayout f67000c;

    /* renamed from: d */
    public RelativeLayout f67001d;

    /* renamed from: e */
    public TextView f67002e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.n0$a */
    public interface a {
        /* renamed from: b */
        void mo71880b();

        void onCancel();

        void onDelete();

        /* renamed from: x */
        void mo71881x();
    }

    /* renamed from: a */
    public void m72799a(boolean has) {
        if (has) {
            this.f67001d.setVisibility(0);
        } else {
            this.f67001d.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m72800b(boolean has) {
        if (has) {
            this.f67000c.setVisibility(0);
        } else {
            this.f67000c.setVisibility(8);
        }
    }

    /* renamed from: c */
    public void m72801c(a onMenuItemClickListener) {
        this.f66998a = onMenuItemClickListener;
    }

    public ViewOnClickListenerC18541n0(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.note_detail_editor_menu, (ViewGroup) null);
        this.f66999b = viewInflate;
        this.f67000c = (RelativeLayout) viewInflate.findViewById(C8207R.id.rl_Save);
        this.f67001d = (RelativeLayout) this.f66999b.findViewById(C8207R.id.rl_delete);
        this.f67002e = (TextView) this.f66999b.findViewById(C8207R.id.tvCancel);
        this.f67000c.setOnClickListener(this);
        this.f67001d.setOnClickListener(this);
        this.f67002e.setOnClickListener(this);
        this.f66999b.setOnClickListener(this);
        setContentView(this.f66999b);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67000c)) {
            dismiss();
            a aVar = this.f66998a;
            if (aVar != null) {
                aVar.mo71880b();
            }
        } else if (v11.equals(this.f67001d)) {
            dismiss();
            a aVar2 = this.f66998a;
            if (aVar2 != null) {
                aVar2.onDelete();
            }
        } else if (v11.equals(this.f67002e)) {
            dismiss();
            a aVar3 = this.f66998a;
            if (aVar3 != null) {
                aVar3.onCancel();
            }
        } else if (v11.equals(this.f66999b)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
