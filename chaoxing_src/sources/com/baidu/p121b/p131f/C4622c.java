package com.baidu.p121b.p131f;

import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: com.baidu.b.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4622c {
    /* JADX WARN: Removed duplicated region for block: B:43:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m12580a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i11 = fileReader.read(cArr);
                        if (i11 <= 0) {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e11) {
                                m12582a(e11);
                                return string;
                            }
                        }
                        charArrayWriter.write(cArr, 0, i11);
                    }
                } catch (Exception e12) {
                    e = e12;
                    m12582a(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            m12582a(e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                    } catch (Exception e14) {
                        m12582a(e14);
                    }
                }
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileReader2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static void m12581a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                m12582a(e11);
            }
        }
    }

    /* renamed from: a */
    public static void m12582a(Throwable th2) {
    }
}
