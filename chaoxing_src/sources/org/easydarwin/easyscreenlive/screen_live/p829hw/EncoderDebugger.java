package org.easydarwin.easyscreenlive.screen_live.p829hw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Base64;
import android.view.Surface;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.easydarwin.easyscreenlive.screen_live.p829hw.CodecManager;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EncoderDebugger {
    private static final boolean DEBUG = true;
    private static final int NB_DECODED = 34;
    private static final int NB_ENCODED = 50;
    private static final String PREF_PREFIX = "libstreaming-";
    public static final String TAG = "EncoderDebugger";
    private static final boolean VERBOSE = true;
    private static final int VERSION = 3;
    private int BITRATE = 1000000;
    private int FRAMERATE = 20;
    private String MIME_TYPE = "video/avc";
    private boolean isHardwareEncoder = true;
    private String mB64PPS;
    private String mB64SPS;
    private String mB64VPS;
    private byte[] mData;
    private byte[][] mDecodedVideo;
    private MediaCodec mEncoder;
    private int mEncoderColorFormat;
    private String mEncoderName;
    private String mErrorLog;
    private int mHeight;
    private byte[] mInitialImage;
    private NV21Convertor mNV21;
    private byte[] mPPS;
    private SharedPreferences mPreferences;
    private byte[] mSPS;
    private int mSize;
    private byte[] mVPS;
    private byte[][] mVideo;
    private int mWidth;

    public static synchronized EncoderDebugger buildDebug(Context context, String mimiType, boolean isHardwareEncoder, int width, int height, int framerate) {
        return buildDebug(PreferenceManager.getDefaultSharedPreferences(context), mimiType, isHardwareEncoder, width, height, framerate);
    }

    private boolean checkTestNeeded() {
        return true;
    }

    private void check(boolean cond, String message) {
        if (cond) {
            return;
        }
        C6335d.m22919d().mo22907e(TAG, message);
        throw new IllegalStateException(message);
    }

    private void configureEncoder() throws IOException {
        try {
            this.mEncoder = MediaCodec.createEncoderByType(this.MIME_TYPE);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.MIME_TYPE, this.mWidth, this.mHeight);
            mediaFormatCreateVideoFormat.setInteger("bitrate", this.BITRATE);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", this.FRAMERATE);
            mediaFormatCreateVideoFormat.setInteger("color-format", this.mEncoderColorFormat);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            this.mEncoder.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mEncoder.start();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void createTestImage() {
        int i11;
        this.mInitialImage = new byte[(this.mSize * 3) / 2];
        int i12 = 0;
        while (true) {
            i11 = this.mSize;
            if (i12 >= i11) {
                break;
            }
            this.mInitialImage[i12] = (byte) ((i12 % InterfaceC32369r.f125246u1) + 40);
            i12++;
        }
        while (i11 < (this.mSize * 3) / 2) {
            byte[] bArr = this.mInitialImage;
            bArr[i11] = (byte) ((i11 % 200) + 40);
            bArr[i11 + 1] = (byte) (((i11 + 99) % 200) + 40);
            i11 += 2;
        }
    }

    public static int getXPS(byte[] data, int offset, int length, byte[] dataOut, int[] outLen, int type) {
        int i11;
        while (true) {
            i11 = length - 4;
            if (offset >= i11) {
                offset = -1;
                break;
            }
            if (data[offset] == 0 && data[offset + 1] == 0 && 1 == data[offset + 2] && type == (data[offset + 3] & 15)) {
                break;
            }
            offset++;
        }
        if (-1 == offset) {
            return -1;
        }
        int i12 = offset + 4;
        while (true) {
            if (i12 >= i11) {
                i12 = -1;
                break;
            }
            if (data[i12] == 0 && data[i12 + 1] == 0 && data[i12 + 2] == 0) {
                break;
            }
            i12++;
        }
        if (-1 == i12) {
            return -2;
        }
        int i13 = i12 - offset;
        int i14 = i13 + 1;
        if (i14 > outLen[0]) {
            return -3;
        }
        dataOut[0] = 0;
        System.arraycopy(data, offset, dataOut, 1, i13);
        outLen[0] = i14;
        return 0;
    }

    private void releaseEncoder() {
        MediaCodec mediaCodec = this.mEncoder;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception unused) {
            }
            try {
                this.mEncoder.release();
            } catch (Exception unused2) {
            }
        }
    }

    private void reset() {
        this.mNV21 = new NV21Convertor();
        this.mVideo = new byte[50][];
        this.mDecodedVideo = new byte[34][];
        this.mErrorLog = "";
        this.mPPS = null;
        this.mSPS = null;
    }

    private void saveTestResult(boolean success) {
        String str = this.MIME_TYPE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.mWidth + "x" + this.mHeight + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        SharedPreferences.Editor editorEdit = this.mPreferences.edit();
        editorEdit.putBoolean(PREF_PREFIX + str + "success", success);
        if (success) {
            editorEdit.putInt(PREF_PREFIX + str + "lastSdk", Build.VERSION.SDK_INT);
            editorEdit.putInt(PREF_PREFIX + str + "lastVersion", 3);
            editorEdit.putInt(PREF_PREFIX + str + "sliceHeight", this.mNV21.getSliceHeigth());
            editorEdit.putInt(PREF_PREFIX + str + "stride", this.mNV21.getStride());
            editorEdit.putInt(PREF_PREFIX + str + "padding", this.mNV21.getYPadding());
            editorEdit.putBoolean(PREF_PREFIX + str + "planar", this.mNV21.getPlanar());
            editorEdit.putBoolean(PREF_PREFIX + str + "reversed", this.mNV21.getUVPanesReversed());
            editorEdit.putString(PREF_PREFIX + str + "encoderName", this.mEncoderName);
            editorEdit.putInt(PREF_PREFIX + str + "colorFormat", this.mEncoderColorFormat);
            editorEdit.putString(PREF_PREFIX + str + "encoderName", this.mEncoderName);
            editorEdit.putString(PREF_PREFIX + str + "pps", this.mB64PPS);
            editorEdit.putString(PREF_PREFIX + str + "sps", this.mB64SPS);
            if (this.MIME_TYPE.equals("video/hevc")) {
                editorEdit.putString(PREF_PREFIX + str + "vps", this.mB64VPS);
            }
        }
        editorEdit.commit();
    }

    private long searchSPSandPPS() throws MediaCodec.CryptoException {
        int i11;
        int i12;
        long jTimestamp = timestamp();
        ByteBuffer[] inputBuffers = this.mEncoder.getInputBuffers();
        ByteBuffer[] outputBuffers = this.mEncoder.getOutputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        byte[] bArr = new byte[128];
        C6335d.m22919d().mo22907e(TAG, "---------------------------" + this.MIME_TYPE);
        long jTimestamp2 = 0;
        int i13 = 4;
        int i14 = 4;
        while (true) {
            if (jTimestamp2 >= 3000000 || !(this.mSPS == null || this.mPPS == null)) {
                break;
            }
            long j11 = jTimestamp;
            int iDequeueInputBuffer = this.mEncoder.dequeueInputBuffer(1000000 / this.FRAMERATE);
            if (iDequeueInputBuffer >= 0) {
                check(inputBuffers[iDequeueInputBuffer].capacity() >= this.mData.length, "The input buffer is not big enough.");
                inputBuffers[iDequeueInputBuffer].clear();
                ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                byte[] bArr2 = this.mData;
                byteBuffer.put(bArr2, 0, bArr2.length);
                this.mEncoder.queueInputBuffer(iDequeueInputBuffer, 0, this.mData.length, timestamp(), 0);
            } else {
                C6335d.m22919d().mo22907e(TAG, "No buffer available !");
            }
            ByteBuffer[] byteBufferArr = inputBuffers;
            int iDequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(bufferInfo, 1000000 / this.FRAMERATE);
            if (iDequeueOutputBuffer == -2 && this.MIME_TYPE.equals("video/avc")) {
                MediaFormat outputFormat = this.mEncoder.getOutputFormat();
                ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-0");
                ByteBuffer byteBuffer3 = outputFormat.getByteBuffer("csd-1");
                if (byteBuffer2 != null) {
                    this.mSPS = new byte[byteBuffer2.capacity() - 4];
                    i12 = 4;
                    byteBuffer2.position(4);
                    byte[] bArr3 = this.mSPS;
                    byteBuffer2.get(bArr3, 0, bArr3.length);
                } else {
                    i12 = 4;
                }
                if (byteBuffer3 != null) {
                    this.mPPS = new byte[byteBuffer3.capacity() - i12];
                    byteBuffer3.position(i12);
                    byte[] bArr4 = this.mPPS;
                    byteBuffer3.get(bArr4, 0, bArr4.length);
                }
            } else {
                if (iDequeueOutputBuffer == -3) {
                    outputBuffers = this.mEncoder.getOutputBuffers();
                } else {
                    if (iDequeueOutputBuffer >= 0) {
                        int i15 = bufferInfo.size;
                        if (i15 < 128) {
                            outputBuffers[iDequeueOutputBuffer].get(bArr, 0, i15);
                            if (i15 > 0 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1) {
                                while (i13 < i15) {
                                    while (true) {
                                        if (bArr[i13] == 0 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 0) {
                                            if (bArr[i13 + 3] == 1) {
                                                break;
                                            }
                                        }
                                        if (i13 + 3 >= i15) {
                                            break;
                                        }
                                        i13++;
                                    }
                                    if (i13 + 3 >= i15) {
                                        i13 = i15;
                                    }
                                    if (this.MIME_TYPE.equals("video/avc")) {
                                        if ((bArr[i14] & 31) == 7) {
                                            int i16 = i13 - i14;
                                            byte[] bArr5 = new byte[i16];
                                            this.mSPS = bArr5;
                                            System.arraycopy(bArr, i14, bArr5, 0, i16);
                                        } else {
                                            int i17 = i13 - i14;
                                            byte[] bArr6 = new byte[i17];
                                            this.mPPS = bArr6;
                                            System.arraycopy(bArr, i14, bArr6, 0, i17);
                                        }
                                    } else if (this.MIME_TYPE.equals("video/hevc")) {
                                        C6335d.m22919d().mo22907e(TAG, "csd[q]   " + ((int) bArr[i14]));
                                        byte b11 = bArr[i14];
                                        if (b11 == 64) {
                                            int i18 = i13 - i14;
                                            byte[] bArr7 = new byte[i18];
                                            this.mVPS = bArr7;
                                            System.arraycopy(bArr, i14, bArr7, 0, i18);
                                        } else if (b11 == 66) {
                                            int i19 = i13 - i14;
                                            byte[] bArr8 = new byte[i19];
                                            this.mSPS = bArr8;
                                            System.arraycopy(bArr, i14, bArr8, 0, i19);
                                        } else if (b11 == 68) {
                                            int i21 = i13 - i14;
                                            byte[] bArr9 = new byte[i21];
                                            this.mPPS = bArr9;
                                            System.arraycopy(bArr, i14, bArr9, 0, i21);
                                        }
                                    }
                                    i14 = i13 + 4;
                                    i13 = i14;
                                }
                            }
                        }
                        this.mEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    }
                    jTimestamp2 = timestamp() - j11;
                    inputBuffers = byteBufferArr;
                    jTimestamp = j11;
                }
                jTimestamp2 = timestamp() - j11;
                inputBuffers = byteBufferArr;
                jTimestamp = j11;
            }
        }
        if (this.MIME_TYPE.equals("video/avc")) {
            check((this.mPPS != null) & (this.mSPS != null), "Could not determine the SPS & PPS.");
            i11 = 2;
        } else {
            check((this.mPPS != null) & (this.mSPS != null) & (this.mVPS != null), "Could not determine the SPS & PPS & VPS.");
            byte[] bArr10 = this.mVPS;
            i11 = 2;
            this.mB64VPS = Base64.encodeToString(bArr10, 0, bArr10.length, 2);
        }
        byte[] bArr11 = this.mPPS;
        this.mB64PPS = Base64.encodeToString(bArr11, 0, bArr11.length, i11);
        byte[] bArr12 = this.mSPS;
        this.mB64SPS = Base64.encodeToString(bArr12, 0, bArr12.length, i11);
        return jTimestamp2;
    }

    public String getB64PPS() {
        return this.mB64PPS;
    }

    public String getB64SPS() {
        return this.mB64SPS;
    }

    public String getB64VPS() {
        return this.mB64VPS;
    }

    public int getEncoderColorFormat() {
        return this.mEncoderColorFormat;
    }

    public String getEncoderName() {
        return this.mEncoderName;
    }

    public String getErrorLog() {
        return this.mErrorLog;
    }

    public NV21Convertor getNV21Convertor() {
        return this.mNV21;
    }

    public String toString() {
        return "EncoderDebugger [mEncoderColorFormat=" + this.mEncoderColorFormat + ", mEncoderName=" + this.mEncoderName + ", mErrorLog=" + this.mErrorLog + ", mEncoder=" + this.mEncoder + ", mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mSize=" + this.mSize + ", mSPS=" + Arrays.toString(this.mSPS) + ", mPPS=" + Arrays.toString(this.mPPS) + ", mData=" + Arrays.toString(this.mData) + ", mInitialImage=" + Arrays.toString(this.mInitialImage) + ", mNV21=" + this.mNV21 + ", mPreferences=" + this.mPreferences + ", mVideo=" + Arrays.toString(this.mVideo) + ", mDecodedVideo=" + Arrays.toString(this.mDecodedVideo) + ", mB64PPS=" + this.mB64PPS + ", mB64SPS=" + this.mB64SPS + "]";
    }

    private EncoderDebugger(SharedPreferences prefs, int width, int height) {
        this.mPreferences = prefs;
        this.mWidth = width;
        this.mHeight = height;
        this.mSize = width * height;
        reset();
    }

    private static synchronized EncoderDebugger buildDebug(SharedPreferences prefs, String mimiType, boolean isHardwareEncoder, int width, int height, int framerate) {
        EncoderDebugger encoderDebugger;
        encoderDebugger = new EncoderDebugger(prefs, width, height);
        encoderDebugger.MIME_TYPE = mimiType;
        encoderDebugger.FRAMERATE = framerate;
        encoderDebugger.BITRATE = (((width * 2) * height) * framerate) / 20;
        encoderDebugger.isHardwareEncoder = isHardwareEncoder;
        encoderDebugger.debug();
        return encoderDebugger;
    }

    private void debug() {
        if (!checkTestNeeded()) {
            String str = this.MIME_TYPE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.mWidth + "x" + this.mHeight + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            if (this.mPreferences.getBoolean(PREF_PREFIX + this.MIME_TYPE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str + "success", false)) {
                this.mNV21.setSize(this.mWidth, this.mHeight);
                this.mNV21.setSliceHeigth(this.mPreferences.getInt(PREF_PREFIX + str + "sliceHeight", 0));
                this.mNV21.setStride(this.mPreferences.getInt(PREF_PREFIX + str + "stride", 0));
                this.mNV21.setYPadding(this.mPreferences.getInt(PREF_PREFIX + str + "padding", 0));
                this.mNV21.setPlanar(this.mPreferences.getBoolean(PREF_PREFIX + str + "planar", false));
                this.mNV21.setColorPanesReversed(this.mPreferences.getBoolean(PREF_PREFIX + str + "reversed", false));
                this.mEncoderName = this.mPreferences.getString(PREF_PREFIX + str + "encoderName", "");
                this.mEncoderColorFormat = this.mPreferences.getInt(PREF_PREFIX + str + "colorFormat", 0);
                this.mB64PPS = this.mPreferences.getString(PREF_PREFIX + str + "pps", "");
                this.mB64SPS = this.mPreferences.getString(PREF_PREFIX + str + "sps", "");
                if (this.MIME_TYPE.equals("video/hevc")) {
                    this.mB64SPS = this.mPreferences.getString(PREF_PREFIX + str + "sps", "");
                    return;
                }
                return;
            }
            throw new RuntimeException(this.MIME_TYPE + " Phone not supported with this resolution (" + this.mWidth + "x" + this.mHeight + ")");
        }
        C6335d.m22919d().mo22905d(TAG, ">>>> Testing the phone for resolution " + this.mWidth + "x" + this.mHeight);
        CodecManager.Codec[] codecArrFindEncodersForMimeType = CodecManager.findEncodersForMimeType(this.MIME_TYPE);
        CodecManager.findDecodersForMimeType(this.MIME_TYPE);
        int length = 0;
        for (int i11 = 0; i11 < codecArrFindEncodersForMimeType.length; i11++) {
            length += codecArrFindEncodersForMimeType[i11].formats.length;
            C6335d.m22919d().mo22909i(TAG, "support encode name:" + codecArrFindEncodersForMimeType[i11].name);
        }
        int i12 = 1;
        for (int i13 = 0; i13 < codecArrFindEncodersForMimeType.length; i13++) {
            for (int i14 = 0; i14 < codecArrFindEncodersForMimeType[i13].formats.length; i14++) {
                reset();
                String str2 = codecArrFindEncodersForMimeType[i13].name;
                this.mEncoderName = str2;
                if (!this.isHardwareEncoder || !str2.contains("google.h264.encoder")) {
                    this.mEncoderColorFormat = codecArrFindEncodersForMimeType[i13].formats[i14].intValue();
                    AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(">> Test ");
                    int i15 = i12 + 1;
                    sb2.append(i12);
                    sb2.append("/");
                    sb2.append(length);
                    sb2.append(": ");
                    sb2.append(this.mEncoderName);
                    sb2.append(" with color format ");
                    sb2.append(this.mEncoderColorFormat);
                    sb2.append(" at ");
                    sb2.append(this.mWidth);
                    sb2.append("x");
                    sb2.append(this.mHeight);
                    abstractC6346oM22919d.mo22910v(TAG, sb2.toString());
                    this.mNV21.setSize(this.mWidth, this.mHeight);
                    this.mNV21.setSliceHeigth(this.mHeight);
                    this.mNV21.setStride(this.mWidth);
                    this.mNV21.setYPadding(0);
                    this.mNV21.setEncoderColorFormat(this.mEncoderColorFormat);
                    createTestImage();
                    this.mData = this.mNV21.convert(this.mInitialImage);
                    try {
                        try {
                            configureEncoder();
                            searchSPSandPPS();
                            saveTestResult(true);
                            C6335d.m22919d().mo22910v(TAG, "The encoder " + this.mEncoderName + " is usable with resolution " + this.mWidth + "x" + this.mHeight);
                            return;
                        } catch (Exception e11) {
                            StringWriter stringWriter = new StringWriter();
                            e11.printStackTrace(new PrintWriter(stringWriter));
                            String string = stringWriter.toString();
                            String str3 = "Encoder " + this.mEncoderName + " cannot be used with color format " + this.mEncoderColorFormat;
                            C6335d.m22919d().mo22908e(TAG, str3, e11);
                            this.mErrorLog += str3 + "\n" + string;
                            e11.printStackTrace();
                            releaseEncoder();
                            i12 = i15;
                        }
                    } finally {
                        releaseEncoder();
                    }
                }
            }
        }
        saveTestResult(false);
        C6335d.m22919d().mo22907e(TAG, "No usable encoder were found on the phone for resolution " + this.mWidth + "x" + this.mHeight);
        throw new RuntimeException("No usable encoder were found on the phone for resolution " + this.mWidth + "x" + this.mHeight);
    }

    private long timestamp() {
        return System.nanoTime() / 1000;
    }
}
