package gr;

import com.chaoxing.mobile.C19747o;
import com.chaoxing.router.reader.bean.BookFormat;
import java.io.File;
import java.io.FilenameFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33386f {
    /* renamed from: d */
    public static String m135290d(int pageType, int pageNo, int extType) {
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

    /* renamed from: b */
    public static int m135288b(String fileName) {
        return fileName.indexOf("_") > 0 ? 51 : 50;
    }

    /* renamed from: c */
    public static int m135289c(String bookPath) {
        File[] fileArrListFiles = new File(bookPath).listFiles(new FilenameFilter() { // from class: gr.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.toLowerCase().endsWith(BookFormat.FORMAT_PDG);
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return -1;
        }
        return m135288b(fileArrListFiles[0].getName());
    }

    /* renamed from: e */
    public static int m135291e(String fileName) {
        return (fileName.startsWith("cov") || fileName.startsWith("bok") || fileName.startsWith("leg") || fileName.startsWith("fow") || fileName.startsWith("att") || fileName.startsWith("bac")) ? Integer.parseInt(fileName.substring(3, 6)) : fileName.startsWith("!") ? Integer.parseInt(fileName.substring(1, 6)) : Integer.parseInt(fileName.substring(0, 6));
    }

    /* renamed from: f */
    public static int m135292f(String fileName) {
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
}
