package com.chaoxing.aivoiceui.p176ui.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCustomerDialog extends BaseDialog {

    /* renamed from: b */
    public Context f17078b;

    /* renamed from: c */
    public TextView f17079c;

    /* renamed from: d */
    public Button f17080d;

    /* renamed from: e */
    public Button f17081e;

    /* renamed from: f */
    public Button f17082f;

    /* renamed from: g */
    public View f17083g;

    /* renamed from: h */
    public View f17084h;

    /* renamed from: i */
    public EditText f17085i;

    /* renamed from: j */
    public LinearLayout f17086j;

    /* renamed from: k */
    public boolean f17087k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f17088l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f17089m;

    /* renamed from: n */
    public DialogInterface.OnClickListener f17090n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiCustomerDialog$a */
    public class RunnableC5612a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ View val$focusView;

        public RunnableC5612a(Context context, View view) {
            this.val$context = context;
            this.val$focusView = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Context context = this.val$context;
            if (context != null && this.val$focusView != null) {
                ((InputMethodManager) context.getApplicationContext().getSystemService("input_method")).showSoftInput(this.val$focusView, 2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiCustomerDialog$b */
    public class ViewOnClickListenerC5613b implements View.OnClickListener {
        public ViewOnClickListenerC5613b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.equals(AiCustomerDialog.this.f17081e)) {
                if (AiCustomerDialog.this.f17088l != null) {
                    AiCustomerDialog.this.f17088l.onClick(AiCustomerDialog.this, -1);
                }
                if (AiCustomerDialog.this.f17087k) {
                    AiCustomerDialog.this.dismiss();
                }
            } else if (view.equals(AiCustomerDialog.this.f17080d)) {
                if (AiCustomerDialog.this.f17089m != null) {
                    AiCustomerDialog.this.f17089m.onClick(AiCustomerDialog.this, -2);
                }
                AiCustomerDialog.this.dismiss();
            } else if (view.equals(AiCustomerDialog.this.f17082f)) {
                if (AiCustomerDialog.this.f17090n != null) {
                    AiCustomerDialog.this.f17090n.onClick(AiCustomerDialog.this, -3);
                }
                AiCustomerDialog.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AiCustomerDialog(Context context, boolean z9, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z9, onCancelListener);
        this.f17087k = true;
        this.f17078b = context;
        m18844s();
    }

    /* renamed from: G */
    public AiCustomerDialog m18826G(int i9, DialogInterface.OnClickListener onClickListener) {
        return m18827H(null, i9, onClickListener);
    }

    /* renamed from: I */
    public AiCustomerDialog m18828I(String str, DialogInterface.OnClickListener onClickListener) {
        return m18827H(str, 0, onClickListener);
    }

    /* renamed from: J */
    public AiCustomerDialog m18829J(int i9, DialogInterface.OnClickListener onClickListener) {
        return m18845t(null, i9, onClickListener);
    }

    /* renamed from: K */
    public AiCustomerDialog m18830K(String str, DialogInterface.OnClickListener onClickListener) {
        return m18845t(str, 0, onClickListener);
    }

    /* renamed from: L */
    public AiCustomerDialog m18831L(int i9, DialogInterface.OnClickListener onClickListener) {
        return m18832M(null, i9, onClickListener);
    }

    /* renamed from: N */
    public AiCustomerDialog m18833N(String str, DialogInterface.OnClickListener onClickListener) {
        return m18832M(str, 0, onClickListener);
    }

    /* renamed from: O */
    public static void m18812O(Context context, View view) {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC5612a(context, view), 200L);
    }

    /* renamed from: H */
    public final AiCustomerDialog m18827H(String str, int i9, DialogInterface.OnClickListener onClickListener) {
        this.f17080d.setVisibility(0);
        if (this.f17081e.getVisibility() == 0 || this.f17082f.getVisibility() == 0) {
            this.f17083g.setVisibility(0);
        }
        if (str != null) {
            this.f17080d.setText(str);
        } else {
            this.f17080d.setText(i9);
        }
        this.f17089m = onClickListener;
        return this;
    }

    /* renamed from: M */
    public final AiCustomerDialog m18832M(String str, int i9, DialogInterface.OnClickListener onClickListener) {
        this.f17081e.setVisibility(0);
        if (this.f17080d.getVisibility() == 0 || this.f17082f.getVisibility() == 0) {
            this.f17084h.setVisibility(0);
        }
        if (str != null) {
            this.f17081e.setText(str);
        } else {
            this.f17081e.setText(i9);
        }
        this.f17088l = onClickListener;
        return this;
    }

    /* renamed from: i */
    public void m18834i(View view) {
        this.f17086j.addView(view);
    }

    /* renamed from: m */
    public Button m18838m() {
        return this.f17080d;
    }

    /* renamed from: n */
    public Button m18839n() {
        return this.f17081e;
    }

    /* renamed from: o */
    public String m18840o() {
        return this.f17085i.getText().toString();
    }

    /* renamed from: p */
    public EditText m18841p() {
        return this.f17085i;
    }

    /* renamed from: q */
    public Button m18842q() {
        return this.f17080d;
    }

    /* renamed from: r */
    public LinearLayout m18843r() {
        return this.f17086j;
    }

    /* renamed from: s */
    public final void m18844s() {
        super.setContentView(C5421R.layout.cxai_customer_dialog);
        this.f17079c = (TextView) findViewById(C5421R.id.tvTitle);
        this.f17080d = (Button) findViewById(C5421R.id.btnCancel);
        this.f17081e = (Button) findViewById(C5421R.id.btnOk);
        this.f17082f = (Button) findViewById(C5421R.id.btnNeutral);
        this.f17083g = findViewById(C5421R.id.vDividerLine);
        this.f17084h = findViewById(C5421R.id.vDividerLine1);
        this.f17086j = (LinearLayout) findViewById(C5421R.id.vContent);
        this.f17085i = (EditText) findViewById(C5421R.id.etContent);
        ViewOnClickListenerC5613b viewOnClickListenerC5613b = new ViewOnClickListenerC5613b();
        this.f17080d.setOnClickListener(viewOnClickListenerC5613b);
        this.f17081e.setOnClickListener(viewOnClickListenerC5613b);
        this.f17082f.setOnClickListener(viewOnClickListenerC5613b);
    }

    /* renamed from: t */
    public final AiCustomerDialog m18845t(String str, int i9, DialogInterface.OnClickListener onClickListener) {
        this.f17082f.setVisibility(0);
        if (this.f17081e.getVisibility() == 0) {
            this.f17084h.setVisibility(0);
        }
        if (this.f17080d.getVisibility() == 0) {
            this.f17083g.setVisibility(0);
        }
        if (str != null) {
            this.f17082f.setText(str);
        } else {
            this.f17082f.setText(i9);
        }
        this.f17090n = onClickListener;
        return this;
    }

    /* renamed from: u */
    public AiCustomerDialog m18846u(int i9) {
        this.f17079c.setText(i9);
        this.f17079c.setVisibility(0);
        return this;
    }

    /* renamed from: v */
    public AiCustomerDialog m18847v(String str) {
        this.f17079c.setText(str);
        this.f17079c.setVisibility(0);
        return this;
    }

    /* renamed from: w */
    public AiCustomerDialog m18848w(String str) {
        this.f17085i.setText(str);
        this.f17085i.setSelection(str.length());
        this.f17085i.setVisibility(0);
        this.f17086j.setVisibility(8);
        return this;
    }

    /* renamed from: y */
    public void m18850y(boolean z9) {
        this.f17087k = z9;
    }

    /* renamed from: A */
    public AiCustomerDialog m18820A(CharSequence charSequence) {
        m18835j().setText(charSequence);
        return this;
    }

    /* renamed from: B */
    public AiCustomerDialog m18821B(CharSequence charSequence, int i9, int i10) {
        m18836k(i9, i10).setText(charSequence);
        return this;
    }

    /* renamed from: C */
    public AiCustomerDialog m18822C(String str) {
        m18835j().setText(str);
        return this;
    }

    /* renamed from: D */
    public AiCustomerDialog m18823D(int i9) {
        m18837l().setText(i9);
        return this;
    }

    /* renamed from: E */
    public AiCustomerDialog m18824E(String str) {
        m18837l().setText(str);
        return this;
    }

    /* renamed from: F */
    public AiCustomerDialog m18825F(int i9) {
        m18835j().setMaxLines(i9);
        return this;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.view.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    /* renamed from: j */
    public final TextView m18835j() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5421R.layout.cxai_customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C5421R.id.tvMessage);
        m18834i(viewInflate);
        return textView;
    }

    /* renamed from: k */
    public final TextView m18836k(int i9, int i10) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5421R.layout.cxai_customer_dialog_message_introduce, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C5421R.id.tvMessage);
        textView.setTextColor(i10);
        textView.setTextSize(i9);
        m18834i(viewInflate);
        return textView;
    }

    /* renamed from: l */
    public final TextView m18837l() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5421R.layout.cxai_customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C5421R.id.tvMessage);
        textView.setGravity(3);
        textView.setPadding((int) C5133d.m15540a(this.f17078b, 15.0f), 0, (int) C5133d.m15540a(this.f17078b, 15.0f), 0);
        m18834i(viewInflate);
        return textView;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.view.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
    }

    /* renamed from: x */
    public AiCustomerDialog m18849x(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f17085i.setHint(str);
        }
        this.f17085i.setVisibility(0);
        return this;
    }

    /* renamed from: z */
    public AiCustomerDialog m18851z(int i9) {
        m18835j().setText(i9);
        return this;
    }

    public AiCustomerDialog(Context context) {
        super(context, C5421R.style.cxai_customer_dialog);
        this.f17087k = true;
        this.f17078b = context;
        m18844s();
    }
}
