package com.efs.sdk.base.core.util;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p280a.C25488a;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FileUtil {

    /* renamed from: a */
    private static final Random f97261a = new Random();

    public static String read(File file) {
        return read(file, 1024);
    }

    public static boolean write(String str, byte[] bArr) {
        return write(new File(str), bArr);
    }

    public static void copy(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[524288];
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i11 = fileInputStream2.read(bArr);
                        if (i11 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i11);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileInputStream = fileInputStream2;
                        try {
                            Log.m104356e("efs.util.file", "error when copy", e);
                            safeClose(fileInputStream);
                            safeClose(fileOutputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            safeClose(fileInputStream);
                            safeClose(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream2;
                        safeClose(fileInputStream);
                        safeClose(fileOutputStream);
                        throw th;
                    }
                }
                safeClose(fileInputStream2);
            } catch (Exception e12) {
                e = e12;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (Exception e13) {
            e = e13;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
        safeClose(fileOutputStream);
    }

    public static LogDto createCodeLogDtoByName(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 11) {
            Log.m104367w("efs.util.file", "[code log]File name error, name is ".concat(str));
            return null;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        byte bByteValue = Byte.valueOf(strArrSplit[2]).byteValue();
        byte bByteValue2 = Byte.valueOf(strArrSplit[3]).byteValue();
        String str4 = strArrSplit[7];
        String str5 = strArrSplit[8];
        long jLongValue = Long.valueOf(strArrSplit[9]).longValue();
        long jLongValue2 = Long.valueOf(strArrSplit[10]).longValue();
        LogDto logDto = new LogDto(str2, bByteValue2);
        logDto.setCp(str3);
        logDto.setDe(bByteValue);
        logDto.setUid(str4);
        logDto.setDid(str5);
        logDto.setBeginTime(jLongValue);
        logDto.setEndTime(jLongValue2);
        return logDto;
    }

    public static LogDto createLogDtoByName(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 7) {
            Log.m104367w("efs.util.file", "File name error, name is ".concat(str));
            return null;
        }
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        byte bByteValue = Byte.valueOf(strArrSplit[2]).byteValue();
        LogDto logDto = new LogDto(str2, Byte.valueOf(strArrSplit[3]).byteValue());
        logDto.setCp(str3);
        logDto.setDe(bByteValue);
        return logDto;
    }

    public static void delete(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                delete(file2);
            }
        }
        file.delete();
    }

    public static String getCodelogFileName(LogDto logDto) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(logDto.getLogType());
        sb2.append("_");
        sb2.append(logDto.getCp());
        sb2.append("_");
        sb2.append(logDto.getDe());
        sb2.append("_");
        sb2.append((int) logDto.getLogProtocol());
        sb2.append("_");
        sb2.append(ProcessUtil.myPid());
        sb2.append("_");
        sb2.append(f97261a.nextInt(10000));
        sb2.append("_");
        C25488a.m104239a();
        sb2.append(C25488a.m104242b());
        sb2.append("_");
        sb2.append(logDto.getUid());
        sb2.append("_");
        sb2.append(logDto.getDid());
        sb2.append("_");
        sb2.append(logDto.getBeginTime());
        sb2.append("_");
        sb2.append(logDto.getEndTime());
        return sb2.toString();
    }

    public static String getFileName(LogDto logDto) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(logDto.getLogType());
        sb2.append("_");
        sb2.append(logDto.getCp());
        sb2.append("_");
        sb2.append(logDto.getDe());
        sb2.append("_");
        sb2.append((int) logDto.getLogProtocol());
        sb2.append("_");
        sb2.append(ProcessUtil.myPid());
        sb2.append("_");
        sb2.append(f97261a.nextInt(10000));
        sb2.append("_");
        C25488a.m104239a();
        sb2.append(C25488a.m104242b());
        return sb2.toString();
    }

    public static String read(File file, int i11) {
        FileInputStream fileInputStream;
        if (!file.exists()) {
            return "";
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[i11];
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i12 = fileInputStream.read(bArr);
                if (i12 <= 0) {
                    String string = sb2.toString();
                    safeClose(fileInputStream);
                    return string;
                }
                sb2.append(new String(bArr, 0, i12));
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            try {
                Log.m104356e("efs.util.file", "read file error", th);
                return "";
            } finally {
                safeClose(fileInputStream2);
            }
        }
    }

    public static void safeClose(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                Log.m104356e("efs.util.file", "safe close error", th2);
            }
        }
    }

    public static long getFolderSize(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            long folderSize = 0;
            if (fileArrListFiles == null) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                folderSize += getFolderSize(file2);
            }
            return folderSize;
        }
        return file.length();
    }

    public static List<File> listFiles(File file) {
        if (file.isFile()) {
            return Collections.EMPTY_LIST;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList.add(file2);
                    Log.m104359i("efs.util.file", "file is " + file2.getName());
                } else {
                    arrayList.addAll(listFiles(file2));
                }
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    public static void move(File file, File file2) throws Throwable {
        copy(file, file2);
        delete(file);
    }

    public static boolean write(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                safeClose(fileOutputStream2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    Log.m104356e("efs.util.file", "write file error, filename is " + file.getName(), th);
                    safeClose(fileOutputStream);
                    return false;
                } catch (Throwable th3) {
                    safeClose(fileOutputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static boolean write(File file, String str) {
        return write(file, str.getBytes());
    }

    public static byte[] read(String str) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[0];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            safeClose(fileInputStream);
            return bArr;
        } catch (Exception e12) {
            e = e12;
            fileInputStream2 = fileInputStream;
            Log.m104356e("efs.util.file", "read data error", e);
            safeClose(fileInputStream2);
            return bArr;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            safeClose(fileInputStream2);
            throw th;
        }
    }
}
