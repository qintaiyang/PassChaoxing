package cn.fly.tools.p086b;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import cn.fly.FlySDK;
import cn.fly.commons.C3374e;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p085a.C3440f;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ReflectHelper;
import com.taobao.accs.common.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.tools.b.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3456j {

    /* renamed from: a */
    static volatile IBinder f5786a = null;

    /* renamed from: b */
    private static volatile int f5787b = Integer.MIN_VALUE;

    /* renamed from: c */
    private static volatile int f5788c = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[Catch: all -> 0x0049, PHI: r2
  0x0045: PHI (r2v5 java.util.Set<java.lang.String>) = (r2v1 java.util.Set<java.lang.String>), (r2v7 java.util.Set<java.lang.String>) binds: [B:25:0x0062, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0049, blocks: (B:15:0x003f, B:17:0x0045, B:20:0x004b, B:24:0x005e, B:7:0x0015, B:9:0x002e, B:11:0x0034, B:14:0x003b), top: B:43:0x000f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b A[Catch: all -> 0x0049, PHI: r2
  0x004b: PHI (r2v3 java.util.Set<java.lang.String>) = (r2v1 java.util.Set<java.lang.String>), (r2v7 java.util.Set<java.lang.String>) binds: [B:25:0x0062, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0049, blocks: (B:15:0x003f, B:17:0x0045, B:20:0x004b, B:24:0x005e, B:7:0x0015, B:9:0x002e, B:11:0x0034, B:14:0x003b), top: B:43:0x000f, inners: #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Set<String> m7883a(Context context, int i11) {
        HandlerThread handlerThread = new HandlerThread("M-H-XPL-1");
        handlerThread.start();
        Set<String> setM7885a = null;
        try {
            try {
            } catch (Throwable th2) {
                try {
                    FlyLog.getInstance().m7920d(th2);
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 18) {
                    }
                } catch (Throwable th3) {
                    try {
                        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 18) {
                            handlerThread.quitSafely();
                        } else {
                            handlerThread.quit();
                        }
                    } catch (Throwable th4) {
                        FlyLog.getInstance().m7920d(th4);
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            FlyLog.getInstance().m7920d(th5);
        }
        if (i11 != 1) {
            if (i11 == 4) {
                if (!C3386m.m6881a("005 fh(h*fkiffi").equalsIgnoreCase(C3449c.m7704a(context).m7709d().mo7585p()) && m7886a()) {
                    setM7885a = m7884a(context, handlerThread);
                }
            }
            if (C3479DH.SyncMtd.getOSVersionIntForFly() < 18) {
                handlerThread.quitSafely();
            } else {
                handlerThread.quit();
            }
            return setM7885a;
        }
        setM7885a = m7885a(context, true, handlerThread);
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 18) {
        }
        return setM7885a;
    }

    /* renamed from: b */
    private static Parcelable.Creator<?> m7887b() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(C3386m.m6881a("030fgPfeflfmfkfefnMe>fm=gkhgk*fn l%fhfnin>fePgjNf!glDh(ggAg?ghfm")), C3386m.m6881a("007_gfilikhfheijil"));
    }

    /* renamed from: c */
    private static int m7888c() {
        if (f5788c != Integer.MIN_VALUE) {
            return f5788c;
        }
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 17) {
            try {
                int iIntValue = ((Integer) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C3386m.m6881a("021fg_feflfmfkfefnfmhkfngmhkWhCflhmTfg%fe%ih")), C3386m.m6881a("009Lgl(hk7gmhkJh^flggfe"), new Object[]{Integer.valueOf(Process.myUid())}, new Class[]{Integer.TYPE})).intValue();
                f5788c = iIntValue;
                return iIntValue;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static Set<String> m7884a(Context context, HandlerThread handlerThread) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (C3374e.m6795b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C3386m.m6881a("002Jfk+g") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                m7880a(context, C3386m.m6881a("007lfeYgjKf]gl5h"), new String[]{C3386m.m6881a("004iCfkhk0k"), Constants.KEY_PACKAGES}, file2, file3, file4, handlerThread);
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                        try {
                            String strM6881a = C3386m.m6881a("008lfeZgj,fNgl2hm");
                            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                String strTrim = line.trim();
                                if (strTrim.length() > strM6881a.length() && strTrim.substring(0, strM6881a.length()).equalsIgnoreCase(strM6881a)) {
                                    String strTrim2 = strTrim.substring(strM6881a.length()).trim();
                                    if (!TextUtils.isEmpty(strTrim2)) {
                                        hashSet.add(strTrim2);
                                    }
                                }
                            }
                            C3391r.m6924a(bufferedReader, inputStreamReader, fileInputStream);
                            file2.delete();
                            file3.delete();
                            file4.delete();
                            return hashSet;
                        } catch (Throwable th4) {
                            th2 = th4;
                            bufferedReader2 = bufferedReader;
                            C3391r.m6924a(bufferedReader2, inputStreamReader, fileInputStream);
                            file2.delete();
                            file3.delete();
                            file4.delete();
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        inputStreamReader = null;
                    }
                } else {
                    C3391r.m6924a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th6) {
                th2 = th6;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Set<String> m7885a(Context context, boolean z11, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (C3374e.m6795b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C3386m.m6881a("002Ofk-g") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                if (z11) {
                    m7880a(context, C3386m.m6881a("007lfeMgjQf-glFh"), new String[]{C3386m.m6881a("016,fgfi^hGflgejm?fekQfkfffkUkUfkYhHhk"), "-a", C3386m.m6881a("026fg9feflfmfkfefnfk8gkhgkMfn<fek@fkfm6g;fnjehfgggi"), "--user", "0"}, file2, file3, file4, handlerThread);
                } else {
                    m7880a(context, C3386m.m6881a("007lfeCgj;f^glCh"), new String[]{C3386m.m6881a("016Wfgfi=h2flgejm2fek=fkfffkFkZfk(h2hk"), "-a", C3386m.m6881a("026fg=feflfmfkfefnfk2gkhgk)fn$fekHfkfm]gUfnjehfgggi"), "-c", C3386m.m6881a("032fg]feflfmfkfefnfk-gkhgk?fnUefkhFglfmflgefnhghfgmgigfhmikil"), "--user", "0"}, file2, file3, file4, handlerThread);
                }
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                    try {
                        String strM6881a = C3386m.m6881a("012lfeEgj*f9gl?hFgiHfNfh=h+kk");
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            String strTrim = line.trim();
                            if (strTrim.length() > strM6881a.length() && strTrim.substring(0, strM6881a.length()).equalsIgnoreCase(strM6881a)) {
                                String strTrim2 = strTrim.substring(strM6881a.length()).trim();
                                if (!TextUtils.isEmpty(strTrim2)) {
                                    hashSet.add(strTrim2);
                                }
                            }
                        }
                        C3391r.m6924a(bufferedReader, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        return hashSet;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader2 = bufferedReader;
                        C3391r.m6924a(bufferedReader2, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        throw th;
                    }
                }
                C3391r.m6924a(null, null, null);
                file2.delete();
                file3.delete();
                file4.delete();
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int m7880a(Context context, String str, String[] strArr, File file, File file2, File file3, HandlerThread handlerThread) throws Throwable {
        char c11;
        char c12;
        char c13;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object objM7471a;
        FileOutputStream fileOutputStream3;
        FileOutputStream fileOutputStream4 = null;
        try {
            IBinder iBinder = (IBinder) C3440f.m7455a(context).m7472a(C3386m.m6881a("025fg,feflfmfkfefnfmhkfngn)hAflfffk^eh3jeYfgf4glGh]fl"), (Object) null, C3386m.m6881a("010(glThkUgn5h>flfffk>eh"), new Class[]{String.class}, new Object[]{str}, IBinder.class, (Class<?>) null);
            if (iBinder == null || (objM7471a = C3440f.m7455a(context).m7471a(C3386m.m6881a("024fgIfeflfmfkfefnfmhkfngn2jhiiFgf!fii.hh?feXgj"))) == null) {
                C3391r.m6924a(null, null, null);
                return -1;
            }
            FileOutputStream fileOutputStream5 = new FileOutputStream(file);
            try {
                fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream3 = new FileOutputStream(file3);
                    try {
                        try {
                            c11 = 2;
                            try {
                                c12 = 1;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream3;
                                c12 = 1;
                                c13 = 0;
                                fileOutputStream4 = fileOutputStream5;
                                Closeable[] closeableArr = new Closeable[3];
                                closeableArr[c13] = fileOutputStream4;
                                closeableArr[c12] = fileOutputStream2;
                                closeableArr[c11] = fileOutputStream;
                                C3391r.m6924a(closeableArr);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = fileOutputStream3;
                            c11 = 2;
                            c12 = 1;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream3;
                        c11 = 2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    c11 = 2;
                    c12 = 1;
                    c13 = 0;
                    fileOutputStream = null;
                }
            } catch (Throwable th6) {
                th = th6;
                c11 = 2;
                c12 = 1;
                c13 = 0;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
            try {
                c13 = 0;
                try {
                    fileOutputStream = fileOutputStream3;
                    try {
                        C3440f.m7455a(context).m7470a(IBinder.class, iBinder, C3386m.m6881a("012FhkCjhiiTgffmfhfhGfgGfe"), new Class[]{FileDescriptor.class, FileDescriptor.class, FileDescriptor.class, String[].class, Class.forName(C3386m.m6881a("024fgVfeflfmfkfefnfmhkfngnEjhiiTgf=fii+hhSfe*gj")), ResultReceiver.class}, new Object[]{fileOutputStream5.getFD(), fileOutputStream2.getFD(), fileOutputStream3.getFD(), strArr, objM7471a, new ResultReceiver(new Handler(handlerThread.getLooper()))}, (Class<?>) null, (Class<?>) null);
                        C3391r.m6924a(fileOutputStream5, fileOutputStream2, fileOutputStream);
                        return 0;
                    } catch (Throwable th7) {
                        th = th7;
                        fileOutputStream4 = fileOutputStream5;
                        Closeable[] closeableArr2 = new Closeable[3];
                        closeableArr2[c13] = fileOutputStream4;
                        closeableArr2[c12] = fileOutputStream2;
                        closeableArr2[c11] = fileOutputStream;
                        C3391r.m6924a(closeableArr2);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    fileOutputStream = fileOutputStream3;
                }
            } catch (Throwable th9) {
                th = th9;
                fileOutputStream = fileOutputStream3;
                c13 = 0;
                fileOutputStream4 = fileOutputStream5;
                Closeable[] closeableArr22 = new Closeable[3];
                closeableArr22[c13] = fileOutputStream4;
                closeableArr22[c12] = fileOutputStream2;
                closeableArr22[c11] = fileOutputStream;
                C3391r.m6924a(closeableArr22);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            c11 = 2;
            c12 = 1;
            c13 = 0;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
    }

    /* renamed from: a */
    public static Object m7881a(Context context, String str, int i11) throws Throwable {
        return m7882a(context, str, i11, m7888c(), m7879a(context));
    }

    /* renamed from: a */
    private static Object m7882a(Context context, String str, int i11, int i12, int i13) throws Throwable {
        if (C3479DH.SyncMtd.getOSVersionInt() < 23) {
            return null;
        }
        if (f5786a == null) {
            f5786a = (IBinder) C3440f.m7455a(context).m7472a(C3386m.m6881a("025fg=feflfmfkfefnfmhkfngn^h!flfffk4ehJje=fgf=gl0h:fl"), (Object) null, C3386m.m6881a("010Agl1hk5gnIhXflfffk2eh"), new Class[]{String.class}, new Object[]{C3386m.m6881a("007lfeJgjHf:gl,h")}, IBinder.class, (Class<?>) null);
        }
        if (f5786a == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3386m.m6881a("034fgCfeflfmfkfefn0e3fmGgkhgk fnTlXfhfnggin[feFgjIfPglMhHjeLfgfPglXhXfl"));
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i11);
            parcelObtain.writeInt(i12);
            f5786a.transact(i13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readTypedObject(m7887b());
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C3440f.m7455a(context).m7476b(context);
        }
    }

    /* renamed from: a */
    private static int m7879a(Context context) throws Throwable {
        if (f5787b != Integer.MIN_VALUE) {
            return f5787b;
        }
        try {
            f5787b = ((Integer) C3440f.m7455a(context).m7473a(C3386m.m6881a("034fg@feflfmfkfefn e?fm_gkhgk,fn2l,fhfngginLfeJgjNf%glWh@jeUfgf+glWh,fl") + "$" + C3386m.m6881a("004GgnLk<fihh"), C3386m.m6881a("0268heilhfgignhfgfheggijgifjgl9hk'inNfeLgjMfYgl%h9gg+gRghfm"), null, Integer.TYPE, 3)).intValue();
            return f5787b;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return f5787b;
        }
    }

    /* renamed from: a */
    public static boolean m7886a() {
        try {
            if (C3386m.m6881a("006jEfiLfWhiBhBfk").equalsIgnoreCase(C3479DH.SyncMtd.getManufacturerForFly())) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final int[] iArr = new int[1];
                C3479DH.requester(FlySDK.getContext()).getHmOsDetailedVer().request(new C3479DH.DHResponder() { // from class: cn.fly.tools.b.j.1
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse) {
                        String hmOsDetailedVer = dHResponse.getHmOsDetailedVer();
                        if (hmOsDetailedVer == null) {
                            hmOsDetailedVer = "";
                        }
                        iArr[0] = "3.0.0.200".compareTo(hmOsDetailedVer);
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await();
                if (iArr[0] <= 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return true;
        }
    }
}
