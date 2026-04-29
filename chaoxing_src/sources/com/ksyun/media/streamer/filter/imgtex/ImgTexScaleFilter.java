package com.ksyun.media.streamer.filter.imgtex;

import android.graphics.RectF;
import android.util.Log;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexScaleFilter extends ImgTexFilter {
    public static final int SCALING_MODE_BEST_FIT = 1;
    public static final int SCALING_MODE_CENTER_CROP = 2;
    public static final int SCALING_MODE_FULL_FILL = 0;

    /* renamed from: a */
    private static final String f107825a = "ImgTexScaleFilter";

    /* renamed from: b */
    private int f107826b;

    /* renamed from: c */
    private FloatBuffer f107827c;

    /* renamed from: d */
    private FloatBuffer f107828d;

    /* renamed from: e */
    private ImgTexFormat f107829e;

    /* renamed from: f */
    private ImgTexFormat f107830f;

    /* renamed from: g */
    private int f107831g;

    /* renamed from: a */
    private void m114322a(ImgTexFormat imgTexFormat) {
        int i11;
        int i12;
        int i13;
        int i14;
        float f11;
        float f12;
        float f13;
        ImgTexFormat imgTexFormat2 = this.f107829e;
        if (imgTexFormat2 == null || (i11 = imgTexFormat2.width) == 0 || (i12 = imgTexFormat2.height) == 0 || (i13 = imgTexFormat.width) == 0 || (i14 = imgTexFormat.height) == 0) {
            return;
        }
        float f14 = i13 / i14;
        float f15 = i11 / i12;
        float f16 = 0.0f;
        RectF rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        if (this.f107826b == 1) {
            if (f14 > f15) {
                f13 = (1.0f - (f15 / f14)) / 2.0f;
                f12 = 0.0f;
            } else {
                f12 = (1.0f - (f14 / f15)) / 2.0f;
                f13 = 0.0f;
            }
            Log.d(f107825a, "sar=" + f14 + " dar=" + f15 + " cropX=" + f12 + " cropY=" + f13);
            RectF rectF2 = new RectF(rectF.left + f12, rectF.top + f13, rectF.right - f12, rectF.bottom - f13);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("rectF=");
            sb2.append(rectF2);
            Log.d(f107825a, sb2.toString());
            rectF = rectF2;
        }
        this.f107827c = m114321a(rectF);
        if (this.f107826b != 2) {
            f11 = 0.0f;
        } else if (f14 > f15) {
            f16 = (1.0f - (f15 / f14)) / 2.0f;
            f11 = 0.0f;
        } else {
            f11 = (1.0f - (f14 / f15)) / 2.0f;
        }
        this.f107828d = TexTransformUtil.getTexCoordsBuf(f16, f11, this.f107831g, false, false);
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public ImgTexFormat getSrcPinFormat() {
        return this.f107829e;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public FloatBuffer getTexCoords() {
        return this.f107828d;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public FloatBuffer getVertexCoords() {
        return this.f107827c;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onFormatChanged(ImgTexFormat imgTexFormat) {
        this.f107830f = imgTexFormat;
        m114322a(imgTexFormat);
    }

    public void setRotateDegrees(int i11) {
        this.f107831g = i11;
        ImgTexFormat imgTexFormat = this.f107830f;
        if (imgTexFormat != null) {
            m114322a(imgTexFormat);
        }
    }

    public void setScalingMode(int i11) {
        this.f107826b = i11;
        ImgTexFormat imgTexFormat = this.f107830f;
        if (imgTexFormat != null) {
            m114322a(imgTexFormat);
        }
    }

    public void setTargetSize(int i11, int i12) {
        this.f107829e = new ImgTexFormat(1, i11, i12);
        ImgTexFormat imgTexFormat = this.f107830f;
        if (imgTexFormat != null) {
            m114322a(imgTexFormat);
        }
    }

    public ImgTexScaleFilter(GLRender gLRender) {
        super(gLRender);
        this.f107827c = TexTransformUtil.getVertexCoordsBuf();
        this.f107828d = TexTransformUtil.getTexCoordsBuf();
        this.f107831g = 0;
        this.f107826b = 2;
    }

    /* renamed from: a */
    private FloatBuffer m114321a(RectF rectF) {
        float f11 = rectF.left;
        float f12 = rectF.bottom;
        float f13 = rectF.right;
        float f14 = rectF.top;
        return GlUtil.createFloatBuffer(new float[]{(f11 * 2.0f) - 1.0f, 1.0f - (f12 * 2.0f), (f13 * 2.0f) - 1.0f, 1.0f - (f12 * 2.0f), (f11 * 2.0f) - 1.0f, 1.0f - (f14 * 2.0f), (f13 * 2.0f) - 1.0f, 1.0f - (f14 * 2.0f)});
    }
}
