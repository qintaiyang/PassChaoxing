package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class UnderscoreAtom extends Atom {

    /* renamed from: w */
    public static SpaceAtom f141561w = new SpaceAtom(0, 0.7f, 0.0f, 0.0f);

    /* renamed from: s */
    public static SpaceAtom f141560s = new SpaceAtom(0, 0.06f, 0.0f, 0.0f);

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        HorizontalBox horizontalBox = new HorizontalBox(f141560s.createBox(teXEnvironment));
        horizontalBox.add(new HorizontalRule(defaultRuleThickness, f141561w.createBox(teXEnvironment).getWidth(), 0.0f));
        return horizontalBox;
    }
}
