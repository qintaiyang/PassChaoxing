package org.easydarwin.easyscreenlive.screen_live.utils;

import android.content.Context;
import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.easydarwin.easyscreenlive.screen_live.p829hw.EncoderDebugger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class EasyMediaInfoHelper {
    private int u32AudioBitsPerSample;
    private int u32AudioChannel;
    private int u32AudioCodec;
    private int u32AudioSamplerate;
    private int u32PpsLength;
    private int u32SeiLength;
    private int u32SpsLength;
    private int u32VideoCodec;
    private int u32VideoFps;
    private int u32VpsLength;
    private byte[] tmpData = new byte[255];
    private byte[] mVps = new byte[255];
    private byte[] mSps = new byte[255];
    private byte[] mPps = new byte[128];
    private byte[] mMei = new byte[128];

    public boolean setH264MediaInfo(Context context, int w11, int h11, int frameRate) {
        this.u32VideoCodec = 28;
        this.u32VideoFps = frameRate;
        try {
            EncoderDebugger encoderDebuggerBuildDebug = EncoderDebugger.buildDebug(context, "video/avc", true, w11, h11, frameRate);
            this.mSps = Base64.decode(encoderDebuggerBuildDebug.getB64SPS(), 2);
            byte[] bArrDecode = Base64.decode(encoderDebuggerBuildDebug.getB64PPS(), 2);
            this.mPps = bArrDecode;
            this.u32SpsLength = this.mSps.length;
            this.u32PpsLength = bArrDecode.length;
            this.u32VpsLength = 0;
            this.u32SeiLength = 0;
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public void fillMediaInfo(byte[] mediaInfo) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(mediaInfo);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferWrap.putInt(this.u32VideoCodec);
        byteBufferWrap.putInt(this.u32VideoFps);
        byteBufferWrap.putInt(this.u32AudioCodec);
        byteBufferWrap.putInt(this.u32AudioSamplerate);
        byteBufferWrap.putInt(this.u32AudioChannel);
        byteBufferWrap.putInt(this.u32AudioBitsPerSample);
        byteBufferWrap.putInt(this.u32VpsLength);
        byteBufferWrap.putInt(this.u32SpsLength);
        byteBufferWrap.putInt(this.u32PpsLength);
        byteBufferWrap.putInt(this.u32SeiLength);
        byteBufferWrap.put(this.mVps);
        byte[] bArr = this.mVps;
        if (bArr.length < 255) {
            byteBufferWrap.put(this.tmpData, 0, 255 - bArr.length);
        }
        byte[] bArr2 = this.mSps;
        byteBufferWrap.put(bArr2, 0, bArr2.length);
        byte[] bArr3 = this.mSps;
        if (bArr3.length < 255) {
            byteBufferWrap.put(this.tmpData, 0, 255 - bArr3.length);
        }
        byte[] bArr4 = this.mPps;
        byteBufferWrap.put(bArr4, 0, bArr4.length);
        byte[] bArr5 = this.mPps;
        if (bArr5.length < 128) {
            byteBufferWrap.put(this.tmpData, 0, 128 - bArr5.length);
        }
        byteBufferWrap.put(this.mMei);
        byte[] bArr6 = this.mMei;
        if (bArr6.length < 128) {
            byteBufferWrap.put(this.tmpData, 0, 128 - bArr6.length);
        }
    }

    public void setAACMediaInfo(int u32AudioSamplerate, int u32AudioChannel, int u32AudioBitsPerSample) {
        this.u32AudioCodec = 86018;
        this.u32AudioChannel = u32AudioChannel;
        this.u32AudioSamplerate = u32AudioSamplerate;
        this.u32AudioBitsPerSample = u32AudioBitsPerSample;
    }

    public boolean setH265MediaInfo(Context context, int w11, int h11, int frameRate) {
        this.u32VideoCodec = 1211250229;
        this.u32VideoFps = frameRate;
        try {
            EncoderDebugger encoderDebuggerBuildDebug = EncoderDebugger.buildDebug(context, "video/hevc", true, w11, h11, frameRate);
            this.mSps = Base64.decode(encoderDebuggerBuildDebug.getB64SPS(), 2);
            this.mPps = Base64.decode(encoderDebuggerBuildDebug.getB64PPS(), 2);
            byte[] bArrDecode = Base64.decode(encoderDebuggerBuildDebug.getB64VPS(), 2);
            this.mVps = bArrDecode;
            this.u32SpsLength = this.mSps.length;
            this.u32PpsLength = this.mPps.length;
            this.u32VpsLength = bArrDecode.length;
            this.u32SeiLength = 0;
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
