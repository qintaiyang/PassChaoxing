package me.kareluo.p767ui;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import me.kareluo.p767ui.OptionMenuView;
import t70.C40223b;
import t70.C40224c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: me.kareluo.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37741a extends C40224c implements OptionMenuView.InterfaceC37738a {

    /* renamed from: h */
    public PopLayout f139220h;

    /* renamed from: i */
    public OptionMenuView f139221i;

    /* renamed from: j */
    public PopVerticalScrollView f139222j;

    /* renamed from: k */
    public PopHorizontalScrollView f139223k;

    /* renamed from: l */
    public OptionMenuView.InterfaceC37738a f139224l;

    public C37741a(Context context) {
        this(context, 0);
    }

    /* renamed from: v */
    public final ViewGroup m155252v(int i11) {
        if (i11 == 0) {
            if (this.f139223k == null) {
                PopHorizontalScrollView popHorizontalScrollView = new PopHorizontalScrollView(m163427d());
                this.f139223k = popHorizontalScrollView;
                popHorizontalScrollView.setHorizontalScrollBarEnabled(false);
                this.f139223k.setVerticalScrollBarEnabled(false);
            }
            return this.f139223k;
        }
        if (this.f139222j == null) {
            PopVerticalScrollView popVerticalScrollView = new PopVerticalScrollView(m163427d());
            this.f139222j = popVerticalScrollView;
            popVerticalScrollView.setHorizontalScrollBarEnabled(false);
            this.f139222j.setVerticalScrollBarEnabled(false);
        }
        return this.f139222j;
    }

    public C37741a(Context context, int i11) {
        super(context);
        OptionMenuView optionMenuView = new OptionMenuView(context, i11);
        this.f139221i = optionMenuView;
        optionMenuView.setOnOptionMenuClickListener(this);
        this.f139220h = new PopLayout(context);
        ViewGroup viewGroupM155252v = m155252v(this.f139221i.getOrientation());
        viewGroupM155252v.addView(this.f139221i);
        this.f139220h.addView(viewGroupM155252v);
        setContentView(this.f139220h);
    }

    @Override // me.kareluo.p767ui.OptionMenuView.InterfaceC37738a
    /* renamed from: a */
    public boolean mo155237a(int i11, C40223b c40223b) {
        OptionMenuView.InterfaceC37738a interfaceC37738a = this.f139224l;
        if (interfaceC37738a == null || !interfaceC37738a.mo155237a(i11, c40223b)) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // t70.C40224c
    /* renamed from: m */
    public void mo155243m(View view, Rect rect, Point point) {
        this.f139221i.m155235f();
        super.mo155243m(view, rect, point);
    }

    @Override // t70.C40224c
    /* renamed from: n */
    public void mo155244n(View view, Point point, int i11, int i12) {
        this.f139220h.setSiteMode(0);
        this.f139220h.setOffset(point.x - i11);
        super.mo155244n(view, point, i11, i12);
    }

    @Override // t70.C40224c
    /* renamed from: o */
    public void mo155245o(View view, Point point, int i11, int i12) {
        this.f139220h.setSiteMode(2);
        this.f139220h.setOffset((-point.y) - i12);
        super.mo155245o(view, point, i11, i12);
    }

    @Override // t70.C40224c
    /* renamed from: p */
    public void mo155246p(View view, Point point, int i11, int i12) {
        this.f139220h.setSiteMode(1);
        this.f139220h.setOffset((-point.y) - i12);
        super.mo155246p(view, point, i11, i12);
    }

    @Override // t70.C40224c
    /* renamed from: q */
    public void mo155247q(View view, Point point, int i11, int i12) {
        this.f139220h.setSiteMode(3);
        this.f139220h.setOffset(point.x - i11);
        super.mo155247q(view, point, i11, i12);
    }

    /* renamed from: r */
    public List<C40223b> m155248r() {
        return this.f139221i.getOptionMenus();
    }

    @Deprecated
    /* renamed from: s */
    public OptionMenuView m155249s() {
        return this.f139221i;
    }

    /* renamed from: t */
    public int m155250t() {
        return this.f139221i.getOrientation();
    }

    @Deprecated
    /* renamed from: u */
    public PopLayout m155251u() {
        return this.f139220h;
    }

    /* renamed from: w */
    public void m155253w(int i11, Menu menu) {
        this.f139221i.m155232c(i11, menu);
        m163429f();
    }

    /* renamed from: x */
    public void m155254x(List<C40223b> list) {
        this.f139221i.setOptionMenus(list);
        m163429f();
    }

    /* renamed from: y */
    public void m155255y(OptionMenuView.InterfaceC37738a interfaceC37738a) {
        this.f139224l = interfaceC37738a;
    }

    /* renamed from: z */
    public void m155256z(int i11) {
        this.f139221i.setOrientation(i11);
        m163429f();
    }

    public C37741a(Context context, int i11, Menu menu) {
        this(context);
        m155253w(i11, menu);
    }
}
