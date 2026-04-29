package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import i80.InterfaceC33878b;
import i80.InterfaceC33880d;
import k80.C35286a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BadgePagerTitleView extends FrameLayout implements InterfaceC33878b {

    /* renamed from: a */
    public InterfaceC33880d f140177a;

    /* renamed from: b */
    public View f140178b;

    /* renamed from: c */
    public boolean f140179c;

    /* renamed from: d */
    public C35286a f140180d;

    /* renamed from: e */
    public C35286a f140181e;

    @Override // i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int i11, int i12, float f11, boolean z11) {
        InterfaceC33880d interfaceC33880d = this.f140177a;
        if (interfaceC33880d != null) {
            interfaceC33880d.mo27499a(i11, i12, f11, z11);
        }
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int i11, int i12) {
        InterfaceC33880d interfaceC33880d = this.f140177a;
        if (interfaceC33880d != null) {
            interfaceC33880d.mo79948b(i11, i12);
        }
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int i11, int i12) {
        InterfaceC33880d interfaceC33880d = this.f140177a;
        if (interfaceC33880d != null) {
            interfaceC33880d.mo79949c(i11, i12);
        }
        if (this.f140179c) {
            setBadgeView(null);
        }
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int i11, int i12, float f11, boolean z11) {
        InterfaceC33880d interfaceC33880d = this.f140177a;
        if (interfaceC33880d != null) {
            interfaceC33880d.mo27500d(i11, i12, f11, z11);
        }
    }

    /* renamed from: e */
    public boolean m156275e() {
        return this.f140179c;
    }

    public View getBadgeView() {
        return this.f140178b;
    }

    @Override // i80.InterfaceC33878b
    public int getContentBottom() {
        InterfaceC33880d interfaceC33880d = this.f140177a;
        return interfaceC33880d instanceof InterfaceC33878b ? ((InterfaceC33878b) interfaceC33880d).getContentBottom() : getBottom();
    }

    @Override // i80.InterfaceC33878b
    public int getContentLeft() {
        return this.f140177a instanceof InterfaceC33878b ? getLeft() + ((InterfaceC33878b) this.f140177a).getContentLeft() : getLeft();
    }

    @Override // i80.InterfaceC33878b
    public int getContentRight() {
        return this.f140177a instanceof InterfaceC33878b ? getLeft() + ((InterfaceC33878b) this.f140177a).getContentRight() : getRight();
    }

    @Override // i80.InterfaceC33878b
    public int getContentTop() {
        InterfaceC33880d interfaceC33880d = this.f140177a;
        return interfaceC33880d instanceof InterfaceC33878b ? ((InterfaceC33878b) interfaceC33880d).getContentTop() : getTop();
    }

    public InterfaceC33880d getInnerPagerTitleView() {
        return this.f140177a;
    }

    public C35286a getXBadgeRule() {
        return this.f140180d;
    }

    public C35286a getYBadgeRule() {
        return this.f140181e;
    }

    public void setAutoCancelBadge(boolean z11) {
        this.f140179c = z11;
    }

    public void setBadgeView(View view) {
        if (this.f140178b == view) {
            return;
        }
        this.f140178b = view;
        removeAllViews();
        if (this.f140177a instanceof View) {
            addView((View) this.f140177a, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f140178b != null) {
            addView(this.f140178b, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setInnerPagerTitleView(InterfaceC33880d interfaceC33880d) {
        if (this.f140177a == interfaceC33880d) {
            return;
        }
        this.f140177a = interfaceC33880d;
        removeAllViews();
        if (this.f140177a instanceof View) {
            addView((View) this.f140177a, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f140178b != null) {
            addView(this.f140178b, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setXBadgeRule(C35286a c35286a) {
        BadgeAnchor badgeAnchorM140436a;
        if (c35286a != null && (badgeAnchorM140436a = c35286a.m140436a()) != BadgeAnchor.LEFT && badgeAnchorM140436a != BadgeAnchor.RIGHT && badgeAnchorM140436a != BadgeAnchor.CONTENT_LEFT && badgeAnchorM140436a != BadgeAnchor.CONTENT_RIGHT && badgeAnchorM140436a != BadgeAnchor.CENTER_X && badgeAnchorM140436a != BadgeAnchor.LEFT_EDGE_CENTER_X && badgeAnchorM140436a != BadgeAnchor.RIGHT_EDGE_CENTER_X) {
            throw new IllegalArgumentException("x badge rule is wrong.");
        }
        this.f140180d = c35286a;
    }

    public void setYBadgeRule(C35286a c35286a) {
        BadgeAnchor badgeAnchorM140436a;
        if (c35286a != null && (badgeAnchorM140436a = c35286a.m140436a()) != BadgeAnchor.TOP && badgeAnchorM140436a != BadgeAnchor.BOTTOM && badgeAnchorM140436a != BadgeAnchor.CONTENT_TOP && badgeAnchorM140436a != BadgeAnchor.CONTENT_BOTTOM && badgeAnchorM140436a != BadgeAnchor.CENTER_Y && badgeAnchorM140436a != BadgeAnchor.TOP_EDGE_CENTER_Y && badgeAnchorM140436a != BadgeAnchor.BOTTOM_EDGE_CENTER_Y) {
            throw new IllegalArgumentException("y badge rule is wrong.");
        }
        this.f140181e = c35286a;
    }

    public BadgePagerTitleView(Context context) {
        super(context);
        this.f140179c = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        Object obj = this.f140177a;
        if ((obj instanceof View) && this.f140178b != null) {
            int[] iArr = new int[14];
            View view = (View) obj;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            InterfaceC33880d interfaceC33880d = this.f140177a;
            if (interfaceC33880d instanceof InterfaceC33878b) {
                InterfaceC33878b interfaceC33878b = (InterfaceC33878b) interfaceC33880d;
                iArr[4] = interfaceC33878b.getContentLeft();
                iArr[5] = interfaceC33878b.getContentTop();
                iArr[6] = interfaceC33878b.getContentRight();
                iArr[7] = interfaceC33878b.getContentBottom();
            } else {
                for (int i15 = 4; i15 < 8; i15++) {
                    iArr[i15] = iArr[i15 - 4];
                }
            }
            iArr[8] = view.getWidth() / 2;
            iArr[9] = view.getHeight() / 2;
            iArr[10] = iArr[4] / 2;
            iArr[11] = iArr[5] / 2;
            int i16 = iArr[6];
            iArr[12] = i16 + ((iArr[2] - i16) / 2);
            int i17 = iArr[7];
            iArr[13] = i17 + ((iArr[3] - i17) / 2);
            C35286a c35286a = this.f140180d;
            if (c35286a != null) {
                int iM140437b = iArr[c35286a.m140436a().ordinal()] + this.f140180d.m140437b();
                View view2 = this.f140178b;
                view2.offsetLeftAndRight(iM140437b - view2.getLeft());
            }
            C35286a c35286a2 = this.f140181e;
            if (c35286a2 != null) {
                int iM140437b2 = iArr[c35286a2.m140436a().ordinal()] + this.f140181e.m140437b();
                View view3 = this.f140178b;
                view3.offsetTopAndBottom(iM140437b2 - view3.getTop());
            }
        }
    }
}
