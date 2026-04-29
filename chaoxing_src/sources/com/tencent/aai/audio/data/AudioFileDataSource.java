package com.tencent.aai.audio.data;

import android.util.Log;
import com.tencent.aai.audio.utils.CharUtils;
import com.tencent.aai.exception.ClientException;
import com.tencent.aai.log.AAILogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioFileDataSource implements PcmAudioDataSource {
    private static final String TAG = "AudioFileDataSource";
    private File audioFile;
    private FileInputStream fileInputStream;
    private int interval = 38;

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public boolean isSetSaveAudioRecordFiles() {
        return false;
    }

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public int read(short[] sArr, int i11) throws InterruptedException, IOException {
        int i12;
        try {
            Thread.sleep(this.interval);
            int i13 = i11 * 2;
            byte[] bArr = new byte[i13];
            short[] sArrByteArray2ShortArray = null;
            try {
                i12 = this.fileInputStream.read(bArr, 0, i13);
            } catch (IOException e11) {
                AAILogger.m122612e(TAG, "read audio file error:" + Log.getStackTraceString(e11));
            }
            if (i12 < 0 || (sArrByteArray2ShortArray = CharUtils.byteArray2ShortArray(bArr, i12)) == null) {
                return -1;
            }
            System.arraycopy(sArrByteArray2ShortArray, 0, sArr, 0, sArrByteArray2ShortArray.length);
            return sArrByteArray2ShortArray.length;
        } catch (InterruptedException e12) {
            AAILogger.m122612e(TAG, "read audio file sleep error:" + Log.getStackTraceString(e12));
            return -1;
        }
    }

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public void start() throws ClientException {
        try {
            this.fileInputStream = new FileInputStream(this.audioFile);
        } catch (FileNotFoundException unused) {
            throw new ClientException(-1, "audio source file not exist");
        }
    }

    @Override // com.tencent.aai.audio.data.PcmAudioDataSource
    public void stop() throws IOException {
        FileInputStream fileInputStream = this.fileInputStream;
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e11) {
                AAILogger.m122612e(TAG, "close audio file error:" + Log.getStackTraceString(e11));
            }
        }
    }

    public AudioFileDataSource(File file) {
        this.audioFile = file;
    }
}
