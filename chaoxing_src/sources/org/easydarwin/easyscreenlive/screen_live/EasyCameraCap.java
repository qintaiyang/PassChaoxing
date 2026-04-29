package org.easydarwin.easyscreenlive.screen_live;

import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.Camera;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource;
import org.easydarwin.easyscreenlive.screen_live.base.EasyVideoStreamCallback;
import org.easydarwin.easyscreenlive.screen_live.p829hw.EncoderDebugger;
import org.easydarwin.easyscreenlive.screen_live.p829hw.NV21Convertor;
import org.easydarwin.easyscreenlive.screen_live.utils.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class EasyCameraCap extends EasyVideoSource {
    static final String TAG = "EasyCameraCap";
    private Context mApplicationContext;
    private Camera mCamera;
    private int mCameraId;
    private Consumer mConsumer;
    private NV21Convertor mConvertor;
    private int mDgree;
    private MediaCodec mMediaCodec;
    private SurfaceHolder mSurfaceHolder;
    private SurfaceView mSurfaceView;
    private int width = 640;
    private int height = 480;
    private int framerate = 25;
    private int bitrate = 0;
    private boolean isCameraBack = true;
    private boolean codecAvailable = false;
    private boolean mPortraitScreen = true;
    private String MIMETYPE = "video/avc";
    private ArrayBlockingQueue<TimedBuffer> yuvs = new ArrayBlockingQueue<>(5);
    private ArrayBlockingQueue<byte[]> yuv_caches = new ArrayBlockingQueue<>(10);
    Camera.PreviewCallback previewCallback = new Camera.PreviewCallback() { // from class: org.easydarwin.easyscreenlive.screen_live.EasyCameraCap.1
        @Override // android.hardware.Camera.PreviewCallback
        public synchronized void onPreviewFrame(byte[] data, Camera camera) {
            if (data == null || camera == null) {
                return;
            }
            if (EasyCameraCap.this.codecAvailable && EasyCameraCap.this.mConsumer != null) {
                Camera.Size previewSize = camera.getParameters().getPreviewSize();
                if (data.length != ((previewSize.width * previewSize.height) * 3) / 2) {
                    camera.addCallbackBuffer(data);
                    return;
                }
                byte[] bArr = (byte[]) EasyCameraCap.this.yuv_caches.poll();
                if (bArr == null || bArr.length != data.length) {
                    bArr = new byte[data.length];
                }
                EasyCameraCap.this.yuvs.offer(EasyCameraCap.this.new TimedBuffer(data));
                camera.addCallbackBuffer(bArr);
                return;
            }
            camera.addCallbackBuffer(data);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Consumer extends Thread {
        ByteBuffer[] inputBuffers;
        int keyFrmHelperCount;
        byte[] mPpsSps;
        ByteBuffer[] outputBuffers;
        private long timeStamp;

        public Consumer() {
            super("Consumer");
            this.mPpsSps = new byte[0];
            this.keyFrmHelperCount = 0;
            this.timeStamp = System.currentTimeMillis();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            int iDequeueOutputBuffer;
            Process.setThreadPriority(-16);
            Camera.Size previewSize = EasyCameraCap.this.getCamera().getParameters().getPreviewSize();
            byte[] bArr = new byte[((previewSize.width * previewSize.height) * 3) / 2];
            try {
                try {
                    EasyCameraCap.this.startMediaCodec();
                    while (EasyCameraCap.this.mConsumer != null && EasyCameraCap.this.codecAvailable) {
                        TimedBuffer timedBuffer = (TimedBuffer) EasyCameraCap.this.yuvs.take();
                        if (EasyCameraCap.this.codecAvailable) {
                            byte[] bArrRotateNV21Negative90 = timedBuffer.buffer;
                            long j11 = timedBuffer.time;
                            if (EasyCameraCap.this.mDgree == 0 && EasyCameraCap.this.mPortraitScreen) {
                                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                                Camera.getCameraInfo(EasyCameraCap.this.mCameraId, cameraInfo);
                                int i11 = cameraInfo.orientation;
                                if (i11 == 90) {
                                    bArrRotateNV21Negative90 = Util.rotateNV21Degree90(bArrRotateNV21Negative90, previewSize.width, previewSize.height);
                                } else if (i11 == 270) {
                                    bArrRotateNV21Negative90 = Util.rotateNV21Negative90(bArrRotateNV21Negative90, previewSize.width, previewSize.height);
                                }
                            }
                            byte[] bArr2 = bArrRotateNV21Negative90;
                            this.inputBuffers = EasyCameraCap.this.mMediaCodec.getInputBuffers();
                            this.outputBuffers = EasyCameraCap.this.mMediaCodec.getOutputBuffers();
                            int iDequeueInputBuffer = EasyCameraCap.this.mMediaCodec.dequeueInputBuffer(5000L);
                            if (iDequeueInputBuffer >= 0) {
                                this.inputBuffers[iDequeueInputBuffer].clear();
                                EasyCameraCap.this.mConvertor.convert(bArr2, this.inputBuffers[iDequeueInputBuffer]);
                                EasyCameraCap.this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, this.inputBuffers[iDequeueInputBuffer].position(), j11 * 1000, 0);
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                do {
                                    iDequeueOutputBuffer = EasyCameraCap.this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                                    if (iDequeueOutputBuffer < 0) {
                                        break;
                                    }
                                    ByteBuffer byteBuffer = this.outputBuffers[iDequeueOutputBuffer];
                                    if (EasyCameraCap.this.MIMETYPE.equals("video/avc")) {
                                        int i12 = byteBuffer.get(4) & 31;
                                        C6335d.m22919d().mo22905d(EasyCameraCap.TAG, String.format("type is %d", Integer.valueOf(i12)));
                                        if (i12 == 7 || i12 == 8) {
                                            int i13 = bufferInfo.size;
                                            byte[] bArr3 = new byte[i13];
                                            byteBuffer.get(bArr3, 0, i13);
                                            this.mPpsSps = bArr3;
                                        } else if (i12 == 5) {
                                            byte[] bArr4 = this.mPpsSps;
                                            System.arraycopy(bArr4, 0, bArr, 0, bArr4.length);
                                            byteBuffer.get(bArr, this.mPpsSps.length, bufferInfo.size);
                                            EasyVideoStreamCallback easyVideoStreamCallback = EasyCameraCap.this.easyVideoStreamCallback;
                                            if (easyVideoStreamCallback != null) {
                                                easyVideoStreamCallback.videoDataBack(bufferInfo.presentationTimeUs / 1000, bArr, 0, bufferInfo.size + this.mPpsSps.length);
                                            }
                                        } else {
                                            byteBuffer.get(bArr, 0, bufferInfo.size);
                                            if (System.currentTimeMillis() - this.timeStamp >= 3000) {
                                                this.timeStamp = System.currentTimeMillis();
                                                if (Build.VERSION.SDK_INT >= 23) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putInt("request-sync", 0);
                                                    EasyCameraCap.this.mMediaCodec.setParameters(bundle);
                                                }
                                            }
                                            EasyVideoStreamCallback easyVideoStreamCallback2 = EasyCameraCap.this.easyVideoStreamCallback;
                                            if (easyVideoStreamCallback2 != null) {
                                                easyVideoStreamCallback2.videoDataBack(bufferInfo.presentationTimeUs / 1000, bArr, 0, bufferInfo.size);
                                            }
                                        }
                                    } else {
                                        int i14 = (byteBuffer.get(4) & InterfaceC3877j.a.f7794C0) >> 1;
                                        C6335d.m22919d().mo22909i(EasyCameraCap.TAG, "---type:" + i14);
                                        if (i14 == 32 || i14 == 33 || i14 == 34) {
                                            int i15 = bufferInfo.size;
                                            byte[] bArr5 = new byte[i15];
                                            byteBuffer.get(bArr5, 0, i15);
                                            this.mPpsSps = bArr5;
                                        } else if (i14 < 16 || i14 > 21) {
                                            byteBuffer.get(bArr, 0, bufferInfo.size);
                                            if (System.currentTimeMillis() - this.timeStamp >= 3000) {
                                                this.timeStamp = System.currentTimeMillis();
                                                if (Build.VERSION.SDK_INT >= 23) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putInt("request-sync", 0);
                                                    EasyCameraCap.this.mMediaCodec.setParameters(bundle2);
                                                }
                                            }
                                            EasyVideoStreamCallback easyVideoStreamCallback3 = EasyCameraCap.this.easyVideoStreamCallback;
                                            if (easyVideoStreamCallback3 != null) {
                                                easyVideoStreamCallback3.videoDataBack(bufferInfo.presentationTimeUs / 1000, bArr, 0, bufferInfo.size);
                                            }
                                        } else {
                                            byte[] bArr6 = this.mPpsSps;
                                            System.arraycopy(bArr6, 0, bArr, 0, bArr6.length);
                                            byteBuffer.get(bArr, this.mPpsSps.length, bufferInfo.size);
                                            EasyVideoStreamCallback easyVideoStreamCallback4 = EasyCameraCap.this.easyVideoStreamCallback;
                                            if (easyVideoStreamCallback4 != null) {
                                                easyVideoStreamCallback4.videoDataBack(bufferInfo.presentationTimeUs / 1000, bArr, 0, bufferInfo.size + this.mPpsSps.length);
                                            }
                                        }
                                    }
                                    EasyCameraCap.this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                } while (iDequeueOutputBuffer >= 0);
                            }
                            EasyCameraCap.this.yuv_caches.offer(bArr2);
                        }
                    }
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    if (EasyCameraCap.this.mMediaCodec != null) {
                        EasyCameraCap.this.mMediaCodec.stop();
                        EasyCameraCap.this.mMediaCodec.release();
                        EasyCameraCap.this.mMediaCodec = null;
                    }
                }
            } finally {
                if (EasyCameraCap.this.mMediaCodec != null) {
                    EasyCameraCap.this.mMediaCodec.stop();
                    EasyCameraCap.this.mMediaCodec.release();
                    EasyCameraCap.this.mMediaCodec = null;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TimedBuffer {
        byte[] buffer;
        long time = System.currentTimeMillis();

        public TimedBuffer(byte[] data) {
            this.buffer = data;
        }
    }

    private synchronized void destroyCamera() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
            try {
                this.mCamera.release();
            } catch (Exception unused) {
            }
            this.mCamera = null;
        }
    }

    public static int[] determineMaximumSupportedFramerate(Camera.Parameters parameters) {
        int[] iArr = {0, 0};
        for (int[] iArr2 : parameters.getSupportedPreviewFpsRange()) {
            int i11 = iArr2[1];
            int i12 = iArr[1];
            if (i11 > i12 || (iArr2[0] > iArr[0] && i11 == i12)) {
                iArr = iArr2;
            }
        }
        return iArr;
    }

    private synchronized void stopPreview() {
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
            this.mCamera.setPreviewCallbackWithBuffer(null);
        }
    }

    public synchronized Camera getCamera() {
        return this.mCamera;
    }

    public synchronized void startPreview() {
        if (this.mCamera != null) {
            this.yuv_caches.clear();
            this.yuvs.clear();
            this.mCamera.startPreview();
            try {
                this.mCamera.autoFocus(null);
            } catch (Exception unused) {
                C6335d.m22919d().mo22909i(TAG, "auto foucus fail");
            }
            int previewFormat = this.mCamera.getParameters().getPreviewFormat();
            Camera.Size previewSize = this.mCamera.getParameters().getPreviewSize();
            this.mCamera.addCallbackBuffer(new byte[((previewSize.width * previewSize.height) * ImageFormat.getBitsPerPixel(previewFormat)) / 8]);
            this.mCamera.setPreviewCallbackWithBuffer(this.previewCallback);
        }
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public int stopStream() throws InterruptedException {
        this.codecAvailable = false;
        Consumer consumer = this.mConsumer;
        if (consumer != null) {
            consumer.interrupt();
            try {
                consumer.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            this.mConsumer = null;
        }
        return 0;
    }

    private boolean createCamera() throws IOException {
        if (this.mCamera != null) {
            destroyCamera();
        }
        try {
            Camera cameraOpen = Camera.open(this.mCameraId);
            this.mCamera = cameraOpen;
            Camera.Parameters parameters = cameraOpen.getParameters();
            determineMaximumSupportedFramerate(parameters);
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(this.mCameraId, cameraInfo);
            int i11 = cameraInfo.orientation;
            if (this.mCameraId == 1) {
                i11 += 180;
            }
            parameters.setRotation(((i11 + 360) - this.mDgree) % 360);
            parameters.setPreviewFormat(17);
            parameters.getSupportedPreviewSizes();
            parameters.setPreviewSize(this.width, this.height);
            parameters.setPreviewFrameRate(20);
            this.mCamera.setParameters(parameters);
            this.mCamera.setDisplayOrientation(((i11 - this.mDgree) + 360) % 360);
            this.mCamera.setPreviewDisplay(this.mSurfaceHolder);
            return true;
        } catch (Exception e11) {
            StringWriter stringWriter = new StringWriter();
            e11.printStackTrace(new PrintWriter(stringWriter));
            stringWriter.toString();
            destroyCamera();
            e11.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startMediaCodec() {
        EncoderDebugger encoderDebuggerBuildDebug = this.mPortraitScreen ? EncoderDebugger.buildDebug(this.mApplicationContext, this.MIMETYPE, true, this.width, this.height, this.framerate) : EncoderDebugger.buildDebug(this.mApplicationContext, this.MIMETYPE, true, this.height, this.width, this.framerate);
        this.mConvertor = encoderDebuggerBuildDebug.getNV21Convertor();
        try {
            C6335d.m22919d().mo22909i(TAG, "gavin codec name" + encoderDebuggerBuildDebug.getEncoderName());
            this.mMediaCodec = MediaCodec.createByCodecName(encoderDebuggerBuildDebug.getEncoderName());
            MediaFormat mediaFormatCreateVideoFormat = (this.mDgree == 0 && this.mPortraitScreen) ? MediaFormat.createVideoFormat(this.MIMETYPE, this.height, this.width) : MediaFormat.createVideoFormat(this.MIMETYPE, this.width, this.height);
            mediaFormatCreateVideoFormat.setInteger("bitrate", this.bitrate);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", this.framerate);
            mediaFormatCreateVideoFormat.setInteger("color-format", encoderDebuggerBuildDebug.getEncoderColorFormat());
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            this.mMediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mMediaCodec.start();
            this.codecAvailable = true;
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public void changeScreenOrientation() {
        this.mPortraitScreen = !this.mPortraitScreen;
    }

    public boolean getScreenOrientation() {
        return this.mPortraitScreen;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public int init(String mimeType, int w11, int h11, int fps, int bitRate, EasyVideoStreamCallback cb2) throws IOException {
        this.MIMETYPE = mimeType;
        this.width = w11;
        this.height = h11;
        this.framerate = fps;
        this.bitrate = bitRate;
        this.easyVideoStreamCallback = cb2;
        setDgree(0);
        createCamera();
        startPreview();
        return 0;
    }

    public void reStartStream() throws InterruptedException, IOException {
        if (this.mCamera == null) {
            return;
        }
        stopStream();
        uninit();
        init(this.MIMETYPE, this.width, this.height, this.framerate, this.bitrate, this.easyVideoStreamCallback);
        stopStream();
    }

    public void setDgree(int dgree) {
        this.mDgree = dgree;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public int startStream() throws InterruptedException {
        this.yuv_caches.clear();
        this.yuvs.clear();
        Consumer consumer = this.mConsumer;
        if (consumer != null) {
            this.mConsumer = null;
            consumer.interrupt();
            try {
                consumer.join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        Consumer consumer2 = new Consumer();
        this.mConsumer = consumer2;
        consumer2.start();
        return 0;
    }

    public void switchCamera() throws IOException {
        if (this.isCameraBack) {
            this.isCameraBack = false;
        } else {
            this.isCameraBack = true;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i11 = 0; i11 < numberOfCameras; i11++) {
            Camera.getCameraInfo(i11, cameraInfo);
            if (this.mCameraId == 1) {
                if (cameraInfo.facing == 1) {
                    destroyCamera();
                    this.mCamera = null;
                    this.mCameraId = 0;
                    createCamera();
                    startPreview();
                    return;
                }
            } else if (cameraInfo.facing == 0) {
                destroyCamera();
                this.mCamera = null;
                this.mCameraId = 1;
                createCamera();
                startPreview();
                return;
            }
        }
    }

    public void updateResolution(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public EasyCameraCap(Context context, SurfaceView mSurfaceView, int cameraId) {
        this.mCameraId = 0;
        this.mApplicationContext = context;
        this.mSurfaceView = mSurfaceView;
        this.mSurfaceHolder = mSurfaceView.getHolder();
        this.mCameraId = cameraId;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.base.EasyVideoSource
    public int uninit() throws InterruptedException {
        stopStream();
        destroyCamera();
        return 0;
    }
}
