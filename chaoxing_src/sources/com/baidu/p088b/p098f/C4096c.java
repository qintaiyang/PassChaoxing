package com.baidu.p088b.p098f;

import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: com.baidu.b.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4096c {
    /* JADX WARN: Removed duplicated region for block: B:43:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m9299a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i9 = fileReader.read(cArr);
                        if (i9 <= 0) {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e10) {
                                m9301a(e10);
                                return string;
                            }
                        }
                        charArrayWriter.write(cArr, 0, i9);
                    }
                } catch (Exception e11) {
                    e = e11;
                    m9301a(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e12) {
                            m9301a(e12);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                    } catch (Exception e13) {
                        m9301a(e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileReader2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static void m9300a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                m9301a(e10);
            }
        }
    }

    /* renamed from: a */
    public static void m9301a(Throwable th) {
    }
}
