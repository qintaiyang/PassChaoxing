package com.panoramagl;

import com.panoramagl.enumerations.PLTextureColorFormat;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLITexture {
    PLTextureColorFormat getColorFormat();

    int getHeight();

    PLIImage getImage();

    PLTextureListener getListener();

    int getTextureId(GL10 gl10);

    int getWidth();

    boolean isRecycled();

    boolean isRecycledByParent();

    boolean isValid();

    void recycle();

    void setColorFormat(PLTextureColorFormat pLTextureColorFormat);

    void setListener(PLTextureListener pLTextureListener);

    void setRecycledByParent(boolean z11);
}
