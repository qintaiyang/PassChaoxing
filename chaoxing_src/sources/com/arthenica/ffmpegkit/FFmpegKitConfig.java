package com.arthenica.ffmpegkit;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.SparseArray;
import com.alibaba.android.arouter.utils.C3734b;
import com.fanzhou.document.SpeechInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FFmpegKitConfig {

    /* renamed from: a */
    public static final String f9825a = "ffmpeg-kit";

    /* renamed from: b */
    public static final String f9826b = "fk_pipe_";

    /* renamed from: c */
    public static final AtomicInteger f9827c;

    /* renamed from: d */
    public static Level f9828d;

    /* renamed from: e */
    public static int f9829e;

    /* renamed from: f */
    public static final Map<Long, InterfaceC4565x> f9830f;

    /* renamed from: g */
    public static final List<InterfaceC4565x> f9831g;

    /* renamed from: h */
    public static final Object f9832h;

    /* renamed from: i */
    public static int f9833i;

    /* renamed from: j */
    public static ExecutorService f9834j;

    /* renamed from: k */
    public static InterfaceC4557o f9835k;

    /* renamed from: l */
    public static InterfaceC4567z f9836l;

    /* renamed from: m */
    public static InterfaceC4552j f9837m;

    /* renamed from: n */
    public static InterfaceC4555m f9838n;

    /* renamed from: o */
    public static InterfaceC4561t f9839o;

    /* renamed from: p */
    public static final SparseArray<C4540b> f9840p;

    /* renamed from: q */
    public static final SparseArray<C4540b> f9841q;

    /* renamed from: r */
    public static LogRedirectionStrategy f9842r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.arthenica.ffmpegkit.FFmpegKitConfig$b */
    public static class C4540b {

        /* renamed from: a */
        public final Integer f9845a;

        /* renamed from: b */
        public final Uri f9846b;

        /* renamed from: c */
        public final String f9847c;

        /* renamed from: d */
        public final ContentResolver f9848d;

        /* renamed from: e */
        public ParcelFileDescriptor f9849e;

        /* renamed from: a */
        public ContentResolver m12149a() {
            return this.f9848d;
        }

        /* renamed from: b */
        public String m12150b() {
            return this.f9847c;
        }

        /* renamed from: c */
        public ParcelFileDescriptor m12151c() {
            return this.f9849e;
        }

        /* renamed from: d */
        public Integer m12152d() {
            return this.f9845a;
        }

        /* renamed from: e */
        public Uri m12153e() {
            return this.f9846b;
        }

        /* renamed from: f */
        public void m12154f(ParcelFileDescriptor parcelFileDescriptor) {
            this.f9849e = parcelFileDescriptor;
        }

        public C4540b(Integer num, Uri uri, String str, ContentResolver contentResolver) {
            this.f9845a = num;
            this.f9846b = uri;
            this.f9847c = str;
            this.f9848d = contentResolver;
        }
    }

    private static native void disableNativeRedirection();

    private static native void enableNativeRedirection();

    private static native String getNativeBuildDate();

    private static native String getNativeFFmpegVersion();

    public static native int getNativeLogLevel();

    private static native String getNativeVersion();

    private static native void ignoreNativeSignal(int i11);

    public static native int messagesInTransmit(long j11);

    public static native void nativeFFmpegCancel(long j11);

    private static native int nativeFFmpegExecute(long j11, String[] strArr);

    public static native int nativeFFprobeExecute(long j11, String[] strArr);

    private static native int registerNewNativeFFmpegPipe(String str);

    private static native int setNativeEnvironmentVariable(String str, String str2);

    private static native void setNativeLogLevel(int i11);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.arthenica.ffmpegkit.FFmpegKitConfig$a */
    public static /* synthetic */ class C4539a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9843a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f9844b;

        static {
            int[] iArr = new int[Level.values().length];
            f9844b = iArr;
            try {
                iArr[Level.AV_LOG_QUIET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9844b[Level.AV_LOG_TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9844b[Level.AV_LOG_DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9844b[Level.AV_LOG_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9844b[Level.AV_LOG_WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9844b[Level.AV_LOG_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9844b[Level.AV_LOG_FATAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9844b[Level.AV_LOG_PANIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9844b[Level.AV_LOG_STDERR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9844b[Level.AV_LOG_VERBOSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[LogRedirectionStrategy.values().length];
            f9843a = iArr2;
            try {
                iArr2[LogRedirectionStrategy.NEVER_PRINT_LOGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9843a[LogRedirectionStrategy.PRINT_LOGS_WHEN_GLOBAL_CALLBACK_NOT_DEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9843a[LogRedirectionStrategy.PRINT_LOGS_WHEN_SESSION_CALLBACK_NOT_DEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9843a[LogRedirectionStrategy.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9843a[LogRedirectionStrategy.ALWAYS_PRINT_LOGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    static {
        C2858a.m3146A("com.arthenica");
        Log.i(f9825a, "Loading ffmpeg-kit.");
        C4562u.m12305h(C4562u.m12304g());
        Log.i(f9825a, String.format("Loaded ffmpeg-kit-%s-%s-%s-%s.", C4562u.m12311n(), C4562u.m12301d(), C4562u.m12312o(), C4562u.m12302e()));
        f9827c = new AtomicInteger(1);
        f9828d = Level.from(C4562u.m12309l());
        f9833i = 10;
        f9834j = Executors.newFixedThreadPool(10);
        f9829e = 10;
        f9830f = new LinkedHashMap<Long, InterfaceC4565x>() { // from class: com.arthenica.ffmpegkit.FFmpegKitConfig.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Long, InterfaceC4565x> entry) {
                if (size() > FFmpegKitConfig.f9829e) {
                    return true;
                }
                return false;
            }
        };
        f9831g = new LinkedList();
        f9832h = new Object();
        f9835k = null;
        f9836l = null;
        f9837m = null;
        f9838n = null;
        f9839o = null;
        f9840p = new SparseArray<>();
        f9841q = new SparseArray<>();
        f9842r = LogRedirectionStrategy.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED;
        C4562u.m12298a();
    }

    /* renamed from: B */
    public static InterfaceC4555m m12091B() {
        return f9838n;
    }

    /* renamed from: C */
    public static List<C4554l> m12092C() {
        LinkedList linkedList = new LinkedList();
        synchronized (f9832h) {
            try {
                for (InterfaceC4565x interfaceC4565x : f9831g) {
                    if (interfaceC4565x.mo12234g()) {
                        linkedList.add((C4554l) interfaceC4565x);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return linkedList;
    }

    /* renamed from: D */
    public static InterfaceC4565x m12093D() {
        synchronized (f9832h) {
            try {
                for (int size = f9831g.size() - 1; size >= 0; size--) {
                    InterfaceC4565x interfaceC4565x = f9831g.get(size);
                    if (interfaceC4565x.getState() == SessionState.COMPLETED) {
                        return interfaceC4565x;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: E */
    public static InterfaceC4565x m12094E() {
        synchronized (f9832h) {
            try {
                List<InterfaceC4565x> list = f9831g;
                if (list.size() <= 0) {
                    return null;
                }
                return list.get(list.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: F */
    public static Level m12095F() {
        return f9828d;
    }

    /* renamed from: G */
    public static LogRedirectionStrategy m12096G() {
        return f9842r;
    }

    /* renamed from: I */
    public static InterfaceC4561t m12098I() {
        return f9839o;
    }

    /* renamed from: J */
    public static List<C4560s> m12099J() {
        LinkedList linkedList = new LinkedList();
        synchronized (f9832h) {
            try {
                for (InterfaceC4565x interfaceC4565x : f9831g) {
                    if (interfaceC4565x.mo12235i()) {
                        linkedList.add((C4560s) interfaceC4565x);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return linkedList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m12100K(Context context, Uri uri, String str) throws Throwable {
        Uri uri2;
        String string;
        try {
            uri2 = uri;
        } catch (Throwable th2) {
            th = th2;
            uri2 = uri;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("_display_name")) : "unknown";
                } finally {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            int andIncrement = f9827c.getAndIncrement();
            f9840p.put(andIncrement, new C4540b(Integer.valueOf(andIncrement), uri2, str, context.getContentResolver()));
            return "saf:" + andIncrement + C3734b.f7400h + m12142t(string);
        } catch (Throwable th3) {
            th = th3;
            Throwable th4 = th;
            Log.e(f9825a, String.format("Failed to get %s column for %s.%s", "_display_name", uri2.toString(), C2858a.m3166l(th4)));
            throw th4;
        }
    }

    /* renamed from: L */
    public static String m12101L(Context context, Uri uri) {
        return m12100K(context, uri, "r");
    }

    /* renamed from: M */
    public static String m12102M(Context context, Uri uri) {
        return m12100K(context, uri, SpeechInfo.WORD);
    }

    /* renamed from: N */
    public static InterfaceC4565x m12103N(long j11) {
        InterfaceC4565x interfaceC4565x;
        synchronized (f9832h) {
            interfaceC4565x = f9830f.get(Long.valueOf(j11));
        }
        return interfaceC4565x;
    }

    /* renamed from: O */
    public static int m12104O() {
        return f9829e;
    }

    /* renamed from: P */
    public static List<InterfaceC4565x> m12105P() {
        LinkedList linkedList;
        synchronized (f9832h) {
            linkedList = new LinkedList(f9831g);
        }
        return linkedList;
    }

    /* renamed from: Q */
    public static List<InterfaceC4565x> m12106Q(SessionState sessionState) {
        LinkedList linkedList = new LinkedList();
        synchronized (f9832h) {
            try {
                for (InterfaceC4565x interfaceC4565x : f9831g) {
                    if (interfaceC4565x.getState() == sessionState) {
                        linkedList.add(interfaceC4565x);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return linkedList;
    }

    /* renamed from: R */
    public static List<String> m12107R(Context context) {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList.addAll(C4548f.m12199a(context));
        }
        return arrayList;
    }

    /* renamed from: V */
    public static String[] m12111V(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (i11 < str.length()) {
            Character chValueOf = i11 > 0 ? Character.valueOf(str.charAt(i11 - 1)) : null;
            char cCharAt = str.charAt(i11);
            if (cCharAt == ' ') {
                if (z11 || z12) {
                    sb2.append(cCharAt);
                } else if (sb2.length() > 0) {
                    arrayList.add(sb2.toString());
                    sb2 = new StringBuilder();
                }
            } else if (cCharAt != '\'' || (chValueOf != null && chValueOf.charValue() == '\\')) {
                if (cCharAt != '\"' || (chValueOf != null && chValueOf.charValue() == '\\')) {
                    sb2.append(cCharAt);
                } else if (z12) {
                    z12 = false;
                } else if (z11) {
                    sb2.append(cCharAt);
                } else {
                    z12 = true;
                }
            } else if (z11) {
                z11 = false;
            } else if (z12) {
                sb2.append(cCharAt);
            } else {
                z11 = true;
            }
            i11++;
        }
        if (sb2.length() > 0) {
            arrayList.add(sb2.toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: Z */
    public static void m12115Z(int i11) {
        if (i11 > 0) {
            f9833i = i11;
            ExecutorService executorService = f9834j;
            f9834j = Executors.newFixedThreadPool(i11);
            executorService.shutdown();
        }
    }

    /* renamed from: b */
    public static void m12118b(InterfaceC4565x interfaceC4565x) {
        synchronized (f9832h) {
            try {
                Map<Long, InterfaceC4565x> map = f9830f;
                if (!map.containsKey(Long.valueOf(interfaceC4565x.getSessionId()))) {
                    map.put(Long.valueOf(interfaceC4565x.getSessionId()), interfaceC4565x);
                    f9831g.add(interfaceC4565x);
                    m12134l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public static String m12120c(String[] strArr) {
        if (strArr == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (i11 > 0) {
                sb2.append(" ");
            }
            sb2.append(strArr[i11]);
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static void m12122d(C4551i c4551i) {
        c4551i.m12174w(f9834j.submit(new RunnableC4544b(c4551i)));
    }

    /* renamed from: d0 */
    public static int m12123d0(String str) {
        return setNativeEnvironmentVariable("FONTCONFIG_PATH", str);
    }

    /* renamed from: e */
    public static void m12124e(C4551i c4551i, ExecutorService executorService) {
        c4551i.m12174w(executorService.submit(new RunnableC4544b(c4551i)));
    }

    /* renamed from: e0 */
    public static void m12125e0(Level level) {
        if (level != null) {
            f9828d = level;
            setNativeLogLevel(level.getValue());
        }
    }

    /* renamed from: f */
    public static void m12126f(C4554l c4554l) {
        c4554l.m12174w(f9834j.submit(new RunnableC4545c(c4554l)));
    }

    /* renamed from: f0 */
    public static void m12127f0(LogRedirectionStrategy logRedirectionStrategy) {
        f9842r = logRedirectionStrategy;
    }

    /* renamed from: g */
    public static void m12128g(C4554l c4554l, ExecutorService executorService) {
        c4554l.m12174w(executorService.submit(new RunnableC4545c(c4554l)));
    }

    /* renamed from: g0 */
    public static void m12129g0(int i11) {
        if (i11 >= 1000) {
            throw new IllegalArgumentException("Session history size must not exceed the hard limit!");
        }
        if (i11 > 0) {
            f9829e = i11;
            m12134l();
        }
    }

    /* renamed from: h */
    public static void m12130h(C4560s c4560s, int i11) {
        c4560s.m12174w(f9834j.submit(new RunnableC4546d(c4560s, Integer.valueOf(i11))));
    }

    /* renamed from: i */
    public static void m12131i(C4560s c4560s, ExecutorService executorService, int i11) {
        c4560s.m12174w(executorService.submit(new RunnableC4546d(c4560s, Integer.valueOf(i11))));
    }

    /* renamed from: j */
    public static void m12132j() {
        synchronized (f9832h) {
            f9831g.clear();
            f9830f.clear();
        }
    }

    /* renamed from: k */
    public static void m12133k(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: l */
    public static void m12134l() {
        while (true) {
            List<InterfaceC4565x> list = f9831g;
            if (list.size() <= f9829e) {
                return;
            }
            try {
                InterfaceC4565x interfaceC4565xRemove = list.remove(0);
                if (interfaceC4565xRemove != null) {
                    f9830f.remove(Long.valueOf(interfaceC4565xRemove.getSessionId()));
                }
            } catch (IndexOutOfBoundsException unused) {
            }
        }
    }

    /* renamed from: n */
    public static void m12136n(InterfaceC4552j interfaceC4552j) {
        f9837m = interfaceC4552j;
    }

    /* renamed from: o */
    public static void m12137o(InterfaceC4555m interfaceC4555m) {
        f9838n = interfaceC4555m;
    }

    /* renamed from: p */
    public static void m12138p(InterfaceC4557o interfaceC4557o) {
        f9835k = interfaceC4557o;
    }

    /* renamed from: q */
    public static void m12139q(InterfaceC4561t interfaceC4561t) {
        f9839o = interfaceC4561t;
    }

    /* renamed from: s */
    public static void m12141s(InterfaceC4567z interfaceC4567z) {
        f9836l = interfaceC4567z;
    }

    private static int safClose(int i11) {
        try {
            SparseArray<C4540b> sparseArray = f9841q;
            C4540b c4540b = sparseArray.get(i11);
            if (c4540b != null) {
                ParcelFileDescriptor parcelFileDescriptorM12151c = c4540b.m12151c();
                if (parcelFileDescriptorM12151c != null) {
                    sparseArray.delete(i11);
                    f9840p.delete(c4540b.m12152d().intValue());
                    parcelFileDescriptorM12151c.close();
                    return 1;
                }
                Log.e(f9825a, String.format("ParcelFileDescriptor for SAF fd %d not found.", Integer.valueOf(i11)));
            } else {
                Log.e(f9825a, String.format("SAF fd %d not found.", Integer.valueOf(i11)));
            }
        } catch (Throwable th2) {
            Log.e(f9825a, String.format("Failed to close SAF fd: %d.%s", Integer.valueOf(i11), C2858a.m3166l(th2)));
        }
        return 0;
    }

    private static int safOpen(int i11) {
        C4540b c4540b;
        try {
            c4540b = f9840p.get(i11);
        } catch (Throwable th2) {
            Log.e(f9825a, String.format("Failed to open SAF id: %d.%s", Integer.valueOf(i11), C2858a.m3166l(th2)));
        }
        if (c4540b == null) {
            Log.e(f9825a, String.format("SAF id %d not found.", Integer.valueOf(i11)));
            return 0;
        }
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c4540b.m12149a().openFileDescriptor(c4540b.m12153e(), c4540b.m12150b());
        c4540b.m12154f(parcelFileDescriptorOpenFileDescriptor);
        int fd2 = parcelFileDescriptorOpenFileDescriptor.getFd();
        f9841q.put(fd2, c4540b);
        return fd2;
    }

    private static void statistics(long j11, int i11, float f11, float f12, long j12, int i12, double d11, double d12) {
        C4566y c4566y = new C4566y(j11, i11, f11, f12, j12, i12, d11, d12);
        InterfaceC4565x interfaceC4565xM12103N = m12103N(j11);
        if (interfaceC4565xM12103N != null && interfaceC4565xM12103N.mo12236q()) {
            C4551i c4551i = (C4551i) interfaceC4565xM12103N;
            c4551i.m12237z(c4566y);
            if (c4551i.m12233J() != null) {
                try {
                    c4551i.m12233J().m12337a(c4566y);
                } catch (Exception e11) {
                    Log.e(f9825a, String.format("Exception thrown inside session statistics callback.%s", C2858a.m3166l(e11)));
                }
            }
        }
        InterfaceC4567z interfaceC4567z = f9836l;
        if (interfaceC4567z != null) {
            try {
                interfaceC4567z.m12337a(c4566y);
            } catch (Exception e12) {
                Log.e(f9825a, String.format("Exception thrown inside global statistics callback.%s", C2858a.m3166l(e12)));
            }
        }
    }

    /* renamed from: t */
    public static String m12142t(String str) {
        try {
            return new StringTokenizer(str.lastIndexOf(C3734b.f7400h) >= 0 ? str.substring(str.lastIndexOf(C3734b.f7400h)) : str, " .").nextToken();
        } catch (Exception e11) {
            Log.w(f9825a, String.format("Failed to extract extension from saf display name: %s.%s", str, C2858a.m3166l(e11)));
            return "raw";
        }
    }

    /* renamed from: w */
    public static int m12145w() {
        return f9833i;
    }

    /* renamed from: y */
    public static InterfaceC4552j m12147y() {
        return f9837m;
    }

    /* renamed from: z */
    public static List<C4551i> m12148z() {
        LinkedList linkedList = new LinkedList();
        synchronized (f9832h) {
            try {
                for (InterfaceC4565x interfaceC4565x : f9831g) {
                    if (interfaceC4565x.mo12236q()) {
                        linkedList.add((C4551i) interfaceC4565x);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return linkedList;
    }

    /* renamed from: A */
    public static String m12090A() {
        return getNativeFFmpegVersion();
    }

    /* renamed from: H */
    public static void m12097H(C4560s c4560s, int i11) {
        c4560s.m12175x();
        try {
            C4564w c4564w = new C4564w(nativeFFprobeExecute(c4560s.getSessionId(), c4560s.getArguments()));
            c4560s.m12172u(c4564w);
            if (c4564w.m12320f()) {
                List<C4556n> listMo12166n = c4560s.mo12166n(i11);
                StringBuilder sb2 = new StringBuilder();
                int size = listMo12166n.size();
                for (int i12 = 0; i12 < size; i12++) {
                    C4556n c4556n = listMo12166n.get(i12);
                    if (c4556n.m12267a() == Level.AV_LOG_STDERR) {
                        sb2.append(c4556n.m12268b());
                    }
                }
                c4560s.m12296E(C4559q.m12290b(sb2.toString()));
            }
        } catch (Exception e11) {
            c4560s.m12173v(e11);
            Log.w(f9825a, String.format("Get media information execute failed: %s.%s", m12120c(c4560s.getArguments()), C2858a.m3166l(e11)));
        }
    }

    /* renamed from: S */
    public static String m12108S() {
        if (m12110U()) {
            return String.format("%s-lts", getNativeVersion());
        }
        return getNativeVersion();
    }

    /* renamed from: T */
    public static void m12109T(Signal signal) {
        ignoreNativeSignal(signal.getValue());
    }

    /* renamed from: U */
    public static boolean m12110U() {
        return AbiDetect.isNativeLTSBuild();
    }

    /* renamed from: W */
    public static void m12112W(int i11, String str) {
        do {
            if (str.length() <= 4000) {
                Log.println(i11, f9825a, str);
                str = "";
            } else {
                int iLastIndexOf = str.substring(0, 4000).lastIndexOf(10);
                if (iLastIndexOf < 0) {
                    Log.println(i11, f9825a, str.substring(0, 4000));
                    str = str.substring(4000);
                } else {
                    Log.println(i11, f9825a, str.substring(0, iLastIndexOf));
                    str = str.substring(iLastIndexOf);
                }
            }
        } while (str.length() > 0);
    }

    /* renamed from: X */
    public static String m12113X(Context context) {
        File file = new File(context.getCacheDir(), "pipes");
        if (!file.exists() && !file.mkdirs()) {
            Log.e(f9825a, String.format("Failed to create pipes directory: %s.", file.getAbsolutePath()));
            return null;
        }
        String str = MessageFormat.format("{0}{1}{2}{3}", file, File.separator, f9826b, Integer.valueOf(f9827c.getAndIncrement()));
        m12133k(str);
        int iRegisterNewNativeFFmpegPipe = registerNewNativeFFmpegPipe(str);
        if (iRegisterNewNativeFFmpegPipe == 0) {
            return str;
        }
        Log.e(f9825a, String.format("Failed to register new FFmpeg pipe %s. Operation failed with rc=%d.", str, Integer.valueOf(iRegisterNewNativeFFmpegPipe)));
        return null;
    }

    /* renamed from: Y */
    public static String m12114Y(SessionState sessionState) {
        return sessionState.toString();
    }

    /* renamed from: a0 */
    public static int m12117a0(String str, String str2) {
        return setNativeEnvironmentVariable(str, str2);
    }

    /* renamed from: b0 */
    public static void m12119b0(Context context, String str, Map<String, String> map) throws IOException {
        m12121c0(context, Collections.singletonList(str), map);
    }

    /* renamed from: c0 */
    public static void m12121c0(Context context, List<String> list, Map<String, String> map) throws IOException {
        int i11;
        Object obj;
        File file = new File(context.getCacheDir(), "fontconfig");
        if (!file.exists()) {
            Log.d(f9825a, String.format("Created temporary font conf directory: %s.", Boolean.valueOf(file.mkdirs())));
        }
        File file2 = new File(file, "fonts.conf");
        if (file2.exists()) {
            Log.d(f9825a, String.format("Deleted old temporary font configuration: %s.", Boolean.valueOf(file2.delete())));
        }
        StringBuilder sb2 = new StringBuilder("");
        if (map != null && map.size() > 0) {
            map.entrySet();
            i11 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null && key.trim().length() > 0 && value.trim().length() > 0) {
                    sb2.append("    <match target=\"pattern\">\n");
                    sb2.append("        <test qual=\"any\" name=\"family\">\n");
                    sb2.append(String.format("            <string>%s</string>\n", key));
                    sb2.append("        </test>\n");
                    sb2.append("        <edit name=\"family\" mode=\"assign\" binding=\"same\">\n");
                    sb2.append(String.format("            <string>%s</string>\n", value));
                    sb2.append("        </edit>\n");
                    sb2.append("    </match>\n");
                    i11++;
                }
            }
        } else {
            i11 = 0;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<?xml version=\"1.0\"?>\n");
        sb3.append("<!DOCTYPE fontconfig SYSTEM \"fonts.dtd\">\n");
        sb3.append("<fontconfig>\n");
        sb3.append("    <dir prefix=\"cwd\">.</dir>\n");
        for (String str : list) {
            sb3.append("    <dir>");
            sb3.append(str);
            sb3.append("</dir>\n");
        }
        sb3.append((CharSequence) sb2);
        sb3.append("</fontconfig>\n");
        AtomicReference atomicReference = new AtomicReference();
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    atomicReference.set(fileOutputStream);
                    fileOutputStream.write(sb3.toString().getBytes());
                    fileOutputStream.flush();
                    Log.d(f9825a, String.format("Saved new temporary font configuration with %d font name mappings.", Integer.valueOf(i11)));
                    m12123d0(file.getAbsolutePath());
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        Log.d(f9825a, String.format("Font directory %s registered successfully.", it.next()));
                    }
                    if (obj != null) {
                        ((FileOutputStream) atomicReference.get()).close();
                    }
                } catch (IOException e11) {
                    Log.e(f9825a, String.format("Failed to set font directory: %s.%s", Arrays.toString(list.toArray()), C2858a.m3166l(e11)));
                    if (atomicReference.get() != null) {
                        ((FileOutputStream) atomicReference.get()).close();
                    }
                }
            } catch (IOException unused) {
            }
        } finally {
            if (atomicReference.get() != null) {
                try {
                    ((FileOutputStream) atomicReference.get()).close();
                } catch (IOException unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[PHI: r2
  0x005d: PHI (r2v1 com.arthenica.ffmpegkit.LogRedirectionStrategy) = (r2v0 com.arthenica.ffmpegkit.LogRedirectionStrategy), (r2v4 com.arthenica.ffmpegkit.LogRedirectionStrategy) binds: [B:10:0x0031, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void log(long j11, int i11, byte[] bArr) {
        boolean z11;
        Level levelFrom = Level.from(i11);
        String str = new String(bArr);
        C4556n c4556n = new C4556n(j11, levelFrom, str);
        LogRedirectionStrategy logRedirectionStrategyMo12167o = f9842r;
        if ((f9828d != Level.AV_LOG_QUIET || i11 == Level.AV_LOG_STDERR.getValue()) && i11 <= f9828d.getValue()) {
            InterfaceC4565x interfaceC4565xM12103N = m12103N(j11);
            boolean z12 = false;
            if (interfaceC4565xM12103N != null) {
                logRedirectionStrategyMo12167o = interfaceC4565xM12103N.mo12167o();
                interfaceC4565xM12103N.mo12161h(c4556n);
                if (interfaceC4565xM12103N.mo12168p() != null) {
                    try {
                        interfaceC4565xM12103N.mo12168p().m12270a(c4556n);
                    } catch (Exception e11) {
                        Log.e(f9825a, String.format("Exception thrown inside session log callback.%s", C2858a.m3166l(e11)));
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            InterfaceC4557o interfaceC4557o = f9835k;
            if (interfaceC4557o != null) {
                try {
                    interfaceC4557o.m12270a(c4556n);
                } catch (Exception e12) {
                    Log.e(f9825a, String.format("Exception thrown inside global log callback.%s", C2858a.m3166l(e12)));
                }
                z12 = true;
            }
            int i12 = C4539a.f9843a[logRedirectionStrategyMo12167o.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 == 4 && (z12 || z11)) {
                            return;
                        }
                    } else if (z11) {
                        return;
                    }
                } else if (z12) {
                    return;
                }
                switch (C4539a.f9844b[levelFrom.ordinal()]) {
                    case 1:
                        break;
                    case 2:
                    case 3:
                        Log.d(f9825a, str);
                        break;
                    case 4:
                        Log.i(f9825a, str);
                        break;
                    case 5:
                        Log.w(f9825a, str);
                        break;
                    case 6:
                    case 7:
                    case 8:
                        Log.e(f9825a, str);
                        break;
                    default:
                        Log.v(f9825a, str);
                        break;
                }
            }
        }
    }

    /* renamed from: m */
    public static void m12135m() {
        disableNativeRedirection();
    }

    /* renamed from: r */
    public static void m12140r() {
        enableNativeRedirection();
    }

    /* renamed from: u */
    public static void m12143u(C4551i c4551i) {
        c4551i.m12175x();
        try {
            c4551i.m12172u(new C4564w(nativeFFmpegExecute(c4551i.getSessionId(), c4551i.getArguments())));
        } catch (Exception e11) {
            c4551i.m12173v(e11);
            Log.w(f9825a, String.format("FFmpeg execute failed: %s.%s", m12120c(c4551i.getArguments()), C2858a.m3166l(e11)));
        }
    }

    /* renamed from: v */
    public static void m12144v(C4554l c4554l) {
        c4554l.m12175x();
        try {
            c4554l.m12172u(new C4564w(nativeFFprobeExecute(c4554l.getSessionId(), c4554l.getArguments())));
        } catch (Exception e11) {
            c4554l.m12173v(e11);
            Log.w(f9825a, String.format("FFprobe execute failed: %s.%s", m12120c(c4554l.getArguments()), C2858a.m3166l(e11)));
        }
    }

    /* renamed from: x */
    public static String m12146x() {
        return getNativeBuildDate();
    }
}
