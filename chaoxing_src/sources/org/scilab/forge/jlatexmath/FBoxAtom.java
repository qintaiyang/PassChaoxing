package org.scilab.forge.jlatexmath;

import w80.C41157c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class FBoxAtom extends Atom {
    public float INTERSPACE;
    protected final Atom base;

    /* renamed from: bg */
    protected C41157c f141512bg;
    protected C41157c line;

    public FBoxAtom(Atom atom) {
        this.INTERSPACE = 0.65f;
        this.f141512bg = null;
        this.line = null;
        if (atom == null) {
            this.base = new RowAtom();
        } else {
            this.base = atom;
            this.type = atom.type;
        }
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        float factor = this.INTERSPACE * SpaceAtom.getFactor(0, teXEnvironment);
        if (this.f141512bg == null) {
            return new FramedBox(boxCreateBox, defaultRuleThickness, factor);
        }
        teXEnvironment.isColored = true;
        return new FramedBox(boxCreateBox, defaultRuleThickness, factor, this.line, this.f141512bg);
    }

    public FBoxAtom(Atom atom, C41157c c41157c, C41157c c41157c2) {
        this(atom);
        this.f141512bg = c41157c;
        this.line = c41157c2;
    }
}
