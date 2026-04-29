package com.fanzhou.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26120z {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r5 <= 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        r0 = (r5 - 6) / 650;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072 A[Catch: IOException -> 0x0062, PHI: r0 r3
  0x0072: PHI (r0v5 long) = (r0v4 long), (r0v6 long) binds: [B:38:0x0070, B:42:0x0079] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r3v6 java.io.RandomAccessFile) = (r3v20 java.io.RandomAccessFile), (r3v21 java.io.RandomAccessFile) binds: [B:38:0x0070, B:42:0x0079] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0062, blocks: (B:27:0x005e, B:39:0x0072), top: B:58:0x0014 }] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0063 -> B:54:0x007c). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m106960a(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        long j11 = -1;
        if (file == null || !file.isFile()) {
            return -1L;
        }
        int[] iArr = {12, 13, 15, 17, 19, 20, 26, 31, 5, 0, 0, 0, 0, 0, 0, 0};
        ?? r32 = 0;
        RandomAccessFile randomAccessFile3 = null;
        RandomAccessFile randomAccessFile4 = null;
        r32 = 0;
        try {
            try {
                try {
                    randomAccessFile2 = new RandomAccessFile(file, "rw");
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e11) {
                e = e11;
            } catch (IOException e12) {
                e = e12;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
            r32 = r32;
        }
        try {
            long length = file.length();
            byte[] bArr = new byte[1];
            int i11 = 6;
            int i12 = 0;
            while (true) {
                long j12 = i11;
                if (j12 > length) {
                    break;
                }
                randomAccessFile2.seek(j12);
                if (randomAccessFile2.read(bArr, 0, 1) != 1) {
                    break;
                }
                i11 += iArr[(bArr[0] >> 3) & 15] + 1;
                i12++;
            }
            j11 += i12 * 20;
            randomAccessFile2.close();
            r32 = bArr;
        } catch (FileNotFoundException e14) {
            e = e14;
            randomAccessFile3 = randomAccessFile2;
            e.printStackTrace();
            r32 = randomAccessFile3;
            randomAccessFile = randomAccessFile3;
            if (randomAccessFile3 != null) {
                randomAccessFile.close();
                r32 = randomAccessFile;
            }
            return j11;
        } catch (IOException e15) {
            e = e15;
            randomAccessFile4 = randomAccessFile2;
            e.printStackTrace();
            r32 = randomAccessFile4;
            randomAccessFile = randomAccessFile4;
            if (randomAccessFile4 != null) {
            }
            return j11;
        } catch (Throwable th3) {
            th = th3;
            r32 = randomAccessFile2;
            if (r32 != 0) {
                try {
                    r32.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            throw th;
        }
        return j11;
    }
}
