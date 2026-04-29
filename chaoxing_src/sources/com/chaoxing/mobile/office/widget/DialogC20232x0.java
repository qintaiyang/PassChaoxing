package com.chaoxing.mobile.office.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.office.widget.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20232x0 extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public final String f74579a;

    /* renamed from: b */
    public final c f74580b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.x0$b */
    public static class b {

        /* renamed from: a */
        public final Context f74581a;

        /* renamed from: b */
        public String f74582b;

        /* renamed from: c */
        public c f74583c;

        /* renamed from: c */
        public DialogC20232x0 m80115c() {
            return new DialogC20232x0(this.f74581a, this);
        }

        /* renamed from: d */
        public b m80116d(String message) {
            this.f74582b = message;
            return this;
        }

        /* renamed from: e */
        public b m80117e(c onPunchConfirmCancelListener) {
            this.f74583c = onPunchConfirmCancelListener;
            return this;
        }

        public b(Context context) {
            this.f74581a = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.x0$c */
    public interface c {
        /* renamed from: b */
        void mo78079b();

        void onCancel();
    }

    public DialogC20232x0(@NonNull Context context, b builder) {
        super(context, C8207R.style.wifipunch_dialog_style);
        this.f74579a = builder.f74582b;
        this.f74580b = builder.f74583c;
    }

    /* renamed from: a */
    public final void m80112a() {
        TextView textView = (TextView) findViewById(C8207R.id.tv_cancel);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_message);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_confirm);
        setCanceledOnTouchOutside(true);
        textView.setOnClickListener(this);
        textView3.setOnClickListener(this);
        if (TextUtils.isEmpty(this.f74579a)) {
            return;
        }
        textView2.setText(this.f74579a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.tv_cancel) {
            c cVar = this.f74580b;
            if (cVar != null) {
                cVar.onCancel();
            }
            dismiss();
        } else if (v11.getId() == C8207R.id.tv_confirm) {
            c cVar2 = this.f74580b;
            if (cVar2 != null) {
                cVar2.mo78079b();
            }
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.wifi_punch_confirm_cancel_dialog);
        m80112a();
    }
}
