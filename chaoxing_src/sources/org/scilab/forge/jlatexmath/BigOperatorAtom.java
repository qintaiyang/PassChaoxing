package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class BigOperatorAtom extends Atom {
    protected Atom base;
    private boolean limits;
    private boolean limitsSet;
    private Atom over;
    private Atom under;

    public BigOperatorAtom(Atom atom, Atom atom2, Atom atom3) {
        this.limitsSet = false;
        this.limits = false;
        this.base = atom;
        this.under = atom2;
        this.over = atom3;
        this.type = 1;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        RowAtom rowAtom;
        Atom atom;
        int i11;
        Box horizontalBox;
        float italic;
        float fMax;
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        Atom atom2 = this.base;
        if (atom2 instanceof TypedAtom) {
            Atom base = ((TypedAtom) atom2).getBase();
            if (base instanceof RowAtom) {
                rowAtom = (RowAtom) base;
                if (rowAtom.lookAtLastAtom && this.base.type_limits != 2) {
                    this.base = rowAtom.getLastAtom();
                }
            }
            this.base = base;
            rowAtom = null;
        } else {
            rowAtom = null;
        }
        boolean z11 = this.limitsSet;
        if ((z11 && !this.limits) || ((!z11 && style >= 2) || (i11 = (atom = this.base).type_limits) == 1 || (i11 == 0 && style >= 2))) {
            if (rowAtom == null) {
                return new ScriptsAtom(this.base, this.under, this.over).createBox(teXEnvironment);
            }
            rowAtom.add(new ScriptsAtom(this.base, this.under, this.over));
            Box boxCreateBox = rowAtom.createBox(teXEnvironment);
            rowAtom.getLastAtom();
            rowAtom.add(this.base);
            this.base = atom2;
            return boxCreateBox;
        }
        if ((atom instanceof SymbolAtom) && atom.type == 1) {
            Char r52 = teXFont.getChar(((SymbolAtom) atom).getName(), style);
            horizontalBox = this.base.createBox(teXEnvironment);
            italic = r52.getItalic();
        } else {
            Atom atom3 = this.base;
            horizontalBox = new HorizontalBox(atom3 == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom3.createBox(teXEnvironment));
            italic = 0.0f;
        }
        Atom atom4 = this.over;
        Box boxCreateBox2 = atom4 != null ? atom4.createBox(teXEnvironment.supStyle()) : null;
        Atom atom5 = this.under;
        Box boxCreateBox3 = atom5 != null ? atom5.createBox(teXEnvironment.subStyle()) : null;
        float fMax2 = Math.max(Math.max(boxCreateBox2 == null ? 0.0f : boxCreateBox2.getWidth(), horizontalBox.getWidth()), boxCreateBox3 == null ? 0.0f : boxCreateBox3.getWidth());
        Box boxChangeWidth = changeWidth(boxCreateBox2, fMax2);
        Box boxChangeWidth2 = changeWidth(horizontalBox, fMax2);
        Box boxChangeWidth3 = changeWidth(boxCreateBox3, fMax2);
        VerticalBox verticalBox = new VerticalBox();
        float bigOpSpacing5 = teXFont.getBigOpSpacing5(style);
        if (this.over != null) {
            verticalBox.add(new StrutBox(0.0f, bigOpSpacing5, 0.0f, 0.0f));
            boxChangeWidth.setShift(italic / 2.0f);
            verticalBox.add(boxChangeWidth);
            fMax = Math.max(teXFont.getBigOpSpacing1(style), teXFont.getBigOpSpacing3(style) - boxChangeWidth.getDepth());
            verticalBox.add(new StrutBox(0.0f, fMax, 0.0f, 0.0f));
            verticalBox.getHeight();
            verticalBox.getDepth();
        } else {
            fMax = 0.0f;
        }
        verticalBox.add(boxChangeWidth2);
        if (this.under != null) {
            verticalBox.add(new StrutBox(0.0f, Math.max(teXFont.getBigOpSpacing2(style), teXFont.getBigOpSpacing4(style) - boxChangeWidth3.getHeight()), 0.0f, 0.0f));
            boxChangeWidth3.setShift((-italic) / 2.0f);
            verticalBox.add(boxChangeWidth3);
            verticalBox.add(new StrutBox(0.0f, bigOpSpacing5, 0.0f, 0.0f));
        }
        float height = boxChangeWidth2.getHeight();
        float height2 = verticalBox.getHeight() + verticalBox.getDepth();
        if (boxChangeWidth != null) {
            height += bigOpSpacing5 + fMax + boxChangeWidth.getHeight() + boxChangeWidth.getDepth();
        }
        verticalBox.setHeight(height);
        verticalBox.setDepth(height2 - height);
        if (rowAtom == null) {
            return verticalBox;
        }
        HorizontalBox horizontalBox2 = new HorizontalBox(rowAtom.createBox(teXEnvironment));
        rowAtom.add(this.base);
        horizontalBox2.add(verticalBox);
        this.base = atom2;
        return horizontalBox2;
    }

    private static Box changeWidth(Box box, float f11) {
        return (box == null || Math.abs(f11 - box.getWidth()) <= 1.0E-7f) ? box : new HorizontalBox(box, f11, 2);
    }

    public BigOperatorAtom(Atom atom, Atom atom2, Atom atom3, boolean z11) {
        this(atom, atom2, atom3);
        this.limits = z11;
        this.limitsSet = true;
    }
}
