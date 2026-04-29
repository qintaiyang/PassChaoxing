package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TextCircledAtom extends Atom {

    /* renamed from: at */
    private Atom f141558at;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        Box boxCreateBox = SymbolAtom.get("bigcirc").createBox(teXEnvironment);
        boxCreateBox.setShift(SpaceAtom.getFactor(1, teXEnvironment) * (-0.07f));
        HorizontalBox horizontalBox = new HorizontalBox(this.f141558at.createBox(teXEnvironment), boxCreateBox.getWidth(), 2);
        horizontalBox.add(new StrutBox(-horizontalBox.getWidth(), 0.0f, 0.0f, 0.0f));
        horizontalBox.add(boxCreateBox);
        return horizontalBox;
    }

    public TextCircledAtom(Atom atom) {
        this.f141558at = atom;
    }
}
