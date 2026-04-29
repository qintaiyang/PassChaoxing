package com.chaoxing.mobile.fanya.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.aivoiceui.p209ui.view.BaseDialog;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditStudentScoreCustomerDialog extends BaseDialog {

    /* renamed from: b */
    public Context f45407b;

    /* renamed from: c */
    public TextView f45408c;

    /* renamed from: d */
    public TextView f45409d;

    /* renamed from: e */
    public EditText f45410e;

    /* renamed from: f */
    public Button f45411f;

    /* renamed from: g */
    public Button f45412g;

    /* renamed from: h */
    public Button f45413h;

    /* renamed from: i */
    public View f45414i;

    /* renamed from: j */
    public View f45415j;

    /* renamed from: k */
    public boolean f45416k;

    /* renamed from: l */
    public DialogInterface.OnClickListener f45417l;

    /* renamed from: m */
    public DialogInterface.OnClickListener f45418m;

    /* renamed from: n */
    public DialogInterface.OnClickListener f45419n;

    /* renamed from: o */
    public DialogInterface.OnClickListener f45420o;

    /* renamed from: p */
    public TextWatcher f45421p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog$a */
    public class C13238a implements TextWatcher {
        public C13238a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            EditStudentScoreCustomerDialog.this.f45409d.setText(strTrim.length() + "/100");
            if (!C26117w.m106865q(strTrim) && strTrim.length() > 100) {
                C6518a.m23606k(EditStudentScoreCustomerDialog.this.getContext(), "标题字数不能超过100字").m23623s();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog$b */
    public class RunnableC13239b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ View val$focusView;

        public RunnableC13239b(final Context val$context, final View val$focusView) {
            this.val$context = val$context;
            this.val$focusView = val$focusView;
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
    /* renamed from: com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog$c */
    public class ViewOnClickListenerC13240c implements View.OnClickListener {
        public ViewOnClickListenerC13240c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(EditStudentScoreCustomerDialog.this.f45412g)) {
                if (EditStudentScoreCustomerDialog.this.f45417l != null) {
                    String strTrim = EditStudentScoreCustomerDialog.this.f45410e.getText().toString().trim();
                    EditStudentScoreCustomerDialog.this.f45409d.setText(strTrim.length() + "/100");
                    if (strTrim.length() > 100) {
                        C6518a.m23606k(EditStudentScoreCustomerDialog.this.getContext(), "标题字数不能超过100字").m23623s();
                    } else {
                        EditStudentScoreCustomerDialog.this.f45417l.onClick(EditStudentScoreCustomerDialog.this, -1);
                        if (EditStudentScoreCustomerDialog.this.f45416k) {
                            EditStudentScoreCustomerDialog.this.dismiss();
                        }
                    }
                }
            } else if (v11.equals(EditStudentScoreCustomerDialog.this.f45411f)) {
                if (EditStudentScoreCustomerDialog.this.f45418m != null) {
                    EditStudentScoreCustomerDialog.this.f45418m.onClick(EditStudentScoreCustomerDialog.this, -2);
                }
                EditStudentScoreCustomerDialog.this.dismiss();
            } else if (v11.equals(EditStudentScoreCustomerDialog.this.f45413h)) {
                if (EditStudentScoreCustomerDialog.this.f45419n != null) {
                    EditStudentScoreCustomerDialog.this.f45419n.onClick(EditStudentScoreCustomerDialog.this, -3);
                }
                EditStudentScoreCustomerDialog.this.dismiss();
            } else if (v11.equals(EditStudentScoreCustomerDialog.this.f45408c) && EditStudentScoreCustomerDialog.this.f45420o != null) {
                EditStudentScoreCustomerDialog.this.f45420o.onClick(EditStudentScoreCustomerDialog.this, -3);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public EditStudentScoreCustomerDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f45416k = true;
        this.f45421p = new C13238a();
        this.f45407b = context;
        m50910u();
    }

    /* renamed from: D */
    public EditStudentScoreCustomerDialog m50914D(int textId, DialogInterface.OnClickListener positiveListener) {
        return m50915E(null, textId, positiveListener);
    }

    /* renamed from: F */
    public EditStudentScoreCustomerDialog m50916F(String text, DialogInterface.OnClickListener positiveListener) {
        return m50915E(text, 0, positiveListener);
    }

    /* renamed from: w */
    public EditStudentScoreCustomerDialog m50928w(int textId, DialogInterface.OnClickListener negativeListener) {
        return m50929x(null, textId, negativeListener);
    }

    /* renamed from: y */
    public EditStudentScoreCustomerDialog m50930y(String text, DialogInterface.OnClickListener negativeListener) {
        return m50929x(text, 0, negativeListener);
    }

    /* renamed from: H */
    public static void m50898H(Context context, View focusView) {
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC13239b(context, focusView), 200L);
    }

    /* renamed from: u */
    private void m50910u() {
        super.setContentView(C8207R.layout.layout_dialog_score_adjustment);
        this.f45411f = (Button) findViewById(C8207R.id.btnCancel);
        this.f45412g = (Button) findViewById(C8207R.id.btnOk);
        this.f45413h = (Button) findViewById(C8207R.id.btnNeutral);
        this.f45408c = (TextView) findViewById(C8207R.id.etScore);
        this.f45409d = (TextView) findViewById(C8207R.id.tvCounter);
        EditText editText = (EditText) findViewById(C8207R.id.etReason);
        this.f45410e = editText;
        editText.addTextChangedListener(this.f45421p);
        this.f45414i = findViewById(C8207R.id.vDividerLine);
        this.f45415j = findViewById(C8207R.id.vDividerLine1);
        ViewOnClickListenerC13240c viewOnClickListenerC13240c = new ViewOnClickListenerC13240c();
        this.f45411f.setOnClickListener(viewOnClickListenerC13240c);
        this.f45412g.setOnClickListener(viewOnClickListenerC13240c);
        this.f45413h.setOnClickListener(viewOnClickListenerC13240c);
        this.f45408c.setOnClickListener(viewOnClickListenerC13240c);
    }

    /* renamed from: A */
    public void m50911A(DialogInterface.OnClickListener onNeutralButtonClickListener) {
        this.f45419n = onNeutralButtonClickListener;
    }

    /* renamed from: B */
    public void m50912B(DialogInterface.OnClickListener onPositiveButtonClickListener) {
        this.f45417l = onPositiveButtonClickListener;
    }

    /* renamed from: C */
    public void m50913C(DialogInterface.OnClickListener onScoreClickListener) {
        this.f45420o = onScoreClickListener;
    }

    /* renamed from: E */
    public final EditStudentScoreCustomerDialog m50915E(String text, int textId, DialogInterface.OnClickListener positiveListener) {
        this.f45412g.setVisibility(0);
        if (this.f45411f.getVisibility() == 0 || this.f45413h.getVisibility() == 0) {
            this.f45415j.setVisibility(0);
        }
        if (text != null) {
            this.f45412g.setText(text);
        } else {
            this.f45412g.setText(textId);
        }
        this.f45417l = positiveListener;
        return this;
    }

    /* renamed from: G */
    public void m50917G(String score) {
        this.f45408c.setText(score);
    }

    /* renamed from: m */
    public Button m50919m() {
        return this.f45411f;
    }

    /* renamed from: n */
    public Button m50920n() {
        return this.f45412g;
    }

    /* renamed from: o */
    public Button m50921o() {
        return this.f45411f;
    }

    /* renamed from: p */
    public DialogInterface.OnClickListener m50922p() {
        return this.f45418m;
    }

    /* renamed from: q */
    public DialogInterface.OnClickListener m50923q() {
        return this.f45419n;
    }

    /* renamed from: r */
    public DialogInterface.OnClickListener m50924r() {
        return this.f45417l;
    }

    /* renamed from: s */
    public DialogInterface.OnClickListener m50925s() {
        return this.f45420o;
    }

    /* renamed from: t */
    public String m50926t() {
        return this.f45410e.getText().toString();
    }

    /* renamed from: v */
    public final EditStudentScoreCustomerDialog m50927v(String text, int textId, DialogInterface.OnClickListener neutralListener) {
        this.f45413h.setVisibility(0);
        if (this.f45412g.getVisibility() == 0) {
            this.f45415j.setVisibility(0);
        }
        if (this.f45411f.getVisibility() == 0) {
            this.f45414i.setVisibility(0);
        }
        if (text != null) {
            this.f45413h.setText(text);
        } else {
            this.f45413h.setText(textId);
        }
        this.f45419n = neutralListener;
        return this;
    }

    /* renamed from: x */
    public final EditStudentScoreCustomerDialog m50929x(String text, int textId, DialogInterface.OnClickListener negativeListener) {
        this.f45411f.setVisibility(0);
        if (this.f45412g.getVisibility() == 0 || this.f45413h.getVisibility() == 0) {
            this.f45414i.setVisibility(0);
        }
        if (text != null) {
            this.f45411f.setText(text);
        } else {
            this.f45411f.setText(textId);
        }
        this.f45418m = negativeListener;
        return this;
    }

    /* renamed from: z */
    public void m50931z(DialogInterface.OnClickListener onNegativeButtonClickListener) {
        this.f45418m = onNegativeButtonClickListener;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.view.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View currentFocus = getCurrentFocus();
        if (currentFocus instanceof EditText) {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.dismiss();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.view.BaseDialog, android.app.Dialog
    public void show() {
        super.show();
    }

    public EditStudentScoreCustomerDialog(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f45416k = true;
        this.f45421p = new C13238a();
        this.f45407b = context;
        m50910u();
    }

    /* renamed from: I */
    public void m50918I(boolean state) {
    }
}
