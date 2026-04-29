package org.scilab.forge.jlatexmath;

import b10.C2852g;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import w80.C41157c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class ColorAtom extends Atom implements Row {
    public static Map<String, C41157c> Colors = new HashMap();
    private final C41157c background;
    private final C41157c color;
    private final RowAtom elements;

    public ColorAtom(Atom atom, C41157c c41157c, C41157c c41157c2) {
        this.elements = new RowAtom(atom);
        this.background = c41157c;
        this.color = c41157c2;
    }

    private static void initColors() {
        Colors.put(C2852g.f2830a, C41157c.f149452b);
        Colors.put(C2852g.f2831b, C41157c.f149453c);
        Colors.put("red", C41157c.f149454d);
        Colors.put("green", C41157c.f149455e);
        Colors.put("blue", C41157c.f149456f);
        Colors.put("cyan", C41157c.f149457g);
        Colors.put("magenta", C41157c.f149458h);
        Colors.put("yellow", C41157c.f149459i);
        Colors.put("greenyellow", convColor(0.15f, 0.0f, 0.69f, 0.0f));
        Colors.put("goldenrod", convColor(0.0f, 0.1f, 0.84f, 0.0f));
        Colors.put("dandelion", convColor(0.0f, 0.29f, 0.84f, 0.0f));
        Colors.put("apricot", convColor(0.0f, 0.32f, 0.52f, 0.0f));
        Colors.put("peach", convColor(0.0f, 0.5f, 0.7f, 0.0f));
        Colors.put("melon", convColor(0.0f, 0.46f, 0.5f, 0.0f));
        Colors.put("yelloworange", convColor(0.0f, 0.42f, 1.0f, 0.0f));
        Colors.put("orange", convColor(0.0f, 0.61f, 0.87f, 0.0f));
        Colors.put("burntorange", convColor(0.0f, 0.51f, 1.0f, 0.0f));
        Colors.put("bittersweet", convColor(0.0f, 0.75f, 1.0f, 0.24f));
        Colors.put("redorange", convColor(0.0f, 0.77f, 0.87f, 0.0f));
        Colors.put("mahogany", convColor(0.0f, 0.85f, 0.87f, 0.35f));
        Colors.put("maroon", convColor(0.0f, 0.87f, 0.68f, 0.32f));
        Colors.put("brickred", convColor(0.0f, 0.89f, 0.94f, 0.28f));
        Colors.put("orangered", convColor(0.0f, 1.0f, 0.5f, 0.0f));
        Colors.put("rubinered", convColor(0.0f, 1.0f, 0.13f, 0.0f));
        Colors.put("wildstrawberry", convColor(0.0f, 0.96f, 0.39f, 0.0f));
        Colors.put("salmon", convColor(0.0f, 0.53f, 0.38f, 0.0f));
        Colors.put("carnationpink", convColor(0.0f, 0.63f, 0.0f, 0.0f));
        Colors.put("magenta", convColor(0.0f, 1.0f, 0.0f, 0.0f));
        Colors.put("violetred", convColor(0.0f, 0.81f, 0.0f, 0.0f));
        Colors.put("rhodamine", convColor(0.0f, 0.82f, 0.0f, 0.0f));
        Colors.put("mulberry", convColor(0.34f, 0.9f, 0.0f, 0.02f));
        Colors.put("redviolet", convColor(0.07f, 0.9f, 0.0f, 0.34f));
        Colors.put("fuchsia", convColor(0.47f, 0.91f, 0.0f, 0.08f));
        Colors.put("lavender", convColor(0.0f, 0.48f, 0.0f, 0.0f));
        Colors.put("thistle", convColor(0.12f, 0.59f, 0.0f, 0.0f));
        Colors.put("orchid", convColor(0.32f, 0.64f, 0.0f, 0.0f));
        Colors.put("darkorchid", convColor(0.4f, 0.8f, 0.2f, 0.0f));
        Colors.put("purple", convColor(0.45f, 0.86f, 0.0f, 0.0f));
        Colors.put("plum", convColor(0.5f, 1.0f, 0.0f, 0.0f));
        Colors.put("violet", convColor(0.79f, 0.88f, 0.0f, 0.0f));
        Colors.put("royalpurple", convColor(0.75f, 0.9f, 0.0f, 0.0f));
        Colors.put("blueviolet", convColor(0.86f, 0.91f, 0.0f, 0.04f));
        Colors.put("periwinkle", convColor(0.57f, 0.55f, 0.0f, 0.0f));
        Colors.put("cadetblue", convColor(0.62f, 0.57f, 0.23f, 0.0f));
        Colors.put("cornflowerblue", convColor(0.65f, 0.13f, 0.0f, 0.0f));
        Colors.put("midnightblue", convColor(0.98f, 0.13f, 0.0f, 0.43f));
        Colors.put("navyblue", convColor(0.94f, 0.54f, 0.0f, 0.0f));
        Colors.put("royalblue", convColor(1.0f, 0.5f, 0.0f, 0.0f));
        Colors.put("cerulean", convColor(0.94f, 0.11f, 0.0f, 0.0f));
        Colors.put("processblue", convColor(0.96f, 0.0f, 0.0f, 0.0f));
        Colors.put("skyblue", convColor(0.62f, 0.0f, 0.12f, 0.0f));
        Colors.put("turquoise", convColor(0.85f, 0.0f, 0.2f, 0.0f));
        Colors.put("tealblue", convColor(0.86f, 0.0f, 0.34f, 0.02f));
        Colors.put("aquamarine", convColor(0.82f, 0.0f, 0.3f, 0.0f));
        Colors.put("bluegreen", convColor(0.85f, 0.0f, 0.33f, 0.0f));
        Colors.put("emerald", convColor(1.0f, 0.0f, 0.5f, 0.0f));
        Colors.put("junglegreen", convColor(0.99f, 0.0f, 0.52f, 0.0f));
        Colors.put("seagreen", convColor(0.69f, 0.0f, 0.5f, 0.0f));
        Colors.put("forestgreen", convColor(0.91f, 0.0f, 0.88f, 0.12f));
        Colors.put("pinegreen", convColor(0.92f, 0.0f, 0.59f, 0.25f));
        Colors.put("limegreen", convColor(0.5f, 0.0f, 1.0f, 0.0f));
        Colors.put("yellowgreen", convColor(0.44f, 0.0f, 0.74f, 0.0f));
        Colors.put("springgreen", convColor(0.26f, 0.0f, 0.76f, 0.0f));
        Colors.put("olivegreen", convColor(0.64f, 0.0f, 0.95f, 0.4f));
        Colors.put("rawsienna", convColor(0.0f, 0.72f, 1.0f, 0.45f));
        Colors.put("sepia", convColor(0.0f, 0.83f, 1.0f, 0.7f));
        Colors.put("brown", convColor(0.0f, 0.81f, 1.0f, 0.6f));
        Colors.put("tan", convColor(0.14f, 0.42f, 0.56f, 0.0f));
        Colors.put("gray", convColor(0.0f, 0.0f, 0.0f, 0.5f));
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public Box createBox(TeXEnvironment teXEnvironment) {
        teXEnvironment.isColored = true;
        TeXEnvironment teXEnvironmentCopy = teXEnvironment.copy();
        C41157c c41157c = this.background;
        if (c41157c != null) {
            teXEnvironmentCopy.setBackground(c41157c);
        }
        C41157c c41157c2 = this.color;
        if (c41157c2 != null) {
            teXEnvironmentCopy.setColor(c41157c2);
        }
        return this.elements.createBox(teXEnvironmentCopy);
    }

    static {
        initColors();
    }

    private static C41157c convColor(float f11, float f12, float f13, float f14) {
        float f15 = 1.0f - f14;
        return new C41157c((1.0f - f11) * f15, (1.0f - f12) * f15, f15 * (1.0f - f13));
    }

    public static C41157c getColor(String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.length() >= 1) {
                if (strTrim.charAt(0) == '#') {
                    return C41157c.m166535a(strTrim);
                }
                if (strTrim.indexOf(44) != -1 || strTrim.indexOf(59) != -1) {
                    StringTokenizer stringTokenizer = new StringTokenizer(strTrim, ";,");
                    int iCountTokens = stringTokenizer.countTokens();
                    if (iCountTokens == 3) {
                        try {
                            String strTrim2 = stringTokenizer.nextToken().trim();
                            String strTrim3 = stringTokenizer.nextToken().trim();
                            String strTrim4 = stringTokenizer.nextToken().trim();
                            float f11 = Float.parseFloat(strTrim2);
                            float f12 = Float.parseFloat(strTrim3);
                            float f13 = Float.parseFloat(strTrim4);
                            return (f11 == ((float) ((int) f11)) && f12 == ((float) ((int) f12)) && f13 == ((float) ((int) f13)) && strTrim2.indexOf(46) == -1 && strTrim3.indexOf(46) == -1 && strTrim4.indexOf(46) == -1) ? new C41157c((int) Math.min(255.0f, Math.max(0.0f, f11)), (int) Math.min(255.0f, Math.max(0.0f, f12)), (int) Math.min(255.0f, Math.max(0.0f, f13))) : new C41157c(Math.min(1.0f, Math.max(0.0f, f11)), Math.min(1.0f, Math.max(0.0f, f12)), Math.min(1.0f, Math.max(0.0f, f13)));
                        } catch (NumberFormatException unused) {
                            return C41157c.f149452b;
                        }
                    }
                    if (iCountTokens == 4) {
                        try {
                            return convColor(Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))), Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))), Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))), Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))));
                        } catch (NumberFormatException unused2) {
                            return C41157c.f149452b;
                        }
                    }
                }
                C41157c c41157c = Colors.get(strTrim.toLowerCase());
                if (c41157c != null) {
                    return c41157c;
                }
                if (strTrim.indexOf(46) != -1) {
                    try {
                        float fMin = Math.min(1.0f, Math.max(Float.parseFloat(strTrim), 0.0f));
                        return new C41157c(fMin, fMin, fMin);
                    } catch (NumberFormatException unused3) {
                    }
                }
                return C41157c.m166535a("#" + strTrim);
            }
        }
        return C41157c.f149452b;
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getLeftType() {
        return this.elements.getLeftType();
    }

    @Override // org.scilab.forge.jlatexmath.Atom
    public int getRightType() {
        return this.elements.getRightType();
    }

    @Override // org.scilab.forge.jlatexmath.Row
    public void setPreviousAtom(Dummy dummy) {
        this.elements.setPreviousAtom(dummy);
    }

    public ColorAtom(C41157c c41157c, C41157c c41157c2, ColorAtom colorAtom) {
        this.elements = new RowAtom(colorAtom.elements);
        this.background = c41157c == null ? colorAtom.background : c41157c;
        this.color = c41157c2 == null ? colorAtom.color : c41157c2;
    }
}
