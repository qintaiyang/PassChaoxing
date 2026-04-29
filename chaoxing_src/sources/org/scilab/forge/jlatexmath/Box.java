package org.scilab.forge.jlatexmath;

import java.util.LinkedList;
import w80.C41156b;
import w80.C41157c;
import w80.InterfaceC41160f;
import w80.InterfaceC41166l;
import y80.AbstractC41615d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class Box {
    public static boolean DEBUG;
    protected C41157c background;
    protected LinkedList<Box> children;
    protected float depth;
    protected Box elderParent;
    protected C41157c foreground;
    protected float height;
    protected C41157c markForDEBUG;
    protected Box parent;
    private C41157c prevColor;
    protected float shift;
    protected int type;
    protected float width;

    public Box() {
        this(null, null);
    }

    public void add(Box box) {
        this.children.add(box);
        box.parent = this;
        box.elderParent = this.elderParent;
    }

    public abstract void draw(InterfaceC41160f interfaceC41160f, float f11, float f12);

    public void drawDebug(InterfaceC41160f interfaceC41160f, float f11, float f12, boolean z11) {
        if (DEBUG) {
            InterfaceC41166l interfaceC41166lMo166524q = interfaceC41160f.mo166524q();
            if (this.markForDEBUG != null) {
                C41157c c41157cMo166508a = interfaceC41160f.mo166508a();
                interfaceC41160f.mo166531x(this.markForDEBUG);
                float f13 = this.height;
                interfaceC41160f.mo166512e(new AbstractC41615d.a(f11, f12 - f13, this.width, f13 + this.depth));
                interfaceC41160f.mo166531x(c41157cMo166508a);
            }
            interfaceC41160f.mo166516i(new C41156b((float) Math.abs(1.0d / interfaceC41160f.mo166519l().m168504d()), 0, 0));
            float f14 = this.width;
            if (f14 < 0.0f) {
                f11 += f14;
                this.width = -f14;
            }
            float f15 = this.height;
            interfaceC41160f.mo166523p(new AbstractC41615d.a(f11, f12 - f15, this.width, f15 + this.depth));
            if (z11) {
                C41157c c41157cMo166508a2 = interfaceC41160f.mo166508a();
                interfaceC41160f.mo166531x(C41157c.f149461k);
                float f16 = this.depth;
                if (f16 > 0.0f) {
                    interfaceC41160f.mo166512e(new AbstractC41615d.a(f11, f12, this.width, f16));
                    interfaceC41160f.mo166531x(c41157cMo166508a2);
                    interfaceC41160f.mo166523p(new AbstractC41615d.a(f11, f12, this.width, this.depth));
                } else if (f16 < 0.0f) {
                    interfaceC41160f.mo166512e(new AbstractC41615d.a(f11, f12 + f16, this.width, -f16));
                    interfaceC41160f.mo166531x(c41157cMo166508a2);
                    float f17 = this.depth;
                    interfaceC41160f.mo166523p(new AbstractC41615d.a(f11, f12 + f17, this.width, -f17));
                } else {
                    interfaceC41160f.mo166531x(c41157cMo166508a2);
                }
            }
            interfaceC41160f.mo166516i(interfaceC41166lMo166524q);
        }
    }

    public abstract int getLastFontId();

    public Box(C41157c c41157c, C41157c c41157c2) {
        this.width = 0.0f;
        this.height = 0.0f;
        this.depth = 0.0f;
        this.shift = 0.0f;
        this.type = -1;
        this.children = new LinkedList<>();
        this.foreground = c41157c;
        this.background = c41157c2;
    }

    public void endDraw(InterfaceC41160f interfaceC41160f) {
        interfaceC41160f.mo166531x(this.prevColor);
    }

    public float getDepth() {
        return this.depth;
    }

    public Box getElderParent() {
        return this.elderParent;
    }

    public float getHeight() {
        return this.height;
    }

    public Box getParent() {
        return this.parent;
    }

    public float getShift() {
        return this.shift;
    }

    public float getWidth() {
        return this.width;
    }

    public void negWidth() {
        this.width = -this.width;
    }

    public void setDepth(float f11) {
        this.depth = f11;
    }

    public void setElderParent(Box box) {
        this.elderParent = box;
    }

    public void setHeight(float f11) {
        this.height = f11;
    }

    public void setParent(Box box) {
        this.parent = box;
    }

    public void setShift(float f11) {
        this.shift = f11;
    }

    public void setWidth(float f11) {
        this.width = f11;
    }

    public void startDraw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        this.prevColor = interfaceC41160f.mo166508a();
        C41157c c41157c = this.background;
        if (c41157c != null) {
            interfaceC41160f.mo166531x(c41157c);
            float f13 = this.height;
            interfaceC41160f.mo166512e(new AbstractC41615d.a(f11, f12 - f13, this.width, f13 + this.depth));
        }
        C41157c c41157c2 = this.foreground;
        if (c41157c2 == null) {
            interfaceC41160f.mo166531x(this.prevColor);
        } else {
            interfaceC41160f.mo166531x(c41157c2);
        }
        drawDebug(interfaceC41160f, f11, f12);
    }

    public void add(int i11, Box box) {
        this.children.add(i11, box);
        box.parent = this;
        box.elderParent = this.elderParent;
    }

    public void drawDebug(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        if (DEBUG) {
            drawDebug(interfaceC41160f, f11, f12, true);
        }
    }
}
