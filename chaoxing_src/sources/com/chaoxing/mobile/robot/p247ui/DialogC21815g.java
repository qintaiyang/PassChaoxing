package com.chaoxing.mobile.robot.p247ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.robot.ui.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC21815g extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f80398a;

    /* renamed from: b */
    public EditText f80399b;

    /* renamed from: c */
    public TextView f80400c;

    /* renamed from: d */
    public InterfaceC21812d f80401d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.g$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            DialogC21815g.this.f80400c.setText(s11.length() > 0 ? DialogC21815g.this.getContext().getResources().getString(C8207R.string.send) : DialogC21815g.this.getContext().getResources().getString(C8207R.string.cancel));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.ui.g$b */
    public class b implements TextView.OnEditorActionListener {
        public b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (DialogC21815g.this.f80401d == null) {
                return true;
            }
            DialogC21815g.this.f80401d.mo86158b();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.ui.g$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) DialogC21815g.this.getContext().getApplicationContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.toggleSoftInput(0, 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public DialogC21815g(@NonNull Context context) {
        super(context);
    }

    /* renamed from: h */
    public final void m86250h() {
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.flags = 32;
            attributes.width = -1;
            attributes.height = -2;
            attributes.softInputMode = 32;
            window.setAttributes(attributes);
        }
        this.f80398a = (ImageView) findViewById(C8207R.id.c_speech);
        EditText editText = (EditText) findViewById(C8207R.id.c_chat);
        this.f80399b = editText;
        editText.addTextChangedListener(new a());
        this.f80399b.setOnEditorActionListener(new b());
        this.f80400c = (TextView) findViewById(C8207R.id.c_action);
        this.f80398a.setOnClickListener(this);
        this.f80400c.setOnClickListener(this);
    }

    public DialogC21815g(@NonNull Context context, int themeResId) {
        super(context, themeResId);
    }

    /* renamed from: c */
    public void m86245c() {
        this.f80399b.setText("");
    }

    /* renamed from: d */
    public void m86246d() {
        this.f80399b.clearFocus();
    }

    /* renamed from: e */
    public void m86247e() {
        this.f80399b.setFocusable(true);
        this.f80399b.setFocusableInTouchMode(true);
        this.f80399b.requestFocus();
    }

    /* renamed from: f */
    public CharSequence m86248f() {
        return this.f80399b.getText();
    }

    /* renamed from: i */
    public void m86251i(InterfaceC21812d onRobotListener) {
        this.f80401d = onRobotListener;
    }

    /* renamed from: j */
    public final void m86252j() {
        this.f80400c.postDelayed(new c(), 200L);
    }

    public DialogC21815g(@NonNull Context context, boolean cancelable, @Nullable DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (getCurrentFocus() instanceof TextView) {
            m86249g();
        }
        super.dismiss();
    }

    /* renamed from: g */
    public final void m86249g() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getApplicationContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f80399b.getWindowToken(), 0);
        }
    }

    @Override // android.app.Dialog
    public void hide() {
        super.hide();
        m86246d();
        m86249g();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        InterfaceC21812d interfaceC21812d = this.f80401d;
        if (interfaceC21812d == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f80398a) {
            interfaceC21812d.mo86159c();
        } else if (v11 == this.f80400c) {
            if (getContext().getResources().getString(C8207R.string.send).equals(this.f80400c.getText().toString())) {
                this.f80401d.mo86158b();
            } else if (getContext().getResources().getString(C8207R.string.cancel).equals(this.f80400c.getText().toString())) {
                this.f80401d.onCancel();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.view_robot_chat);
        m86250h();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m86247e();
        m86252j();
    }
}
