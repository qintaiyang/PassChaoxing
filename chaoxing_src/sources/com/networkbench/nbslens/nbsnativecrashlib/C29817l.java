package com.networkbench.nbslens.nbsnativecrashlib;

import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import xcrash.C41377k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.nbslens.nbsnativecrashlib.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29817l {

    /* renamed from: A */
    public static final String f112917A = "backtrace";

    /* renamed from: B */
    public static final String f112918B = "build id";

    /* renamed from: C */
    public static final String f112919C = "stack";

    /* renamed from: D */
    public static final String f112920D = "memory near";

    /* renamed from: E */
    public static final String f112921E = "memory map";

    /* renamed from: F */
    public static final String f112922F = "logcat";

    /* renamed from: G */
    public static final String f112923G = "open files";

    /* renamed from: H */
    public static final String f112924H = "network info";

    /* renamed from: I */
    public static final String f112925I = "memory info";

    /* renamed from: J */
    public static final String f112926J = "other threads";

    /* renamed from: K */
    public static final String f112927K = "java stacktrace";

    /* renamed from: M */
    public static final String f112929M = "foreground";

    /* renamed from: a */
    public static final String f112939a = "Tombstone maker";

    /* renamed from: b */
    public static final String f112940b = "Crash type";

    /* renamed from: c */
    public static final String f112941c = "Start time";

    /* renamed from: d */
    public static final String f112942d = "Crash time";

    /* renamed from: e */
    public static final String f112943e = "App ID";

    /* renamed from: f */
    public static final String f112944f = "App version";

    /* renamed from: g */
    public static final String f112945g = "Rooted";

    /* renamed from: h */
    public static final String f112946h = "API level";

    /* renamed from: i */
    public static final String f112947i = "OS version";

    /* renamed from: j */
    public static final String f112948j = "Kernel version";

    /* renamed from: k */
    public static final String f112949k = "ABI list";

    /* renamed from: l */
    public static final String f112950l = "Manufacturer";

    /* renamed from: m */
    public static final String f112951m = "Brand";

    /* renamed from: n */
    public static final String f112952n = "Model";

    /* renamed from: o */
    public static final String f112953o = "Build fingerprint";

    /* renamed from: p */
    public static final String f112954p = "ABI";

    /* renamed from: q */
    public static final String f112955q = "pid";

    /* renamed from: r */
    public static final String f112956r = "tid";

    /* renamed from: s */
    public static final String f112957s = "pname";

    /* renamed from: t */
    public static final String f112958t = "tname";

    /* renamed from: u */
    public static final String f112959u = "signal";

    /* renamed from: v */
    public static final String f112960v = "code";

    /* renamed from: w */
    public static final String f112961w = "fault addr";

    /* renamed from: x */
    public static final String f112962x = "nbs err msg";

    /* renamed from: y */
    public static final String f112963y = "Abort message";

    /* renamed from: z */
    public static final String f112964z = "registers";

    /* renamed from: O */
    private static final Pattern f112931O = Pattern.compile("^(.*):\\s'(.*?)'$");

    /* renamed from: P */
    private static final Pattern f112932P = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* renamed from: Q */
    private static final Pattern f112933Q = Pattern.compile("^pid:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* renamed from: R */
    private static final Pattern f112934R = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");

    /* renamed from: S */
    private static final Pattern f112935S = Pattern.compile("^(\\d{20})_(.*)__(.*)$");

    /* renamed from: T */
    private static final Set<String> f112936T = new HashSet(Arrays.asList("Tombstone maker", "Crash type", "Start time", "Crash time", "App ID", "App version", "Rooted", "API level", "OS version", "Kernel version", "ABI list", "Manufacturer", "Brand", "Model", "Build fingerprint", "ABI", "Abort message"));

    /* renamed from: L */
    public static final String f112928L = "nbscrash error";

    /* renamed from: N */
    public static final String f112930N = "nbscrash error debug";

    /* renamed from: U */
    private static final Set<String> f112937U = new HashSet(Arrays.asList("backtrace", "build id", "stack", "memory map", "logcat", "open files", "java stacktrace", f112928L, f112930N));

    /* renamed from: V */
    private static final Set<String> f112938V = new HashSet(Arrays.asList("foreground"));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.nbslens.nbsnativecrashlib.l$a */
    public enum a {
        UNKNOWN,
        HEAD,
        SECTION
    }

    /* renamed from: a */
    public static Map<String, String> m120616a(File file) throws IOException {
        return m120618a(file.getAbsolutePath(), (String) null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.nbslens.nbsnativecrashlib.l$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f112965a;

        static {
            int[] iArr = new int[a.values().length];
            f112965a = iArr;
            try {
                iArr[a.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112965a[a.HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112965a[a.SECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static Map<String, String> m120617a(String str) throws IOException {
        return m120618a(str, (String) null);
    }

    private C29817l() {
    }

    /* renamed from: a */
    public static Map<String, String> m120618a(String str, String str2) throws IOException {
        HashMap map = new HashMap();
        if (str != null) {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            m120620a((Map<String, String>) map, bufferedReader, true);
            bufferedReader.close();
        }
        if (str2 != null) {
            BufferedReader bufferedReader2 = new BufferedReader(new StringReader(str2));
            m120620a((Map<String, String>) map, bufferedReader2, false);
            bufferedReader2.close();
        }
        m120621a(map, str);
        if (C29818m.m120632a((CharSequence) map.get("App version"))) {
            String strM120492b = NBSNativeCrash.m120492b();
            if (C29818m.m120632a((CharSequence) strM120492b)) {
                strM120492b = "unknown";
            }
            map.put("App version", strM120492b);
        }
        m120619a(map);
        return map;
    }

    /* renamed from: a */
    private static void m120621a(Map<String, String> map, String str) {
        String strSubstring;
        if (str == null) {
            return;
        }
        if (C29818m.m120632a((CharSequence) map.get("Crash time"))) {
            map.put("Crash time", new SimpleDateFormat(C41377k.f150490g, Locale.US).format(new Date(new File(str).lastModified())));
        }
        String str2 = map.get("Start time");
        String str3 = map.get("App version");
        String str4 = map.get("pname");
        String str5 = map.get("Crash type");
        if (C29818m.m120632a((CharSequence) str2) || C29818m.m120632a((CharSequence) str3) || C29818m.m120632a((CharSequence) str4) || C29818m.m120632a((CharSequence) str5)) {
            String strSubstring2 = str.substring(str.lastIndexOf(47) + 1);
            if (!strSubstring2.isEmpty() && strSubstring2.startsWith("tombstone_")) {
                String strSubstring3 = strSubstring2.substring(10);
                if (strSubstring3.endsWith(".java.nbscrash")) {
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "java");
                    }
                    strSubstring = strSubstring3.substring(0, strSubstring3.length() - 14);
                } else if (strSubstring3.endsWith(".native.nbscrash")) {
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "native");
                    }
                    strSubstring = strSubstring3.substring(0, strSubstring3.length() - 16);
                } else {
                    if (!strSubstring3.endsWith(".anr.nbscrash")) {
                        return;
                    }
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "anr");
                    }
                    strSubstring = strSubstring3.substring(0, strSubstring3.length() - 13);
                }
                if (C29818m.m120632a((CharSequence) str2) || C29818m.m120632a((CharSequence) str3) || C29818m.m120632a((CharSequence) str4)) {
                    Matcher matcher = f112935S.matcher(strSubstring);
                    if (matcher.find() && matcher.groupCount() == 3) {
                        if (C29818m.m120632a((CharSequence) str2)) {
                            map.put("Start time", new SimpleDateFormat(C41377k.f150490g, Locale.US).format(new Date(Long.parseLong(matcher.group(1), 10) / 1000)));
                        }
                        if (C29818m.m120632a((CharSequence) str3)) {
                            map.put("App version", matcher.group(2));
                        }
                        if (C29818m.m120632a((CharSequence) str4)) {
                            map.put("pname", matcher.group(3));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static void m120619a(Map<String, String> map) {
        if (C29818m.m120632a((CharSequence) map.get("App ID"))) {
            map.put("App ID", NBSNativeCrash.m120491a());
        }
        if (C29818m.m120632a((CharSequence) map.get("Tombstone maker"))) {
            map.put("Tombstone maker", "NBSNativeCrash 2.0.7");
        }
        if (C29818m.m120632a((CharSequence) map.get("API level"))) {
            map.put("API level", String.valueOf(Build.VERSION.SDK_INT));
        }
        if (C29818m.m120632a((CharSequence) map.get("OS version"))) {
            map.put("OS version", Build.VERSION.RELEASE);
        }
        if (C29818m.m120632a((CharSequence) map.get("Build fingerprint"))) {
            map.put("Model", Build.FINGERPRINT);
        }
        if (C29818m.m120632a((CharSequence) map.get("Manufacturer"))) {
            map.put("Manufacturer", Build.MANUFACTURER);
        }
        if (C29818m.m120632a((CharSequence) map.get("Brand"))) {
            map.put("Brand", Build.BRAND);
        }
        if (C29818m.m120632a((CharSequence) map.get("Model"))) {
            map.put("Model", Build.MODEL);
        }
        if (C29818m.m120632a((CharSequence) map.get("ABI list"))) {
            map.put("ABI list", C29818m.m120624a());
        }
    }

    /* renamed from: a */
    private static String m120615a(BufferedReader bufferedReader) throws IOException {
        try {
            bufferedReader.mark(2);
            for (int i11 = 0; i11 < 2; i11++) {
                try {
                    int i12 = bufferedReader.read();
                    if (i12 == -1) {
                        bufferedReader.reset();
                        return null;
                    }
                    if (i12 > 0) {
                        bufferedReader.reset();
                        return bufferedReader.readLine();
                    }
                } catch (Exception unused) {
                    bufferedReader.reset();
                    return bufferedReader.readLine();
                }
            }
            bufferedReader.reset();
            return null;
        } catch (Exception unused2) {
            return bufferedReader.readLine();
        }
    }

    /* renamed from: a */
    private static void m120620a(Map<String, String> map, BufferedReader bufferedReader, boolean z11) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        a aVar = a.UNKNOWN;
        String strM120615a = z11 ? m120615a(bufferedReader) : bufferedReader.readLine();
        int i11 = 1;
        boolean z12 = strM120615a == null;
        String str = null;
        String str2 = "";
        boolean z13 = false;
        boolean zEquals = false;
        while (!z12) {
            String strM120615a2 = z11 ? m120615a(bufferedReader) : bufferedReader.readLine();
            boolean z14 = strM120615a2 == null;
            int i12 = AnonymousClass1.f112965a[aVar.ordinal()];
            if (i12 != i11) {
                if (i12 == 2) {
                    if (strM120615a.startsWith("pid: ")) {
                        Matcher matcher = f112932P.matcher(strM120615a);
                        if (matcher.find() && matcher.groupCount() == 4) {
                            m120622a(map, "pid", matcher.group(1));
                            m120622a(map, "tid", matcher.group(2));
                            m120622a(map, "tname", matcher.group(3));
                            m120622a(map, "pname", matcher.group(4));
                        } else {
                            Matcher matcher2 = f112933Q.matcher(strM120615a);
                            if (matcher2.find() && matcher2.groupCount() == 2) {
                                m120622a(map, "pid", matcher2.group(1));
                                m120622a(map, "pname", matcher2.group(2));
                            }
                        }
                    } else if (strM120615a.startsWith("signal ")) {
                        Matcher matcher3 = f112934R.matcher(strM120615a);
                        if (matcher3.find() && matcher3.groupCount() == 3) {
                            m120622a(map, "signal", matcher3.group(1));
                            m120622a(map, "code", matcher3.group(2));
                            m120622a(map, "fault addr", matcher3.group(3));
                        }
                        m120622a(map, f112962x, strM120615a);
                    } else {
                        Matcher matcher4 = f112931O.matcher(strM120615a);
                        if (matcher4.find() && matcher4.groupCount() == 2 && f112936T.contains(matcher4.group(1))) {
                            m120622a(map, matcher4.group(1), matcher4.group(2));
                        }
                    }
                    if (strM120615a2 != null && (strM120615a2.startsWith("    r0 ") || strM120615a2.startsWith("    x0 ") || strM120615a2.startsWith("    eax ") || strM120615a2.startsWith("    rax "))) {
                        aVar = a.SECTION;
                        str = "registers";
                        str2 = "";
                        z13 = true;
                        zEquals = false;
                    }
                    if (strM120615a2 == null || strM120615a2.isEmpty()) {
                        aVar = a.UNKNOWN;
                    }
                } else if (i12 == 3) {
                    if (!strM120615a.equals(str2) && !z14) {
                        if (z13) {
                            if (str.equals("java stacktrace") && strM120615a.startsWith(" ")) {
                                strM120615a = strM120615a.trim();
                            } else if (strM120615a.startsWith("    ")) {
                                strM120615a = strM120615a.substring(4);
                            }
                        }
                        sb2.append(strM120615a);
                        sb2.append('\n');
                    } else {
                        if (f112938V.contains(str) && sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '\n') {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        m120623a(map, str, sb2.toString(), zEquals);
                        sb2.setLength(0);
                        aVar = a.UNKNOWN;
                    }
                }
            } else if (strM120615a.equals(C41377k.f150487d)) {
                aVar = a.HEAD;
            } else if (strM120615a.equals("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---")) {
                aVar = a.SECTION;
                sb2.append(strM120615a);
                sb2.append('\n');
                str2 = C41377k.f150489f;
                str = "other threads";
                z13 = false;
                zEquals = false;
                strM120615a = strM120615a2;
                z12 = z14;
                i11 = 1;
            } else {
                if (strM120615a.length() > 1 && strM120615a.endsWith(Constants.COLON_SEPARATOR)) {
                    aVar = a.SECTION;
                    String strSubstring = strM120615a.substring(0, strM120615a.length() - 1);
                    if (f112937U.contains(strSubstring)) {
                        z13 = strSubstring.equals("backtrace") || strSubstring.equals("build id") || strSubstring.equals("stack") || strSubstring.equals("memory map") || strSubstring.equals("open files") || strSubstring.equals("java stacktrace") || strSubstring.equals(f112930N);
                        zEquals = strSubstring.equals(f112928L);
                        str = strSubstring;
                        str2 = "";
                    } else {
                        if (strSubstring.equals("memory info")) {
                            str = strSubstring;
                        } else if (!strSubstring.startsWith("memory near ")) {
                            str = strSubstring;
                            str2 = "";
                            z13 = false;
                            zEquals = false;
                        } else {
                            sb2.append(strM120615a);
                            sb2.append('\n');
                            str = "memory near";
                        }
                        str2 = "";
                        z13 = false;
                        zEquals = true;
                    }
                }
                strM120615a = strM120615a2;
                z12 = z14;
                i11 = 1;
            }
            strM120615a = strM120615a2;
            z12 = z14;
            i11 = 1;
        }
    }

    /* renamed from: a */
    private static void m120622a(Map<String, String> map, String str, String str2) {
        m120623a(map, str, str2, false);
    }

    /* renamed from: a */
    private static void m120623a(Map<String, String> map, String str, String str2, boolean z11) {
        if (str == null || str.isEmpty() || str2 == null) {
            return;
        }
        String str3 = map.get(str);
        if (!z11) {
            if (str3 == null || (str3.isEmpty() && !str2.isEmpty())) {
                map.put(str, str2);
                return;
            }
            return;
        }
        if (str3 != null) {
            str2 = str3 + str2;
        }
        map.put(str, str2);
    }
}
