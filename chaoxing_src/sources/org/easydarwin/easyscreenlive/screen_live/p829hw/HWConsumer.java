package org.easydarwin.easyscreenlive.screen_live.p829hw;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HWConsumer extends Thread implements VideoConsumer {
    private static final String TAG = "Pusher";
    private CodecInfo codecInfo;
    private ByteBuffer[] inputBuffers;
    private final Context mContext;
    private int mHeight;
    private MediaCodec mMediaCodec;
    private volatile boolean mVideoStarted;
    private int mWidth;
    private MediaFormat newFormat;
    private ByteBuffer[] outputBuffers;
    final int millisPerframe = 50;
    long lastPush = 0;

    @Override // org.easydarwin.easyscreenlive.screen_live.p829hw.VideoConsumer
    public void onVideoStart(int width, int height) throws IOException {
        this.newFormat = null;
        this.mWidth = width;
        this.mHeight = height;
        startMediaCodec();
        if (Build.VERSION.SDK_INT >= 22) {
            this.outputBuffers = null;
            this.inputBuffers = null;
        } else {
            this.inputBuffers = this.mMediaCodec.getInputBuffers();
            this.outputBuffers = this.mMediaCodec.getOutputBuffers();
        }
        start();
        this.mVideoStarted = true;
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.p829hw.VideoConsumer
    public void onVideoStop() throws InterruptedException {
        do {
            this.newFormat = null;
            this.mVideoStarted = false;
            try {
                join();
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        } while (isAlive());
        if (this.mMediaCodec != null) {
            stopMediaCodec();
            this.mMediaCodec = null;
        }
    }

    public static ArrayList<CodecInfo> listEncoders(String mime) {
        ArrayList<CodecInfo> arrayList = new ArrayList<>();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i11 = 0; i11 < codecCount; i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (codecInfoAt.isEncoder() && codecMatch(mime, codecInfoAt)) {
                String name = codecInfoAt.getName();
                int colorFormat = getColorFormat(codecInfoAt, mime);
                if (colorFormat != 0) {
                    CodecInfo codecInfo = new CodecInfo();
                    codecInfo.mMimeType = mime;
                    codecInfo.mCodecOutName = name;
                    codecInfo.mInColorFormat = colorFormat;
                    arrayList.add(codecInfo);
                }
            }
        }
        return arrayList;
    }

    private void startMediaCodec() throws IOException {
        double d11;
        double d12;
        int i11 = this.mWidth;
        int i12 = this.mHeight;
        int i13 = (int) (i11 * i12 * 40 * 0.05f);
        if (i11 >= 1920 || i12 >= 1920) {
            d11 = i13;
            d12 = 0.3d;
        } else {
            if (i11 < 1280 && i12 < 1280) {
                if (i11 >= 720 || i12 >= 720) {
                    d11 = i13;
                    d12 = 0.6d;
                }
                this.mMediaCodec = MediaCodec.createByCodecName(this.codecInfo.mMimeType);
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecInfo.mMimeType, this.mWidth, this.mHeight);
                mediaFormatCreateVideoFormat.setInteger("bitrate", i13);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", 20);
                mediaFormatCreateVideoFormat.setInteger("color-format", this.codecInfo.mInColorFormat);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
                this.mMediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.mMediaCodec.start();
                Bundle bundle = new Bundle();
                bundle.putInt("request-sync", 0);
                this.mMediaCodec.setParameters(bundle);
            }
            d11 = i13;
            d12 = 0.4d;
        }
        i13 = (int) (d11 * d12);
        this.mMediaCodec = MediaCodec.createByCodecName(this.codecInfo.mMimeType);
        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(this.codecInfo.mMimeType, this.mWidth, this.mHeight);
        mediaFormatCreateVideoFormat2.setInteger("bitrate", i13);
        mediaFormatCreateVideoFormat2.setInteger("frame-rate", 20);
        mediaFormatCreateVideoFormat2.setInteger("color-format", this.codecInfo.mInColorFormat);
        mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 1);
        this.mMediaCodec.configure(mediaFormatCreateVideoFormat2, (Surface) null, (MediaCrypto) null, 1);
        this.mMediaCodec.start();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("request-sync", 0);
        this.mMediaCodec.setParameters(bundle2);
    }

    private void stopMediaCodec() {
        this.mMediaCodec.stop();
        this.mMediaCodec.release();
    }

    @Override // org.easydarwin.easyscreenlive.screen_live.p829hw.VideoConsumer
    public int onVideo(byte[] data, int format) throws MediaCodec.CryptoException, InterruptedException {
        if (!this.mVideoStarted) {
            return 0;
        }
        try {
            if (this.lastPush == 0) {
                this.lastPush = System.currentTimeMillis();
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.lastPush;
            if (jCurrentTimeMillis >= 0) {
                jCurrentTimeMillis = 50 - jCurrentTimeMillis;
                if (jCurrentTimeMillis > 0) {
                    Thread.sleep(jCurrentTimeMillis / 2);
                }
            }
            int i11 = this.codecInfo.mInColorFormat;
            int iDequeueInputBuffer = this.mMediaCodec.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.mMediaCodec.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                inputBuffer.put(data);
                inputBuffer.clear();
                this.mMediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, data.length, System.nanoTime() / 1000, 1);
            }
            if (jCurrentTimeMillis > 0) {
                Thread.sleep(jCurrentTimeMillis / 2);
            }
            this.lastPush = System.currentTimeMillis();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        return 0;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        byte[] bArr;
        boolean z11;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        byte[] bArr2 = new byte[0];
        byte[] bArr3 = new byte[this.mWidth * this.mHeight];
        do {
            int iDequeueOutputBuffer = this.mMediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -3) {
                    this.outputBuffers = this.mMediaCodec.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    synchronized (this) {
                        this.newFormat = this.mMediaCodec.getOutputFormat();
                    }
                } else if (iDequeueOutputBuffer >= 0) {
                    ByteBuffer outputBuffer = this.mMediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    int i11 = bufferInfo.flags;
                    if ((i11 & 2) != 0) {
                        z11 = (i11 & 1) != 0;
                        if (z11) {
                            bArr = new byte[0];
                        } else {
                            bArr2 = new byte[bufferInfo.size];
                            outputBuffer.get(bArr2);
                            this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        }
                    } else {
                        bArr = bArr2;
                        z11 = false;
                    }
                    boolean z12 = z11 | ((i11 & 1) != 0);
                    int length = bArr.length;
                    int i12 = bufferInfo.size;
                    int i13 = length + i12;
                    if (i13 > bArr3.length) {
                        bArr3 = new byte[i13];
                    }
                    if (z12) {
                        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
                        outputBuffer.get(bArr3, bArr.length, bufferInfo.size);
                    } else {
                        outputBuffer.get(bArr3, 0, i12);
                    }
                    this.mMediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    bArr2 = bArr;
                }
            }
        } while (this.mVideoStarted);
    }

    public HWConsumer(Context context, String mMimeType) {
        this.mContext = context;
        ArrayList<CodecInfo> arrayListListEncoders = listEncoders(mMimeType);
        for (int i11 = 0; i11 < arrayListListEncoders.size(); i11++) {
            CodecInfo codecInfo = arrayListListEncoders.get(i11);
            C6335d.m22919d().mo22909i(TAG, "support CodecName:" + codecInfo.mMimeType + "  inColorFormat:" + codecInfo.mInColorFormat);
        }
        this.codecInfo = new CodecInfo();
        CodecInfo codecInfo2 = arrayListListEncoders.get(0);
        CodecInfo codecInfo3 = this.codecInfo;
        codecInfo3.mMimeType = mMimeType;
        codecInfo3.mCodecOutName = codecInfo2.mCodecOutName;
        codecInfo3.mInColorFormat = codecInfo2.mInColorFormat;
    }

    public static boolean codecMatch(String mimeType, MediaCodecInfo codecInfo) {
        for (String str : codecInfo.getSupportedTypes()) {
            if (str.equalsIgnoreCase(mimeType)) {
                return true;
            }
        }
        return false;
    }

    public static int getColorFormat(MediaCodecInfo codecInfo, String mimeType) {
        int[] iArr = codecInfo.getCapabilitiesForType(mimeType).colorFormats;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(Integer.valueOf(iArr2[i11]));
        }
        if (arrayList.contains(21)) {
            return 21;
        }
        if (arrayList.contains(19)) {
            return 19;
        }
        if (arrayList.contains(20)) {
            return 20;
        }
        if (!arrayList.contains(2130706688)) {
            return 0;
        }
        return 2130706688;
    }
}
