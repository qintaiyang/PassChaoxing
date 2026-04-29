package org.scilab.forge.jlatexmath;

import w80.C41157c;
import w80.InterfaceC41160f;
import y80.AbstractC41615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class HorizontalRule extends Box {
    private C41157c color;
    private float speShift;

    public HorizontalRule(float f11, float f12, float f13) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = f11;
        this.width = f12;
        this.shift = f13;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return -1;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        C41157c c41157cMo166508a = interfaceC41160f.mo166508a();
        C41157c c41157c = this.color;
        if (c41157c != null) {
            interfaceC41160f.mo166531x(c41157c);
        }
        float f13 = this.speShift;
        if (f13 == 0.0f) {
            float f14 = this.height;
            interfaceC41160f.mo166512e(new AbstractC41615d.a(f11, f12 - f14, this.width, f14));
        } else {
            float f15 = this.height;
            interfaceC41160f.mo166512e(new AbstractC41615d.a(f11, (f12 - f15) + f13, this.width, f15));
        }
        interfaceC41160f.mo166531x(c41157cMo166508a);
    }

    public HorizontalRule(float f11, float f12, float f13, boolean z11) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = f11;
        this.width = f12;
        if (z11) {
            this.shift = f13;
        } else {
            this.shift = 0.0f;
            this.speShift = f13;
        }
    }

    public HorizontalRule(float f11, float f12, float f13, C41157c c41157c) {
        this.speShift = 0.0f;
        this.height = f11;
        this.width = f12;
        this.color = c41157c;
        this.shift = f13;
    }
}
