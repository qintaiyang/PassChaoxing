package com.chaoxing.lib_calculator;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KeyBoardView extends RelativeLayout {

    /* renamed from: a */
    public EditText f24707a;

    /* renamed from: b */
    public GridView f24708b;

    /* renamed from: c */
    public C7652e f24709c;

    /* renamed from: d */
    public String f24710d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.KeyBoardView$a */
    public class ViewOnClickListenerC7640a implements View.OnClickListener {
        public ViewOnClickListenerC7640a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            KeyBoardView.this.f24707a.setVisibility(0);
            KeyBoardView.this.f24708b.setVisibility(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.KeyBoardView$b */
    public class C7641b implements AdapterView.OnItemLongClickListener {
        public C7641b() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (((Integer) KeyBoardView.this.f24709c.getItem(i11)).intValue() != -5) {
                return true;
            }
            KeyBoardView.this.m28799n();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.KeyBoardView$c */
    public class C7642c implements AdapterView.OnItemClickListener {
        public C7642c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Editable text = KeyBoardView.this.f24707a.getText();
            int selectionStart = KeyBoardView.this.getSelectionStart();
            int iIntValue = ((Integer) KeyBoardView.this.f24709c.getItem(i11)).intValue();
            if (iIntValue != -5) {
                if (iIntValue != -3) {
                    if (iIntValue == 61) {
                        KeyBoardView.this.m28801p();
                    } else if (iIntValue == 999) {
                        KeyBoardView.this.m28799n();
                    } else if (iIntValue != 1000) {
                        if (iIntValue == 45 || iIntValue == 43 || iIntValue == 47 || iIntValue == 42) {
                            KeyBoardView.this.f24709c.m28864a(true);
                        }
                        String string = Character.toString((char) iIntValue);
                        KeyBoardView keyBoardView = KeyBoardView.this;
                        keyBoardView.f24710d = C7649b.m28822j(keyBoardView.getText());
                        if ((!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28828p(KeyBoardView.this.getText())) && !C7649b.m28833u(KeyBoardView.this.f24710d, string) && (!C7649b.m28826n(KeyBoardView.this.getText()) || !C7649b.m28830r(string))) {
                            if (C7649b.m28832t(string) && C7649b.m28825m(KeyBoardView.this.getText())) {
                                text.clear();
                                text.insert(KeyBoardView.this.getSelectionStart(), C7649b.m28814b());
                                KeyBoardView.this.m28802q(string);
                                text.insert(KeyBoardView.this.getSelectionStart(), string);
                            } else if (C7649b.m28835w(KeyBoardView.this.getText())) {
                                text.clear();
                                KeyBoardView.this.m28802q(string);
                                text.insert(KeyBoardView.this.getSelectionStart(), string);
                            } else if (!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28831s(KeyBoardView.this.f24710d)) {
                                KeyBoardView.this.m28802q(string);
                                text.insert(KeyBoardView.this.getSelectionStart(), string);
                            } else {
                                text.insert(KeyBoardView.this.getSelectionStart(), C7649b.m28814b());
                                text.insert(KeyBoardView.this.getSelectionStart(), string);
                            }
                        } else {
                            NBSActionInstrumentation.onItemClickExit();
                            return;
                        }
                    } else if (!((TextView) view.findViewById(C7647R.id.keyTv)).getText().equals(C7649b.f24733I)) {
                        KeyBoardView.this.m28801p();
                    } else if (C7654g.m28904b().m28905a() != null) {
                        C7654g.m28904b().m28905a().mo28811c(KeyBoardView.this.f24707a.getText().toString());
                    }
                } else {
                    KeyBoardView.this.f24707a.setVisibility(8);
                    KeyBoardView.this.f24708b.setVisibility(8);
                }
            } else if (text != null && text.length() > 0 && selectionStart > 0) {
                if (selectionStart == 1) {
                    text.delete(selectionStart - 1, selectionStart);
                    KeyBoardView.this.m28799n();
                } else {
                    text.delete(selectionStart - 1, selectionStart);
                    KeyBoardView.this.m28803r();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    public KeyBoardView(Context context) {
        this(context, null);
    }

    public KeyBoardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSelectionStart() {
        int selectionStart = this.f24707a.getSelectionStart();
        return selectionStart == 0 ? this.f24707a.getText().length() : selectionStart;
    }

    public String getText() {
        return this.f24707a.getText().toString();
    }

    /* renamed from: m */
    public final void m28798m() {
        this.f24708b.setOnItemLongClickListener(new C7641b());
        this.f24708b.setOnItemClickListener(new C7642c());
    }

    /* renamed from: n */
    public final void m28799n() {
        this.f24707a.getEditableText().clear();
        this.f24707a.getEditableText().insert(getSelectionStart(), Character.toString('0'));
    }

    /* renamed from: p */
    public final void m28801p() {
        if (TextUtils.isEmpty(this.f24707a.getText().toString())) {
            return;
        }
        try {
            try {
                this.f24707a.setText(C7649b.m28816d(this.f24707a.getText().toString()));
            } catch (Exception e11) {
                Toast.makeText(this.f24707a.getContext().getApplicationContext(), "输入表达式错误:" + e11.getLocalizedMessage(), 0).show();
                m28799n();
            }
        } finally {
            this.f24709c.m28864a(false);
        }
    }

    /* renamed from: q */
    public final void m28802q(String str) {
        if (C7649b.m28834v(this.f24710d, str)) {
            this.f24707a.getEditableText().delete(getSelectionStart() - 1, getSelectionStart());
        }
    }

    /* renamed from: r */
    public final void m28803r() {
        this.f24709c.m28864a(C7649b.m28823k(this.f24707a.getText().toString()));
    }

    public KeyBoardView(Context context, AttributeSet attributeSet, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context, attributeSet, i11);
        m28797l();
    }

    /* renamed from: l */
    public final void m28797l() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View.inflate(getContext(), C7647R.layout.lib_cal_view_keyboard1, this);
        EditText editText = (EditText) findViewById(C7647R.id.inputText);
        this.f24707a = editText;
        editText.setVisibility(0);
        ((Activity) getContext()).getWindow().setSoftInputMode(3);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.f24707a, Boolean.FALSE);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f24708b = (GridView) findViewById(C7647R.id.keyGridView);
        findViewById(C7647R.id.showKeyBoard).setOnClickListener(new ViewOnClickListenerC7640a());
        C7652e c7652e = new C7652e(getContext());
        this.f24709c = c7652e;
        this.f24708b.setAdapter((ListAdapter) c7652e);
        m28798m();
        m28799n();
    }

    /* renamed from: k */
    public void m28796k() {
    }

    /* renamed from: o */
    public void m28800o() {
    }
}
