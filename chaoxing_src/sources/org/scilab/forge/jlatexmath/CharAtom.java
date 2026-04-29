package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class CharAtom extends CharSymbol {

    /* renamed from: c */
    private final char f141507c;
    private boolean mathMode;
    private String textStyle;

    public CharAtom(char c11, String str, boolean z11) {
        this.f141507c = c11;
        this.textStyle = str;
        this.mathMode = z11;
    }

    @Override // org.scilab.forge.jlatexmath.CharSymbol
    public CharFont getCharFont(TeXFont teXFont) {
        return getChar(teXFont, 0, false).getCharFont();
    }

    private Char getChar(TeXFont teXFont, int i11, boolean z11) {
        char upperCase = this.f141507c;
        if (z11 && Character.isLowerCase(upperCase)) {
            upperCase = Character.toUpperCase(this.f141507c);
        }
        String str = this.textStyle;
        return str == null ? teXFont.getDefaultChar(upperCase, i11) : teXFont.getChar(upperCase, str, i11);
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        String textStyle;
        if (this.textStyle == null && (textStyle = teXEnvironment.getTextStyle()) != null) {
            this.textStyle = textStyle;
        }
        boolean smallCap = teXEnvironment.getSmallCap();
        CharBox charBox = new CharBox(getChar(teXEnvironment.getTeXFont(), teXEnvironment.getStyle(), smallCap));
        return (smallCap && Character.isLowerCase(this.f141507c)) ? new ScaleBox(charBox, 0.800000011920929d, 0.800000011920929d) : charBox;
    }

    public char getCharacter() {
        return this.f141507c;
    }

    public boolean isMathMode() {
        return this.mathMode;
    }

    public String toString() {
        return "CharAtom: '" + this.f141507c + "'";
    }

    public CharAtom(char c11, String str) {
        this(c11, str, false);
    }
}
