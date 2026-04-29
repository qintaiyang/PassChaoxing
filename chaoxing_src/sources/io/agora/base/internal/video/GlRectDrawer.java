package io.agora.base.internal.video;

import io.agora.base.VideoFrame;
import io.agora.base.internal.video.GlGenericDrawer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GlRectDrawer extends GlGenericDrawer {
    private static final String FRAGMENT_SHADER = "void main() {\n  gl_FragColor = sample(tc);\n}\n";

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawYuv(int[] iArr, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17) {
        super.drawYuv(iArr, i11, fArr, i12, i13, i14, i15, i16, i17);
    }

    public GlRectDrawer() {
        super(FRAGMENT_SHADER, new ShaderCallbacks());
    }

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawYuv(int[] iArr, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17, VideoFrame.ColorSpace colorSpace) {
        super.drawYuv(iArr, i11, fArr, i12, i13, i14, i15, i16, i17, colorSpace);
    }

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawAlpha(int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17) {
        super.drawAlpha(i11, fArr, i12, i13, i14, i15, i16, i17);
    }

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawOes(int i11, int i12, float[] fArr, int i13, int i14, int i15, int i16, int i17, int i18) {
        super.drawOes(i11, i12, fArr, i13, i14, i15, i16, i17, i18);
    }

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void drawRgb(int i11, int i12, float[] fArr, int i13, int i14, int i15, int i16, int i17, int i18) {
        super.drawRgb(i11, i12, fArr, i13, i14, i15, i16, i17, i18);
    }

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // io.agora.base.internal.video.GlGenericDrawer, io.agora.base.internal.video.RendererCommon.GlDrawer
    public /* bridge */ /* synthetic */ void setTextureCropCoord(FloatBuffer floatBuffer) {
        super.setTextureCropCoord(floatBuffer);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ShaderCallbacks implements GlGenericDrawer.ShaderCallbacks {
        private ShaderCallbacks() {
        }

        @Override // io.agora.base.internal.video.GlGenericDrawer.ShaderCallbacks
        public void onNewShader(GlShader glShader) {
        }

        @Override // io.agora.base.internal.video.GlGenericDrawer.ShaderCallbacks
        public void onPrepareShader(GlShader glShader, float[] fArr, int i11, int i12, int i13, int i14) {
        }
    }
}
