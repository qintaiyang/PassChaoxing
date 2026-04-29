package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class VdotsAtom extends Atom {
    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        Box boxCreateBox = SymbolAtom.get("ldotp").createBox(teXEnvironment);
        VerticalBox verticalBox = new VerticalBox(boxCreateBox, 0.0f, 4);
        Box boxCreateBox2 = new SpaceAtom(5, 0.0f, 4.0f, 0.0f).createBox(teXEnvironment);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(boxCreateBox);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(boxCreateBox);
        float depth = verticalBox.getDepth();
        float height = verticalBox.getHeight();
        verticalBox.setDepth(0.0f);
        verticalBox.setHeight(depth + height);
        return verticalBox;
    }
}
