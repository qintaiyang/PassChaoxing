package com.umeng.commonsdk.internal.utils;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30911d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.internal.utils.d$a */
    public static class a {

        /* renamed from: a */
        public String f119096a;

        /* renamed from: b */
        public String f119097b;

        /* renamed from: c */
        public int f119098c;

        /* renamed from: d */
        public String f119099d;

        /* renamed from: e */
        public String f119100e;

        /* renamed from: f */
        public String f119101f;

        /* renamed from: g */
        public String f119102g;

        /* renamed from: h */
        public String f119103h;

        /* renamed from: i */
        public String f119104i;

        /* renamed from: j */
        public String f119105j;

        /* renamed from: k */
        public String f119106k;

        /* renamed from: l */
        public String f119107l;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m126049a() throws Throwable {
        a aVar;
        BufferedReader bufferedReader;
        FileReader fileReader;
        Throwable th2;
        int i11;
        FileReader fileReader2 = null;
        int i12 = 0;
        try {
            try {
                aVar = new a();
                try {
                    fileReader = new FileReader("/proc/cpuinfo");
                } catch (Exception unused) {
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
                bufferedReader = null;
            }
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    try {
                        int i13 = 0;
                        boolean z11 = true;
                        i11 = 0;
                        for (String line = bufferedReader.readLine(); !TextUtils.isEmpty(line) && (i13 = i13 + 1) < 30; line = bufferedReader.readLine()) {
                            try {
                                String[] strArrSplit = line.split(":\\s+", 2);
                                if (z11 && strArrSplit != null && strArrSplit.length > 1) {
                                    aVar.f119096a = strArrSplit[1];
                                    z11 = false;
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("processor")) {
                                    i11++;
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("Features")) {
                                    aVar.f119099d = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("implementer")) {
                                    aVar.f119100e = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("architecture")) {
                                    aVar.f119101f = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("variant")) {
                                    aVar.f119102g = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("part")) {
                                    aVar.f119103h = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("revision")) {
                                    aVar.f119104i = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("Hardware")) {
                                    aVar.f119105j = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("Revision")) {
                                    aVar.f119106k = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("Serial")) {
                                    aVar.f119107l = strArrSplit[1];
                                }
                                if (strArrSplit != null && strArrSplit.length > 1 && strArrSplit[0].contains("implementer")) {
                                    aVar.f119100e = strArrSplit[1];
                                }
                            } catch (Exception unused2) {
                                fileReader2 = fileReader;
                                i12 = i11;
                                if (fileReader2 != null) {
                                }
                                if (bufferedReader != null) {
                                }
                                i11 = i12;
                                aVar.f119098c = i11;
                                return aVar;
                            }
                        }
                        try {
                            fileReader.close();
                        } catch (IOException unused3) {
                        }
                        try {
                            bufferedReader.close();
                        } catch (IOException unused4) {
                        }
                    } catch (Exception unused5) {
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (IOException unused6) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused7) {
                            }
                        }
                        i11 = i12;
                        aVar.f119098c = i11;
                        return aVar;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException unused8) {
                        }
                    }
                    if (bufferedReader != null) {
                        throw th2;
                    }
                    try {
                        bufferedReader.close();
                        throw th2;
                    } catch (IOException unused9) {
                        throw th2;
                    }
                }
            } catch (Exception unused10) {
                bufferedReader = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
                th2 = th;
                if (fileReader != null) {
                }
                if (bufferedReader != null) {
                }
            }
        } catch (Exception unused11) {
            aVar = null;
            bufferedReader = null;
        }
        aVar.f119098c = i11;
        return aVar;
    }

    /* renamed from: d */
    public static String m126052d() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"));
            try {
                String strTrim = bufferedReader.readLine().trim();
                try {
                    bufferedReader.close();
                    return strTrim;
                } catch (Throwable unused) {
                    return strTrim;
                }
            } catch (Exception unused2) {
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused3) {
                    }
                }
                return "";
            } catch (Throwable th3) {
                th2 = th3;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th2;
            }
        } catch (Exception unused5) {
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
        }
    }

    /* renamed from: b */
    public static String m126050b() throws IOException {
        String str = "";
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
        } catch (Exception unused) {
        }
        return str.trim();
    }

    /* renamed from: c */
    public static String m126051c() throws IOException {
        String str = "";
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq").start().getInputStream();
            byte[] bArr = new byte[24];
            while (inputStream.read(bArr) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
        } catch (Exception unused) {
        }
        return str.trim();
    }
}
