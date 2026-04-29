package com.landicorp.robert.comm.setting;

import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.robert.comm.control.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioCommParam implements Cloneable {
    private static final String LOG_FILENAME = "I-AudioCommParam.txt";
    private int audioSource;
    private short frameLength;
    private int playSampleFrequency;
    private int recordSampleFrequency;
    private short recvBaud;
    private short sendBaud;
    private float sendVolume;
    private short voltage;
    private int wave;

    public AudioCommParam(int i11, short s11, float f11, short s12, short s13, int i12, short s14, String str) {
        this.wave = i11;
        this.sendBaud = s11;
        this.sendVolume = f11;
        this.recvBaud = s12;
        this.audioSource = i12;
        this.voltage = s13;
        this.frameLength = s14;
        this.playSampleFrequency = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.recordSampleFrequency = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
    }

    public int XCP_getAudioSource() {
        return this.audioSource;
    }

    public short XCP_getFrameLength() {
        return this.frameLength;
    }

    public int XCP_getPlaySampleFrequency() {
        return this.playSampleFrequency;
    }

    public int XCP_getRecordSampleFrequency() {
        return this.recordSampleFrequency;
    }

    public short XCP_getRecvBaud() {
        return this.recvBaud;
    }

    public short XCP_getSendBaud() {
        return this.sendBaud;
    }

    public float XCP_getSendVolume() {
        return this.sendVolume;
    }

    public short XCP_getVoltage() {
        return this.voltage;
    }

    public int XCP_getWave() {
        return this.wave;
    }

    public void XCP_setAudioSource(int i11) {
        this.audioSource = i11;
    }

    public void XCP_setFrameLength(short s11) {
        this.frameLength = s11;
    }

    public void XCP_setPlaySampleFrequency(int i11) {
        this.playSampleFrequency = i11;
    }

    public void XCP_setRecordSampleFrequency(int i11) {
        this.recordSampleFrequency = i11;
    }

    public void XCP_setRecvBaud(short s11) {
        this.recvBaud = s11;
    }

    public void XCP_setSendBaud(short s11) {
        this.sendBaud = s11;
    }

    public void XCP_setSendVolume(float f11) {
        this.sendVolume = f11;
    }

    public void XCP_setVoltage(short s11) {
        this.voltage = s11;
    }

    public void XCP_setWave(int i11) {
        this.wave = i11;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AudioCommParam m170498clone() {
        try {
            return (AudioCommParam) super.clone();
        } catch (CloneNotSupportedException e11) {
            Logger.shareInstance().writeLog(LOG_FILENAME, "AudioCommParam : clone throw CloneNotSupportedException = " + e11.getMessage());
            return null;
        }
    }

    public String toString() {
        return String.valueOf(super.toString()) + " { wave = " + this.wave + " sendBaud = " + ((int) this.sendBaud) + " sendVolume = " + this.sendVolume + " recvBaud = " + ((int) this.recvBaud) + " audioSource = " + this.audioSource + " voltage = " + ((int) this.voltage) + " frameLength = " + ((int) this.frameLength) + " playSampleFrequency = " + this.playSampleFrequency + " recordSampleFrequency = " + this.recordSampleFrequency + " } ";
    }

    public AudioCommParam() {
        this.wave = 1;
        this.sendBaud = (short) 3675;
        this.sendVolume = 1.0f;
        this.recvBaud = (short) 3675;
        this.audioSource = 1;
        this.voltage = (short) 1500;
        this.frameLength = (short) 256;
        this.playSampleFrequency = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
        this.recordSampleFrequency = StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE;
    }
}
