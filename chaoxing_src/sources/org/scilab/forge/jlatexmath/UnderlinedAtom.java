package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class UnderlinedAtom extends Atom {
    private final Atom base;

    public UnderlinedAtom(Atom atom) {
        this.base = atom;
        this.type = 0;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        Box boxCreateBox;
        float defaultRuleThickness = teXEnvironment.getTeXFont().getDefaultRuleThickness(teXEnvironment.getStyle());
        Atom atom = this.base;
        if (atom == null) {
            boxCreateBox = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            boxCreateBox = atom.createBox(teXEnvironment);
        }
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(boxCreateBox);
        verticalBox.add(new StrutBox(0.0f, 3.0f * defaultRuleThickness, 0.0f, 0.0f));
        verticalBox.add(new HorizontalRule(defaultRuleThickness, boxCreateBox.getWidth(), 0.0f));
        verticalBox.setDepth(boxCreateBox.getDepth() + (defaultRuleThickness * 5.0f));
        verticalBox.setHeight(boxCreateBox.getHeight());
        return verticalBox;
    }
}
