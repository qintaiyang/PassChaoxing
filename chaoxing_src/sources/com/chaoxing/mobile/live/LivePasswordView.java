package com.chaoxing.mobile.live;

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
public class LivePasswordView extends ConstraintLayout {

    /* renamed from: a */
    public ConstraintLayout f58779a;

    /* renamed from: b */
    public EditText f58780b;

    /* renamed from: c */
    public Button f58781c;

    /* renamed from: d */
    public TextView f58782d;

    /* renamed from: e */
    public InterfaceC16476b f58783e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePasswordView$a */
    public class C16475a implements TextWatcher {
        public C16475a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int i11;
            if (s11.length() == 0) {
                LivePasswordView.this.m63806f(C8207R.drawable.bg_live_password_not_input);
            } else {
                LivePasswordView.this.m63806f(C8207R.drawable.bg_live_password_input_ok);
            }
            Button button = LivePasswordView.this.f58781c;
            if (s11.length() == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            button.setVisibility(i11);
            if (LivePasswordView.this.f58783e != null) {
                LivePasswordView.this.f58783e.mo63810b(s11);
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
    /* renamed from: com.chaoxing.mobile.live.LivePasswordView$b */
    public interface InterfaceC16476b {
        /* renamed from: a */
        void mo63809a();

        /* renamed from: b */
        void mo63810b(CharSequence s11);
    }

    public LivePasswordView(@NonNull Context context) {
        super(context);
        m63804e();
    }

    /* renamed from: d */
    public LivePasswordView m63805d(boolean isShow) {
        if (isShow) {
            this.f58781c.setBackground(getContext().getResources().getDrawable(C8207R.drawable.live_password_show));
            this.f58780b.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            this.f58781c.setBackground(getContext().getResources().getDrawable(C8207R.drawable.live_password_hide));
            this.f58780b.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        EditText editText = this.f58780b;
        editText.setSelection(editText.getText().length());
        return this;
    }

    /* renamed from: f */
    public LivePasswordView m63806f(int resId) {
        this.f58779a.setBackground(getContext().getResources().getDrawable(resId));
        return this;
    }

    /* renamed from: g */
    public LivePasswordView m63807g(int visibility) {
        this.f58781c.setVisibility(visibility);
        return this;
    }

    public CharSequence getPassword() {
        return this.f58780b.getText();
    }

    /* renamed from: h */
    public LivePasswordView m63808h(int visibility) {
        this.f58782d.setVisibility(visibility);
        return this;
    }

    public void setOnLivePasswordListener(InterfaceC16476b onLivePasswordListener) {
        this.f58783e = onLivePasswordListener;
    }

    public LivePasswordView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m63804e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m63801a(LivePasswordView livePasswordView, View view) {
        livePasswordView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC16476b interfaceC16476b = livePasswordView.f58783e;
        if (interfaceC16476b != null) {
            interfaceC16476b.mo63809a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    private void m63804e() {
        View.inflate(getContext(), C8207R.layout.view_live_password, this);
        this.f58779a = (ConstraintLayout) findViewById(C8207R.id.password_layout);
        this.f58780b = (EditText) findViewById(C8207R.id.input_password);
        this.f58781c = (Button) findViewById(C8207R.id.control_password);
        this.f58782d = (TextView) findViewById(C8207R.id.error_tip);
        this.f58780b.addTextChangedListener(new C16475a());
        this.f58781c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LivePasswordView.m63801a(this.f59616a, view);
            }
        });
    }

    public LivePasswordView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m63804e();
    }
}
