package com.panoramagl.hotspots;

import com.panoramagl.PLISceneElement;
import com.panoramagl.structs.PLRect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIHotspot extends PLISceneElement {
    float getAth();

    float getAtv();

    float getDefaultOverAlpha();

    float getHeight();

    String getOnClick();

    float getOverAlpha();

    PLRect getRect();

    void getRect(PLRect pLRect);

    float getWidth();

    void setAth(float f11);

    void setAtv(float f11);

    void setDefaultOverAlpha(float f11);

    void setHeight(float f11);

    void setLayout(float f11, float f12, float f13, float f14);

    void setOnClick(String str);

    void setOverAlpha(float f11);

    void setSize(float f11, float f12);

    void setWidth(float f11);
}
