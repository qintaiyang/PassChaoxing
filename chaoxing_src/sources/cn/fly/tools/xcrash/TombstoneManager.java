package cn.fly.tools.xcrash;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Comparator;
import xcrash.C41377k;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TombstoneManager {
    public static boolean deleteTombstone(File file) {
        return FileManager.getInstance().recycleLogFile(file);
    }

    public static boolean clearAllTombstones() {
        return clearTombstones(new String[]{C41377k.f150495l, C41377k.f150496m, C41377k.f150497n});
    }

    public static boolean clearAnrTombstones() {
        return clearTombstones(new String[]{C41377k.f150497n});
    }

    public static boolean clearJavaTombstones() {
        return clearTombstones(new String[]{C41377k.f150495l});
    }

    public static boolean clearNativeTombstones() {
        return clearTombstones(new String[]{C41377k.f150496m});
    }

    public static boolean deleteTombstone(String str) {
        return FileManager.getInstance().recycleLogFile(new File(str));
    }

    public static File[] getAllTombstones() {
        return getTombstones(new String[]{C41377k.f150495l, C41377k.f150496m, C41377k.f150497n});
    }

    public static File[] getAnrTombstones() {
        return getTombstones(new String[]{C41377k.f150497n});
    }

    public static File[] getJavaTombstones() {
        return getTombstones(new String[]{C41377k.f150495l});
    }

    public static File[] getNativeTombstones() {
        return getTombstones(new String[]{C41377k.f150496m});
    }

    private TombstoneManager() {
    }

    public static boolean appendSection(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str3 != null) {
            return FileManager.getInstance().appendText(str, "\n\n" + str2 + ":\n" + str3 + "\n\n");
        }
        return false;
    }

    private static boolean clearTombstones(final String[] strArr) {
        File[] fileArrListFiles;
        String logDir = XCrash.getLogDir();
        if (logDir == null) {
            return false;
        }
        File file = new File(logDir);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.TombstoneManager.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                if (!str.startsWith("tombstone_")) {
                    return false;
                }
                for (String str2 : strArr) {
                    if (str.endsWith(str2)) {
                        return true;
                    }
                }
                return false;
            }
        })) == null) {
            return false;
        }
        boolean z11 = true;
        for (File file2 : fileArrListFiles) {
            if (!FileManager.getInstance().recycleLogFile(file2)) {
                z11 = false;
            }
        }
        return z11;
    }

    private static File[] getTombstones(final String[] strArr) {
        String logDir = XCrash.getLogDir();
        if (logDir == null) {
            return new File[0];
        }
        File file = new File(logDir);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: cn.fly.tools.xcrash.TombstoneManager.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    if (!str.startsWith("tombstone_")) {
                        return false;
                    }
                    for (String str2 : strArr) {
                        if (str.endsWith(str2)) {
                            return true;
                        }
                    }
                    return false;
                }
            });
            if (fileArrListFiles == null) {
                return new File[0];
            }
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: cn.fly.tools.xcrash.TombstoneManager.2
                @Override // java.util.Comparator
                public int compare(File file2, File file3) {
                    return file2.getName().compareTo(file3.getName());
                }
            });
            return fileArrListFiles;
        }
        return new File[0];
    }

    public static boolean isAnr(File file) {
        return file.getName().endsWith(C41377k.f150497n);
    }

    public static boolean isJavaCrash(File file) {
        return file.getName().endsWith(C41377k.f150495l);
    }

    public static boolean isNativeCrash(File file) {
        return file.getName().endsWith(C41377k.f150496m);
    }
}
