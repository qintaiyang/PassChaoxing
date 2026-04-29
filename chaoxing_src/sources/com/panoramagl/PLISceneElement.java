package com.panoramagl;

import com.panoramagl.enumerations.PLSceneElementTouchStatus;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLISceneElement extends PLIRenderableElement {
    boolean addImage(PLIImage pLIImage);

    boolean addTexture(PLITexture pLITexture);

    long getIdentifier();

    PLITexture getTexture(int i11);

    List<PLITexture> getTextures(List<PLITexture> list);

    PLSceneElementTouchStatus getTouchStatus();

    float[] getVertexs();

    boolean insertTexture(PLITexture pLITexture, int i11);

    boolean isCollisionEnabled();

    boolean isRecycledByParent();

    boolean lockInteraction();

    boolean removeAllTextures();

    boolean removeTexture(PLITexture pLITexture);

    PLITexture removeTextureAtIndex(int i11);

    void setCollisionEnabled(boolean z11);

    void setIdentifier(long j11);

    void setRecycledByParent(boolean z11);

    int texturesLength();

    boolean touchDown(Object obj);

    boolean touchMove(Object obj);

    boolean touchOut(Object obj);

    boolean touchOver(Object obj);

    boolean unlockInteraction();
}
