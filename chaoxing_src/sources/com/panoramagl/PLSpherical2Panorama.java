package com.panoramagl;

import com.panoramagl.computation.PLMath;
import com.panoramagl.enumerations.PLSpherical2FaceOrientation;
import com.panoramagl.opengl.GLUES;
import com.panoramagl.opengl.GLUquadric;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLSpherical2Panorama extends PLQuadricPanoramaBase {
    @Override // com.panoramagl.PLQuadricPanoramaBase, com.panoramagl.PLIPanorama
    public int getTilesNumber() {
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ee  */
    @Override // com.panoramagl.PLRenderableElementBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void internalRender(GL10 gl10, PLIRenderer pLIRenderer) {
        float f11;
        GLUquadric gLUquadric;
        int i11;
        int i12;
        PLITexture pLITexture = getPreviewTextures()[0];
        PLITexture[] textures = getTextures();
        PLITexture pLITexture2 = textures[PLSpherical2FaceOrientation.PLSpherical2FaceOrientationFront.ordinal()];
        PLITexture pLITexture3 = textures[PLSpherical2FaceOrientation.PLSpherical2FaceOrientationBack.ordinal()];
        PLITexture pLITexture4 = textures[PLSpherical2FaceOrientation.PLSpherical2FaceOrientationLeft.ordinal()];
        PLITexture pLITexture5 = textures[PLSpherical2FaceOrientation.PLSpherical2FaceOrientationRight.ordinal()];
        boolean z11 = (pLITexture2 == null || pLITexture2.getTextureId(gl10) == 0) ? false : true;
        boolean z12 = (pLITexture3 == null || pLITexture3.getTextureId(gl10) == 0) ? false : true;
        boolean z13 = (pLITexture4 == null || pLITexture4.getTextureId(gl10) == 0) ? false : true;
        boolean z14 = (pLITexture5 == null || pLITexture5.getTextureId(gl10) == 0) ? false : true;
        if (z11 || z12 || z13 || z14 || !(pLITexture == null || pLITexture.getTextureId(gl10) == 0)) {
            gl10.glEnable(3553);
            GLUquadric quadric = getQuadric();
            int divs = getDivs() / 2;
            int i13 = divs / 2;
            boolean z15 = z11;
            if (pLITexture != null) {
                if (!z15 || !z12 || !z13 || !z14) {
                    int previewDivs = getPreviewDivs();
                    gl10.glBindTexture(3553, pLITexture.getTextureId(gl10));
                    f11 = 1.0f;
                    GLUES.gluSphere(gl10, quadric, 1.0f, previewDivs, previewDivs);
                    if (z15) {
                        gLUquadric = quadric;
                        i11 = i13;
                    } else {
                        gl10.glBindTexture(3553, pLITexture2.getTextureId(gl10));
                        gLUquadric = quadric;
                        i11 = i13;
                        GLUES.glu3DArc(gl10, gLUquadric, 0.3926991f, -0.19634955f, false, 1.0f, i11, i13);
                        f11 = 1.0f;
                    }
                    if (z12) {
                        gl10.glBindTexture(3553, pLITexture3.getTextureId(gl10));
                        GLUES.glu3DArc(gl10, gLUquadric, 0.3926991f, -0.19634955f, true, 1.0f, i11, i11);
                        f11 = 1.0f;
                    }
                    if (z13) {
                        i12 = divs;
                    } else {
                        gl10.glBindTexture(3553, pLITexture4.getTextureId(gl10));
                        i12 = divs;
                        GLUES.gluHemisphere(gl10, gLUquadric, false, f11, i12, divs);
                    }
                    if (z14) {
                        gl10.glBindTexture(3553, pLITexture5.getTextureId(gl10));
                        GLUES.gluHemisphere(gl10, gLUquadric, true, f11, i12, i12);
                    }
                    gl10.glDisable(3553);
                }
                removePreviewTextureAtIndex(0, true);
            }
            f11 = 1.0f;
            if (z15) {
            }
            if (z12) {
            }
            if (z13) {
            }
            if (z14) {
            }
            gl10.glDisable(3553);
        }
    }

    @Override // com.panoramagl.PLIQuadricPanorama
    public void setImage(PLIImage pLIImage) {
        if (pLIImage != null) {
            int width = pLIImage.getWidth();
            int height = pLIImage.getHeight();
            if (width < 128 || width > 2048 || height < 64 || height > 1024 || !PLMath.isPowerOfTwo(width) || !PLMath.isPowerOfTwo(height) || width % height != 0) {
                return;
            }
            int i11 = width >> 1;
            int i12 = width >> 5;
            PLIImage pLIImageCrop = PLImage.crop(pLIImage, i11 - i12, 0, i12 << 1, height);
            PLIImage pLIImageJoinImagesHorizontally = PLImage.joinImagesHorizontally(PLImage.crop(pLIImage, width - i12, 0, i12, height), PLImage.crop(pLIImage, 0, 0, i12, height));
            PLIImage pLIImageCrop2 = PLImage.crop(pLIImage, 0, 0, i11, height);
            PLIImage pLIImageCrop3 = PLImage.crop(pLIImage, i11, 0, i11, height);
            setTexture(new PLTexture(pLIImageCrop), PLSpherical2FaceOrientation.PLSpherical2FaceOrientationFront.ordinal());
            setTexture(new PLTexture(pLIImageJoinImagesHorizontally), PLSpherical2FaceOrientation.PLSpherical2FaceOrientationBack.ordinal());
            setTexture(new PLTexture(pLIImageCrop2), PLSpherical2FaceOrientation.PLSpherical2FaceOrientationLeft.ordinal());
            setTexture(new PLTexture(pLIImageCrop3), PLSpherical2FaceOrientation.PLSpherical2FaceOrientationRight.ordinal());
        }
    }

    @Override // com.panoramagl.PLQuadricPanoramaBase, com.panoramagl.PLPanoramaBase, com.panoramagl.PLSceneBase, com.panoramagl.PLRenderableElementBase, com.panoramagl.PLObject, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        setPreviewDivs(30);
        setDivs(40);
    }
}
