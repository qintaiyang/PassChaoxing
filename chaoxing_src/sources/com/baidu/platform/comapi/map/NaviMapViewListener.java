package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.Point;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface NaviMapViewListener {
    void onAction(int i11, Object obj);

    boolean onItemClick(String str, int i11, int i12);

    void onMapAnimationFinish();

    void onMapRenderModeChange(int i11);

    Point onTapInterception(Point point);

    void resizeScreen(int i11, int i12);
}
