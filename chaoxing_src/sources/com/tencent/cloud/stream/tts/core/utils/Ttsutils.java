package com.tencent.cloud.stream.tts.core.utils;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Ttsutils {
    public static int fill(InputStream in2, byte[] buffer) throws IOException {
        int i11;
        int length = buffer.length;
        int i12 = 0;
        do {
            i11 = in2.read(buffer, i12, length - i12);
            if (i11 >= 0 && (i12 = i12 + i11) == length) {
                return length;
            }
        } while (i11 != -1);
        return i12;
    }

    private static String saveWavFile(Context context, byte[] response, String fileName) throws IOException {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(fileName, 0);
            fileOutputStreamOpenFileOutput.write(response);
            fileOutputStreamOpenFileOutput.close();
            return new File(context.getFilesDir(), fileName + ".wav").getAbsolutePath();
        } catch (IOException e11) {
            AAILogger.m122760e("saveWavFile", "Failed save data to: " + fileName + ", error: " + e11.getMessage());
            return fileName;
        }
    }

    public static String printAndSaveResponse(Context context, int sampleRate, byte[] response, String sessionId) {
        if (response == null) {
            return null;
        }
        byte[] bArr = new byte[response.length + 44];
        PcmUtils.pcm2WavBytes(response, bArr, sampleRate, 1, sampleRate == 16000 ? 16 : 8);
        return saveWavFile(context, bArr, sessionId);
    }

    public static void saveResponseToFile(byte[] response, String filePath) throws IOException {
        try {
            new File(filePath).getParentFile().mkdirs();
            FileOutputStream fileOutputStream = new FileOutputStream(filePath, true);
            fileOutputStream.write(response);
            fileOutputStream.close();
        } catch (IOException e11) {
            AAILogger.m122760e("saveResponseToFile", "Failed save data to: " + filePath + ", error: " + e11.getMessage());
        }
    }

    public static String responsePcm2Wav(Context context, int sampleRate, byte[] response, String sessionId) {
        return printAndSaveResponse(context, sampleRate, response, sessionId);
    }
}
