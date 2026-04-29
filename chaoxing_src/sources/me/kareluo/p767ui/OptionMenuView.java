package me.kareluo.p767ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import me.kareluo.p767ui.PopLayout;
import t70.C40223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OptionMenuView extends LinearLayout implements PopLayout.InterfaceC37739a, View.OnClickListener {

    /* renamed from: j */
    public static final String f139193j = "OptionMenuView";

    /* renamed from: a */
    public int f139194a;

    /* renamed from: b */
    public boolean f139195b;

    /* renamed from: c */
    public List<C40223b> f139196c;

    /* renamed from: d */
    public int f139197d;

    /* renamed from: e */
    public InterfaceC37738a f139198e;

    /* renamed from: f */
    public int f139199f;

    /* renamed from: g */
    public int f139200g;

    /* renamed from: h */
    public int f139201h;

    /* renamed from: i */
    public int f139202i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: me.kareluo.ui.OptionMenuView$a */
    public interface InterfaceC37738a {
        /* renamed from: a */
        boolean mo155237a(int i11, C40223b c40223b);
    }

    public OptionMenuView(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(0, 0);
    }

    public OptionMenuView(Context context, int i11) {
        this(context);
        if (i11 != 0) {
            this.f139197d = i11;
        }
    }

    @Override // me.kareluo.p767ui.PopLayout.InterfaceC37739a
    /* renamed from: a */
    public void mo155230a(int i11, int i12) {
        if (i12 != this.f139194a) {
            this.f139194a = i12;
            m155236g();
        }
    }

    /* renamed from: c */
    public void m155232c(int i11, Menu menu) {
        new MenuInflater(getContext()).inflate(i11, menu);
        this.f139196c.clear();
        int size = menu.size();
        for (int i12 = 0; i12 < size; i12++) {
            this.f139196c.add(new C40223b(menu.getItem(i12)));
        }
        m155235f();
    }

    /* renamed from: d */
    public final void m155233d(Context context, AttributeSet attributeSet, int i11) {
        this.f139196c = new ArrayList();
    }

    /* renamed from: f */
    public void m155235f() {
        m155231b(this.f139196c.size());
        int iMin = Math.min(this.f139196c.size(), getChildCount());
        for (int i11 = 0; i11 < iMin; i11++) {
            CheckedTextView checkedTextView = (CheckedTextView) getChildAt(i11);
            checkedTextView.setTag(String.valueOf(i11));
            this.f139196c.get(i11).m163424x(checkedTextView);
        }
    }

    public List<C40223b> getOptionMenus() {
        return this.f139196c;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        int i11;
        LinearLayout.LayoutParams layoutParams;
        if (this.f139195b) {
            this.f139195b = false;
            m155236g();
            int i12 = -2;
            int i13 = -1;
            int i14 = 1;
            if (getOrientation() == 0) {
                i11 = 1;
                i14 = 0;
            } else {
                i11 = 0;
                i12 = -1;
                i13 = -2;
            }
            int childCount = getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getChildAt(i15).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = i12;
                    layoutParams2.height = i13;
                    layoutParams2.topMargin = i14;
                    layoutParams2.leftMargin = i11;
                }
            }
            if (childCount > 0 && (layoutParams = (LinearLayout.LayoutParams) getChildAt(0).getLayoutParams()) != null) {
                layoutParams.topMargin = 0;
                layoutParams.leftMargin = 0;
            }
        }
        super.requestLayout();
    }

    public void setOnOptionMenuClickListener(InterfaceC37738a interfaceC37738a) {
        this.f139198e = interfaceC37738a;
    }

    public void setOptionMenus(List<C40223b> list) {
        this.f139196c.clear();
        if (list != null) {
            this.f139196c.addAll(list);
        }
        m155235f();
    }

    /* renamed from: b */
    public final void m155231b(int i11) {
        boolean z11;
        int childCount = getChildCount();
        if (childCount < i11) {
            z11 = false;
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 < childCount) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 0) {
                        childAt.setVisibility(0);
                    }
                } else {
                    addView(m155234e());
                }
                z11 = true;
            }
        } else {
            z11 = false;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt2 = getChildAt(i13);
                if (i13 < i11) {
                    if (childAt2.getVisibility() != 0) {
                        childAt2.setVisibility(0);
                        z11 = true;
                    }
                } else if (childAt2.getVisibility() != 8) {
                    childAt2.setVisibility(8);
                    z11 = true;
                }
            }
        }
        if (z11) {
            m155236g();
        }
    }

    /* renamed from: e */
    public final OptionItemView m155234e() {
        OptionItemView optionItemView = (OptionItemView) View.inflate(getContext(), this.f139197d, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (getOrientation() == 0) {
            if (getChildCount() > 0) {
                layoutParams.leftMargin = 1;
            } else {
                this.f139199f = optionItemView.getPaddingLeft();
                this.f139200g = optionItemView.getPaddingTop();
                this.f139201h = optionItemView.getPaddingRight();
                this.f139202i = optionItemView.getPaddingBottom();
            }
            layoutParams.height = -1;
        } else {
            if (getChildCount() > 0) {
                layoutParams.topMargin = 1;
            } else {
                this.f139199f = optionItemView.getPaddingLeft();
                this.f139200g = optionItemView.getPaddingTop();
                this.f139201h = optionItemView.getPaddingRight();
                this.f139202i = optionItemView.getPaddingBottom();
            }
            layoutParams.width = -1;
        }
        optionItemView.setLayoutParams(layoutParams);
        optionItemView.setOnClickListener(this);
        return optionItemView;
    }

    /* renamed from: g */
    public final void m155236g() {
        int iMin = Math.min(getChildCount(), this.f139196c.size());
        if (iMin > 0) {
            int i11 = 1;
            if (iMin == 1) {
                View childAt = getChildAt(0);
                int i12 = this.f139199f;
                int i13 = this.f139194a;
                childAt.setPadding(i12 + i13, this.f139200g + i13, this.f139201h + i13, this.f139202i + i13);
                return;
            }
            View childAt2 = getChildAt(0);
            int i14 = iMin - 1;
            View childAt3 = getChildAt(i14);
            if (getOrientation() == 0) {
                int i15 = this.f139199f;
                int i16 = this.f139194a;
                childAt2.setPadding(i15 + i16, this.f139200g + i16, this.f139201h, this.f139202i + i16);
                int i17 = this.f139199f;
                int i18 = this.f139200g;
                int i19 = this.f139194a;
                childAt3.setPadding(i17, i18 + i19, this.f139201h + i19, this.f139202i + i19);
                while (i11 < i14) {
                    View childAt4 = getChildAt(i11);
                    int i21 = this.f139199f;
                    int i22 = this.f139200g;
                    int i23 = this.f139194a;
                    childAt4.setPadding(i21, i22 + i23, this.f139201h, this.f139202i + i23);
                    i11++;
                }
                return;
            }
            int i24 = this.f139199f;
            int i25 = this.f139194a;
            childAt2.setPadding(i24 + i25, this.f139200g + i25, this.f139201h + i25, this.f139202i);
            int i26 = this.f139199f;
            int i27 = this.f139194a;
            childAt3.setPadding(i26 + i27, this.f139200g, this.f139201h + i27, this.f139202i + i27);
            while (i11 < i14) {
                View childAt5 = getChildAt(i11);
                int i28 = this.f139199f;
                int i29 = this.f139194a;
                childAt5.setPadding(i28 + i29, this.f139200g, this.f139201h + i29, this.f139202i);
                i11++;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getTag() != null) {
            try {
                int i11 = Integer.parseInt((String) view.getTag());
                if (this.f139198e != null && i11 >= 0 && i11 < this.f139196c.size()) {
                    this.f139198e.mo155237a(i11, this.f139196c.get(i11));
                }
            } catch (Exception e11) {
                Log.d(f139193j, e11.getMessage(), e11);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i11) {
        boolean z11;
        if (getOrientation() != i11) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f139195b = z11;
        super.setOrientation(i11);
    }

    public OptionMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OptionMenuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f139194a = 0;
        this.f139195b = false;
        this.f139197d = C37740R.layout.layout_menu_item;
        m155233d(context, attributeSet, i11);
    }

    @TargetApi(21)
    public OptionMenuView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f139194a = 0;
        this.f139195b = false;
        this.f139197d = C37740R.layout.layout_menu_item;
        m155233d(context, attributeSet, i11);
    }
}
