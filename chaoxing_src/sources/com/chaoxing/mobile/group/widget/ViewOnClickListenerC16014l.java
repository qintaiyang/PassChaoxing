package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.widget.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewOnClickListenerC16014l implements View.OnClickListener {

    /* renamed from: a */
    public Context f57201a;

    /* renamed from: b */
    public a f57202b;

    /* renamed from: c */
    public PopupWindow f57203c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.l$a */
    public interface a {
        /* renamed from: a */
        void mo57060a();

        /* renamed from: b */
        void mo57061b();

        /* renamed from: c */
        void mo57062c();
    }

    /* renamed from: a */
    public void m62002a() {
        View viewInflate = LayoutInflater.from(this.f57201a).inflate(C8207R.layout.pw_topic_editor_option, (ViewGroup) null);
        this.f57203c = new PopupWindow(viewInflate, -1, -1, true);
        viewInflate.findViewById(C8207R.id.rlContainer).setOnClickListener(this);
        ((TextView) viewInflate.findViewById(C8207R.id.choose_camera)).setOnClickListener(this);
        ((TextView) viewInflate.findViewById(C8207R.id.choose_pick)).setOnClickListener(this);
        ((TextView) viewInflate.findViewById(C8207R.id.choose_canncel)).setOnClickListener(this);
        this.f57203c.setBackgroundDrawable(new ColorDrawable(0));
        this.f57203c.setFocusable(true);
        this.f57203c.setOutsideTouchable(true);
        this.f57203c.setAnimationStyle(C25727R.style.popup_window);
    }

    /* renamed from: b */
    public void m62003b() {
        PopupWindow popupWindow = this.f57203c;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f57203c.dismiss();
    }

    /* renamed from: c */
    public void m62004c(a listener) {
        this.f57202b = listener;
    }

    /* renamed from: d */
    public void m62005d(View parentView) {
        this.f57203c.showAtLocation(parentView, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f57203c);
    }

    public ViewOnClickListenerC16014l(Context context) {
        this.f57201a = context;
        m62002a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.choose_camera) {
            a aVar = this.f57202b;
            if (aVar != null) {
                aVar.mo57062c();
            }
        } else if (v11.getId() == C8207R.id.choose_pick) {
            a aVar2 = this.f57202b;
            if (aVar2 != null) {
                aVar2.mo57061b();
            }
        } else if (v11.getId() == C8207R.id.choose_canncel || v11.getId() == C8207R.id.rlContainer) {
            this.f57203c.dismiss();
            a aVar3 = this.f57202b;
            if (aVar3 != null) {
                aVar3.mo57060a();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
