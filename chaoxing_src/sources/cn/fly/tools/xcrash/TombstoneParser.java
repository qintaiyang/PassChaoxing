package cn.fly.tools.xcrash;

import android.text.TextUtils;
import cn.fly.commons.C3387n;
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

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TombstoneParser {
    public static final String APP_ID = "App ID";
    public static final String APP_VERSION = "App version";
    public static final String CRASH_TIME = "Crash time";
    public static final String CRASH_TYPE = "Crash type";
    public static final String KEY_ABI = "ABI";
    public static final String KEY_ABI_LIST = "ABI list";
    public static final String KEY_ABORT_MESSAGE = "Abort message";
    public static final String KEY_API_LEVEL = "API level";
    public static final String KEY_BACKTRACE = "backtrace";
    public static final String KEY_BUILD_ID = "build id";
    public static final String KEY_FAULT_ADDR = "fault addr";
    public static final String KEY_FOREGROUND = "foreground";
    public static final String KEY_JAVA_STACKTRACE = "java stacktrace";
    public static final String KEY_KERNEL_VERSION = "Kernel version";
    public static final String KEY_LOGCAT = "logcat";
    public static final String KEY_MEMORY_INFO = "meminfo";
    public static final String KEY_MEMORY_MAP = "memory map";
    public static final String KEY_MEMORY_NEAR = "memory near";
    public static final String KEY_MODEL = "Model";
    public static final String KEY_OPEN_FILES = "open files";
    public static final String KEY_OS_VERSION = "OS version";
    public static final String KEY_OTHER_THREADS = "other threads";
    public static final String KEY_PROCESS_ID = "pid";
    public static final String KEY_PROCESS_NAME = "pname";
    public static final String KEY_REGISTERS = "registers";
    public static final String KEY_SIGNAL = "signal";
    public static final String KEY_STACK = "stack";
    public static final String KEY_THREAD_ID = "tid";
    public static final String KEY_THREAD_NAME = "tname";
    public static final String KEY_X_CRASH_ERROR = "xcrash error";
    public static final String KEY_X_CRASH_ERROR_DEBUG = "xcrash error debug";
    public static final String ROOTED = "Rooted";
    public static final String START_TIME = "Start time";
    public static final String TOMBSTONE_MAKER = "Tombstone maker";
    public static final String KEY_CODE = C3387n.m6897a("004a(biba6d");
    private static final Pattern PAT_HEAD_ITEM = Pattern.compile("^(.*):\\s'(.*?)'$");
    private static final Pattern PAT_PROCESS_THREAD = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static final Pattern PAT_PROCESS = Pattern.compile("^pid:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static final Pattern PAT_SIGNAL_CODE = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");
    private static final Pattern PAT_APP_VERSION_PROCESS_NAME = Pattern.compile("^(\\d{20})_(.*)__(.*)$");
    public static final String KEY_MANUFACTURER = "Manuf";
    public static final String KEY_BRAND = "Brd";
    public static final String KEY_BUILD_FINGERPRINT = "Build_f";
    private static final Set<String> KEY_HEAD_ITEMS = new HashSet(Arrays.asList("Tombstone maker", "Crash type", "Start time", "Crash time", "App ID", "App version", "Rooted", "API level", "OS version", "Kernel version", "ABI list", KEY_MANUFACTURER, KEY_BRAND, "Model", KEY_BUILD_FINGERPRINT, "ABI", "Abort message"));
    private static final Set<String> KEY_SECTIONS = new HashSet(Arrays.asList("backtrace", "build id", "stack", "memory map", "logcat", "open files", "java stacktrace", "xcrash error", "xcrash error debug"));
    private static final Set<String> KEY_SINGLE_LINE_SECTIONS = new HashSet(Arrays.asList("foreground"));

    public enum Status {
        UNKNOWN,
        HEAD,
        SECTION
    }

    public static Map<String, String> parse(File file) throws IOException {
        return parse(file.getAbsolutePath(), null);
    }

    private static void putKeyValue(Map<String, String> map, String str, String str2) {
        putKeyValue(map, str, str2, false);
    }

    private static String readLineInBinary(BufferedReader bufferedReader) throws IOException {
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

    /* renamed from: cn.fly.tools.xcrash.TombstoneParser$1 */
    public static /* synthetic */ class C35461 {
        static final /* synthetic */ int[] $SwitchMap$cn$fly$tools$xcrash$TombstoneParser$Status;

        static {
            int[] iArr = new int[Status.values().length];
            $SwitchMap$cn$fly$tools$xcrash$TombstoneParser$Status = iArr;
            try {
                iArr[Status.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$fly$tools$xcrash$TombstoneParser$Status[Status.HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$fly$tools$xcrash$TombstoneParser$Status[Status.SECTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Map<String, String> parse(String str) throws IOException {
        return parse(str, null);
    }

    private static void parseFromLogPath(Map<String, String> map, String str) {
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
                    Matcher matcher = PAT_APP_VERSION_PROCESS_NAME.matcher(strSubstring);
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

    private static void parseFromReader(Map<String, String> map, BufferedReader bufferedReader, boolean z11) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Status status = Status.UNKNOWN;
        String lineInBinary = z11 ? readLineInBinary(bufferedReader) : bufferedReader.readLine();
        int i11 = 1;
        boolean z12 = lineInBinary == null;
        String str = null;
        String str2 = "";
        boolean z13 = false;
        boolean zEquals = false;
        while (!z12) {
            String lineInBinary2 = z11 ? readLineInBinary(bufferedReader) : bufferedReader.readLine();
            boolean z14 = lineInBinary2 == null;
            int i12 = C35461.$SwitchMap$cn$fly$tools$xcrash$TombstoneParser$Status[status.ordinal()];
            if (i12 != i11) {
                if (i12 == 2) {
                    if (lineInBinary.startsWith("pid: ")) {
                        Matcher matcher = PAT_PROCESS_THREAD.matcher(lineInBinary);
                        if (matcher.find() && matcher.groupCount() == 4) {
                            putKeyValue(map, "pid", matcher.group(1));
                            putKeyValue(map, "tid", matcher.group(2));
                            putKeyValue(map, "tname", matcher.group(3));
                            putKeyValue(map, "pname", matcher.group(4));
                        } else {
                            Matcher matcher2 = PAT_PROCESS.matcher(lineInBinary);
                            if (matcher2.find() && matcher2.groupCount() == 2) {
                                putKeyValue(map, "pid", matcher2.group(1));
                                putKeyValue(map, "pname", matcher2.group(2));
                            }
                        }
                    } else if (lineInBinary.startsWith("signal ")) {
                        Matcher matcher3 = PAT_SIGNAL_CODE.matcher(lineInBinary);
                        if (matcher3.find() && matcher3.groupCount() == 3) {
                            putKeyValue(map, "signal", matcher3.group(1));
                            putKeyValue(map, KEY_CODE, matcher3.group(2));
                            putKeyValue(map, "fault addr", matcher3.group(3));
                        }
                    } else {
                        Matcher matcher4 = PAT_HEAD_ITEM.matcher(lineInBinary);
                        if (matcher4.find() && matcher4.groupCount() == 2 && KEY_HEAD_ITEMS.contains(matcher4.group(1))) {
                            putKeyValue(map, matcher4.group(1), matcher4.group(2));
                        }
                    }
                    if (lineInBinary2 != null && (lineInBinary2.startsWith("    r0 ") || lineInBinary2.startsWith("    x0 ") || lineInBinary2.startsWith("    eax ") || lineInBinary2.startsWith("    rax "))) {
                        status = Status.SECTION;
                        str = "registers";
                        str2 = "";
                        z13 = true;
                        zEquals = false;
                    }
                    if (lineInBinary2 == null || lineInBinary2.isEmpty()) {
                        status = Status.UNKNOWN;
                    }
                } else if (i12 == 3) {
                    if (lineInBinary.equals(str2) || z14) {
                        if (KEY_SINGLE_LINE_SECTIONS.contains(str) && sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '\n') {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        putKeyValue(map, str, sb2.toString(), zEquals);
                        sb2.setLength(0);
                        status = Status.UNKNOWN;
                    } else {
                        if (z13) {
                            if (str.equals("java stacktrace") && lineInBinary.startsWith(" ")) {
                                lineInBinary = lineInBinary.trim();
                            } else if (lineInBinary.startsWith("    ")) {
                                lineInBinary = lineInBinary.substring(4);
                            }
                        }
                        sb2.append(lineInBinary);
                        sb2.append('\n');
                    }
                }
            } else if (lineInBinary.equals(C41377k.f150487d)) {
                status = Status.HEAD;
            } else {
                if (lineInBinary.equals("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---")) {
                    status = Status.SECTION;
                    sb2.append(lineInBinary);
                    sb2.append('\n');
                    str2 = C41377k.f150489f;
                    str = "other threads";
                    z13 = false;
                    zEquals = false;
                } else {
                    if (lineInBinary.length() > 1 && lineInBinary.endsWith(Constants.COLON_SEPARATOR)) {
                        status = Status.SECTION;
                        String strSubstring = lineInBinary.substring(0, lineInBinary.length() - 1);
                        if (KEY_SECTIONS.contains(strSubstring)) {
                            z13 = strSubstring.equals("backtrace") || strSubstring.equals("build id") || strSubstring.equals("stack") || strSubstring.equals("memory map") || strSubstring.equals("open files") || strSubstring.equals("java stacktrace") || strSubstring.equals("xcrash error debug");
                            zEquals = strSubstring.equals("xcrash error");
                            str = strSubstring;
                            str2 = "";
                        } else {
                            if (strSubstring.equals(KEY_MEMORY_INFO)) {
                                str = strSubstring;
                            } else if (strSubstring.startsWith("memory near ")) {
                                sb2.append(lineInBinary);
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
                    lineInBinary = lineInBinary2;
                    z12 = z14;
                    i11 = 1;
                }
                lineInBinary = lineInBinary2;
                z12 = z14;
                i11 = 1;
            }
            lineInBinary = lineInBinary2;
            z12 = z14;
            i11 = 1;
        }
    }

    private static void putKeyValue(Map<String, String> map, String str, String str2, boolean z11) {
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

    private TombstoneParser() {
    }

    public static Map<String, String> parse(String str, String str2) throws IOException {
        HashMap map = new HashMap();
        if (str != null) {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            parseFromReader(map, bufferedReader, true);
            bufferedReader.close();
        }
        if (str2 != null) {
            BufferedReader bufferedReader2 = new BufferedReader(new StringReader(str2));
            parseFromReader(map, bufferedReader2, false);
            bufferedReader2.close();
        }
        parseFromLogPath(map, str);
        if (TextUtils.isEmpty((String) map.get("App version"))) {
            String appVersion = XCrash.getAppVersion();
            if (TextUtils.isEmpty(appVersion)) {
                appVersion = C3387n.m6897a("007Gbe+c7cfCc(bideIc");
            }
            map.put("App version", appVersion);
        }
        return map;
    }
}
