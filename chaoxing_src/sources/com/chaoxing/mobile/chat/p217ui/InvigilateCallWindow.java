package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class InvigilateCallWindow extends RelativeLayout implements View.OnClickListener {

    /* renamed from: e */
    public static final String f32421e = "InvigilateCallWindow";

    /* renamed from: a */
    public Context f32422a;

    /* renamed from: b */
    public View f32423b;

    /* renamed from: c */
    public ImageView f32424c;

    /* renamed from: d */
    public InterfaceC9717a f32425d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.InvigilateCallWindow$a */
    public interface InterfaceC9717a {
        /* renamed from: a */
        void mo34037a();
    }

    /* renamed from: a */
    public final void m37366a() {
        View viewInflate = LayoutInflater.from(this.f32422a).inflate(C8207R.layout.voice_invigilate_call_window, (ViewGroup) this, true);
        this.f32423b = viewInflate;
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.btn_refuse_call);
        this.f32424c = imageView;
        imageView.setOnClickListener(this);
    }

    public void setOnViewClickListener(InterfaceC9717a mOnViewClickListener) {
        this.f32425d = mOnViewClickListener;
    }

    public InvigilateCallWindow(Context context) {
        super(context);
        this.f32422a = context;
        m37366a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f32425d == null) {
            C6335d.m22919d().mo22911w(f32421e, "mOnViewClickListener is null");
            NBSActionInstrumentation.onClickEventExit();
        } else {
            if (v11.getId() == C8207R.id.btn_refuse_call) {
                this.f32425d.mo34037a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
