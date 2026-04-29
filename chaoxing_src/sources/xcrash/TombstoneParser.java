package xcrash;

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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class TombstoneParser {

    /* renamed from: A */
    public static final String f150361A = "build id";

    /* renamed from: B */
    public static final String f150362B = "stack";

    /* renamed from: C */
    public static final String f150363C = "memory near";

    /* renamed from: D */
    public static final String f150364D = "memory map";

    /* renamed from: E */
    public static final String f150365E = "logcat";

    /* renamed from: F */
    public static final String f150366F = "open files";

    /* renamed from: G */
    public static final String f150367G = "network info";

    /* renamed from: H */
    public static final String f150368H = "memory info";

    /* renamed from: I */
    public static final String f150369I = "other threads";

    /* renamed from: J */
    public static final String f150370J = "java stacktrace";

    /* renamed from: K */
    public static final String f150371K = "xcrash error";

    /* renamed from: L */
    public static final String f150372L = "foreground";

    /* renamed from: M */
    public static final String f150373M = "xcrash error debug";

    /* renamed from: N */
    public static final Pattern f150374N = Pattern.compile("^(.*):\\s'(.*?)'$");

    /* renamed from: O */
    public static final Pattern f150375O = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* renamed from: P */
    public static final Pattern f150376P = Pattern.compile("^pid:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");

    /* renamed from: Q */
    public static final Pattern f150377Q = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");

    /* renamed from: R */
    public static final Pattern f150378R = Pattern.compile("^(\\d{20})_(.*)__(.*)$");

    /* renamed from: S */
    public static final Set<String> f150379S = new HashSet(Arrays.asList("Tombstone maker", "Crash type", "Start time", "Crash time", "App ID", "App version", "Rooted", "API level", "OS version", "Kernel version", "ABI list", "Manufacturer", "Brand", "Model", "Build fingerprint", "ABI", "Abort message"));

    /* renamed from: T */
    public static final Set<String> f150380T = new HashSet(Arrays.asList("backtrace", "build id", "stack", "memory map", "logcat", "open files", "java stacktrace", "xcrash error", "xcrash error debug"));

    /* renamed from: U */
    public static final Set<String> f150381U = new HashSet(Arrays.asList("foreground"));

    /* renamed from: a */
    public static final String f150382a = "Tombstone maker";

    /* renamed from: b */
    public static final String f150383b = "Crash type";

    /* renamed from: c */
    public static final String f150384c = "Start time";

    /* renamed from: d */
    public static final String f150385d = "Crash time";

    /* renamed from: e */
    public static final String f150386e = "App ID";

    /* renamed from: f */
    public static final String f150387f = "App version";

    /* renamed from: g */
    public static final String f150388g = "Rooted";

    /* renamed from: h */
    public static final String f150389h = "API level";

    /* renamed from: i */
    public static final String f150390i = "OS version";

    /* renamed from: j */
    public static final String f150391j = "Kernel version";

    /* renamed from: k */
    public static final String f150392k = "ABI list";

    /* renamed from: l */
    public static final String f150393l = "Manufacturer";

    /* renamed from: m */
    public static final String f150394m = "Brand";

    /* renamed from: n */
    public static final String f150395n = "Model";

    /* renamed from: o */
    public static final String f150396o = "Build fingerprint";

    /* renamed from: p */
    public static final String f150397p = "ABI";

    /* renamed from: q */
    public static final String f150398q = "pid";

    /* renamed from: r */
    public static final String f150399r = "tid";

    /* renamed from: s */
    public static final String f150400s = "pname";

    /* renamed from: t */
    public static final String f150401t = "tname";

    /* renamed from: u */
    public static final String f150402u = "signal";

    /* renamed from: v */
    public static final String f150403v = "code";

    /* renamed from: w */
    public static final String f150404w = "fault addr";

    /* renamed from: x */
    public static final String f150405x = "Abort message";

    /* renamed from: y */
    public static final String f150406y = "registers";

    /* renamed from: z */
    public static final String f150407z = "backtrace";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        UNKNOWN,
        HEAD,
        SECTION
    }

    /* renamed from: c */
    public static Map<String, String> m167472c(String str) throws IOException {
        return m167473d(str, null);
    }

    /* renamed from: f */
    public static void m167475f(Map<String, String> map, BufferedReader bufferedReader, boolean z11) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Status status = Status.UNKNOWN;
        String strM167478i = z11 ? m167478i(bufferedReader) : bufferedReader.readLine();
        int i11 = 1;
        boolean z12 = strM167478i == null;
        String str = null;
        String str2 = "";
        boolean z13 = false;
        boolean zEquals = false;
        while (!z12) {
            String strM167478i2 = z11 ? m167478i(bufferedReader) : bufferedReader.readLine();
            boolean z14 = strM167478i2 == null;
            int i12 = C41366a.f150408a[status.ordinal()];
            if (i12 != i11) {
                if (i12 == 2) {
                    if (strM167478i.startsWith("pid: ")) {
                        Matcher matcher = f150375O.matcher(strM167478i);
                        if (matcher.find() && matcher.groupCount() == 4) {
                            m167476g(map, "pid", matcher.group(1));
                            m167476g(map, "tid", matcher.group(2));
                            m167476g(map, "tname", matcher.group(3));
                            m167476g(map, "pname", matcher.group(4));
                        } else {
                            Matcher matcher2 = f150376P.matcher(strM167478i);
                            if (matcher2.find() && matcher2.groupCount() == 2) {
                                m167476g(map, "pid", matcher2.group(1));
                                m167476g(map, "pname", matcher2.group(2));
                            }
                        }
                    } else if (strM167478i.startsWith("signal ")) {
                        Matcher matcher3 = f150377Q.matcher(strM167478i);
                        if (matcher3.find() && matcher3.groupCount() == 3) {
                            m167476g(map, "signal", matcher3.group(1));
                            m167476g(map, "code", matcher3.group(2));
                            m167476g(map, "fault addr", matcher3.group(3));
                        }
                    } else {
                        Matcher matcher4 = f150374N.matcher(strM167478i);
                        if (matcher4.find() && matcher4.groupCount() == 2 && f150379S.contains(matcher4.group(1))) {
                            m167476g(map, matcher4.group(1), matcher4.group(2));
                        }
                    }
                    if (strM167478i2 != null && (strM167478i2.startsWith("    r0 ") || strM167478i2.startsWith("    x0 ") || strM167478i2.startsWith("    eax ") || strM167478i2.startsWith("    rax "))) {
                        status = Status.SECTION;
                        str = "registers";
                        str2 = "";
                        z13 = true;
                        zEquals = false;
                    }
                    if (strM167478i2 == null || strM167478i2.isEmpty()) {
                        status = Status.UNKNOWN;
                    }
                } else if (i12 == 3) {
                    if (strM167478i.equals(str2) || z14) {
                        if (f150381U.contains(str) && sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '\n') {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        m167477h(map, str, sb2.toString(), zEquals);
                        sb2.setLength(0);
                        status = Status.UNKNOWN;
                    } else {
                        if (z13) {
                            if (str.equals("java stacktrace") && strM167478i.startsWith(" ")) {
                                strM167478i = strM167478i.trim();
                            } else if (strM167478i.startsWith("    ")) {
                                strM167478i = strM167478i.substring(4);
                            }
                        }
                        sb2.append(strM167478i);
                        sb2.append('\n');
                    }
                }
            } else if (strM167478i.equals(C41377k.f150487d)) {
                status = Status.HEAD;
            } else {
                if (strM167478i.equals("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---")) {
                    status = Status.SECTION;
                    sb2.append(strM167478i);
                    sb2.append('\n');
                    str2 = C41377k.f150489f;
                    str = "other threads";
                    z13 = false;
                    zEquals = false;
                } else {
                    if (strM167478i.length() > 1 && strM167478i.endsWith(Constants.COLON_SEPARATOR)) {
                        status = Status.SECTION;
                        String strSubstring = strM167478i.substring(0, strM167478i.length() - 1);
                        if (f150380T.contains(strSubstring)) {
                            z13 = strSubstring.equals("backtrace") || strSubstring.equals("build id") || strSubstring.equals("stack") || strSubstring.equals("memory map") || strSubstring.equals("open files") || strSubstring.equals("java stacktrace") || strSubstring.equals("xcrash error debug");
                            zEquals = strSubstring.equals("xcrash error");
                            str = strSubstring;
                            str2 = "";
                        } else {
                            if (strSubstring.equals("memory info")) {
                                str = strSubstring;
                            } else if (strSubstring.startsWith("memory near ")) {
                                sb2.append(strM167478i);
                                sb2.append('\n');
                                str = "memory near";
                            } else {
                                str = strSubstring;
                                str2 = "";
                                z13 = false;
                                zEquals = false;
                            }
                            str2 = "";
                            z13 = false;
                            zEquals = true;
                        }
                    }
                    strM167478i = strM167478i2;
                    z12 = z14;
                    i11 = 1;
                }
                strM167478i = strM167478i2;
                z12 = z14;
                i11 = 1;
            }
            strM167478i = strM167478i2;
            z12 = z14;
            i11 = 1;
        }
    }

    /* renamed from: g */
    public static void m167476g(Map<String, String> map, String str, String str2) {
        m167477h(map, str, str2, false);
    }

    /* renamed from: i */
    public static String m167478i(BufferedReader bufferedReader) throws IOException {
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.TombstoneParser$a */
    public static /* synthetic */ class C41366a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f150408a;

        static {
            int[] iArr = new int[Status.values().length];
            f150408a = iArr;
            try {
                iArr[Status.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f150408a[Status.HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f150408a[Status.SECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static void m167470a(Map<String, String> map) {
        if (TextUtils.isEmpty(map.get("App ID"))) {
            map.put("App ID", C41379m.m167574a());
        }
        if (TextUtils.isEmpty(map.get("Tombstone maker"))) {
            map.put("Tombstone maker", C41378l.f150516b);
        }
        if (TextUtils.isEmpty(map.get("Rooted"))) {
            map.put("Rooted", C41377k.m167562r() ? "Yes" : "No");
        }
        if (TextUtils.isEmpty(map.get("API level"))) {
            map.put("API level", String.valueOf(Build.VERSION.SDK_INT));
        }
        if (TextUtils.isEmpty(map.get("OS version"))) {
            map.put("OS version", Build.VERSION.RELEASE);
        }
        if (TextUtils.isEmpty(map.get("Build fingerprint"))) {
            map.put("Model", Build.FINGERPRINT);
        }
        if (TextUtils.isEmpty(map.get("Manufacturer"))) {
            map.put("Manufacturer", Build.MANUFACTURER);
        }
        if (TextUtils.isEmpty(map.get("Brand"))) {
            map.put("Brand", Build.BRAND);
        }
        if (TextUtils.isEmpty(map.get("Model"))) {
            map.put("Model", C41377k.m167557m());
        }
        if (TextUtils.isEmpty(map.get("ABI list"))) {
            map.put("ABI list", C41377k.m167547c());
        }
    }

    /* renamed from: d */
    public static Map<String, String> m167473d(String str, String str2) throws IOException {
        HashMap map = new HashMap();
        if (str != null) {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            m167475f(map, bufferedReader, true);
            bufferedReader.close();
        }
        if (str2 != null) {
            BufferedReader bufferedReader2 = new BufferedReader(new StringReader(str2));
            m167475f(map, bufferedReader2, false);
            bufferedReader2.close();
        }
        m167474e(map, str);
        if (TextUtils.isEmpty((String) map.get("App version"))) {
            String strM167575b = C41379m.m167575b();
            if (TextUtils.isEmpty(strM167575b)) {
                strM167575b = "unknown";
            }
            map.put("App version", strM167575b);
        }
        m167470a(map);
        return map;
    }

    /* renamed from: e */
    public static void m167474e(Map<String, String> map, String str) {
        String strSubstring;
        if (str == null) {
            return;
        }
        if (TextUtils.isEmpty(map.get("Crash time"))) {
            map.put("Crash time", new SimpleDateFormat(C41377k.f150490g, Locale.US).format(new Date(new File(str).lastModified())));
        }
        String str2 = map.get("Start time");
        String str3 = map.get("App version");
        String str4 = map.get("pname");
        String str5 = map.get("Crash type");
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            String strSubstring2 = str.substring(str.lastIndexOf(47) + 1);
            if (!strSubstring2.isEmpty() && strSubstring2.startsWith("tombstone_")) {
                String strSubstring3 = strSubstring2.substring(10);
                if (strSubstring3.endsWith(C41377k.f150495l)) {
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "java");
                    }
                    strSubstring = strSubstring3.substring(0, strSubstring3.length() - 12);
                } else if (strSubstring3.endsWith(C41377k.f150496m)) {
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "native");
                    }
                    strSubstring = strSubstring3.substring(0, strSubstring3.length() - 14);
                } else {
                    if (!strSubstring3.endsWith(C41377k.f150497n)) {
                        return;
                    }
                    if (TextUtils.isEmpty(str5)) {
                        map.put("Crash type", "anr");
                    }
                    strSubstring = strSubstring3.substring(0, strSubstring3.length() - 11);
                }
                if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                    Matcher matcher = f150378R.matcher(strSubstring);
                    if (matcher.find() && matcher.groupCount() == 3) {
                        if (TextUtils.isEmpty(str2)) {
                            map.put("Start time", new SimpleDateFormat(C41377k.f150490g, Locale.US).format(new Date(Long.parseLong(matcher.group(1), 10) / 1000)));
                        }
                        if (TextUtils.isEmpty(str3)) {
                            map.put("App version", matcher.group(2));
                        }
                        if (TextUtils.isEmpty(str4)) {
                            map.put("pname", matcher.group(3));
                        }
                    }
                }
            }
        }
    }

    /* renamed from: h */
    public static void m167477h(Map<String, String> map, String str, String str2, boolean z11) {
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

    /* renamed from: b */
    public static Map<String, String> m167471b(File file) throws IOException {
        return m167473d(file.getAbsolutePath(), null);
    }
}
