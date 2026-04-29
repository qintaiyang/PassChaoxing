package cn.fly.commons;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import cn.fly.FlySDK;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2792r {

    /* renamed from: a */
    private static volatile String f3176a;

    /* renamed from: b */
    private static final byte[] f3177b = new byte[0];

    /* renamed from: a */
    public static Context m3349a() {
        try {
            Object objM3364b = m3364b();
            if (objM3364b != null) {
                return (Context) ReflectHelper.invokeInstanceMethod(objM3364b, C2714l.m2750a("014*fk8gj,ge;kkh@ej6dej[ejel?f"), new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    /* renamed from: b */
    public static Object m3364b() {
        final ReflectHelper.a<Void, Object> aVar = new ReflectHelper.a<Void, Object>() { // from class: cn.fly.commons.r.1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object m3374a(Void r4) {
                return ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2714l.m2750a("026ef>edekelejedemFekk!emge5dj1ejeeej]j[fdgd_i*ek4ge^ed"), (String) null), C2714l.m2750a("021d5ehekek,gfj0ge4djRejeeejFjAfdgd_iOekFgeBed"), (Object) null, new Object[0]);
            }
        };
        Object objA = aVar.a((Object) null);
        if (objA != null) {
            return objA;
        }
        final Object obj = new Object();
        final Object[] objArr = new Object[1];
        synchronized (obj) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.r.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    synchronized (obj) {
                        try {
                            objArr[0] = aVar.a((Object) null);
                        } finally {
                            try {
                                return false;
                            } finally {
                            }
                        }
                    }
                    return false;
                }
            });
            try {
                obj.wait();
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
            }
        }
        return objArr[0];
    }

    /* renamed from: c */
    public static Object m3369c(String str) throws Throwable {
        return ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C2714l.m2750a("0174ihJeReeWeWemEhef+fkemhkehKfjPejeg>g")), C2714l.m2750a("010Mfk5gjDhkehVfjBejegZg"), new Object[0]), C2714l.m2750a("004gDfjXgd"), new Object[]{str}, new Class[]{String.class});
    }

    /* renamed from: d */
    public static Object m3371d(String str) {
        try {
            return FlySDK.getContext().getSystemService(str);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    /* renamed from: cn.fly.commons.r$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f3182a;

        static {
            int[] iArr = new int[InternationalDomain.values().length];
            f3182a = iArr;
            try {
                iArr[InternationalDomain.JP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3182a[InternationalDomain.US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: d */
    public static String m3372d() {
        if (TextUtils.isEmpty(f3176a)) {
            synchronized (f3177b) {
                try {
                    if (TextUtils.isEmpty(f3176a)) {
                        f3176a = new cn.fly.tools.utils.c(FlySDK.getContext()).a();
                    }
                } finally {
                }
            }
        }
        return f3176a;
    }

    /* renamed from: e */
    public static boolean m3373e() {
        if (DH.SyncMtd.getOSVersionInt() >= 36) {
            return true;
        }
        try {
            String systemProperties = DH.SyncMtd.getSystemProperties("ro.build.version.release_or_codename");
            if (TextUtils.equals("Baklava", systemProperties)) {
                return true;
            }
            if (Integer.parseInt(systemProperties) >= 16) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: a */
    public static void m3361a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
        }
    }

    /* renamed from: c */
    public static byte[] m3370c() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        Throwable th;
        try {
            SecureRandom secureRandom = new SecureRandom();
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeLong(secureRandom.nextLong());
                    dataOutputStream.writeLong(secureRandom.nextLong());
                    dataOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    m3361a(dataOutputStream, byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    m3361a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                th = th;
                m3361a(dataOutputStream, byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        }
    }

    /* renamed from: a */
    public static void m3358a(final cn.fly.tools.utils.d<ArrayList<HashMap<String, Object>>> dVar) {
        DH.requester(FlySDK.getContext()).getMwlfo().getMbcdi().request(new DH.DHResponder() { // from class: cn.fly.commons.r.3
            public void onResponse(DH.DHResponse dHResponse) {
                ArrayList arrayList = new ArrayList();
                try {
                    ArrayList mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        ArrayList<String> arrayListM2992h = C2728c.m2992h();
                        if (arrayListM2992h != null && !arrayListM2992h.isEmpty()) {
                            String mbcdi = dHResponse.getMbcdi();
                            Iterator it = mwlfo.iterator();
                            while (it.hasNext()) {
                                HashMap map = (HashMap) it.next();
                                Object obj = map.get(C2714l.m2750a("005Tgkfmfmffgm"));
                                if (obj != null && String.valueOf(obj).equals(mbcdi)) {
                                    map.put(C2714l.m2750a("010?eieiei%dAehekfeel_ff"), Boolean.TRUE);
                                    mbcdi = null;
                                }
                                HashMap map2 = new HashMap();
                                Iterator<String> it2 = arrayListM2992h.iterator();
                                while (it2.hasNext()) {
                                    String next = it2.next();
                                    Object obj2 = map.get(next);
                                    if (obj2 != null) {
                                        map2.put(next, obj2);
                                    }
                                }
                                if (!map2.isEmpty()) {
                                    arrayList.add(map2);
                                }
                            }
                        }
                        dVar.a((Object) null);
                        return;
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().w(th);
                }
                cn.fly.tools.utils.d dVar2 = dVar;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                dVar2.a(arrayList);
            }
        });
    }

    /* renamed from: a */
    public static String m3353a(String str) {
        return m3355a(str, false);
    }

    /* renamed from: a */
    public static String m3355a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM2750a = "";
        if (str.startsWith(C2714l.m2750a("007ijjklmm"))) {
            str = str.replace(C2714l.m2750a("007ijjklmm"), "");
        }
        if (str.startsWith("https://")) {
            str = str.replace("https://", "");
        }
        if (FlySDK.checkV6()) {
            strM2750a = C2714l.m2750a("002Seeii");
        } else {
            int i2 = AnonymousClass4.f3182a[FlySDK.getDmn().ordinal()];
            if (i2 == 1) {
                strM2750a = "jp";
            } else if (i2 == 2) {
                strM2750a = C2714l.m2750a("002(ehgj");
            }
        }
        if (TextUtils.isEmpty(strM2750a)) {
            return m3366b(C2714l.m2750a("007ijjklmm") + str, z);
        }
        if (str.startsWith(strM2750a + ".")) {
            return m3366b(C2714l.m2750a("007ijjklmm") + str, z);
        }
        return m3366b(C2714l.m2750a("007ijjklmm") + strM2750a + "-" + str, z);
    }

    /* renamed from: b */
    public static String m3365b(String str) {
        return m3366b(str, false);
    }

    /* renamed from: b */
    public static String m3366b(String str, boolean z) {
        Uri uri;
        String scheme;
        String str2;
        try {
            if (!TextUtils.isEmpty(str)) {
                boolean zCheckFH = FlySDK.checkFH(z);
                if (!zCheckFH) {
                    if (DH.SyncMtd.getOSVersionIntForFly() >= 23 && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
                    }
                }
                String strTrim = str.trim();
                if (!strTrim.startsWith(C2714l.m2750a("007ijjklmm")) || (uri = Uri.parse(strTrim.trim())) == null || (scheme = uri.getScheme()) == null || !scheme.equals(C2714l.m2750a("004ijjk"))) {
                    return strTrim;
                }
                String host = uri.getHost();
                String path = uri.getPath();
                String query = uri.getQuery();
                String str3 = "";
                if (host != null) {
                    int port = uri.getPort();
                    StringBuilder sb = new StringBuilder();
                    sb.append(host);
                    if (port <= 0 || port == 80) {
                        str2 = "";
                    } else {
                        str2 = ":" + port;
                    }
                    sb.append(str2);
                    host = sb.toString();
                    if (!zCheckFH && DH.SyncMtd.getOSVersionIntForFly() >= 24 && ((Boolean) ReflectHelper.invokeInstanceMethod(NetworkSecurityPolicy.getInstance(), C2714l.m2750a("027_ejgjfeThge;ek*jg fj7j+gdekMe;fgfgejBd hm9gUekegej$jjg.ed"), new Object[]{host})).booleanValue()) {
                        return strTrim;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https://");
                sb2.append(host);
                if (path == null) {
                    path = "";
                }
                sb2.append(path);
                if (query != null) {
                    str3 = "?" + query;
                }
                sb2.append(str3);
                return sb2.toString();
            }
            return str;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return str;
        }
    }

    /* renamed from: a */
    public static void m3359a(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            m3368b(file);
            return;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str : list) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    m3359a(file2);
                } else {
                    m3368b(file2);
                }
            }
            m3368b(file);
            return;
        }
        m3368b(file);
    }

    /* renamed from: b */
    public static void m3367b(View view) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).toggleSoftInputFromWindow(view.getWindowToken(), 2, 0);
    }

    /* renamed from: b */
    private static void m3368b(File file) {
        ReflectHelper.invokeInstanceMethod(file, C2714l.m2750a("006;ed)ghgjg"), (Object[]) null, (Class[]) null, (Object) null);
    }

    /* renamed from: a */
    public static void m3357a(View view) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: a */
    public static Intent m3350a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return DH.SyncMtd.getOSVersionIntForFly() < 33 ? (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2714l.m2750a("016;ek;g0fkejgjLjgNekhkBgdg>ejeeRgTek"), new Object[]{broadcastReceiver, intentFilter}, new Class[]{BroadcastReceiver.class, IntentFilter.class}, (Object) null) : (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2714l.m2750a("0160ekRg8fkejgjVjgYekhkYgdgFejeeUg^ek"), new Object[]{broadcastReceiver, intentFilter, 4}, new Class[]{BroadcastReceiver.class, IntentFilter.class, Integer.TYPE}, (Object) null);
    }

    /* renamed from: a */
    public static void m3356a(BroadcastReceiver broadcastReceiver) {
        ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2714l.m2750a("018*eh*fRekHg:fkejgjAjg'ekhk@gdgEejee*g5ek"), new Object[]{broadcastReceiver}, new Class[]{BroadcastReceiver.class}, (Object) null);
    }

    /* renamed from: a */
    public static boolean m3362a(long j2, long j3) {
        if (j2 <= 0 || j3 <= 0) {
            return false;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return simpleDateFormat.format(new Date(j2)).equals(simpleDateFormat.format(new Date(j3)));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    /* renamed from: a */
    public static Object m3351a(File file, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i2 = fileInputStream.read(bArr2);
                if (i2 != -1) {
                    byteArrayOutputStream.write(bArr2, 0, i2);
                } else {
                    Object objM3352a = m3352a(bArr, byteArrayOutputStream.toByteArray());
                    m3361a(byteArrayOutputStream, fileInputStream);
                    return objM3352a;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().d(th);
                m3361a(byteArrayOutputStream, fileInputStream);
                return null;
            } catch (Throwable th4) {
                m3361a(byteArrayOutputStream, fileInputStream);
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public static Object m3352a(byte[] bArr, byte[] bArr2) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        if (bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(Data.paddingDecode(bArr, bArr2));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    m3361a(objectInputStream, byteArrayInputStream);
                    return object;
                } catch (Throwable th2) {
                    th = th2;
                    m3361a(objectInputStream, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th = th4;
            objectInputStream = null;
        }
    }

    /* renamed from: a */
    public static byte[] m3363a(byte[] bArr, Object obj) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (obj != null) {
            ObjectOutputStream objectOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream2.writeObject(obj);
                        byte[] bArrAES128Encode = Data.AES128Encode(bArr, byteArrayOutputStream.toByteArray());
                        m3361a(objectOutputStream2, byteArrayOutputStream);
                        return bArrAES128Encode;
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream = objectOutputStream2;
                        m3361a(objectOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } else {
            return new byte[0];
        }
    }

    /* renamed from: a */
    public static void m3360a(File file, byte[] bArr, Object obj) {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            byte[] bArrM3363a = m3363a(bArr, obj);
            if (bArrM3363a.length > 0) {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedOutputStream.write(bArrM3363a);
                    bufferedOutputStream.flush();
                    bufferedOutputStream2 = bufferedOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    try {
                        FlyLog.getInstance().d(th);
                        m3361a(bufferedOutputStream2, fileOutputStream);
                        return;
                    } catch (Throwable th3) {
                        m3361a(bufferedOutputStream2, fileOutputStream);
                        throw th3;
                    }
                }
            } else {
                fileOutputStream = null;
            }
            m3361a(bufferedOutputStream2, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: a */
    public static String m3354a(String str, int i2) throws NumberFormatException {
        int i3;
        int i4 = 0;
        int i5 = 3;
        if (str.startsWith("00")) {
            i3 = Integer.parseInt(str.substring(2, 3));
        } else if (str.startsWith("0")) {
            i3 = Integer.parseInt(str.substring(1, 3));
        } else {
            i3 = Integer.parseInt(str.substring(0, 3));
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[i3];
        boolean z = true;
        while (i5 < charArray.length) {
            char c2 = charArray[i5];
            if (c2 < 'a') {
                z = !z;
            } else {
                if (z) {
                    iArr[i4] = c2 - i2;
                } else {
                    int i6 = (c2 - i2) * 10;
                    iArr[i4] = i6;
                    i5++;
                    iArr[i4] = i6 + (charArray[i5] - i2);
                }
                int i7 = iArr[i4];
                i4++;
            }
            i5++;
        }
        return C2774d.m3198a(iArr);
    }
}
