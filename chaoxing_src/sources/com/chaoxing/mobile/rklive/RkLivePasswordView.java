package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkLivePasswordView extends ConstraintLayout {

    /* renamed from: a */
    public ConstraintLayout f79879a;

    /* renamed from: b */
    public EditText f79880b;

    /* renamed from: c */
    public Button f79881c;

    /* renamed from: d */
    public TextView f79882d;

    /* renamed from: e */
    public InterfaceC21636b f79883e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePasswordView$a */
    public class C21635a implements TextWatcher {
        public C21635a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int i11;
            if (s11.length() == 0) {
                RkLivePasswordView.this.m85620f(C8207R.drawable.bg_live_password_not_input);
            } else {
                RkLivePasswordView.this.m85620f(C8207R.drawable.bg_live_password_input_ok);
            }
            Button button = RkLivePasswordView.this.f79881c;
            if (s11.length() == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            button.setVisibility(i11);
            if (RkLivePasswordView.this.f79883e != null) {
                RkLivePasswordView.this.f79883e.mo85624b(s11);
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
    /* renamed from: com.chaoxing.mobile.rklive.RkLivePasswordView$b */
    public interface InterfaceC21636b {
        /* renamed from: a */
        void mo85623a();

        /* renamed from: b */
        void mo85624b(CharSequence s11);
    }

    public RkLivePasswordView(@NonNull Context context) {
        super(context);
        m85618e();
    }

    /* renamed from: d */
    public RkLivePasswordView m85619d(boolean isShow) {
        if (isShow) {
            this.f79881c.setBackground(getContext().getResources().getDrawable(C8207R.drawable.live_password_show));
            this.f79880b.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            this.f79881c.setBackground(getContext().getResources().getDrawable(C8207R.drawable.live_password_hide));
            this.f79880b.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        EditText editText = this.f79880b;
        editText.setSelection(editText.getText().length());
        return this;
    }

    /* renamed from: f */
    public RkLivePasswordView m85620f(int resId) {
        this.f79879a.setBackground(getContext().getResources().getDrawable(resId));
        return this;
    }

    /* renamed from: g */
    public RkLivePasswordView m85621g(int visibility) {
        this.f79881c.setVisibility(visibility);
        return this;
    }

    public CharSequence getPassword() {
        return this.f79880b.getText();
    }

    /* renamed from: h */
    public RkLivePasswordView m85622h(int visibility) {
        this.f79882d.setVisibility(visibility);
        return this;
    }

    public void setOnLivePasswordListener(InterfaceC21636b onLivePasswordListener) {
        this.f79883e = onLivePasswordListener;
    }

    public RkLivePasswordView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m85618e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m85615a(RkLivePasswordView rkLivePasswordView, View view) {
        rkLivePasswordView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC21636b interfaceC21636b = rkLivePasswordView.f79883e;
        if (interfaceC21636b != null) {
            interfaceC21636b.mo85623a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    private void m85618e() {
        View.inflate(getContext(), C8207R.layout.view_live_password, this);
        this.f79879a = (ConstraintLayout) findViewById(C8207R.id.password_layout);
        this.f79880b = (EditText) findViewById(C8207R.id.input_password);
        this.f79881c = (Button) findViewById(C8207R.id.control_password);
        this.f79882d = (TextView) findViewById(C8207R.id.error_tip);
        this.f79880b.addTextChangedListener(new C21635a());
        this.f79881c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.rklive.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RkLivePasswordView.m85615a(this.f80238a, view);
            }
        });
    }

    public RkLivePasswordView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m85618e();
    }
}
