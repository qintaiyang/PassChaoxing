package com.fanzhou.p295ui;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HomeSearchView extends LinearLayout implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {

    /* renamed from: a */
    public EditText f100092a;

    /* renamed from: b */
    public ImageView f100093b;

    /* renamed from: c */
    public InterfaceC26066a f100094c;

    /* renamed from: d */
    public String f100095d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.HomeSearchView$a */
    public interface InterfaceC26066a {
        /* renamed from: a */
        void mo106479a(String kw2);

        /* renamed from: b */
        void mo106480b(String kw2);
    }

    public HomeSearchView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId == 3 || actionId == 6 || actionId == 5 || (event != null && event.getAction() == 1 && event.getKeyCode() == 66)) {
            m106477a();
        }
        return true;
    }

    public HomeSearchView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        if (this.f100095d != null) {
            return;
        }
        String string = s11.toString();
        this.f100093b.setVisibility(C26117w.m106867s(string) ? 8 : 0);
        InterfaceC26066a interfaceC26066a = this.f100094c;
        if (interfaceC26066a != null) {
            interfaceC26066a.mo106480b(string);
        }
    }

    public void setDefaultSearchKey(String keyword) {
        this.f100095d = keyword;
        if (C33960f.m137127c(keyword)) {
            return;
        }
        this.f100092a.setText(keyword);
        EditText editText = this.f100092a;
        editText.setSelection(editText.length());
    }

    public void setHomeSearchCallback(InterfaceC26066a callback) {
        this.f100094c = callback;
    }

    public HomeSearchView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(context, C25727R.layout.view_home_search, this);
        EditText editText = (EditText) findViewById(C25727R.id.et_keyword);
        this.f100092a = editText;
        editText.setOnEditorActionListener(this);
        this.f100092a.addTextChangedListener(this);
        ImageView imageView = (ImageView) findViewById(C25727R.id.iv_clear);
        this.f100093b = imageView;
        imageView.setVisibility(8);
        this.f100093b.setOnClickListener(this);
    }

    /* renamed from: a */
    public final void m106477a() {
        InterfaceC26066a interfaceC26066a;
        C26119y.m106911a0(getContext(), this.f100092a);
        String strTrim = this.f100092a.getText().toString().trim();
        if (!C33960f.m137127c(strTrim) && (interfaceC26066a = this.f100094c) != null) {
            interfaceC26066a.mo106479a(strTrim);
        }
    }

    /* renamed from: b */
    public void m106478b(String hint) {
        if (!C33960f.m137127c(hint)) {
            this.f100092a.setHint(hint);
        }
        this.f100092a.requestFocus();
        setVisibility(0);
        C26119y.m106951u0(getContext(), this.f100092a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.iv_clear) {
            this.f100092a.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setSearchKey(String keyword) {
        int i11;
        C26119y.m106911a0(getContext(), this.f100092a);
        if (!C33960f.m137127c(keyword)) {
            this.f100092a.removeTextChangedListener(this);
            this.f100092a.setText(keyword);
            EditText editText = this.f100092a;
            editText.setSelection(editText.length());
            ImageView imageView = this.f100093b;
            if (C26117w.m106867s(keyword)) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            this.f100092a.addTextChangedListener(this);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
