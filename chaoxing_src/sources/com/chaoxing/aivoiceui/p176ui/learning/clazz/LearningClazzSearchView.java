package com.chaoxing.aivoiceui.p176ui.learning.clazz;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5421R;
import com.hjq.shape.layout.ShapeRelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzSearchView extends ShapeRelativeLayout implements TextWatcher {

    /* renamed from: c */
    public EditText f16870c;

    /* renamed from: d */
    public TextView f16871d;

    /* renamed from: e */
    public InterfaceC5587a f16872e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.clazz.LearningClazzSearchView$a */
    public interface InterfaceC5587a {
        /* renamed from: K6 */
        void mo18491K6();

        /* renamed from: m7 */
        void mo18493m7(String str);
    }

    public LearningClazzSearchView(Context context) {
        this(context, null);
    }

    public LearningClazzSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    private void m18497b() {
        this.f16870c.setCursorVisible(false);
        this.f16870c.setHint("");
        this.f16870c.setText("");
        this.f16870c.clearFocus();
        this.f16871d.setVisibility(0);
    }

    /* renamed from: a */
    public final void m18499a() {
        this.f16870c.setHint(C5421R.string.cxai_search);
        this.f16870c.setText("");
        this.f16870c.setCursorVisible(true);
        this.f16871d.setVisibility(8);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f16872e != null) {
            this.f16872e.mo18493m7(this.f16870c.getText().toString());
        }
    }

    /* renamed from: d */
    public void m18500d(boolean z9) {
        if (z9) {
            m18499a();
            InterfaceC5587a interfaceC5587a = this.f16872e;
            if (interfaceC5587a != null) {
                interfaceC5587a.mo18493m7("");
                return;
            }
            return;
        }
        m18497b();
        InterfaceC5587a interfaceC5587a2 = this.f16872e;
        if (interfaceC5587a2 != null) {
            interfaceC5587a2.mo18491K6();
        }
    }

    public void setCallback(InterfaceC5587a interfaceC5587a) {
        this.f16872e = interfaceC5587a;
    }

    public LearningClazzSearchView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18498c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private void m18498c() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_learning_view_search, this);
        this.f16870c = (EditText) viewInflate.findViewById(C5421R.id.et_search);
        this.f16871d = (TextView) viewInflate.findViewById(C5421R.id.tv_search_tag);
        this.f16870c.addTextChangedListener(this);
        m18497b();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }
}
