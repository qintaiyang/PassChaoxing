package com.chaoxing.mobile.study.home.invitecode.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeSearchBar extends RelativeLayout implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {

    /* renamed from: a */
    public EditText f81721a;

    /* renamed from: b */
    public ImageView f81722b;

    /* renamed from: c */
    public ImageView f81723c;

    /* renamed from: d */
    public InterfaceC22174a f81724d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchBar$a */
    public interface InterfaceC22174a {
        /* renamed from: a */
        void mo88278a(String kw2);

        void onCancel();
    }

    public InviteCodeSearchBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m88292d();
        }
        return true;
    }

    public InviteCodeSearchBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final Drawable m88289a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-657672);
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 15.0f));
        return gradientDrawable;
    }

    /* renamed from: c */
    public final void m88291c(Context context) {
        View.inflate(context, C8207R.layout.view_invite_code_search_bar, this);
        View viewFindViewById = findViewById(C8207R.id.ll_container);
        this.f81721a = (EditText) findViewById(C8207R.id.et_keyword);
        this.f81722b = (ImageView) findViewById(C8207R.id.iv_clear);
        this.f81723c = (ImageView) findViewById(C8207R.id.iv_back);
        viewFindViewById.setBackground(m88289a());
        this.f81722b.setVisibility(8);
        this.f81721a.setOnEditorActionListener(this);
        this.f81721a.addTextChangedListener(this);
        this.f81722b.setOnClickListener(this);
        this.f81723c.setOnClickListener(this);
    }

    public void setOnSearchCallback(InterfaceC22174a onSearchBarCallback) {
        this.f81724d = onSearchBarCallback;
    }

    public InviteCodeSearchBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m88291c(context);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        int i11;
        String string = s11.toString();
        ImageView imageView = this.f81722b;
        if (C26117w.m106867s(string)) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        imageView.setVisibility(i11);
        InterfaceC22174a interfaceC22174a = this.f81724d;
        if (interfaceC22174a != null) {
            interfaceC22174a.mo88278a(string);
        }
    }

    /* renamed from: b */
    public void m88290b() {
        C26119y.m106911a0(getContext(), this.f81721a);
        this.f81721a.clearFocus();
    }

    /* renamed from: d */
    public final void m88292d() {
        InterfaceC22174a interfaceC22174a;
        C26119y.m106911a0(getContext(), this.f81721a);
        String strTrim = this.f81721a.getText().toString().trim();
        if (!C33960f.m137127c(strTrim) && (interfaceC22174a = this.f81724d) != null) {
            interfaceC22174a.mo88278a(strTrim);
        }
    }

    /* renamed from: e */
    public void m88293e(String hint) {
        if (!C33960f.m137127c(hint)) {
            this.f81721a.setHint(hint);
        }
        this.f81721a.requestFocus();
        setVisibility(0);
        C26119y.m106951u0(getContext(), this.f81721a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22174a interfaceC22174a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f81722b) {
            this.f81721a.setText("");
        } else if (v11 == this.f81723c && (interfaceC22174a = this.f81724d) != null) {
            interfaceC22174a.onCancel();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setSearchKey(String keyword) {
        int i11;
        C26119y.m106911a0(getContext(), this.f81721a);
        if (!C33960f.m137127c(keyword)) {
            this.f81721a.removeTextChangedListener(this);
            this.f81721a.setText(keyword);
            EditText editText = this.f81721a;
            editText.setSelection(editText.length());
            ImageView imageView = this.f81722b;
            if (C26117w.m106867s(keyword)) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            this.f81721a.addTextChangedListener(this);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
