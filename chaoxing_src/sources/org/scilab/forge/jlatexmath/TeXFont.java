package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface TeXFont {
    public static final int NO_FONT = -1;

    TeXFont copy();

    TeXFont deriveFont(float f11);

    float getAxisHeight(int i11);

    float getBigOpSpacing1(int i11);

    float getBigOpSpacing2(int i11);

    float getBigOpSpacing3(int i11);

    float getBigOpSpacing4(int i11);

    float getBigOpSpacing5(int i11);

    boolean getBold();

    Char getChar(char c11, String str, int i11) throws TextStyleMappingNotFoundException;

    Char getChar(String str, int i11) throws SymbolMappingNotFoundException;

    Char getChar(CharFont charFont, int i11);

    Char getDefaultChar(char c11, int i11);

    float getDefaultRuleThickness(int i11);

    float getDenom1(int i11);

    float getDenom2(int i11);

    float getEM(int i11);

    Extension getExtension(Char r12, int i11);

    boolean getIt();

    float getKern(CharFont charFont, CharFont charFont2, int i11);

    CharFont getLigature(CharFont charFont, CharFont charFont2);

    int getMuFontId();

    Char getNextLarger(Char r12, int i11);

    float getNum1(int i11);

    float getNum2(int i11);

    float getNum3(int i11);

    float getQuad(int i11, int i12);

    boolean getRoman();

    float getScaleFactor();

    float getSize();

    float getSkew(CharFont charFont, int i11);

    float getSpace(int i11);

    boolean getSs();

    float getSub1(int i11);

    float getSub2(int i11);

    float getSubDrop(int i11);

    float getSup1(int i11);

    float getSup2(int i11);

    float getSup3(int i11);

    float getSupDrop(int i11);

    boolean getTt();

    float getXHeight(int i11, int i12);

    boolean hasNextLarger(Char r12);

    boolean hasSpace(int i11);

    boolean isExtensionChar(Char r12);

    TeXFont scaleFont(float f11);

    void setBold(boolean z11);

    void setIt(boolean z11);

    void setRoman(boolean z11);

    void setSs(boolean z11);

    void setTt(boolean z11);
}
