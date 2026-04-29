package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.util.Log;
import com.ksyun.media.streamer.util.BitmapLoader;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyStylizeFilter extends ImgTexFilter {
    public static final int KSY_FILTER_STYLE_1977 = 0;
    public static final int KSY_FILTER_STYLE_AMARO = 1;
    public static final int KSY_FILTER_STYLE_BRANNAN = 2;
    public static final int KSY_FILTER_STYLE_EARLY_BIRD = 3;
    public static final int KSY_FILTER_STYLE_HEFE = 4;
    public static final int KSY_FILTER_STYLE_HUDSON = 5;
    public static final int KSY_FILTER_STYLE_INK = 6;
    public static final int KSY_FILTER_STYLE_LOMO = 7;
    public static final int KSY_FILTER_STYLE_LORD_KELVIN = 8;
    public static final int KSY_FILTER_STYLE_NASHVILLE = 9;
    public static final int KSY_FILTER_STYLE_RISE = 10;
    public static final int KSY_FILTER_STYLE_SIERRA = 11;
    public static final int KSY_FILTER_STYLE_SUTRO = 12;
    public static final int KSY_FILTER_STYLE_TOASTER = 13;
    public static final int KSY_FILTER_STYLE_VALENCIA = 14;
    public static final int KSY_FILTER_STYLE_WALDEN = 15;
    public static final int KSY_FILTER_STYLE_XPROLL = 16;
    public static final String KSY_RES_PATH = "assets://KSYResource/";

    /* renamed from: a */
    private static final String f107681a = "ImgBeautyStylizeFilter";

    /* renamed from: b */
    private static String[][] f107682b = {new String[]{"map_1977"}, new String[]{"blackboard_1024", "overlay_map", "amaro_map"}, new String[]{"brannan_process", "brannan_blowout", "brannan_contrast", "brannan_luma", "brannan_screen"}, new String[]{"early_bird_curves", "earlybird_overlay_map", "vignette_map", "earlybird_blowout", "earlybird_map"}, new String[]{"edge_burn", "hefe_map", "hefe_soft_light", "hefe_metal"}, new String[]{"hudson_background", "overlay_map", "hudson_map"}, new String[]{"inkwell_map"}, new String[]{"lomo_map", "vignette_map"}, new String[]{"kelvin_map"}, new String[]{"nashwi"}, new String[]{"blackboard_1024", "overlay_map", "rise_map"}, new String[]{"sierra_vignette", "overlay_map", "sierra_map"}, new String[]{"vignette_map", "sutro_metal", "soft_light", "sutro_edge_burn", "sutro_curves"}, new String[]{"toaster_metal", "toaster_soft_light", "toaster_curves", "toaster_overlay_map_warm", "toaster_color_shift"}, new String[]{"valencia_map", "valencia_gradient_map"}, new String[]{"walden_map", "vignette_map"}, new String[]{"xpro_map", "vignette_map"}};

    /* renamed from: c */
    private static int[] f107683c = {14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};
    protected int[] GL_TEXTURES;

    /* renamed from: d */
    private int f107684d;
    protected Bitmap[] mBitmaps;
    protected int[] mInputTex;
    protected int[] mInputTexLoc;
    protected int mTexNum;

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        for (int i11 = 0; i11 < this.mTexNum; i11++) {
            GLES20.glActiveTexture(this.GL_TEXTURES[i11]);
            GLES20.glBindTexture(3553, this.mInputTex[i11]);
            GLES20.glUniform1i(this.mInputTexLoc[i11], i11 + 3);
        }
    }

    public ImgBeautyStylizeFilter(GLRender gLRender, Context context, int i11) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", f107683c[i11]);
        this.GL_TEXTURES = new int[]{33987, 33988, 33989, 33990, 33991, 33992};
        this.f107684d = i11;
        String[] strArr = f107682b[i11];
        int length = strArr.length;
        this.mTexNum = length;
        this.mInputTexLoc = new int[length];
        this.mInputTex = new int[length];
        this.mBitmaps = new Bitmap[length];
        for (int i12 = 0; i12 < this.mTexNum; i12++) {
            this.mInputTex[i12] = -1;
            this.mBitmaps[i12] = BitmapLoader.loadBitmap(context, KSY_RES_PATH + strArr[i12] + ".png");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ImgStyleBaseFilter: bitmap ");
            sb2.append(strArr[i12]);
            Log.d(f107681a, sb2.toString());
        }
    }

    public int getStyleFilterId() {
        return this.f107684d;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        super.onInitialized();
        for (int i11 = 0; i11 < this.mTexNum; i11++) {
            int i12 = i11 + 2;
            this.mInputTexLoc[i11] = getUniformLocation(String.format("inputImageTexture%d", Integer.valueOf(i12)));
            GlUtil.checkGlError(String.format("inputImageTexture%d", Integer.valueOf(i12)));
            Bitmap bitmap = this.mBitmaps[i11];
            if (bitmap != null && !bitmap.isRecycled()) {
                GLES20.glActiveTexture(this.GL_TEXTURES[i11]);
                this.mInputTex[i11] = GlUtil.loadTexture(this.mBitmaps[i11], -1);
                this.mBitmaps[i11].recycle();
                this.mBitmaps[i11] = null;
            }
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        int i11 = this.mTexNum;
        if (i11 > 0) {
            GLES20.glDeleteTextures(i11, this.mInputTex, 0);
        }
    }
}
