package com.panoramagl;

import android.opengl.GLU;
import com.p457uc.crashsdk.export.LogType;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.ios.structs.CGSize;
import com.panoramagl.opengl.GLWrapper;
import com.panoramagl.opengl.IGLWrapper;
import com.panoramagl.opengl.matrix.MatrixTrackingGL;
import com.panoramagl.transitions.PLITransition;
import com.panoramagl.utils.PLLog;
import com.panoramagl.utils.PLOpenGLSupport;
import com.umeng.analytics.pro.C30847q;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11ExtensionPack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLRenderer extends PLObjectBase implements PLIRenderer {
    private int[] mBackingHeight;
    private int[] mBackingWidth;
    private int[] mColorRenderbuffer;
    private boolean mContextSupportsFrameBufferObject;
    private int[] mDefaultFramebuffer;
    private IGLWrapper mGLWrapper;
    private boolean mIsGLContextCreated;
    private boolean mIsRendering;
    private boolean mIsRunning;
    private PLRendererListener mListener;
    private PLIScene mScene;
    private CGSize mSize;
    private CGSize mTempSize;
    private CGRect mTempViewport;
    private PLIView mView;
    private CGRect mViewport;

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mBackingWidth = new int[1];
        this.mBackingHeight = new int[1];
        this.mDefaultFramebuffer = new int[1];
        this.mColorRenderbuffer = new int[1];
        this.mIsRendering = false;
        this.mIsRunning = false;
        CGRect cGRectCGRectMake = CGRect.CGRectMake(0, 0, 4096, 4096);
        this.mTempViewport = cGRectCGRectMake;
        this.mViewport = CGRect.CGRectMake(cGRectCGRectMake);
        CGSize cGSizeCGSizeMake = CGSize.CGSizeMake(0.0f, 0.0f);
        this.mTempSize = cGSizeCGSizeMake;
        this.mSize = CGSize.CGSizeMake(cGSizeCGSizeMake);
        this.mContextSupportsFrameBufferObject = false;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        try {
            this.mIsGLContextCreated = false;
            this.mGLWrapper = PLOpenGLSupport.isHigherThanOpenGL1(gl10) ? new GLWrapper(gl10, this.mView.getGLSurfaceView()) : new MatrixTrackingGL(gl10, this.mView.getGLSurfaceView());
            start();
            PLRendererListener pLRendererListener = this.mListener;
            if (pLRendererListener != null) {
                pLRendererListener.rendererCreated(this);
            }
        } catch (Throwable th2) {
            PLLog.error("PLRenderer::onSurfaceCreated", th2);
        }
    }

    @Override // com.panoramagl.PLIRenderer
    public void renderNTimes(GL10 gl10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            render(gl10);
        }
    }

    @Override // com.panoramagl.PLIRenderer
    public boolean resizeFromLayer() {
        return resizeFromLayer(null);
    }

    public void createFrameBuffer(GL11ExtensionPack gL11ExtensionPack) {
        if (this.mContextSupportsFrameBufferObject) {
            gL11ExtensionPack.glGenFramebuffersOES(1, this.mDefaultFramebuffer, 0);
            if (this.mDefaultFramebuffer[0] <= 0) {
                PLLog.error("PLRenderer::createFrameBuffer", "Invalid framebuffer id returned!");
            }
            gL11ExtensionPack.glGenRenderbuffersOES(1, this.mColorRenderbuffer, 0);
            if (this.mColorRenderbuffer[0] <= 0) {
                PLLog.error("PLRenderer::createFrameBuffer", "Invalid renderbuffer id returned!");
            }
            gL11ExtensionPack.glBindFramebufferOES(36160, this.mDefaultFramebuffer[0]);
            gL11ExtensionPack.glBindRenderbufferOES(36161, this.mColorRenderbuffer[0]);
        }
    }

    public void destroyFramebuffer(GL11ExtensionPack gL11ExtensionPack) {
        if (this.mContextSupportsFrameBufferObject) {
            int[] iArr = this.mDefaultFramebuffer;
            if (iArr[0] != 0) {
                gL11ExtensionPack.glDeleteFramebuffersOES(1, iArr, 0);
                this.mDefaultFramebuffer[0] = 0;
            }
            int[] iArr2 = this.mColorRenderbuffer;
            if (iArr2[0] != 0) {
                gL11ExtensionPack.glDeleteRenderbuffersOES(1, iArr2, 0);
                this.mColorRenderbuffer[0] = 0;
            }
        }
    }

    @Override // com.panoramagl.PLIRenderer
    public int getBackingHeight() {
        return this.mBackingHeight[0];
    }

    @Override // com.panoramagl.PLIRenderer
    public int getBackingWidth() {
        return this.mBackingWidth[0];
    }

    public boolean getContextSupportsFrameBufferObject() {
        return this.mContextSupportsFrameBufferObject;
    }

    @Override // com.panoramagl.PLIRenderer
    public GL10 getGLContext() {
        return this.mGLWrapper;
    }

    public IGLWrapper getGLWrapper() {
        return this.mGLWrapper;
    }

    @Override // com.panoramagl.PLIRenderer
    public PLRendererListener getInternalListener() {
        return this.mListener;
    }

    @Override // com.panoramagl.PLIRenderer
    public PLIScene getInternalScene() {
        return this.mScene;
    }

    @Override // com.panoramagl.PLIRenderer
    public PLIView getInternalView() {
        return this.mView;
    }

    @Override // com.panoramagl.PLIRenderer
    public CGSize getSize() {
        return this.mTempSize.setValues(this.mSize);
    }

    @Override // com.panoramagl.PLIRenderer
    public CGRect getViewport() {
        return this.mTempViewport.setValues(this.mViewport);
    }

    public boolean isGLContextCreated() {
        return this.mIsGLContextCreated;
    }

    @Override // com.panoramagl.PLIRenderer
    public boolean isRendering() {
        return this.mIsRendering;
    }

    @Override // com.panoramagl.PLIRenderer
    public boolean isRunning() {
        return this.mIsRunning;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (!this.mIsGLContextCreated || this.mView == null) {
            return;
        }
        render(this.mGLWrapper);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i11, int i12) {
        this.mSize.setValues(i11, i12);
        resizeFromLayer(this.mContextSupportsFrameBufferObject ? (GL11ExtensionPack) this.mGLWrapper : null);
        if (!this.mIsGLContextCreated) {
            PLRendererListener pLRendererListener = this.mListener;
            if (pLRendererListener != null) {
                pLRendererListener.rendererFirstChanged(this.mGLWrapper, this, i11, i12);
            }
            this.mIsGLContextCreated = true;
        }
        PLRendererListener pLRendererListener2 = this.mListener;
        if (pLRendererListener2 != null) {
            pLRendererListener2.rendererChanged(this, i11, i12);
        }
    }

    @Override // com.panoramagl.PLIReleaseView
    public void releaseView() {
        if (this.mIsRunning) {
            return;
        }
        this.mView = null;
        this.mScene = null;
        this.mListener = null;
    }

    @Override // com.panoramagl.PLIRenderer
    public void render(GL10 gl10) {
        if (gl10 != null) {
            try {
                if (this.mIsRunning) {
                    this.mIsRendering = true;
                    if (this.mContextSupportsFrameBufferObject) {
                        ((GL11ExtensionPack) gl10).glBindFramebufferOES(36160, this.mDefaultFramebuffer[0]);
                    }
                    CGRect cGRect = this.mViewport;
                    gl10.glViewport(cGRect.f113211x, cGRect.f113212y, cGRect.width, cGRect.height);
                    gl10.glMatrixMode(5888);
                    gl10.glLoadIdentity();
                    gl10.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                    gl10.glClearDepthf(1.0f);
                    gl10.glClear(16384);
                    gl10.glClear(LogType.UNEXP_RESTART);
                    gl10.glEnable(2929);
                    gl10.glDepthFunc(519);
                    gl10.glHint(3152, C30847q.a.f118637m);
                    gl10.glScalef(1.0f, 1.0f, 5.12f);
                    gl10.glTranslatef(0.0f, 0.0f, 0.0f);
                    gl10.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                    PLIView pLIView = this.mView;
                    if (pLIView == null || !pLIView.isValidForTransition()) {
                        PLIScene pLIScene = this.mScene;
                        renderScene(gl10, pLIScene, pLIScene.getCamera());
                    } else {
                        PLITransition currentTransition = this.mView.getCurrentTransition();
                        if (currentTransition == null || !currentTransition.isValid()) {
                            PLIScene pLIScene2 = this.mScene;
                            renderScene(gl10, pLIScene2, pLIScene2.getCamera());
                        } else {
                            renderScene(gl10, currentTransition.getCurrentPanorama(), currentTransition.getCurrentPanoramaCamera());
                            renderScene(gl10, currentTransition.getNewPanorama(), currentTransition.getNewPanoramaCamera());
                        }
                    }
                    if (this.mContextSupportsFrameBufferObject) {
                        ((GL11ExtensionPack) gl10).glBindRenderbufferOES(36161, this.mColorRenderbuffer[0]);
                    }
                    this.mIsRendering = false;
                }
            } catch (Throwable th2) {
                this.mIsRendering = false;
                PLLog.debug("PLRenderer::render", th2);
            }
        }
    }

    public void renderScene(GL10 gl10, PLIScene pLIScene, PLICamera pLICamera) {
        if (pLIScene == null || pLICamera == null) {
            return;
        }
        gl10.glMatrixMode(5889);
        gl10.glLoadIdentity();
        GLU.gluPerspective(gl10, pLICamera.getFov(), 1.0f, 0.01f, 100.0f);
        gl10.glMatrixMode(5888);
        pLIScene.render(gl10, this);
    }

    @Override // com.panoramagl.PLIRenderer
    public boolean resizeFromLayer(GL11ExtensionPack gL11ExtensionPack) {
        if (this.mContextSupportsFrameBufferObject && gL11ExtensionPack != null) {
            synchronized (this) {
                try {
                    int i11 = this.mBackingWidth[0];
                    CGSize cGSize = this.mSize;
                    if (i11 == cGSize.width && this.mBackingHeight[0] == cGSize.height) {
                    }
                    boolean z11 = this.mIsRunning;
                    if (z11) {
                        this.mIsRunning = false;
                    }
                    destroyFramebuffer(gL11ExtensionPack);
                    createFrameBuffer(gL11ExtensionPack);
                    CGSize cGSize2 = this.mSize;
                    gL11ExtensionPack.glRenderbufferStorageOES(36161, 32856, cGSize2.width, cGSize2.height);
                    gL11ExtensionPack.glFramebufferRenderbufferOES(36160, 36064, 36161, this.mColorRenderbuffer[0]);
                    gL11ExtensionPack.glGetRenderbufferParameterivOES(36161, 36162, this.mBackingWidth, 0);
                    gL11ExtensionPack.glGetRenderbufferParameterivOES(36161, 36163, this.mBackingHeight, 0);
                    CGRect cGRect = this.mViewport;
                    int i12 = cGRect.width / 2;
                    CGSize cGSize3 = this.mSize;
                    cGRect.f113211x = -(i12 - (cGSize3.width / 2));
                    cGRect.f113212y = -((cGRect.height / 2) - (cGSize3.height / 2));
                    if (gL11ExtensionPack.glCheckFramebufferStatusOES(36160) != 36053) {
                        PLLog.error("PLRenderer::resizeFromLayer", "Failed to make complete framebuffer object %x", Integer.valueOf(gL11ExtensionPack.glCheckFramebufferStatusOES(36160)));
                        return false;
                    }
                    if (z11) {
                        this.mIsRunning = true;
                    }
                    return true;
                } finally {
                }
            }
        }
        synchronized (this) {
            CGRect cGRect2 = this.mViewport;
            int i13 = cGRect2.width / 2;
            CGSize cGSize4 = this.mSize;
            cGRect2.f113211x = -(i13 - (cGSize4.width / 2));
            cGRect2.f113212y = -((cGRect2.height / 2) - (cGSize4.height / 2));
        }
        return false;
    }

    @Override // com.panoramagl.PLIRenderer
    public void setInternalListener(PLRendererListener pLRendererListener) {
        this.mListener = pLRendererListener;
    }

    @Override // com.panoramagl.PLIRenderer
    public void setInternalScene(PLIScene pLIScene) {
        this.mScene = pLIScene;
    }

    @Override // com.panoramagl.PLIRenderer
    public void setInternalView(PLIView pLIView) {
        this.mView = pLIView;
    }

    @Override // com.panoramagl.PLIRenderer
    public boolean start() {
        if (this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            this.mIsRunning = true;
        }
        return true;
    }

    @Override // com.panoramagl.PLIRenderer
    public boolean stop() {
        if (!this.mIsRunning) {
            return false;
        }
        synchronized (this) {
            this.mIsRunning = false;
        }
        return true;
    }

    public PLRenderer(PLIView pLIView, PLIScene pLIScene) {
        setInternalView(pLIView);
        setInternalScene(pLIScene);
    }

    public void finalize() throws Throwable {
        try {
            stop();
            if (this.mContextSupportsFrameBufferObject) {
                destroyFramebuffer((GL11ExtensionPack) this.mGLWrapper);
            }
        } catch (Throwable unused) {
        }
        this.mBackingHeight = null;
        this.mBackingWidth = null;
        this.mColorRenderbuffer = null;
        this.mDefaultFramebuffer = null;
        this.mView = null;
        this.mScene = null;
        this.mTempViewport = null;
        this.mViewport = null;
        this.mTempSize = null;
        this.mSize = null;
        this.mListener = null;
        this.mGLWrapper = null;
        super.finalize();
    }
}
