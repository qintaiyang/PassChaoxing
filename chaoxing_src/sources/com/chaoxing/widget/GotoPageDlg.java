package com.chaoxing.widget;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.bookreader.InterfaceC23517j;
import com.chaoxing.reader.document.PageInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GotoPageDlg {
    private EditText inputPageNo;
    private InterfaceC23517j mActionListener;
    private Activity mActivity;
    private C23512e mBookReaderInfo;
    TextWatcher mTextWatcher = new TextWatcher() { // from class: com.chaoxing.widget.GotoPageDlg.2
        private int editEnd;
        private int editStart;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) throws NumberFormatException {
            int i11;
            int i12;
            if (s11 != null) {
                this.editStart = GotoPageDlg.this.inputPageNo.getSelectionStart();
                this.editEnd = GotoPageDlg.this.inputPageNo.getSelectionEnd();
                String strTrim = s11.toString().trim();
                if (strTrim == null || strTrim.length() <= 0) {
                    return;
                }
                try {
                    int i13 = Integer.parseInt(strTrim);
                    if ((i13 > GotoPageDlg.this.mBookReaderInfo.f87422t || i13 <= 0) && (i11 = this.editStart) > 1 && (i12 = this.editEnd) >= i11) {
                        s11.delete(i11 - 1, i12);
                        int i14 = this.editStart;
                        GotoPageDlg.this.inputPageNo.setText(s11);
                        GotoPageDlg.this.inputPageNo.setSelection(i14);
                        C6518a.m23605j(GotoPageDlg.this.mActivity, C25727R.string.input_page_no_error).m23623s();
                    }
                } catch (NumberFormatException unused) {
                    C6518a.m23605j(GotoPageDlg.this.mActivity, C25727R.string.input_page_no_error).m23623s();
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    };

    public void showDialog() {
        final View viewInflate = LayoutInflater.from(this.mActivity).inflate(C25727R.layout.goto_page, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C25727R.id.page_tip)).setText(this.mActivity.getString(C25727R.string.page_no_range).replace("{1}", this.mBookReaderInfo.f87426x + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.mBookReaderInfo.f87422t));
        EditText editText = (EditText) viewInflate.findViewById(C25727R.id.page_no);
        this.inputPageNo = editText;
        editText.addTextChangedListener(this.mTextWatcher);
        String strValueOf = String.valueOf(this.mBookReaderInfo.f87428z.pageNo);
        this.inputPageNo.setText(strValueOf);
        this.inputPageNo.setSelection(strValueOf.length());
        AlertDialog alertDialog = new AlertDialog(this.mActivity) { // from class: com.chaoxing.widget.GotoPageDlg.1
            @Override // android.app.Dialog
            public void onBackPressed() {
                dismiss();
            }

            @Override // android.app.AlertDialog, android.app.Dialog
            public void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(viewInflate);
                getWindow().clearFlags(131072);
                Button button = (Button) findViewById(C25727R.id.btnOK);
                Button button2 = (Button) findViewById(C25727R.id.btnCancel);
                button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.GotoPageDlg.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) throws NumberFormatException {
                        NBSActionInstrumentation.onClickEventEnter(arg0);
                        Editable text = GotoPageDlg.this.inputPageNo.getText();
                        if (text == null) {
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        String strTrim = text.toString().trim();
                        if (strTrim != null && strTrim.length() > 0) {
                            int i11 = Integer.parseInt(strTrim);
                            if (i11 <= GotoPageDlg.this.mBookReaderInfo.f87422t && i11 >= GotoPageDlg.this.mBookReaderInfo.f87426x) {
                                GotoPageDlg.this.mActionListener.m94801a(new PageInfo(6, i11));
                            } else {
                                C6518a.m23606k(getContext(), getContext().getString(C25727R.string.input_page_no_error)).m23623s();
                            }
                            dismiss();
                            NBSActionInstrumentation.onClickEventExit();
                            return;
                        }
                        NBSActionInstrumentation.onClickEventExit();
                    }
                });
                button2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.widget.GotoPageDlg.1.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v11) {
                        NBSActionInstrumentation.onClickEventEnter(v11);
                        dismiss();
                        NBSActionInstrumentation.onClickEventExit();
                    }
                });
            }
        };
        alertDialog.show();
        C6778g.m24682d().m24683a(alertDialog);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GotoPageDlg(Activity mActivity) {
        this.mActivity = mActivity;
        InterfaceC23517j interfaceC23517j = (InterfaceC23517j) mActivity;
        this.mActionListener = interfaceC23517j;
        this.mBookReaderInfo = interfaceC23517j.m94802b();
    }
}
