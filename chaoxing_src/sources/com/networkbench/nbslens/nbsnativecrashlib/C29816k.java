package com.networkbench.nbslens.nbsnativecrashlib;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.nbslens.nbsnativecrashlib.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29816k {
    /* renamed from: a */
    public static boolean m120600a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str3 == null) {
            return false;
        }
        return C29810e.m120563a().m120577a(str, "\n\n" + str2 + ":\n" + str3 + "\n\n");
    }

    /* renamed from: b */
    public static boolean m120603b(File file) {
        return file.getName().endsWith(".native.nbscrash");
    }

    /* renamed from: c */
    public static boolean m120606c(File file) {
        return file.getName().endsWith(".anr.nbscrash");
    }

    /* renamed from: d */
    public static File[] m120609d() {
        return m120602a(new String[]{".java.nbscrash", ".native.nbscrash", ".anr.nbscrash"});
    }

    /* renamed from: b */
    public static File[] m120605b() {
        return m120602a(new String[]{".native.nbscrash"});
    }

    /* renamed from: c */
    public static File[] m120607c() {
        return m120602a(new String[]{".anr.nbscrash"});
    }

    /* renamed from: d */
    public static boolean m120608d(File file) {
        return C29810e.m120563a().m120576a(file);
    }

    /* renamed from: e */
    public static boolean m120610e() {
        return m120604b(new String[]{".java.nbscrash"});
    }

    /* renamed from: f */
    public static boolean m120611f() {
        return m120604b(new String[]{".native.nbscrash"});
    }

    /* renamed from: g */
    public static boolean m120612g() {
        return m120604b(new String[]{".anr.nbscrash"});
    }

    /* renamed from: h */
    public static boolean m120613h() {
        return m120604b(new String[]{".java.nbscrash", ".native.nbscrash", ".anr.nbscrash"});
    }

    private C29816k() {
    }

    /* renamed from: a */
    public static boolean m120598a(File file) {
        return file.getName().endsWith(".java.nbscrash");
    }

    /* renamed from: b */
    private static boolean m120604b(final String[] strArr) {
        File[] fileArrListFiles;
        String strM120493c = NBSNativeCrash.m120493c();
        if (strM120493c == null) {
            return false;
        }
        File file = new File(strM120493c);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.k.3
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
            if (!C29810e.m120563a().m120576a(file2)) {
                z11 = false;
            }
        }
        return z11;
    }

    /* renamed from: a */
    public static File[] m120601a() {
        return m120602a(new String[]{".java.nbscrash"});
    }

    /* renamed from: a */
    public static boolean m120599a(String str) {
        return C29810e.m120563a().m120576a(new File(str));
    }

    /* renamed from: a */
    private static File[] m120602a(final String[] strArr) {
        String strM120493c = NBSNativeCrash.m120493c();
        if (strM120493c == null) {
            return new File[0];
        }
        File file = new File(strM120493c);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.networkbench.nbslens.nbsnativecrashlib.k.1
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
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.networkbench.nbslens.nbsnativecrashlib.k.2
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(File file2, File file3) {
                    return file2.getName().compareTo(file3.getName());
                }
            });
            return fileArrListFiles;
        }
        return new File[0];
    }
}
