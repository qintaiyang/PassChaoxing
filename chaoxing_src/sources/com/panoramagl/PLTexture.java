package com.panoramagl;

import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.opengl.GLU;
import android.opengl.GLUtils;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.computation.PLMath;
import com.panoramagl.enumerations.PLTextureColorFormat;
import com.panoramagl.opengl.IGLWrapper;
import com.panoramagl.utils.PLLog;
import com.panoramagl.utils.PLUtils;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLTexture extends PLObjectBase implements PLITexture {
    private PLTextureColorFormat mColorFormat;
    private IGLWrapper mGLWrapper;
    private int mHeight;
    private PLIImage mImage;
    private boolean mIsRecycled;
    private boolean mIsRecycledByParent;
    private boolean mIsValid;
    private PLTextureListener mListener;
    private int[] mTextureId;
    private int mWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class PLRecycleTextureRunnable implements Runnable {
        private IGLWrapper mGLWrapper;
        private PLTexture mTexture;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void finalize() throws Throwable {
            this.mTexture = null;
            super.finalize();
        }

        public PLRecycleTextureRunnable(PLTexture pLTexture) {
            this.mTexture = pLTexture;
            this.mGLWrapper = pLTexture.mGLWrapper;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.mGLWrapper.glDeleteTextures(1, PLTexture.this.mTextureId, 0);
            this.mTexture.mTextureId[0] = 0;
            this.mGLWrapper = null;
            this.mTexture.mIsValid = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PLTexture(PLIImage pLIImage) {
        this(pLIImage, PLTextureColorFormat.PLTextureColorFormatUnknown, true);
    }

    public int convertSizeToPowerOfTwo(int i11) {
        if (i11 <= 4) {
            return 4;
        }
        if (i11 <= 8) {
            return 8;
        }
        if (i11 <= 16) {
            return 16;
        }
        if (i11 <= 32) {
            return 32;
        }
        if (i11 <= 64) {
            return 64;
        }
        if (i11 <= 128) {
            return 128;
        }
        if (i11 <= 256) {
            return 256;
        }
        if (i11 <= 512) {
            return 512;
        }
        return i11 <= 1024 ? 1024 : 2048;
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mTextureId = new int[]{0};
        this.mImage = null;
        this.mHeight = 0;
        this.mWidth = 0;
        this.mIsValid = false;
        this.mIsRecycled = true;
        this.mIsRecycledByParent = true;
        this.mColorFormat = PLTextureColorFormat.PLTextureColorFormatUnknown;
        this.mGLWrapper = null;
        this.mListener = null;
    }

    public PLTexture(PLIImage pLIImage, boolean z11) {
        this(pLIImage, PLTextureColorFormat.PLTextureColorFormatUnknown, z11);
    }

    public PLIImage convertImage(PLIImage pLIImage, PLTextureColorFormat pLTextureColorFormat) {
        Bitmap bitmapConvertBitmap;
        return (pLTextureColorFormat == PLTextureColorFormat.PLTextureColorFormatUnknown || (bitmapConvertBitmap = PLUtils.convertBitmap(pLIImage.getBitmap(), pLTextureColorFormat)) == pLIImage.getBitmap()) ? pLIImage : new PLImage(bitmapConvertBitmap);
    }

    @Override // com.panoramagl.PLITexture
    public PLTextureColorFormat getColorFormat() {
        return this.mColorFormat;
    }

    @Override // com.panoramagl.PLITexture
    public int getHeight() {
        return this.mHeight;
    }

    @Override // com.panoramagl.PLITexture
    public PLIImage getImage() {
        return this.mImage;
    }

    @Override // com.panoramagl.PLITexture
    public PLTextureListener getListener() {
        return this.mListener;
    }

    @Override // com.panoramagl.PLITexture
    public int getTextureId(GL10 gl10) {
        if (this.mIsValid) {
            return this.mTextureId[0];
        }
        if (loadTexture(gl10)) {
            return this.mTextureId[0];
        }
        return 0;
    }

    @Override // com.panoramagl.PLITexture
    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.panoramagl.PLITexture
    public boolean isRecycled() {
        return this.mIsRecycled;
    }

    @Override // com.panoramagl.PLITexture
    public boolean isRecycledByParent() {
        return this.mIsRecycledByParent;
    }

    @Override // com.panoramagl.PLITexture
    public boolean isValid() {
        return this.mIsValid;
    }

    public boolean loadTexture(GL10 gl10) {
        boolean z11;
        try {
            PLIImage pLIImage = this.mImage;
            if (pLIImage != null && pLIImage.isValid()) {
                recycleTexture(gl10);
                this.mWidth = this.mImage.getWidth();
                int height = this.mImage.getHeight();
                this.mHeight = height;
                int i11 = this.mWidth;
                if (i11 <= 2048 && height <= 2048) {
                    if (PLMath.isPowerOfTwo(i11)) {
                        z11 = false;
                    } else {
                        this.mWidth = convertSizeToPowerOfTwo(this.mWidth);
                        z11 = true;
                    }
                    if (!PLMath.isPowerOfTwo(this.mHeight)) {
                        this.mHeight = convertSizeToPowerOfTwo(this.mHeight);
                        z11 = true;
                    }
                    if (z11) {
                        this.mImage.scale(this.mWidth, this.mHeight);
                    }
                    gl10.glGenTextures(1, this.mTextureId, 0);
                    int iGlGetError = gl10.glGetError();
                    if (iGlGetError != 0) {
                        PLLog.error("PLTexture::loadTexture", "glGetError #1 = (%d) %s ...", Integer.valueOf(iGlGetError), GLU.gluErrorString(iGlGetError));
                        recycleImage();
                        return false;
                    }
                    gl10.glBindTexture(3553, this.mTextureId[0]);
                    int iGlGetError2 = gl10.glGetError();
                    if (iGlGetError2 != 0) {
                        PLLog.error("PLTexture::loadTexture", "glGetError #2 = (%d) %s ...", Integer.valueOf(iGlGetError2), GLU.gluErrorString(iGlGetError2));
                        recycleImage();
                        return false;
                    }
                    gl10.glTexParameterf(3553, 10241, 9729.0f);
                    gl10.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
                    gl10.glTexParameterf(3553, 10242, 33071.0f);
                    gl10.glTexParameterf(3553, 10243, 33071.0f);
                    gl10.glTexEnvf(8960, 8704, 8448.0f);
                    PLIImage pLIImageConvertImage = convertImage(this.mImage, this.mColorFormat);
                    GLUtils.texImage2D(3553, 0, pLIImageConvertImage.getBitmap(), 0);
                    if (pLIImageConvertImage != this.mImage) {
                        pLIImageConvertImage.recycle();
                    }
                    int iGlGetError3 = gl10.glGetError();
                    if (iGlGetError3 != 0) {
                        PLLog.error("PLTexture::loadTexture", "glGetError #3 = (%d) %s ...", Integer.valueOf(iGlGetError3), GLU.gluErrorString(iGlGetError3));
                        recycleImage();
                        return false;
                    }
                    recycleImage();
                    this.mIsValid = true;
                    this.mIsRecycled = false;
                    if (gl10 instanceof IGLWrapper) {
                        this.mGLWrapper = (IGLWrapper) gl10;
                    }
                    PLTextureListener pLTextureListener = this.mListener;
                    if (pLTextureListener != null) {
                        pLTextureListener.didLoad(this);
                    }
                    return true;
                }
                PLLog.error("PLTexture::loadTexture", "Invalid texture size. The texture max size must be %d x %d and currently is %d x %d.", 2048, 2048, Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight));
                recycleImage();
            }
            return false;
        } catch (Throwable th2) {
            PLLog.error("PLTexture::loadTexture", th2);
            return false;
        }
    }

    public void recycleImage() {
        PLIImage pLIImage = this.mImage;
        if (pLIImage != null) {
            pLIImage.recycle();
            this.mImage = null;
        }
    }

    public void recycleTexture(GL10 gl10) {
        int[] iArr;
        GLSurfaceView gLSurfaceView;
        if (gl10 == null || (iArr = this.mTextureId) == null || iArr[0] == 0) {
            return;
        }
        if (PLUtils.getAndroidVersion() < 3.0f) {
            gl10.glDeleteTextures(1, this.mTextureId, 0);
            this.mTextureId[0] = 0;
            this.mGLWrapper = null;
            this.mIsValid = false;
            return;
        }
        IGLWrapper iGLWrapper = this.mGLWrapper;
        if (iGLWrapper == null || (gLSurfaceView = iGLWrapper.getGLSurfaceView()) == null) {
            return;
        }
        gLSurfaceView.queueEvent(new PLRecycleTextureRunnable(this));
    }

    @Override // com.panoramagl.PLITexture
    public void setColorFormat(PLTextureColorFormat pLTextureColorFormat) {
        this.mColorFormat = pLTextureColorFormat;
    }

    @Override // com.panoramagl.PLITexture
    public void setListener(PLTextureListener pLTextureListener) {
        this.mListener = pLTextureListener;
    }

    @Override // com.panoramagl.PLITexture
    public void setRecycledByParent(boolean z11) {
        this.mIsRecycledByParent = z11;
    }

    public PLTexture(PLIImage pLIImage, PLTextureColorFormat pLTextureColorFormat) {
        this(pLIImage, pLTextureColorFormat, true);
    }

    public void finalize() throws Throwable {
        try {
            recycle();
        } catch (Throwable unused) {
        }
        super.finalize();
    }

    @Override // com.panoramagl.PLITexture
    public void recycle() {
        recycleImage();
        recycleTexture(this.mGLWrapper);
        this.mIsRecycled = true;
    }

    public PLTexture(PLIImage pLIImage, PLTextureColorFormat pLTextureColorFormat, boolean z11) {
        this.mImage = pLIImage;
        this.mColorFormat = pLTextureColorFormat;
        this.mIsRecycledByParent = z11;
    }
}
