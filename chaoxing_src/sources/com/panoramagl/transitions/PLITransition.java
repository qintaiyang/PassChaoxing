package com.panoramagl.transitions;

import com.panoramagl.PLICamera;
import com.panoramagl.PLIPanorama;
import com.panoramagl.PLIReleaseView;
import com.panoramagl.PLIView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLITransition extends PLIReleaseView {
    boolean end();

    PLIPanorama getCurrentPanorama();

    PLICamera getCurrentPanoramaCamera();

    PLTransitionListener getInternalListener();

    float getInterval();

    PLITransitionListenerManager getListeners();

    PLIPanorama getNewPanorama();

    PLICamera getNewPanoramaCamera();

    int getProgressPercentage();

    PLIView getView();

    boolean isRunning();

    boolean isValid();

    void setInternalListener(PLTransitionListener pLTransitionListener);

    void setInterval(float f11);

    boolean start(PLIView pLIView, PLIPanorama pLIPanorama);

    boolean stop();
}
