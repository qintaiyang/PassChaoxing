package cn.fly.tools.p053b;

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
import cn.fly.commons.C2858e;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2875r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p052a.C2924f;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ReflectHelper;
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
public class C2940j {

    /* renamed from: a */
    static volatile IBinder f4079a = null;

    /* renamed from: b */
    private static volatile int f4080b = Integer.MIN_VALUE;

    /* renamed from: c */
    private static volatile int f4081c = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[Catch: all -> 0x0049, PHI: r2
  0x0045: PHI (r2v5 java.util.Set<java.lang.String>) = (r2v1 java.util.Set<java.lang.String>), (r2v7 java.util.Set<java.lang.String>) binds: [B:25:0x0062, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0049, blocks: (B:15:0x003f, B:17:0x0045, B:20:0x004b, B:24:0x005e, B:7:0x0015, B:9:0x002e, B:11:0x0034, B:14:0x003b), top: B:43:0x000f, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b A[Catch: all -> 0x0049, PHI: r2
  0x004b: PHI (r2v3 java.util.Set<java.lang.String>) = (r2v1 java.util.Set<java.lang.String>), (r2v7 java.util.Set<java.lang.String>) binds: [B:25:0x0062, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0049, blocks: (B:15:0x003f, B:17:0x0045, B:20:0x004b, B:24:0x005e, B:7:0x0015, B:9:0x002e, B:11:0x0034, B:14:0x003b), top: B:43:0x000f, inners: #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Set<String> m4592a(Context context, int i9) {
        HandlerThread handlerThread = new HandlerThread("M-H-XPL-1");
        handlerThread.start();
        Set<String> setM4594a = null;
        try {
            try {
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().m4629d(th);
                    if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 18) {
                    }
                } catch (Throwable th2) {
                    try {
                        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 18) {
                            handlerThread.quitSafely();
                        } else {
                            handlerThread.quit();
                        }
                    } catch (Throwable th3) {
                        FlyLog.getInstance().m4629d(th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            FlyLog.getInstance().m4629d(th4);
        }
        if (i9 != 1) {
            if (i9 == 4) {
                if (!C2870m.m3590a("005 fh(h*fkiffi").equalsIgnoreCase(C2933c.m4413a(context).m4418d().mo4294p()) && m4595a()) {
                    setM4594a = m4593a(context, handlerThread);
                }
            }
            if (C2963DH.SyncMtd.getOSVersionIntForFly() < 18) {
                handlerThread.quitSafely();
            } else {
                handlerThread.quit();
            }
            return setM4594a;
        }
        setM4594a = m4594a(context, true, handlerThread);
        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 18) {
        }
        return setM4594a;
    }

    /* renamed from: b */
    private static Parcelable.Creator<?> m4596b() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(C2870m.m3590a("030fgPfeflfmfkfefnMe>fm=gkhgk*fn l%fhfnin>fePgjNf!glDh(ggAg?ghfm")), C2870m.m3590a("007_gfilikhfheijil"));
    }

    /* renamed from: c */
    private static int m4597c() {
        if (f4081c != Integer.MIN_VALUE) {
            return f4081c;
        }
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 17) {
            try {
                int iIntValue = ((Integer) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C2870m.m3590a("021fg_feflfmfkfefnfmhkfngmhkWhCflhmTfg%fe%ih")), C2870m.m3590a("009Lgl(hk7gmhkJh^flggfe"), new Object[]{Integer.valueOf(Process.myUid())}, new Class[]{Integer.TYPE})).intValue();
                f4081c = iIntValue;
                return iIntValue;
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static Set<String> m4593a(Context context, HandlerThread handlerThread) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (C2858e.m3504b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C2870m.m3590a("002Jfk+g") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                m4589a(context, C2870m.m3590a("007lfeYgjKf]gl5h"), new String[]{C2870m.m3590a("004iCfkhk0k"), "packages"}, file2, file3, file4, handlerThread);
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
                        try {
                            String strM3590a = C2870m.m3590a("008lfeZgj,fNgl2hm");
                            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                String strTrim = line.trim();
                                if (strTrim.length() > strM3590a.length() && strTrim.substring(0, strM3590a.length()).equalsIgnoreCase(strM3590a)) {
                                    String strTrim2 = strTrim.substring(strM3590a.length()).trim();
                                    if (!TextUtils.isEmpty(strTrim2)) {
                                        hashSet.add(strTrim2);
                                    }
                                }
                            }
                            C2875r.m3633a(bufferedReader, inputStreamReader, fileInputStream);
                            file2.delete();
                            file3.delete();
                            file4.delete();
                            return hashSet;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader2 = bufferedReader;
                            C2875r.m3633a(bufferedReader2, inputStreamReader, fileInputStream);
                            file2.delete();
                            file3.delete();
                            file4.delete();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStreamReader = null;
                    }
                } else {
                    C2875r.m3633a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th5) {
                th = th5;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Set<String> m4594a(Context context, boolean z9, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (C2858e.m3504b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C2870m.m3590a("002Ofk-g") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                if (z9) {
                    m4589a(context, C2870m.m3590a("007lfeMgjQf-glFh"), new String[]{C2870m.m3590a("016,fgfi^hGflgejm?fekQfkfffkUkUfkYhHhk"), "-a", C2870m.m3590a("026fg9feflfmfkfefnfk8gkhgkMfn<fek@fkfm6g;fnjehfgggi"), "--user", "0"}, file2, file3, file4, handlerThread);
                } else {
                    m4589a(context, C2870m.m3590a("007lfeCgj;f^glCh"), new String[]{C2870m.m3590a("016Wfgfi=h2flgejm2fek=fkfffkFkZfk(h2hk"), "-a", C2870m.m3590a("026fg=feflfmfkfefnfk2gkhgk)fn$fekHfkfm]gUfnjehfgggi"), "-c", C2870m.m3590a("032fg]feflfmfkfefnfk-gkhgk?fnUefkhFglfmflgefnhghfgmgigfhmikil"), "--user", "0"}, file2, file3, file4, handlerThread);
                }
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        String strM3590a = C2870m.m3590a("012lfeEgj*f9gl?hFgiHfNfh=h+kk");
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            String strTrim = line.trim();
                            if (strTrim.length() > strM3590a.length() && strTrim.substring(0, strM3590a.length()).equalsIgnoreCase(strM3590a)) {
                                String strTrim2 = strTrim.substring(strM3590a.length()).trim();
                                if (!TextUtils.isEmpty(strTrim2)) {
                                    hashSet.add(strTrim2);
                                }
                            }
                        }
                        C2875r.m3633a(bufferedReader, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        return hashSet;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        C2875r.m3633a(bufferedReader2, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        throw th;
                    }
                }
                C2875r.m3633a(null, null, null);
                file2.delete();
                file3.delete();
                file4.delete();
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int m4589a(Context context, String str, String[] strArr, File file, File file2, File file3, HandlerThread handlerThread) throws Throwable {
        char c10;
        char c11;
        char c12;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object objM4180a;
        FileOutputStream fileOutputStream3;
        FileOutputStream fileOutputStream4 = null;
        try {
            IBinder iBinder = (IBinder) C2924f.m4164a(context).m4181a(C2870m.m3590a("025fg,feflfmfkfefnfmhkfngn)hAflfffk^eh3jeYfgf4glGh]fl"), (Object) null, C2870m.m3590a("010(glThkUgn5h>flfffk>eh"), new Class[]{String.class}, new Object[]{str}, IBinder.class, (Class<?>) null);
            if (iBinder == null || (objM4180a = C2924f.m4164a(context).m4180a(C2870m.m3590a("024fgIfeflfmfkfefnfmhkfngn2jhiiFgf!fii.hh?feXgj"))) == null) {
                C2875r.m3633a(null, null, null);
                return -1;
            }
            FileOutputStream fileOutputStream5 = new FileOutputStream(file);
            try {
                fileOutputStream2 = new FileOutputStream(file2);
                try {
                    fileOutputStream3 = new FileOutputStream(file3);
                    try {
                        try {
                            c10 = 2;
                            try {
                                c11 = 1;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream3;
                                c11 = 1;
                                c12 = 0;
                                fileOutputStream4 = fileOutputStream5;
                                Closeable[] closeableArr = new Closeable[3];
                                closeableArr[c12] = fileOutputStream4;
                                closeableArr[c11] = fileOutputStream2;
                                closeableArr[c10] = fileOutputStream;
                                C2875r.m3633a(closeableArr);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream3;
                            c10 = 2;
                            c11 = 1;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = fileOutputStream3;
                        c10 = 2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c10 = 2;
                    c11 = 1;
                    c12 = 0;
                    fileOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                c10 = 2;
                c11 = 1;
                c12 = 0;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
            try {
                c12 = 0;
                try {
                    fileOutputStream = fileOutputStream3;
                    try {
                        C2924f.m4164a(context).m4179a(IBinder.class, iBinder, C2870m.m3590a("012FhkCjhiiTgffmfhfhGfgGfe"), new Class[]{FileDescriptor.class, FileDescriptor.class, FileDescriptor.class, String[].class, Class.forName(C2870m.m3590a("024fgVfeflfmfkfefnfmhkfngnEjhiiTgf=fii+hhSfe*gj")), ResultReceiver.class}, new Object[]{fileOutputStream5.getFD(), fileOutputStream2.getFD(), fileOutputStream3.getFD(), strArr, objM4180a, new ResultReceiver(new Handler(handlerThread.getLooper()))}, (Class<?>) null, (Class<?>) null);
                        C2875r.m3633a(fileOutputStream5, fileOutputStream2, fileOutputStream);
                        return 0;
                    } catch (Throwable th6) {
                        th = th6;
                        fileOutputStream4 = fileOutputStream5;
                        Closeable[] closeableArr2 = new Closeable[3];
                        closeableArr2[c12] = fileOutputStream4;
                        closeableArr2[c11] = fileOutputStream2;
                        closeableArr2[c10] = fileOutputStream;
                        C2875r.m3633a(closeableArr2);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    fileOutputStream = fileOutputStream3;
                }
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = fileOutputStream3;
                c12 = 0;
                fileOutputStream4 = fileOutputStream5;
                Closeable[] closeableArr22 = new Closeable[3];
                closeableArr22[c12] = fileOutputStream4;
                closeableArr22[c11] = fileOutputStream2;
                closeableArr22[c10] = fileOutputStream;
                C2875r.m3633a(closeableArr22);
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            c10 = 2;
            c11 = 1;
            c12 = 0;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
    }

    /* renamed from: a */
    public static Object m4590a(Context context, String str, int i9) throws Throwable {
        return m4591a(context, str, i9, m4597c(), m4588a(context));
    }

    /* renamed from: a */
    private static Object m4591a(Context context, String str, int i9, int i10, int i11) throws Throwable {
        if (C2963DH.SyncMtd.getOSVersionInt() < 23) {
            return null;
        }
        if (f4079a == null) {
            f4079a = (IBinder) C2924f.m4164a(context).m4181a(C2870m.m3590a("025fg=feflfmfkfefnfmhkfngn^h!flfffk4ehJje=fgf=gl0h:fl"), (Object) null, C2870m.m3590a("010Agl1hk5gnIhXflfffk2eh"), new Class[]{String.class}, new Object[]{C2870m.m3590a("007lfeJgjHf:gl,h")}, IBinder.class, (Class<?>) null);
        }
        if (f4079a == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C2870m.m3590a("034fgCfeflfmfkfefn0e3fmGgkhgk fnTlXfhfnggin[feFgjIfPglMhHjeLfgfPglXhXfl"));
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            parcelObtain.writeInt(i10);
            f4079a.transact(i11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readTypedObject(m4596b());
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            C2924f.m4164a(context).m4185b(context);
        }
    }

    /* renamed from: a */
    private static int m4588a(Context context) throws Throwable {
        if (f4080b != Integer.MIN_VALUE) {
            return f4080b;
        }
        try {
            f4080b = ((Integer) C2924f.m4164a(context).m4182a(C2870m.m3590a("034fg@feflfmfkfefn e?fm_gkhgk,fn2l,fhfngginLfeJgjNf%glWh@jeUfgf+glWh,fl") + "$" + C2870m.m3590a("004GgnLk<fihh"), C2870m.m3590a("0268heilhfgignhfgfheggijgifjgl9hk'inNfeLgjMfYgl%h9gg+gRghfm"), null, Integer.TYPE, 3)).intValue();
            return f4080b;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return f4080b;
        }
    }

    /* renamed from: a */
    public static boolean m4595a() {
        try {
            if (C2870m.m3590a("006jEfiLfWhiBhBfk").equalsIgnoreCase(C2963DH.SyncMtd.getManufacturerForFly())) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final int[] iArr = new int[1];
                C2963DH.requester(FlySDK.getContext()).getHmOsDetailedVer().request(new C2963DH.DHResponder() { // from class: cn.fly.tools.b.j.1
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse) {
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
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return true;
        }
    }
}
