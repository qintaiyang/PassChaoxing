package com.chaoxing.lib_calculator;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.lib_calculator_api.CommonParams;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p715kd.InterfaceC35302c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.lib_calculator.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7655h extends PopupWindow {

    /* renamed from: a */
    public Context f24795a;

    /* renamed from: b */
    public EditText f24796b;

    /* renamed from: c */
    public GridView f24797c;

    /* renamed from: d */
    public C7652e f24798d;

    /* renamed from: e */
    public String f24799e;

    /* renamed from: f */
    public InterfaceC35302c f24800f;

    /* renamed from: g */
    public CommonParams f24801g;

    /* renamed from: h */
    public View f24802h;

    /* renamed from: i */
    public int f24803i;

    /* renamed from: j */
    public int f24804j;

    /* renamed from: k */
    public LinearLayout f24805k;

    /* renamed from: l */
    public boolean f24806l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.h$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C7655h.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.h$b */
    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C7655h.this.f24800f != null) {
                C7655h.this.f24800f.mo92016c(C7655h.this.f24796b.getText().toString());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.h$c */
    public class c implements AdapterView.OnItemLongClickListener {
        public c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (((Integer) C7655h.this.f24798d.getItem(i11)).intValue() != -5) {
                return false;
            }
            C7655h.this.m28927u();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.h$d */
    public class d implements AdapterView.OnItemClickListener {
        public d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Editable text = C7655h.this.f24796b.getText();
            int iM28921o = C7655h.this.m28921o();
            int iIntValue = ((Integer) C7655h.this.f24798d.getItem(i11)).intValue();
            if (iIntValue != -5) {
                if (iIntValue != -3) {
                    if (iIntValue == 61) {
                        C7655h.this.m28929w();
                    } else if (iIntValue == 999) {
                        C7655h.this.m28927u();
                    } else if (iIntValue != 1000) {
                        if (iIntValue == 45 || iIntValue == 43 || iIntValue == 47 || iIntValue == 42) {
                            C7655h.this.f24798d.m28864a(true);
                        }
                        String string = Character.toString((char) iIntValue);
                        C7655h c7655h = C7655h.this;
                        c7655h.f24799e = C7649b.m28822j(c7655h.m28922p());
                        if ((!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28828p(C7655h.this.m28922p())) && !C7649b.m28833u(C7655h.this.f24799e, string) && (!C7649b.m28826n(C7655h.this.m28922p()) || !C7649b.m28830r(string))) {
                            if (C7649b.m28832t(string) && C7649b.m28825m(C7655h.this.m28922p())) {
                                text.clear();
                                text.insert(C7655h.this.m28921o(), C7649b.m28814b());
                                C7655h.this.m28930x(string);
                                text.insert(C7655h.this.m28921o(), string);
                            } else if (C7649b.m28835w(C7655h.this.m28922p())) {
                                text.clear();
                                C7655h.this.m28930x(string);
                                text.insert(C7655h.this.m28921o(), string);
                            } else if (!string.equalsIgnoreCase(C3734b.f7400h) || !C7649b.m28831s(C7655h.this.f24799e)) {
                                C7655h.this.m28930x(string);
                                text.insert(C7655h.this.m28921o(), string);
                            } else {
                                text.insert(C7655h.this.m28921o(), C7649b.m28814b());
                                text.insert(C7655h.this.m28921o(), string);
                            }
                            C7655h c7655h2 = C7655h.this;
                            c7655h2.m28926t(c7655h2.f24796b.getText().toString());
                        } else {
                            NBSActionInstrumentation.onItemClickExit();
                            return;
                        }
                    } else if (!((TextView) view.findViewById(C7647R.id.keyTv)).getText().equals(C7649b.f24733I)) {
                        C7655h.this.m28929w();
                    } else {
                        C7655h.this.dismiss();
                    }
                } else {
                    C7655h.this.f24796b.setVisibility(8);
                    C7655h.this.f24797c.setVisibility(8);
                }
            } else if (text != null && text.length() > 0 && iM28921o > 0) {
                if (iM28921o == 1) {
                    text.delete(iM28921o - 1, iM28921o);
                    C7655h.this.m28927u();
                } else {
                    text.delete(iM28921o - 1, iM28921o);
                    C7655h.this.m28931y();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.lib_calculator.h$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$text;

        public e(String str) {
            this.val$text = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM28920n = C7655h.this.m28920n();
            if (C7655h.this.f24800f != null) {
                C7655h.this.f24800f.mo92017e(this.val$text, iM28920n);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.lib_calculator.h$f */
    public static class f {

        /* renamed from: a */
        public Context f24811a;

        /* renamed from: b */
        public InterfaceC35302c f24812b;

        /* renamed from: c */
        public CommonParams f24813c;

        /* renamed from: d */
        public C7655h m28935d() {
            return new C7655h(this.f24811a, this);
        }

        /* renamed from: e */
        public f m28936e(InterfaceC35302c interfaceC35302c) {
            this.f24812b = interfaceC35302c;
            return this;
        }

        /* renamed from: f */
        public f m28937f(CommonParams commonParams) {
            this.f24813c = commonParams;
            return this;
        }

        public f(Context context) {
            this.f24811a = context;
        }
    }

    /* renamed from: n */
    public final int m28920n() {
        return this.f24797c.getHeight() + this.f24805k.getHeight();
    }

    /* renamed from: o */
    public final int m28921o() {
        int selectionStart = this.f24796b.getSelectionStart();
        return selectionStart == 0 ? this.f24796b.getText().length() : selectionStart;
    }

    /* renamed from: p */
    public String m28922p() {
        return this.f24796b.getText().toString();
    }

    /* renamed from: q */
    public final void m28923q() {
        setOnDismissListener(new b());
        this.f24797c.setOnItemLongClickListener(new c());
        this.f24797c.setOnItemClickListener(new d());
    }

    /* renamed from: r */
    public final void m28924r() {
        setAnimationStyle(C7647R.style.lib_cal_bottom_dialog_animation);
        setFocusable(false);
        setBackgroundDrawable(new BitmapDrawable());
        setOutsideTouchable(true);
        CommonParams commonParams = this.f24801g;
        if (commonParams == null || TextUtils.isEmpty(commonParams.getValue())) {
            m28927u();
        } else {
            m28928v();
        }
    }

    /* renamed from: s */
    public final void m28925s(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f24796b = (EditText) view.findViewById(C7647R.id.inputText);
        this.f24805k = (LinearLayout) view.findViewById(C7647R.id.inputLayout);
        TextView textView = (TextView) view.findViewById(C7647R.id.labelTv);
        CommonParams commonParams = this.f24801g;
        if (commonParams == null) {
            textView.setVisibility(8);
        } else if (!TextUtils.isEmpty(commonParams.getInputBoxLabel())) {
            textView.setVisibility(0);
            textView.setText(this.f24801g.getInputBoxLabel());
        }
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(this.f24796b, Boolean.FALSE);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        View viewFindViewById = view.findViewById(C7647R.id.spaceHolderView);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a());
        }
        this.f24797c = (GridView) view.findViewById(C7647R.id.keyGridView);
        C7652e c7652e = new C7652e(this.f24795a);
        this.f24798d = c7652e;
        this.f24797c.setAdapter((ListAdapter) c7652e);
    }

    /* renamed from: t */
    public final void m28926t(String str) {
        if (this.f24806l) {
            this.f24806l = false;
            new Handler(Looper.getMainLooper()).postDelayed(new e(str), 150L);
        } else if (this.f24800f != null) {
            this.f24800f.mo92017e(str, m28920n());
        }
    }

    /* renamed from: u */
    public final void m28927u() {
        this.f24796b.getEditableText().clear();
        this.f24796b.getEditableText().insert(m28921o(), Character.toString('0'));
        m28931y();
    }

    /* renamed from: v */
    public final void m28928v() {
        CommonParams commonParams = this.f24801g;
        if (commonParams != null && !TextUtils.isEmpty(commonParams.getValue())) {
            this.f24796b.getEditableText().clear();
            this.f24796b.getEditableText().insert(m28921o(), this.f24801g.getValue());
        }
        m28931y();
    }

    /* renamed from: w */
    public final void m28929w() {
        if (TextUtils.isEmpty(this.f24796b.getText().toString())) {
            return;
        }
        try {
            this.f24796b.setText(C7649b.m28816d(this.f24796b.getText().toString()));
            m28931y();
        } catch (Exception unused) {
            Toast.makeText(this.f24796b.getContext().getApplicationContext(), "输入表达式错误", 0).show();
        }
    }

    /* renamed from: x */
    public final void m28930x(String str) {
        if (C7649b.m28834v(this.f24799e, str)) {
            this.f24796b.getEditableText().delete(m28921o() - 1, m28921o());
        }
    }

    /* renamed from: y */
    public final void m28931y() {
        String string = this.f24796b.getText().toString();
        this.f24798d.m28864a(C7649b.m28823k(string));
        m28926t(string);
    }

    public C7655h(Context context, f fVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(context);
        this.f24803i = 1;
        this.f24806l = true;
        this.f24795a = fVar.f24811a;
        this.f24800f = fVar.f24812b;
        this.f24801g = fVar.f24813c;
        this.f24802h = ((LayoutInflater) this.f24795a.getSystemService("layout_inflater")).inflate(C7647R.layout.lib_cal_view_keyboard_popup_window, (ViewGroup) null);
        setWidth(-1);
        setHeight(-2);
        setContentView(this.f24802h);
        m28925s(this.f24802h);
        m28924r();
        m28923q();
    }
}
