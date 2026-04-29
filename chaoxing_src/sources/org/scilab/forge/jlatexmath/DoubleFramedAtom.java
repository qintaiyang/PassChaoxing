package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DoubleFramedAtom extends FBoxAtom {
    @Override // org.scilab.forge.jlatexmath.FBoxAtom, org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        float factor = this.INTERSPACE * SpaceAtom.getFactor(0, teXEnvironment);
        float f11 = 1.5f * defaultRuleThickness;
        return new FramedBox(new FramedBox(boxCreateBox, defaultRuleThickness * 0.75f, factor), f11, (SpaceAtom.getFactor(3, teXEnvironment) * 0.5f) + f11);
    }

    public DoubleFramedAtom(Atom atom) {
        super(atom);
    }
}
