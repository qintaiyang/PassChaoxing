package org.scilab.forge.jlatexmath;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.Character;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import v80.AbstractC40698a;
import w80.C41159e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class DefaultTeXFont implements TeXFont {
    protected static final int BOT = 3;
    protected static final int CAPITALS = 1;
    protected static final int DEPTH = 2;
    protected static final int HEIGHT = 1;

    /* renamed from: IT */
    protected static final int f141510IT = 3;
    protected static final int MID = 1;
    protected static final int NONE = -1;
    protected static final int NUMBERS = 0;
    protected static final int REP = 2;
    protected static final int SMALL = 2;
    protected static final int TOP = 0;
    protected static final int UNICODE = 3;
    protected static final int WIDTH = 0;
    private static String[] defaultTextStyleMappings = null;
    private static FontInfo[] fontInfo = null;
    private static Map<String, Number> generalSettings = null;
    private static boolean magnificationEnable = true;
    private static Map<String, Float> parameters;
    private static Map<String, CharFont> symbolMappings;
    private static Map<String, CharFont[]> textStyleMappings;
    protected float factor;
    public boolean isBold;
    public boolean isIt;
    public boolean isRoman;
    public boolean isSs;
    public boolean isTt;
    private final float size;
    public static List<Character.UnicodeBlock> loadedAlphabets = new ArrayList();
    public static Map<Character.UnicodeBlock, AlphabetRegistration> registeredAlphabets = new HashMap();

    static {
        fontInfo = new FontInfo[0];
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser();
        loadedAlphabets.add(Character.UnicodeBlock.of('a'));
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        parameters = defaultTeXFontParser.parseParameters();
        textStyleMappings = defaultTeXFontParser.parseTextStyleMappings();
        defaultTextStyleMappings = defaultTeXFontParser.parseDefaultTextStyleMappings();
        symbolMappings = defaultTeXFontParser.parseSymbolMappings();
        Map<String, Number> generalSettings2 = defaultTeXFontParser.parseGeneralSettings();
        generalSettings = generalSettings2;
        generalSettings2.put("textfactor", 1);
        int iIntValue = generalSettings.get(DefaultTeXFontParser.MUFONTID_ATTR).intValue();
        if (iIntValue >= 0) {
            FontInfo[] fontInfoArr = fontInfo;
            if (iIntValue < fontInfoArr.length && fontInfoArr[iIntValue] != null) {
                return;
            }
        }
        throw new XMLResourceParseException(DefaultTeXFontParser.RESOURCE_NAME, DefaultTeXFontParser.GEN_SET_EL, DefaultTeXFontParser.MUFONTID_ATTR, "contains an unknown font id!");
    }

    public DefaultTeXFont(float f11) {
        this.factor = 1.0f;
        this.isBold = false;
        this.isRoman = false;
        this.isSs = false;
        this.isTt = false;
        this.isIt = false;
        this.size = f11;
    }

    public static void addAlphabet(Character.UnicodeBlock unicodeBlock, InputStream inputStream, String str, InputStream inputStream2, String str2, InputStream inputStream3, String str3) throws ResourceParseException {
        if (loadedAlphabets.contains(unicodeBlock)) {
            return;
        }
        addTeXFontDescription(inputStream, str);
        SymbolAtom.addSymbolAtom(inputStream2, str2);
        TeXFormula.addSymbolMappings(inputStream3, str3);
        loadedAlphabets.add(unicodeBlock);
    }

    public static void addTeXFontDescription(String str) throws ResourceParseException {
        try {
            addTeXFontDescription(new FileInputStream(str), str);
        } catch (FileNotFoundException e11) {
            throw new ResourceParseException(str, e11);
        }
    }

    private Char getChar(char c11, CharFont[] charFontArr, int i11) {
        char c12;
        int i12;
        if (c11 >= '0' && c11 <= '9') {
            i12 = c11 - '0';
            c12 = 0;
        } else if (c11 >= 'a' && c11 <= 'z') {
            i12 = c11 - 'a';
            c12 = 2;
        } else if (c11 < 'A' || c11 > 'Z') {
            c12 = 3;
            i12 = c11;
        } else {
            i12 = c11 - 'A';
            c12 = 1;
        }
        CharFont charFont = charFontArr[c12];
        return charFont == null ? getDefaultChar(c11, i11) : getChar(new CharFont((char) (charFont.f141509c + i12), charFont.fontId), i11);
    }

    public static float getSizeFactor(int i11) {
        if (i11 < 2) {
            return 1.0f;
        }
        return i11 < 4 ? generalSettings.get("textfactor").floatValue() : i11 < 6 ? generalSettings.get("scriptfactor").floatValue() : generalSettings.get("scriptscriptfactor").floatValue();
    }

    public static void enableMagnification(boolean z11) {
        magnificationEnable = z11;
    }

    private Metrics getMetrics(CharFont charFont, float f11) {
        float[] metrics = fontInfo[charFont.fontId].getMetrics(charFont.f141509c);
        return new Metrics(metrics[0], metrics[1], metrics[2], metrics[3], f11 * TeXFormula.PIXELS_PER_POINT, f11);
    }

    private static float getParameter(String str) {
        Float f11 = parameters.get(str);
        if (f11 == null) {
            return 0.0f;
        }
        return f11.floatValue();
    }

    public static void setMagnification(float f11) {
        if (magnificationEnable) {
            TeXIcon.magFactor = f11 / 1000.0f;
        }
    }

    public static void setMathSizes(float f11, float f12, float f13, float f14) {
        if (magnificationEnable) {
            generalSettings.put("scriptfactor", Float.valueOf(Math.abs(f13 / f11)));
            generalSettings.put("scriptscriptfactor", Float.valueOf(Math.abs(f14 / f11)));
            generalSettings.put("textfactor", Float.valueOf(Math.abs(f12 / f11)));
            TeXIcon.defaultSize = Math.abs(f11);
        }
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public TeXFont copy() {
        return new DefaultTeXFont(this.size, this.factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public TeXFont deriveFont(float f11) {
        return new DefaultTeXFont(f11, this.factor, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getAxisHeight(int i11) {
        return getParameter("axisheight") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getBigOpSpacing1(int i11) {
        return getParameter("bigopspacing1") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getBigOpSpacing2(int i11) {
        return getParameter("bigopspacing2") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getBigOpSpacing3(int i11) {
        return getParameter("bigopspacing3") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getBigOpSpacing4(int i11) {
        return getParameter("bigopspacing4") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getBigOpSpacing5(int i11) {
        return getParameter("bigopspacing5") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean getBold() {
        return this.isBold;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public Char getDefaultChar(char c11, int i11) {
        return (c11 < '0' || c11 > '9') ? (c11 < 'a' || c11 > 'z') ? getChar(c11, defaultTextStyleMappings[1], i11) : getChar(c11, defaultTextStyleMappings[2], i11) : getChar(c11, defaultTextStyleMappings[0], i11);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getDefaultRuleThickness(int i11) {
        return getParameter("defaultrulethickness") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getDenom1(int i11) {
        return getParameter("denom1") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getDenom2(int i11) {
        return getParameter("denom2") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean getIt() {
        return this.isIt;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getKern(CharFont charFont, CharFont charFont2, int i11) {
        int i12 = charFont.fontId;
        if (i12 == charFont2.fontId) {
            return fontInfo[i12].getKern(charFont.f141509c, charFont2.f141509c, getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT);
        }
        return 0.0f;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public CharFont getLigature(CharFont charFont, CharFont charFont2) {
        int i11 = charFont.fontId;
        if (i11 == charFont2.fontId) {
            return fontInfo[i11].getLigature(charFont.f141509c, charFont2.f141509c);
        }
        return null;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public int getMuFontId() {
        return generalSettings.get(DefaultTeXFontParser.MUFONTID_ATTR).intValue();
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public Char getNextLarger(Char r52, int i11) {
        CharFont nextLarger = fontInfo[r52.getFontCode()].getNextLarger(r52.getChar());
        return new Char(nextLarger.f141509c, fontInfo[nextLarger.fontId].getFont(), nextLarger.fontId, getMetrics(nextLarger, getSizeFactor(i11)));
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getNum1(int i11) {
        return getParameter("num1") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getNum2(int i11) {
        return getParameter("num2") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getNum3(int i11) {
        return getParameter("num3") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getQuad(int i11, int i12) {
        return fontInfo[i12].getQuad(getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean getRoman() {
        return this.isRoman;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getScaleFactor() {
        return this.factor;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSize() {
        return this.size;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSkew(CharFont charFont, int i11) {
        char skewChar = fontInfo[charFont.fontId].getSkewChar();
        if (skewChar == 65535) {
            return 0.0f;
        }
        return getKern(charFont, new CharFont(skewChar, charFont.fontId), i11);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSpace(int i11) {
        return fontInfo[generalSettings.get(DefaultTeXFontParser.SPACEFONTID_ATTR).intValue()].getSpace(getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean getSs() {
        return this.isSs;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSub1(int i11) {
        return getParameter("sub1") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSub2(int i11) {
        return getParameter("sub2") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSubDrop(int i11) {
        return getParameter("subdrop") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSup1(int i11) {
        return getParameter("sup1") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSup2(int i11) {
        return getParameter("sup2") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSup3(int i11) {
        return getParameter("sup3") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getSupDrop(int i11) {
        return getParameter("supdrop") * getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean getTt() {
        return this.isTt;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getXHeight(int i11, int i12) {
        return fontInfo[i12].getXHeight(getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean hasNextLarger(Char r32) {
        return fontInfo[r32.getFontCode()].getNextLarger(r32.getChar()) != null;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean hasSpace(int i11) {
        return fontInfo[i11].hasSpace();
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public boolean isExtensionChar(Char r32) {
        return fontInfo[r32.getFontCode()].getExtension(r32.getChar()) != null;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public TeXFont scaleFont(float f11) {
        return new DefaultTeXFont(this.size, f11, this.isBold, this.isRoman, this.isSs, this.isTt, this.isIt);
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public void setBold(boolean z11) {
        this.isBold = z11;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public void setIt(boolean z11) {
        this.isIt = z11;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public void setRoman(boolean z11) {
        this.isRoman = z11;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public void setSs(boolean z11) {
        this.isSs = z11;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public void setTt(boolean z11) {
        this.isTt = z11;
    }

    public static void registerAlphabet(AlphabetRegistration alphabetRegistration) {
        for (Character.UnicodeBlock unicodeBlock : alphabetRegistration.getUnicodeBlock()) {
            registeredAlphabets.put(unicodeBlock, alphabetRegistration);
        }
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public float getEM(int i11) {
        return getSizeFactor(i11) * TeXFormula.PIXELS_PER_POINT;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public Extension getExtension(Char r102, int i11) {
        C41159e font = r102.getFont();
        int fontCode = r102.getFontCode();
        float sizeFactor = getSizeFactor(i11);
        int[] extension = fontInfo[fontCode].getExtension(r102.getChar());
        Char[] charArr = new Char[extension.length];
        for (int i12 = 0; i12 < extension.length; i12++) {
            int i13 = extension[i12];
            if (i13 == -1) {
                charArr[i12] = null;
            } else {
                charArr[i12] = new Char((char) i13, font, fontCode, getMetrics(new CharFont((char) i13, fontCode), sizeFactor));
            }
        }
        return new Extension(charArr[0], charArr[1], charArr[2], charArr[3]);
    }

    public static void addTeXFontDescription(InputStream inputStream, String str) throws ResourceParseException {
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser(inputStream, str);
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        textStyleMappings.putAll(defaultTeXFontParser.parseTextStyleMappings());
        symbolMappings.putAll(defaultTeXFontParser.parseSymbolMappings());
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public Char getChar(char c11, String str, int i11) throws TextStyleMappingNotFoundException {
        CharFont[] charFontArr = textStyleMappings.get(str);
        if (charFontArr != null) {
            return getChar(c11, charFontArr, i11);
        }
        throw new TextStyleMappingNotFoundException(str);
    }

    public static void addAlphabet(Object obj, Character.UnicodeBlock[] unicodeBlockArr, String str) throws ResourceParseException {
        boolean z11 = false;
        for (int i11 = 0; !z11 && i11 < unicodeBlockArr.length; i11++) {
            z11 = loadedAlphabets.contains(unicodeBlockArr[i11]) || z11;
        }
        if (z11) {
            return;
        }
        TeXParser.isLoading = true;
        addTeXFontDescription(obj, AbstractC40698a.m165539b(str), str);
        for (Character.UnicodeBlock unicodeBlock : unicodeBlockArr) {
            loadedAlphabets.add(unicodeBlock);
        }
        TeXParser.isLoading = false;
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public Char getChar(CharFont charFont, int i11) {
        float sizeFactor = getSizeFactor(i11);
        boolean z11 = this.isBold;
        int itId = z11 ? charFont.boldFontId : charFont.fontId;
        FontInfo fontInfo2 = fontInfo[itId];
        if (z11 && charFont.fontId == charFont.boldFontId) {
            itId = fontInfo2.getBoldId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.f141509c, itId, i11);
        }
        if (this.isRoman) {
            itId = fontInfo2.getRomanId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.f141509c, itId, i11);
        }
        if (this.isSs) {
            itId = fontInfo2.getSsId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.f141509c, itId, i11);
        }
        if (this.isTt) {
            itId = fontInfo2.getTtId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.f141509c, itId, i11);
        }
        if (this.isIt) {
            itId = fontInfo2.getItId();
            fontInfo2 = fontInfo[itId];
            charFont = new CharFont(charFont.f141509c, itId, i11);
        }
        return new Char(charFont.f141509c, fontInfo2.getFont(), itId, getMetrics(charFont, this.factor * sizeFactor));
    }

    public static void addTeXFontDescription(Object obj, InputStream inputStream, String str) throws ResourceParseException {
        DefaultTeXFontParser defaultTeXFontParser = new DefaultTeXFontParser(obj, inputStream, str);
        fontInfo = defaultTeXFontParser.parseFontDescriptions(fontInfo);
        defaultTeXFontParser.parseExtraPath();
        textStyleMappings.putAll(defaultTeXFontParser.parseTextStyleMappings());
        symbolMappings.putAll(defaultTeXFontParser.parseSymbolMappings());
    }

    public DefaultTeXFont(float f11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this(f11, 1.0f, z11, z12, z13, z14, z15);
    }

    public DefaultTeXFont(float f11, float f12, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.size = f11;
        this.factor = f12;
        this.isBold = z11;
        this.isRoman = z12;
        this.isSs = z13;
        this.isTt = z14;
        this.isIt = z15;
    }

    public static void addAlphabet(Character.UnicodeBlock unicodeBlock, String str) throws ResourceParseException {
        String str2 = "fonts/" + str + "/language_" + str + ".xml";
        String str3 = "fonts/" + str + "/symbols_" + str + ".xml";
        String str4 = "fonts/" + str + "/mappings_" + str + ".xml";
        try {
            addAlphabet(unicodeBlock, AbstractC40698a.m165539b(str2), str2, AbstractC40698a.m165539b(str3), str3, AbstractC40698a.m165539b(str4), str4);
        } catch (FontAlreadyLoadedException unused) {
        }
    }

    public static void addAlphabet(AlphabetRegistration alphabetRegistration) {
        if (alphabetRegistration != null) {
            try {
                addAlphabet(alphabetRegistration.getPackage(), alphabetRegistration.getUnicodeBlock(), alphabetRegistration.getTeXFontFileName());
            } catch (AlphabetRegistrationException e11) {
                System.err.println(e11.toString());
            } catch (FontAlreadyLoadedException unused) {
            }
        }
    }

    @Override // org.scilab.forge.jlatexmath.TeXFont
    public Char getChar(String str, int i11) throws SymbolMappingNotFoundException {
        CharFont charFont = symbolMappings.get(str);
        if (charFont != null) {
            return getChar(charFont, i11);
        }
        throw new SymbolMappingNotFoundException(str);
    }
}
