package com.panoramagl.transitions;

import com.panoramagl.PLICamera;
import com.panoramagl.PLIPanorama;
import com.panoramagl.PLIView;
import com.panoramagl.enumerations.PLTransitionProcessingType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLTransitionBlend extends PLTransitionBase {
    private boolean mIsFirstTime;
    private float mNewPanoramaBlendStep;
    private float mZoomFactor;

    public PLTransitionBlend(float f11) {
        super(f11);
    }

    public void setZoomFactor(float f11) {
        if ((f11 < 0.0f || f11 > 1.0f) && f11 != -1.0f) {
            return;
        }
        this.mZoomFactor = f11;
    }

    public PLTransitionBlend(float f11, float f12) {
        super(f11);
        setZoomFactor(f12);
    }

    @Override // com.panoramagl.transitions.PLTransitionBase
    public void afterFinishing(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, boolean z11) {
        if (!z11) {
            pLIPanorama.resetAlpha();
        }
        pLIPanorama2.resetAlpha();
    }

    public float getZoomFactor() {
        return this.mZoomFactor;
    }

    @Override // com.panoramagl.transitions.PLTransitionBase
    public void afterStarting(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, PLICamera pLICamera, PLICamera pLICamera2) {
        this.mNewPanoramaBlendStep = pLIPanorama2.getDefaultAlpha() / (getInterval() * iterationsPerSecond());
        pLIPanorama2.setAlpha(0.0f);
        pLICamera.clonePropertiesOf(pLIPanorama.getCamera());
        pLICamera2.clonePropertiesOf(pLIPanorama2.getCamera());
        float f11 = this.mZoomFactor;
        if (f11 != -1.0f && f11 > pLICamera.getZoomFactor()) {
            pLICamera.setZoomFactor(this.mZoomFactor, true);
        }
    }

    @Override // com.panoramagl.transitions.PLTransitionBase, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        this.mZoomFactor = -1.0f;
        this.mIsFirstTime = true;
    }

    @Override // com.panoramagl.transitions.PLTransitionBase
    public PLTransitionProcessingType internalProcess(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, PLICamera pLICamera, PLICamera pLICamera2) {
        if (!pLIPanorama.getCamera().isAnimating() && !pLICamera.isAnimating()) {
            if (this.mIsFirstTime) {
                this.mIsFirstTime = false;
                return PLTransitionProcessingType.PLTransitionProcessingTypeBegin;
            }
            return processPanorama(pLIPanorama2, this.mNewPanoramaBlendStep);
        }
        return PLTransitionProcessingType.PLTransitionProcessingTypeWaiting;
    }

    public PLTransitionProcessingType processPanorama(PLIPanorama pLIPanorama, float f11) {
        float alpha = pLIPanorama.getAlpha() + f11;
        float defaultAlpha = pLIPanorama.getDefaultAlpha();
        pLIPanorama.setAlpha(alpha);
        setProgressPercentage(Math.min((int) ((100.0f * alpha) / defaultAlpha), 100));
        if (alpha >= defaultAlpha) {
            return PLTransitionProcessingType.PLTransitionProcessingTypeEnd;
        }
        return PLTransitionProcessingType.PLTransitionProcessingTypeRunning;
    }
}
