package com.chaoxing.aivoiceui.p209ui.chat.keyboard;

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
import p876q7.InterfaceC39237k;
import p876q7.InterfaceC39238l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPanelLayout extends FrameLayout implements InterfaceC39237k {

    /* renamed from: a */
    public final Map<View, InterfaceC39238l> f18123a;

    public AiPanelLayout(@NonNull Context context) {
        super(context);
        this.f18123a = new HashMap();
    }

    @Override // p876q7.InterfaceC39237k
    /* renamed from: a */
    public void mo21138a(View view) {
        InterfaceC39238l interfaceC39238l = this.f18123a.get(view);
        if (interfaceC39238l != null) {
            interfaceC39238l.close();
        }
    }

    @Override // p876q7.InterfaceC39237k
    /* renamed from: c */
    public void mo21140c() {
        setVisibility(8);
    }

    @Override // p876q7.InterfaceC39237k
    /* renamed from: d */
    public void mo21141d() {
        Iterator<View> it = this.f18123a.keySet().iterator();
        while (it.hasNext()) {
            mo21138a(it.next());
        }
    }

    /* renamed from: f */
    public void m21143f(@NonNull View view, @NonNull InterfaceC39238l interfaceC39238l) {
        this.f18123a.put(view, interfaceC39238l);
    }

    public AiPanelLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18123a = new HashMap();
    }

    @Override // p876q7.InterfaceC39237k
    /* renamed from: b */
    public void mo21139b(View view, int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i11;
        setLayoutParams(layoutParams);
        setVisibility(0);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt == view) {
                childAt.setVisibility(0);
            } else {
                if (childAt.getVisibility() != 8) {
                    mo21138a(childAt);
                }
                childAt.setVisibility(8);
            }
        }
    }

    @Override // p876q7.InterfaceC39237k
    /* renamed from: e */
    public void mo21142e(int i11) {
        if (getMeasuredHeight() != i11) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = i11;
            setLayoutParams(layoutParams);
        }
    }

    public AiPanelLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18123a = new HashMap();
    }
}
