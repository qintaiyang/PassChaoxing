package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class Glue {
    private static final int[][][] glueTable;
    private static Glue[] glueTypes;
    private final String name;
    private final float shrink;
    private final float space;
    private final float stretch;

    public static Box get(int i11, int i12, TeXEnvironment teXEnvironment) {
        if (i11 > 7) {
            i11 = 0;
        }
        if (i12 > 7) {
            i12 = 0;
        }
        return glueTypes[glueTable[i11][i12][teXEnvironment.getStyle() / 2]].createBox(teXEnvironment);
    }

    static {
        GlueSettingsParser glueSettingsParser = new GlueSettingsParser();
        glueTypes = glueSettingsParser.getGlueTypes();
        glueTable = glueSettingsParser.createGlueTable();
    }

    public String getName() {
        return this.name;
    }

    public Glue(float f11, float f12, float f13, String str) {
        this.space = f11;
        this.stretch = f12;
        this.shrink = f13;
        this.name = str;
    }

    private Box createBox(TeXEnvironment teXEnvironment) {
        TeXFont teXFont = teXEnvironment.getTeXFont();
        float quad = teXFont.getQuad(teXEnvironment.getStyle(), teXFont.getMuFontId());
        return new GlueBox((this.space / 18.0f) * quad, (this.stretch / 18.0f) * quad, (this.shrink / 18.0f) * quad);
    }
}
