package com.chaoxing.mobile.chat.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.widget.VerifyPwdInputView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC10208e0 extends Dialog {

    /* renamed from: a */
    public Context f34486a;

    /* renamed from: b */
    public TextView f34487b;

    /* renamed from: c */
    public ImageView f34488c;

    /* renamed from: d */
    public TextView f34489d;

    /* renamed from: e */
    public EditText f34490e;

    /* renamed from: f */
    public VerifyPwdInputView f34491f;

    /* renamed from: g */
    public TextView f34492g;

    /* renamed from: h */
    public Button f34493h;

    /* renamed from: i */
    public Button f34494i;

    /* renamed from: j */
    public View f34495j;

    /* renamed from: k */
    public boolean f34496k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f34497l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f34498m;

    /* renamed from: n */
    public DialogInterface.OnClickListener f34499n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.e0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(DialogC10208e0.this.f34494i)) {
                if (DialogC10208e0.this.f34497l != null) {
                    DialogC10208e0.this.f34497l.onClick(DialogC10208e0.this, -1);
                }
                if (DialogC10208e0.this.f34496k) {
                    DialogC10208e0.this.dismiss();
                }
            } else if (v11.equals(DialogC10208e0.this.f34493h)) {
                if (DialogC10208e0.this.f34498m != null) {
                    DialogC10208e0.this.f34498m.onClick(DialogC10208e0.this, -2);
                }
                DialogC10208e0.this.dismiss();
            } else if (v11.equals(DialogC10208e0.this.f34488c) && DialogC10208e0.this.f34499n != null) {
                DialogC10208e0.this.f34499n.onClick(DialogC10208e0.this, -3);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC10208e0(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f34496k = true;
        this.f34486a = context;
        m38979m();
    }

    /* renamed from: B */
    public DialogC10208e0 m38973B(String text, DialogInterface.OnClickListener positiveListener) {
        return m38972A(text, 0, positiveListener);
    }

    /* renamed from: u */
    public DialogC10208e0 m38987u(int textId, DialogInterface.OnClickListener negativeListener) {
        return m38988v(null, textId, negativeListener);
    }

    /* renamed from: w */
    public DialogC10208e0 m38989w(String text, DialogInterface.OnClickListener negativeListener) {
        return m38988v(text, 0, negativeListener);
    }

    /* renamed from: x */
    public void m38990x(boolean OK) {
        if (OK) {
            this.f34489d.setVisibility(8);
            this.f34491f.setVisibility(0);
            this.f34492g.setVisibility(0);
            this.f34490e.setVisibility(0);
            this.f34488c.setVisibility(8);
            return;
        }
        this.f34489d.setVisibility(0);
        this.f34491f.setVisibility(8);
        this.f34492g.setVisibility(8);
        this.f34490e.setVisibility(8);
        this.f34488c.setVisibility(0);
    }

    /* renamed from: z */
    public DialogC10208e0 m38992z(int textId, DialogInterface.OnClickListener positiveListener) {
        return m38972A(null, textId, positiveListener);
    }

    /* renamed from: A */
    public final DialogC10208e0 m38972A(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f34494i.setVisibility(0);
        if (this.f34493h.getVisibility() == 0) {
            this.f34495j.setVisibility(0);
        }
        if (text != null) {
            this.f34494i.setText(text);
        } else {
            this.f34494i.setText(textId);
        }
        this.f34497l = positiveListener;
        return this;
    }

    /* renamed from: h */
    public EditText m38974h() {
        return this.f34490e;
    }

    /* renamed from: i */
    public String m38975i() {
        return this.f34491f.getInputText();
    }

    /* renamed from: j */
    public TextView m38976j() {
        return this.f34489d;
    }

    /* renamed from: k */
    public TextView m38977k() {
        return this.f34492g;
    }

    /* renamed from: l */
    public VerifyPwdInputView m38978l() {
        return this.f34491f;
    }

    /* renamed from: m */
    public final void m38979m() {
        super.setContentView(C8207R.layout.create_chat_dialog);
        this.f34487b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f34488c = (ImageView) findViewById(C8207R.id.ivRight);
        this.f34489d = (TextView) findViewById(C8207R.id.tvContent);
        this.f34490e = (EditText) findViewById(C8207R.id.etInput);
        this.f34491f = (VerifyPwdInputView) findViewById(C8207R.id.view_input);
        this.f34492g = (TextView) findViewById(C8207R.id.tvNotice);
        this.f34493h = (Button) findViewById(C8207R.id.btnCancel);
        this.f34494i = (Button) findViewById(C8207R.id.btnOk);
        this.f34495j = findViewById(C8207R.id.vDividerLine1);
        a aVar = new a();
        this.f34493h.setOnClickListener(aVar);
        this.f34494i.setOnClickListener(aVar);
        this.f34488c.setOnClickListener(aVar);
    }

    /* renamed from: n */
    public DialogC10208e0 m38980n(int textId) {
        this.f34489d.setText(textId);
        this.f34489d.setVisibility(0);
        return this;
    }

    /* renamed from: o */
    public DialogC10208e0 m38981o(String text) {
        this.f34489d.setText(text);
        this.f34489d.setVisibility(0);
        return this;
    }

    /* renamed from: p */
    public DialogC10208e0 m38982p(int textId) {
        this.f34492g.setText(textId);
        this.f34492g.setVisibility(0);
        return this;
    }

    /* renamed from: q */
    public DialogC10208e0 m38983q(String text) {
        this.f34492g.setText(text);
        this.f34492g.setVisibility(0);
        return this;
    }

    /* renamed from: r */
    public DialogC10208e0 m38984r(int textId) {
        this.f34487b.setText(textId);
        this.f34487b.setVisibility(0);
        return this;
    }

    /* renamed from: s */
    public DialogC10208e0 m38985s(String text) {
        this.f34487b.setText(text);
        this.f34487b.setVisibility(0);
        return this;
    }

    /* renamed from: t */
    public void m38986t(boolean isbtnOkDismissDialog) {
        this.f34496k = isbtnOkDismissDialog;
    }

    /* renamed from: v */
    public final DialogC10208e0 m38988v(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f34493h.setVisibility(0);
        if (text != null) {
            this.f34493h.setText(text);
        } else {
            this.f34493h.setText(textId);
        }
        this.f34498m = negativeListener;
        return this;
    }

    /* renamed from: y */
    public void m38991y(DialogInterface.OnClickListener onRigButtonClickListener) {
        this.f34499n = onRigButtonClickListener;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
    }

    public DialogC10208e0(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f34496k = true;
        this.f34486a = context;
        m38979m();
    }
}
