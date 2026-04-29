package com.panoramagl;

import com.panoramagl.opengl.GLUES;
import com.panoramagl.opengl.GLUquadric;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLQuadricPanoramaBase extends PLPanoramaBase implements PLIQuadricPanorama {
    protected static final int[] sPreviewTilesOrder = {0};
    private int mDivs;
    private int mPreviewDivs;
    private GLUquadric mQuadric;

    @Override // com.panoramagl.PLIPanorama
    public int getPreviewTilesNumber() {
        return 1;
    }

    @Override // com.panoramagl.PLIPanorama
    public int getTilesNumber() {
        return 1;
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase
    public void endRender(GL10 gl10, PLIRenderer pLIRenderer) {
        gl10.glRotatef(-180.0f, 0.0f, 1.0f, 0.0f);
        gl10.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
        super.endRender(gl10, pLIRenderer);
    }

    @Override // com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLObject
    public void finalize() throws Throwable {
        GLUquadric gLUquadric = this.mQuadric;
        if (gLUquadric != null) {
            GLUES.gluDeleteQuadric(gLUquadric);
            this.mQuadric = null;
        }
        super.finalize();
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public int getDivs() {
        return this.mDivs;
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public int getPreviewDivs() {
        return this.mPreviewDivs;
    }

    @Override // com.panoramagl.PLIPanorama
    public int[] getPreviewTilesOrder() {
        return sPreviewTilesOrder;
    }

    public GLUquadric getQuadric() {
        return this.mQuadric;
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public void setDivs(int i11) {
        if (i11 > 15) {
            this.mDivs = i11;
        }
    }

    public void setInternalQuadric(GLUquadric gLUquadric) {
        this.mQuadric = gLUquadric;
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public void setPreviewDivs(int i11) {
        if (i11 > 15) {
            this.mPreviewDivs = i11;
        }
    }

    @Override // com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase
    public void beginRender(GL10 gl10, PLIRenderer pLIRenderer) {
        super.beginRender(gl10, pLIRenderer);
        gl10.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
        gl10.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
    }

    @Override // com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        GLUquadric gLUquadricGluNewQuadric = GLUES.gluNewQuadric();
        this.mQuadric = gLUquadricGluNewQuadric;
        GLUES.gluQuadricNormals(gLUquadricGluNewQuadric, 100000);
        GLUES.gluQuadricTexture(this.mQuadric, true);
    }
}
