package com.tencent.cloud.stream.tts.core.utils;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PcmUtils {
    public static void convert2Wav(String inPcmFilePath, String outWavFilePath, int sampleRate, int channels, int bitNum) throws Throwable {
        convert2Wav(new File(inPcmFilePath), new File(outWavFilePath), sampleRate, channels, bitNum);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void convert2Wav(File inPcmFile, File outWavFile, int sampleRate, int channels, int bitNum) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        Exception exc;
        byte[] bArr = new byte[1024];
        int i11 = sampleRate * channels * bitNum;
        FileInputStream fileInputStream = null;
        try {
            long j11 = i11 / 8;
            FileInputStream fileInputStream2 = new FileInputStream(inPcmFile);
            try {
                fileOutputStream = new FileOutputStream(outWavFile, false);
            } catch (Exception e11) {
                exc = e11;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                fileOutputStream = null;
            }
            try {
                long size = fileInputStream2.getChannel().size();
                writeWaveFileHeader(fileOutputStream, size, 36 + size, sampleRate, channels, j11);
                while (true) {
                    int i12 = fileInputStream2.read(bArr);
                    if (i12 > 0) {
                        fileOutputStream.write(bArr, 0, i12);
                    } else {
                        try {
                            break;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
                fileInputStream2.close();
            } catch (Exception e13) {
                exc = e13;
                fileInputStream = fileInputStream2;
                try {
                    exc.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (fileOutputStream == null) {
                        return;
                    }
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th2 = th4;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        throw th2;
                    }
                    try {
                        fileOutputStream.close();
                        throw th2;
                    } catch (IOException e16) {
                        e16.printStackTrace();
                        throw th2;
                    }
                }
            } catch (Throwable th5) {
                th2 = th5;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                }
                if (fileOutputStream != null) {
                }
            }
        } catch (Exception e17) {
            exc = e17;
            fileOutputStream = null;
        } catch (Throwable th6) {
            th2 = th6;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
    }

    public static void pcm2Wav(byte[] pcm, byte[] wav, int sampleRate, int channels, int bitNum) {
        byte[] bArr = new byte[44];
        long length = pcm.length;
        writeWaveBytesHeader(bArr, length, 36 + length, sampleRate, channels, ((sampleRate * channels) * bitNum) / 8);
        System.arraycopy(bArr, 0, wav, 0, 44);
        System.arraycopy(pcm, 0, wav, 44, pcm.length);
    }

    private static void writeWaveBytesHeader(byte[] header, long totalAudioLen, long totalDataLen, int sampleRate, int channels, long byteRate) {
        header[0] = 82;
        header[1] = 73;
        header[2] = ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR;
        header[3] = ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR;
        header[4] = (byte) (totalDataLen & 255);
        header[5] = (byte) ((totalDataLen >> 8) & 255);
        header[6] = (byte) ((totalDataLen >> 16) & 255);
        header[7] = (byte) ((totalDataLen >> 24) & 255);
        header[8] = 87;
        header[9] = 65;
        header[10] = 86;
        header[11] = 69;
        header[12] = 102;
        header[13] = InterfaceC3877j.a.f7858t0;
        header[14] = 116;
        header[15] = ISO7816.INS_VERIFY_20;
        header[16] = 16;
        header[17] = 0;
        header[18] = 0;
        header[19] = 0;
        header[20] = 1;
        header[21] = 0;
        header[22] = (byte) channels;
        header[23] = 0;
        header[24] = (byte) (sampleRate & 255);
        header[25] = (byte) ((sampleRate >> 8) & 255);
        header[26] = (byte) ((sampleRate >> 16) & 255);
        header[27] = (byte) ((sampleRate >> 24) & 255);
        header[28] = (byte) (byteRate & 255);
        header[29] = (byte) ((byteRate >> 8) & 255);
        header[30] = (byte) ((byteRate >> 16) & 255);
        header[31] = (byte) ((byteRate >> 24) & 255);
        header[32] = (byte) ((channels * 16) / 8);
        header[33] = 0;
        header[34] = 16;
        header[35] = 0;
        header[36] = 100;
        header[37] = ASN1.TAG_ApplTemplate;
        header[38] = 116;
        header[39] = ASN1.TAG_ApplTemplate;
        header[40] = (byte) (totalAudioLen & 255);
        header[41] = (byte) ((totalAudioLen >> 8) & 255);
        header[42] = (byte) ((totalAudioLen >> 16) & 255);
        header[43] = (byte) ((totalAudioLen >> 24) & 255);
    }

    private static void writeWaveFileHeader(FileOutputStream out, long totalAudioLen, long totalDataLen, int sampleRate, int channels, long byteRate) throws IOException {
        byte[] bArr = new byte[44];
        writeWaveBytesHeader(bArr, totalAudioLen, totalDataLen, sampleRate, channels, byteRate);
        out.write(bArr, 0, 44);
    }

    public static void pcm2WavBytes(byte[] pcm, byte[] wav, int sampleRate, int channels, int bitNum) {
        pcm2Wav(pcm, wav, sampleRate, channels, bitNum);
    }
}
