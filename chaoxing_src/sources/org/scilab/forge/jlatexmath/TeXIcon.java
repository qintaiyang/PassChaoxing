package org.scilab.forge.jlatexmath;

import a90.InterfaceC0116a;
import w80.C41157c;
import w80.C41164j;
import w80.C41165k;
import w80.InterfaceC41158d;
import w80.InterfaceC41160f;
import w80.InterfaceC41161g;
import y80.C41612a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TeXIcon implements InterfaceC0116a {
    private static final C41157c defaultColor = new C41157c(0, 0, 0);
    public static float defaultSize = -1.0f;
    public static float magFactor = 0.0f;
    private Box box;

    /* renamed from: fg */
    private C41157c f141557fg;
    private C41164j insets;
    public boolean isColored;
    private final float size;

    public TeXIcon(Box box, float f11) {
        this(box, f11, false);
    }

    public void setInsets(C41164j c41164j, boolean z11) {
        this.insets = c41164j;
        if (z11) {
            return;
        }
        int i11 = c41164j.f149469a;
        float f11 = this.size;
        c41164j.f149469a = i11 + ((int) (f11 * 0.18f));
        c41164j.f149471c += (int) (f11 * 0.18f);
        c41164j.f149470b += (int) (f11 * 0.18f);
        c41164j.f149472d += (int) (f11 * 0.18f);
    }

    public TeXIcon(Box box, float f11, boolean z11) {
        this.insets = new C41164j(0, 0, 0, 0);
        this.f141557fg = null;
        this.isColored = false;
        this.box = box;
        float f12 = defaultSize;
        f11 = f12 != -1.0f ? f12 : f11;
        float f13 = magFactor;
        if (f13 != 0.0f) {
            this.size = Math.abs(f13) * f11;
        } else {
            this.size = f11;
        }
        if (z11) {
            return;
        }
        C41164j c41164j = this.insets;
        int i11 = (int) (f11 * 0.18f);
        c41164j.f149469a += i11;
        c41164j.f149471c += i11;
        c41164j.f149470b += i11;
        c41164j.f149472d += i11;
    }

    public float getBaseLine() {
        double height = (this.box.getHeight() * this.size) + 0.99d + this.insets.f149469a;
        double height2 = ((this.box.getHeight() + this.box.getDepth()) * this.size) + 0.99d;
        C41164j c41164j = this.insets;
        return (float) (height / ((height2 + c41164j.f149469a) + c41164j.f149471c));
    }

    public Box getBox() {
        return this.box;
    }

    public int getIconDepth() {
        return (int) ((this.box.getDepth() * this.size) + 0.99d + this.insets.f149471c);
    }

    @Override // a90.InterfaceC0116a
    public int getIconHeight() {
        return ((int) ((this.box.getHeight() * this.size) + 0.99d + this.insets.f149469a)) + ((int) ((this.box.getDepth() * this.size) + 0.99d + this.insets.f149471c));
    }

    @Override // a90.InterfaceC0116a
    public int getIconWidth() {
        double width = (this.box.getWidth() * this.size) + 0.99d;
        C41164j c41164j = this.insets;
        return (int) (width + c41164j.f149470b + c41164j.f149472d);
    }

    public C41164j getInsets() {
        return this.insets;
    }

    public float getTrueIconDepth() {
        return this.box.getDepth() * this.size;
    }

    public float getTrueIconHeight() {
        return (this.box.getHeight() + this.box.getDepth()) * this.size;
    }

    public float getTrueIconWidth() {
        return this.box.getWidth() * this.size;
    }

    @Override // a90.InterfaceC0116a
    public void paintIcon(InterfaceC41158d interfaceC41158d, InterfaceC41161g interfaceC41161g, int i11, int i12) {
        InterfaceC41160f interfaceC41160f = (InterfaceC41160f) interfaceC41161g;
        C41165k c41165kMo166528u = interfaceC41160f.mo166528u();
        C41612a c41612aMo166519l = interfaceC41160f.mo166519l();
        C41157c c41157cMo166508a = interfaceC41160f.mo166508a();
        interfaceC41160f.mo166510c(C41165k.f149475c, C41165k.f149478f);
        interfaceC41160f.mo166510c(C41165k.f149476d, C41165k.f149473a);
        interfaceC41160f.mo166510c(C41165k.f149477e, C41165k.f149474b);
        float f11 = this.size;
        interfaceC41160f.mo166521n(f11, f11);
        C41157c c41157c = this.f141557fg;
        if (c41157c != null) {
            interfaceC41160f.mo166531x(c41157c);
        } else if (interfaceC41158d != null) {
            interfaceC41160f.mo166531x(interfaceC41158d.m166541a());
        } else {
            interfaceC41160f.mo166531x(defaultColor);
        }
        Box box = this.box;
        float f12 = i11 + this.insets.f149470b;
        float f13 = this.size;
        box.draw(interfaceC41160f, f12 / f13, ((i12 + r3.f149469a) / f13) + box.getHeight());
        interfaceC41160f.mo166522o(c41165kMo166528u);
        interfaceC41160f.mo166529v(c41612aMo166519l);
        interfaceC41160f.mo166531x(c41157cMo166508a);
    }

    public void setForeground(C41157c c41157c) {
        this.f141557fg = c41157c;
    }

    public void setIconHeight(int i11, int i12) {
        float iconHeight = i11 - getIconHeight();
        if (iconHeight > 0.0f) {
            this.box = new VerticalBox(this.box, iconHeight, i12);
        }
    }

    public void setIconWidth(int i11, int i12) {
        float iconWidth = i11 - getIconWidth();
        if (iconWidth > 0.0f) {
            Box box = this.box;
            this.box = new HorizontalBox(box, box.getWidth() + iconWidth, i12);
        }
    }

    public void setInsets(C41164j c41164j) {
        setInsets(c41164j, false);
    }
}
