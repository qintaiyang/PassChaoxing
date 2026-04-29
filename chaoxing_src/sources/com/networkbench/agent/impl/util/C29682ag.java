package com.networkbench.agent.impl.util;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import anet.channel.util.HttpConstant;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.crash.C29220b;
import com.networkbench.agent.impl.crash.C29225e;
import com.networkbench.agent.impl.data.type.C29295d;
import com.networkbench.agent.impl.floatbtnmanager.C29369q;
import com.networkbench.agent.impl.fragmentadapt.C29370a;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29408d;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.squareup.moshi.InterfaceC30153g;
import com.squareup.okhttp.internal.Version;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import p054c0.C3046g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29682ag {

    /* renamed from: b */
    private static final String f112147b = "NBSAgent.Util";

    /* renamed from: e */
    private static final String f112150e = "com.networkbench.agent.impl.v2_";

    /* renamed from: f */
    private static final int f112151f = 2048;

    /* renamed from: c */
    private static final SecureRandom f112148c = new SecureRandom();

    /* renamed from: d */
    private static InterfaceC29242e f112149d = C29243f.m117462a();

    /* renamed from: a */
    static boolean f112146a = false;

    /* renamed from: a */
    public static String m119590a(InputStream inputStream) throws IOException {
        char[] cArr = new char[8192];
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            int i11 = bufferedReader.read(cArr);
            if (i11 < 0) {
                return sb2.toString();
            }
            sb2.append(cArr, 0, i11);
        }
    }

    /* renamed from: b */
    public static boolean m119623b(int i11, int i12) {
        return i11 != i12;
    }

    /* renamed from: c */
    public static boolean m119633c(int i11) {
        return i11 <= 512;
    }

    /* renamed from: d */
    public static int m119637d(int i11) {
        if (i11 > 0) {
            return i11;
        }
        return 0;
    }

    /* renamed from: e */
    public static byte[] m119650e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.length() % 2 == 1) {
            throw new IllegalArgumentException("invalid hex length: " + str);
        }
        byte[] bArr = new byte[str.length() / 2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < str.length()) {
            int i13 = i11 + 2;
            bArr[i12] = (byte) Integer.parseInt(str.substring(i11, i13), 16);
            i12++;
            i11 = i13;
        }
        return bArr;
    }

    /* renamed from: f */
    public static boolean m119655f(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 64) {
            return false;
        }
        return Pattern.compile("^[a-zA-Z][a-z0-9A-Z_]*$").matcher(str).matches();
    }

    /* renamed from: g */
    public static String m119658g(String str) {
        if (str == null) {
            return "";
        }
        try {
            return str.split(";")[0];
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: h */
    public static String m119663h(String str) {
        return f112150e + str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: i */
    public static synchronized String m119665i() {
        CertificateFactory certificateFactory;
        X509Certificate x509Certificate;
        try {
            Context contextM119833K = C29705p.m119822v().m119833K();
            try {
                PackageInfo packageInfo = contextM119833K.getPackageManager().getPackageInfo(contextM119833K.getPackageName(), 64);
                if (packageInfo == null) {
                    return "";
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packageInfo.signatures[0].toByteArray());
                String strM119647e = null;
                try {
                    certificateFactory = CertificateFactory.getInstance("X509");
                } catch (CertificateException e11) {
                    e11.printStackTrace();
                    certificateFactory = null;
                }
                if (certificateFactory == null) {
                    return "";
                }
                try {
                    x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
                } catch (CertificateException e12) {
                    e12.printStackTrace();
                    x509Certificate = null;
                }
                if (x509Certificate == null) {
                    return "";
                }
                try {
                    try {
                        strM119647e = m119647e(MessageDigest.getInstance("SHA1").digest(x509Certificate.getEncoded()));
                    } catch (CertificateEncodingException e13) {
                        e13.printStackTrace();
                    }
                } catch (NoSuchAlgorithmException e14) {
                    e14.printStackTrace();
                }
                return strM119647e;
            } catch (PackageManager.NameNotFoundException e15) {
                e15.printStackTrace();
                return "";
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: j */
    public static String m119668j() {
        try {
            return Version.userAgent();
        } catch (Throwable th2) {
            f112149d.mo117461e("get okhttp2 version failed:" + th2);
            return "";
        }
    }

    /* renamed from: k */
    public static String m119670k() {
        try {
            String strM120092a = C29715z.m120092a("okhttp3.internal.Version", "userAgent");
            try {
                if (TextUtils.isEmpty(strM120092a)) {
                    strM120092a = C29715z.m120101b("okhttp3.internal.Version", "userAgent");
                    if (TextUtils.isEmpty(strM120092a)) {
                        return C29715z.m120101b("okhttp3.internal.Util", "userAgent");
                    }
                }
                return strM120092a;
            } catch (Throwable unused) {
                return strM120092a;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: l */
    public static boolean m119673l(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 64) {
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b("eventId 为空,或者超过32字符长度, 被舍弃 . eventId = " + str, new Object[0]);
            }
            return false;
        }
        String[] strArr = {" ", "\n", "\t", "\b", "\f", C3046g.f3414d, InterfaceC30153g.f114645I};
        for (int i11 = 0; i11 < 7; i11++) {
            if (str.contains(strArr[i11])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public static boolean m119675m(String str) {
        return !TextUtils.isEmpty(str) && str.matches("[0-9.]+");
    }

    /* renamed from: n */
    public static String m119677n(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable th2) {
            f112149d.mo117461e("DownloadPlugin get hostName error: " + th2.getMessage());
            return "";
        }
    }

    /* renamed from: o */
    public static int m119678o(String str) {
        int port;
        try {
            port = new URL(str).getPort();
        } catch (Throwable th2) {
            f112149d.mo117461e("error getPortFromUrl: " + th2.getMessage());
            port = -1;
        }
        return port == -1 ? str.startsWith("https://") ? 443 : 80 : port;
    }

    /* renamed from: t */
    public static boolean m119684t(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("charset=gb2312") || lowerCase.contains("charset=gbk") || lowerCase.contains("charset=gb18030");
    }

    /* renamed from: b */
    public static byte[] m119627b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 == i11) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: c */
    public static JsonArray m119628c() {
        if (C29705p.m119822v().m119878ac() < 0) {
            return new JsonArray();
        }
        try {
            if (Harvest.getInstance().actionAndInteractions != null) {
                return Harvest.getInstance().actionAndInteractions.asJsonArray();
            }
        } catch (Throwable th2) {
            f112149d.mo117455a("getTrailInterActionsAndActions occur an error", th2);
        }
        return new JsonArray();
    }

    /* renamed from: d */
    public static boolean m119641d() {
        String str = ConfigurationName.processName;
        return str != null && str.contains("tingyun_heap_analysis");
    }

    /* renamed from: h */
    public static int m119660h() {
        try {
            return Harvest.getInstance().getConfiguration().getAnrThreshold();
        } catch (Throwable th2) {
            f112149d.mo117460d("get anr threshold failed e:" + th2.getMessage());
            return 5000;
        }
    }

    /* renamed from: p */
    public static String m119680p(String str) {
        if (str == null || !str.contains("?")) {
            return null;
        }
        return str.substring(str.indexOf("?") + 1);
    }

    /* renamed from: q */
    public static long m119681q(String str) throws ParseException {
        return new SimpleDateFormat("EE, dd MMM yyyy HH:mm:ss z", Locale.US).parse(str).getTime();
    }

    /* renamed from: r */
    public static boolean m119682r(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: s */
    public static boolean m119683s(String str) {
        Logger.debug(f112147b, "isContentTypeAvalid: " + str);
        if (C29705p.m119822v().m119868aE().m119994b()) {
            return str != null && (str.toLowerCase().contains("application/json") || str.toLowerCase().contains("text/plain") || str.toLowerCase().contains("application/x-www-form-urlencoded"));
        }
        Logger.debug(f112147b, "isRecordNetworkEnabled false, skip");
        return false;
    }

    /* renamed from: g */
    public static int m119656g() {
        return C29713x.m120074c(C29705p.m119822v().m119834L()) ? 0 : 1;
    }

    /* renamed from: d */
    public static byte[] m119643d(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i11 = 0; i11 < length; i11 += 2) {
            bArr[i11 / 2] = (byte) ((Character.digit(str.charAt(i11), 16) << 4) + Character.digit(str.charAt(i11 + 1), 16));
        }
        return bArr;
    }

    /* renamed from: h */
    public static JsonObject m119661h(Map<String, Object> map) {
        try {
            f112149d.mo117454a("getJsonObjectFromMapTag : " + map.get(ConfigurationName.dataTagKey));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        JsonObject jsonObject = new JsonObject();
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    jsonObject.add(key, null);
                } else if (value instanceof Number) {
                    jsonObject.add(key, new JsonPrimitive(value));
                } else if (value instanceof List) {
                    List list = (List) value;
                    int size = list.size();
                    JsonArray jsonArray = new JsonArray();
                    for (int i11 = 0; i11 < size; i11++) {
                        jsonArray.add(new JsonPrimitive((String) list.get(i11)));
                    }
                    jsonObject.add(key, jsonArray);
                } else {
                    jsonObject.add(key, new JsonPrimitive(value.toString()));
                }
            }
        }
        return jsonObject;
    }

    /* renamed from: j */
    public static Class m119667j(String str) {
        try {
            if (m119666i(str)) {
                return Class.forName(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static String m119674m() {
        return UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").substring(0, 16);
    }

    /* renamed from: n */
    public static String m119676n() {
        return C29696g.m119783b(new C29408d().m118392a(C29705p.m119822v(), NBSAgent.getDeviceInformation()).asJsonObject().toString(), C29705p.m119822v().f112240D);
    }

    /* renamed from: o */
    public static long m119679o() {
        NBSAndroidAgentImpl impl = NBSAgent.getImpl();
        if (impl != null) {
            return impl.m119275m().getHttpBodyMaxSize() * 1024;
        }
        return 0L;
    }

    /* renamed from: g */
    public static String m119659g(Map map) {
        return m119661h((Map<String, Object>) map).toString();
    }

    /* renamed from: f */
    public static boolean m119654f() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: g */
    public static String m119657g(int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null && stackTrace.length > i11) {
            return stackTrace[i11 - 1].getClassName();
        }
        return "";
    }

    /* renamed from: j */
    public static String m119669j(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append((Object) entry.getKey());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append((Object) entry.getValue());
            sb2.append("; ");
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m119592a(String str) {
        if (str == null) {
            return null;
        }
        try {
            URL url = new URL(str);
            StringBuffer stringBufferM119594a = m119594a(url, str);
            stringBufferM119594a.append(url.getPath());
            return stringBufferM119594a.toString();
        } catch (MalformedURLException unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static String m119617b(String str) {
        if (str == null) {
            return null;
        }
        try {
            URL url = new URL(str);
            StringBuffer stringBufferM119594a = m119594a(url, str);
            stringBufferM119594a.append(url.getFile());
            return stringBufferM119594a.toString();
        } catch (MalformedURLException unused) {
            return str;
        }
    }

    /* renamed from: e */
    public static Application m119645e() {
        try {
            return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static List<Map.Entry<Thread, StackTraceElement[]>> m119653f(Map<Thread, StackTraceElement[]> map) {
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<Thread, StackTraceElement[]>>() { // from class: com.networkbench.agent.impl.util.ag.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Map.Entry<Thread, StackTraceElement[]> entry, Map.Entry<Thread, StackTraceElement[]> entry2) {
                return (int) (entry.getKey().getId() - entry2.getKey().getId());
            }
        });
        return arrayList;
    }

    /* renamed from: l */
    public static String m119672l() {
        try {
            C29677ab c29677ab = new C29677ab(C29705p.m119822v().m119833K());
            String strM119517l = c29677ab.m119517l();
            if (TextUtils.isEmpty(strM119517l)) {
                return null;
            }
            c29677ab.m119484b("");
            return strM119517l;
        } catch (Throwable th2) {
            f112149d.mo117455a("getLastCrashUUID error ", th2);
            return null;
        }
    }

    /* renamed from: c */
    public static Map<String, String> m119632c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            String[] strArrSplit = str.split("\n");
            if (strArrSplit != null && strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.split(Constants.COLON_SEPARATOR, 2);
                    if (strArrSplit2 != null && strArrSplit2.length == 2) {
                        map.put(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                    }
                }
            }
            return map;
        } catch (Throwable th2) {
            C29705p.f112214B.mo117461e("Util get header error:" + th2.getMessage());
            return map;
        }
    }

    /* renamed from: d */
    public static byte[] m119644d(byte[] bArr) {
        if (bArr == null) {
            return new byte[1];
        }
        return !m119633c(bArr.length) ? m119636c(bArr) : bArr;
    }

    /* renamed from: k */
    public static boolean m119671k(String str) {
        Matcher matcher = Pattern.compile("\\$[0-9]$").matcher(str);
        return matcher != null && matcher.find();
    }

    /* renamed from: e */
    private static String m119646e(View view) {
        String str = "";
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt instanceof ViewGroup) {
                    m119646e(childAt);
                }
                if (childAt instanceof TextView) {
                    str = str + ((TextView) childAt).getText().toString();
                }
            }
        }
        return str;
    }

    /* renamed from: f */
    public static String m119651f(int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null && stackTrace.length > i11) {
            return stackTrace[i11 - 1].toString();
        }
        return "";
    }

    /* renamed from: a */
    private static StringBuffer m119594a(URL url, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(url.getProtocol());
        stringBuffer.append(HttpConstant.SCHEME_SPLIT);
        if (str.startsWith("file") && !url.getHost().startsWith("localfile")) {
            stringBuffer.append("localfile");
        }
        stringBuffer.append(url.getHost());
        if (url.getPort() != -1) {
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(url.getPort());
        }
        return stringBuffer;
    }

    /* renamed from: b */
    public static String m119615b() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace != null) {
            try {
                return stackTrace[2].getClassName() + "#" + stackTrace[2].getMethodName() + "->";
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /* renamed from: d */
    public static JsonObject m119638d(Map<String, String> map) {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jsonObject.add(entry.getKey(), new JsonPrimitive((Object) entry.getValue()));
        }
        return jsonObject;
    }

    /* renamed from: b */
    public static boolean m119624b(Context context) {
        if (context == null) {
            return false;
        }
        String str = ConfigurationName.processName;
        return str == null || str.equals(context.getPackageName());
    }

    /* renamed from: d */
    public static String m119640d(Throwable th2) {
        String[] strArrSplit;
        if (m119626b(th2) && (strArrSplit = th2.getMessage().split(", stack:")) != null && strArrSplit.length == 2) {
            return strArrSplit[1];
        }
        return "";
    }

    /* renamed from: f */
    private static String m119652f(View view) throws NullPointerException {
        if (view == null) {
            return "";
        }
        String simpleName = view.getClass().getSimpleName();
        ViewParent parent = view.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            return simpleName;
        }
        return m119652f((ViewGroup) view.getParent()) + "[" + m119589a((ViewGroup) view.getParent(), view) + "]/" + simpleName;
    }

    /* renamed from: e */
    private static String m119647e(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            String hexString = Integer.toHexString(bArr[i11]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb2.append(hexString.toUpperCase());
            if (i11 < bArr.length - 1) {
                sb2.append(':');
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m119619b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() < 2) {
                sb2.append(0);
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public static boolean m119635c(Object obj) {
        return obj instanceof Number;
    }

    /* renamed from: c */
    public static byte[] m119636c(byte[] bArr) {
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            int iDeflate = deflater.deflate(bArr2);
            if (iDeflate <= 0) {
                f112149d.mo117460d("HTTP request contains an incomplete payload");
            }
            byteArrayOutputStream.write(bArr2, 0, iDeflate);
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m119639d(View view) {
        String string;
        if (view != null) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (textView.getText() != null) {
                    string = textView.getText().toString();
                }
            } else if (view instanceof ViewGroup) {
                string = C29369q.m118231a((ViewGroup) view);
            } else if (view.getContentDescription() != null) {
                string = view.getContentDescription().toString();
            } else if (view.getTag(C29104R.string.view_menuitem_attached_id) != null) {
                string = view.getTag(C29104R.string.view_menuitem_attached_id).toString();
            }
        } else {
            string = "";
        }
        return (string == null || string.length() <= 128) ? string : C29713x.m120068a(string, 128);
    }

    /* renamed from: a */
    public static SecureRandom m119599a() {
        return f112148c;
    }

    /* renamed from: a */
    public static String m119586a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()).getComponent().getClassName();
    }

    /* renamed from: h */
    public static String m119662h(int i11) {
        SecureRandom secureRandom = new SecureRandom();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < i11; i12++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(secureRandom.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public static boolean m119666i(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String[] m119612a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (str3.startsWith(str)) {
            str3 = str3.replace(str, "");
        }
        return str3.split(str2);
    }

    /* renamed from: i */
    public static JsonArray m119664i(Map<Thread, StackTraceElement[]> map) {
        JsonArray jsonArray = new JsonArray();
        if (map != null) {
            ArrayList<Map.Entry> arrayList = new ArrayList(map.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<Thread, StackTraceElement[]>>() { // from class: com.networkbench.agent.impl.util.ag.2
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Map.Entry<Thread, StackTraceElement[]> entry, Map.Entry<Thread, StackTraceElement[]> entry2) {
                    return (int) (entry.getKey().getId() - entry2.getKey().getId());
                }
            });
            for (Map.Entry entry : arrayList) {
                if (!((Thread) entry.getKey()).getName().equals(Thread.currentThread().getName())) {
                    StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry.getValue();
                    if (stackTraceElementArr.length > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 0; i11 < stackTraceElementArr.length; i11++) {
                            if (i11 <= NBSAgent.getStackTraceLimit()) {
                                sb2.append("\tat " + stackTraceElementArr[i11] + "\n");
                            }
                        }
                        jsonArray.add(m119583a(((Thread) entry.getKey()).getId(), ((Thread) entry.getKey()).getName(), sb2.toString()));
                    }
                }
            }
        }
        return jsonArray;
    }

    /* renamed from: b */
    public static <T> boolean m119625b(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof String) {
            return ((String) obj).length() <= 255;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() > 100) {
                return false;
            }
            return list.size() <= 0 || (list.get(0) instanceof String);
        }
        return m119635c(obj);
    }

    /* renamed from: e */
    public static HashMap<String, String> m119649e(Map<String, List<String>> map) {
        if (map != null) {
            try {
                if (map.size() != 0) {
                    HashMap<String, String> map2 = new HashMap<>();
                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                        List<String> value = entry.getValue();
                        if (value.size() > 0 && entry.getKey() != null) {
                            map2.put(entry.getKey().toLowerCase(), value.get(0));
                        }
                    }
                    return map2;
                }
            } catch (Throwable th2) {
                f112149d.mo117454a("           getHeader  has an error :" + th2);
                return null;
            }
        }
        return new HashMap<>();
    }

    /* renamed from: a */
    public static SharedPreferences m119582a(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(str, 0);
    }

    /* renamed from: c */
    public static JsonObject m119629c(Map<String, JsonObject> map) {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<String, JsonObject> entry : map.entrySet()) {
            jsonObject.add(entry.getKey(), entry.getValue());
        }
        return jsonObject;
    }

    /* renamed from: a */
    private static int m119579a(StringBuilder sb2) {
        return sb2.indexOf(C29705p.m119822v().m119833K().getPackageName());
    }

    /* renamed from: d */
    public static boolean m119642d(Context context) {
        int iM119502g = new C29677ab(context).m119502g();
        return iM119502g != -1 && iM119502g == C29295d.m117904a(context).m117912c().m119745b();
    }

    /* renamed from: a */
    public static boolean m119609a(Pattern pattern, String str) throws IOException {
        return (str == null || pattern == null || !pattern.matcher(str).matches()) ? false : true;
    }

    /* renamed from: c */
    public static String m119631c(Throwable th2) {
        if (th2 != null) {
            if (m119626b(th2)) {
                String[] strArrSplit = th2.getMessage().split(", stack:");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    return strArrSplit[0];
                }
                return "";
            }
            return th2.toString();
        }
        return "";
    }

    /* renamed from: a */
    public static boolean m119608a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equalsIgnoreCase(str2)) {
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        if (length != 0 && length2 != 0) {
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 >= length2) {
                    return true;
                }
                try {
                    if (Integer.parseInt(strArrSplit[i11]) > Integer.parseInt(strArrSplit2[i11])) {
                        return true;
                    }
                    if (Integer.parseInt(strArrSplit[i11]) != Integer.parseInt(strArrSplit2[i11])) {
                        break;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static Map<String, String> m119620b(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    map2.put(entry.getKey(), (String) value);
                } else if (value instanceof List) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('[');
                    Iterator it = ((List) value).iterator();
                    while (it.hasNext()) {
                        sb2.append(it.next().toString());
                        sb2.append(',');
                    }
                    map2.put(entry.getKey(), sb2.substring(0, sb2.length() - 1) + "]");
                } else {
                    map2.put(entry.getKey(), value.toString());
                }
            }
        }
        return map2;
    }

    /* renamed from: e */
    public static Throwable m119648e(int i11) {
        Throwable th2 = new Throwable();
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (stackTrace != null && stackTrace.length > i11) {
            StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length - i11];
            System.arraycopy(stackTrace, i11, stackTraceElementArr, 0, stackTrace.length - i11);
            th2.setStackTrace(stackTraceElementArr);
        }
        return th2;
    }

    @RequiresApi(api = 4)
    /* renamed from: c */
    public static boolean m119634c(Context context) {
        return (context.getApplicationInfo() == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    /* renamed from: c */
    public static String m119630c(View view) {
        String currentActivityName;
        if (view == null) {
            String currentActivityName2 = ScreenNameManager.getCurrentActivityName();
            Logger.debug(f112147b, "getScreenName currentActivityName:" + currentActivityName2);
            return currentActivityName2;
        }
        String strM118247b = C29370a.m118247b(view, C29370a.m118240a(view.getContext()));
        if (strM118247b != null && !strM118247b.isEmpty()) {
            currentActivityName = strM118247b.toString();
            Logger.debug(f112147b, "get screen from tingyunTag:" + currentActivityName);
        } else {
            currentActivityName = ScreenNameManager.getCurrentActivityName();
        }
        Logger.debug(f112147b, "getScreenName result:" + currentActivityName);
        return currentActivityName == null ? "" : currentActivityName;
    }

    /* renamed from: a */
    public static int m119577a(String str, long j11, long j12) {
        if (j12 > 0 && str.startsWith("https:")) {
            return (int) (j11 - j12);
        }
        return -1;
    }

    /* renamed from: a */
    public static void m119603a(Closeable... closeableArr) throws IOException {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                closeable.close();
            }
        }
    }

    /* renamed from: a */
    public static String m119585a(int i11) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i11 + "/cmdline"));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                try {
                    bufferedReader.close();
                    return line;
                } catch (Throwable th2) {
                    f112149d.mo117461e("error happend in getProcessName " + th2.getMessage());
                    return line;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    f112149d.mo117461e("error happend in getProcessName " + th.getMessage());
                    return null;
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th4) {
                            f112149d.mo117461e("error happend in getProcessName " + th4.getMessage());
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
    }

    /* renamed from: b */
    public static void m119621b(int i11) {
        try {
            if (NBSAgent.getImpl() == null || NBSAgent.getImpl().m119278p() == null) {
                return;
            }
            NBSAgent.getImpl().m119278p().m119471a(i11);
        } catch (Throwable th2) {
            f112149d.mo117455a("crash before init, set feature the min value", th2);
        }
    }

    /* renamed from: b */
    public static boolean m119626b(Throwable th2) {
        return th2 != null && th2.getClass().getName().contains("JavascriptException") && th2.getClass().getName().contains("react");
    }

    /* renamed from: b */
    public static long m119613b(File file) {
        if (file.exists()) {
            return file.isDirectory() ? m119581a(file) : file.length();
        }
        throw new IllegalArgumentException(file + " does not exist");
    }

    /* renamed from: b */
    public static String m119618b(String str, String str2) throws Throwable {
        RandomAccessFile randomAccessFile;
        String line;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                try {
                    randomAccessFile = new RandomAccessFile("/proc/" + str + "/status", "r");
                } catch (IOException e11) {
                    e = e11;
                }
                do {
                    try {
                        line = randomAccessFile.readLine();
                    } catch (IOException e12) {
                        e = e12;
                        randomAccessFile2 = randomAccessFile;
                        f112149d.mo117455a("getProcessStatus error", e);
                        if (randomAccessFile2 != null) {
                            randomAccessFile2.close();
                            return "";
                        }
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile2 = randomAccessFile;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                    if (line == null) {
                        randomAccessFile.close();
                        return "";
                    }
                } while (!line.toLowerCase().contains(str2));
                randomAccessFile.close();
                return line;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused2) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m119591a(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.getClass().getSimpleName();
    }

    /* renamed from: a */
    public static int m119578a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return 200;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = C29680ae.f112133d;
        if (!concurrentHashMap.containsKey(str)) {
            return 200;
        }
        int iIntValue = concurrentHashMap.get(str).intValue();
        if (z11) {
            concurrentHashMap.remove(str);
        }
        return iIntValue;
    }

    @RequiresApi(api = 16)
    /* renamed from: a */
    public static String m119587a(Context context, boolean z11) {
        if (context == null || NBSAgent.getImpl() == null) {
            return "";
        }
        try {
            JsonObject jsonObject = new JsonObject();
            System.currentTimeMillis();
            if (NBSAgent.getDeviceInformation() != null) {
                jsonObject.addProperty(AdvertisementOption.PRIORITY_VALID_TIME, NBSAgent.getDeviceInformation().getCpuModel());
                jsonObject.addProperty("arch", NBSAgent.getDeviceInformation().getCpuArch());
            } else {
                jsonObject.addProperty(AdvertisementOption.PRIORITY_VALID_TIME, C29220b.m117303d());
                jsonObject.addProperty("arch", C29220b.m117294a());
            }
            jsonObject.addProperty("pu", (Number) 0);
            if (C29705p.m119822v().m119844V()) {
                C29220b.m117297a(context, jsonObject);
                jsonObject.addProperty("sp_free", C29220b.m117298b());
            } else {
                jsonObject.addProperty("mem", Long.valueOf(C29220b.m117308i(context)));
                jsonObject.addProperty("sp", Long.valueOf(C29220b.m117301c()));
            }
            long jM117302d = C29220b.m117302d(context);
            if (jM117302d != -1) {
                jsonObject.addProperty("gps", Long.valueOf(jM117302d));
            }
            try {
                if (C29220b.m117304e(context) != -1) {
                    jsonObject.addProperty("bt", Integer.valueOf(C29220b.m117304e(context)));
                }
            } catch (Throwable unused) {
            }
            jsonObject.addProperty("orui", Integer.valueOf(C29220b.m117293a(context)));
            JsonObject jsonObjectM117356a = C29225e.m117356a();
            if (jsonObjectM117356a != null) {
                jsonObject.add("cust", jsonObjectM117356a);
            }
            if (z11) {
                jsonObject.add("tr", m119628c());
            }
            System.currentTimeMillis();
            return jsonObject.toString();
        } catch (Exception e11) {
            f112149d.mo117455a("getADDITIONAL_INFO error :", e11);
            return "";
        }
    }

    /* renamed from: b */
    public static void m119622b(Closeable... closeableArr) throws IOException {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e11) {
                    C29245h.m117475c("Closeable... io  error :", e11);
                }
            }
        }
    }

    /* renamed from: b */
    public static String m119616b(View view) {
        f112146a = false;
        return m119652f(view);
    }

    /* renamed from: b */
    public static JsonObject m119614b(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            JsonElement value = entry.getValue();
            if ((value instanceof JsonObject) && m119604a((JsonObject) value)) {
                value = new JsonPrimitive("");
            }
            jsonObject2.add(entry.getKey(), value);
        }
        return jsonObject2;
    }

    /* renamed from: a */
    public static byte[] m119610a(int i11, int i12) {
        byte[] bArr = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i13] = (byte) ((i11 >> (((i12 - 1) - i13) * 8)) & 255);
        }
        return bArr;
    }

    /* renamed from: a */
    public static int m119580a(byte... bArr) {
        if (bArr != null) {
            int length = bArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                i11 |= (bArr[i12] & 255) << (((length - 1) - i12) * 8);
            }
            return i11;
        }
        throw new NumberFormatException("byte[] convert to int: bytes is illegal!");
    }

    /* renamed from: a */
    public static byte[] m119611a(String str, int i11) {
        String[] strArrSplit = str.split("\\.");
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 >= strArrSplit.length) {
                bArr[i12] = 0;
            } else {
                bArr[i12] = m119610a(Integer.parseInt(strArrSplit[i12]), 1)[0];
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static JsonObject m119584a(Map<String, Object> map) {
        if (map != null && map.size() >= 1) {
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    jsonObject.add(key, null);
                } else if (value instanceof Number) {
                    jsonObject.add(key, new JsonPrimitive(value));
                } else if (value instanceof List) {
                    List list = (List) value;
                    int size = list.size();
                    JsonArray jsonArray = new JsonArray();
                    for (int i11 = 0; i11 < size; i11++) {
                        jsonArray.add(new JsonPrimitive((String) list.get(i11)));
                    }
                    jsonObject.add(key, jsonArray);
                } else {
                    jsonObject.add(key, new JsonPrimitive(value.toString()));
                }
            }
            return jsonObject;
        }
        return new JsonObject();
    }

    /* renamed from: a */
    public static String m119588a(View view) {
        String simpleName;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(view);
        for (ViewParent parent = view.getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            arrayList.add((ViewGroup) parent);
        }
        int size = arrayList.size();
        View view2 = (View) arrayList.get(size - 1);
        if (!(view2.getParent() instanceof View)) {
            simpleName = view2.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        if (view2 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2;
            for (int i11 = size - 2; i11 >= 0; i11--) {
                View view3 = (View) arrayList.get(i11);
                String simpleName2 = view3.getClass().getSimpleName();
                int iIndexOfChild = viewGroup.indexOfChild(view3);
                if (viewGroup instanceof AdapterView) {
                    iIndexOfChild += ((AdapterView) viewGroup).getFirstVisiblePosition();
                }
                if (!(view3 instanceof ViewGroup)) {
                    break;
                }
                simpleName = simpleName + "/" + simpleName2 + "[" + iIndexOfChild + "]";
                viewGroup = (ViewGroup) view3;
            }
        }
        return simpleName;
    }

    /* renamed from: a */
    public static String m119593a(HashMap<String, String> map) {
        if (map == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : map.keySet()) {
            stringBuffer.append("key:" + str + "value:" + map.get(str) + "--------");
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static void m119601a(JsonArray jsonArray, String str) {
        if (!TextUtils.isEmpty(str)) {
            jsonArray.add(new JsonPrimitive(str));
        } else {
            jsonArray.add(new JsonPrimitive(""));
        }
    }

    /* renamed from: a */
    public static void m119602a(JsonObject jsonObject, Map<String, Object> map, HashMap<String, String> map2) {
        if (map != null) {
            jsonObject.add(ConfigurationName.RESPONSE_HEADERS, HarvestableObject.fromMap(map).asJson());
        }
        if (map2 == null || !C29705p.m119822v().m119844V()) {
            return;
        }
        jsonObject.add(ConfigurationName.REQUEST_HEADERS, HarvestableObject.fromMapString(map2).asJson());
    }

    /* renamed from: a */
    public static StringBuilder m119595a(int i11, Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        Throwable cause = th2.getCause();
        if (cause != null) {
            th2 = cause;
        }
        int i12 = 0;
        while (th2 != null) {
            sb2.append("Caused by: " + th2.toString() + "\n");
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int i13 = 0;
            while (true) {
                if (i13 >= stackTrace.length) {
                    break;
                }
                if (i12 >= i11) {
                    sb2.append("\t... ");
                    sb2.append(stackTrace.length - i13);
                    sb2.append(" more");
                    f112149d.mo117454a("sDepth is" + i12);
                    break;
                }
                i12++;
                sb2.append("\tat " + stackTrace[i13] + "\n");
                i13++;
            }
            th2 = th2.getCause();
        }
        return sb2;
    }

    /* renamed from: a */
    public static StringBuilder m119597a(Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        Throwable cause = th2.getCause();
        if (cause != null) {
            th2 = cause;
        }
        sb2.append("Caused by: " + m119631c(th2));
        sb2.append(m119640d(th2));
        return sb2;
    }

    /* renamed from: a */
    private static JsonArray m119583a(long j11, String str, String str2) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        jsonArray.add(new JsonPrimitive(str));
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        return jsonArray;
    }

    /* renamed from: a */
    public static Method m119598a(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = null;
        while (cls != null) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
            if (declaredMethod != null) {
                return declaredMethod;
            }
            cls = cls.getSuperclass();
        }
        return declaredMethod;
    }

    /* renamed from: a */
    public static boolean m119607a(Class cls) {
        if (cls == null) {
            return false;
        }
        return cls.isAnnotationPresent(NBSInstrumented.class);
    }

    /* renamed from: a */
    public static long m119581a(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                long jM119613b = 0;
                if (fileArrListFiles == null) {
                    return 0L;
                }
                for (File file2 : fileArrListFiles) {
                    jM119613b += m119613b(file2);
                }
                return jM119613b;
            }
            throw new IllegalArgumentException(file + " is not a directory");
        }
        throw new IllegalArgumentException(file + " does not exist");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0069 A[EXC_TOP_SPLITTER, PHI: r3 r6
  0x0069: PHI (r3v5 java.io.FileInputStream) = (r3v3 java.io.FileInputStream), (r3v6 java.io.FileInputStream) binds: [B:41:0x0067, B:52:0x0088] A[DONT_GENERATE, DONT_INLINE]
  0x0069: PHI (r6v9 ??) = (r6v7 ??), (r6v11 ??) binds: [B:41:0x0067, B:52:0x0088] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.networkbench.agent.impl.d.e] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.FileOutputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m119605a(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream((File) file);
                try {
                    file = new FileOutputStream(file2, true);
                } catch (FileNotFoundException e11) {
                    e = e11;
                    file = 0;
                } catch (IOException e12) {
                    e = e12;
                    file = 0;
                } catch (Throwable th2) {
                    th = th2;
                    file = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e13) {
            e = e13;
            file = 0;
        } catch (IOException e14) {
            e = e14;
            file = 0;
        } catch (Throwable th4) {
            th = th4;
            file = 0;
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 >= 0) {
                    file.write(bArr, 0, i11);
                    file.flush();
                } else {
                    try {
                        break;
                    } catch (Throwable unused) {
                        f112149d.mo117461e("inputStream close error");
                    }
                }
            }
            fileInputStream.close();
            try {
                file.close();
            } catch (Throwable unused2) {
                f112149d.mo117461e("outputStream close error");
            }
            return true;
        } catch (FileNotFoundException e15) {
            e = e15;
            fileInputStream2 = fileInputStream;
            file = file;
            f112149d.mo117455a("file not find", e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Throwable unused3) {
                    f112149d.mo117461e("inputStream close error");
                }
            }
            if (file != 0) {
                try {
                    file.close();
                } catch (Throwable unused4) {
                    file = f112149d;
                    file.mo117461e("outputStream close error");
                }
            }
            return false;
        } catch (IOException e16) {
            e = e16;
            fileInputStream2 = fileInputStream;
            file = file;
            f112149d.mo117455a("IOException", e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Throwable unused5) {
                    f112149d.mo117461e("inputStream close error");
                }
            }
            if (file != 0) {
            }
            return false;
        } catch (Throwable th5) {
            th = th5;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Throwable unused6) {
                    f112149d.mo117461e("inputStream close error");
                }
            }
            if (file != 0) {
                try {
                    file.close();
                    throw th;
                } catch (Throwable unused7) {
                    f112149d.mo117461e("outputStream close error");
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static void m119600a(long j11, String str) throws IOException {
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                if (j11 > new File(str).length()) {
                    return;
                }
                f112149d.mo117454a("droplength:" + j11 + ", dest fileName:" + str);
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "rw");
                try {
                    f112149d.mo117454a("before seek filePointer:" + randomAccessFile2.getFilePointer());
                    randomAccessFile2.seek(j11);
                    f112149d.mo117454a("after seek filePointer:" + randomAccessFile2.getFilePointer());
                    int length = (int) (randomAccessFile2.length() - randomAccessFile2.getFilePointer());
                    byte[] bArr = new byte[length];
                    randomAccessFile2.read(bArr);
                    f112149d.mo117454a("remainBytes length:" + length);
                    randomAccessFile2.getChannel().truncate(0L);
                    randomAccessFile2.seek(0L);
                    randomAccessFile2.write(bArr);
                    randomAccessFile2.close();
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    try {
                        f112149d.mo117455a("error truncate file failed", th);
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                    } catch (Throwable th3) {
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException unused2) {
        }
    }

    /* renamed from: a */
    private static String m119589a(ViewGroup viewGroup, View view) throws NullPointerException {
        String row = NBSActionInstrumentation.getRow(view);
        if (row != null && !row.isEmpty()) {
            if (f112146a) {
                return row;
            }
            f112146a = true;
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return String.valueOf(viewGroup.indexOfChild(view));
    }

    /* renamed from: a */
    public static boolean m119606a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: a */
    public static StringBuilder m119596a(int i11, StackTraceElement[] stackTraceElementArr, int i12) {
        StringBuilder sb2 = new StringBuilder();
        if (stackTraceElementArr != null) {
            int i13 = 0;
            for (int i14 = 0; i14 < stackTraceElementArr.length; i14++) {
                if (i14 > i12) {
                    if (i13 >= i11) {
                        sb2.append("\t... ");
                        sb2.append(stackTraceElementArr.length - i14);
                        sb2.append(" more");
                        f112149d.mo117454a("sDepth is" + i13);
                        return sb2;
                    }
                    i13++;
                    sb2.append("\tat " + stackTraceElementArr[i14] + "\n");
                }
            }
        }
        return sb2;
    }

    /* renamed from: a */
    public static boolean m119604a(JsonObject jsonObject) {
        return jsonObject == null || jsonObject.entrySet().isEmpty();
    }
}
