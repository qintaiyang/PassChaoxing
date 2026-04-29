package org.scilab.forge.jlatexmath;

import w80.C41159e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class Char {

    /* renamed from: c */
    private final char f141505c;
    private final C41159e font;
    private final int fontCode;

    /* renamed from: m */
    private final Metrics f141506m;

    public char getChar() {
        return this.f141505c;
    }

    public CharFont getCharFont() {
        return new CharFont(this.f141505c, this.fontCode);
    }

    public float getDepth() {
        return this.f141506m.getDepth();
    }

    public C41159e getFont() {
        return this.font;
    }

    public int getFontCode() {
        return this.fontCode;
    }

    public float getHeight() {
        return this.f141506m.getHeight();
    }

    public float getItalic() {
        return this.f141506m.getItalic();
    }

    public Metrics getMetrics() {
        return this.f141506m;
    }

    public float getWidth() {
        return this.f141506m.getWidth();
    }

    public Char(char c11, C41159e c41159e, int i11, Metrics metrics) {
        this.font = c41159e;
        this.fontCode = i11;
        this.f141505c = c11;
        this.f141506m = metrics;
    }
}
