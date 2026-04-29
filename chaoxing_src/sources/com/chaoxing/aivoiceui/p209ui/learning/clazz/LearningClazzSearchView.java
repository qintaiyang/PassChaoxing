package com.chaoxing.aivoiceui.p209ui.learning.clazz;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5947R;
import com.hjq.shape.layout.ShapeRelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzSearchView extends ShapeRelativeLayout implements TextWatcher {

    /* renamed from: c */
    public EditText f18597c;

    /* renamed from: d */
    public TextView f18598d;

    /* renamed from: e */
    public InterfaceC6113a f18599e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.clazz.LearningClazzSearchView$a */
    public interface InterfaceC6113a {
        /* renamed from: K6 */
        void mo21740K6();

        /* renamed from: m7 */
        void mo21741m7(String str);
    }

    public LearningClazzSearchView(Context context) {
        this(context, null);
    }

    public LearningClazzSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    private void m21745b() {
        this.f18597c.setCursorVisible(false);
        this.f18597c.setHint("");
        this.f18597c.setText("");
        this.f18597c.clearFocus();
        this.f18598d.setVisibility(0);
    }

    /* renamed from: a */
    public final void m21747a() {
        this.f18597c.setHint(C5947R.string.cxai_search);
        this.f18597c.setText("");
        this.f18597c.setCursorVisible(true);
        this.f18598d.setVisibility(8);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f18599e != null) {
            this.f18599e.mo21741m7(this.f18597c.getText().toString());
        }
    }

    /* renamed from: d */
    public void m21748d(boolean z11) {
        if (z11) {
            m21747a();
            InterfaceC6113a interfaceC6113a = this.f18599e;
            if (interfaceC6113a != null) {
                interfaceC6113a.mo21741m7("");
                return;
            }
            return;
        }
        m21745b();
        InterfaceC6113a interfaceC6113a2 = this.f18599e;
        if (interfaceC6113a2 != null) {
            interfaceC6113a2.mo21740K6();
        }
    }

    public void setCallback(InterfaceC6113a interfaceC6113a) {
        this.f18599e = interfaceC6113a;
    }

    public LearningClazzSearchView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21746c();
    }

    /* renamed from: c */
    private void m21746c() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_learning_view_search, this);
        this.f18597c = (EditText) viewInflate.findViewById(C5947R.id.et_search);
        this.f18598d = (TextView) viewInflate.findViewById(C5947R.id.tv_search_tag);
        this.f18597c.addTextChangedListener(this);
        m21745b();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
