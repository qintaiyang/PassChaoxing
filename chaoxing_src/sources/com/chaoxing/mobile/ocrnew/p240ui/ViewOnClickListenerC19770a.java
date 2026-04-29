package com.chaoxing.mobile.ocrnew.p240ui;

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
/* renamed from: com.chaoxing.mobile.ocrnew.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19770a extends PopupWindow implements View.OnClickListener {

    /* renamed from: f */
    public static a f72711f;

    /* renamed from: a */
    public TextView f72712a;

    /* renamed from: b */
    public TextView f72713b;

    /* renamed from: c */
    public TextView f72714c;

    /* renamed from: d */
    public TextView f72715d;

    /* renamed from: e */
    public final View f72716e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.a$a */
    public interface a {
        /* renamed from: a */
        void mo77876a();

        /* renamed from: b */
        void mo77877b();

        /* renamed from: c */
        void mo77878c();

        /* renamed from: d */
        void mo77879d();
    }

    /* renamed from: a */
    public static void m77885a(a onMenuItemClickListener) {
        f72711f = onMenuItemClickListener;
    }

    public ViewOnClickListenerC19770a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.print_popmenu, (ViewGroup) null);
        this.f72716e = viewInflate;
        this.f72715d = (TextView) viewInflate.findViewById(C8207R.id.btnAlbum);
        this.f72712a = (TextView) viewInflate.findViewById(C8207R.id.btnYun);
        this.f72713b = (TextView) viewInflate.findViewById(C8207R.id.btnLocal);
        this.f72714c = (TextView) viewInflate.findViewById(C8207R.id.btnCancel);
        this.f72715d.setOnClickListener(this);
        this.f72712a.setOnClickListener(this);
        this.f72713b.setOnClickListener(this);
        this.f72714c.setOnClickListener(this);
        viewInflate.setOnClickListener(this);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f72712a)) {
            dismiss();
            a aVar = f72711f;
            if (aVar != null) {
                aVar.mo77879d();
            }
        } else if (v11.equals(this.f72713b)) {
            dismiss();
            a aVar2 = f72711f;
            if (aVar2 != null) {
                aVar2.mo77878c();
            }
        } else if (v11.equals(this.f72715d)) {
            dismiss();
            a aVar3 = f72711f;
            if (aVar3 != null) {
                aVar3.mo77877b();
            }
        } else if (v11.equals(this.f72714c)) {
            dismiss();
            a aVar4 = f72711f;
            if (aVar4 != null) {
                aVar4.mo77876a();
            }
        } else if (v11.equals(this.f72716e)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
