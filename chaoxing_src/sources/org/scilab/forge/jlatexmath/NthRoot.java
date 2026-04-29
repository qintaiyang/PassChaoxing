package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class NthRoot extends Atom {
    private static final float FACTOR = 0.55f;
    private static final String sqrtSymbol = "sqrt";
    private final Atom base;
    private final Atom root;

    public NthRoot(Atom atom, Atom atom2) {
        this.base = atom == null ? new EmptyAtom() : atom;
        this.root = atom2 == null ? new EmptyAtom() : atom2;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        float xHeight;
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
        if (style < 2) {
            xHeight = teXFont.getXHeight(style, teXFont.getChar(sqrtSymbol, style).getFontCode());
        } else {
            xHeight = defaultRuleThickness;
        }
        float fAbs = (Math.abs(xHeight) / 4.0f) + defaultRuleThickness;
        HorizontalBox horizontalBox = new HorizontalBox(this.base.createBox(teXEnvironment.crampStyle()));
        horizontalBox.add(new SpaceAtom(5, 1.0f, 0.0f, 0.0f).createBox(teXEnvironment.crampStyle()));
        float height = horizontalBox.getHeight() + horizontalBox.getDepth() + fAbs;
        Box boxCreate = DelimiterFactory.create(sqrtSymbol, teXEnvironment, height + defaultRuleThickness);
        float depth = fAbs + ((boxCreate.getDepth() - height) / 2.0f);
        boxCreate.setShift(-(horizontalBox.getHeight() + depth));
        OverBar overBar = new OverBar(horizontalBox, depth, boxCreate.getHeight());
        overBar.setShift(-(horizontalBox.getHeight() + depth + defaultRuleThickness));
        HorizontalBox horizontalBox2 = new HorizontalBox(boxCreate);
        horizontalBox2.add(overBar);
        Atom atom = this.root;
        if (atom == null) {
            return horizontalBox2;
        }
        Box boxCreateBox = atom.createBox(teXEnvironment.rootStyle());
        boxCreateBox.setShift((horizontalBox2.getDepth() - boxCreateBox.getDepth()) - ((horizontalBox2.getHeight() + horizontalBox2.getDepth()) * FACTOR));
        Box boxCreateBox2 = new SpaceAtom(5, -10.0f, 0.0f, 0.0f).createBox(teXEnvironment);
        HorizontalBox horizontalBox3 = new HorizontalBox();
        float width = boxCreateBox.getWidth() + boxCreateBox2.getWidth();
        if (width < 0.0f) {
            horizontalBox3.add(new StrutBox(-width, 0.0f, 0.0f, 0.0f));
        }
        horizontalBox3.add(boxCreateBox);
        horizontalBox3.add(boxCreateBox2);
        horizontalBox3.add(horizontalBox2);
        return horizontalBox3;
    }
}
