package com.liulishuo.okdownload.core;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.StatFs;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.C28856i;
import com.liulishuo.okdownload.core.breakpoint.BreakpointStoreOnSQLite;
import com.liulishuo.okdownload.core.connection.C28832b;
import com.liulishuo.okdownload.core.connection.DownloadOkHttp3Connection;
import com.liulishuo.okdownload.core.connection.InterfaceC28831a;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p559ez.C32916a;
import p559ez.C32918c;
import p559ez.C32923h;
import p559ez.InterfaceC32924i;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.core.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28829c {

    /* renamed from: a */
    public static final String f108465a = "HEAD";

    /* renamed from: b */
    public static final String f108466b = "Range";

    /* renamed from: c */
    public static final String f108467c = "If-Match";

    /* renamed from: d */
    public static final String f108468d = "User-Agent";

    /* renamed from: e */
    public static final String f108469e = "Content-Length";

    /* renamed from: f */
    public static final String f108470f = "Content-Range";

    /* renamed from: g */
    public static final String f108471g = "Etag";

    /* renamed from: h */
    public static final String f108472h = "Transfer-Encoding";

    /* renamed from: i */
    public static final String f108473i = "Accept-Ranges";

    /* renamed from: j */
    public static final String f108474j = "Content-Disposition";

    /* renamed from: k */
    public static final String f108475k = "chunked";

    /* renamed from: l */
    public static final int f108476l = -1;

    /* renamed from: m */
    public static final int f108477m = 416;

    /* renamed from: n */
    public static c f108478n = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.c$a */
    public static class a implements ThreadFactory {

        /* renamed from: a */
        public final /* synthetic */ String f108479a;

        /* renamed from: b */
        public final /* synthetic */ boolean f108480b;

        public a(String str, boolean z11) {
            this.f108479a = str;
            this.f108480b = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable, this.f108479a);
            thread.setDaemon(this.f108480b);
            return thread;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.c$c */
    public interface c {
        /* renamed from: a */
        void mo115093a(String str, String str2, Exception exc);

        /* renamed from: d */
        void mo115094d(String str, String str2);

        /* renamed from: i */
        void mo115095i(String str, String str2);

        /* renamed from: w */
        void mo115096w(String str, String str2);
    }

    /* renamed from: k */
    public static void m115077k() {
        f108478n = null;
    }

    /* renamed from: v */
    public static boolean m115088v(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            m115066F(C40040e.f145961c, "failed to get connectivity manager!");
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: w */
    public static boolean m115089w(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            m115066F(C40040e.f145961c, "failed to get connectivity manager!");
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    @Nullable
    /* renamed from: z */
    public static String m115092z(String str) {
        byte[] bArrDigest;
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            bArrDigest = null;
        }
        if (bArrDigest == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b11 : bArrDigest) {
            int i11 = b11 & 255;
            if (i11 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    /* renamed from: A */
    public static long m115061A(@Nullable String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            m115075i(C40040e.f145961c, "parseContentLength failed parse for '" + str + "'");
            return -1L;
        }
    }

    /* renamed from: B */
    public static long m115062B(@Nullable String str) throws NumberFormatException {
        if (str != null && str.length() != 0) {
            try {
                Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
                if (matcher.find()) {
                    return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                }
            } catch (Exception e11) {
                m115066F(C40040e.f145961c, "parse content-length from content-range failed " + e11);
            }
        }
        return -1L;
    }

    /* renamed from: D */
    public static void m115064D(@Nullable c cVar) {
        f108478n = cVar;
    }

    /* renamed from: E */
    public static ThreadFactory m115065E(String str, boolean z11) {
        return new a(str, z11);
    }

    /* renamed from: F */
    public static void m115066F(String str, String str2) {
        c cVar = f108478n;
        if (cVar != null) {
            cVar.mo115096w(str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* renamed from: a */
    public static void m115067a(@NonNull InterfaceC28831a interfaceC28831a) {
        interfaceC28831a.addHeader("User-Agent", "OkDownload/1.0.7");
    }

    @NonNull
    /* renamed from: f */
    public static InterfaceC28831a.b m115072f() {
        try {
            return (InterfaceC28831a.b) DownloadOkHttp3Connection.C28830a.class.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new C28832b.b();
        }
    }

    @NonNull
    /* renamed from: g */
    public static InterfaceC32924i m115073g(Context context) {
        try {
            return (InterfaceC32924i) BreakpointStoreOnSQLite.class.getDeclaredConstructor(Context.class).newInstance(context);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new C32923h();
        }
    }

    /* renamed from: i */
    public static void m115075i(String str, String str2) {
        c cVar = f108478n;
        if (cVar != null) {
            cVar.mo115094d(str, str2);
        } else {
            Log.d(str, str2);
        }
    }

    /* renamed from: j */
    public static void m115076j(String str, String str2, Exception exc) {
        c cVar = f108478n;
        if (cVar != null) {
            cVar.mo115093a(str, str2, exc);
        } else {
            Log.e(str, str2, exc);
        }
    }

    /* renamed from: n */
    public static c m115080n() {
        return f108478n;
    }

    /* renamed from: q */
    public static String m115083q(long j11, boolean z11) {
        int i11 = z11 ? 1000 : 1024;
        if (j11 < i11) {
            return j11 + " B";
        }
        double d11 = j11;
        double d12 = i11;
        int iLog = (int) (Math.log(d11) / Math.log(d12));
        StringBuilder sb2 = new StringBuilder();
        sb2.append((z11 ? "kMGTPE" : "KMGTPE").charAt(iLog - 1));
        sb2.append(z11 ? "" : "i");
        return String.format(Locale.ENGLISH, "%.1f %sB", Double.valueOf(d11 / Math.pow(d12, iLog)), sb2.toString());
    }

    /* renamed from: r */
    public static void m115084r(String str, String str2) {
        c cVar = f108478n;
        if (cVar != null) {
            cVar.mo115095i(str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    /* renamed from: s */
    public static void m115085s(@NonNull Map<String, List<String>> map) throws IOException {
        if (map.containsKey("If-Match") || map.containsKey("Range")) {
            throw new IOException("If-Match and Range only can be handle by internal!");
        }
    }

    /* renamed from: t */
    public static boolean m115086t(long j11, long j12) {
        return j11 == j12;
    }

    /* renamed from: u */
    public static boolean m115087u(@Nullable CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: C */
    public static void m115063C(C32916a c32916a) {
        if (c32916a.m133860c() < 0 || c32916a.m133860c() > c32916a.m133859b()) {
            m115066F("resetBlockIfDirty", "block is dirty so have to reset: " + c32916a);
            c32916a.m133865h();
        }
    }

    /* renamed from: b */
    public static void m115068b(@NonNull Map<String, List<String>> map, @NonNull InterfaceC28831a interfaceC28831a) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                interfaceC28831a.addHeader(key, it.next());
            }
        }
    }

    /* renamed from: c */
    public static void m115069c(@NonNull Map<String, List<String>> map, @NonNull InterfaceC28831a interfaceC28831a) throws IOException {
        m115085s(map);
        m115068b(map, interfaceC28831a);
    }

    /* renamed from: d */
    public static void m115070d(@NonNull C28854g c28854g, @NonNull C32918c c32918c, long j11, boolean z11) {
        int iM115206a;
        if (C28856i.m115325l().m115331f().m115214i(z11)) {
            iM115206a = C28856i.m115325l().m115331f().m115206a(c28854g, j11);
        } else {
            iM115206a = 1;
        }
        c32918c.m133890t();
        long j12 = iM115206a;
        long j13 = j11 / j12;
        long j14 = 0;
        long j15 = 0;
        for (int i11 = 0; i11 < iM115206a; i11++) {
            j14 += j15;
            if (i11 == 0) {
                j15 = (j11 % j12) + j13;
            } else {
                j15 = j13;
            }
            c32918c.m133871a(new C32916a(j14, j15));
        }
    }

    /* renamed from: e */
    public static boolean m115071e(String str) {
        if (C28856i.m115325l().m115329d().checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    @NonNull
    /* renamed from: h */
    public static InterfaceC32924i m115074h(@NonNull InterfaceC32924i interfaceC32924i) {
        try {
            interfaceC32924i = (InterfaceC32924i) interfaceC32924i.getClass().getMethod("createRemitSelf", null).invoke(interfaceC32924i, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        m115075i(C40040e.f145961c, "Get final download store is " + interfaceC32924i);
        return interfaceC32924i;
    }

    @Nullable
    /* renamed from: l */
    public static String m115078l(@NonNull Uri uri) {
        Cursor cursorQuery = C28856i.m115325l().m115329d().getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            try {
                cursorQuery.moveToFirst();
                return cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            } finally {
                cursorQuery.close();
            }
        }
        return null;
    }

    /* renamed from: m */
    public static long m115079m(@NonNull StatFs statFs) {
        return statFs.getAvailableBytes();
    }

    @NonNull
    @SuppressFBWarnings({"DMI"})
    /* renamed from: o */
    public static File m115081o(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return new File("/");
        }
        return parentFile;
    }

    /* renamed from: p */
    public static long m115082p(@NonNull Uri uri) {
        Cursor cursorQuery = C28856i.m115325l().m115329d().getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            try {
                cursorQuery.moveToFirst();
                return cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
            } finally {
                cursorQuery.close();
            }
        }
        return 0L;
    }

    /* renamed from: x */
    public static boolean m115090x(@NonNull Uri uri) {
        return uri.getScheme().equals("content");
    }

    /* renamed from: y */
    public static boolean m115091y(@NonNull Uri uri) {
        return uri.getScheme().equals("file");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.core.c$b */
    public static class b implements c {
        @Override // com.liulishuo.okdownload.core.C28829c.c
        /* renamed from: d */
        public void mo115094d(String str, String str2) {
        }

        @Override // com.liulishuo.okdownload.core.C28829c.c
        /* renamed from: i */
        public void mo115095i(String str, String str2) {
        }

        @Override // com.liulishuo.okdownload.core.C28829c.c
        /* renamed from: w */
        public void mo115096w(String str, String str2) {
        }

        @Override // com.liulishuo.okdownload.core.C28829c.c
        /* renamed from: a */
        public void mo115093a(String str, String str2, Exception exc) {
        }
    }
}
