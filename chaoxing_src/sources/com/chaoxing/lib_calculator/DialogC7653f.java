package com.chaoxing.lib_calculator;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.lib_calculator_api.CommonParams;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p715kd.InterfaceC35302c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC7653f extends Dialog {

    /* renamed from: a */
    public Context f24777a;

    /* renamed from: b */
    public EditText f24778b;

    /* renamed from: c */
    public GridView f24779c;

    /* renamed from: d */
    public C7652e f24780d;

    /* renamed from: e */
    public String f24781e;

    /* renamed from: f */
    public InterfaceC35302c f24782f;

    /* renamed from: g */
    public CommonParams f24783g;

    /* renamed from: h */
    public LinearLayout f24784h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.f$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogC7653f.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.f$b */
    public class b implements DialogInterface.OnShowListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (DialogC7653f.this.f24783g == null || TextUtils.isEmpty(DialogC7653f.this.f24783g.getValue())) {
                DialogC7653f.this.m28893v();
            } else {
                DialogC7653f.this.m28894w();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.f$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogC7653f.this.f24782f != null) {
                DialogC7653f.this.f24782f.mo92016c(DialogC7653f.this.f24778b.getText().toString());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.f$d */
    public class d implements AdapterView.OnItemLongClickListener {
        public d() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (((Integer) DialogC7653f.this.f24780d.getItem(i11)).intValue() != -5) {
                return false;
            }
            DialogC7653f.this.m28893v();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.f$e */
    public class e implements AdapterView.OnItemClickListener {
        public e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Editable text = DialogC7653f.this.f24778b.getText();
            int iM28887p = DialogC7653f.this.m28887p();
            int iIntValue = ((Integer) DialogC7653f.this.f24780d.getItem(i11)).intValue();
            if (iIntValue != -5) {
                if (iIntValue != -3) {
                    if (iIntValue == 61) {
                        DialogC7653f.this.m28896y();
                    } else if (iIntValue == 999) {
                        DialogC7653f.this.m28893v();
                    } else if (iIntValue != 1000) {
                        if (iIntValue == 45 || iIntValue == 43 || iIntValue == 47 || iIntValue == 42) {
                            DialogC7653f.this.f24780d.m28864a(true);
                        }
                        String string = Character.toString((char) iIntValue);
                        DialogC7653f dialogC7653f = DialogC7653f.this;
                        dialogC7653f.f24781e = C7649b.m28822j(dialogC7653f.m28888q());
                        if ((!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28828p(DialogC7653f.this.m28888q())) && !C7649b.m28833u(DialogC7653f.this.f24781e, string) && (!C7649b.m28826n(DialogC7653f.this.m28888q()) || !C7649b.m28830r(string))) {
                            if (C7649b.m28832t(string) && C7649b.m28825m(DialogC7653f.this.m28888q())) {
                                text.clear();
                                text.insert(DialogC7653f.this.m28887p(), C7649b.m28814b());
                                DialogC7653f.this.m28897z(string);
                                text.insert(DialogC7653f.this.m28887p(), string);
                            } else if (C7649b.m28835w(DialogC7653f.this.m28888q())) {
                                text.clear();
                                DialogC7653f.this.m28897z(string);
                                text.insert(DialogC7653f.this.m28887p(), string);
                            } else if (!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28831s(DialogC7653f.this.f24781e)) {
                                DialogC7653f.this.m28897z(string);
                                text.insert(DialogC7653f.this.m28887p(), string);
                            } else {
                                text.insert(DialogC7653f.this.m28887p(), C7649b.m28814b());
                                text.insert(DialogC7653f.this.m28887p(), string);
                            }
                            DialogC7653f dialogC7653f2 = DialogC7653f.this;
                            dialogC7653f2.m28892u(dialogC7653f2.f24778b.getText().toString());
                        } else {
                            NBSActionInstrumentation.onItemClickExit();
                            return;
                        }
                    } else if (!((TextView) view.findViewById(C7647R.id.keyTv)).getText().equals(C7649b.f24733I)) {
                        DialogC7653f.this.m28896y();
                    } else {
                        DialogC7653f.this.dismiss();
                    }
                } else {
                    DialogC7653f.this.f24778b.setVisibility(8);
                    DialogC7653f.this.f24779c.setVisibility(8);
                }
            } else if (text != null && text.length() > 0 && iM28887p > 0) {
                if (iM28887p == 1) {
                    text.delete(iM28887p - 1, iM28887p);
                    DialogC7653f.this.m28893v();
                } else {
                    text.delete(iM28887p - 1, iM28887p);
                    DialogC7653f.this.m28885A();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.f$f */
    public static class f {

        /* renamed from: a */
        public Context f24790a;

        /* renamed from: b */
        public InterfaceC35302c f24791b;

        /* renamed from: c */
        public CommonParams f24792c;

        /* renamed from: d */
        public DialogC7653f m28901d() {
            return new DialogC7653f(this.f24790a, this, null);
        }

        /* renamed from: e */
        public f m28902e(InterfaceC35302c interfaceC35302c) {
            this.f24791b = interfaceC35302c;
            return this;
        }

        /* renamed from: f */
        public f m28903f(CommonParams commonParams) {
            this.f24792c = commonParams;
            return this;
        }

        public f(Context context) {
            this.f24790a = context;
        }
    }

    public /* synthetic */ DialogC7653f(Context context, f fVar, a aVar) {
        this(context, fVar);
    }

    public DialogC7653f(@NonNull Context context, f fVar) {
        super(context, C7647R.style.lib_cal_translucent_dialog_style);
        this.f24777a = fVar.f24790a;
        this.f24782f = fVar.f24791b;
        this.f24783g = fVar.f24792c;
    }

    /* renamed from: A */
    public final void m28885A() {
        String string = this.f24778b.getText().toString();
        this.f24780d.m28864a(C7649b.m28823k(string));
        m28892u(string);
    }

    /* renamed from: o */
    public final int m28886o() {
        return this.f24779c.getHeight() + this.f24784h.getHeight();
    }

    /* renamed from: p */
    public final int m28887p() {
        int selectionStart = this.f24778b.getSelectionStart();
        return selectionStart == 0 ? this.f24778b.getText().length() : selectionStart;
    }

    /* renamed from: q */
    public String m28888q() {
        return this.f24778b.getText().toString();
    }

    /* renamed from: s */
    public final void m28890s() {
        setOnShowListener(new b());
        setOnDismissListener(new c());
        this.f24779c.setOnItemLongClickListener(new d());
        this.f24779c.setOnItemClickListener(new e());
    }

    /* renamed from: t */
    public final void m28891t() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f24778b = (EditText) findViewById(C7647R.id.inputText);
        m28895x(true);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.f24778b, Boolean.FALSE);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        TextView textView = (TextView) findViewById(C7647R.id.labelTv);
        this.f24784h = (LinearLayout) findViewById(C7647R.id.inputLayout);
        View viewFindViewById = findViewById(C7647R.id.spaceHolderView);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a());
        }
        CommonParams commonParams = this.f24783g;
        if (commonParams == null) {
            textView.setVisibility(8);
        } else if (!TextUtils.isEmpty(commonParams.getInputBoxLabel())) {
            textView.setVisibility(0);
            textView.setText(this.f24783g.getInputBoxLabel());
        }
        this.f24779c = (GridView) findViewById(C7647R.id.keyGridView);
        C7652e c7652e = new C7652e(this.f24777a);
        this.f24780d = c7652e;
        this.f24779c.setAdapter((ListAdapter) c7652e);
    }

    /* renamed from: u */
    public final void m28892u(String str) {
        InterfaceC35302c interfaceC35302c = this.f24782f;
        if (interfaceC35302c != null) {
            interfaceC35302c.mo92017e(str, m28886o());
        }
    }

    /* renamed from: v */
    public final void m28893v() {
        this.f24778b.getEditableText().clear();
        this.f24778b.getEditableText().insert(m28887p(), Character.toString('0'));
        m28885A();
    }

    /* renamed from: w */
    public final void m28894w() {
        CommonParams commonParams = this.f24783g;
        if (commonParams != null && !TextUtils.isEmpty(commonParams.getValue())) {
            this.f24778b.getEditableText().clear();
            this.f24778b.getEditableText().insert(m28887p(), this.f24783g.getValue());
        }
        m28885A();
    }

    /* renamed from: y */
    public final void m28896y() {
        if (TextUtils.isEmpty(this.f24778b.getText().toString())) {
            return;
        }
        try {
            this.f24778b.setText(C7649b.m28816d(this.f24778b.getText().toString()));
            m28885A();
        } catch (Exception unused) {
            Toast.makeText(this.f24778b.getContext().getApplicationContext(), "输入表达式错误", 0).show();
        }
    }

    /* renamed from: z */
    public final void m28897z(String str) {
        if (C7649b.m28834v(this.f24781e, str)) {
            this.f24778b.getEditableText().delete(m28887p() - 1, m28887p());
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        setContentView(C7647R.layout.lib_cal_view_keyboard1);
        m28891t();
        m28890s();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        m28895x(false);
    }

    /* renamed from: r */
    public final void m28889r(Window window, boolean z11) {
        View decorView = window.getDecorView();
        if (z11) {
            if (Build.VERSION.SDK_INT >= 23) {
                decorView.setSystemUiVisibility(6146);
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags |= 1024;
            window.setAttributes(attributes);
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            decorView.setSystemUiVisibility(6146);
            return;
        }
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.flags |= 1024;
        window.setAttributes(attributes2);
    }

    /* renamed from: x */
    public final void m28895x(boolean z11) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            m28889r(window, z11);
        }
    }
}
