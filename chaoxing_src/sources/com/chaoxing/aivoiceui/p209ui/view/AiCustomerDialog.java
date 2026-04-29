package com.chaoxing.aivoiceui.p209ui.view;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCustomerDialog extends BaseDialog {

    /* renamed from: b */
    public Context f18805b;

    /* renamed from: c */
    public TextView f18806c;

    /* renamed from: d */
    public Button f18807d;

    /* renamed from: e */
    public Button f18808e;

    /* renamed from: f */
    public Button f18809f;

    /* renamed from: g */
    public View f18810g;

    /* renamed from: h */
    public View f18811h;

    /* renamed from: i */
    public EditText f18812i;

    /* renamed from: j */
    public LinearLayout f18813j;

    /* renamed from: k */
    public boolean f18814k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f18815l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f18816m;

    /* renamed from: n */
    public DialogInterface.OnClickListener f18817n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiCustomerDialog$a */
    public class RunnableC6138a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ View val$focusView;

        public RunnableC6138a(Context context, View view) {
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
    public class ViewOnClickListenerC6139b implements View.OnClickListener {
        public ViewOnClickListenerC6139b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view.equals(AiCustomerDialog.this.f18808e)) {
                if (AiCustomerDialog.this.f18815l != null) {
                    AiCustomerDialog.this.f18815l.onClick(AiCustomerDialog.this, -1);
                }
                if (AiCustomerDialog.this.f18814k) {
                    AiCustomerDialog.this.dismiss();
                }
            } else if (view.equals(AiCustomerDialog.this.f18807d)) {
                if (AiCustomerDialog.this.f18816m != null) {
                    AiCustomerDialog.this.f18816m.onClick(AiCustomerDialog.this, -2);
                }
                AiCustomerDialog.this.dismiss();
            } else if (view.equals(AiCustomerDialog.this.f18809f)) {
                if (AiCustomerDialog.this.f18817n != null) {
                    AiCustomerDialog.this.f18817n.onClick(AiCustomerDialog.this, -3);
                }
                AiCustomerDialog.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AiCustomerDialog(Context context, boolean z11, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z11, onCancelListener);
        this.f18814k = true;
        this.f18805b = context;
        m22083s();
    }

    /* renamed from: G */
    public AiCustomerDialog m22065G(int i11, DialogInterface.OnClickListener onClickListener) {
        return m22066H(null, i11, onClickListener);
    }

    /* renamed from: I */
    public AiCustomerDialog m22067I(String str, DialogInterface.OnClickListener onClickListener) {
        return m22066H(str, 0, onClickListener);
    }

    /* renamed from: J */
    public AiCustomerDialog m22068J(int i11, DialogInterface.OnClickListener onClickListener) {
        return m22084t(null, i11, onClickListener);
    }

    /* renamed from: K */
    public AiCustomerDialog m22069K(String str, DialogInterface.OnClickListener onClickListener) {
        return m22084t(str, 0, onClickListener);
    }

    /* renamed from: L */
    public AiCustomerDialog m22070L(int i11, DialogInterface.OnClickListener onClickListener) {
        return m22071M(null, i11, onClickListener);
    }

    /* renamed from: N */
    public AiCustomerDialog m22072N(String str, DialogInterface.OnClickListener onClickListener) {
        return m22071M(str, 0, onClickListener);
    }

    /* renamed from: O */
    public static void m22051O(Context context, View view) {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC6138a(context, view), 200L);
    }

    /* renamed from: H */
    public final AiCustomerDialog m22066H(String str, int i11, DialogInterface.OnClickListener onClickListener) {
        this.f18807d.setVisibility(0);
        if (this.f18808e.getVisibility() == 0 || this.f18809f.getVisibility() == 0) {
            this.f18810g.setVisibility(0);
        }
        if (str != null) {
            this.f18807d.setText(str);
        } else {
            this.f18807d.setText(i11);
        }
        this.f18816m = onClickListener;
        return this;
    }

    /* renamed from: M */
    public final AiCustomerDialog m22071M(String str, int i11, DialogInterface.OnClickListener onClickListener) {
        this.f18808e.setVisibility(0);
        if (this.f18807d.getVisibility() == 0 || this.f18809f.getVisibility() == 0) {
            this.f18811h.setVisibility(0);
        }
        if (str != null) {
            this.f18808e.setText(str);
        } else {
            this.f18808e.setText(i11);
        }
        this.f18815l = onClickListener;
        return this;
    }

    /* renamed from: i */
    public void m22073i(View view) {
        this.f18813j.addView(view);
    }

    /* renamed from: m */
    public Button m22077m() {
        return this.f18807d;
    }

    /* renamed from: n */
    public Button m22078n() {
        return this.f18808e;
    }

    /* renamed from: o */
    public String m22079o() {
        return this.f18812i.getText().toString();
    }

    /* renamed from: p */
    public EditText m22080p() {
        return this.f18812i;
    }

    /* renamed from: q */
    public Button m22081q() {
        return this.f18807d;
    }

    /* renamed from: r */
    public LinearLayout m22082r() {
        return this.f18813j;
    }

    /* renamed from: s */
    public final void m22083s() {
        super.setContentView(C5947R.layout.cxai_customer_dialog);
        this.f18806c = (TextView) findViewById(C5947R.id.tvTitle);
        this.f18807d = (Button) findViewById(C5947R.id.btnCancel);
        this.f18808e = (Button) findViewById(C5947R.id.btnOk);
        this.f18809f = (Button) findViewById(C5947R.id.btnNeutral);
        this.f18810g = findViewById(C5947R.id.vDividerLine);
        this.f18811h = findViewById(C5947R.id.vDividerLine1);
        this.f18813j = (LinearLayout) findViewById(C5947R.id.vContent);
        this.f18812i = (EditText) findViewById(C5947R.id.etContent);
        ViewOnClickListenerC6139b viewOnClickListenerC6139b = new ViewOnClickListenerC6139b();
        this.f18807d.setOnClickListener(viewOnClickListenerC6139b);
        this.f18808e.setOnClickListener(viewOnClickListenerC6139b);
        this.f18809f.setOnClickListener(viewOnClickListenerC6139b);
    }

    /* renamed from: t */
    public final AiCustomerDialog m22084t(String str, int i11, DialogInterface.OnClickListener onClickListener) {
        this.f18809f.setVisibility(0);
        if (this.f18808e.getVisibility() == 0) {
            this.f18811h.setVisibility(0);
        }
        if (this.f18807d.getVisibility() == 0) {
            this.f18810g.setVisibility(0);
        }
        if (str != null) {
            this.f18809f.setText(str);
        } else {
            this.f18809f.setText(i11);
        }
        this.f18817n = onClickListener;
        return this;
    }

    /* renamed from: u */
    public AiCustomerDialog m22085u(int i11) {
        this.f18806c.setText(i11);
        this.f18806c.setVisibility(0);
        return this;
    }

    /* renamed from: v */
    public AiCustomerDialog m22086v(String str) {
        this.f18806c.setText(str);
        this.f18806c.setVisibility(0);
        return this;
    }

    /* renamed from: w */
    public AiCustomerDialog m22087w(String str) {
        this.f18812i.setText(str);
        this.f18812i.setSelection(str.length());
        this.f18812i.setVisibility(0);
        this.f18813j.setVisibility(8);
        return this;
    }

    /* renamed from: y */
    public void m22089y(boolean z11) {
        this.f18814k = z11;
    }

    /* renamed from: A */
    public AiCustomerDialog m22059A(CharSequence charSequence) {
        m22074j().setText(charSequence);
        return this;
    }

    /* renamed from: B */
    public AiCustomerDialog m22060B(CharSequence charSequence, int i11, int i12) {
        m22075k(i11, i12).setText(charSequence);
        return this;
    }

    /* renamed from: C */
    public AiCustomerDialog m22061C(String str) {
        m22074j().setText(str);
        return this;
    }

    /* renamed from: D */
    public AiCustomerDialog m22062D(int i11) {
        m22076l().setText(i11);
        return this;
    }

    /* renamed from: E */
    public AiCustomerDialog m22063E(String str) {
        m22076l().setText(str);
        return this;
    }

    /* renamed from: F */
    public AiCustomerDialog m22064F(int i11) {
        m22074j().setMaxLines(i11);
        return this;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.view.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    /* renamed from: j */
    public final TextView m22074j() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5947R.layout.cxai_customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C5947R.id.tvMessage);
        m22073i(viewInflate);
        return textView;
    }

    /* renamed from: k */
    public final TextView m22075k(int i11, int i12) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5947R.layout.cxai_customer_dialog_message_introduce, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C5947R.id.tvMessage);
        textView.setTextColor(i12);
        textView.setTextSize(i11);
        m22073i(viewInflate);
        return textView;
    }

    /* renamed from: l */
    public final TextView m22076l() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5947R.layout.cxai_customer_dialog_message, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C5947R.id.tvMessage);
        textView.setGravity(3);
        textView.setPadding((int) C5659d.m18810a(this.f18805b, 15.0f), 0, (int) C5659d.m18810a(this.f18805b, 15.0f), 0);
        m22073i(viewInflate);
        return textView;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.view.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
    }

    /* renamed from: x */
    public AiCustomerDialog m22088x(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f18812i.setHint(str);
        }
        this.f18812i.setVisibility(0);
        return this;
    }

    /* renamed from: z */
    public AiCustomerDialog m22090z(int i11) {
        m22074j().setText(i11);
        return this;
    }

    public AiCustomerDialog(Context context) {
        super(context, C5947R.style.cxai_customer_dialog);
        this.f18814k = true;
        this.f18805b = context;
        m22083s();
    }
}
