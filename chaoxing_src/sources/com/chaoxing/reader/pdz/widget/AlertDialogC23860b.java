package com.chaoxing.reader.pdz.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.reader.C23502R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.reader.pdz.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AlertDialogC23860b extends AlertDialog implements TextWatcher, View.OnClickListener {

    /* renamed from: a */
    public Context f89470a;

    /* renamed from: b */
    public EditText f89471b;

    /* renamed from: c */
    public TextView f89472c;

    /* renamed from: d */
    public Button f89473d;

    /* renamed from: e */
    public Button f89474e;

    /* renamed from: f */
    public C39599g f89475f;

    /* renamed from: g */
    public a f89476g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.b$a */
    public interface a {
        /* renamed from: a */
        void mo96427a(int page);
    }

    /* renamed from: a */
    public final void m96758a() throws NumberFormatException {
        if (this.f89476g == null) {
            return;
        }
        m96759b(this.f89471b);
        String strTrim = this.f89471b.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        try {
            int i11 = Integer.parseInt(strTrim);
            if (i11 > this.f89475f.m160733o() || i11 < this.f89475f.m160737s()) {
                C6518a.m23606k(this.f89470a, "页码输入错误，请重新输入").m23623s();
            } else {
                this.f89476g.mo96427a(i11);
            }
        } catch (NumberFormatException unused) {
            C6518a.m23606k(this.f89470a, "页码输入错误，请重新输入").m23623s();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) throws NumberFormatException {
        if (s11 != null) {
            int selectionStart = this.f89471b.getSelectionStart();
            int selectionEnd = this.f89471b.getSelectionEnd();
            String strTrim = s11.toString().trim();
            if (strTrim.length() > 0) {
                try {
                    int i11 = Integer.parseInt(strTrim);
                    if ((i11 > this.f89475f.m160733o() || i11 <= 0) && selectionStart > 1 && selectionEnd >= selectionStart) {
                        int i12 = selectionStart - 1;
                        s11.delete(i12, selectionEnd);
                        this.f89471b.setText(s11);
                        this.f89471b.setSelection(i12);
                        C6518a.m23606k(this.f89470a, "页码输入错误，请重新输入").m23623s();
                    }
                } catch (NumberFormatException unused) {
                    C6518a.m23606k(this.f89470a, "页码输入错误，请重新输入").m23623s();
                }
            }
        }
    }

    /* renamed from: b */
    public final void m96759b(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f89470a.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: c */
    public final void m96760c() {
        this.f89473d.setOnClickListener(this);
        this.f89474e.setOnClickListener(this);
        this.f89471b.addTextChangedListener(this);
    }

    /* renamed from: e */
    public void m96762e(a onDialogGotoPageListener) {
        this.f89476g = onDialogGotoPageListener;
    }

    public AlertDialogC23860b(Context context) {
        super(context);
        this.f89470a = context;
    }

    /* renamed from: d */
    public final void m96761d() {
        getWindow().clearFlags(131072);
        this.f89472c = (TextView) findViewById(C23502R.id.tv_page_tip);
        this.f89471b = (EditText) findViewById(C23502R.id.et_page_no);
        this.f89473d = (Button) findViewById(C23502R.id.btnOK);
        this.f89474e = (Button) findViewById(C23502R.id.btnCancel);
    }

    /* renamed from: f */
    public void m96763f(C39599g bookStorage) {
        super.show();
        this.f89475f = bookStorage;
        this.f89472c.setText(String.format("%d-%d", Integer.valueOf(bookStorage.m160737s()), Integer.valueOf(this.f89475f.m160733o())));
        String strValueOf = String.valueOf(bookStorage.m160726h().m160673f());
        this.f89471b.setText(strValueOf);
        this.f89471b.setSelection(strValueOf.length());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws NumberFormatException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C23502R.id.btnOK) {
            m96758a();
            dismiss();
        } else if (id2 == C23502R.id.btnCancel) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C23502R.layout.lib_reader_pdz_dialog_book_goto_page);
        m96761d();
        m96760c();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
