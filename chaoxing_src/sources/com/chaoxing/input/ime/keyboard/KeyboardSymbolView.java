package com.chaoxing.input.ime.keyboard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.C7636j;
import com.chaoxing.input.ime.symbol.CategoryAdapter;
import com.chaoxing.input.ime.symbol.SymbolAdapter;
import com.chaoxing.input.ime.widget.GridItemDecoration;
import com.chaoxing.input.ime.widget.KeyButton;
import com.chaoxing.input.ime.widget.OverlayView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.Keycode;
import gd.C33335b;
import gd.C33336c;
import java.io.IOException;
import java.util.List;
import p1067wz.C41252a;
import p1067wz.C41253b;
import p1067wz.C41254c;
import p1067wz.InterfaceC41255d;
import p682jd.C35137c;
import p682jd.C35138d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KeyboardSymbolView extends KeyboardBaseView implements SymbolAdapter.InterfaceC7630a, CategoryAdapter.InterfaceC7628b, View.OnClickListener {

    /* renamed from: s */
    public static final int f24623s = 5;

    /* renamed from: b */
    public RecyclerView f24624b;

    /* renamed from: c */
    public RelativeLayout f24625c;

    /* renamed from: d */
    public RecyclerView f24626d;

    /* renamed from: e */
    public OverlayView f24627e;

    /* renamed from: f */
    public KeyButton f24628f;

    /* renamed from: g */
    public KeyButton f24629g;

    /* renamed from: h */
    public KeyButton f24630h;

    /* renamed from: i */
    public KeyButton f24631i;

    /* renamed from: j */
    public KeyButton f24632j;

    /* renamed from: k */
    public CategoryAdapter f24633k;

    /* renamed from: l */
    public GridLayoutManager f24634l;

    /* renamed from: m */
    public SymbolAdapter f24635m;

    /* renamed from: n */
    public boolean f24636n;

    /* renamed from: o */
    public boolean f24637o;

    /* renamed from: p */
    public KeyButton f24638p;

    /* renamed from: q */
    public InterfaceC41255d f24639q;

    /* renamed from: r */
    public final GridLayoutManager.SpanSizeLookup f24640r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.keyboard.KeyboardSymbolView$a */
    public class C7625a extends GridLayoutManager.SpanSizeLookup {
        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return 1;
        }

        public C7625a() {
        }
    }

    public KeyboardSymbolView(Context context) {
        super(context);
        this.f24640r = new C7625a();
        setClickable(true);
        m28698g();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: e */
    public void mo28691e(boolean z11) {
        if (z11) {
            setVisibility(0);
            return;
        }
        if (this.f24637o) {
            this.f24637o = false;
            setLockState(false);
        }
        m28704m();
        setVisibility(8);
    }

    /* renamed from: h */
    public final boolean m28699h(C41253b c41253b) {
        if (c41253b != null && c41253b.m166867b() != null) {
            C41252a c41252aM166867b = c41253b.m166867b();
            if (c41252aM166867b.m166823c() == Keycode.Mode_switch.ordinal() && "_symbol_lock".equals(c41252aM166867b.m166833n())) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: l */
    public final void m28703l(C33335b c33335b) {
        c33335b.m135130g(true);
        this.f24633k.notifyDataSetChanged();
        this.f24635m.m28718p(c33335b);
        this.f24626d.scrollToPosition(0);
        setSymbolBackground(c33335b);
    }

    private void setLockState(boolean z11) {
        KeyButton keyButton = this.f24638p;
        if (keyButton != null) {
            Rime.setOption(keyButton.getKey().m166867b().m166833n(), z11);
            this.f24638p.m28729d();
        }
    }

    private void setSymbolBackground(C33335b c33335b) {
        if (this.f24616a != null) {
            this.f24626d.setBackgroundColor(c33335b.f127856l);
            this.f24627e.setRadius(c33335b.f127853i);
            this.f24627e.setColor(this.f24616a.f149889s);
            this.f24627e.m28731a();
        }
    }

    @Override // com.chaoxing.input.ime.symbol.SymbolAdapter.InterfaceC7630a
    /* renamed from: a */
    public void mo28695a(C41253b c41253b) {
        InterfaceC41255d interfaceC41255d = this.f24639q;
        if (interfaceC41255d != null) {
            interfaceC41255d.mo28747e(c41253b.m166867b());
        }
        if (this.f24637o) {
            return;
        }
        C7636j.m28743l().m28748g(this.f24616a);
    }

    @Override // com.chaoxing.input.ime.symbol.CategoryAdapter.InterfaceC7628b
    /* renamed from: b */
    public void mo28696b(C33335b c33335b) {
        if ((c33335b.f127847c == 0) != Rime.isEnAsciiMode()) {
            Rime.toggleOption("ascii_mode");
        }
        m28703l(c33335b);
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: d */
    public void mo28690d() {
        boolean z11 = !this.f24636n;
        this.f24636n = z11;
        this.f24635m.m28720r(z11);
    }

    /* renamed from: f */
    public final KeyButton m28697f(int i11) {
        return i11 == 0 ? this.f24628f : i11 == 1 ? this.f24629g : i11 == 2 ? this.f24630h : i11 == 3 ? this.f24631i : this.f24632j;
    }

    /* renamed from: j */
    public final void m28701j() {
        int iFindFirstVisibleItemPosition = ((GridLayoutManager) this.f24626d.getLayoutManager()).findFirstVisibleItemPosition() / 4;
        int itemCount = (this.f24635m.getItemCount() / 4) + 1;
        int i11 = iFindFirstVisibleItemPosition + 5;
        if (i11 <= itemCount) {
            itemCount = i11;
        }
        this.f24634l.scrollToPositionWithOffset(((itemCount - 1) * 4) + 1, 0);
    }

    /* renamed from: k */
    public final void m28702k() {
        int iFindLastVisibleItemPosition = (((GridLayoutManager) this.f24626d.getLayoutManager()).findLastVisibleItemPosition() / 4) - 7;
        if (iFindLastVisibleItemPosition < 1) {
            iFindLastVisibleItemPosition = 0;
        }
        this.f24634l.scrollToPositionWithOffset((iFindLastVisibleItemPosition * 4) + 1, 0);
    }

    /* renamed from: m */
    public final void m28704m() {
        List<C33335b> list;
        C41254c c41254c = this.f24616a;
        if (c41254c == null || c41254c.m166930i() == null || (list = this.f24616a.m166930i().f127867f) == null || list.isEmpty()) {
            return;
        }
        int i11 = 0;
        while (i11 < list.size()) {
            list.get(i11).m135130g(i11 == 0);
            i11++;
        }
        m28703l(list.get(0));
    }

    /* renamed from: n */
    public final void m28705n(List<C41253b> list, float f11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            C41253b c41253b = list.get(i11);
            KeyButton keyButtonM28697f = m28697f(i11);
            if (m28699h(c41253b)) {
                this.f24638p = keyButtonM28697f;
            }
            keyButtonM28697f.m28728c(c41253b, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        C41254c c41254c = this.f24616a;
        int iM166937p = c41254c != null ? c41254c.m166937p() : getPaddingLeft();
        C41254c c41254c2 = this.f24616a;
        int iM166939r = c41254c2 != null ? c41254c2.m166939r() : getPaddingTop();
        C41254c c41254c3 = this.f24616a;
        int iM166938q = c41254c3 != null ? c41254c3.m166938q() : getPaddingRight();
        C41254c c41254c4 = this.f24616a;
        int iM166936o = c41254c4 != null ? c41254c4.m166936o() : getPaddingBottom();
        C41254c c41254c5 = this.f24616a;
        int iM166929h = c41254c5 != null ? c41254c5.m166929h() : 0;
        C41254c c41254c6 = this.f24616a;
        int iM166944w = c41254c6 != null ? c41254c6.m166944w() : 0;
        C41254c c41254c7 = this.f24616a;
        float f11 = c41254c7 != null ? c41254c7.f149887q : 0.0f;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            RecyclerView recyclerView = this.f24624b;
            if (childAt == recyclerView) {
                childAt.layout(iM166937p, iM166939r, childAt.getMeasuredWidth() + iM166937p, childAt.getMeasuredHeight() + iM166939r);
            } else if (childAt == this.f24625c) {
                childAt.layout(iM166937p + iM166929h + recyclerView.getMeasuredWidth(), iM166939r, i13 - iM166938q, childAt.getMeasuredHeight() + iM166939r);
            } else if (childAt instanceof KeyButton) {
                int measuredWidth = (int) ((iM166937p + ((i15 - 2) * ((childAt.getMeasuredWidth() + iM166929h) - f11))) - ((i15 - 1) * f11));
                childAt.layout(measuredWidth, (int) (((this.f24624b.getMeasuredHeight() + iM166939r) + iM166944w) - f11), childAt.getMeasuredWidth() + measuredWidth, (int) ((i14 - iM166936o) + f11));
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        C41254c c41254c = this.f24616a;
        if (c41254c == null) {
            setMeasuredDimension(getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
            return;
        }
        int iM166937p = c41254c.m166937p();
        int iM166938q = this.f24616a.m166938q();
        int iM166929h = this.f24616a.m166929h();
        int iM166944w = this.f24616a.m166944w();
        float f11 = this.f24616a.f149887q;
        int size = View.MeasureSpec.getSize(i11);
        int i13 = (size - iM166937p) - iM166938q;
        int i14 = (i13 - (iM166929h * 4)) / 5;
        int iM166928g = (this.f24616a.m166928g() - iM166944w) / 5;
        int i15 = iM166928g * 4;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt == this.f24624b) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
            } else if (childAt == this.f24625c) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec((i13 - i14) - iM166929h, 1073741824), View.MeasureSpec.makeMeasureSpec(i15, 1073741824));
            } else if (childAt instanceof KeyButton) {
                float f12 = 2.0f * f11;
                childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (i14 + f12), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (iM166928g + f12), 1073741824));
            }
        }
        setMeasuredDimension(size, this.f24616a.m166942u());
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setKeyboard(C41254c c41254c) throws IOException {
        this.f24616a = c41254c;
        this.f24638p = null;
        m28705n(c41254c.m166931j(), c41254c.f149887q);
        setCategory(c41254c);
        setBackground(this.f24616a.f149888r);
        m28704m();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setOnKeyboardActionListener(InterfaceC41255d interfaceC41255d) {
        this.f24639q = interfaceC41255d;
    }

    private void setCategory(C41254c c41254c) {
        C33336c c33336cM166930i = c41254c.m166930i();
        this.f24633k.m28710p(c41254c.m166930i());
        this.f24624b.setBackground(C35138d.m139334e(c33336cM166930i.f127863b).m139338b(c33336cM166930i.f127866e));
    }

    /* renamed from: g */
    public final void m28698g() {
        View.inflate(getContext(), C7611R.layout.cinput_view_keyboard_symbol, this);
        this.f24624b = (RecyclerView) findViewById(C7611R.id.rv_category);
        this.f24625c = (RelativeLayout) findViewById(C7611R.id.rl_symbol_container);
        this.f24626d = (RecyclerView) findViewById(C7611R.id.rv_symbol);
        this.f24627e = (OverlayView) findViewById(C7611R.id.overlay_symbol);
        this.f24628f = (KeyButton) findViewById(C7611R.id.f24570kb);
        this.f24629g = (KeyButton) findViewById(C7611R.id.kb2);
        this.f24630h = (KeyButton) findViewById(C7611R.id.kb3);
        this.f24631i = (KeyButton) findViewById(C7611R.id.kb4);
        this.f24632j = (KeyButton) findViewById(C7611R.id.kb5);
        this.f24624b.setLayoutManager(new LinearLayoutManager(getContext()));
        CategoryAdapter categoryAdapter = new CategoryAdapter();
        this.f24633k = categoryAdapter;
        this.f24624b.setAdapter(categoryAdapter);
        this.f24626d.addItemDecoration(new GridItemDecoration("#E5E5E5", C35137c.m139326a(getContext(), 0.5f)));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        this.f24634l = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.f24640r);
        this.f24626d.setLayoutManager(this.f24634l);
        SymbolAdapter symbolAdapter = new SymbolAdapter();
        this.f24635m = symbolAdapter;
        this.f24626d.setAdapter(symbolAdapter);
        this.f24633k.m28711q(this);
        this.f24635m.m28719q(this);
        this.f24628f.setOnClickListener(this);
        this.f24629g.setOnClickListener(this);
        this.f24630h.setOnClickListener(this);
        this.f24631i.setOnClickListener(this);
        this.f24632j.setOnClickListener(this);
    }

    /* renamed from: i */
    public final void m28700i(View view, C41253b c41253b) {
        C41252a c41252aM166867b = c41253b.m166867b();
        if (c41252aM166867b != null) {
            if (c41252aM166867b.m166823c() == Keycode.Eisu_toggle.ordinal()) {
                C7636j.m28743l().m28760t(c41252aM166867b);
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.Page_Down.ordinal()) {
                m28701j();
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.Page_Up.ordinal()) {
                m28702k();
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.BackSpace.ordinal()) {
                InterfaceC41255d interfaceC41255d = this.f24639q;
                if (interfaceC41255d != null) {
                    interfaceC41255d.mo28747e(c41252aM166867b);
                    return;
                }
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.Mode_switch.ordinal()) {
                boolean z11 = !this.f24637o;
                this.f24637o = z11;
                setLockState(z11);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C41253b key;
        NBSActionInstrumentation.onClickEventEnter(view);
        if ((view instanceof KeyButton) && (key = ((KeyButton) view).getKey()) != null) {
            m28700i(view, key);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public KeyboardSymbolView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24640r = new C7625a();
        setClickable(true);
        m28698g();
    }

    public KeyboardSymbolView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24640r = new C7625a();
        setClickable(true);
        m28698g();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setPopupParent(View view) {
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: c */
    public void mo28689c() {
    }
}
