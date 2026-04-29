package com.tencent.aai.audio.utils;

import android.os.Environment;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.export.LogType;
import com.tencent.aai.log.AAILogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WavCache {
    static String TAG = "WavCache";
    static String parentDirName = "/";
    static String wavName = "record.wav";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.audio.utils.WavCache$a */
    public class RunnableC30287a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ short[] f115241a;

        /* renamed from: b */
        public final /* synthetic */ int f115242b;

        /* renamed from: c */
        public final /* synthetic */ int f115243c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30287a(short[] sArr, int i11, int i12) {
            this.f115241a = sArr;
            this.f115242b = i11;
            this.f115243c = i12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v13, types: [java.io.FileOutputStream] */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v17, types: [java.io.FileOutputStream] */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v24 */
        /* JADX WARN: Type inference failed for: r2v25 */
        /* JADX WARN: Type inference failed for: r2v26 */
        /* JADX WARN: Type inference failed for: r2v27 */
        /* JADX WARN: Type inference failed for: r2v9 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            String str;
            Throwable th2;
            FileOutputStream fileOutputStream;
            IOException e11;
            FileNotFoundException e12;
            String str2;
            String str3;
            NBSRunnableInstrumentation.preRunMethod(this);
            File file = new File(Environment.getExternalStorageDirectory().toString() + WavCache.parentDirName);
            if (!file.exists()) {
                if (file.mkdirs()) {
                    str2 = WavCache.TAG;
                    str3 = "创建文件夹成功";
                } else {
                    str2 = WavCache.TAG;
                    str3 = "创建文件夹失败";
                }
                AAILogger.m122613i(str2, str3);
            }
            String str4 = System.currentTimeMillis() + ".pcm";
            File file2 = new File(file, str4);
            ?? r22 = str4;
            if (!file2.exists()) {
                try {
                    if (file2.createNewFile()) {
                        str = WavCache.TAG;
                        str4 = "创建文件成功";
                    } else {
                        str = WavCache.TAG;
                        str4 = "创建文件失败";
                    }
                    AAILogger.m122613i(str, str4);
                    r22 = str4;
                } catch (IOException e13) {
                    e13.printStackTrace();
                    r22 = str4;
                }
            }
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(CharUtils.shortArray2ByteArray(this.f115241a), this.f115242b * 2, this.f115243c * 2);
                        r22 = fileOutputStream;
                    } catch (FileNotFoundException e14) {
                        e12 = e14;
                        e12.printStackTrace();
                        r22 = fileOutputStream;
                        if (fileOutputStream != null) {
                            r22.close();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (IOException e15) {
                        e11 = e15;
                        e11.printStackTrace();
                        if (fileOutputStream != null) {
                            r22 = fileOutputStream;
                            r22.close();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (r22 != 0) {
                        try {
                            r22.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            } catch (FileNotFoundException e17) {
                fileOutputStream = null;
                e12 = e17;
            } catch (IOException e18) {
                fileOutputStream = null;
                e11 = e18;
            } catch (Throwable th4) {
                r22 = 0;
                th2 = th4;
                if (r22 != 0) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            try {
                r22.close();
            } catch (IOException e19) {
                e19.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.tencent.aai.audio.utils.WavCache$b */
    public class RunnableC30288b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f115244a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30288b(List list) {
            this.f115244a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (PcmToWav.mergePCMFilesToWAVFile(this.f115244a, FileUtils.getWavFileAbsolutePath("merge"))) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                IllegalStateException illegalStateException = new IllegalStateException("mergePCMFilesToWAVFile fail");
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw illegalStateException;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0091 A[EXC_TOP_SPLITTER, PHI: r1 r4
  0x0091: PHI (r1v7 ??) = (r1v4 ??), (r1v5 ??), (r1v14 ?? I:??[int, float, short, byte, char]), (r1v10 ??) binds: [B:54:0x00bc, B:65:0x00cf, B:26:0x008e, B:23:0x0089] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r4v13 ??) = (r4v10 ??), (r4v11 ??), (r4v19 ??), (r4v19 ??) binds: [B:54:0x00bc, B:65:0x00cf, B:26:0x008e, B:23:0x0089] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.FileOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void copyWaveFile() throws Throwable {
        String strPcmToWavFile;
        FileInputStream fileInputStream;
        ?? r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        try {
            strPcmToWavFile = pcmToWavFile(Environment.getExternalStorageDirectory().toString() + parentDirName + "/merge.pcm");
        } catch (IOException e11) {
            e11.printStackTrace();
            strPcmToWavFile = null;
        }
        if (strPcmToWavFile == null) {
            return;
        }
        File file = new File(strPcmToWavFile);
        ?? fileOutputStream = "merge.wav";
        File file2 = new File(Environment.getExternalStorageDirectory().toString() + parentDirName, "merge.wav");
        long j11 = (long) 16000;
        long j12 = (long) LogType.UNEXP_KNOWN_REASON;
        byte[] bArr = new byte[400];
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        long size = fileInputStream.getChannel().size();
                        WriteWaveFileHeader(fileOutputStream, size, size + 36, j11, 1, j12);
                        while (true) {
                            r12 = -1;
                            r12 = -1;
                            if (fileInputStream.read(bArr) != -1) {
                                fileOutputStream.write(bArr);
                            } else {
                                try {
                                    break;
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (FileNotFoundException e13) {
                        e = e13;
                        r12 = fileInputStream;
                        fileOutputStream = fileOutputStream;
                        e.printStackTrace();
                        if (r12 != 0) {
                            try {
                                r12.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (fileOutputStream != 0) {
                            fileOutputStream.close();
                        }
                    } catch (IOException e15) {
                        e = e15;
                        r12 = fileInputStream;
                        fileOutputStream = fileOutputStream;
                        e.printStackTrace();
                        if (r12 != 0) {
                            try {
                                r12.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (fileOutputStream != 0) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        if (fileInputStream != null) {
                        }
                        if (fileOutputStream == 0) {
                        }
                    }
                } catch (FileNotFoundException e17) {
                    e = e17;
                    fileOutputStream = 0;
                } catch (IOException e18) {
                    e = e18;
                    fileOutputStream = 0;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = 0;
                }
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = r12;
                Throwable th32 = th;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e19) {
                        e19.printStackTrace();
                    }
                }
                if (fileOutputStream == 0) {
                    throw th32;
                }
                try {
                    fileOutputStream.close();
                    throw th32;
                } catch (IOException e21) {
                    e21.printStackTrace();
                    throw th32;
                }
            }
        } catch (FileNotFoundException e22) {
            e = e22;
            fileOutputStream = 0;
        } catch (IOException e23) {
            e = e23;
            fileOutputStream = 0;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = 0;
            fileInputStream = r12;
            Throwable th322 = th;
            if (fileInputStream != null) {
            }
            if (fileOutputStream == 0) {
            }
        }
        try {
            fileOutputStream.close();
        } catch (IOException e24) {
            e24.printStackTrace();
        }
    }

    public static void makePCMFileToWAVFile() throws Throwable {
        String strPcmToWavFile;
        String str = Environment.getExternalStorageDirectory().toString() + parentDirName + "/merge.pcm";
        try {
            strPcmToWavFile = pcmToWavFile(str);
        } catch (IOException e11) {
            e11.printStackTrace();
            strPcmToWavFile = null;
        }
        if (strPcmToWavFile == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        AAILogger.m122613i("PcmToWav", "makePCMFileToWAVFile  success!" + new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0081 A[EXC_TOP_SPLITTER, PHI: r1 r2 r6
  0x0081: PHI (r1v8 java.lang.String) = (r1v5 java.lang.String), (r1v6 java.lang.String), (r1v16 java.lang.String), (r1v16 java.lang.String) binds: [B:58:0x00b1, B:69:0x00c9, B:31:0x007e, B:28:0x0079] A[DONT_GENERATE, DONT_INLINE]
  0x0081: PHI (r2v12 ??) = (r2v9 ??), (r2v10 ??), (r2v23 ?? I:??[int, float, short, byte, char]), (r2v15 ??) binds: [B:58:0x00b1, B:69:0x00c9, B:31:0x007e, B:28:0x0079] A[DONT_GENERATE, DONT_INLINE]
  0x0081: PHI (r6v9 java.io.DataOutputStream) = 
  (r6v6 java.io.DataOutputStream)
  (r6v7 java.io.DataOutputStream)
  (r6v16 java.io.DataOutputStream)
  (r6v16 java.io.DataOutputStream)
 binds: [B:58:0x00b1, B:69:0x00c9, B:31:0x007e, B:28:0x0079] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String pcmToWavFile(String str) throws Throwable {
        DataOutputStream dataOutputStream;
        String path;
        BufferedInputStream bufferedInputStream;
        String str2 = Environment.getExternalStorageDirectory().toString() + parentDirName + "/mergeTemp.pcm";
        ?? r22 = 0;
        DataOutputStream dataOutputStream2 = null;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        try {
            try {
                byte[] bArr = new byte[4096];
                bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                try {
                    try {
                        File file = new File(str2);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        path = file.getPath();
                        try {
                            dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                            while (true) {
                                try {
                                    r22 = -1;
                                    r22 = -1;
                                    if (bufferedInputStream.read(bArr) != -1) {
                                        for (short s11 : CharUtils.byteArray2ShortArray(bArr, 4096)) {
                                            dataOutputStream.writeShort(s11);
                                        }
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                } catch (FileNotFoundException e12) {
                                    e = e12;
                                    r22 = bufferedInputStream;
                                    AAILogger.m122612e("PcmToWav", e.getMessage());
                                    if (r22 != 0) {
                                    }
                                    if (dataOutputStream != null) {
                                    }
                                    return path;
                                } catch (IOException e13) {
                                    e = e13;
                                    r22 = bufferedInputStream;
                                    AAILogger.m122612e("PcmToWav", e.getMessage());
                                    if (r22 != 0) {
                                    }
                                    if (dataOutputStream != null) {
                                    }
                                    return path;
                                } catch (Throwable th2) {
                                    th = th2;
                                    dataOutputStream2 = dataOutputStream;
                                    if (bufferedInputStream != null) {
                                    }
                                    if (dataOutputStream2 != null) {
                                    }
                                }
                            }
                            bufferedInputStream.close();
                        } catch (FileNotFoundException e14) {
                            e = e14;
                            dataOutputStream = null;
                            r22 = bufferedInputStream;
                            AAILogger.m122612e("PcmToWav", e.getMessage());
                            if (r22 != 0) {
                                try {
                                    r22.close();
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                }
                            }
                            if (dataOutputStream != null) {
                                dataOutputStream.close();
                            }
                            return path;
                        } catch (IOException e16) {
                            e = e16;
                            dataOutputStream = null;
                            r22 = bufferedInputStream;
                            AAILogger.m122612e("PcmToWav", e.getMessage());
                            if (r22 != 0) {
                                try {
                                    r22.close();
                                } catch (IOException e17) {
                                    e17.printStackTrace();
                                }
                            }
                            if (dataOutputStream != null) {
                            }
                            return path;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e18) {
                                e18.printStackTrace();
                            }
                        }
                        if (dataOutputStream2 != null) {
                            throw th;
                        }
                        try {
                            dataOutputStream2.close();
                            throw th;
                        } catch (IOException e19) {
                            e19.printStackTrace();
                            AAILogger.m122612e(TAG, e19.toString());
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e21) {
                    e = e21;
                    path = null;
                } catch (IOException e22) {
                    e = e22;
                    path = null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = r22;
                dataOutputStream2 = dataOutputStream;
                if (bufferedInputStream != null) {
                }
                if (dataOutputStream2 != null) {
                }
            }
        } catch (FileNotFoundException e23) {
            e = e23;
            path = null;
            dataOutputStream = null;
        } catch (IOException e24) {
            e = e24;
            path = null;
            dataOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            dataOutputStream = null;
            bufferedInputStream = r22;
            dataOutputStream2 = dataOutputStream;
            if (bufferedInputStream != null) {
            }
            if (dataOutputStream2 != null) {
            }
        }
        try {
            dataOutputStream.close();
        } catch (IOException e25) {
            e25.printStackTrace();
            AAILogger.m122612e(TAG, e25.toString());
        }
        return path;
    }

    public static void savePcmData(DataOutputStream dataOutputStream, short[] sArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            try {
                dataOutputStream.writeShort(sArr[i12]);
            } catch (Throwable th2) {
                AAILogger.m122612e("WavCache", "录音失败----" + th2.getMessage());
                return;
            }
        }
    }

    private static void WriteWaveFileHeader(FileOutputStream fileOutputStream, long j11, long j12, long j13, int i11, long j14) throws IOException {
        fileOutputStream.write(new byte[]{82, 73, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, (byte) (j12 & 255), (byte) ((j12 >> 8) & 255), (byte) ((j12 >> 16) & 255), (byte) ((j12 >> 24) & 255), 87, 65, 86, 69, 102, InterfaceC3877j.a.f7858t0, 116, ISO7816.INS_VERIFY_20, 16, 0, 0, 0, 1, 0, (byte) i11, 0, (byte) (j13 & 255), (byte) ((j13 >> 8) & 255), (byte) ((j13 >> 16) & 255), (byte) ((j13 >> 24) & 255), (byte) (j14 & 255), (byte) ((j14 >> 8) & 255), (byte) ((j14 >> 16) & 255), (byte) ((j14 >> 24) & 255), 4, 0, 16, 0, 100, ASN1.TAG_ApplTemplate, 116, ASN1.TAG_ApplTemplate, (byte) (j11 & 255), (byte) ((j11 >> 8) & 255), (byte) ((j11 >> 16) & 255), (byte) ((j11 >> 24) & 255)}, 0, 44);
    }

    public static void cache(short[] sArr, int i11, int i12) {
        new Thread(new RunnableC30287a(sArr, i11, i12)).start();
    }

    public static void closeDataOutputStream(DataOutputStream dataOutputStream) {
        if (dataOutputStream != null) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                AAILogger.m122612e("WavCache", "throwable----" + th2.getMessage());
            }
        }
    }

    public static DataOutputStream creatPmcFile() throws IOException {
        File file = new File(Environment.getExternalStorageDirectory().toString() + parentDirName);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "merge.pcm");
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        try {
            return new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
        } catch (FileNotFoundException e12) {
            AAILogger.m122612e(TAG, e12.toString());
            e12.printStackTrace();
            return null;
        }
    }

    public static DataOutputStream creatPmcFileByPath(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            AAILogger.m122613i("", file.mkdirs() ? "创建文件夹成功" : "创建文件夹失败");
        }
        File file2 = new File(file, str2);
        if (!file2.exists()) {
            try {
                AAILogger.m122613i("", file2.createNewFile() ? "创建文件成功" : "创建文件失败");
            } catch (IOException e11) {
                e11.printStackTrace();
                AAILogger.m122612e(TAG, e11.toString());
            }
        }
        AAILogger.m122613i("WavCache", "生成文件");
        try {
            return new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2)));
        } catch (FileNotFoundException e12) {
            AAILogger.m122612e(TAG, e12.toString());
            e12.printStackTrace();
            return null;
        }
    }

    public static void deleteAllFiles() {
        File[] fileArrListFiles;
        File file = new File(Environment.getExternalStorageDirectory().toString() + parentDirName);
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            file2.getName();
            file2.delete();
        }
    }

    public static void deletePcm() {
        File[] fileArrListFiles;
        File file = new File(Environment.getExternalStorageDirectory().toString() + parentDirName);
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (name.toLowerCase().endsWith(".pcm") && !name.toLowerCase().equals("merge.pcm")) {
                file2.delete();
            }
        }
    }

    public static List<String> getPcmFiles() {
        File[] fileArrListFiles;
        ArrayList arrayList = new ArrayList();
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + parentDirName);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                arrayList.add(file2.getPath());
            }
        }
        return arrayList;
    }

    public static String getWavCacheFiles(String str) {
        File[] fileArrListFiles;
        try {
            File file = new File(Environment.getExternalStorageDirectory().toString() + parentDirName);
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                return null;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.getName().toLowerCase().endsWith(str)) {
                    return file2.getPath();
                }
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static void makePCMFileToWAVFile(String str, String str2) throws Throwable {
        String strPcmToWavFile;
        String str3 = str + "/" + str2;
        try {
            strPcmToWavFile = pcmToWavFile(str, str2);
        } catch (IOException e11) {
            e11.printStackTrace();
            strPcmToWavFile = null;
        }
        if (strPcmToWavFile == null) {
            return;
        }
        String str4 = str + "/" + str2.substring(0, str2.indexOf(C3734b.f7400h)) + ".wav";
        ArrayList arrayList = new ArrayList();
        arrayList.add(strPcmToWavFile);
        PcmToWav.mergePCMFilesToWAVFile(arrayList, str4);
        File file = new File(str3);
        if (file.exists()) {
            file.delete();
        }
        AAILogger.m122613i("PcmToWav", "makePCMFileToWAVFile  success!" + new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void mergeFiles() throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        File file = new File(Environment.getExternalStorageDirectory().toString() + parentDirName);
        if (file.exists() && file.isDirectory()) {
            FileOutputStream fileOutputStream2 = null;
            fileInputStream = null;
            fileInputStream = null;
            FileInputStream fileInputStream2 = null;
            fileOutputStream2 = null;
            try {
                try {
                    File file2 = new File(file, "merge.pcm");
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file2.createNewFile();
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        AAILogger.m122613i(TAG, "file number = " + file.list().length);
                        for (String str : file.list()) {
                            if (!str.equals("merge.pcm")) {
                                File file3 = new File(file, str);
                                fileInputStream = new FileInputStream(file3);
                                try {
                                    try {
                                        int length = (int) file3.length();
                                        byte[] bArr = new byte[length];
                                        try {
                                            fileInputStream.read(bArr, 0, length);
                                        } catch (IOException e11) {
                                            e11.printStackTrace();
                                        }
                                        fileOutputStream.write(bArr, 0, length);
                                        fileInputStream.close();
                                        fileInputStream2 = fileInputStream;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e12) {
                                                e12.printStackTrace();
                                            }
                                        }
                                        if (fileInputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            fileInputStream.close();
                                            throw th;
                                        } catch (IOException e13) {
                                            e13.printStackTrace();
                                            throw th;
                                        }
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                    fileOutputStream2 = fileOutputStream;
                                    try {
                                        e.printStackTrace();
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (IOException e15) {
                                                e15.printStackTrace();
                                            }
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileOutputStream = fileOutputStream2;
                                        if (fileOutputStream != null) {
                                        }
                                        if (fileInputStream == null) {
                                        }
                                    }
                                }
                            }
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                        }
                    } catch (IOException e17) {
                        e = e17;
                        fileInputStream = fileInputStream2;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream = fileInputStream2;
                    }
                } catch (IOException e18) {
                    e18.printStackTrace();
                    return;
                }
            } catch (IOException e19) {
                e = e19;
                fileInputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                if (fileInputStream == null) {
                }
            }
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
        }
    }

    public static void mergePCMFilesToWAVFile(List<String> list) {
        new Thread(new RunnableC30288b(list)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x008c A[EXC_TOP_SPLITTER, PHI: r1 r2 r9
  0x008c: PHI (r1v11 ??) = (r1v8 ??), (r1v9 ??), (r1v17 ??), (r1v17 ??) binds: [B:58:0x00bc, B:69:0x00d4, B:31:0x0089, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x008c: PHI (r2v9 ??) = (r2v6 ??), (r2v7 ??), (r2v20 ?? I:??[int, float, short, byte, char]), (r2v12 ??) binds: [B:58:0x00bc, B:69:0x00d4, B:31:0x0089, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x008c: PHI (r9v8 java.lang.String) = (r9v5 java.lang.String), (r9v6 java.lang.String), (r9v16 java.lang.String), (r9v16 java.lang.String) binds: [B:58:0x00bc, B:69:0x00d4, B:31:0x0089, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String pcmToWavFile(String str, String str2) throws Throwable {
        String path;
        BufferedInputStream bufferedInputStream;
        ?? dataOutputStream = str + "/temp" + str2;
        ?? r22 = 0;
        OutputStream outputStream = null;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        try {
            try {
                byte[] bArr = new byte[4096];
                bufferedInputStream = new BufferedInputStream(new FileInputStream(str + "/" + str2));
                try {
                    try {
                        File file = new File((String) dataOutputStream);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        path = file.getPath();
                        try {
                            dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
                            while (true) {
                                try {
                                    r22 = -1;
                                    r22 = -1;
                                    if (bufferedInputStream.read(bArr) != -1) {
                                        for (short s11 : CharUtils.byteArray2ShortArray(bArr, 4096)) {
                                            dataOutputStream.writeShort(s11);
                                        }
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                } catch (FileNotFoundException e12) {
                                    e = e12;
                                    r22 = bufferedInputStream;
                                    dataOutputStream = dataOutputStream;
                                    AAILogger.m122612e("PcmToWav", e.getMessage());
                                    if (r22 != 0) {
                                    }
                                    if (dataOutputStream != 0) {
                                    }
                                    return path;
                                } catch (IOException e13) {
                                    e = e13;
                                    r22 = bufferedInputStream;
                                    dataOutputStream = dataOutputStream;
                                    AAILogger.m122612e("PcmToWav", e.getMessage());
                                    if (r22 != 0) {
                                    }
                                    if (dataOutputStream != 0) {
                                    }
                                    return path;
                                } catch (Throwable th2) {
                                    th = th2;
                                    outputStream = dataOutputStream;
                                    if (bufferedInputStream != null) {
                                    }
                                    if (outputStream != null) {
                                    }
                                }
                            }
                            bufferedInputStream.close();
                        } catch (FileNotFoundException e14) {
                            e = e14;
                            dataOutputStream = 0;
                            r22 = bufferedInputStream;
                            dataOutputStream = dataOutputStream;
                            AAILogger.m122612e("PcmToWav", e.getMessage());
                            if (r22 != 0) {
                                try {
                                    r22.close();
                                } catch (IOException e15) {
                                    e15.printStackTrace();
                                }
                            }
                            if (dataOutputStream != 0) {
                                dataOutputStream.close();
                            }
                            return path;
                        } catch (IOException e16) {
                            e = e16;
                            dataOutputStream = 0;
                            r22 = bufferedInputStream;
                            dataOutputStream = dataOutputStream;
                            AAILogger.m122612e("PcmToWav", e.getMessage());
                            if (r22 != 0) {
                                try {
                                    r22.close();
                                } catch (IOException e17) {
                                    e17.printStackTrace();
                                }
                            }
                            if (dataOutputStream != 0) {
                            }
                            return path;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e18) {
                                e18.printStackTrace();
                            }
                        }
                        if (outputStream != null) {
                            throw th;
                        }
                        try {
                            outputStream.close();
                            throw th;
                        } catch (IOException e19) {
                            e19.printStackTrace();
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e21) {
                    e = e21;
                    path = null;
                } catch (IOException e22) {
                    e = e22;
                    path = null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = r22;
                outputStream = dataOutputStream;
                if (bufferedInputStream != null) {
                }
                if (outputStream != null) {
                }
            }
        } catch (FileNotFoundException e23) {
            e = e23;
            path = null;
            dataOutputStream = 0;
        } catch (IOException e24) {
            e = e24;
            path = null;
            dataOutputStream = 0;
        } catch (Throwable th5) {
            th = th5;
            dataOutputStream = 0;
            bufferedInputStream = r22;
            outputStream = dataOutputStream;
            if (bufferedInputStream != null) {
            }
            if (outputStream != null) {
            }
        }
        try {
            dataOutputStream.close();
        } catch (IOException e25) {
            e25.printStackTrace();
        }
        return path;
    }
}
