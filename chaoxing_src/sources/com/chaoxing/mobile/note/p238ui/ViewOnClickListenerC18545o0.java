package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18545o0 extends PopupWindow implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public a f67010a;

    /* renamed from: b */
    public View f67011b;

    /* renamed from: c */
    public RelativeLayout f67012c;

    /* renamed from: d */
    public RelativeLayout f67013d;

    /* renamed from: e */
    public TextView f67014e;

    /* renamed from: f */
    public String f67015f;

    /* renamed from: g */
    public boolean f67016g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.o0$a */
    public interface a {
        /* renamed from: a */
        void mo71858a();

        /* renamed from: c */
        void mo71859c();

        /* renamed from: d */
        void mo71860d();

        /* renamed from: e */
        void mo71861e();

        void onCancel();

        void onCheckedChanged(boolean check);
    }

    /* renamed from: a */
    public boolean m72806a() {
        return this.f67016g;
    }

    /* renamed from: b */
    public void m72807b(String createPuid) {
        this.f67015f = createPuid;
    }

    /* renamed from: c */
    public void m72808c(a onMenuItemClickListener) {
        this.f67010a = onMenuItemClickListener;
    }

    /* renamed from: d */
    public void m72809d(boolean openInviteSign) {
        this.f67016g = openInviteSign;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean b11) {
        a aVar = this.f67010a;
        if (aVar != null) {
            aVar.onCheckedChanged(b11);
        }
    }

    public ViewOnClickListenerC18545o0(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.note_detail_share_menu, (ViewGroup) null);
        this.f67011b = viewInflate;
        this.f67012c = (RelativeLayout) viewInflate.findViewById(C8207R.id.rl_cooperate);
        this.f67013d = (RelativeLayout) this.f67011b.findViewById(C8207R.id.rl_save);
        this.f67014e = (TextView) this.f67011b.findViewById(C8207R.id.tvCancel);
        this.f67012c.setOnClickListener(this);
        this.f67013d.setOnClickListener(this);
        this.f67014e.setOnClickListener(this);
        this.f67011b.setOnClickListener(this);
        setContentView(this.f67011b);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67013d)) {
            dismiss();
            a aVar = this.f67010a;
            if (aVar != null) {
                aVar.mo71859c();
            }
        } else if (v11.equals(this.f67012c)) {
            dismiss();
            a aVar2 = this.f67010a;
            if (aVar2 != null) {
                aVar2.mo71860d();
            }
        } else if (v11.equals(this.f67014e)) {
            dismiss();
            a aVar3 = this.f67010a;
            if (aVar3 != null) {
                aVar3.onCancel();
            }
        } else if (v11.equals(this.f67011b)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
