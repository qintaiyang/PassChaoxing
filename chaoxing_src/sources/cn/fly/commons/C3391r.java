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
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3518c;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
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
import l30.C37317b;

/* renamed from: cn.fly.commons.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3391r {

    /* renamed from: a */
    private static volatile String f5125a;

    /* renamed from: b */
    private static final byte[] f5126b = new byte[0];

    /* renamed from: a */
    public static Context m6912a() {
        try {
            Object objM6927b = m6927b();
            if (objM6927b != null) {
                return (Context) ReflectHelper.invokeInstanceMethod(objM6927b, C3313l.m6341a("014*fk8gj,ge;kkh@ej6dej[ejel?f"), new Object[0]);
            }
            return null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* renamed from: b */
    public static Object m6927b() {
        final ReflectHelper.InterfaceC3501a<Void, Object> interfaceC3501a = new ReflectHelper.InterfaceC3501a<Void, Object>() { // from class: cn.fly.commons.r.1
            @Override // cn.fly.tools.utils.ReflectHelper.InterfaceC3501a
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo6937a(Void r42) {
                return ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C3313l.m6341a("026ef>edekelejedemFekk!emge5dj1ejeeej]j[fdgd_i*ek4ge^ed"), null), C3313l.m6341a("021d5ehekek,gfj0ge4djRejeeejFjAfdgd_iOekFgeBed"), null, new Object[0]);
            }
        };
        Object objMo6937a = interfaceC3501a.mo6937a(null);
        if (objMo6937a != null) {
            return objMo6937a;
        }
        final Object obj = new Object();
        final Object[] objArr = new Object[1];
        synchronized (obj) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.r.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    synchronized (obj) {
                        try {
                            objArr[0] = interfaceC3501a.mo6937a(null);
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
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
            }
        }
        return objArr[0];
    }

    /* renamed from: c */
    public static Object m6932c(String str) throws Throwable {
        return ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C3313l.m6341a("0174ihJeReeWeWemEhef+fkemhkehKfjPejeg>g")), C3313l.m6341a("010Mfk5gjDhkehVfjBejegZg"), new Object[0]), C3313l.m6341a("004gDfjXgd"), new Object[]{str}, new Class[]{String.class});
    }

    /* renamed from: d */
    public static Object m6934d(String str) {
        try {
            return FlySDK.getContext().getSystemService(str);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* renamed from: cn.fly.commons.r$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f5131a;

        static {
            int[] iArr = new int[InternationalDomain.values().length];
            f5131a = iArr;
            try {
                iArr[InternationalDomain.JP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5131a[InternationalDomain.US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: d */
    public static String m6935d() {
        if (TextUtils.isEmpty(f5125a)) {
            synchronized (f5126b) {
                try {
                    if (TextUtils.isEmpty(f5125a)) {
                        f5125a = new C3518c(FlySDK.getContext()).m8240a();
                    }
                } finally {
                }
            }
        }
        return f5125a;
    }

    /* renamed from: e */
    public static boolean m6936e() {
        if (C3479DH.SyncMtd.getOSVersionInt() >= 36) {
            return true;
        }
        try {
            String systemProperties = C3479DH.SyncMtd.getSystemProperties("ro.build.version.release_or_codename");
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
    public static void m6924a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
        }
    }

    /* renamed from: c */
    public static byte[] m6933c() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        Throwable th2;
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
                    m6924a(dataOutputStream, byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th3) {
                    th2 = th3;
                    m6924a(dataOutputStream, byteArrayOutputStream);
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
                dataOutputStream = null;
                th2 = th;
                m6924a(dataOutputStream, byteArrayOutputStream);
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        }
    }

    /* renamed from: a */
    public static void m6921a(final AbstractC3519d<ArrayList<HashMap<String, Object>>> abstractC3519d) {
        C3479DH.requester(FlySDK.getContext()).getMwlfo().getMbcdi().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.r.3
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                ArrayList arrayList = new ArrayList();
                try {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        ArrayList<String> arrayListM6571h = C3327c.m6571h();
                        if (arrayListM6571h != null && !arrayListM6571h.isEmpty()) {
                            String mbcdi = dHResponse.getMbcdi();
                            Iterator<HashMap<String, Object>> it = mwlfo.iterator();
                            while (it.hasNext()) {
                                HashMap<String, Object> next = it.next();
                                Object obj = next.get(C3313l.m6341a("005Tgkfmfmffgm"));
                                if (obj != null && String.valueOf(obj).equals(mbcdi)) {
                                    next.put(C3313l.m6341a("010?eieiei%dAehekfeel_ff"), Boolean.TRUE);
                                    mbcdi = null;
                                }
                                HashMap map = new HashMap();
                                Iterator<String> it2 = arrayListM6571h.iterator();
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
                        abstractC3519d.mo6292a(null);
                        return;
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7936w(th2);
                }
                AbstractC3519d abstractC3519d2 = abstractC3519d;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                abstractC3519d2.mo6292a(arrayList);
            }
        });
    }

    /* renamed from: a */
    public static String m6916a(String str) {
        return m6918a(str, false);
    }

    /* renamed from: a */
    public static String m6918a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM6341a = "";
        if (str.startsWith(C3313l.m6341a("007ijjklmm"))) {
            str = str.replace(C3313l.m6341a("007ijjklmm"), "");
        }
        if (str.startsWith("https://")) {
            str = str.replace("https://", "");
        }
        if (FlySDK.checkV6()) {
            strM6341a = C3313l.m6341a("002Seeii");
        } else {
            int i11 = AnonymousClass4.f5131a[FlySDK.getDmn().ordinal()];
            if (i11 == 1) {
                strM6341a = "jp";
            } else if (i11 == 2) {
                strM6341a = C3313l.m6341a("002(ehgj");
            }
        }
        if (TextUtils.isEmpty(strM6341a)) {
            return m6929b(C3313l.m6341a("007ijjklmm") + str, z11);
        }
        if (str.startsWith(strM6341a + C3734b.f7400h)) {
            return m6929b(C3313l.m6341a("007ijjklmm") + str, z11);
        }
        return m6929b(C3313l.m6341a("007ijjklmm") + strM6341a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str, z11);
    }

    /* renamed from: b */
    public static String m6928b(String str) {
        return m6929b(str, false);
    }

    /* renamed from: b */
    public static String m6929b(String str, boolean z11) {
        Uri uri;
        String scheme;
        String str2;
        try {
            if (!TextUtils.isEmpty(str)) {
                boolean zCheckFH = FlySDK.checkFH(z11);
                if (!zCheckFH) {
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 23 && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
                    }
                }
                String strTrim = str.trim();
                if (!strTrim.startsWith(C3313l.m6341a("007ijjklmm")) || (uri = Uri.parse(strTrim.trim())) == null || (scheme = uri.getScheme()) == null || !scheme.equals(C3313l.m6341a("004ijjk"))) {
                    return strTrim;
                }
                String host = uri.getHost();
                String path = uri.getPath();
                String query = uri.getQuery();
                String str3 = "";
                if (host != null) {
                    int port = uri.getPort();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(host);
                    if (port <= 0 || port == 80) {
                        str2 = "";
                    } else {
                        str2 = Constants.COLON_SEPARATOR + port;
                    }
                    sb2.append(str2);
                    host = sb2.toString();
                    if (!zCheckFH && C3479DH.SyncMtd.getOSVersionIntForFly() >= 24 && ((Boolean) ReflectHelper.invokeInstanceMethod(NetworkSecurityPolicy.getInstance(), C3313l.m6341a("027_ejgjfeThge;ek*jg fj7j+gdekMe;fgfgejBd hm9gUekegej$jjg.ed"), host)).booleanValue()) {
                        return strTrim;
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("https://");
                sb3.append(host);
                if (path == null) {
                    path = "";
                }
                sb3.append(path);
                if (query != null) {
                    str3 = "?" + query;
                }
                sb3.append(str3);
                return sb3.toString();
            }
            return str;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return str;
        }
    }

    /* renamed from: a */
    public static void m6922a(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            m6931b(file);
            return;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str : list) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    m6922a(file2);
                } else {
                    m6931b(file2);
                }
            }
            m6931b(file);
            return;
        }
        m6931b(file);
    }

    /* renamed from: b */
    public static void m6930b(View view) {
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).toggleSoftInputFromWindow(view.getWindowToken(), 2, 0);
    }

    /* renamed from: b */
    private static void m6931b(File file) {
        ReflectHelper.invokeInstanceMethod(file, C3313l.m6341a("006;ed)ghgjg"), null, null, null);
    }

    /* renamed from: a */
    public static void m6920a(View view) {
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: a */
    public static Intent m6913a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return C3479DH.SyncMtd.getOSVersionIntForFly() < 33 ? (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C3313l.m6341a("016;ek;g0fkejgjLjgNekhkBgdg>ejeeRgTek"), new Object[]{broadcastReceiver, intentFilter}, new Class[]{BroadcastReceiver.class, IntentFilter.class}, null) : (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C3313l.m6341a("0160ekRg8fkejgjVjgYekhkYgdgFejeeUg^ek"), new Object[]{broadcastReceiver, intentFilter, 4}, new Class[]{BroadcastReceiver.class, IntentFilter.class, Integer.TYPE}, null);
    }

    /* renamed from: a */
    public static void m6919a(BroadcastReceiver broadcastReceiver) {
        ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), C3313l.m6341a("018*eh*fRekHg:fkejgjAjg'ekhk@gdgEejee*g5ek"), new Object[]{broadcastReceiver}, new Class[]{BroadcastReceiver.class}, null);
    }

    /* renamed from: a */
    public static boolean m6925a(long j11, long j12) {
        if (j11 <= 0 || j12 <= 0) {
            return false;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
            return simpleDateFormat.format(new Date(j11)).equals(simpleDateFormat.format(new Date(j12)));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static Object m6914a(File file, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr2);
                if (i11 != -1) {
                    byteArrayOutputStream.write(bArr2, 0, i11);
                } else {
                    Object objM6915a = m6915a(bArr, byteArrayOutputStream.toByteArray());
                    m6924a(byteArrayOutputStream, fileInputStream);
                    return objM6915a;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            try {
                FlyLog.getInstance().m7920d(th);
                m6924a(byteArrayOutputStream, fileInputStream);
                return null;
            } catch (Throwable th5) {
                m6924a(byteArrayOutputStream, fileInputStream);
                throw th5;
            }
        }
    }

    /* renamed from: a */
    public static Object m6915a(byte[] bArr, byte[] bArr2) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th2;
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
                    m6924a(objectInputStream, byteArrayInputStream);
                    return object;
                } catch (Throwable th3) {
                    th2 = th3;
                    m6924a(objectInputStream, byteArrayInputStream);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                objectInputStream = null;
            }
        } catch (Throwable th5) {
            byteArrayInputStream = null;
            th2 = th5;
            objectInputStream = null;
        }
    }

    /* renamed from: a */
    public static byte[] m6926a(byte[] bArr, Object obj) throws Throwable {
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
                        m6924a(objectOutputStream2, byteArrayOutputStream);
                        return bArrAES128Encode;
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = objectOutputStream2;
                        m6924a(objectOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
            }
        } else {
            return new byte[0];
        }
    }

    /* renamed from: a */
    public static void m6923a(File file, byte[] bArr, Object obj) {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            byte[] bArrM6926a = m6926a(bArr, obj);
            if (bArrM6926a.length > 0) {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedOutputStream.write(bArrM6926a);
                    bufferedOutputStream.flush();
                    bufferedOutputStream2 = bufferedOutputStream;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream2 = bufferedOutputStream;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        m6924a(bufferedOutputStream2, fileOutputStream);
                        return;
                    } catch (Throwable th4) {
                        m6924a(bufferedOutputStream2, fileOutputStream);
                        throw th4;
                    }
                }
            } else {
                fileOutputStream = null;
            }
            m6924a(bufferedOutputStream2, fileOutputStream);
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* renamed from: a */
    public static String m6917a(String str, int i11) throws NumberFormatException {
        int i12;
        int i13 = 0;
        int i14 = 3;
        if (str.startsWith("00")) {
            i12 = Integer.parseInt(str.substring(2, 3));
        } else if (str.startsWith("0")) {
            i12 = Integer.parseInt(str.substring(1, 3));
        } else {
            i12 = Integer.parseInt(str.substring(0, 3));
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[i12];
        boolean z11 = true;
        while (i14 < charArray.length) {
            char c11 = charArray[i14];
            if (c11 < 'a') {
                z11 = !z11;
            } else {
                if (z11) {
                    iArr[i13] = c11 - i11;
                } else {
                    int i15 = (c11 - i11) * 10;
                    iArr[i13] = i15;
                    i14++;
                    iArr[i13] = i15 + (charArray[i14] - i11);
                }
                int i16 = iArr[i13];
                i13++;
            }
            i14++;
        }
        return C3373d.m6768a(iArr);
    }
}
