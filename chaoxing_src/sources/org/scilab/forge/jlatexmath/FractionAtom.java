package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class FractionAtom extends Atom {
    private float defFactor;
    private boolean defFactorSet;
    private int denomAlign;
    private Atom denominator;
    private boolean noDefault;
    private int numAlign;
    private Atom numerator;
    private float thickness;
    private int unit;

    public FractionAtom(Atom atom, Atom atom2) {
        this(atom, atom2, true);
    }

    public FractionAtom(Atom atom, Atom atom2, boolean z11) {
        this(atom, atom2, !z11, 2, 0.0f);
    }

    private int checkAlignment(int i11) {
        if (i11 == 0 || i11 == 1) {
            return i11;
        }
        return 2;
    }

    public FractionAtom(Atom atom, Atom atom2, boolean z11, int i11, float f11) throws InvalidUnitException {
        this.noDefault = false;
        this.numAlign = 2;
        this.denomAlign = 2;
        this.defFactorSet = false;
        SpaceAtom.checkUnit(i11);
        this.numerator = atom;
        this.denominator = atom2;
        this.noDefault = z11;
        this.thickness = f11;
        this.unit = i11;
        this.type = 7;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        float f11;
        Box boxCreateBox;
        Box boxCreateBox2;
        float denom2;
        float num3;
        float f12;
        float f13;
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
        if (this.noDefault) {
            this.thickness *= SpaceAtom.getFactor(this.unit, teXEnvironment);
        } else {
            if (this.defFactorSet) {
                f11 = this.defFactor * defaultRuleThickness;
            } else {
                f11 = defaultRuleThickness;
            }
            this.thickness = f11;
        }
        Atom atom = this.numerator;
        if (atom == null) {
            boxCreateBox = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            boxCreateBox = atom.createBox(teXEnvironment.numStyle());
        }
        Atom atom2 = this.denominator;
        if (atom2 == null) {
            boxCreateBox2 = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            boxCreateBox2 = atom2.createBox(teXEnvironment.denomStyle());
        }
        if (boxCreateBox.getWidth() < boxCreateBox2.getWidth()) {
            boxCreateBox = new HorizontalBox(boxCreateBox, boxCreateBox2.getWidth(), this.numAlign);
        } else {
            boxCreateBox2 = new HorizontalBox(boxCreateBox2, boxCreateBox.getWidth(), this.denomAlign);
        }
        if (style < 2) {
            num3 = teXFont.getNum1(style);
            denom2 = teXFont.getDenom1(style);
        } else {
            denom2 = teXFont.getDenom2(style);
            if (this.thickness > 0.0f) {
                num3 = teXFont.getNum2(style);
            } else {
                num3 = teXFont.getNum3(style);
            }
        }
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(boxCreateBox);
        float axisHeight = teXFont.getAxisHeight(style);
        float f14 = this.thickness;
        if (f14 > 0.0f) {
            if (style < 2) {
                f13 = 3.0f * f14;
            } else {
                f13 = f14;
            }
            float f15 = f14 / 2.0f;
            float depth = (num3 - boxCreateBox.getDepth()) - (axisHeight + f15);
            float height = (axisHeight - f15) - (boxCreateBox2.getHeight() - denom2);
            float f16 = f13 - depth;
            float f17 = f13 - height;
            if (f16 > 0.0f) {
                num3 += f16;
                depth += f16;
            }
            if (f17 > 0.0f) {
                denom2 += f17;
                height += f17;
            }
            verticalBox.add(new StrutBox(0.0f, depth, 0.0f, 0.0f));
            verticalBox.add(new HorizontalRule(this.thickness, boxCreateBox.getWidth(), 0.0f));
            verticalBox.add(new StrutBox(0.0f, height, 0.0f, 0.0f));
        } else {
            if (style < 2) {
                f12 = defaultRuleThickness * 7.0f;
            } else {
                f12 = defaultRuleThickness * 3.0f;
            }
            float depth2 = (num3 - boxCreateBox.getDepth()) - (boxCreateBox2.getHeight() - denom2);
            float f18 = (f12 - depth2) / 2.0f;
            if (f18 > 0.0f) {
                num3 += f18;
                denom2 += f18;
                depth2 += f18 * 2.0f;
            }
            verticalBox.add(new StrutBox(0.0f, depth2, 0.0f, 0.0f));
        }
        verticalBox.add(boxCreateBox2);
        verticalBox.setHeight(num3 + boxCreateBox.getHeight());
        verticalBox.setDepth(denom2 + boxCreateBox2.getDepth());
        return new HorizontalBox(verticalBox, verticalBox.getWidth() + (new SpaceAtom(0, 0.12f, 0.0f, 0.0f).createBox(teXEnvironment).getWidth() * 2.0f), 2);
    }

    public FractionAtom(Atom atom, Atom atom2, boolean z11, int i11, int i12) {
        this(atom, atom2, z11);
        this.numAlign = checkAlignment(i11);
        this.denomAlign = checkAlignment(i12);
    }

    public FractionAtom(Atom atom, Atom atom2, float f11, int i11, int i12) {
        this(atom, atom2, true, i11, i12);
        this.defFactor = f11;
        this.defFactorSet = true;
    }

    public FractionAtom(Atom atom, Atom atom2, int i11, float f11, int i12, int i13) {
        this(atom, atom2, i11, f11);
        this.numAlign = checkAlignment(i12);
        this.denomAlign = checkAlignment(i13);
    }

    public FractionAtom(Atom atom, Atom atom2, int i11, float f11) {
        this(atom, atom2, true, i11, f11);
    }
}
