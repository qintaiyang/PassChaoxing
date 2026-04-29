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
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3002c;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;
import com.alibaba.android.arouter.utils.C3209b;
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
public class C2875r {

    /* renamed from: a */
    private static volatile String f3418a;

    /* renamed from: b */
    private static final byte[] f3419b = new byte[0];

    /* renamed from: a */
    public static Context m3621a() {
        try {
            Object objM3636b = m3636b();
            if (objM3636b != null) {
                return (Context) ReflectHelper.invokeInstanceMethod(objM3636b, C2797l.m3050a("014*fk8gj,ge;kkh@ej6dej[ejel?f"), new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    /* renamed from: b */
    public static Object m3636b() {
        final ReflectHelper.InterfaceC2985a<Void, Object> interfaceC2985a = new ReflectHelper.InterfaceC2985a<Void, Object>() { // from class: cn.fly.commons.r.1
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC2985a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo3646a(Void r42) {
                return ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2797l.m3050a("026ef>edekelejedemFekk!emge5dj1ejeeej]j[fdgd_i*ek4ge^ed"), null), C2797l.m3050a("021d5ehekek,gfj0ge4djRejeeejFjAfdgd_iOekFgeBed"), null, new Object[0]);
            }
        };
        Object objMo3646a = interfaceC2985a.mo3646a(null);
        if (objMo3646a != null) {
            return objMo3646a;
        }
        final Object obj = new Object();
        final Object[] objArr = new Object[1];
        synchronized (obj) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.r.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    synchronized (obj) {
                        try {
                            objArr[0] = interfaceC2985a.mo3646a(null);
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
                FlyLog.getInstance().m4645w(th);
            }
        }
        return objArr[0];
    }

    /* renamed from: c */
    public static Object m3641c(String str) throws Throwable {
        return ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C2797l.m3050a("0174ihJeReeWeWemEhef+fkemhkehKfjPejeg>g")), C2797l.m3050a("010Mfk5gjDhkehVfjBejegZg"), new Object[0]), C2797l.m3050a("004gDfjXgd"), new Object[]{str}, new Class[]{String.class});
    }

    /* renamed from: d */
    public static Object m3643d(String str) {
        try {
            return FlySDK.getContext().getSystemService(str);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    /* renamed from: cn.fly.commons.r$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f3424a;

        static {
            int[] iArr = new int[InternationalDomain.values().length];
            f3424a = iArr;
            try {
                iArr[InternationalDomain.JP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3424a[InternationalDomain.US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: d */
    public static String m3644d() {
        if (TextUtils.isEmpty(f3418a)) {
            synchronized (f3419b) {
                try {
                    if (TextUtils.isEmpty(f3418a)) {
                        f3418a = new C3002c(FlySDK.getContext()).m4949a();
                    }
                } finally {
                }
            }
        }
        return f3418a;
    }

    /* renamed from: e */
    public static boolean m3645e() {
        if (C2963DH.SyncMtd.getOSVersionInt() >= 36) {
            return true;
        }
        try {
            String systemProperties = C2963DH.SyncMtd.getSystemProperties("ro.build.version.release_or_codename");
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
    public static void m3633a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                }
            }
        }
    }

    /* renamed from: c */
    public static byte[] m3642c() throws Throwable {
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
                    m3633a(dataOutputStream, byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    m3633a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                th = th;
                m3633a(dataOutputStream, byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        }
    }

    /* renamed from: a */
    public static void m3630a(final AbstractC3003d<ArrayList<HashMap<String, Object>>> abstractC3003d) {
        C2963DH.requester(FlySDK.getContext()).getMwlfo().getMbcdi().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.r.3
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                ArrayList arrayList = new ArrayList();
                try {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        ArrayList<String> arrayListM3280h = C2811c.m3280h();
                        if (arrayListM3280h != null && !arrayListM3280h.isEmpty()) {
                            String mbcdi = dHResponse.getMbcdi();
                            Iterator<HashMap<String, Object>> it = mwlfo.iterator();
                            while (it.hasNext()) {
                                HashMap<String, Object> next = it.next();
                                Object obj = next.get(C2797l.m3050a("005Tgkfmfmffgm"));
                                if (obj != null && String.valueOf(obj).equals(mbcdi)) {
                                    next.put(C2797l.m3050a("010?eieiei%dAehekfeel_ff"), Boolean.TRUE);
                                    mbcdi = null;
                                }
                                HashMap map = new HashMap();
                                Iterator<String> it2 = arrayListM3280h.iterator();
                                while (it2.hasNext()) {
                                    String next2 = it2.next();
                                    Object obj2 = next.get(next2);
                                    if (obj2 != null) {
                                        map.put(next2, obj2);
                                    }
                                }
                                if (!map.isEmpty()) {
                                    arrayList.add(map);
                                }
                            }
                        }
                        abstractC3003d.mo3001a(null);
                        return;
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().m4645w(th);
                }
                AbstractC3003d abstractC3003d2 = abstractC3003d;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                abstractC3003d2.mo3001a(arrayList);
            }
        });
    }

    /* renamed from: a */
    public static String m3625a(String str) {
        return m3627a(str, false);
    }

    /* renamed from: a */
    public static String m3627a(String str, boolean z9) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM3050a = "";
        if (str.startsWith(C2797l.m3050a("007ijjklmm"))) {
            str = str.replace(C2797l.m3050a("007ijjklmm"), "");
        }
        if (str.startsWith("https://")) {
            str = str.replace("https://", "");
        }
        if (FlySDK.checkV6()) {
            strM3050a = C2797l.m3050a("002Seeii");
        } else {
            int i9 = AnonymousClass4.f3424a[FlySDK.getDmn().ordinal()];
            if (i9 == 1) {
                strM3050a = "jp";
            } else if (i9 == 2) {
                strM3050a = C2797l.m3050a("002(ehgj");
            }
        }
        if (TextUtils.isEmpty(strM3050a)) {
            return m3638b(C2797l.m3050a("007ijjklmm") + str, z9);
        }
        if (str.startsWith(strM3050a + C3209b.f5673h)) {
            return m3638b(C2797l.m3050a("007ijjklmm") + str, z9);
        }
        return m3638b(C2797l.m3050a("007ijjklmm") + strM3050a + "-" + str, z9);
    }

    /* renamed from: b */
    public static String m3637b(String str) {
        return m3638b(str, false);
    }

    /* renamed from: b */
    public static String m3638b(String str, boolean z9) {
        Uri uri;
        String scheme;
        String str2;
        try {
            if (!TextUtils.isEmpty(str)) {
                boolean zCheckFH = FlySDK.checkFH(z9);
                if (!zCheckFH) {
                    if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 23 && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
                    }
                }
                String strTrim = str.trim();
                if (!strTrim.startsWith(C2797l.m3050a("007ijjklmm")) || (uri = Uri.parse(strTrim.trim())) == null || (scheme = uri.getScheme()) == null || !scheme.equals(C2797l.m3050a("004ijjk"))) {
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
                    if (!zCheckFH && C2963DH.SyncMtd.getOSVersionIntForFly() >= 24 && ((Boolean) ReflectHelper.invokeInstanceMethod(NetworkSecurityPolicy.getInstance(), C2797l.m3050a("027_ejgjfeThge;ek*jg fj7j+gdekMe;fgfgejBd hm9gUekegej$jjg.ed"), host)).booleanValue()) {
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
            FlyLog.getInstance().m4629d(th);
            return str;
        }
    }

    /* renamed from: a */
    public static void m3631a(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            m3640b(file);
            return;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str : list) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    m3631a(file2);
                } else {
                    m3640b(file2);
                }
            }
            m3640b(file);
            return;
        }
        m3640b(file);
    }

    /* renamed from: b */
    public static void m3639b(View view) {
        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).toggleSoftInputFromWindow(view.getWindowToken(), 2, 0);
    }

    /* renamed from: b */
    private static void m3640b(File file) {
        ReflectHelper.invokeInstanceMethod(file, C2797l.m3050a("006;ed)ghgjg"), null, null, null);
    }

    /* renamed from: a */
    public static void m3629a(View view) {
        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: a */
    public static Intent m3622a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return C2963DH.SyncMtd.getOSVersionIntForFly() < 33 ? (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2797l.m3050a("016;ek;g0fkejgjLjgNekhkBgdg>ejeeRgTek"), new Object[]{broadcastReceiver, intentFilter}, new Class[]{BroadcastReceiver.class, IntentFilter.class}, null) : (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2797l.m3050a("0160ekRg8fkejgjVjgYekhkYgdgFejeeUg^ek"), new Object[]{broadcastReceiver, intentFilter, 4}, new Class[]{BroadcastReceiver.class, IntentFilter.class, Integer.TYPE}, null);
    }

    /* renamed from: a */
    public static void m3628a(BroadcastReceiver broadcastReceiver) {
        ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C2797l.m3050a("018*eh*fRekHg:fkejgjAjg'ekhk@gdgEejee*g5ek"), new Object[]{broadcastReceiver}, new Class[]{BroadcastReceiver.class}, null);
    }

    /* renamed from: a */
    public static boolean m3634a(long j9, long j10) {
        if (j9 <= 0 || j10 <= 0) {
            return false;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return simpleDateFormat.format(new Date(j9)).equals(simpleDateFormat.format(new Date(j10)));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return false;
        }
    }

    /* renamed from: a */
    public static Object m3623a(File file, byte[] bArr) {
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
                int i9 = fileInputStream.read(bArr2);
                if (i9 != -1) {
                    byteArrayOutputStream.write(bArr2, 0, i9);
                } else {
                    Object objM3624a = m3624a(bArr, byteArrayOutputStream.toByteArray());
                    m3633a(byteArrayOutputStream, fileInputStream);
                    return objM3624a;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().m4629d(th);
                m3633a(byteArrayOutputStream, fileInputStream);
                return null;
            } catch (Throwable th4) {
                m3633a(byteArrayOutputStream, fileInputStream);
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public static Object m3624a(byte[] bArr, byte[] bArr2) throws Throwable {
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
                    m3633a(objectInputStream, byteArrayInputStream);
                    return object;
                } catch (Throwable th2) {
                    th = th2;
                    m3633a(objectInputStream, byteArrayInputStream);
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
    public static byte[] m3635a(byte[] bArr, Object obj) throws Throwable {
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
                        m3633a(objectOutputStream2, byteArrayOutputStream);
                        return bArrAES128Encode;
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream = objectOutputStream2;
                        m3633a(objectOutputStream, byteArrayOutputStream);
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
    public static void m3632a(File file, byte[] bArr, Object obj) {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            byte[] bArrM3635a = m3635a(bArr, obj);
            if (bArrM3635a.length > 0) {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedOutputStream.write(bArrM3635a);
                    bufferedOutputStream.flush();
                    bufferedOutputStream2 = bufferedOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    try {
                        FlyLog.getInstance().m4629d(th);
                        m3633a(bufferedOutputStream2, fileOutputStream);
                        return;
                    } catch (Throwable th3) {
                        m3633a(bufferedOutputStream2, fileOutputStream);
                        throw th3;
                    }
                }
            } else {
                fileOutputStream = null;
            }
            m3633a(bufferedOutputStream2, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: a */
    public static String m3626a(String str, int i9) throws NumberFormatException {
        int i10;
        int i11 = 0;
        int i12 = 3;
        if (str.startsWith("00")) {
            i10 = Integer.parseInt(str.substring(2, 3));
        } else if (str.startsWith("0")) {
            i10 = Integer.parseInt(str.substring(1, 3));
        } else {
            i10 = Integer.parseInt(str.substring(0, 3));
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[i10];
        boolean z9 = true;
        while (i12 < charArray.length) {
            char c10 = charArray[i12];
            if (c10 < 'a') {
                z9 = !z9;
            } else {
                if (z9) {
                    iArr[i11] = c10 - i9;
                } else {
                    int i13 = (c10 - i9) * 10;
                    iArr[i11] = i13;
                    i12++;
                    iArr[i11] = i13 + (charArray[i12] - i9);
                }
                int i14 = iArr[i11];
                i11++;
            }
            i12++;
        }
        return C2857d.m3477a(iArr);
    }
}
