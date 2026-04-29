package com.panoramagl;

import com.panoramagl.opengl.GLUES;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLSphericalPanorama extends PLQuadricPanoramaBase {
    public void setTexture(PLITexture pLITexture) {
        setTexture(pLITexture, 0);
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public void setImage(PLIImage pLIImage) {
        if (pLIImage != null) {
            setTexture(new PLTexture(pLIImage));
        }
    }

    @Override // com.panoramagl.PLQuadricPanoramaBase, com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        setPreviewDivs(50);
        setDivs(50);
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
        GLUES.gluSphere(gl10, getQuadric(), 1.0f, previewDivs, previewDivs);
        gl10.glDisable(3553);
    }
}
