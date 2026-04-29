package com.chaoxing.mobile.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchBar extends LinearLayout implements TextView.OnEditorActionListener, TextWatcher, View.OnClickListener {

    /* renamed from: a */
    public ImageView f86405a;

    /* renamed from: b */
    public EditText f86406b;

    /* renamed from: c */
    public ImageView f86407c;

    /* renamed from: d */
    public InterfaceC23392a f86408d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.SearchBar$a */
    public interface InterfaceC23392a {
        /* renamed from: a */
        void m93806a();

        /* renamed from: d */
        void m93807d(String keywords);
    }

    public SearchBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
        if (actionId != 6 && actionId != 2 && actionId != 0 && actionId != 5 && actionId != 3 && actionId != 4) {
            return false;
        }
        String string = this.f86406b.getText().toString();
        InterfaceC23392a interfaceC23392a = this.f86408d;
        if (interfaceC23392a != null) {
            interfaceC23392a.m93807d(string);
        }
        m93805a(v11);
        return false;
    }

    public SearchBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        InterfaceC23392a interfaceC23392a = this.f86408d;
        if (interfaceC23392a != null) {
            interfaceC23392a.m93807d(s11.toString());
        }
    }

    public InterfaceC23392a getSearchListener() {
        return this.f86408d;
    }

    public void setSearchListener(InterfaceC23392a searchListener) {
        this.f86408d = searchListener;
    }

    public void setSearchText(String text) {
        this.f86406b.setText(text);
    }

    /* renamed from: a */
    public final void m93805a(View v11) {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f86405a)) {
            InterfaceC23392a interfaceC23392a = this.f86408d;
            if (interfaceC23392a != null) {
                interfaceC23392a.m93806a();
            }
        } else if (v11.equals(this.f86407c)) {
            this.f86406b.setText("");
            m93805a(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f86405a = (ImageView) findViewById(C8207R.id.ivSpeech);
        this.f86406b = (EditText) findViewById(C8207R.id.etKeyword);
        this.f86407c = (ImageView) findViewById(C8207R.id.ivDelete);
        this.f86405a.setOnClickListener(this);
        this.f86407c.setOnClickListener(this);
        this.f86406b.setOnEditorActionListener(this);
        this.f86406b.addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
