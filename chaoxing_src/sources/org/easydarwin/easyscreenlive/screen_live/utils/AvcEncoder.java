package org.easydarwin.easyscreenlive.screen_live.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.iflytek.cloud.ErrorCode;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class AvcEncoder {
    private static final String TAG = "MeidaCodec";
    public byte[] configbyte;
    ByteBuffer[] inputBuffers;
    int m_framerate;
    int m_height;
    int m_width;
    private MediaCodec mediaCodec;
    FileOutputStream outStream;
    ByteBuffer[] outputBuffers;
    private BufferedOutputStream outputStream;
    private int TIMEOUT_USEC = ErrorCode.MSP_ERROR_HTTP_BASE;
    byte[] m_info = null;
    public boolean isRuning = false;
    int count = 0;

    public void StopThread() throws IOException {
        this.isRuning = false;
        try {
            StopEncoder();
            this.outputStream.flush();
            this.outputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private void NV21ToNV12(byte[] nv21, byte[] nv12, int width, int height) {
        int i11;
        if (nv21 == null || nv12 == null) {
            return;
        }
        int i12 = width * height;
        System.arraycopy(nv21, 0, nv12, 0, i12);
        for (int i13 = 0; i13 < i12; i13++) {
            nv12[i13] = nv21[i13];
        }
        int i14 = 0;
        while (true) {
            i11 = i12 / 2;
            if (i14 >= i11) {
                break;
            }
            int i15 = i12 + i14;
            nv12[i15 - 1] = nv21[i15];
            i14 += 2;
        }
        for (int i16 = 0; i16 < i11; i16 += 2) {
            int i17 = i12 + i16;
            nv12[i17] = nv21[i17 - 1];
        }
    }

    @SuppressLint({"NewApi"})
    private void StopEncoder() {
        try {
            this.mediaCodec.stop();
            this.mediaCodec.release();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void createfile(Context context) {
        File file = new File(C39258a.m159704f(context).getDirectory(), "test1.h264");
        if (file.exists()) {
            file.delete();
        }
        try {
            this.outputStream = new BufferedOutputStream(new FileOutputStream(file));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void StartEncoderThread() {
        new Thread(new Runnable() { // from class: org.easydarwin.easyscreenlive.screen_live.utils.AvcEncoder.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            @SuppressLint({"NewApi"})
            public void run() throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                AvcEncoder.this.isRuning = true;
                while (AvcEncoder.this.isRuning) {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).start();
    }

    @SuppressLint({"NewApi"})
    public AvcEncoder(Context context, int width, int height, int framerate, int bitrate) {
        this.m_width = width;
        this.m_height = height;
        this.m_framerate = framerate;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", width, height);
        mediaFormatCreateVideoFormat.setInteger("color-format", 21);
        mediaFormatCreateVideoFormat.setInteger("bitrate", width * height * 5);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        try {
            this.mediaCodec = MediaCodec.createEncoderByType("video/avc");
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        this.mediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.mediaCodec.start();
        createfile(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long computePresentationTime(long frameIndex) {
        return ((frameIndex * 1000000) / this.m_framerate) + 132;
    }
}
