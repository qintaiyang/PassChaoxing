package com.meizu.p337d;

import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C28909e {

    /* renamed from: a */
    private final SimpleDateFormat f108780a = new SimpleDateFormat(C37317b.f137893b);

    /* renamed from: b */
    private final C28908d f108781b = new C28908d("lo");

    /* renamed from: c */
    private BufferedWriter f108782c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.d.e$a */
    public class a implements FileFilter {
        public a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().endsWith(".log.txt");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.d.e$b */
    public class b implements Comparator<File> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            long jLastModified = file.lastModified() - file2.lastModified();
            if (jLastModified > 0) {
                return -1;
            }
            if (jLastModified == 0) {
                return 0;
            }
            return 1;
        }
    }

    /* renamed from: a */
    public void m115557a() throws IOException {
        BufferedWriter bufferedWriter = this.f108782c;
        if (bufferedWriter != null) {
            bufferedWriter.flush();
            this.f108782c.close();
            this.f108782c = null;
        }
    }

    /* renamed from: a */
    public void m115558a(File file) {
        File[] fileArrListFiles = file.listFiles(new a());
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length > 7) {
                Arrays.sort(fileArrListFiles, new b());
                for (int i11 = 7; i11 < fileArrListFiles.length; i11++) {
                    fileArrListFiles[i11].delete();
                }
            }
        }
    }

    /* renamed from: a */
    public void m115559a(String str) throws IOException {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("create " + str + " dir failed!!!");
        }
        String str2 = this.f108780a.format(new Date());
        File file2 = new File(str, str2 + ".log.txt");
        if (!file2.exists()) {
            if (file2.createNewFile()) {
                m115558a(file);
            } else {
                Log.e("EncryptionWriter", "create new file " + str2 + " failed !!!");
            }
        }
        this.f108782c = new BufferedWriter(new FileWriter(file2, true));
    }

    /* renamed from: a */
    public void m115560a(String str, String str2, String str3) throws IOException {
        if (this.f108782c != null) {
            this.f108782c.write(this.f108781b.m115556a((str + str2 + " " + str3).getBytes()));
            this.f108782c.write("\r\n");
        }
    }
}
