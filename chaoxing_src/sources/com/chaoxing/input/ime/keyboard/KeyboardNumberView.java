package com.chaoxing.input.ime.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.input.ime.symbol.NumberSymbolAdapter;
import com.chaoxing.input.ime.widget.OverlayView;
import com.osfans.trime.ime.keyboard.KeyboardView;
import gd.C33335b;
import gd.C33336c;
import java.io.IOException;
import java.util.List;
import p1067wz.C41254c;
import p1067wz.InterfaceC41255d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KeyboardNumberView extends KeyboardBaseView {

    /* renamed from: b */
    public KeyboardView f24617b;

    /* renamed from: c */
    public RecyclerView f24618c;

    /* renamed from: d */
    public OverlayView f24619d;

    /* renamed from: e */
    public NumberSymbolAdapter f24620e;

    /* renamed from: f */
    public boolean f24621f;

    public KeyboardNumberView(Context context) {
        super(context);
        setClickable(true);
        m28692f();
    }

    private C33335b getKeyGroup() {
        List<C33335b> list;
        C33336c c33336cM166930i = this.f24616a.m166930i();
        return (c33336cM166930i == null || (list = c33336cM166930i.f127867f) == null || list.isEmpty()) ? new C33335b() : c33336cM166930i.f127867f.get(0);
    }

    private void setCategory(C33335b c33335b) {
        this.f24620e.m28715q(this.f24621f);
        this.f24620e.m28713o(c33335b);
        this.f24619d.setRadius(c33335b.f127853i);
        this.f24619d.setColor(c33335b.f127856l);
        this.f24619d.m28731a();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: c */
    public void mo28689c() {
        this.f24617b.m120818t();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: d */
    public void mo28690d() {
        boolean z11 = !this.f24621f;
        this.f24621f = z11;
        this.f24620e.m28715q(z11);
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: e */
    public void mo28691e(boolean z11) {
        if (z11) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    /* renamed from: f */
    public final void m28692f() {
        KeyboardView keyboardView = new KeyboardView(getContext());
        this.f24617b = keyboardView;
        keyboardView.m120807b0();
        addView(this.f24617b);
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.f24618c = recyclerView;
        recyclerView.setScrollBarStyle(33554432);
        this.f24618c.setLayoutManager(new LinearLayoutManager(getContext()));
        NumberSymbolAdapter numberSymbolAdapter = new NumberSymbolAdapter();
        this.f24620e = numberSymbolAdapter;
        this.f24618c.setAdapter(numberSymbolAdapter);
        addView(this.f24618c, new ViewGroup.LayoutParams(-1, -1));
        OverlayView overlayView = new OverlayView(getContext());
        this.f24619d = overlayView;
        addView(overlayView, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f24616a == null) {
            setMeasuredDimension(getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
            return;
        }
        C33335b keyGroup = getKeyGroup();
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt == this.f24617b) {
                childAt.measure(i11, i12);
            } else if (childAt == this.f24618c || childAt == this.f24619d) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(keyGroup.m135125b(), 1073741824), View.MeasureSpec.makeMeasureSpec(keyGroup.m135124a(), 1073741824));
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i11), this.f24616a.m166942u());
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setKeyboard(C41254c c41254c) throws IOException {
        this.f24616a = c41254c;
        this.f24617b.setKeyboard(c41254c);
        C33335b keyGroup = getKeyGroup();
        if (keyGroup != null) {
            keyGroup.f127856l = c41254c.f149889s;
            setCategory(keyGroup);
        }
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setOnKeyboardActionListener(InterfaceC41255d interfaceC41255d) {
        this.f24617b.setOnKeyboardActionListener(interfaceC41255d);
        this.f24620e.m28714p(interfaceC41255d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingLeft;
        int paddingTop;
        int childCount = getChildCount();
        C41254c c41254c = this.f24616a;
        if (c41254c != null) {
            paddingLeft = c41254c.m166937p();
        } else {
            paddingLeft = getPaddingLeft();
        }
        C41254c c41254c2 = this.f24616a;
        if (c41254c2 != null) {
            paddingTop = c41254c2.m166939r();
        } else {
            paddingTop = getPaddingTop();
        }
        C33335b keyGroup = getKeyGroup();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt == this.f24617b) {
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            } else if (childAt == this.f24618c || childAt == this.f24619d) {
                childAt.layout(keyGroup.m135126c() + paddingLeft, keyGroup.m135127d() + paddingTop, keyGroup.m135126c() + paddingLeft + childAt.getMeasuredWidth(), keyGroup.m135127d() + paddingTop + childAt.getMeasuredHeight());
            }
        }
    }

    public KeyboardNumberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(true);
        m28692f();
    }

    public KeyboardNumberView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setClickable(true);
        m28692f();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setPopupParent(View view) {
    }
}
