package com.panoramagl;

import com.panoramagl.enumerations.PLTextureColorFormat;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLNullTexture implements PLITexture {
    @Override // com.panoramagl.PLITexture
    public int getHeight() {
        return 0;
    }

    @Override // com.panoramagl.PLITexture
    public PLIImage getImage() {
        return null;
    }

    @Override // com.panoramagl.PLITexture
    public PLTextureListener getListener() {
        return null;
    }

    @Override // com.panoramagl.PLITexture
    public int getTextureId(GL10 gl10) {
        return 0;
    }

    @Override // com.panoramagl.PLITexture
    public int getWidth() {
        return 0;
    }

    @Override // com.panoramagl.PLITexture
    public boolean isRecycled() {
        return true;
    }

    @Override // com.panoramagl.PLITexture
    public boolean isRecycledByParent() {
        return true;
    }

    @Override // com.panoramagl.PLITexture
    public boolean isValid() {
        return false;
    }

    @Override // com.panoramagl.PLITexture
    public PLTextureColorFormat getColorFormat() {
        return PLTextureColorFormat.PLTextureColorFormatUnknown;
    }

    @Override // com.panoramagl.PLITexture
    public void recycle() {
    }

    @Override // com.panoramagl.PLITexture
    public void setColorFormat(PLTextureColorFormat pLTextureColorFormat) {
    }

    @Override // com.panoramagl.PLITexture
    public void setListener(PLTextureListener pLTextureListener) {
    }

    @Override // com.panoramagl.PLITexture
    public void setRecycledByParent(boolean z11) {
    }
}
