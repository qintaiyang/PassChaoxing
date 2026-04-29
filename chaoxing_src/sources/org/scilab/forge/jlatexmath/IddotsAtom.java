package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class IddotsAtom extends Atom {
    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        float width = TeXFormula.get("ldots").root.createBox(teXEnvironment).getWidth();
        Box boxCreateBox = SymbolAtom.get("ldotp").createBox(teXEnvironment);
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox, width, 1);
        HorizontalBox horizontalBox2 = new HorizontalBox(boxCreateBox, width, 2);
        HorizontalBox horizontalBox3 = new HorizontalBox(boxCreateBox, width, 0);
        Box boxCreateBox2 = new SpaceAtom(5, 0.0f, 4.0f, 0.0f).createBox(teXEnvironment);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(horizontalBox);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(horizontalBox2);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(horizontalBox3);
        verticalBox.setHeight(verticalBox.getHeight() + verticalBox.getDepth());
        verticalBox.setDepth(0.0f);
        return verticalBox;
    }
}
