package com.tencent.aai.audio.utils;

import com.tencent.aai.log.AAILogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PcmToWav {
    private static final String TAG = "PcmToWav";

    private static void clearFiles(List<String> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            File file = new File(list.get(i11));
            if (file.exists() && file.getName().toLowerCase().endsWith(".pcm") && !file.getName().toLowerCase().equals("mergeTemp.pcm")) {
                file.delete();
            }
        }
    }

    public static boolean makePCMFileToWAVFile(String str, String str2, boolean z11) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        int length = (int) file.length();
        WaveHeader waveHeader = new WaveHeader();
        waveHeader.fileLength = length + 36;
        waveHeader.FmtHdrLeth = 16;
        waveHeader.BitsPerSample = (short) 16;
        waveHeader.Channels = (short) 1;
        waveHeader.FormatTag = (short) 1;
        waveHeader.SamplesPerSec = 16000;
        short s11 = (short) 2;
        waveHeader.BlockAlign = s11;
        waveHeader.AvgBytesPerSec = s11 * 16000;
        waveHeader.DataHdrLeth = length;
        try {
            byte[] header = waveHeader.getHeader();
            if (header.length != 44) {
                return false;
            }
            File file2 = new File(str2);
            if (file2.exists()) {
                file2.delete();
            }
            try {
                byte[] bArr = new byte[4096];
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
                bufferedOutputStream.write(header, 0, header.length);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                while (bufferedInputStream.read(bArr) != -1) {
                    bufferedOutputStream.write(bArr);
                }
                bufferedInputStream.close();
                bufferedOutputStream.close();
                if (z11) {
                    file.delete();
                }
                AAILogger.m122613i(TAG, "makePCMFileToWAVFile  success!" + new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
                return true;
            } catch (FileNotFoundException e11) {
                e = e11;
                AAILogger.m122612e(TAG, e.getMessage());
                return false;
            }
        } catch (IOException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean mergePCMFilesToWAVFile(List<String> list, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream2;
        File[] fileArr = new File[list.size()];
        int size = list.size();
        int length = 0;
        for (int i11 = 0; i11 < size; i11++) {
            File file = new File(list.get(i11));
            fileArr[i11] = file;
            length = (int) (length + file.length());
        }
        WaveHeader waveHeader = new WaveHeader();
        waveHeader.fileLength = length + 36;
        waveHeader.FmtHdrLeth = 16;
        waveHeader.BitsPerSample = (short) 16;
        waveHeader.Channels = (short) 2;
        waveHeader.FormatTag = (short) 1;
        waveHeader.SamplesPerSec = 8000;
        short s11 = (short) 4;
        waveHeader.BlockAlign = s11;
        ?? r72 = s11 * 8000;
        waveHeader.AvgBytesPerSec = r72;
        waveHeader.DataHdrLeth = length;
        try {
            byte[] header = waveHeader.getHeader();
            if (header.length != 44) {
                return false;
            }
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            }
            BufferedInputStream bufferedInputStream2 = null;
            try {
                try {
                    byte[] bArr = new byte[4096];
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
                    try {
                        bufferedOutputStream.write(header, 0, header.length);
                        int i12 = 0;
                        while (i12 < size) {
                            bufferedInputStream = new BufferedInputStream(new FileInputStream(fileArr[i12]));
                            while (bufferedInputStream.read(bArr) != -1) {
                                try {
                                    bufferedOutputStream.write(bArr);
                                } catch (FileNotFoundException e11) {
                                    e = e11;
                                    bufferedInputStream2 = bufferedInputStream;
                                    AAILogger.m122612e(TAG, e.getMessage());
                                    if (bufferedInputStream2 != null) {
                                        try {
                                            bufferedInputStream2.close();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException e13) {
                                            e13.printStackTrace();
                                        }
                                    }
                                    return false;
                                } catch (IOException e14) {
                                    e = e14;
                                    bufferedInputStream2 = bufferedInputStream;
                                    AAILogger.m122612e(TAG, e.getMessage());
                                    if (bufferedInputStream2 != null) {
                                        try {
                                            bufferedInputStream2.close();
                                        } catch (IOException e15) {
                                            e15.printStackTrace();
                                        }
                                    }
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException e16) {
                                            e16.printStackTrace();
                                        }
                                    }
                                    return false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedOutputStream2 = bufferedOutputStream;
                                    if (bufferedInputStream != null) {
                                    }
                                    if (bufferedOutputStream2 == null) {
                                    }
                                }
                            }
                            bufferedInputStream.close();
                            i12++;
                            bufferedInputStream2 = bufferedInputStream;
                        }
                        bufferedOutputStream.close();
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                        }
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e18) {
                            e18.printStackTrace();
                        }
                        AAILogger.m122613i(TAG, "mergePCMFilesToWAVFile  success!" + new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
                        return true;
                    } catch (FileNotFoundException e19) {
                        e = e19;
                    } catch (IOException e21) {
                        e = e21;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = null;
                    bufferedOutputStream2 = r72;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e22) {
                            e22.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream2 == null) {
                        throw th;
                    }
                    try {
                        bufferedOutputStream2.close();
                        throw th;
                    } catch (IOException e23) {
                        e23.printStackTrace();
                        throw th;
                    }
                }
            } catch (FileNotFoundException e24) {
                e = e24;
                bufferedOutputStream = null;
            } catch (IOException e25) {
                e = e25;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                r72 = 0;
                bufferedInputStream = null;
                bufferedOutputStream2 = r72;
                if (bufferedInputStream != null) {
                }
                if (bufferedOutputStream2 == null) {
                }
            }
        } catch (IOException e26) {
            AAILogger.m122612e(TAG, e26.getMessage());
            return false;
        }
    }
}
