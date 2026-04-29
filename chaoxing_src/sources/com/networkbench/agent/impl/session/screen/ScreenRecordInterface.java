package com.networkbench.agent.impl.session.screen;

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface ScreenRecordInterface {
    void maskSensitiveRegion(float f11, float f12);

    void maskSensitiveRegion(Rect rect);

    void maskSensitiveRegion(View view);

    void pauseScreenRecord();

    void resumeScreenRecord();

    void startScreenRecord();

    void stopScreenRecord();

    void unMaskSensitiveRegion(Rect rect);

    void unMaskSensitiveRegion(View view);

    void unmaskSensitiveRegion(float f11, float f12);
}
