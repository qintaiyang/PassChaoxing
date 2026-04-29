package com.ksyun.media.streamer.capture;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.ConditionVariable;
import com.ksyun.media.streamer.framework.ImgTexFormat;
import com.ksyun.media.streamer.framework.ImgTexFrame;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.util.gles.C28449g;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import com.ksyun.media.streamer.util.gles.TexTransformUtil;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgTexSrcPin extends SrcPin<ImgTexFrame> {

    /* renamed from: a */
    private static final String f106931a = "ImgTexSrcPin";

    /* renamed from: e */
    private ImgTexFormat f106932e;

    /* renamed from: h */
    private GLRender f106935h;

    /* renamed from: i */
    private boolean f106936i;

    /* renamed from: k */
    private C28449g f106938k;

    /* renamed from: f */
    private int f106933f = -1;

    /* renamed from: j */
    private ConditionVariable f106937j = new ConditionVariable();

    /* renamed from: l */
    private GLRender.OnReadyListener f106939l = new GLRender.OnReadyListener() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.6
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReadyListener
        public void onReady() {
            ImgTexSrcPin.this.f106932e = null;
            ImgTexSrcPin.this.f106933f = -1;
            if (ImgTexSrcPin.this.f106938k != null) {
                ImgTexSrcPin.this.f106938k.m114652a();
            }
        }
    };

    /* renamed from: m */
    private GLRender.OnReleasedListener f106940m = new GLRender.OnReleasedListener() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.7
        @Override // com.ksyun.media.streamer.util.gles.GLRender.OnReleasedListener
        public void onReleased() {
            if (ImgTexSrcPin.this.f106936i) {
                ImgTexSrcPin.this.f106937j.open();
            }
        }
    };

    /* renamed from: g */
    private float[] f106934g = new float[16];

    public void release() {
        disconnect(true);
        this.f106935h.removeListener(this.f106939l);
        this.f106935h.removeListener(this.f106940m);
        reset();
        this.f106938k = null;
    }

    public void repeatFrame() {
        repeatFrame((System.nanoTime() / 1000) / 1000);
    }

    public void updateFrame(Bitmap bitmap, boolean z11) {
        updateFrame(bitmap, 0, (System.nanoTime() / 1000) / 1000, z11);
    }

    public boolean getUseSyncMode() {
        return this.f106936i;
    }

    public void repeatFrame(final long j11) {
        if (this.f106935h.isGLRenderThread()) {
            m113849a(j11);
            return;
        }
        if (this.f106936i) {
            this.f106937j.close();
        }
        if (this.f106935h.getState() != 2) {
            this.f106935h.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ImgTexSrcPin.this.m113849a(j11);
                    if (ImgTexSrcPin.this.f106936i) {
                        ImgTexSrcPin.this.f106937j.open();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            if (this.f106936i) {
                this.f106937j.block();
            }
        }
    }

    public void reset() {
        if (this.f106935h.isGLRenderThread()) {
            m113848a();
        } else {
            this.f106935h.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.5
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ImgTexSrcPin.this.m113848a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public void setUseSyncMode(boolean z11) {
        this.f106936i = z11;
    }

    public void updateFrame(Bitmap bitmap, long j11, boolean z11) {
        updateFrame(bitmap, 0, j11, z11);
    }

    public void updateYUVFrame(final ByteBuffer byteBuffer, final int[] iArr, final int i11, final int i12, final int i13, final long j11) {
        if (this.f106935h.isGLRenderThread()) {
            m113856a(byteBuffer, iArr, i11, i12, i13, j11);
            return;
        }
        if (this.f106936i) {
            this.f106937j.close();
        }
        if (this.f106935h.getState() != 2) {
            this.f106935h.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ImgTexSrcPin.this.m113856a(byteBuffer, iArr, i11, i12, i13, j11);
                    if (ImgTexSrcPin.this.f106936i) {
                        ImgTexSrcPin.this.f106937j.open();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            if (this.f106936i) {
                this.f106937j.block();
            }
        }
    }

    public ImgTexSrcPin(GLRender gLRender) {
        this.f106935h = gLRender;
        gLRender.addListener(this.f106939l);
        this.f106935h.addListener(this.f106940m);
        this.f106936i = false;
    }

    public void updateFrame(final Bitmap bitmap, final int i11, final long j11, final boolean z11) {
        if (this.f106935h.isGLRenderThread()) {
            m113850a(bitmap, i11, j11, z11);
            return;
        }
        if (this.f106936i) {
            this.f106937j.close();
        }
        if (this.f106935h.getState() != 2) {
            this.f106935h.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ImgTexSrcPin.this.m113850a(bitmap, i11, j11, z11);
                    if (ImgTexSrcPin.this.f106936i) {
                        ImgTexSrcPin.this.f106937j.open();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            if (this.f106936i) {
                this.f106937j.block();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113848a() {
        C28449g c28449g = this.f106938k;
        if (c28449g == null) {
            int i11 = this.f106933f;
            if (i11 != -1) {
                GLES20.glDeleteTextures(1, new int[]{i11}, 0);
                this.f106933f = -1;
            }
        } else {
            c28449g.m114652a();
            this.f106933f = -1;
        }
        this.f106932e = null;
    }

    public void updateFrame(ByteBuffer byteBuffer, int i11, int i12, int i13) {
        updateFrame(byteBuffer, i11, i12, i13, 0, (System.nanoTime() / 1000) / 1000);
    }

    public void updateFrame(ByteBuffer byteBuffer, int i11, int i12, int i13, long j11) {
        updateFrame(byteBuffer, i11, i12, i13, 0, j11);
    }

    public void updateFrame(final ByteBuffer byteBuffer, final int i11, final int i12, final int i13, final int i14, final long j11) {
        if (this.f106935h.isGLRenderThread()) {
            m113855a(byteBuffer, i11, i12, i13, i14, j11);
            return;
        }
        if (this.f106936i) {
            this.f106937j.close();
        }
        if (this.f106935h.getState() != 2) {
            this.f106935h.queueEvent(new Runnable() { // from class: com.ksyun.media.streamer.capture.ImgTexSrcPin.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ImgTexSrcPin.this.m113855a(byteBuffer, i11, i12, i13, i14, j11);
                    if (ImgTexSrcPin.this.f106936i) {
                        ImgTexSrcPin.this.f106937j.open();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            if (this.f106936i) {
                this.f106937j.block();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113850a(Bitmap bitmap, int i11, long j11, boolean z11) {
        boolean z12 = false;
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i11 % 180 != 0) {
                width = bitmap.getHeight();
                height = bitmap.getWidth();
            }
            ImgTexFormat imgTexFormat = this.f106932e;
            if (imgTexFormat == null || imgTexFormat.width != width || imgTexFormat.height != height) {
                this.f106932e = new ImgTexFormat(1, width, height);
                int i12 = this.f106933f;
                if (i12 != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i12}, 0);
                    this.f106933f = -1;
                }
                z12 = true;
            }
            this.f106933f = GlUtil.loadTexture(bitmap, this.f106933f);
            if (z11) {
                bitmap.recycle();
            }
            if (this.f106933f == -1) {
                return;
            }
            if (z12) {
                onFormatChanged(this.f106932e);
            }
            TexTransformUtil.calTransformMatrix(this.f106934g, 1.0f, 1.0f, i11);
            onFrameAvailable(new ImgTexFrame(this.f106932e, this.f106933f, this.f106934g, j11));
            return;
        }
        if (this.f106932e == null) {
            return;
        }
        int i13 = this.f106933f;
        if (i13 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i13}, 0);
            this.f106933f = -1;
        }
        onFrameAvailable(new ImgTexFrame(this.f106932e, -1, null, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113855a(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14, long j11) {
        int i15;
        int i16;
        boolean z11 = false;
        if (byteBuffer != null && byteBuffer.limit() != 0) {
            if (i14 % 180 != 0) {
                i16 = i12;
                i15 = i13;
            } else {
                i15 = i12;
                i16 = i13;
            }
            ImgTexFormat imgTexFormat = this.f106932e;
            if (imgTexFormat == null || imgTexFormat.width != i15 || imgTexFormat.height != i16) {
                this.f106932e = new ImgTexFormat(1, i15, i16);
                int i17 = this.f106933f;
                if (i17 != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i17}, 0);
                    this.f106933f = -1;
                }
                z11 = true;
            }
            int i18 = i11 / 4;
            int iLoadTexture = GlUtil.loadTexture(byteBuffer, i18, i13, this.f106933f);
            this.f106933f = iLoadTexture;
            if (iLoadTexture == -1) {
                return;
            }
            if (z11) {
                onFormatChanged(this.f106932e);
            }
            TexTransformUtil.calTransformMatrix(this.f106934g, i12 / i18, 1.0f, i14);
            onFrameAvailable(new ImgTexFrame(this.f106932e, this.f106933f, this.f106934g, j11));
            return;
        }
        if (this.f106932e == null) {
            return;
        }
        int i19 = this.f106933f;
        if (i19 != -1) {
            GLES20.glDeleteTextures(1, new int[]{i19}, 0);
            this.f106933f = -1;
        }
        onFrameAvailable(new ImgTexFrame(this.f106932e, -1, null, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113856a(ByteBuffer byteBuffer, int[] iArr, int i11, int i12, int i13, long j11) {
        int i14;
        int i15;
        boolean z11;
        if (byteBuffer != null && byteBuffer.limit() != 0) {
            if (i13 % 180 != 0) {
                i15 = i11;
                i14 = i12;
            } else {
                i14 = i11;
                i15 = i12;
            }
            ImgTexFormat imgTexFormat = this.f106932e;
            if (imgTexFormat != null && imgTexFormat.width == i14 && imgTexFormat.height == i15) {
                z11 = false;
            } else {
                this.f106932e = new ImgTexFormat(1, i14, i15);
                C28449g c28449g = this.f106938k;
                if (c28449g != null) {
                    c28449g.m114652a();
                }
                this.f106933f = -1;
                z11 = true;
            }
            if (this.f106938k == null) {
                this.f106938k = new C28449g(this.f106935h);
            }
            int iM114651a = this.f106938k.m114651a(byteBuffer, i11, i12, iArr);
            this.f106933f = iM114651a;
            if (iM114651a == -1) {
                return;
            }
            if (z11) {
                onFormatChanged(this.f106932e);
            }
            TexTransformUtil.calTransformMatrix(this.f106934g, 1.0f, 1.0f, i13);
            onFrameAvailable(new ImgTexFrame(this.f106932e, this.f106933f, this.f106934g, j11));
            return;
        }
        if (this.f106932e == null) {
            return;
        }
        C28449g c28449g2 = this.f106938k;
        if (c28449g2 != null) {
            c28449g2.m114652a();
        }
        this.f106933f = -1;
        onFrameAvailable(new ImgTexFrame(this.f106932e, -1, null, 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113849a(long j11) {
        if (this.f106933f == -1 || this.f106932e == null) {
            return;
        }
        onFrameAvailable(new ImgTexFrame(this.f106932e, this.f106933f, this.f106934g, j11));
    }
}
