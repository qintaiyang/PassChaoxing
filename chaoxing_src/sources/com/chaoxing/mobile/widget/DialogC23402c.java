package com.chaoxing.mobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC23402c extends Dialog {

    /* renamed from: a */
    public Context f86509a;

    /* renamed from: b */
    public TextView f86510b;

    /* renamed from: c */
    public Button f86511c;

    /* renamed from: d */
    public Button f86512d;

    /* renamed from: e */
    public Button f86513e;

    /* renamed from: f */
    public View f86514f;

    /* renamed from: g */
    public View f86515g;

    /* renamed from: h */
    public EditText f86516h;

    /* renamed from: i */
    public LinearLayout f86517i;

    /* renamed from: j */
    public boolean f86518j;

    /* renamed from: k */
    public DialogInterface.OnClickListener f86519k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f86520l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f86521m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(DialogC23402c.this.f86512d)) {
                if (DialogC23402c.this.f86519k != null) {
                    DialogC23402c.this.f86519k.onClick(DialogC23402c.this, -1);
                }
                if (DialogC23402c.this.f86518j) {
                    DialogC23402c.this.dismiss();
                }
            } else if (v11.equals(DialogC23402c.this.f86511c)) {
                if (DialogC23402c.this.f86520l != null) {
                    DialogC23402c.this.f86520l.onClick(DialogC23402c.this, -2);
                }
                DialogC23402c.this.dismiss();
            } else if (v11.equals(DialogC23402c.this.f86513e)) {
                if (DialogC23402c.this.f86521m != null) {
                    DialogC23402c.this.f86521m.onClick(DialogC23402c.this, -3);
                }
                DialogC23402c.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC23402c(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f86518j = true;
        this.f86509a = context;
        m93865l();
    }

    /* renamed from: A */
    public DialogC23402c m93856A(int textId, DialogInterface.OnClickListener negativeListener) {
        return m93866m(null, textId, negativeListener);
    }

    /* renamed from: B */
    public DialogC23402c m93857B(String text, DialogInterface.OnClickListener negativeListener) {
        return m93866m(text, 0, negativeListener);
    }

    /* renamed from: C */
    public DialogC23402c m93858C(int textId, DialogInterface.OnClickListener positiveListener) {
        return m93859D(null, textId, positiveListener);
    }

    /* renamed from: E */
    public DialogC23402c m93860E(String text, DialogInterface.OnClickListener positiveListener) {
        return m93859D(text, 0, positiveListener);
    }

    /* renamed from: x */
    public DialogC23402c m93877x(int textId, DialogInterface.OnClickListener negativeListener) {
        return m93878y(null, textId, negativeListener);
    }

    /* renamed from: z */
    public DialogC23402c m93879z(String text, DialogInterface.OnClickListener negativeListener) {
        return m93878y(text, 0, negativeListener);
    }

    /* renamed from: D */
    public final DialogC23402c m93859D(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f86512d.setVisibility(0);
        if (this.f86511c.getVisibility() == 0 || this.f86513e.getVisibility() == 0) {
            this.f86515g.setVisibility(0);
        }
        if (text != null) {
            this.f86512d.setText(text);
        } else {
            this.f86512d.setText(textId);
        }
        this.f86519k = positiveListener;
        return this;
    }

    /* renamed from: h */
    public void m93861h(View v11) {
        this.f86517i.addView(v11);
    }

    /* renamed from: k */
    public String m93864k() {
        return this.f86516h.getText().toString();
    }

    /* renamed from: l */
    public final void m93865l() {
        super.setContentView(C25727R.layout.customer_2dialog);
        this.f86510b = (TextView) findViewById(C25727R.id.tvTitle);
        this.f86511c = (Button) findViewById(C25727R.id.btnCancel);
        this.f86512d = (Button) findViewById(C25727R.id.btnOk);
        this.f86513e = (Button) findViewById(C25727R.id.btnNeutral);
        this.f86514f = findViewById(C25727R.id.vDividerLine);
        this.f86515g = findViewById(C25727R.id.vDividerLine1);
        this.f86517i = (LinearLayout) findViewById(C25727R.id.vContent);
        this.f86516h = (EditText) findViewById(C25727R.id.etContent);
        a aVar = new a();
        this.f86511c.setOnClickListener(aVar);
        this.f86512d.setOnClickListener(aVar);
    }

    /* renamed from: m */
    public final DialogC23402c m93866m(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f86513e.setVisibility(0);
        if (this.f86512d.getVisibility() == 0) {
            this.f86515g.setVisibility(0);
        }
        if (this.f86511c.getVisibility() == 0) {
            this.f86514f.setVisibility(0);
        }
        if (text != null) {
            this.f86513e.setText(text);
        } else {
            this.f86513e.setText(textId);
        }
        this.f86521m = neutralListener;
        return this;
    }

    /* renamed from: n */
    public DialogC23402c m93867n(int textId) {
        this.f86510b.setText(textId);
        this.f86510b.setVisibility(0);
        return this;
    }

    /* renamed from: o */
    public DialogC23402c m93868o(String text) {
        this.f86510b.setText(text);
        this.f86510b.setVisibility(0);
        return this;
    }

    /* renamed from: q */
    public void m93870q(boolean isbtnOkDismissDialog) {
        this.f86518j = isbtnOkDismissDialog;
    }

    /* renamed from: y */
    public final DialogC23402c m93878y(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f86511c.setVisibility(0);
        if (this.f86512d.getVisibility() == 0 || this.f86513e.getVisibility() == 0) {
            this.f86514f.setVisibility(0);
        }
        if (text != null) {
            this.f86511c.setText(text);
        } else {
            this.f86511c.setText(textId);
        }
        this.f86520l = negativeListener;
        return this;
    }

    /* renamed from: i */
    public final TextView m93862i() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        m93861h(viewInflate);
        return textView;
    }

    /* renamed from: j */
    public final TextView m93863j() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.tvMessage);
        textView.setGravity(3);
        textView.setPadding((int) C6514d.m23592a(this.f86509a, 15.0f), 0, (int) C6514d.m23592a(this.f86509a, 15.0f), 0);
        m93861h(viewInflate);
        return textView;
    }

    /* renamed from: p */
    public DialogC23402c m93869p(String hint) {
        if (!C6782k.m24737l(hint)) {
            this.f86516h.setHint(hint);
        }
        this.f86516h.setVisibility(0);
        return this;
    }

    /* renamed from: r */
    public DialogC23402c m93871r(int textId) {
        m93862i().setText(textId);
        return this;
    }

    /* renamed from: s */
    public DialogC23402c m93872s(CharSequence text) {
        m93862i().setText(text);
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C6778g.m24682d().m24683a(this);
    }

    /* renamed from: t */
    public DialogC23402c m93873t(String text) {
        m93862i().setText(text);
        return this;
    }

    /* renamed from: u */
    public DialogC23402c m93874u(int textId) {
        m93863j().setText(textId);
        return this;
    }

    /* renamed from: v */
    public DialogC23402c m93875v(String text) {
        m93863j().setText(text);
        return this;
    }

    /* renamed from: w */
    public DialogC23402c m93876w(int maxLines) {
        m93862i().setMaxLines(maxLines);
        return this;
    }

    public DialogC23402c(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f86518j = true;
        this.f86509a = context;
        m93865l();
    }
}
