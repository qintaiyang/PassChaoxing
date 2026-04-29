package com.chaoxing.aivoiceui.p176ui.chat.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p324q7.InterfaceC6706k;
import p324q7.InterfaceC6707l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPanelLayout extends FrameLayout implements InterfaceC6706k {

    /* renamed from: a */
    public final Map<View, InterfaceC6707l> f16396a;

    public AiPanelLayout(@NonNull Context context) {
        super(context);
        this.f16396a = new HashMap();
    }

    @Override // p324q7.InterfaceC6706k
    /* renamed from: a */
    public void mo17887a(View view) {
        InterfaceC6707l interfaceC6707l = this.f16396a.get(view);
        if (interfaceC6707l != null) {
            interfaceC6707l.close();
        }
    }

    @Override // p324q7.InterfaceC6706k
    /* renamed from: c */
    public void mo17889c() {
        setVisibility(8);
    }

    @Override // p324q7.InterfaceC6706k
    /* renamed from: d */
    public void mo17890d() {
        Iterator<View> it = this.f16396a.keySet().iterator();
        while (it.hasNext()) {
            mo17887a(it.next());
        }
    }

    /* renamed from: f */
    public void m17892f(@NonNull View view, @NonNull InterfaceC6707l interfaceC6707l) {
        this.f16396a.put(view, interfaceC6707l);
    }

    public AiPanelLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16396a = new HashMap();
    }

    @Override // p324q7.InterfaceC6706k
    /* renamed from: b */
    public void mo17888b(View view, int i9) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i9;
        setLayoutParams(layoutParams);
        setVisibility(0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt == view) {
                childAt.setVisibility(0);
            } else {
                if (childAt.getVisibility() != 8) {
                    mo17887a(childAt);
                }
                childAt.setVisibility(8);
            }
        }
    }

    @Override // p324q7.InterfaceC6706k
    /* renamed from: e */
    public void mo17891e(int i9) {
        if (getMeasuredHeight() != i9) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = i9;
            setLayoutParams(layoutParams);
        }
    }

    public AiPanelLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16396a = new HashMap();
    }
}
