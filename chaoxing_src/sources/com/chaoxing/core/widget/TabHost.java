package com.chaoxing.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TabHost extends LinearLayout {

    /* renamed from: a */
    public InterfaceC6817a f21227a;

    /* renamed from: b */
    public TabButton f21228b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.TabHost$a */
    public interface InterfaceC6817a {
        /* renamed from: H1 */
        boolean m24963H1(int itemId);

        /* renamed from: I1 */
        void m24964I1(int itemId);
    }

    public TabHost(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public TabHost(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m24959a(int itemId, TabButton selected) {
        if (this.f21228b == selected) {
            return;
        }
        InterfaceC6817a interfaceC6817a = this.f21227a;
        if (interfaceC6817a == null) {
            m24961c(selected);
        } else if (interfaceC6817a.m24963H1(itemId)) {
            m24961c(selected);
        }
    }

    /* renamed from: c */
    public final void m24961c(TabButton selected) {
        TabButton tabButton = this.f21228b;
        if (tabButton != null) {
            tabButton.setSelected(false);
            InterfaceC6817a interfaceC6817a = this.f21227a;
            if (interfaceC6817a != null) {
                interfaceC6817a.m24964I1(this.f21228b.getItemId());
            }
        }
        this.f21228b = selected;
        selected.setSelected(true);
    }

    /* renamed from: d */
    public void m24962d() {
        TabButton tabButton = this.f21228b;
        if (tabButton != null) {
            tabButton.setSelected(false);
        }
        this.f21228b = null;
    }

    public View getSelected() {
        return this.f21228b;
    }

    public int getSelectedItemId() {
        TabButton tabButton = this.f21228b;
        if (tabButton == null) {
            return -1;
        }
        return tabButton.getItemId();
    }

    public void setOnSelectedListener(InterfaceC6817a onSelectedListener) {
        this.f21227a = onSelectedListener;
    }

    /* renamed from: b */
    public void m24960b(int itemId, boolean tiggerEvent) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof TabButton) {
                TabButton tabButton = (TabButton) childAt;
                if (tabButton.getItemId() == itemId) {
                    if (tiggerEvent) {
                        m24959a(itemId, tabButton);
                    } else {
                        m24961c(tabButton);
                    }
                }
            } else {
                throw new IllegalStateException("TabHost can't contain the other views except TabButton.");
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof TabButton) {
                TabButton tabButton = (TabButton) childAt;
                if (tabButton.f21224h) {
                    m24961c(tabButton);
                }
            } else {
                throw new IllegalStateException("TabHost can't contain the other views except TabButton.");
            }
        }
    }
}
