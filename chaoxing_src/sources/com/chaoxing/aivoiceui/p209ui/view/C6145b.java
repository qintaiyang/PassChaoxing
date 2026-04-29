package com.chaoxing.aivoiceui.p209ui.view;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6145b {

    /* renamed from: a */
    public PopupWindow f18883a;

    /* renamed from: b */
    public TextView f18884b;

    /* renamed from: c */
    public b f18885c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C6145b.this.f18885c != null) {
                C6145b.this.f18885c.mo22147a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.b$b */
    public interface b {
        /* renamed from: a */
        void mo22147a();
    }

    /* renamed from: b */
    public void m22142b() {
        PopupWindow popupWindow = this.f18883a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f18883a.dismiss();
    }

    /* renamed from: c */
    public final void m22143c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5947R.layout.cxai_notify_view, (ViewGroup) null);
        this.f18884b = (TextView) viewInflate.findViewById(C5947R.id.tv_message);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        this.f18883a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f18883a.setBackgroundDrawable(new BitmapDrawable());
        this.f18883a.setFocusable(true);
        this.f18883a.setOutsideTouchable(true);
        this.f18883a.setClippingEnabled(false);
        viewInflate.setOnClickListener(new a());
    }

    /* renamed from: d */
    public boolean m22144d() {
        return this.f18883a.isShowing();
    }

    /* renamed from: e */
    public void m22145e(b bVar) {
        this.f18885c = bVar;
    }

    /* renamed from: f */
    public void m22146f(SpannableString spannableString, View view) {
        TextView textView = this.f18884b;
        if (textView != null && spannableString != null) {
            textView.setText(spannableString);
        }
        this.f18883a.showAsDropDown(view, (int) C5659d.m18810a(view.getContext(), 8.0f), 0, 8388693);
    }

    public C6145b(Context context) {
        m22143c(context);
    }
}
