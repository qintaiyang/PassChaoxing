package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OgonekAtom extends Atom {
    private Atom base;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        Box horizontalBox;
        Box boxCreateBox = this.base.createBox(teXEnvironment);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(boxCreateBox);
        Char r82 = teXEnvironment.getTeXFont().getChar("ogonek", teXEnvironment.getStyle());
        float italic = r82.getItalic();
        CharBox charBox = new CharBox(r82);
        if (Math.abs(italic) > 1.0E-7f) {
            horizontalBox = new HorizontalBox(new StrutBox(-italic, 0.0f, 0.0f, 0.0f));
            horizontalBox.add(charBox);
        } else {
            horizontalBox = charBox;
        }
        HorizontalBox horizontalBox2 = new HorizontalBox(horizontalBox, boxCreateBox.getWidth(), 1);
        verticalBox.add(new StrutBox(0.0f, -charBox.getHeight(), 0.0f, 0.0f));
        verticalBox.add(horizontalBox2);
        float height = verticalBox.getHeight() + verticalBox.getDepth();
        verticalBox.setHeight(boxCreateBox.getHeight());
        verticalBox.setDepth(height - boxCreateBox.getHeight());
        return verticalBox;
    }

    public OgonekAtom(Atom atom) {
        this.base = atom;
    }
}
