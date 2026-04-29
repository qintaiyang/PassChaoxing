package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ScriptsAtom extends Atom {
    private static final SpaceAtom SCRIPT_SPACE = new SpaceAtom(3, 0.5f, 0.0f, 0.0f);
    private int align;
    private final Atom base;
    private final Atom subscript;
    private final Atom superscript;

    public ScriptsAtom(Atom atom, Atom atom2, Atom atom3) {
        this.align = 0;
        this.base = atom;
        this.subscript = atom2;
        this.superscript = atom3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0196  */
    /* JADX WARN: Type inference failed for: r4v4, types: [org.scilab.forge.jlatexmath.Box] */
    @Override // org.scilab.forge.jlatexmath.Atom
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Box createBox(TeXEnvironment teXEnvironment) throws SymbolMappingNotFoundException {
        float height;
        float depth;
        float subDrop;
        HorizontalBox horizontalBox;
        float f11;
        StrutBox strutBox;
        float f12;
        float depth2;
        Atom atom;
        Atom atom2 = this.base;
        Box strutBox2 = atom2 == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom2.createBox(teXEnvironment);
        StrutBox strutBox3 = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        if (this.subscript == null && this.superscript == null) {
            return strutBox2;
        }
        TeXFont teXFont = teXEnvironment.getTeXFont();
        int style = teXEnvironment.getStyle();
        Atom atom3 = this.base;
        int i11 = atom3.type_limits;
        if (i11 == 2 || (i11 == 0 && style == 0)) {
            return new UnderOverAtom(new UnderOverAtom(atom3, this.subscript, 3, 0.3f, true, false), this.superscript, 3, 3.0f, true, true).createBox(teXEnvironment);
        }
        HorizontalBox horizontalBox2 = new HorizontalBox(strutBox2);
        int lastFontId = strutBox2.getLastFontId();
        if (lastFontId == -1) {
            lastFontId = teXFont.getMuFontId();
        }
        TeXEnvironment teXEnvironmentSubStyle = teXEnvironment.subStyle();
        TeXEnvironment teXEnvironmentSupStyle = teXEnvironment.supStyle();
        Atom atom4 = this.base;
        if (!(atom4 instanceof AccentedAtom)) {
            if ((atom4 instanceof SymbolAtom) && atom4.type == 1) {
                Char nextLarger = teXFont.getChar(((SymbolAtom) atom4).getName(), style);
                if (style < 2 && teXFont.hasNextLarger(nextLarger)) {
                    nextLarger = teXFont.getNextLarger(nextLarger, style);
                }
                CharBox charBox = new CharBox(nextLarger);
                charBox.setShift(((-(charBox.getHeight() + charBox.getDepth())) / 2.0f) - teXEnvironment.getTeXFont().getAxisHeight(teXEnvironment.getStyle()));
                HorizontalBox horizontalBox3 = new HorizontalBox(charBox);
                float italic = nextLarger.getItalic();
                ?? CreateBox = new SpaceAtom(2).createBox(teXEnvironment);
                if (italic > 1.0E-7f && this.subscript == null) {
                    horizontalBox3.add(new StrutBox(italic, 0.0f, 0.0f, 0.0f));
                }
                float height2 = horizontalBox3.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
                f12 = italic;
                depth2 = horizontalBox3.getDepth() + teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
                f11 = height2;
                horizontalBox = horizontalBox3;
                strutBox = CreateBox;
            } else if (atom4 instanceof CharSymbol) {
                CharFont charFont = ((CharSymbol) atom4).getCharFont(teXFont);
                float italic2 = (((CharSymbol) this.base).isMarkedAsTextSymbol() && teXFont.hasSpace(charFont.fontId)) ? 0.0f : teXFont.getChar(charFont, style).getItalic();
                if (italic2 > 1.0E-7f && this.subscript == null) {
                    horizontalBox2.add(new StrutBox(italic2, 0.0f, 0.0f, 0.0f));
                    italic2 = 0.0f;
                }
                horizontalBox = horizontalBox2;
                f11 = 0.0f;
                strutBox = strutBox3;
                f12 = italic2;
                depth2 = 0.0f;
            } else {
                height = strutBox2.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
                depth = strutBox2.getDepth();
                subDrop = teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
            }
            atom = this.superscript;
            if (atom != null) {
                Box boxCreateBox = this.subscript.createBox(teXEnvironmentSubStyle);
                boxCreateBox.setShift(Math.max(Math.max(depth2, teXFont.getSub1(style)), boxCreateBox.getHeight() - ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f)));
                horizontalBox.add(boxCreateBox);
                horizontalBox.add(strutBox);
                return horizontalBox;
            }
            Box boxCreateBox2 = atom.createBox(teXEnvironmentSupStyle);
            float width = boxCreateBox2.getWidth();
            Atom atom5 = this.subscript;
            if (atom5 != null && this.align == 1) {
                width = Math.max(width, atom5.createBox(teXEnvironmentSubStyle).getWidth());
            }
            HorizontalBox horizontalBox4 = new HorizontalBox(boxCreateBox2, width, this.align);
            SpaceAtom spaceAtom = SCRIPT_SPACE;
            horizontalBox4.add(spaceAtom.createBox(teXEnvironment));
            float fMax = Math.max(Math.max(f11, style == 0 ? teXFont.getSup1(style) : teXEnvironment.crampStyle().getStyle() == style ? teXFont.getSup3(style) : teXFont.getSup2(style)), boxCreateBox2.getDepth() + (Math.abs(teXFont.getXHeight(style, lastFontId)) / 4.0f));
            Atom atom6 = this.subscript;
            if (atom6 == null) {
                horizontalBox4.setShift(-fMax);
                horizontalBox.add(horizontalBox4);
            } else {
                Box boxCreateBox3 = atom6.createBox(teXEnvironmentSubStyle);
                HorizontalBox horizontalBox5 = new HorizontalBox(boxCreateBox3, width, this.align);
                horizontalBox5.add(spaceAtom.createBox(teXEnvironment));
                float fMax2 = Math.max(depth2, teXFont.getSub2(style));
                float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
                float depth3 = ((fMax - boxCreateBox2.getDepth()) + fMax2) - boxCreateBox3.getHeight();
                float f13 = defaultRuleThickness * 4.0f;
                if (depth3 < f13) {
                    fMax += f13 - depth3;
                    float fAbs = ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f) - (fMax - boxCreateBox2.getDepth());
                    if (fAbs > 0.0f) {
                        fMax += fAbs;
                        fMax2 -= fAbs;
                    }
                }
                VerticalBox verticalBox = new VerticalBox();
                horizontalBox4.setShift(f12);
                verticalBox.add(horizontalBox4);
                verticalBox.add(new StrutBox(0.0f, ((fMax - boxCreateBox2.getDepth()) + fMax2) - boxCreateBox3.getHeight(), 0.0f, 0.0f));
                verticalBox.add(horizontalBox5);
                verticalBox.setHeight(fMax + boxCreateBox2.getHeight());
                verticalBox.setDepth(fMax2 + boxCreateBox3.getDepth());
                horizontalBox.add(verticalBox);
            }
            horizontalBox.add(strutBox);
            return horizontalBox;
        }
        Box boxCreateBox4 = ((AccentedAtom) atom4).base.createBox(teXEnvironment.crampStyle());
        height = boxCreateBox4.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
        depth = boxCreateBox4.getDepth();
        subDrop = teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
        depth2 = depth + subDrop;
        f11 = height;
        horizontalBox = horizontalBox2;
        strutBox = strutBox3;
        f12 = 0.0f;
        atom = this.superscript;
        if (atom != null) {
        }
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return this.base.getRightType();
    }

    public ScriptsAtom(Atom atom, Atom atom2, Atom atom3, boolean z11) {
        this(atom, atom2, atom3);
        if (z11) {
            return;
        }
        this.align = 1;
    }
}
