package com.chaoxing.mobile.chat.widget;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.widget.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewOnClickListenerC10255v0 extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public View f34808a;

    /* renamed from: b */
    public View f34809b;

    /* renamed from: c */
    public View f34810c;

    /* renamed from: d */
    public TextView f34811d;

    /* renamed from: e */
    public TextView f34812e;

    /* renamed from: f */
    public TextView f34813f;

    /* renamed from: g */
    public ImageView f34814g;

    /* renamed from: h */
    public ImageView f34815h;

    /* renamed from: i */
    public ImageView f34816i;

    /* renamed from: j */
    public TextView f34817j;

    /* renamed from: k */
    public a f34818k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.v0$a */
    public interface a {
        /* renamed from: a */
        void mo37945a(int mode);
    }

    /* renamed from: a */
    public final void m39209a(View contentView) {
        this.f34808a = contentView.findViewById(C8207R.id.rl_send_both);
        this.f34809b = contentView.findViewById(C8207R.id.rl_send_voice);
        this.f34810c = contentView.findViewById(C8207R.id.rl_send_text);
        this.f34811d = (TextView) contentView.findViewById(C8207R.id.btn_send_both);
        this.f34812e = (TextView) contentView.findViewById(C8207R.id.btn_send_voice);
        this.f34813f = (TextView) contentView.findViewById(C8207R.id.btn_send_text);
        this.f34814g = (ImageView) contentView.findViewById(C8207R.id.iv_send_both);
        this.f34815h = (ImageView) contentView.findViewById(C8207R.id.iv_send_voice);
        this.f34816i = (ImageView) contentView.findViewById(C8207R.id.iv_send_text);
        this.f34817j = (TextView) contentView.findViewById(C8207R.id.btn_cancel);
        this.f34808a.setOnClickListener(this);
        this.f34809b.setOnClickListener(this);
        this.f34810c.setOnClickListener(this);
        this.f34817j.setOnClickListener(this);
    }

    /* renamed from: b */
    public final void m39210b(int mode) {
        if (mode == 0) {
            this.f34814g.setVisibility(0);
            this.f34815h.setVisibility(8);
            this.f34816i.setVisibility(8);
            this.f34811d.setTextColor(Color.parseColor("#ff0099ff"));
            this.f34812e.setTextColor(Color.parseColor("#ff333333"));
            this.f34813f.setTextColor(Color.parseColor("#ff333333"));
            return;
        }
        if (mode == 1) {
            this.f34814g.setVisibility(8);
            this.f34815h.setVisibility(0);
            this.f34816i.setVisibility(8);
            this.f34811d.setTextColor(Color.parseColor("#ff333333"));
            this.f34812e.setTextColor(Color.parseColor("#ff0099ff"));
            this.f34813f.setTextColor(Color.parseColor("#ff333333"));
            return;
        }
        if (mode == 2) {
            this.f34814g.setVisibility(8);
            this.f34815h.setVisibility(8);
            this.f34816i.setVisibility(0);
            this.f34811d.setTextColor(Color.parseColor("#ff333333"));
            this.f34812e.setTextColor(Color.parseColor("#ff333333"));
            this.f34813f.setTextColor(Color.parseColor("#ff0099ff"));
        }
    }

    /* renamed from: c */
    public void m39211c(a onMenuItemClickListener) {
        this.f34818k = onMenuItemClickListener;
    }

    public ViewOnClickListenerC10255v0(Context context, int mode) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_voice_record_mode, (ViewGroup) null);
        setContentView(viewInflate);
        m39209a(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        m39210b(mode);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f34808a) {
            dismiss();
            a aVar = this.f34818k;
            if (aVar != null) {
                aVar.mo37945a(0);
            }
            m39210b(0);
        } else if (v11 == this.f34809b) {
            dismiss();
            a aVar2 = this.f34818k;
            if (aVar2 != null) {
                aVar2.mo37945a(1);
            }
            m39210b(1);
        } else if (v11 == this.f34810c) {
            dismiss();
            a aVar3 = this.f34818k;
            if (aVar3 != null) {
                aVar3.mo37945a(2);
            }
            m39210b(2);
        } else if (v11 == this.f34817j) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
