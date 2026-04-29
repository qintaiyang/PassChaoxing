package com.panoramagl;

import com.panoramagl.hotspots.PLIHotspot;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIPanorama extends PLIScene {
    boolean addHotspot(PLIHotspot pLIHotspot);

    PLIHotspot getHotspot(int i11);

    List<PLIHotspot> getHotspots(List<PLIHotspot> list);

    PLITexture getPreviewTexture(int i11);

    List<PLITexture> getPreviewTextures(List<PLITexture> list);

    int getPreviewTilesNumber();

    int[] getPreviewTilesOrder();

    PLITexture getTexture(int i11);

    List<PLITexture> getTextures(List<PLITexture> list);

    int getTilesNumber();

    int hotspotsLength();

    boolean insertHotspot(PLIHotspot pLIHotspot, int i11);

    int previewTexturesLength();

    boolean removeAllHotspots();

    boolean removeAllPreviewTextures();

    boolean removeAllTextures();

    boolean removeHotspot(PLIHotspot pLIHotspot);

    PLIHotspot removeHotspotAtIndex(int i11);

    boolean removePreviewTexture(PLITexture pLITexture);

    PLITexture removePreviewTextureAtIndex(int i11);

    boolean removeTexture(PLITexture pLITexture);

    PLITexture removeTextureAtIndex(int i11);

    void setPreviewImage(PLIImage pLIImage);

    boolean setPreviewTexture(PLITexture pLITexture, int i11);

    boolean setTexture(PLITexture pLITexture, int i11);

    int texturesLength();
}
