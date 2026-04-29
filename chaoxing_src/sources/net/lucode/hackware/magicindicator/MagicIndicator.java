package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import g80.InterfaceC33284a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: a */
    public InterfaceC33284a f140075a;

    public MagicIndicator(Context context) {
        super(context);
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public void m156236a(int i11) {
        InterfaceC33284a interfaceC33284a = this.f140075a;
        if (interfaceC33284a != null) {
            interfaceC33284a.onPageScrollStateChanged(i11);
        }
    }

    /* renamed from: b */
    public void m156237b(int i11, float f11, int i12) {
        InterfaceC33284a interfaceC33284a = this.f140075a;
        if (interfaceC33284a != null) {
            interfaceC33284a.onPageScrolled(i11, f11, i12);
        }
    }

    /* renamed from: c */
    public void m156238c(int i11) {
        InterfaceC33284a interfaceC33284a = this.f140075a;
        if (interfaceC33284a != null) {
            interfaceC33284a.onPageSelected(i11);
        }
    }

    public InterfaceC33284a getNavigator() {
        return this.f140075a;
    }

    public void setNavigator(InterfaceC33284a interfaceC33284a) {
        InterfaceC33284a interfaceC33284a2 = this.f140075a;
        if (interfaceC33284a2 == interfaceC33284a) {
            return;
        }
        if (interfaceC33284a2 != null) {
            interfaceC33284a2.mo135069f();
        }
        this.f140075a = interfaceC33284a;
        removeAllViews();
        if (this.f140075a instanceof View) {
            addView((View) this.f140075a, new FrameLayout.LayoutParams(-1, -1));
            this.f140075a.mo135068e();
        }
    }
}
