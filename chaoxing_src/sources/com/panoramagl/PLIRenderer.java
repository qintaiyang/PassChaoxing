package com.panoramagl;

import android.opengl.GLSurfaceView;
import com.panoramagl.ios.structs.CGRect;
import com.panoramagl.ios.structs.CGSize;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11ExtensionPack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface PLIRenderer extends GLSurfaceView.Renderer, PLIReleaseView {
    int getBackingHeight();

    int getBackingWidth();

    GL10 getGLContext();

    PLRendererListener getInternalListener();

    PLIScene getInternalScene();

    PLIView getInternalView();

    CGSize getSize();

    CGRect getViewport();

    boolean isRendering();

    boolean isRunning();

    void render(GL10 gl10);

    void renderNTimes(GL10 gl10, int i11);

    boolean resizeFromLayer();

    boolean resizeFromLayer(GL11ExtensionPack gL11ExtensionPack);

    void setInternalListener(PLRendererListener pLRendererListener);

    void setInternalScene(PLIScene pLIScene);

    void setInternalView(PLIView pLIView);

    boolean start();

    boolean stop();
}
