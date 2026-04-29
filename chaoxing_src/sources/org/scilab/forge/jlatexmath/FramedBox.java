package org.scilab.forge.jlatexmath;

import w80.C41156b;
import w80.C41157c;
import w80.InterfaceC41160f;
import w80.InterfaceC41166l;
import y80.AbstractC41615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class FramedBox extends Box {

    /* renamed from: bg */
    private C41157c f141516bg;
    protected Box box;
    private C41157c line;
    protected float space;
    protected float thickness;

    public FramedBox(Box box, float f11, float f12) {
        this.box = box;
        this.width = box.width + (f11 * 2.0f) + (2.0f * f12);
        this.height = box.height + f11 + f12;
        this.depth = box.depth + f11 + f12;
        this.shift = box.shift;
        this.thickness = f11;
        this.space = f12;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        InterfaceC41166l interfaceC41166lMo166524q = interfaceC41160f.mo166524q();
        interfaceC41160f.mo166516i(new C41156b(this.thickness, 0, 0));
        float f13 = this.thickness / 2.0f;
        if (this.f141516bg != null) {
            C41157c c41157cMo166508a = interfaceC41160f.mo166508a();
            interfaceC41160f.mo166531x(this.f141516bg);
            float f14 = this.height;
            float f15 = this.width;
            float f16 = this.thickness;
            interfaceC41160f.mo166512e(new AbstractC41615d.a(f11 + f13, (f12 - f14) + f13, f15 - f16, (f14 + this.depth) - f16));
            interfaceC41160f.mo166531x(c41157cMo166508a);
        }
        if (this.line != null) {
            C41157c c41157cMo166508a2 = interfaceC41160f.mo166508a();
            interfaceC41160f.mo166531x(this.line);
            float f17 = f11 + f13;
            float f18 = this.height;
            float f19 = (f12 - f18) + f13;
            float f21 = this.width;
            float f22 = this.thickness;
            interfaceC41160f.mo166523p(new AbstractC41615d.a(f17, f19, f21 - f22, (f18 + this.depth) - f22));
            interfaceC41160f.mo166531x(c41157cMo166508a2);
        } else {
            float f23 = f11 + f13;
            float f24 = this.height;
            float f25 = (f12 - f24) + f13;
            float f26 = this.width;
            float f27 = this.thickness;
            interfaceC41160f.mo166523p(new AbstractC41615d.a(f23, f25, f26 - f27, (f24 + this.depth) - f27));
        }
        interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
        this.box.draw(interfaceC41160f, f11 + this.space + this.thickness, f12);
    }

    public FramedBox(Box box, float f11, float f12, C41157c c41157c, C41157c c41157c2) {
        this(box, f11, f12);
        this.line = c41157c;
        this.f141516bg = c41157c2;
    }
}
