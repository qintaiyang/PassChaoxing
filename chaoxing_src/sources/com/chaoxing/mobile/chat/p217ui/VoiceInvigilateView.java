package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceInvigilateView extends LinearLayout implements View.OnClickListener {

    /* renamed from: g */
    public static final String f32950g = "VoiceInvigilateView";

    /* renamed from: a */
    public Context f32951a;

    /* renamed from: b */
    public View f32952b;

    /* renamed from: c */
    public ImageView f32953c;

    /* renamed from: d */
    public ImageView f32954d;

    /* renamed from: e */
    public TextView f32955e;

    /* renamed from: f */
    public InterfaceC9850a f32956f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.VoiceInvigilateView$a */
    public interface InterfaceC9850a {
        /* renamed from: a */
        void mo34038a();

        /* renamed from: b */
        void mo34039b();
    }

    /* renamed from: a */
    public final void m37947a() {
        View viewInflate = LayoutInflater.from(this.f32951a).inflate(C8207R.layout.voice_invigilate_pw, (ViewGroup) this, true);
        this.f32952b = viewInflate;
        this.f32953c = (ImageView) viewInflate.findViewById(C8207R.id.btn_answer_voice);
        this.f32954d = (ImageView) this.f32952b.findViewById(C8207R.id.btn_refuse_voice);
        this.f32955e = (TextView) this.f32952b.findViewById(C8207R.id.tv_voice_invigilate);
        this.f32953c.setOnClickListener(this);
        this.f32954d.setOnClickListener(this);
    }

    public void setOnViewClickListener(InterfaceC9850a mOnViewClickListener) {
        this.f32956f = mOnViewClickListener;
    }

    public void setTvInviTitle(String name) {
        Context context;
        TextView textView = this.f32955e;
        if (textView == null || (context = this.f32951a) == null) {
            return;
        }
        int i11 = C8207R.string.from_invigilate_voice_req;
        if (TextUtils.isEmpty(name)) {
            name = "";
        }
        textView.setText(context.getString(i11, name));
    }

    public VoiceInvigilateView(Context context) {
        super(context);
        this.f32951a = context;
        m37947a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f32956f == null) {
            C6335d.m22919d().mo22911w(f32950g, "mOnViewClickListener is null");
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_answer_voice) {
            this.f32956f.mo34038a();
        } else if (id2 == C8207R.id.btn_refuse_voice) {
            this.f32956f.mo34039b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
