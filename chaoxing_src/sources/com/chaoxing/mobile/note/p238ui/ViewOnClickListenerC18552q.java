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
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18552q extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f67052a;

    /* renamed from: b */
    public TextView f67053b;

    /* renamed from: c */
    public a f67054c;

    /* renamed from: d */
    public View f67055d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.q$a */
    public interface a {
        /* renamed from: a */
        void m72834a();

        /* renamed from: b */
        void m72835b();
    }

    /* renamed from: a */
    public void m72833a(a onMenuItemClickListener) {
        this.f67054c = onMenuItemClickListener;
    }

    public ViewOnClickListenerC18552q(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pop_feedback, (ViewGroup) null);
        this.f67055d = viewInflate;
        this.f67052a = (TextView) viewInflate.findViewById(C8207R.id.tv_audio);
        this.f67053b = (TextView) this.f67055d.findViewById(C8207R.id.tv_other);
        this.f67052a.setOnClickListener(this);
        this.f67053b.setOnClickListener(this);
        this.f67055d.setOnClickListener(this);
        setContentView(this.f67055d);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f67052a)) {
            dismiss();
            a aVar = this.f67054c;
            if (aVar != null) {
                aVar.m72835b();
            }
        } else if (v11.equals(this.f67053b)) {
            dismiss();
            a aVar2 = this.f67054c;
            if (aVar2 != null) {
                aVar2.m72834a();
            }
        } else if (v11.equals(this.f67055d)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x11, int y11) {
        super.showAtLocation(parent, gravity, x11, y11);
    }
}
