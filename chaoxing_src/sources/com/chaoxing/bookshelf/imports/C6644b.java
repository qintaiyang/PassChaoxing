package com.chaoxing.bookshelf.imports;

import com.chaoxing.router.reader.bean.BookFormat;
import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6644b implements FileFilter {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.b$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File pathname) {
            if (pathname.isFile() && pathname.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_PDG)) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public static int m24092a(File dir) {
        File[] fileArrListFiles = dir.listFiles(new a());
        if (fileArrListFiles == null) {
            return 0;
        }
        return fileArrListFiles.length;
    }

    /* renamed from: b */
    public static boolean m24093b(File file) {
        if (m24092a(file) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m24094c(File file) {
        return file.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_EPUB);
    }

    /* renamed from: d */
    public static boolean m24095d(File file) {
        return file.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_PDF);
    }

    /* renamed from: e */
    public static boolean m24096e(File file) {
        return file.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_PDZ);
    }

    /* renamed from: f */
    public static boolean m24097f(File file) {
        return file.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_PDZX);
    }

    /* renamed from: g */
    public static boolean m24098g(File file) {
        return file.getAbsolutePath().toLowerCase().endsWith(BookFormat.FORMAT_TXT);
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file.isFile()) {
            if (m24096e(file) || m24094c(file) || m24095d(file)) {
                return true;
            }
            if (m24098g(file)) {
                if (file.length() > 51200) {
                    return true;
                }
                return false;
            }
            if (m24097f(file)) {
                return true;
            }
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        return false;
    }
}
