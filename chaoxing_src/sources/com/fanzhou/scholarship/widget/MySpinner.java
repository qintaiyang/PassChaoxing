package com.fanzhou.scholarship.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.widget.C26049f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MySpinner extends TextView implements View.OnClickListener {

    /* renamed from: a */
    public BaseAdapter f99955a;

    /* renamed from: b */
    public C26049f f99956b;

    /* renamed from: c */
    public InterfaceC26037b f99957c;

    /* renamed from: d */
    public InterfaceC26038c f99958d;

    /* renamed from: e */
    public View f99959e;

    /* renamed from: f */
    public View f99960f;

    /* renamed from: g */
    public int f99961g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.MySpinner$a */
    public class C26036a implements C26049f.a {
        public C26036a() {
        }

        @Override // com.fanzhou.scholarship.widget.C26049f.a
        /* renamed from: a */
        public void mo106329a(int position) {
            MySpinner.this.setSelectionText(position);
            if (MySpinner.this.f99957c != null) {
                MySpinner.this.f99957c.mo106139a(MySpinner.this, position);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.MySpinner$b */
    public interface InterfaceC26037b {
        /* renamed from: a */
        void mo106139a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.MySpinner$c */
    public interface InterfaceC26038c {
        /* renamed from: o0 */
        void mo106183o0();
    }

    public MySpinner(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m106328c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectionText(int position) {
        setText((String) this.f99955a.getItem(position));
    }

    public BaseAdapter getAdapter() {
        return this.f99955a;
    }

    public View getAnchorView() {
        return this.f99959e;
    }

    public InterfaceC26037b getOnItemSelectedListener() {
        return this.f99957c;
    }

    public InterfaceC26038c getOnShowPopupWindowListener() {
        return this.f99958d;
    }

    public View getParentView() {
        return this.f99960f;
    }

    public int getPopGravity() {
        return this.f99961g;
    }

    public void setAdapter(BaseAdapter mAdapter) {
        this.f99955a = mAdapter;
        this.f99956b.m106447f(mAdapter);
        setSelectionText(0);
    }

    public void setAnchorView(View anchorView) {
        this.f99959e = anchorView;
    }

    public void setOnItemSelectedListener(InterfaceC26037b listener) {
        this.f99957c = listener;
    }

    public void setOnShowPopupWindowListener(InterfaceC26038c onShowPopupWindowListener) {
        this.f99958d = onShowPopupWindowListener;
    }

    public void setParentView(View parentView) {
        this.f99960f = parentView;
    }

    public void setPopGravity(int gravity) {
        this.f99961g = gravity;
    }

    public void setSelection(int position) {
        this.f99956b.m106446e(position);
        setSelectionText(position);
    }

    public MySpinner(Context context, AttributeSet attrs) {
        super(context, attrs);
        m106328c();
    }

    /* renamed from: c */
    public final void m106328c() {
        C26049f c26049f = new C26049f((ListView) LayoutInflater.from(getContext()).inflate(C25727R.layout.listview, (ViewGroup) null));
        this.f99956b = c26049f;
        c26049f.m106445d(new C26036a());
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        InterfaceC26038c interfaceC26038c = this.f99958d;
        if (interfaceC26038c != null) {
            interfaceC26038c.mo106183o0();
        }
        View view = this.f99959e;
        if (view != null) {
            this.f99956b.m106448g(view);
        } else {
            View view2 = this.f99960f;
            if (view2 != null) {
                this.f99956b.m106449h(view2, this.f99961g, 0, 0);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public MySpinner(Context context) {
        super(context);
        m106328c();
    }
}
