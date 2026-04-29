package com.huawei.hms.common.util;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ExtractNativeUtils {

    /* renamed from: a */
    public static final String f102864a = "ExtractNativeUtils";

    /* renamed from: b */
    public static final int f102865b = 0;

    /* renamed from: c */
    public static final int f102866c = -1;

    /* renamed from: d */
    public static final int f102867d = 50;

    /* renamed from: e */
    public static final int f102868e = 52428800;

    /* renamed from: f */
    public static final Pattern f102869f = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.common.util.ExtractNativeUtils$b */
    public static class C27303b {

        /* renamed from: a */
        public String f102870a;

        /* renamed from: b */
        public ZipEntry f102871b;

        /* renamed from: c */
        public String f102872c;

        public C27303b(ZipEntry zipEntry, String str, String str2) {
            this.f102871b = zipEntry;
            this.f102870a = str;
            this.f102872c = str2;
        }
    }

    /* renamed from: a */
    public static int m109738a(File file, String str) throws Throwable {
        Logger.m109755i(f102864a, "begin extractNativeLibrary");
        int i11 = 0;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                try {
                    try {
                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                        HashMap map = new HashMap();
                        int iM109739a = m109739a(enumerationEntries, (HashMap<String, HashSet<C27303b>>) map, 0);
                        if (iM109739a == -1) {
                            Logger.m109752e(f102864a, "Unsafe zip name!");
                        } else {
                            if (iM109739a <= 50) {
                                Iterator it = map.keySet().iterator();
                                int iM109740a = 0;
                                while (it.hasNext()) {
                                    try {
                                        Set<C27303b> set = (Set) map.get((String) it.next());
                                        if (set == null) {
                                            Logger.m109752e(f102864a, "Get nativeZipEntries failed.");
                                        } else {
                                            for (C27303b c27303b : set) {
                                                String str2 = str + File.separator + c27303b.f102872c;
                                                ModuleCopy.makeDirectory(str2);
                                                new File(str2).setExecutable(true, false);
                                                iM109740a = m109740a(zipFile2, c27303b, str2);
                                                if (iM109740a != 0) {
                                                    try {
                                                        zipFile2.close();
                                                        return iM109740a;
                                                    } catch (IOException e11) {
                                                        Logger.m109753e(f102864a, "IOException:", e11);
                                                        return iM109740a;
                                                    }
                                                }
                                                new File(str2, c27303b.f102870a).setReadable(true, false);
                                            }
                                        }
                                    } catch (IOException e12) {
                                        e = e12;
                                        i11 = iM109740a;
                                        zipFile = zipFile2;
                                        Logger.m109753e(f102864a, "catch IOException ", e);
                                        if (zipFile == null) {
                                            return i11;
                                        }
                                        try {
                                            zipFile.close();
                                            return i11;
                                        } catch (IOException e13) {
                                            e = e13;
                                            iM109740a = i11;
                                            Logger.m109753e(f102864a, "IOException:", e);
                                            return iM109740a;
                                        }
                                    }
                                }
                                try {
                                    zipFile2.close();
                                    return iM109740a;
                                } catch (IOException e14) {
                                    e = e14;
                                    Logger.m109753e(f102864a, "IOException:", e);
                                    return iM109740a;
                                }
                            }
                            Logger.m109752e(f102864a, "the total number is larger than the max");
                        }
                        try {
                            zipFile2.close();
                            return -1;
                        } catch (IOException e15) {
                            Logger.m109753e(f102864a, "IOException:", e15);
                            return -1;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException e16) {
                                Logger.m109753e(f102864a, "IOException:", e16);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e17) {
                    e = e17;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e18) {
            e = e18;
        }
    }

    /* renamed from: a */
    public static int m109739a(Enumeration enumeration, HashMap<String, HashSet<C27303b>> map, int i11) {
        while (enumeration.hasMoreElements()) {
            Object objNextElement = enumeration.nextElement();
            if (objNextElement != null && (objNextElement instanceof ZipEntry)) {
                ZipEntry zipEntry = (ZipEntry) objNextElement;
                String name = zipEntry.getName();
                if (name.contains("../")) {
                    Logger.m109752e(f102864a, "Unsafe zip name!");
                    return -1;
                }
                Matcher matcher = f102869f.matcher(name);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    HashSet<C27303b> hashSet = map.get(strGroup);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map.put(strGroup, hashSet);
                    }
                    hashSet.add(new C27303b(zipEntry, strGroup2, strGroup));
                    i11++;
                }
            }
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        com.huawei.hms.common.util.Logger.m109752e(com.huawei.hms.common.util.ExtractNativeUtils.f102864a, "so file too big , " + r10.f102872c + " , " + r10.f102870a);
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00a9 -> B:73:0x00ac). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m109740a(ZipFile zipFile, C27303b c27303b, String str) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        byte[] bArr;
        FileOutputStream fileOutputStream;
        int i11 = -1;
        FileOutputStream fileOutputStream2 = null;
        inputStream = null;
        inputStream = null;
        InputStream inputStream3 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        try {
            try {
                bArr = new byte[4096];
                fileOutputStream = new FileOutputStream(new File(str, c27303b.f102870a));
            } catch (IOException e11) {
                Logger.m109753e(f102864a, "IOException", e11);
            }
        } catch (FileNotFoundException unused) {
            inputStream2 = null;
        } catch (IOException e12) {
            e = e12;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
        try {
            inputStream3 = zipFile.getInputStream(c27303b.f102871b);
            int i12 = 0;
            while (true) {
                int i13 = inputStream3.read(bArr);
                if (i13 <= 0) {
                    i11 = 0;
                    break;
                }
                i12 += i13;
                if (i12 > 52428800) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i13);
            }
            try {
                fileOutputStream.close();
            } catch (IOException e13) {
                Logger.m109753e(f102864a, "IOException", e13);
            }
            inputStream3.close();
        } catch (FileNotFoundException unused2) {
            inputStream2 = inputStream3;
            fileOutputStream2 = fileOutputStream;
            try {
                Logger.m109752e(f102864a, "FileNotFoundException");
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e14) {
                        Logger.m109753e(f102864a, "IOException", e14);
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                return i11;
            } catch (Throwable th3) {
                inputStream = inputStream2;
                th = th3;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e15) {
                        Logger.m109753e(f102864a, "IOException", e15);
                    }
                }
                if (inputStream == null) {
                    throw th;
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException e16) {
                    Logger.m109753e(f102864a, "IOException", e16);
                    throw th;
                }
            }
        } catch (IOException e17) {
            e = e17;
            inputStream = inputStream3;
            fileOutputStream2 = fileOutputStream;
            try {
                Logger.m109753e(f102864a, "IOException", e);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e18) {
                        Logger.m109753e(f102864a, "IOException", e18);
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                return i11;
            } catch (Throwable th4) {
                th = th4;
                if (fileOutputStream2 != null) {
                }
                if (inputStream == null) {
                }
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = inputStream3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
            }
            if (inputStream == null) {
            }
        }
        return i11;
    }

    /* renamed from: a */
    public static boolean m109741a(Context context, String str) {
        if (Build.VERSION.SDK_INT <= 23) {
            Logger.m109755i(f102864a, "The android version is below android 6.");
            return true;
        }
        try {
            if ((context.getPackageManager().getPackageArchiveInfo(str, 128).applicationInfo.flags & 268435456) == 268435456) {
                Logger.m109755i(f102864a, "The extract-native-flag has set, need to extract.");
                return true;
            }
            Logger.m109755i(f102864a, "The extract-native-flag has not set, No need to extract.");
            return false;
        } catch (Exception unused) {
            Logger.m109759w(f102864a, "Get package name failed: name not found.");
            return true;
        }
    }
}
