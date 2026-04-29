package com.panoramagl.transitions;

import com.panoramagl.PLCamera;
import com.panoramagl.PLICamera;
import com.panoramagl.PLIPanorama;
import com.panoramagl.PLIView;
import com.panoramagl.PLObjectBase;
import com.panoramagl.enumerations.PLTransitionProcessingType;
import com.panoramagl.ios.NSTimer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class PLTransitionBase extends PLObjectBase implements PLITransition {
    private PLIPanorama mCurrentPanorama;
    private PLICamera mCurrentPanoramaCamera;
    private PLTransitionListener mInternalListener;
    private float mInterval;
    private boolean mIsPanoramaLocked;
    private boolean mIsRunning;
    private boolean mIsValid;
    private PLITransitionListenerManager mListeners;
    private PLIPanorama mNewPanorama;
    private PLICamera mNewPanoramaCamera;
    private int mProgressPercentage;
    private NSTimer mTimer;
    private PLIView mView;

    public PLTransitionBase() {
    }

    public void finalize() throws Throwable {
        setTimer(null);
        this.mView = null;
        this.mNewPanorama = null;
        this.mCurrentPanorama = null;
        this.mNewPanoramaCamera = null;
        this.mCurrentPanoramaCamera = null;
        this.mInternalListener = null;
        this.mListeners = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mTimer = null;
        this.mInterval = 3.0f;
        this.mProgressPercentage = 0;
        this.mView = null;
        this.mNewPanorama = null;
        this.mCurrentPanorama = null;
        this.mNewPanoramaCamera = null;
        this.mCurrentPanoramaCamera = null;
        this.mIsValid = false;
        this.mIsRunning = false;
        this.mIsPanoramaLocked = false;
        this.mInternalListener = null;
        this.mListeners = new PLTransitionListenerManager();
    }

    public abstract PLTransitionProcessingType internalProcess(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, PLICamera pLICamera, PLICamera pLICamera2);

    @Override // com.panoramagl.transitions.PLITransition
    public boolean stop() {
        return stop(false);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.panoramagl.transitions.PLTransitionBase$2 */
    public static /* synthetic */ class C298742 {

        /* renamed from: $SwitchMap$com$panoramagl$enumerations$PLTransitionProcessingType */
        static final /* synthetic */ int[] f113222x248cceaf;

        static {
            int[] iArr = new int[PLTransitionProcessingType.values().length];
            f113222x248cceaf = iArr;
            try {
                iArr[PLTransitionProcessingType.PLTransitionProcessingTypeRunning.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113222x248cceaf[PLTransitionProcessingType.PLTransitionProcessingTypeWaiting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113222x248cceaf[PLTransitionProcessingType.PLTransitionProcessingTypeBegin.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113222x248cceaf[PLTransitionProcessingType.PLTransitionProcessingTypeEnd.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public PLTransitionBase(float f11) {
        setInterval(f11);
    }

    @Override // com.panoramagl.transitions.PLITransition
    public boolean end() {
        if (!this.mIsRunning) {
            return false;
        }
        beforeFinishing(this.mView, this.mCurrentPanorama, this.mNewPanorama, this.mCurrentPanoramaCamera, this.mNewPanoramaCamera);
        return stop(true);
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLIPanorama getCurrentPanorama() {
        return this.mCurrentPanorama;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLICamera getCurrentPanoramaCamera() {
        return this.mCurrentPanoramaCamera;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLTransitionListener getInternalListener() {
        return this.mInternalListener;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public float getInterval() {
        return this.mInterval;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLITransitionListenerManager getListeners() {
        return this.mListeners;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLIPanorama getNewPanorama() {
        return this.mNewPanorama;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLICamera getNewPanoramaCamera() {
        return this.mNewPanoramaCamera;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public int getProgressPercentage() {
        return this.mProgressPercentage;
    }

    public NSTimer getTimer() {
        return this.mTimer;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public PLIView getView() {
        return this.mView;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public boolean isRunning() {
        return this.mIsRunning;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public boolean isValid() {
        return this.mIsValid;
    }

    public int iterationsPerSecond() {
        return 30;
    }

    public void process() {
        PLIView pLIView = this.mView;
        if (pLIView == null || !this.mIsRunning) {
            return;
        }
        int i11 = C298742.f113222x248cceaf[internalProcess(pLIView, this.mCurrentPanorama, this.mNewPanorama, this.mCurrentPanoramaCamera, this.mNewPanoramaCamera).ordinal()];
        if (i11 == 1) {
            PLTransitionListener pLTransitionListener = this.mInternalListener;
            if (pLTransitionListener != null) {
                pLTransitionListener.didProcessTransition(this, this.mProgressPercentage);
            }
            if (this.mListeners.length() > 0) {
                this.mListeners.didProcessTransition(this, this.mProgressPercentage);
                return;
            }
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                return;
            }
            end();
            return;
        }
        PLTransitionListener pLTransitionListener2 = this.mInternalListener;
        if (pLTransitionListener2 != null) {
            pLTransitionListener2.didBeginTransition(this);
        }
        if (this.mListeners.length() > 0) {
            this.mListeners.didBeginTransition(this);
        }
        this.mIsValid = true;
        afterStarting(this.mView, this.mCurrentPanorama, this.mNewPanorama, this.mCurrentPanoramaCamera, this.mNewPanoramaCamera);
    }

    @Override // com.panoramagl.PLIReleaseView
    public void releaseView() {
        if (this.mIsRunning) {
            return;
        }
        this.mView = null;
        this.mNewPanorama = null;
        this.mCurrentPanorama = null;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public void setInternalListener(PLTransitionListener pLTransitionListener) {
        if (this.mIsRunning || pLTransitionListener == null) {
            return;
        }
        this.mInternalListener = pLTransitionListener;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public void setInterval(float f11) {
        if (this.mIsRunning || f11 <= 0.0f) {
            return;
        }
        this.mInterval = f11;
    }

    public void setProgressPercentage(int i11) {
        this.mProgressPercentage = i11;
    }

    public void setRunning(boolean z11) {
        this.mIsRunning = z11;
    }

    public void setTimer(NSTimer nSTimer) {
        NSTimer nSTimer2 = this.mTimer;
        if (nSTimer2 != null) {
            nSTimer2.invalidate();
            this.mTimer = null;
        }
        this.mTimer = nSTimer;
    }

    public void setValid(boolean z11) {
        this.mIsValid = z11;
    }

    @Override // com.panoramagl.transitions.PLITransition
    public boolean start(PLIView pLIView, PLIPanorama pLIPanorama) {
        if (this.mIsRunning || pLIView == null || pLIView.getPanorama() == null || pLIPanorama == null) {
            return false;
        }
        this.mIsRunning = true;
        this.mView = pLIView;
        PLIPanorama panorama = pLIView.getPanorama();
        this.mCurrentPanorama = panorama;
        this.mCurrentPanoramaCamera = new PLCamera(panorama.getCamera());
        this.mIsPanoramaLocked = this.mCurrentPanorama.isLocked();
        this.mNewPanorama = pLIPanorama;
        this.mNewPanoramaCamera = new PLCamera(pLIPanorama.getCamera());
        this.mProgressPercentage = 0;
        if (!this.mIsPanoramaLocked) {
            this.mCurrentPanorama.setLocked(true);
        }
        beforeStarting(this.mView, this.mCurrentPanorama, this.mNewPanorama, this.mCurrentPanoramaCamera, this.mNewPanoramaCamera);
        setTimer(NSTimer.scheduledTimerWithTimeInterval(1.0f / iterationsPerSecond(), new NSTimer.Runnable() { // from class: com.panoramagl.transitions.PLTransitionBase.1
            @Override // com.panoramagl.ios.NSTimer.Runnable
            public void run(NSTimer nSTimer, Object[] objArr) {
                PLTransitionBase.this.process();
            }
        }, null, true));
        return true;
    }

    public boolean stop(boolean z11) {
        if (!this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            try {
                this.mIsValid = false;
                this.mIsRunning = false;
                setTimer(null);
                if (!this.mIsPanoramaLocked) {
                    this.mCurrentPanorama.setLocked(false);
                }
                if (z11) {
                    PLTransitionListener pLTransitionListener = this.mInternalListener;
                    if (pLTransitionListener != null) {
                        pLTransitionListener.didEndTransition(this);
                    }
                    if (this.mListeners.length() > 0) {
                        this.mListeners.didEndTransition(this);
                    }
                } else {
                    PLTransitionListener pLTransitionListener2 = this.mInternalListener;
                    if (pLTransitionListener2 != null) {
                        pLTransitionListener2.didStopTransition(this, this.mProgressPercentage);
                    }
                    if (this.mListeners.length() > 0) {
                        this.mListeners.didStopTransition(this, this.mProgressPercentage);
                    }
                }
                afterFinishing(this.mView, this.mCurrentPanorama, this.mNewPanorama, z11);
                this.mView = null;
                this.mNewPanorama = null;
                this.mCurrentPanorama = null;
                this.mNewPanoramaCamera = null;
                this.mCurrentPanoramaCamera = null;
                PLTransitionListener pLTransitionListener3 = this.mInternalListener;
                if (pLTransitionListener3 != null && pLTransitionListener3.isRemovableListener()) {
                    this.mInternalListener = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    public void afterFinishing(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, boolean z11) {
    }

    public void afterStarting(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, PLICamera pLICamera, PLICamera pLICamera2) {
    }

    public void beforeFinishing(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, PLICamera pLICamera, PLICamera pLICamera2) {
    }

    public void beforeStarting(PLIView pLIView, PLIPanorama pLIPanorama, PLIPanorama pLIPanorama2, PLICamera pLICamera, PLICamera pLICamera2) {
    }
}
