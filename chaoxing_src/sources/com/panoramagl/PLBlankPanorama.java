package com.panoramagl;

import com.panoramagl.structs.PLRGBA;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLBlankPanorama extends PLPanoramaBase {
    protected static final int[] sPreviewTilesOrder = {0};
    private PLRGBA mColor;

    @Override // com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLObject
    public void finalize() throws Throwable {
        this.mColor = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLIPanorama
    public int getPreviewTilesNumber() {
        return 1;
    }

    @Override // com.panoramagl.PLIPanorama
    public int getTilesNumber() {
        return 1;
    }

    public void setColor(PLRGBA plrgba) {
        if (plrgba != null) {
            this.mColor.setValues(plrgba);
        }
    }

    public PLRGBA getColor() {
        return this.mColor;
    }

    @Override // com.panoramagl.PLIPanorama
    public int[] getPreviewTilesOrder() {
        return sPreviewTilesOrder;
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void internalRender(GL10 gl10, PLIRenderer pLIRenderer) {
        PLRGBA plrgba = this.mColor;
        gl10.glClearColor(plrgba.red, plrgba.green, plrgba.blue, 1.0f);
        gl10.glClear(16384);
    }

    public void setColor(float f11, float f12, float f13) {
        this.mColor.setValues(f11, f12, f13, 1.0f);
    }

    public PLBlankPanorama() {
        super.setLocked(true);
    }

    @Override // com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        this.mColor = PLRGBA.PLRGBAMake(0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLIScene
    public void setLocked(boolean z11) {
    }
}
