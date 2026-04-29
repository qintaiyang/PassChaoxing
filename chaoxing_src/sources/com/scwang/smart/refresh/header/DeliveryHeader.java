package com.scwang.smart.refresh.header;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;
import w10.C41104b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DeliveryHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: p */
    public static String[] f114030p = {"m114,329 5,2 16,28h-1zM2,144.5c-4,-77 50,-122 96,-135 6,0 7.1,.2 13,3.5v4.5C63,55.1 56,97.1 43,154.5 37.6,195 16,191 2,144.5Z", "m134,359 -1,-27h2.6l-1,26zm-24,-34.6c0,-1 -2,-3.6 -4.5,-6C88,300 7,218.5 2,144.5c18,43.6 33,45 41,10 0,-71 34,-125.5 68,-137 2,3 4,4.5 8,7.5C97,91 96.5,109.4 95.5,175.4 86.5,205 58,208.5 43,154.5c14,64 32,101.6 60.6,147 6,8 15.4,18.5 15.4,29.5 -3.8,-1.3 -8.27988,-2.8 -9,-6.6zM98.5,9.5c4.6,-1.5 18,-4.6 34,-5 1,1 1,2 1,3 -9,1 -16,3 -22,6 -2.5,-1 -8,-3 -13,-4z", "m119,331c-1,-7.6 -4,-12 -6.5,-16 -37,-55 -64,-98.9 -69.5,-160.5 20,46 41.5,48.5 52.5,20.9C93.5,122.9 87,84 119,25l31,-.1c40,60.5 25.2,136.5 22.2,150.1 -14,53 -66.7,33.4 -76.7,.4 11.5,50.5 19.7,89.1 29.7,136.1 4,10 4.2,10.1 5,21.5 -3,0 -8,-1 -11,-2z", "m172,174.5c5,-51.6 -2,-106 -22,-149.6 2.5,-3 3,-4 6.6,-6 48,22.5 77.5,63 69,140 -24.8,55.8 -48.1,39.2703 -53.6,15.6zM154.6,14C148,11 142.4,9 133,7c0,-1 -.5,-1.5 -.5,-2.5 16,0 31.5,3.5 40.9,6.5C167.9,11 158.6,12 154.6,14Z", "m134,359 15,-28 2,-1 -16,29zm7,-26c0,-12 2,-14.4 4,-21.9 12,-47 16,-77.5 27,-137 12,38.5 37.1,22.9 53.6,-15.2 -4,54 -44.6,120.2 -69.6,154.2 -6,9.5 -7.4,16.9 -5,16.9 -2.4,1.4 -6.5,2.4 -10,3z", "m225.6,159c1.6,-52 -22,-117 -69,-140 -1.5,-2 -1.6,-2 -2,-5 4,-3 9,-5 15,-4 48.6,10 103,67 96.6,132 -10,46 -35.5,52 -40.6,17z", "m156,313.1c33,-59 54.6,-86.2 69.6,-154.2 12,38 28.9,22.1 40.5,-16.9 -2,50.6 -43,113 -99.6,171 -4.6,5 -8,9 -8,10 0,2 -3.5,5 -7,7 -4.6,1 1.5,-13.9 4.5,-16.9z", "m130,333c-.5,-11.5 -1.4,-12 -5,-22 -11,-30 -23.5,-89.1 -29.5,-135.6 16.5,39 59.5,33.1 76.5,-.9 -6,59 -11,88.5 -27,139 -2,7 -3,11.6 -4,19.5 -3,.5 -6.5,.5 -11,0zM119,25c-3.5,-1 -7,-3.5 -8,-7.5V13c2.5,-4.5 14.5,-6 22,-6 5,0 15,1 21,6 2,1.6 3.2,3.9 2.6,5.9 -1,3 -4,5 -6.6,6 -14.8,4.2 -31.0,.1 -31,.1z"};

    /* renamed from: q */
    public static int[] f114031q = {-7151637, -9580311, -11549721, -13650202, -14308898, -15619100, -15819816, -12535839};

    /* renamed from: r */
    public static String[] f114032r = {"M63,0A22.6,22 0,0 0,42 14,17 17,0 0,0 30.9,10 17,17 0,0 0,13.7 26,9 9,0 0,0 9,24 9,9 0,0 0,0 32h99a8,8 0,0 0,0 -.6,8 8,0 0,0 -8,-8 8,8 0,0 0,-6 2.6,22.6 22,0 0,0 0,-3.6A22.6,22 0,0 0,63 0Z"};

    /* renamed from: s */
    public static int[] f114033s = {-1};

    /* renamed from: t */
    public static String[] f114034t = {"M0,17.5 L3,30 2.9,76 47.5,93 92.8,76V30L95,18 47,.5Z", "M3,30 L48,46 47.5,93 2.9,76ZM0,17.5 L48,35 48,46 0,29Z", "m56.5,18c0,2 -3.8,3.8 -8.5,3.8 -4.7,0 -8.5,-1.7 -8.5,-3.8 0,-2 3.8,-3.8 8.5,-3.8 4.7,0 8.5,1.7 8.5,3.8zM3,30 L3,34.7l44.7,17 0,-5z", "M48,35 L47.5,93 92.8,76V30l2,-.8 0,-10.9z", "M82.6,80 L92.8,62 92.8,76ZM47.6,80 L60,88 47.5,93ZM48,46 L92.8,30 92.8,34 48,51.6Z"};

    /* renamed from: u */
    public static int[] f114035u = {-478905, -878788, -1212368, -81839, -545463};

    /* renamed from: d */
    public int f114036d;

    /* renamed from: e */
    public int f114037e;

    /* renamed from: f */
    public int f114038f;

    /* renamed from: g */
    public int f114039g;

    /* renamed from: h */
    public int f114040h;

    /* renamed from: i */
    public int f114041i;

    /* renamed from: j */
    public float f114042j;

    /* renamed from: k */
    public RefreshState f114043k;

    /* renamed from: l */
    public Drawable f114044l;

    /* renamed from: m */
    public Drawable f114045m;

    /* renamed from: n */
    public Drawable f114046n;

    /* renamed from: o */
    public InterfaceC32702f f114047o;

    public DeliveryHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            int i11 = iArr[0];
            this.f114041i = i11;
            InterfaceC32702f interfaceC32702f = this.f114047o;
            if (interfaceC32702f != null) {
                interfaceC32702f.mo121913n(this, i11);
            }
            if (iArr.length > 1) {
                Drawable drawable = this.f114044l;
                if (drawable instanceof C41104b) {
                    ((C41104b) drawable).m166194f(iArr[1]);
                }
            }
        }
    }

    public DeliveryHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114531b = C32953b.f126974f;
        setMinimumHeight(InterpolatorC35245b.m140257c(150.0f));
        C41104b c41104b = new C41104b();
        if (!c41104b.m166195g(f114032r)) {
            c41104b.m166191c(0, 0, 99, 32);
        }
        c41104b.m166194f(f114033s);
        c41104b.m166196h(InterpolatorC35245b.m140257c(20.0f));
        C41104b c41104b2 = new C41104b();
        if (!c41104b2.m166195g(f114030p)) {
            c41104b2.m166191c(2, 4, 265, 355);
        }
        c41104b2.m166194f(f114031q);
        c41104b2.m166197i(InterpolatorC35245b.m140257c(200.0f));
        C41104b c41104b3 = new C41104b();
        if (!c41104b3.m166195g(f114034t)) {
            c41104b3.m166191c(0, 1, 95, 92);
        }
        c41104b3.m166194f(f114035u);
        c41104b3.m166197i(InterpolatorC35245b.m140257c(50.0f));
        this.f114046n = c41104b3;
        this.f114044l = c41104b;
        this.f114045m = c41104b2;
        if (isInEditMode()) {
            this.f114043k = RefreshState.Refreshing;
            this.f114042j = 100.0f;
            this.f114036d = (int) (this.f114044l.getBounds().width() * 3.5f);
            this.f114037e = (int) (this.f114044l.getBounds().width() * 0.5f);
            this.f114038f = (int) (this.f114044l.getBounds().width() * 2.0f);
        }
    }

    /* renamed from: b */
    public void m121709b(int i11) {
        this.f114036d += InterpolatorC35245b.m140257c(9.0f);
        this.f114037e += InterpolatorC35245b.m140257c(5.0f);
        this.f114038f += InterpolatorC35245b.m140257c(12.0f);
        int iWidth = this.f114044l.getBounds().width();
        int i12 = i11 + iWidth;
        if (this.f114036d > i12) {
            this.f114036d = -iWidth;
        }
        if (this.f114037e > i12) {
            this.f114037e = -iWidth;
        }
        if (this.f114038f > i12) {
            this.f114038f = -iWidth;
        }
        this.f114042j += 0.1f;
        invalidate();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114047o = interfaceC32702f;
        this.f114040h = i11;
        int i13 = this.f114041i;
        if (i13 != 0) {
            interfaceC32702f.mo121913n(this, i13);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.f114043k = refreshState2;
        if (refreshState2 == RefreshState.None) {
            this.f114042j = 0.0f;
            int i11 = -this.f114044l.getBounds().width();
            this.f114038f = i11;
            this.f114037e = i11;
            this.f114036d = i11;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f114039g = i11;
        if (this.f114043k != RefreshState.Refreshing) {
            this.f114046n.setAlpha((int) ((1.0f - Math.max(0.0f, f11 - 1.0f)) * 255.0f));
        }
        invalidate();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114043k = RefreshState.Refreshing;
        this.f114046n.setAlpha(255);
        invalidate();
    }

    /* renamed from: l */
    public void m121710l(Canvas canvas, int i11, int i12, int i13) {
        int i14 = this.f114040h;
        this.f114046n.getBounds().offsetTo((i11 / 2) - (this.f114046n.getBounds().width() / 2), ((((i12 - (i14 / 2)) + i13) + ((i14 / 2) - this.f114046n.getBounds().height())) - Math.min((this.f114040h / 2) - this.f114046n.getBounds().height(), InterpolatorC35245b.m140257c(this.f114042j * 100.0f))) - (this.f114046n.getBounds().height() / 4));
        this.f114046n.draw(canvas);
    }

    /* renamed from: m */
    public void m121711m(Canvas canvas, int i11) {
        RefreshState refreshState = this.f114043k;
        if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.RefreshFinish) {
            this.f114044l.getBounds().offsetTo(this.f114036d, this.f114040h / 3);
            this.f114044l.draw(canvas);
            this.f114044l.getBounds().offsetTo(this.f114037e, this.f114040h / 2);
            this.f114044l.draw(canvas);
            this.f114044l.getBounds().offsetTo(this.f114038f, (this.f114040h * 2) / 3);
            this.f114044l.draw(canvas);
            canvas.rotate(((float) Math.sin(this.f114042j / 2.0f)) * 5.0f, i11 / 2.0f, (this.f114040h / 2.0f) - this.f114045m.getBounds().height());
            m121709b(i11);
        }
    }

    /* renamed from: n */
    public void m121712n(Canvas canvas, int i11, int i12, int i13) {
        RefreshState refreshState = this.f114043k;
        if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.RefreshFinish) {
            Rect bounds = this.f114045m.getBounds();
            int i14 = this.f114040h;
            this.f114045m.getBounds().offsetTo((i11 / 2) - (bounds.width() / 2), ((((i12 - (i14 / 2)) + i13) - i14) + Math.min(i14, InterpolatorC35245b.m140257c(this.f114042j * 100.0f))) - bounds.height());
            this.f114045m.draw(canvas);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        mo121652k(interfaceC32703g, i11, i12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z11;
        int width = getWidth();
        int i11 = this.f114039g;
        int saveCount = canvas.getSaveCount();
        InterfaceC32702f interfaceC32702f = this.f114047o;
        if (interfaceC32702f != null && equals(interfaceC32702f.mo121902c().getRefreshFooter())) {
            z11 = true;
        } else {
            z11 = false;
        }
        canvas.save();
        if (z11) {
            canvas.translate(0.0f, getHeight() - this.f114039g);
        }
        int iSin = (int) ((this.f114040h / 13) * Math.sin(this.f114042j));
        m121711m(canvas, width);
        m121710l(canvas, width, i11, iSin);
        m121712n(canvas, width, i11, iSin);
        canvas.restoreToCount(saveCount);
        super.dispatchDraw(canvas);
    }
}
