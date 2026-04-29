package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class BigDelimiterAtom extends Atom {
    public SymbolAtom delim;
    private int size;

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        Box boxCreate = DelimiterFactory.create(this.delim, teXEnvironment, this.size);
        HorizontalBox horizontalBox = new HorizontalBox();
        float height = boxCreate.getHeight();
        boxCreate.setShift((((-(boxCreate.getDepth() + height)) / 2.0f) + height) - teXEnvironment.getTeXFont().getAxisHeight(teXEnvironment.getStyle()));
        horizontalBox.add(boxCreate);
        return horizontalBox;
    }

    public BigDelimiterAtom(SymbolAtom symbolAtom, int i11) {
        this.delim = symbolAtom;
        this.size = i11;
    }
}
