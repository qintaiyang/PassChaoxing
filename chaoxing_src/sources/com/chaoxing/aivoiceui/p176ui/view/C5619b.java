package com.chaoxing.aivoiceui.p176ui.view;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5619b {

    /* renamed from: a */
    public PopupWindow f17156a;

    /* renamed from: b */
    public TextView f17157b;

    /* renamed from: c */
    public b f17158c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C5619b.this.f17158c != null) {
                C5619b.this.f17158c.m18908a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.b$b */
    public interface b {
        /* renamed from: a */
        void m18908a();
    }

    /* renamed from: b */
    public void m18903b() {
        PopupWindow popupWindow = this.f17156a;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f17156a.dismiss();
    }

    /* renamed from: c */
    public final void m18904c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5421R.layout.cxai_notify_view, (ViewGroup) null);
        this.f17157b = (TextView) viewInflate.findViewById(C5421R.id.tv_message);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        this.f17156a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f17156a.setBackgroundDrawable(new BitmapDrawable());
        this.f17156a.setFocusable(true);
        this.f17156a.setOutsideTouchable(true);
        this.f17156a.setClippingEnabled(false);
        viewInflate.setOnClickListener(new a());
    }

    /* renamed from: d */
    public boolean m18905d() {
        return this.f17156a.isShowing();
    }

    /* renamed from: e */
    public void m18906e(b bVar) {
        this.f17158c = bVar;
    }

    /* renamed from: f */
    public void m18907f(SpannableString spannableString, View view) {
        TextView textView = this.f17157b;
        if (textView != null && spannableString != null) {
            textView.setText(spannableString);
        }
        this.f17156a.showAsDropDown(view, (int) C5133d.m15540a(view.getContext(), 8.0f), 0, 8388693);
    }

    public C5619b(Context context) {
        m18904c(context);
    }
}
