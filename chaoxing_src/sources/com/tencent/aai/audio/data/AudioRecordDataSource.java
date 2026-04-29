package com.tencent.aai.audio.data;

import android.media.AudioRecord;
import android.os.Build;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ClientExceptionType;
import com.tencent.aai.log.AAILogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioRecordDataSource implements PcmAudioDataSource {
    private static final String TAG = "com.tencent.aai.audio.data.AudioRecordDataSource";
    private static boolean isSetSaveAudioRecordFiles;
    private static volatile boolean recording;
    private int audioFormat;
    private AudioRecord audioRecord;
    private int audioSource;
    private int bufferSize;
    private int channel;
    private int sampleRate;

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public void start() throws ClientException {
        AudioRecord audioRecord;
        synchronized (this) {
            try {
                if (recording) {
                    throw new ClientException(ClientExceptionType.AUDIO_RECORD_MULTIPLE_START);
                }
                AudioRecord audioRecord2 = Build.VERSION.SDK_INT == 29 ? new AudioRecord(7, this.sampleRate, this.channel, this.audioFormat, this.bufferSize) : new AudioRecord(this.audioSource, this.sampleRate, this.channel, this.audioFormat, this.bufferSize);
                this.audioRecord = audioRecord2;
                if (audioRecord2.getState() != 1) {
                    throw new ClientException(ClientExceptionType.AUDIO_RECORD_INIT_FAILED);
                }
                if (recording || (audioRecord = this.audioRecord) == null || audioRecord.getState() != 1) {
                    throw new ClientException(ClientExceptionType.AUDIO_RECORD_START_FAILED);
                }
                recording = true;
                try {
                    this.audioRecord.startRecording();
                } catch (IllegalStateException unused) {
                    throw new ClientException(ClientExceptionType.AUDIO_RECORD_START_FAILED);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public void stop() {
        synchronized (this) {
            try {
                AudioRecord audioRecord = this.audioRecord;
                if (audioRecord != null) {
                    audioRecord.stop();
                    this.audioRecord.release();
                }
                this.audioRecord = null;
                recording = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public boolean isSetSaveAudioRecordFiles() {
        return isSetSaveAudioRecordFiles;
    }

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public int read(short[] sArr, int i11) {
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null) {
            return -1;
        }
        return audioRecord.read(sArr, 0, i11);
    }

    public AudioRecordDataSource(boolean z11) {
        isSetSaveAudioRecordFiles = z11;
        this.audioSource = 1;
        this.sampleRate = 16000;
        this.channel = 16;
        this.audioFormat = 2;
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2) * 2;
        this.bufferSize = minBufferSize;
        if (minBufferSize < 0) {
            this.bufferSize = 0;
            AAILogger.m122612e(TAG, "AudioRecord.getMinBufferSize error");
        }
    }
}
