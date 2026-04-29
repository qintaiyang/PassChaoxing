package bz;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.liulishuo.filedownloader.C28807e;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.StatusUtil;
import com.liulishuo.okdownload.core.C28829c;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3037c {

    /* renamed from: a */
    public static String f3389a = null;

    /* renamed from: b */
    public static final String f3390b = "FileDownloadUtils";

    /* renamed from: c */
    public static final String f3391c = "FileDownloader";

    /* renamed from: d */
    public static final Pattern f3392d = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");

    /* renamed from: e */
    public static final Pattern f3393e = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    @Deprecated
    /* renamed from: A */
    public static boolean m4791A() {
        return false;
    }

    /* renamed from: C */
    public static String m4793C(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            matcher = f3392d.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = f3393e.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    @Nullable
    /* renamed from: g */
    public static C28807e m4804g(C28854g c28854g) {
        if (c28854g == null) {
            C28829c.m115066F(f3390b, "download task is null when find DownloadTaskAdapter");
            return null;
        }
        Object objM115275N = c28854g.m115275N(Integer.MIN_VALUE);
        if (objM115275N == null) {
            C28829c.m115066F(f3390b, "no tag with DownloadTaskAdapter.KEY_TASK_ADAPTER");
            return null;
        }
        if (objM115275N instanceof C28807e) {
            return (C28807e) objM115275N;
        }
        C28829c.m115066F(f3390b, "download task's tag is not DownloadTaskAdapter");
        return null;
    }

    @Deprecated
    /* renamed from: p */
    public static int m4813p() {
        return 0;
    }

    /* renamed from: s */
    public static String m4816s() {
        return m4817t(true);
    }

    /* renamed from: v */
    public static String m4819v(String str, boolean z11, String str2) {
        if (str == null) {
            return null;
        }
        if (!z11) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return m4807j(str, str2);
    }

    @Deprecated
    /* renamed from: y */
    public static boolean m4822y(Context context) {
        return false;
    }

    @Deprecated
    /* renamed from: z */
    public static boolean m4823z(String str) {
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bz.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3394a;

        static {
            int[] iArr = new int[StatusUtil.Status.values().length];
            f3394a = iArr;
            try {
                iArr[StatusUtil.Status.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3394a[StatusUtil.Status.IDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3394a[StatusUtil.Status.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3394a[StatusUtil.Status.RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: B */
    public static String m4792B(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b11 : bArrDigest) {
                int i11 = b11 & 255;
                if (i11 < 16) {
                    sb2.append(0);
                }
                sb2.append(Integer.toHexString(i11));
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e11);
        } catch (NoSuchAlgorithmException e12) {
            throw new RuntimeException("Huh, MD5 should be supported?", e12);
        }
    }

    @Deprecated
    /* renamed from: D */
    public static long m4794D(String str) {
        return -1L;
    }

    /* renamed from: E */
    public static void m4795E(String str) {
        f3389a = str;
    }

    /* renamed from: b */
    public static byte m4799b(StatusUtil.Status status) {
        int i11 = a.f3394a[status.ordinal()];
        if (i11 == 1) {
            return (byte) -3;
        }
        if (i11 == 2) {
            return (byte) -2;
        }
        if (i11 != 3) {
            return i11 != 4 ? (byte) 0 : (byte) 3;
        }
        return (byte) 1;
    }

    /* renamed from: c */
    public static String[] m4800c(String str) {
        String[] strArrSplit = str.split("\n");
        String[] strArr = new String[strArrSplit.length * 2];
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String[] strArrSplit2 = strArrSplit[i11].split(": ");
            int i12 = i11 * 2;
            strArr[i12] = strArrSplit2[0];
            strArr[i12 + 1] = strArrSplit2[1];
        }
        return strArr;
    }

    /* renamed from: d */
    public static void m4801d(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: f */
    public static void m4803f(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: h */
    public static String m4805h(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    /* renamed from: j */
    public static String m4807j(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        }
        if (str != null) {
            return String.format("%s%s%s", str, File.separator, str2);
        }
        throw new IllegalStateException("can't generate real path, the directory is null");
    }

    @Deprecated
    /* renamed from: k */
    public static int m4808k(String str, String str2) {
        return new C28854g.a(str, new File(str2)).m115306b().mo115043c();
    }

    @Deprecated
    /* renamed from: l */
    public static int m4809l(String str, String str2, boolean z11) {
        return z11 ? new C28854g.a(str, str2, null).m115306b().mo115043c() : m4808k(str, str2);
    }

    /* renamed from: n */
    public static String m4811n() {
        return !TextUtils.isEmpty(f3389a) ? f3389a : C3035a.m4776a().getExternalCacheDir() == null ? Environment.getDownloadCacheDirectory().getAbsolutePath() : C3035a.m4776a().getExternalCacheDir().getAbsolutePath();
    }

    /* renamed from: o */
    public static long m4812o(String str) {
        return new StatFs(str).getAvailableBytes();
    }

    @Deprecated
    /* renamed from: q */
    public static long m4814q() {
        return 0L;
    }

    /* renamed from: t */
    public static String m4817t(boolean z11) {
        return m4818u(new Throwable().getStackTrace(), z11);
    }

    /* renamed from: u */
    public static String m4818u(StackTraceElement[] stackTraceElementArr, boolean z11) {
        if (stackTraceElementArr == null || stackTraceElementArr.length < 4) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 3; i11 < stackTraceElementArr.length; i11++) {
            if (stackTraceElementArr[i11].getClassName().contains("com.liulishuo.filedownloader")) {
                sb2.append('[');
                sb2.append(stackTraceElementArr[i11].getClassName().substring(28));
                sb2.append(':');
                sb2.append(stackTraceElementArr[i11].getMethodName());
                if (z11) {
                    sb2.append('(');
                    sb2.append(stackTraceElementArr[i11].getLineNumber());
                    sb2.append(")]");
                } else {
                    sb2.append(']');
                }
            }
        }
        return sb2.toString();
    }

    @Deprecated
    /* renamed from: w */
    public static String m4820w(String str) {
        return String.format(Locale.ENGLISH, "%s.temp", str);
    }

    @Deprecated
    /* renamed from: x */
    public static String m4821x(String str) {
        return "FileDownloader-" + str;
    }

    /* renamed from: a */
    public static boolean m4798a(String str) {
        if (C3035a.m4776a().checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static void m4802e(String str, String str2) {
        m4803f(str2);
        m4801d(str);
    }

    /* renamed from: i */
    public static String m4806i(String str) {
        return m4792B(str);
    }

    /* renamed from: m */
    public static String m4810m(String str) {
        return m4807j(m4811n(), m4806i(str));
    }

    /* renamed from: r */
    public static String m4815r(String str) {
        int i11;
        int length = str.length();
        char c11 = File.separatorChar;
        int i12 = 2;
        if (c11 == '\\' && length > 2 && str.charAt(1) == ':') {
            i11 = 2;
        } else {
            i11 = 0;
        }
        int iLastIndexOf = str.lastIndexOf(c11);
        if (iLastIndexOf != -1 || i11 <= 0) {
            i12 = iLastIndexOf;
        }
        if (i12 != -1 && str.charAt(length - 1) != c11) {
            if (str.indexOf(c11) == i12 && str.charAt(i11) == c11) {
                return str.substring(0, i12 + 1);
            }
            return str.substring(0, i12);
        }
        return null;
    }

    @Deprecated
    /* renamed from: F */
    public static void m4796F(int i11) throws IllegalAccessException {
    }

    @Deprecated
    /* renamed from: G */
    public static void m4797G(long j11) throws IllegalAccessException {
    }
}
