package com.panoramagl.loaders;

import com.panoramagl.PLIView;
import com.panoramagl.transitions.PLITransition;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLILoader {
    PLLoaderListener getInternalListener();

    PLLoaderListener getListener();

    void load(PLIView pLIView);

    void load(PLIView pLIView, PLITransition pLITransition);

    void load(PLIView pLIView, PLITransition pLITransition, float f11, float f12);

    void setInternalListener(PLLoaderListener pLLoaderListener);

    void setListener(PLLoaderListener pLLoaderListener);
}
