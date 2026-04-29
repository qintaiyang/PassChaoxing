package com.landicorp.robert.comm.setting;

import android.os.Handler;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.robert.comm.decode.Decode;
import com.landicorp.robert.comm.decode.SquareDecode;
import com.landicorp.robert.comm.encode.Encode;
import com.landicorp.robert.comm.encode.SineEncodeForProtocol;
import com.landicorp.robert.comm.encode.SquareEncodeForProtocol;
import com.landicorp.robert.comm.link.DecodeThread;
import com.landicorp.robert.comm.link.PlayThread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CSetting {
    public static final int FRAME_LENGTH_MIN = 64;
    public static final int WAVE_SHAPE_SINE = 0;
    public static final int WAVE_SHAPE_SQUARE = 1;
    protected int deviceOutputVoltage;
    protected int frameMaxLength;
    protected Handler mRountineHandler;
    protected int playBaudRate;
    protected int playBufRate;
    protected int playSampleRate;
    protected float playVolume;
    protected int recordBaudRate;
    protected int recordBufRate;
    protected int recordSampleRate;
    protected int recordSource;
    protected int waveShape;

    public CSetting() {
        this.waveShape = 1;
        this.playBaudRate = 3675;
        this.playSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.playVolume = 1.0f;
        this.recordBaudRate = 3675;
        this.recordSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.deviceOutputVoltage = 3300;
        this.playBufRate = 2;
        this.recordBufRate = 4;
        this.frameMaxLength = 256;
        this.recordSource = 1;
        this.mRountineHandler = null;
        initSetting(null);
    }

    public Decode getDecode() {
        return new SquareDecode();
    }

    public DecodeThread getDecodeThread() {
        return new DecodeThread(this);
    }

    public int getDeviceOuputVoltage() {
        return this.deviceOutputVoltage;
    }

    public int getFrameMaxLength() {
        return this.frameMaxLength;
    }

    public int getPlayBaudRate() {
        return this.playBaudRate;
    }

    public int getPlayBufRate() {
        return this.playBufRate;
    }

    public int getPlaySampleRate() {
        return this.playSampleRate;
    }

    public PlayThread getPlayThread() {
        return new PlayThread(this);
    }

    public float getPlayVolume() {
        return this.playVolume;
    }

    public int getRecordBaudRate() {
        return this.recordBaudRate;
    }

    public int getRecordBufRate() {
        return this.recordBufRate;
    }

    public int getRecordSampleRate() {
        return this.recordSampleRate;
    }

    public int getRecordSource() {
        return this.recordSource;
    }

    public Handler getRoutineHandler() {
        return this.mRountineHandler;
    }

    public int getWaveShape() {
        return this.waveShape;
    }

    public void initSetting(AudioCommParam audioCommParam) {
        if (audioCommParam == null) {
            audioCommParam = new AudioCommParam();
        }
        if (audioCommParam.XCP_getFrameLength() < 64) {
            throw new IllegalArgumentException("CSetting : initSetting argument param's framelength is too small,it should be larger than 64");
        }
        setPlayBaudRate(audioCommParam.XCP_getSendBaud());
        setRecordBaudRate(audioCommParam.XCP_getRecvBaud());
        setPlayVolume(audioCommParam.XCP_getSendVolume());
        setWaveShape(audioCommParam.XCP_getWave());
        setDeviceOuputVoltage(audioCommParam.XCP_getVoltage());
        setFrameMaxLength(audioCommParam.XCP_getFrameLength());
        setRecordSource(audioCommParam.XCP_getAudioSource());
        setPlaySampleRate(audioCommParam.XCP_getPlaySampleFrequency());
        setRecordSampleRate(audioCommParam.XCP_getRecordSampleFrequency());
    }

    public void setDeviceOuputVoltage(int i11) {
        this.deviceOutputVoltage = i11;
    }

    public void setFrameMaxLength(int i11) {
        this.frameMaxLength = i11;
    }

    public void setPlayBaudRate(int i11) {
        this.playBaudRate = i11;
    }

    public void setPlayBufRate(int i11) {
        this.playBufRate = i11;
    }

    public void setPlaySampleRate(int i11) {
        this.playSampleRate = i11;
    }

    public void setPlayVolume(float f11) {
        this.playVolume = f11;
    }

    public void setRecordBaudRate(int i11) {
        this.recordBaudRate = i11;
    }

    public void setRecordBufRate(int i11) {
        this.recordBufRate = i11;
    }

    public void setRecordSampleRate(int i11) {
        this.recordSampleRate = i11;
    }

    public void setRecordSource(int i11) {
        this.recordSource = i11;
    }

    public void setRoutineHandler(Handler handler) {
        this.mRountineHandler = handler;
    }

    public void setWaveShape(int i11) {
        this.waveShape = i11;
    }

    public String toString() {
        return String.valueOf(super.toString()) + (" setting: wave = " + this.waveShape + "; sendBaudrate = " + this.playBaudRate + "; sendVolume = " + this.playVolume + "; recvBaudrate = " + this.recordBaudRate + "; ; voltage = " + this.deviceOutputVoltage + "; AudioSource = " + this.recordSource + "; FrameLength = " + this.frameMaxLength + "; sendSampleRate = " + this.playSampleRate + "; recvSampleRate = " + this.recordSampleRate);
    }

    public Encode getEncode() {
        if (getWaveShape() != 0) {
            return new SquareEncodeForProtocol(this);
        }
        return new SineEncodeForProtocol(this);
    }

    public CSetting(AudioCommParam audioCommParam) {
        this.waveShape = 1;
        this.playBaudRate = 3675;
        this.playSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.playVolume = 1.0f;
        this.recordBaudRate = 3675;
        this.recordSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.deviceOutputVoltage = 3300;
        this.playBufRate = 2;
        this.recordBufRate = 4;
        this.frameMaxLength = 256;
        this.recordSource = 1;
        this.mRountineHandler = null;
        initSetting(audioCommParam);
    }

    public CSetting(CSetting cSetting) {
        this.waveShape = 1;
        this.playBaudRate = 3675;
        this.playSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.playVolume = 1.0f;
        this.recordBaudRate = 3675;
        this.recordSampleRate = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.deviceOutputVoltage = 3300;
        this.playBufRate = 2;
        this.recordBufRate = 4;
        this.frameMaxLength = 256;
        this.recordSource = 1;
        this.mRountineHandler = null;
        this.deviceOutputVoltage = cSetting.deviceOutputVoltage;
        this.frameMaxLength = cSetting.frameMaxLength;
        this.mRountineHandler = cSetting.mRountineHandler;
        this.playBaudRate = cSetting.playBaudRate;
        this.playBufRate = cSetting.playBufRate;
        this.playSampleRate = cSetting.playSampleRate;
        this.playVolume = cSetting.playVolume;
        this.recordBaudRate = cSetting.recordBaudRate;
        this.recordSampleRate = cSetting.recordSampleRate;
        this.recordSource = cSetting.recordSource;
        this.recordBufRate = cSetting.recordBufRate;
        this.waveShape = cSetting.waveShape;
    }
}
