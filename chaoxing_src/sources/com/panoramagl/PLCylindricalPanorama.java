package com.panoramagl;

import com.panoramagl.opengl.GLUES;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLCylindricalPanorama extends PLQuadricPanoramaBase {
    private float mHalfHeight;
    private float mHeight;

    public void setHeight(float f11) {
        if (f11 > 0.0f) {
            setInternalHeight(f11);
        }
    }

    public void setTexture(PLITexture pLITexture) {
        setTexture(pLITexture, 0);
    }

    public float getHalfHeight() {
        return this.mHalfHeight;
    }

    public float getHeight() {
        return this.mHeight;
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public void setImage(PLIImage pLIImage) {
        if (pLIImage != null) {
            setTexture(new PLTexture(pLIImage));
        }
    }

    public void setInternalHeight(float f11) {
        this.mHeight = f11;
        this.mHalfHeight = f11 * 0.5f;
    }

    @Override // com.panoramagl.PLQuadricPanoramaBase, com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        setHeight(3.0f);
        setPreviewDivs(60);
        setDivs(60);
        setPitchRange(0.0f, 0.0f);
        setXAxisEnabled(false);
    }

    @Override // com.panoramagl.PLRenderableElementBase
    public void internalRender(GL10 gl10, PLIRenderer pLIRenderer) {
        boolean z11;
        int previewDivs;
        PLITexture pLITexture = getPreviewTextures()[0];
        PLITexture pLITexture2 = getTextures()[0];
        if (pLITexture2 != null && pLITexture2.getTextureId(gl10) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11 && (pLITexture == null || pLITexture.getTextureId(gl10) == 0)) {
            return;
        }
        gl10.glEnable(3553);
        if (z11) {
            previewDivs = getDivs();
            gl10.glBindTexture(3553, pLITexture2.getTextureId(gl10));
            if (pLITexture != null) {
                removePreviewTextureAtIndex(0, true);
            }
        } else {
            previewDivs = getPreviewDivs();
            gl10.glBindTexture(3553, pLITexture.getTextureId(gl10));
        }
        int i11 = previewDivs;
        gl10.glTranslatef(0.0f, 0.0f, -this.mHalfHeight);
        GLUES.gluCylinder(gl10, getQuadric(), 1.0f, 1.0f, this.mHeight, i11, i11);
        gl10.glTranslatef(0.0f, 0.0f, this.mHalfHeight);
        gl10.glDisable(3553);
    }
}
