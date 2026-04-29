package com.chaoxing.reader.util;

import com.chaoxing.mobile.C19747o;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.util.pdzParser;
import java.io.File;
import java.io.FilenameFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23895t {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.util.t$a */
    public class a implements FilenameFilter {
        public a() {
        }

        /* renamed from: a */
        public boolean m97241a(String filename) {
            if (filename.toLowerCase().endsWith(BookFormat.FORMAT_PDG)) {
                return true;
            }
            return false;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String filename) {
            return m97241a(filename);
        }
    }

    /* renamed from: b */
    public static String m97237b(int pageType, int pageNo, int extType) {
        String str = extType == 0 ? BookFormat.FORMAT_PDG : extType == 1 ? ".png" : extType == 2 ? C19747o.f72588d : extType == 3 ? ".bmp" : "";
        switch (pageType) {
            case 1:
                return String.format("cov%03d%s", Integer.valueOf(pageNo), str);
            case 2:
                return String.format("bok%03d%s", Integer.valueOf(pageNo), str);
            case 3:
                return String.format("leg%03d%s", Integer.valueOf(pageNo), str);
            case 4:
                return String.format("fow%03d%s", Integer.valueOf(pageNo), str);
            case 5:
                return String.format("!%05d%s", Integer.valueOf(pageNo), str);
            case 6:
                return String.format("%06d%s", Integer.valueOf(pageNo), str);
            case 7:
            default:
                return String.format("%06d%s", Integer.valueOf(pageNo), str);
            case 8:
                return String.format("att%03d%s", Integer.valueOf(pageNo), str);
            case 9:
                return String.format("bac%03d%s", Integer.valueOf(pageNo), str);
        }
    }

    /* renamed from: a */
    public static int m97236a(String fileName) {
        return fileName.indexOf("_") > 0 ? 51 : 50;
    }

    /* renamed from: c */
    public static int m97238c(String fileName) {
        if (fileName.startsWith("cov") || fileName.startsWith("bok") || fileName.startsWith("leg") || fileName.startsWith("fow") || fileName.startsWith("att") || fileName.startsWith("bac")) {
            String strSubstring = fileName.substring(3, 6);
            if (strSubstring != null) {
                return Integer.parseInt(strSubstring);
            }
        } else if (fileName.startsWith("!")) {
            String strSubstring2 = fileName.substring(1, 6);
            if (strSubstring2 != null) {
                return Integer.parseInt(strSubstring2);
            }
        } else {
            String strSubstring3 = fileName.substring(0, 6);
            if (strSubstring3 != null) {
                return Integer.parseInt(strSubstring3);
            }
        }
        return 0;
    }

    /* renamed from: d */
    public static int m97239d(String fileName) {
        if (fileName.startsWith("cov")) {
            return 1;
        }
        if (fileName.startsWith("bok")) {
            return 2;
        }
        if (fileName.startsWith("leg")) {
            return 3;
        }
        if (fileName.startsWith("fow")) {
            return 4;
        }
        if (fileName.startsWith("!")) {
            return 5;
        }
        if (fileName.startsWith("att")) {
            return 8;
        }
        return fileName.startsWith("bac") ? 9 : 6;
    }

    /* renamed from: e */
    public final void m97240e(String pdgPath) {
        File[] fileArrListFiles = new File(pdgPath).listFiles(new a());
        int[] iArr = new int[10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= fileArrListFiles.length) {
                break;
            }
            String name = fileArrListFiles[i11].getName();
            int iM97236a = m97236a(name);
            if (iM97236a == 51) {
                i12 = iM97236a;
                break;
            }
            int iM97239d = m97239d(name);
            m97238c(name);
            if (iM97239d > 0 && iM97239d <= 9) {
                iArr[iM97239d] = iArr[iM97239d] + 1;
            }
            i11++;
            i12 = iM97236a;
        }
        if (i12 == 51) {
            new pdzParser().getPdgPageInfo(new File(pdgPath, "InfoRule.dat").getAbsolutePath());
        }
    }
}
