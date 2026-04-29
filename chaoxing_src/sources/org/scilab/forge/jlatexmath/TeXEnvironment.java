package org.scilab.forge.jlatexmath;

import w80.C41157c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TeXEnvironment {
    private C41157c background;
    private C41157c color;
    private float interline;
    private int interlineUnit;
    public boolean isColored;
    private int lastFontId;
    private float scaleFactor;
    private boolean smallCap;
    private int style;
    private String textStyle;
    private float textwidth;

    /* renamed from: tf */
    private TeXFont f141556tf;

    public TeXEnvironment(int i11, TeXFont teXFont) {
        this(i11, teXFont, (C41157c) null, (C41157c) null);
    }

    public TeXEnvironment copy() {
        return new TeXEnvironment(this.style, this.scaleFactor, this.f141556tf, this.background, this.color, this.textStyle, this.smallCap);
    }

    public void reset() {
        this.color = null;
        this.background = null;
    }

    public TeXEnvironment(int i11, TeXFont teXFont, int i12, float f11) {
        this(i11, teXFont, (C41157c) null, (C41157c) null);
        this.textwidth = f11 * SpaceAtom.getFactor(i12, this);
    }

    public TeXEnvironment copy(TeXFont teXFont) {
        TeXEnvironment teXEnvironment = new TeXEnvironment(this.style, this.scaleFactor, teXFont, this.background, this.color, this.textStyle, this.smallCap);
        teXEnvironment.textwidth = this.textwidth;
        teXEnvironment.interline = this.interline;
        teXEnvironment.interlineUnit = this.interlineUnit;
        return teXEnvironment;
    }

    public C41157c getBackground() {
        return this.background;
    }

    public C41157c getColor() {
        return this.color;
    }

    public float getInterline() {
        return this.interline * SpaceAtom.getFactor(this.interlineUnit, this);
    }

    public int getLastFontId() {
        int i11 = this.lastFontId;
        return i11 == -1 ? this.f141556tf.getMuFontId() : i11;
    }

    public float getScaleFactor() {
        return this.scaleFactor;
    }

    public float getSize() {
        return this.f141556tf.getSize();
    }

    public boolean getSmallCap() {
        return this.smallCap;
    }

    public float getSpace() {
        return this.f141556tf.getSpace(this.style) * this.f141556tf.getScaleFactor();
    }

    public int getStyle() {
        return this.style;
    }

    public TeXFont getTeXFont() {
        return this.f141556tf;
    }

    public String getTextStyle() {
        return this.textStyle;
    }

    public float getTextwidth() {
        return this.textwidth;
    }

    public void setBackground(C41157c c41157c) {
        this.background = c41157c;
    }

    public void setColor(C41157c c41157c) {
        this.color = c41157c;
    }

    public void setInterline(int i11, float f11) {
        this.interline = f11;
        this.interlineUnit = i11;
    }

    public void setLastFontId(int i11) {
        this.lastFontId = i11;
    }

    public void setScaleFactor(float f11) {
        this.scaleFactor = f11;
    }

    public void setSmallCap(boolean z11) {
        this.smallCap = z11;
    }

    public void setStyle(int i11) {
        this.style = i11;
    }

    public void setTextStyle(String str) {
        this.textStyle = str;
    }

    public TeXEnvironment crampStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i11 = this.style;
        if (i11 % 2 != 1) {
            i11++;
        }
        teXEnvironmentCopy.style = i11;
        return teXEnvironmentCopy;
    }

    public TeXEnvironment denomStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i11 = this.style;
        teXEnvironmentCopy.style = (((i11 / 2) * 2) + 3) - ((i11 / 6) * 2);
        return teXEnvironmentCopy;
    }

    public TeXEnvironment numStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i11 = this.style;
        teXEnvironmentCopy.style = (i11 + 2) - ((i11 / 6) * 2);
        return teXEnvironmentCopy;
    }

    public TeXEnvironment rootStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        teXEnvironmentCopy.style = 6;
        return teXEnvironmentCopy;
    }

    public void setTextwidth(int i11, float f11) {
        this.textwidth = f11 * SpaceAtom.getFactor(i11, this);
    }

    public TeXEnvironment subStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        teXEnvironmentCopy.style = ((this.style / 4) * 2) + 5;
        return teXEnvironmentCopy;
    }

    public TeXEnvironment supStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i11 = this.style;
        teXEnvironmentCopy.style = ((i11 / 4) * 2) + 4 + (i11 % 2);
        return teXEnvironmentCopy;
    }

    private TeXEnvironment(int i11, TeXFont teXFont, C41157c c41157c, C41157c c41157c2) {
        this.lastFontId = -1;
        this.textwidth = Float.POSITIVE_INFINITY;
        this.scaleFactor = 1.0f;
        this.isColored = false;
        this.style = i11;
        this.f141556tf = teXFont;
        this.background = c41157c;
        this.color = c41157c2;
        setInterline(1, 1.0f);
    }

    private TeXEnvironment(int i11, float f11, TeXFont teXFont, C41157c c41157c, C41157c c41157c2, String str, boolean z11) {
        this.lastFontId = -1;
        this.textwidth = Float.POSITIVE_INFINITY;
        this.isColored = false;
        this.style = i11;
        this.scaleFactor = f11;
        this.f141556tf = teXFont;
        this.textStyle = str;
        this.smallCap = z11;
        this.background = c41157c;
        this.color = c41157c2;
        setInterline(1, 1.0f);
    }
}
