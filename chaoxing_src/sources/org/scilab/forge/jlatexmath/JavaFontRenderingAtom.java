package org.scilab.forge.jlatexmath;

import org.scilab.forge.jlatexmath.TeXFormula;
import w80.C41159e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class JavaFontRenderingAtom extends Atom {
    private TeXFormula.FontInfos fontInfos;
    private String str;
    private int type;

    public JavaFontRenderingAtom(String str, int i11) {
        this.str = str;
        this.type = i11;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        C41159e c41159e;
        C41159e c41159e2;
        C41159e c41159e3;
        if (this.fontInfos == null) {
            return new JavaFontRenderingBox(this.str, this.type, DefaultTeXFont.getSizeFactor(teXEnvironment.getStyle()));
        }
        DefaultTeXFont defaultTeXFont = (DefaultTeXFont) teXEnvironment.getTeXFont();
        int i11 = (defaultTeXFont.isIt ? 2 : 0) | (defaultTeXFont.isBold ? 1 : 0);
        boolean z11 = defaultTeXFont.isRoman;
        if (defaultTeXFont.isSs) {
            TeXFormula.FontInfos fontInfos = this.fontInfos;
            String str = fontInfos.sansserif;
            if (str == null) {
                c41159e2 = new C41159e(fontInfos.serif, 0, 10);
                c41159e3 = c41159e2;
            } else {
                c41159e = new C41159e(str, 0, 10);
                c41159e3 = c41159e;
            }
        } else {
            TeXFormula.FontInfos fontInfos2 = this.fontInfos;
            String str2 = fontInfos2.serif;
            if (str2 == null) {
                c41159e2 = new C41159e(fontInfos2.sansserif, 0, 10);
                c41159e3 = c41159e2;
            } else {
                c41159e = new C41159e(str2, 0, 10);
                c41159e3 = c41159e;
            }
        }
        return new JavaFontRenderingBox(this.str, i11, DefaultTeXFont.getSizeFactor(teXEnvironment.getStyle()), c41159e3, z11);
    }

    public JavaFontRenderingAtom(String str, TeXFormula.FontInfos fontInfos) {
        this(str, 0);
        this.fontInfos = fontInfos;
    }
}
