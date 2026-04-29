package com.p457uc.crashsdk;

import android.content.pm.PackageInfo;
import android.util.Log;
import android.util.SparseArray;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.android.common.CommonConstants;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.p457uc.crashsdk.export.LogType;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30704b;
import com.p457uc.crashsdk.p458a.C30708f;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.RunnableC30707e;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30702a {

    /* renamed from: a */
    public static String f117386a = "";

    /* renamed from: b */
    public static String f117387b = "";

    /* renamed from: d */
    static final /* synthetic */ boolean f117389d = true;

    /* renamed from: e */
    private static final Map<String, String> f117390e = new HashMap();

    /* renamed from: f */
    private static final List<String> f117391f = new ArrayList();

    /* renamed from: g */
    private static String f117392g = "";

    /* renamed from: h */
    private static String f117393h = null;

    /* renamed from: i */
    private static int f117394i = -1;

    /* renamed from: j */
    private static long f117395j = 0;

    /* renamed from: k */
    private static final HashMap<String, Object[]> f117396k = new HashMap<>();

    /* renamed from: l */
    private static final List<String> f117397l = new ArrayList();

    /* renamed from: m */
    private static int f117398m = 0;

    /* renamed from: n */
    private static int f117399n = 0;

    /* renamed from: o */
    private static int f117400o = 0;

    /* renamed from: p */
    private static int f117401p = 0;

    /* renamed from: q */
    private static final HashMap<String, Object[]> f117402q = new HashMap<>();

    /* renamed from: r */
    private static final List<String> f117403r = new ArrayList();

    /* renamed from: s */
    private static int f117404s = 0;

    /* renamed from: t */
    private static int f117405t = 0;

    /* renamed from: u */
    private static int f117406u = 0;

    /* renamed from: v */
    private static int f117407v = 0;

    /* renamed from: w */
    private static int f117408w = 0;

    /* renamed from: x */
    private static int f117409x = 0;

    /* renamed from: y */
    private static final SparseArray<Object[]> f117410y = new SparseArray<>();

    /* renamed from: z */
    private static final List<Integer> f117411z = new ArrayList();

    /* renamed from: A */
    private static final HashMap<String, Object[]> f117377A = new HashMap<>();

    /* renamed from: B */
    private static final List<String> f117378B = new ArrayList();

    /* renamed from: C */
    private static int f117379C = 0;

    /* renamed from: D */
    private static int f117380D = 0;

    /* renamed from: E */
    private static int f117381E = 0;

    /* renamed from: c */
    static boolean f117388c = false;

    /* renamed from: F */
    private static Runnable f117382F = new RunnableC30707e(201);

    /* renamed from: G */
    private static boolean f117383G = false;

    /* renamed from: H */
    private static boolean f117384H = false;

    /* renamed from: I */
    private static boolean f117385I = false;

    /* renamed from: a */
    public static String m124512a() {
        String str = f117393h;
        return str != null ? str : m124542o() ? f117393h : "";
    }

    /* renamed from: b */
    public static long m124525b() {
        return f117395j;
    }

    /* renamed from: c */
    public static int m124529c() {
        if (f117394i == -1) {
            m124542o();
        }
        return f117394i;
    }

    /* renamed from: f */
    public static byte[] m124533f() {
        return new byte[]{24, ISO7816.SW1_63, InterfaceC3877j.a.f7866x0, 60};
    }

    /* renamed from: o */
    private static boolean m124542o() {
        try {
            PackageInfo packageInfo = C30709g.m124588a().getPackageManager().getPackageInfo(f117386a, 0);
            f117393h = packageInfo.versionName;
            f117395j = packageInfo.lastUpdateTime;
            f117394i = packageInfo.versionCode;
            return true;
        } catch (Throwable th2) {
            C30709g.m124606b(th2);
            return false;
        }
    }

    /* renamed from: b */
    private static StringBuilder m124527b(String str, boolean z11) {
        String strM124749a;
        StringBuilder sb2 = new StringBuilder();
        try {
            Object[] objArr = f117402q.get(str);
            try {
                if (objArr == null) {
                    strM124749a = "Unknown callback: " + str;
                } else {
                    Callable callable = (Callable) objArr[1];
                    strM124749a = callable != null ? (String) callable.call() : C30713d.m124749a(str, z11);
                }
                if (strM124749a != null) {
                    sb2.append(strM124749a);
                }
            } catch (Throwable th2) {
                sb2.append("[DEBUG] Callback occurred new exception:\n");
                sb2.append(Log.getStackTraceString(th2));
            }
        } catch (Throwable th3) {
            C30709g.m124597a(th3);
        }
        try {
            if (sb2.length() == 0) {
                sb2.append("(data is null)\n");
            }
        } catch (Throwable th4) {
            C30709g.m124597a(th4);
        }
        return sb2;
    }

    /* renamed from: d */
    public static void m124531d() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f117390e) {
            try {
                for (String str : f117391f) {
                    String str2 = f117390e.get(str);
                    sb2.append(str);
                    sb2.append(": ");
                    if (str2 != null) {
                        sb2.append(str2);
                    }
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        sb2.append(String.format(Locale.US, "(saved at %s)\n", C30714e.m124870n()));
        C30704b.m124553a(C30711b.m124727h(), sb2.toString());
    }

    /* renamed from: e */
    public static void m124532e() {
        if (!f117389d && !C30711b.f117506d) {
            throw new AssertionError();
        }
        synchronized (f117390e) {
            try {
                for (String str : f117391f) {
                    JNIBridge.nativeAddHeaderInfo(str, f117390e.get(str));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public static void m124534g() {
        if (!f117389d && !C30711b.f117506d) {
            throw new AssertionError();
        }
        synchronized (f117396k) {
            try {
                for (String str : f117397l) {
                    Object[] objArr = f117396k.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddDumpFile(str, (String) objArr[1], ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue(), iIntValue, ((Boolean) objArr[4]).booleanValue());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public static String m124535h() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f117396k) {
            try {
                boolean z11 = true;
                for (String str : f117397l) {
                    if (LogType.isForJava(((Integer) f117396k.get(str)[0]).intValue())) {
                        if (!z11) {
                            sb2.append("`");
                        }
                        sb2.append(str);
                        z11 = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static void m124536i() {
        if (!f117389d && !C30711b.f117506d) {
            throw new AssertionError();
        }
        synchronized (f117402q) {
            try {
                for (String str : f117403r) {
                    Object[] objArr = f117402q.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    if ((1048833 & iIntValue) != 0) {
                        JNIBridge.nativeAddCallbackInfo(str, iIntValue, ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public static String m124537j() {
        String string;
        synchronized (f117402q) {
            StringBuilder sb2 = new StringBuilder();
            List<String> list = f117403r;
            synchronized (list) {
                try {
                    boolean z11 = true;
                    for (String str : list) {
                        if (LogType.isForJava(((Integer) f117402q.get(str)[0]).intValue())) {
                            if (!z11) {
                                sb2.append("`");
                            }
                            sb2.append(str);
                            z11 = false;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            string = sb2.toString();
        }
        return string;
    }

    /* renamed from: k */
    public static void m124538k() {
        if (!f117389d && !C30711b.f117506d) {
            throw new AssertionError();
        }
        synchronized (f117377A) {
            try {
                for (String str : f117378B) {
                    Object[] objArr = f117377A.get(str);
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if ((1048577 & iIntValue2) != 0 && JNIBridge.nativeCreateCachedInfo(str, iIntValue, iIntValue2) != 0) {
                        Iterator it = list.iterator();
                        while (it.hasNext() && JNIBridge.nativeAddCachedInfo(str, (String) it.next())) {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public static String m124539l() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (f117377A) {
            try {
                boolean z11 = true;
                for (String str : f117378B) {
                    if (LogType.isForJava(((Integer) f117377A.get(str)[1]).intValue())) {
                        if (!z11) {
                            sb2.append("`");
                        }
                        sb2.append(str);
                        z11 = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* renamed from: m */
    public static String m124540m() throws Throwable {
        if (!f117383G) {
            String strM124551a = C30704b.m124551a(C30711b.m124732m());
            f117392g = strM124551a;
            f117383G = true;
            if (strM124551a == null) {
                f117392g = "";
            }
        }
        return f117392g;
    }

    /* renamed from: p */
    private static void m124543p() {
        if (!f117385I && C30714e.m124806a()) {
            if (C30711b.f117506d || !C30711b.f117509g) {
                String str = String.format(Locale.US, "%s/%s/%s", C30716g.m124952U(), C30716g.m124953V(), C30716g.m124954W());
                C30703a.m124548b("crashsdk", "UUID: " + C30714e.m124876q());
                C30703a.m124548b("crashsdk", "Version: " + str);
                C30703a.m124548b("crashsdk", "Process Name: " + C30714e.m124858h());
                f117385I = true;
            }
        }
    }

    /* renamed from: n */
    public static void m124541n() {
        m124543p();
        if (f117384H) {
            if (C30711b.f117506d) {
                JNIBridge.set(128, f117392g);
            }
        } else {
            f117384H = true;
            C30708f.m124583a(0, new RunnableC30707e(202));
        }
    }

    /* renamed from: c */
    public static ArrayList<String> m124530c(String str) {
        if (C30709g.m124602a(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";", 20);
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str2 : strArrSplit) {
            if (!C30709g.m124602a(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m124520a(String str, String str2) {
        Map<String, String> map = f117390e;
        synchronized (map) {
            try {
                if (!map.containsKey(str)) {
                    f117391f.add(str);
                }
                map.put(str, str2);
                if (C30711b.f117506d) {
                    JNIBridge.nativeAddHeaderInfo(str, str2);
                }
                C30714e.m124887y();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m124516a(OutputStream outputStream, String str) {
        synchronized (f117390e) {
            try {
                for (String str2 : f117391f) {
                    try {
                        StringBuilder sb2 = new StringBuilder(11);
                        sb2.append(str2);
                        sb2.append(": ");
                        String str3 = f117390e.get(str2);
                        if (str3 != null) {
                            sb2.append(str3);
                        }
                        sb2.append("\n");
                        outputStream.write(sb2.toString().getBytes(str));
                    } catch (Throwable th2) {
                        C30714e.m124803a(th2, outputStream);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: b */
    public static int m124524b(String str, String str2) {
        int iAddType;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str2.length() > 2048) {
            str2 = str2.substring(0, 2048);
        }
        HashMap<String, Object[]> map = f117377A;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr != null) {
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    int iIntValue2 = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (list.size() >= iIntValue) {
                        list.remove(0);
                    }
                    list.add(str2);
                    iAddType = LogType.isForJava(iIntValue2) ? LogType.addType(0, 16) : 0;
                    if (!C30711b.f117506d) {
                        if (LogType.isForNative(iIntValue2)) {
                            iAddType = LogType.addType(iAddType, 1);
                        }
                        if (LogType.isForANR(iIntValue2)) {
                            iAddType = LogType.addType(iAddType, 1048576);
                        }
                    }
                    iAddType = iAddType;
                    iAddType = iIntValue2;
                } else {
                    iAddType = 0;
                }
                if (C30711b.f117506d && JNIBridge.nativeAddCachedInfo(str, str2)) {
                    if (LogType.isForNative(iAddType)) {
                        iAddType = LogType.addType(iAddType, 1);
                    }
                    if (LogType.isForANR(iAddType)) {
                        iAddType = LogType.addType(iAddType, 1048576);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iAddType;
    }

    /* renamed from: a */
    public static int m124511a(String str, String str2, boolean z11, boolean z12, int i11, boolean z13) {
        int iRemoveType;
        int iIntValue;
        if (str == null || str2 == null) {
            return 0;
        }
        if (str.length() > 256) {
            C30703a.m124546a("crashsdk", "addDumpFile: description is too long!", null);
            return 0;
        }
        HashMap<String, Object[]> map = f117396k;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i11);
                } else {
                    iRemoveType = i11;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i12 = f117398m;
                    if (i12 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        f117398m = i12 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i13 = f117399n;
                    if (i13 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        f117399n = i13 + 1;
                    }
                }
                if (LogType.isForUnexp(iRemoveType) && !LogType.isForUnexp(iIntValue)) {
                    int i14 = f117400o;
                    if (i14 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    } else {
                        f117400o = i14 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i15 = f117401p;
                    if (i15 >= 10) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        f117401p = i15 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f117397l.add(str);
                }
                if (C30711b.f117506d && (1048833 & i11) != 0) {
                    int iNativeAddDumpFile = JNIBridge.nativeAddDumpFile(str, str2, z11, z12, i11, z13);
                    if (!LogType.isForNative(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForUnexp(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                    }
                    if (!LogType.isForANR(iNativeAddDumpFile)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), str2, Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13)});
                return iRemoveType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124528b(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        synchronized (f117377A) {
            try {
                for (String str3 : f117378B) {
                    Object[] objArr = f117377A.get(str3);
                    Integer num = (Integer) objArr[0];
                    num.intValue();
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    List list = (List) objArr[2];
                    if (arrayList == null) {
                        if (LogType.isForJava(iIntValue)) {
                            try {
                                outputStream.write(String.format(Locale.US, "%s (%d/%d)\n", str3, Integer.valueOf(list.size()), num).getBytes(str));
                            } catch (Throwable th2) {
                                C30714e.m124803a(th2, outputStream);
                            }
                            try {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    outputStream.write(((String) it.next()).getBytes(str));
                                    outputStream.write("\n".getBytes(str));
                                }
                            } catch (Throwable th3) {
                                C30714e.m124803a(th3, outputStream);
                            }
                            try {
                                outputStream.write("\n".getBytes(str));
                                outputStream.write(str2.getBytes(str));
                            } catch (Throwable th4) {
                                C30714e.m124803a(th4, outputStream);
                            }
                        }
                    } else if (m124522a(arrayList, str3)) {
                    }
                }
                if (arrayList != null && C30714e.m124763F()) {
                    Iterator<String> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String next = it2.next();
                        if (!m124522a(f117378B, next)) {
                            C30714e.m124799a(outputStream, "CUSTOMCACHEDINFO", next);
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #3 {all -> 0x003e, blocks: (B:12:0x0025, B:14:0x002f, B:22:0x004a, B:24:0x0055, B:19:0x0043), top: B:78:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7 A[Catch: all -> 0x00b1, TryCatch #0 {all -> 0x00b1, blocks: (B:36:0x0083, B:38:0x009f, B:40:0x00a8, B:46:0x00b7, B:47:0x00bb, B:48:0x00bd), top: B:72:0x0083 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #0 {all -> 0x00b1, blocks: (B:36:0x0083, B:38:0x009f, B:40:0x00a8, B:46:0x00b7, B:47:0x00bb, B:48:0x00bd), top: B:72:0x0083 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124519a(OutputStream outputStream, String str, ArrayList<String> arrayList) {
        int i11;
        boolean zBooleanValue;
        String str2;
        boolean zBooleanValue2;
        String str3;
        int iM124816b;
        boolean z11 = arrayList == null;
        boolean zM124763F = C30714e.m124763F();
        synchronized (f117396k) {
            try {
                int i12 = 0;
                for (String str4 : f117397l) {
                    try {
                        Object[] objArr = f117396k.get(str4);
                        if (arrayList == null) {
                            if (LogType.isForJava(((Integer) objArr[0]).intValue())) {
                                if (!((Boolean) objArr[3]).booleanValue()) {
                                    try {
                                        outputStream.write((str4 + "\n").getBytes(str));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        C30714e.m124803a(th, outputStream);
                                    }
                                }
                                i11 = i12 <= 153600 ? 153600 : i12;
                                try {
                                    int iMin = Math.min(CommonConstants.IMAGE_BUFFER_SIZE, 153600 - i11);
                                    zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                                    str2 = (String) objArr[1];
                                    zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                                    if (zM124763F || str2.startsWith("/proc/")) {
                                        str3 = str2;
                                        if (!zBooleanValue) {
                                            iM124816b = C30714e.m124784a(outputStream, str3, iMin);
                                        } else {
                                            iM124816b = C30714e.m124816b(outputStream, str3, iMin);
                                        }
                                        i11 += iM124816b;
                                    } else {
                                        str3 = str2;
                                        C30714e.m124800a(outputStream, "FILE", str3, iMin, zBooleanValue, zBooleanValue2);
                                    }
                                    i12 = i11;
                                    if (!zBooleanValue2 && z11 && !zM124763F) {
                                        File file = new File(str3);
                                        if (file.exists()) {
                                            file.delete();
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i12 = i11;
                                    C30714e.m124803a(th, outputStream);
                                }
                            }
                        } else if (m124522a(arrayList, str4)) {
                            if (!((Boolean) objArr[3]).booleanValue()) {
                            }
                            if (i12 <= 153600) {
                            }
                            int iMin2 = Math.min(CommonConstants.IMAGE_BUFFER_SIZE, 153600 - i11);
                            zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                            str2 = (String) objArr[1];
                            zBooleanValue2 = ((Boolean) objArr[4]).booleanValue();
                            if (zM124763F) {
                                str3 = str2;
                                if (!zBooleanValue) {
                                }
                                i11 += iM124816b;
                                i12 = i11;
                                if (!zBooleanValue2) {
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                if (arrayList != null && zM124763F) {
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (!m124522a(f117397l, next)) {
                            C30714e.m124799a(outputStream, "CUSTOMDUMPFILE", next);
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: b */
    public static String m124526b(String str) {
        StringBuilder sb2 = new StringBuilder();
        HashMap<String, Object[]> map = f117377A;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                Integer num = (Integer) objArr[0];
                num.intValue();
                List list = (List) objArr[2];
                sb2.append(String.format(Locale.US, "%s (%d/%d)\n", str, Integer.valueOf(list.size()), num));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb2.append((String) it.next());
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m124513a(String str) {
        HashMap<String, Object[]> map = f117396k;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                if (objArr == null) {
                    return null;
                }
                return String.format(Locale.US, "%s%s%d%d", (String) objArr[1], "`", Integer.valueOf(((Boolean) objArr[2]).booleanValue() ? 1 : 0), Integer.valueOf(((Boolean) objArr[3]).booleanValue() ? 1 : 0));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static boolean m124522a(List<String> list, String str) {
        if (C30709g.m124602a(str)) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0099 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:7:0x000d, B:9:0x0013, B:11:0x0027, B:16:0x002e, B:18:0x0038, B:20:0x003e, B:31:0x0058, B:25:0x0049, B:28:0x004e, B:32:0x005f, B:29:0x0052, B:33:0x0062, B:35:0x0069, B:37:0x006f, B:52:0x0099, B:54:0x00a0, B:56:0x00a8, B:58:0x00ae, B:60:0x00b2, B:62:0x00b8, B:63:0x00bc, B:65:0x00c6, B:67:0x00cc, B:69:0x00d0, B:71:0x00d6, B:72:0x00da, B:74:0x00e0, B:77:0x00e4, B:78:0x00e9, B:80:0x00ed, B:82:0x00f3, B:84:0x00ff, B:86:0x0105, B:88:0x010c, B:89:0x0111, B:91:0x0117, B:93:0x011d, B:94:0x0122, B:96:0x0128, B:98:0x012e, B:100:0x0136, B:101:0x0151, B:43:0x007b, B:46:0x0080, B:47:0x008a, B:50:0x0091), top: B:105:0x000d }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m124510a(String str, int i11, Callable<String> callable, long j11, int i12) {
        int iRemoveType;
        int iIntValue;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i13;
        boolean z15;
        if (str == null) {
            return 0;
        }
        HashMap<String, Object[]> map = f117402q;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[0]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i11);
                    if (iIntValue == iRemoveType) {
                        return iIntValue;
                    }
                } else {
                    iRemoveType = i11;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i14 = f117404s;
                    if (i14 < 8) {
                        if (j11 != 0) {
                            int i15 = f117408w;
                            if (i15 < 6) {
                                f117408w = i15 + 1;
                                f117404s = i14 + 1;
                            }
                        } else if (i14 - f117408w < 6) {
                            f117404s = i14 + 1;
                        }
                    }
                    iRemoveType = LogType.removeType(iRemoveType, 16);
                }
                if (!LogType.isForNative(iRemoveType) || LogType.isForNative(iIntValue)) {
                    z11 = false;
                    z12 = false;
                } else {
                    int i16 = f117405t;
                    if (i16 < 6) {
                        if (j11 != 0) {
                            int i17 = f117409x;
                            if (i17 < 4) {
                                f117409x = i17 + 1;
                                f117405t = i16 + 1;
                                z15 = false;
                                z11 = true;
                                z12 = true;
                                if (z15) {
                                    iRemoveType = LogType.removeType(iRemoveType, 1);
                                }
                            }
                        } else if (i16 - f117409x < 4) {
                            f117405t = i16 + 1;
                            z15 = false;
                            z11 = true;
                            z12 = false;
                            if (z15) {
                            }
                        }
                        z15 = true;
                        z11 = false;
                        z12 = false;
                        if (z15) {
                        }
                    } else {
                        z15 = true;
                        z11 = false;
                        z12 = false;
                        if (z15) {
                        }
                    }
                }
                if (!LogType.isForANR(iRemoveType) || LogType.isForANR(iIntValue)) {
                    z13 = false;
                } else {
                    int i18 = f117407v;
                    if (i18 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        z13 = false;
                    } else {
                        f117407v = i18 + 1;
                        z13 = true;
                    }
                }
                if (!LogType.isForUnexp(iRemoveType) || LogType.isForUnexp(iIntValue)) {
                    z14 = false;
                } else {
                    int i19 = f117406u;
                    if (i19 >= 6) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        z14 = false;
                    } else {
                        f117406u = i19 + 1;
                        z14 = true;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f117403r.add(str);
                }
                if (!C30711b.f117506d || (1048833 & i11) == 0) {
                    i13 = i12;
                } else {
                    i13 = i12;
                    int iNativeAddCallbackInfo = JNIBridge.nativeAddCallbackInfo(str, i11, j11, i13);
                    if (!LogType.isForNative(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                        if (z11) {
                            f117405t--;
                        }
                        if (z12) {
                            f117409x--;
                        }
                    }
                    if (!LogType.isForANR(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                        if (z13) {
                            f117407v--;
                        }
                    }
                    if (!LogType.isForUnexp(iNativeAddCallbackInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 256);
                        if (z14) {
                            f117406u--;
                        }
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(iRemoveType), callable, Long.valueOf(j11), Integer.valueOf(i13)});
                return iRemoveType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:7|(2:52|8)|(3:60|10|(4:57|12|65|61)(4:56|18|(1:20)(1:21)|(1:26)(1:25)))(3:55|15|(4:58|17|62|61)(5:59|18|(0)(0)|(2:23|26)(0)|61))|48|29|63|61|5) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        com.p457uc.crashsdk.C30714e.m124803a(r2, r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x0060, B:23:0x0078, B:25:0x007e, B:26:0x0086, B:21:0x006e, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e A[Catch: all -> 0x002f, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x0060, B:23:0x0078, B:25:0x007e, B:26:0x0086, B:21:0x006e, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:8:0x0015, B:10:0x0028, B:18:0x0038, B:20:0x0060, B:23:0x0078, B:25:0x007e, B:26:0x0086, B:21:0x006e, B:15:0x0031), top: B:52:0x0015, outer: #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124518a(OutputStream outputStream, String str, String str2, ArrayList<String> arrayList) {
        Object[] objArr;
        int iIntValue;
        long jLongValue;
        String string;
        synchronized (f117402q) {
            try {
                for (String str3 : f117403r) {
                    try {
                        objArr = f117402q.get(str3);
                        iIntValue = ((Integer) objArr[0]).intValue();
                    } catch (Throwable th2) {
                        C30714e.m124803a(th2, outputStream);
                    }
                    if (arrayList == null) {
                        if (LogType.isForJava(iIntValue)) {
                            outputStream.write((str3 + "\n").getBytes(str));
                            jLongValue = ((Long) objArr[2]).longValue();
                            if (jLongValue == 0) {
                                string = JNIBridge.nativeGetCallbackInfo(str3, jLongValue, ((Integer) objArr[3]).intValue(), false);
                            } else {
                                string = m124527b(str3, false).toString();
                            }
                            if (string == null && string.length() > 0) {
                                outputStream.write(string.getBytes(str));
                            } else {
                                outputStream.write("(data is null)\n".getBytes(str));
                            }
                        }
                    } else if (m124522a(arrayList, str3)) {
                        outputStream.write((str3 + "\n").getBytes(str));
                        jLongValue = ((Long) objArr[2]).longValue();
                        if (jLongValue == 0) {
                        }
                        if (string == null) {
                            outputStream.write("(data is null)\n".getBytes(str));
                        }
                    }
                    outputStream.write("\n".getBytes(str));
                    outputStream.write(str2.getBytes(str));
                }
                if (arrayList != null && C30714e.m124763F()) {
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (!m124522a(f117403r, next)) {
                            C30714e.m124799a(outputStream, "CUSTOMCALLBACKINFO", next);
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public static String m124514a(String str, boolean z11) {
        String string;
        HashMap<String, Object[]> map = f117402q;
        synchronized (map) {
            try {
                Object[] objArr = map.get(str);
                long jLongValue = ((Long) objArr[2]).longValue();
                if (jLongValue != 0) {
                    string = JNIBridge.nativeGetCallbackInfo(str, jLongValue, ((Integer) objArr[3]).intValue(), z11);
                } else {
                    string = m124527b(str, z11).toString();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return string;
    }

    /* renamed from: a */
    private static boolean m124521a(String str, Thread thread) {
        if (thread == null) {
            return false;
        }
        SparseArray<Object[]> sparseArray = f117410y;
        synchronized (sparseArray) {
            try {
                int id2 = (int) thread.getId();
                if (sparseArray.get(id2) == null) {
                    f117411z.add(Integer.valueOf(id2));
                }
                sparseArray.put(id2, new Object[]{new WeakReference(thread), str});
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0 A[Catch: all -> 0x00db, TryCatch #5 {all -> 0x00db, blocks: (B:36:0x00c9, B:38:0x00d0, B:41:0x00dd, B:43:0x00e2, B:45:0x00e6, B:46:0x00f0), top: B:74:0x00c9, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2 A[Catch: all -> 0x00db, TryCatch #5 {all -> 0x00db, blocks: (B:36:0x00c9, B:38:0x00d0, B:41:0x00dd, B:43:0x00e2, B:45:0x00e6, B:46:0x00f0), top: B:74:0x00c9, outer: #7 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124517a(OutputStream outputStream, String str, String str2) {
        Thread thread;
        String str3;
        StackTraceElement[] stackTrace;
        int length;
        int i11;
        Object[] objArr;
        synchronized (f117410y) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                for (Integer num : f117411z) {
                    int iIntValue = num.intValue();
                    String str4 = null;
                    try {
                        objArr = f117410y.get(iIntValue);
                    } catch (Throwable th2) {
                        th = th2;
                        thread = null;
                    }
                    if (objArr != null) {
                        thread = (Thread) ((WeakReference) objArr[0]).get();
                        try {
                            str3 = (String) objArr[1];
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        if (thread == null) {
                            try {
                                C30703a.m124547b("Thread (" + str3 + ", " + iIntValue + ") has exited!");
                            } catch (Throwable th4) {
                                th = th4;
                                str4 = str3;
                                C30714e.m124803a(th, outputStream);
                                str3 = str4;
                                try {
                                    Locale locale = Locale.US;
                                    outputStream.write(String.format(locale, "Thread Name: '%s'\n", str3).getBytes(str));
                                    outputStream.write(String.format(locale, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), !thread.isDaemon() ? " daemon" : "", Integer.valueOf(thread.getPriority()), num, thread.getState().toString()).getBytes(str));
                                } catch (Throwable th5) {
                                    C30714e.m124803a(th5, outputStream);
                                }
                                try {
                                    stackTrace = thread.getStackTrace();
                                    if (stackTrace.length == 0) {
                                    }
                                    length = stackTrace.length;
                                    i11 = 0;
                                    boolean z11 = true;
                                    while (i11 < length) {
                                    }
                                } catch (Throwable th6) {
                                    C30714e.m124803a(th6, outputStream);
                                }
                                try {
                                    outputStream.write("\n".getBytes(str));
                                    try {
                                        outputStream.write(str2.getBytes(str));
                                    } catch (Throwable th7) {
                                        th = th7;
                                        C30714e.m124803a(th, outputStream);
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                }
                            }
                        } else if (threadCurrentThread != thread) {
                            Locale locale2 = Locale.US;
                            outputStream.write(String.format(locale2, "Thread Name: '%s'\n", str3).getBytes(str));
                            outputStream.write(String.format(locale2, "\"%s\"%s prio=%d tid=%d %s\n", thread.getName(), !thread.isDaemon() ? " daemon" : "", Integer.valueOf(thread.getPriority()), num, thread.getState().toString()).getBytes(str));
                            stackTrace = thread.getStackTrace();
                            if (stackTrace.length == 0) {
                                outputStream.write("  (no stack frames)".getBytes(str));
                            }
                            length = stackTrace.length;
                            i11 = 0;
                            boolean z112 = true;
                            while (i11 < length) {
                                StackTraceElement stackTraceElement = stackTrace[i11];
                                if (!z112) {
                                    outputStream.write("\n".getBytes(str));
                                }
                                outputStream.write(String.format(Locale.US, "  at %s", stackTraceElement.toString()).getBytes(str));
                                i11++;
                                z112 = false;
                            }
                            outputStream.write("\n".getBytes(str));
                            outputStream.write(str2.getBytes(str));
                        }
                    }
                }
            } catch (Throwable th9) {
                throw th9;
            }
        }
    }

    /* renamed from: a */
    public static int m124509a(String str, int i11, int i12) {
        int iRemoveType;
        int iIntValue;
        if (str == null || i11 <= 0) {
            return 0;
        }
        if (i11 > 1500) {
            C30703a.m124546a("crashsdk", "createCachedInfo: capacity is too large!", null);
            return 0;
        }
        HashMap<String, Object[]> map = f117377A;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    iIntValue = ((Integer) map.get(str)[1]).intValue();
                    iRemoveType = LogType.addType(iIntValue, i12);
                } else {
                    iRemoveType = i12;
                    iIntValue = 0;
                }
                if (LogType.isForJava(iRemoveType) && !LogType.isForJava(iIntValue)) {
                    int i13 = f117379C;
                    if (i13 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 16);
                    } else {
                        f117379C = i13 + 1;
                    }
                }
                if (LogType.isForNative(iRemoveType) && !LogType.isForNative(iIntValue)) {
                    int i14 = f117380D;
                    if (i14 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    } else {
                        f117380D = i14 + 1;
                    }
                }
                if (LogType.isForANR(iRemoveType) && !LogType.isForANR(iIntValue)) {
                    int i15 = f117381E;
                    if (i15 >= 8) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    } else {
                        f117381E = i15 + 1;
                    }
                }
                if ((1048849 & iRemoveType) == 0) {
                    return iRemoveType;
                }
                if (iIntValue == 0) {
                    f117378B.add(str);
                }
                if (C30711b.f117506d && (i12 & 1048577) != 0) {
                    int iNativeCreateCachedInfo = JNIBridge.nativeCreateCachedInfo(str, i11, iRemoveType);
                    if (!LogType.isForNative(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1);
                    }
                    if (!LogType.isForANR(iNativeCreateCachedInfo)) {
                        iRemoveType = LogType.removeType(iRemoveType, 1048576);
                    }
                }
                map.put(str, new Object[]{Integer.valueOf(i11), Integer.valueOf(iRemoveType), new ArrayList()});
                return iRemoveType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* renamed from: a */
    public static int m124508a(int i11, String str) {
        ?? r02;
        if (C30709g.m124602a(str)) {
            str = Thread.currentThread().getName();
        }
        if (!LogType.isForNative(i11) && !LogType.isForANR(i11)) {
            r02 = 0;
        } else if (C30711b.f117506d) {
            synchronized (f117410y) {
                JNIBridge.nativeCmd(4, i11, str, null);
            }
            boolean zIsForNative = LogType.isForNative(i11);
            r02 = zIsForNative;
            if (LogType.isForANR(i11)) {
                r02 = (zIsForNative ? 1 : 0) | 1048576;
            }
        } else {
            C30703a.m124546a("crashsdk", "crashsdk so has not loaded!", null);
            r02 = 0;
        }
        if (!LogType.isForJava(i11)) {
            return r02;
        }
        m124521a(str, Thread.currentThread());
        return r02 | 16;
    }

    /* renamed from: a */
    public static boolean m124523a(boolean z11) {
        int iM124939H;
        if (!C30711b.f117505c) {
            C30703a.m124545a("crashsdk", "Unexp log not enabled, skip update unexp info!");
            return false;
        }
        if (C30714e.m124763F() || C30711b.m124684L()) {
            return false;
        }
        if (z11) {
            C30708f.m124582a(f117382F);
            iM124939H = 0;
        } else {
            if (!C30711b.m124674B()) {
                C30703a.m124545a("crashsdk", "Stop update unexp info in background!");
                return false;
            }
            if (C30716g.m124939H() <= 0) {
                return false;
            }
            if (C30708f.m124586b(f117382F)) {
                return true;
            }
            iM124939H = C30716g.m124939H() * 1000;
        }
        C30708f.m124584a(0, f117382F, iM124939H);
        return true;
    }

    /* renamed from: a */
    public static void m124515a(int i11) {
        if (i11 == 201) {
            C30703a.m124545a("crashsdk", "Begin update info ...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (C30711b.f117506d && f117388c) {
                JNIBridge.nativeCmd(11, C30716g.m124939H(), String.valueOf(C30716g.m124940I()), null);
            }
            C30703a.m124545a("crashsdk", "Update info took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            m124523a(false);
            return;
        }
        if (i11 != 202) {
            if (!f117389d) {
                throw new AssertionError();
            }
            return;
        }
        m124543p();
        Locale locale = Locale.US;
        String str = String.format(locale, "%s/%s/%s", C30716g.m124952U(), C30716g.m124953V(), C30716g.m124954W());
        f117392g = m124540m();
        if (C30711b.f117506d) {
            JNIBridge.set(128, f117392g);
        }
        boolean zEquals = str.equals(f117392g);
        if (!zEquals) {
            C30704b.m124553a(C30711b.m124732m(), str);
        }
        if (zEquals || !C30716g.m124994v()) {
            return;
        }
        C30703a.m124545a("crashsdk", String.format(locale, "Is new version ('%s' -> '%s'), deleting old stats data!", f117392g, str));
        C30711b.m124741v();
    }
}
