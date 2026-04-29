package org.scilab.forge.jlatexmath;

import java.util.HashMap;
import java.util.Map;
import w80.C41159e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class FontInfo {
    public static final int NUMBER_OF_CHAR_CODES = 256;
    private static Map<Integer, FontInfo> fonts = new HashMap();
    private final Object base;
    private int boldId;
    protected final String boldVersion;
    private int[][] extensions;
    private C41159e font;
    private final int fontId;
    private final String fontName;
    private int itId;
    protected final String itVersion;
    private float[][] metrics;
    private CharFont[] nextLarger;
    private final String path;
    private final float quad;
    private int romanId;
    protected final String romanVersion;
    private final float space;
    private int ssId;
    protected final String ssVersion;
    private int ttId;
    protected final String ttVersion;
    private HashMap<Character, Character> unicode;
    private final float xHeight;
    private final Map<CharCouple, Character> lig = new HashMap();
    private final Map<CharCouple, Float> kern = new HashMap();
    private char skewChar = 65535;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CharCouple {
        private final char left;
        private final char right;

        public CharCouple(char c11, char c12) {
            this.left = c11;
            this.right = c12;
        }

        public boolean equals(Object obj) {
            CharCouple charCouple = (CharCouple) obj;
            return this.left == charCouple.left && this.right == charCouple.right;
        }

        public int hashCode() {
            return (this.left + this.right) % 128;
        }
    }

    public FontInfo(int i11, Object obj, String str, String str2, int i12, float f11, float f12, float f13, String str3, String str4, String str5, String str6, String str7) {
        this.unicode = null;
        this.fontId = i11;
        this.base = obj;
        this.path = str;
        this.fontName = str2;
        this.xHeight = f11;
        this.space = f12;
        this.quad = f13;
        this.boldVersion = str3;
        this.romanVersion = str4;
        this.ssVersion = str5;
        this.ttVersion = str6;
        this.itVersion = str7;
        if (i12 != 0) {
            this.unicode = new HashMap<>(i12);
        } else {
            i12 = 256;
        }
        this.metrics = new float[i12][];
        this.nextLarger = new CharFont[i12];
        this.extensions = new int[i12][];
        fonts.put(Integer.valueOf(i11), this);
    }

    public C41159e getFont() {
        if (this.font == null) {
            if (this.base == null) {
                this.font = DefaultTeXFontParser.createFont(this.path);
            } else {
                this.font = DefaultTeXFontParser.createFont(this.path);
            }
        }
        return this.font;
    }

    public void setBoldId(int i11) {
        if (i11 == -1) {
            i11 = this.fontId;
        }
        this.boldId = i11;
    }

    public void setItId(int i11) {
        if (i11 == -1) {
            i11 = this.fontId;
        }
        this.itId = i11;
    }

    public void setRomanId(int i11) {
        if (i11 == -1) {
            i11 = this.fontId;
        }
        this.romanId = i11;
    }

    public void setSsId(int i11) {
        if (i11 == -1) {
            i11 = this.fontId;
        }
        this.ssId = i11;
    }

    public void setTtId(int i11) {
        if (i11 == -1) {
            i11 = this.fontId;
        }
        this.ttId = i11;
    }

    public void addKern(char c11, char c12, float f11) {
        this.kern.put(new CharCouple(c11, c12), new Float(f11));
    }

    public void addLigature(char c11, char c12, char c13) {
        this.lig.put(new CharCouple(c11, c12), new Character(c13));
    }

    public int getBoldId() {
        return this.boldId;
    }

    public int[] getExtension(char c11) {
        HashMap<Character, Character> map = this.unicode;
        return map == null ? this.extensions[c11] : this.extensions[map.get(Character.valueOf(c11)).charValue()];
    }

    public int getId() {
        return this.fontId;
    }

    public int getItId() {
        return this.itId;
    }

    public float getKern(char c11, char c12, float f11) {
        Float f12 = this.kern.get(new CharCouple(c11, c12));
        if (f12 == null) {
            return 0.0f;
        }
        return f12.floatValue() * f11;
    }

    public CharFont getLigature(char c11, char c12) {
        Character ch2 = this.lig.get(new CharCouple(c11, c12));
        if (ch2 == null) {
            return null;
        }
        return new CharFont(ch2.charValue(), this.fontId);
    }

    public float[] getMetrics(char c11) {
        HashMap<Character, Character> map = this.unicode;
        return map == null ? this.metrics[c11] : this.metrics[map.get(Character.valueOf(c11)).charValue()];
    }

    public CharFont getNextLarger(char c11) {
        HashMap<Character, Character> map = this.unicode;
        return map == null ? this.nextLarger[c11] : this.nextLarger[map.get(Character.valueOf(c11)).charValue()];
    }

    public float getQuad(float f11) {
        return this.quad * f11;
    }

    public int getRomanId() {
        return this.romanId;
    }

    public char getSkewChar() {
        return this.skewChar;
    }

    public float getSpace(float f11) {
        return this.space * f11;
    }

    public int getSsId() {
        return this.ssId;
    }

    public int getTtId() {
        return this.ttId;
    }

    public float getXHeight(float f11) {
        return this.xHeight * f11;
    }

    public boolean hasSpace() {
        return this.space > 1.0E-7f;
    }

    public void setExtension(char c11, int[] iArr) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            this.extensions[c11] = iArr;
        } else {
            if (map.containsKey(Character.valueOf(c11))) {
                this.extensions[this.unicode.get(Character.valueOf(c11)).charValue()] = iArr;
                return;
            }
            char size = (char) this.unicode.size();
            this.unicode.put(Character.valueOf(c11), Character.valueOf(size));
            this.extensions[size] = iArr;
        }
    }

    public void setMetrics(char c11, float[] fArr) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            this.metrics[c11] = fArr;
        } else {
            if (map.containsKey(Character.valueOf(c11))) {
                this.metrics[this.unicode.get(Character.valueOf(c11)).charValue()] = fArr;
                return;
            }
            char size = (char) this.unicode.size();
            this.unicode.put(Character.valueOf(c11), Character.valueOf(size));
            this.metrics[size] = fArr;
        }
    }

    public void setNextLarger(char c11, char c12, int i11) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            this.nextLarger[c11] = new CharFont(c12, i11);
        } else {
            if (map.containsKey(Character.valueOf(c11))) {
                this.nextLarger[this.unicode.get(Character.valueOf(c11)).charValue()] = new CharFont(c12, i11);
                return;
            }
            char size = (char) this.unicode.size();
            this.unicode.put(Character.valueOf(c11), Character.valueOf(size));
            this.nextLarger[size] = new CharFont(c12, i11);
        }
    }

    public void setSkewChar(char c11) {
        this.skewChar = c11;
    }

    public static C41159e getFont(int i11) {
        return fonts.get(Integer.valueOf(i11)).getFont();
    }
}
