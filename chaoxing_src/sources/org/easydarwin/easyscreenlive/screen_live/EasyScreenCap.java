package org.easydarwin.easyscreenlive.screen_live;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.WindowManager;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource;
import org.easydarwin.easyscreenlive.screen_live.base.EasyVideoStreamCallback;
import org.easydarwin.easyscreenlive.screen_live.p829hw.CodecInfo;
import org.easydarwin.easyscreenlive.screen_live.p829hw.HWConsumer;
import org.easydarwin.rtspservice.JniLibYuv;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class EasyScreenCap extends EasyVideoSource {
    private static final String TAG = "EasyScreenCap";
    private boolean isUsedCaptureImageReader;
    private long lastKeyFrmaeTime;
    public Context mContext;
    private int mFrameRate;
    private ImageReader mImageReader;
    private MediaCodec mMediaCodec;
    private MediaProjection mMpj;
    private MediaProjectionManager mMpmngr;
    private byte[] mPpsSps;
    private Surface mSurface;
    private VirtualDisplay mVirtualDisplay;
    private int screenDensity;
    private int windowWidth = 1920;
    private int windowHeight = 1080;
    private int mBitRate = 4000000;
    private int mKeyFrameTimeMs = 3000;
    private MediaCodec.BufferInfo mBufferInfo = new MediaCodec.BufferInfo();
    private boolean mediaCodecRunning = false;
    private EncodecThread encodecThread = null;
    private CodecInfo codecInfo = new CodecInfo();
    private String MIMETYPE = "video/avc";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class EncodecThread extends Thread {
        byte[] argbFrame;
        byte[] frameBuffer;
        ByteBuffer[] inputBuffers;
        long lastFrameTime = 0;
        byte[] nv21Buffer;

        public EncodecThread() {
            this.argbFrame = new byte[EasyScreenCap.this.windowWidth * EasyScreenCap.this.windowHeight * 4];
            this.frameBuffer = new byte[((EasyScreenCap.this.windowWidth * EasyScreenCap.this.windowHeight) * 3) / 2];
            this.nv21Buffer = new byte[((EasyScreenCap.this.windowWidth * EasyScreenCap.this.windowHeight) * 3) / 2];
        }

        private byte[] getVideoOutData(long systemTimeNow) {
            int iDequeueOutputBuffer;
            if (!EasyScreenCap.this.mediaCodecRunning || (iDequeueOutputBuffer = EasyScreenCap.this.mMediaCodec.dequeueOutputBuffer(EasyScreenCap.this.mBufferInfo, 10000L)) == -1 || iDequeueOutputBuffer < 0) {
                return null;
            }
            ByteBuffer outputBuffer = EasyScreenCap.this.mMediaCodec.getOutputBuffer(iDequeueOutputBuffer);
            int i11 = EasyScreenCap.this.mBufferInfo.size;
            byte[] bArr = new byte[i11];
            outputBuffer.get(bArr);
            if (EasyScreenCap.this.MIMETYPE.equals("video/avc")) {
                int i12 = bArr[4] & 7;
                if (i12 == 7 || i12 == 8) {
                    EasyScreenCap.this.mPpsSps = new byte[i11];
                    EasyScreenCap.this.mPpsSps = bArr;
                } else if (i12 == 5) {
                    if (EasyScreenCap.this.mPpsSps != null) {
                        byte[] bArr2 = new byte[EasyScreenCap.this.mPpsSps.length + i11];
                        System.arraycopy(EasyScreenCap.this.mPpsSps, 0, bArr2, 0, EasyScreenCap.this.mPpsSps.length);
                        System.arraycopy(bArr, 0, bArr2, EasyScreenCap.this.mPpsSps.length, i11);
                        bArr = bArr2;
                    }
                    EasyScreenCap.this.lastKeyFrmaeTime = systemTimeNow;
                }
            } else {
                int i13 = (bArr[4] & InterfaceC3877j.a.f7794C0) >> 1;
                if (i13 == 32 || i13 == 33 || i13 == 34) {
                    EasyScreenCap.this.mPpsSps = new byte[i11];
                    EasyScreenCap.this.mPpsSps = bArr;
                } else if (i13 >= 16 && i13 <= 21) {
                    if (EasyScreenCap.this.mPpsSps != null) {
                        byte[] bArr3 = new byte[EasyScreenCap.this.mPpsSps.length + i11];
                        System.arraycopy(EasyScreenCap.this.mPpsSps, 0, bArr3, 0, EasyScreenCap.this.mPpsSps.length);
                        System.arraycopy(bArr, 0, bArr3, EasyScreenCap.this.mPpsSps.length, i11);
                        bArr = bArr3;
                    }
                    EasyScreenCap.this.lastKeyFrmaeTime = systemTimeNow;
                }
            }
            if (System.currentTimeMillis() - EasyScreenCap.this.lastKeyFrmaeTime > EasyScreenCap.this.mKeyFrameTimeMs) {
                EasyScreenCap.this.requestKeyFram();
                EasyScreenCap.this.lastKeyFrmaeTime = systemTimeNow;
            }
            EasyScreenCap.this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            return bArr;
        }

        private void setVideoInData(long systemTimeNow) throws MediaCodec.CryptoException {
            if (!EasyScreenCap.this.isUsedCaptureImageReader || EasyScreenCap.this.mImageReader == null) {
                return;
            }
            Image imageAcquireLatestImage = EasyScreenCap.this.mImageReader.acquireLatestImage();
            if (imageAcquireLatestImage == null) {
                long j11 = this.lastFrameTime;
                if (j11 == 0 || systemTimeNow - j11 <= (1000 / EasyScreenCap.this.mFrameRate) * 2) {
                    return;
                }
                this.lastFrameTime = systemTimeNow;
                this.inputBuffers = EasyScreenCap.this.mMediaCodec.getInputBuffers();
                int iDequeueInputBuffer = EasyScreenCap.this.mMediaCodec.dequeueInputBuffer(5000L);
                if (iDequeueInputBuffer >= 0) {
                    this.inputBuffers[iDequeueInputBuffer].clear();
                    int iCapacity = this.inputBuffers[iDequeueInputBuffer].capacity();
                    byte[] bArr = this.frameBuffer;
                    this.inputBuffers[iDequeueInputBuffer].put(this.nv21Buffer, 0, iCapacity < bArr.length ? this.inputBuffers[iDequeueInputBuffer].capacity() : bArr.length);
                    EasyScreenCap.this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, this.inputBuffers[iDequeueInputBuffer].position(), System.currentTimeMillis() * 1000, 0);
                    return;
                }
                return;
            }
            this.lastFrameTime = systemTimeNow;
            imageAcquireLatestImage.getPlanes()[0].getBuffer().get(this.argbFrame);
            JniLibYuv.argbtoi420(this.argbFrame, this.frameBuffer, EasyScreenCap.this.windowWidth, EasyScreenCap.this.windowHeight);
            if (EasyScreenCap.this.codecInfo.mInColorFormat == 21 || EasyScreenCap.this.codecInfo.mInColorFormat == 2130706688) {
                JniLibYuv.yuvConvert(this.frameBuffer, this.nv21Buffer, EasyScreenCap.this.windowWidth, EasyScreenCap.this.windowHeight, 3);
            } else {
                int i11 = EasyScreenCap.this.codecInfo.mInColorFormat;
            }
            this.inputBuffers = EasyScreenCap.this.mMediaCodec.getInputBuffers();
            int iDequeueInputBuffer2 = EasyScreenCap.this.mMediaCodec.dequeueInputBuffer(5000L);
            if (iDequeueInputBuffer2 >= 0) {
                this.inputBuffers[iDequeueInputBuffer2].clear();
                int iCapacity2 = this.inputBuffers[iDequeueInputBuffer2].capacity();
                byte[] bArr2 = this.frameBuffer;
                this.inputBuffers[iDequeueInputBuffer2].put(this.nv21Buffer, 0, iCapacity2 < bArr2.length ? this.inputBuffers[iDequeueInputBuffer2].capacity() : bArr2.length);
                EasyScreenCap.this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer2, 0, this.inputBuffers[iDequeueInputBuffer2].position(), System.currentTimeMillis() * 1000, 0);
            }
            imageAcquireLatestImage.close();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws MediaCodec.CryptoException, InterruptedException {
            C6335d.m22919d().mo22909i(EasyScreenCap.TAG, "startPush thread");
            while (EasyScreenCap.this.encodecThread != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                setVideoInData(jCurrentTimeMillis);
                byte[] videoOutData = getVideoOutData(jCurrentTimeMillis);
                EasyVideoStreamCallback easyVideoStreamCallback = EasyScreenCap.this.easyVideoStreamCallback;
                if (easyVideoStreamCallback != null && videoOutData != null) {
                    easyVideoStreamCallback.videoDataBack(System.currentTimeMillis(), videoOutData, 0, videoOutData.length);
                } else if (System.currentTimeMillis() - jCurrentTimeMillis < 10) {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            C6335d.m22919d().mo22909i(EasyScreenCap.TAG, "stop thread");
        }
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public synchronized int init(String mimeType, int w11, int h11, int fps, int bitRate, EasyVideoStreamCallback easyVideoStreamCallback) {
        if (mimeType != null) {
            try {
                this.MIMETYPE = mimeType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i11 = EasyScreenLiveAPI.liveRtspConfig.pushdev;
        if (i11 == 0 && w11 < h11) {
            this.windowWidth = h11;
            this.windowHeight = w11;
        } else if (i11 != 1 || w11 <= h11) {
            this.windowWidth = w11;
            this.windowHeight = h11;
        } else {
            this.windowWidth = h11;
            this.windowHeight = w11;
        }
        if (w11 % 64 != 0) {
            this.windowWidth = ((this.windowWidth / 64) + 1) * 64;
        }
        if (w11 % 64 != 0) {
            this.windowHeight = ((this.windowHeight / 64) + 1) * 64;
        }
        C6335d.m22919d().mo22909i(TAG, "w:" + this.windowWidth + " h:" + this.windowHeight);
        this.mFrameRate = fps;
        this.mBitRate = bitRate;
        this.easyVideoStreamCallback = easyVideoStreamCallback;
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.screenDensity = displayMetrics.densityDpi;
        MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) this.mContext.getApplicationContext().getSystemService("media_projection");
        this.mMpmngr = mediaProjectionManager;
        LiveRtspConfig liveRtspConfig = EasyScreenLiveAPI.liveRtspConfig;
        MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(liveRtspConfig.capScreenCode, liveRtspConfig.capScreenIntent);
        this.mMpj = mediaProjection;
        if (mediaProjection != null) {
            return 0;
        }
        this.mMpmngr = null;
        return -1;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public int startStream() {
        int i11;
        int i12;
        int iStartMediaCodec;
        int i13;
        int i14;
        synchronized (this) {
            try {
                int i15 = EasyScreenLiveAPI.liveRtspConfig.pushdev;
                if (i15 == 0 && (i13 = this.windowWidth) < (i14 = this.windowHeight)) {
                    this.windowWidth = i14;
                    this.windowHeight = i13;
                } else if (i15 == 1 && (i11 = this.windowWidth) > (i12 = this.windowHeight)) {
                    this.windowWidth = i12;
                    this.windowHeight = i11;
                }
                C6335d.m22919d().mo22907e(TAG, "res:" + this.windowWidth + " * " + this.windowHeight);
                iStartMediaCodec = startMediaCodec();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iStartMediaCodec;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public int stopStream() {
        int iStopMediaCodec;
        synchronized (this) {
            iStopMediaCodec = stopMediaCodec();
        }
        return iStopMediaCodec;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public synchronized int uninit() {
        try {
            stopStream();
            MediaProjection mediaProjection = this.mMpj;
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
            this.mMpj = null;
            this.mMpmngr = null;
        } catch (Throwable th2) {
            throw th2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestKeyFram() {
        if (this.mMediaCodec != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.mMediaCodec.setParameters(bundle);
        }
    }

    private int startMediaCodec() {
        if (this.mediaCodecRunning) {
            C6335d.m22919d().mo22907e(TAG, "alread startMediaCodec");
            return -1;
        }
        this.lastKeyFrmaeTime = System.currentTimeMillis();
        ArrayList<CodecInfo> arrayListListEncoders = HWConsumer.listEncoders(this.MIMETYPE);
        if (arrayListListEncoders.size() > 0) {
            CodecInfo codecInfo = arrayListListEncoders.get(0);
            CodecInfo codecInfo2 = this.codecInfo;
            codecInfo2.mMimeType = codecInfo.mMimeType;
            codecInfo2.mCodecOutName = codecInfo.mCodecOutName;
            codecInfo2.mInColorFormat = codecInfo.mInColorFormat;
        }
        try {
            this.mMediaCodec = MediaCodec.createEncoderByType(this.MIMETYPE);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.MIMETYPE, this.windowWidth, this.windowHeight);
            mediaFormatCreateVideoFormat.setInteger("bitrate", this.mBitRate);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", this.mFrameRate);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.mFrameRate * 3);
            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", 1);
            if (this.isUsedCaptureImageReader) {
                mediaFormatCreateVideoFormat.setInteger("color-format", this.codecInfo.mInColorFormat);
            } else {
                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                mediaFormatCreateVideoFormat.setInteger("channel-count", 1);
                mediaFormatCreateVideoFormat.setInteger("repeat-previous-frame-after", 1000 / this.mFrameRate);
            }
            this.mMediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            if (this.isUsedCaptureImageReader) {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(this.windowWidth, this.windowHeight, 1, 1);
                this.mImageReader = imageReaderNewInstance;
                this.mSurface = imageReaderNewInstance.getSurface();
            } else {
                this.mSurface = this.mMediaCodec.createInputSurface();
            }
            this.mVirtualDisplay = this.mMpj.createVirtualDisplay("record_screen", this.windowWidth, this.windowHeight, this.screenDensity, 19, this.mSurface, null, null);
            this.mMediaCodec.start();
            this.mediaCodecRunning = true;
            EncodecThread encodecThread = new EncodecThread();
            this.encodecThread = encodecThread;
            encodecThread.start();
            return 0;
        } catch (IOException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public EasyScreenCap(Context context) {
        this.mFrameRate = 30;
        this.isUsedCaptureImageReader = false;
        this.SOURCE_TYPE = 1;
        this.mContext = context;
        int i11 = EasyScreenLiveAPI.liveRtspConfig.frameRate;
        if (i11 != 0) {
            this.isUsedCaptureImageReader = true;
            this.mFrameRate = i11;
        } else {
            this.isUsedCaptureImageReader = false;
        }
    }

    private int stopMediaCodec() throws InterruptedException {
        C6335d.m22919d().mo22909i(TAG, "stopMediaCodec  1");
        if (!this.mediaCodecRunning) {
            return -1;
        }
        EncodecThread encodecThread = this.encodecThread;
        if (encodecThread != null) {
            this.encodecThread = null;
            try {
                encodecThread.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        VirtualDisplay virtualDisplay = this.mVirtualDisplay;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.mVirtualDisplay = null;
        }
        MediaCodec mediaCodec = this.mMediaCodec;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.mMediaCodec.release();
            this.mMediaCodec = null;
        }
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            this.mSurface = null;
        }
        if (this.isUsedCaptureImageReader) {
            this.mImageReader.close();
            this.mImageReader = null;
        }
        this.mediaCodecRunning = false;
        return 0;
    }
}
