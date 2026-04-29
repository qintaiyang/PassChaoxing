package com.panoramagl.loaders;

import com.panoramagl.PLObjectBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLLoaderBase extends PLObjectBase implements PLILoader {
    private PLLoaderListener mInternalListener;
    private PLLoaderListener mListener;

    public void finalize() throws Throwable {
        this.mListener = null;
        this.mInternalListener = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mListener = null;
        this.mInternalListener = null;
    }

    @Override // com.panoramagl.loaders.PLILoader
    public PLLoaderListener getInternalListener() {
        return this.mInternalListener;
    }

    @Override // com.panoramagl.loaders.PLILoader
    public PLLoaderListener getListener() {
        return this.mListener;
    }

    @Override // com.panoramagl.loaders.PLILoader
    public void setInternalListener(PLLoaderListener pLLoaderListener) {
        this.mInternalListener = pLLoaderListener;
    }

    @Override // com.panoramagl.loaders.PLILoader
    public void setListener(PLLoaderListener pLLoaderListener) {
        this.mListener = pLLoaderListener;
    }
}
