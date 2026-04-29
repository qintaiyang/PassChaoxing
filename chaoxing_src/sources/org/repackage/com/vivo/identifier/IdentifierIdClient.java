package org.repackage.com.vivo.identifier;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p1096xr.C41468i;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class IdentifierIdClient {

    /* renamed from: A */
    private static int f141424A = 13;

    /* renamed from: B */
    private static IdentifierIdObserver f141425B = null;

    /* renamed from: C */
    private static IdentifierIdObserver f141426C = null;

    /* renamed from: D */
    private static IdentifierIdObserver f141427D = null;

    /* renamed from: E */
    private static IdentifierIdObserver f141428E = null;

    /* renamed from: F */
    private static HandlerThread f141429F = null;

    /* renamed from: G */
    private static Handler f141430G = null;

    /* renamed from: H */
    private static String f141431H = null;

    /* renamed from: I */
    private static String f141432I = null;

    /* renamed from: J */
    private static String f141433J = null;

    /* renamed from: K */
    private static String f141434K = null;

    /* renamed from: L */
    private static String f141435L = null;

    /* renamed from: M */
    private static String f141436M = null;

    /* renamed from: N */
    private static String f141437N = null;

    /* renamed from: O */
    private static volatile IdentifierIdClient f141438O = null;

    /* renamed from: P */
    private static volatile DataBaseOperation f141439P = null;

    /* renamed from: R */
    private static int f141440R = 0;

    /* renamed from: S */
    private static int f141441S = 0;

    /* renamed from: T */
    private static int f141442T = 0;

    /* renamed from: U */
    private static int f141443U = 0;

    /* renamed from: V */
    private static int f141444V = 0;

    /* renamed from: W */
    private static int f141445W = 0;

    /* renamed from: X */
    private static int f141446X = 0;

    /* renamed from: Y */
    private static int f141447Y = 0;

    /* renamed from: Z */
    private static int f141448Z = 0;

    /* renamed from: a */
    public static final String f141449a = "persist.sys.identifierid";

    /* renamed from: aa */
    private static int f141450aa = 0;

    /* renamed from: ab */
    private static int f141451ab = 0;

    /* renamed from: ac */
    private static int f141452ac = 0;

    /* renamed from: b */
    private static final String f141453b = "VMS_SDK_Client";

    /* renamed from: c */
    private static final String f141454c = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* renamed from: d */
    private static final String f141455d = "persist.sys.identifierid.supported";

    /* renamed from: e */
    private static final String f141456e = "com.vivo.vms";

    /* renamed from: f */
    private static final String f141457f = "appid";

    /* renamed from: g */
    private static final String f141458g = "type";

    /* renamed from: h */
    private static final String f141459h = "OAID";

    /* renamed from: i */
    private static final String f141460i = "VAID";

    /* renamed from: j */
    private static final String f141461j = "OAIDSTATUS";

    /* renamed from: k */
    private static Object f141462k = new Object();

    /* renamed from: l */
    private static final int f141463l = 0;

    /* renamed from: m */
    private static final int f141464m = 1;

    /* renamed from: n */
    private static final int f141465n = 2;

    /* renamed from: o */
    private static final int f141466o = 3;

    /* renamed from: p */
    private static final int f141467p = 4;

    /* renamed from: q */
    private static final int f141468q = 5;

    /* renamed from: r */
    private static final int f141469r = 6;

    /* renamed from: s */
    private static final int f141470s = 7;

    /* renamed from: t */
    private static final int f141471t = 8;

    /* renamed from: u */
    private static final int f141472u = 9;

    /* renamed from: v */
    private static final int f141473v = 10;

    /* renamed from: w */
    private static final int f141474w = 11;

    /* renamed from: x */
    private static final int f141475x = 2000;

    /* renamed from: y */
    private static Context f141476y;

    /* renamed from: z */
    private static boolean f141477z;

    /* renamed from: Q */
    private final int f141478Q;

    /* renamed from: C */
    private void m158224C() {
        Executors.newScheduledThreadPool(1).scheduleWithFixedDelay(new Runnable() { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (IdentifierIdClient.f141440R + IdentifierIdClient.f141441S + IdentifierIdClient.f141446X + IdentifierIdClient.f141450aa + IdentifierIdClient.f141442T + IdentifierIdClient.f141443U + IdentifierIdClient.f141448Z + IdentifierIdClient.f141450aa + IdentifierIdClient.f141444V + IdentifierIdClient.f141445W + IdentifierIdClient.f141451ab + IdentifierIdClient.f141452ac > 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(C41468i.f150785a, IdentifierIdClient.this.m158228a(IdentifierIdClient.f141440R, IdentifierIdClient.f141441S, IdentifierIdClient.f141446X, IdentifierIdClient.f141447Y));
                    contentValues.put("vaid", IdentifierIdClient.this.m158228a(IdentifierIdClient.f141442T, IdentifierIdClient.f141443U, IdentifierIdClient.f141448Z, IdentifierIdClient.f141450aa));
                    contentValues.put("aaid", IdentifierIdClient.this.m158228a(IdentifierIdClient.f141444V, IdentifierIdClient.f141445W, IdentifierIdClient.f141451ab, IdentifierIdClient.f141452ac));
                    IdentifierIdClient.f141439P.m158221a(7, "vivo", new ContentValues[]{contentValues});
                    int unused = IdentifierIdClient.f141440R = IdentifierIdClient.f141441S = IdentifierIdClient.f141442T = IdentifierIdClient.f141443U = IdentifierIdClient.f141444V = IdentifierIdClient.f141445W = 0;
                    int unused2 = IdentifierIdClient.f141446X = IdentifierIdClient.f141447Y = IdentifierIdClient.f141448Z = IdentifierIdClient.f141450aa = IdentifierIdClient.f141451ab = IdentifierIdClient.f141452ac = 0;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 600L, 600L, TimeUnit.SECONDS);
    }

    /* renamed from: D */
    private static void m158225D() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f141429F = handlerThread;
        handlerThread.start();
        f141430G = new Handler(f141429F.getLooper()) { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (message.what == 11) {
                    int i11 = message.getData().getInt("type");
                    try {
                        String strM158219a = IdentifierIdClient.f141439P.m158219a(i11, message.getData().getString("appid"));
                        if (i11 == 0) {
                            String unused = IdentifierIdClient.f141431H = strM158219a;
                            IdentifierIdClient.m158242c(8, IdentifierIdClient.f141431H);
                        } else if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    if (i11 == 4) {
                                        String unused2 = IdentifierIdClient.f141435L = strM158219a;
                                    } else if (i11 == 5) {
                                        if (strM158219a != null) {
                                            String unused3 = IdentifierIdClient.f141436M = strM158219a;
                                        } else {
                                            Log.e(IdentifierIdClient.f141453b, "get guid failed");
                                        }
                                    }
                                } else if (strM158219a != null) {
                                    String unused4 = IdentifierIdClient.f141434K = strM158219a;
                                } else {
                                    Log.e(IdentifierIdClient.f141453b, "get udid failed");
                                }
                            } else {
                                if (strM158219a != null) {
                                    String unused5 = IdentifierIdClient.f141433J = strM158219a;
                                } else {
                                    Log.e(IdentifierIdClient.f141453b, "get aaid failed");
                                }
                                IdentifierIdClient.m158242c(10, IdentifierIdClient.f141433J);
                            }
                        } else {
                            if (strM158219a != null) {
                                String unused6 = IdentifierIdClient.f141432I = strM158219a;
                            } else {
                                Log.e(IdentifierIdClient.f141453b, "get vaid failed");
                            }
                            IdentifierIdClient.m158242c(9, IdentifierIdClient.f141432I);
                        }
                    } catch (Exception e11) {
                        Log.e(IdentifierIdClient.f141453b, "readException:" + e11.toString());
                    }
                    synchronized (IdentifierIdClient.f141462k) {
                        try {
                            IdentifierIdClient.f141462k.notify();
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                } else {
                    Log.e(IdentifierIdClient.f141453b, "message type valid");
                }
            }
        };
    }

    /* renamed from: E */
    private static void m158226E() {
        f141477z = "1".equals(m158230a(f141455d, "0")) || "1".equals(m158230a(f141449a, "0"));
    }

    /* renamed from: g */
    public String m158280g() {
        String str = f141433J;
        if (str != null) {
            m158242c(2, str);
            return f141433J;
        }
        m158248e(2, "vivo");
        if (f141427D == null) {
            m158233a(f141476y, 2, "vivo");
        }
        m158242c(2, f141433J);
        return f141433J;
    }

    /* renamed from: h */
    public String m158281h() {
        String str = f141433J;
        if (str != null) {
            m158242c(2, str);
            return f141433J;
        }
        m158245d(2, "vivo");
        if (f141427D == null) {
            m158233a(f141476y, 2, "vivo");
        }
        m158242c(2, f141433J);
        return f141433J;
    }

    /* renamed from: i */
    public String m158282i() {
        m158248e(4, null);
        return f141435L;
    }

    /* renamed from: j */
    public String m158283j() {
        String str = f141436M;
        if (str != null) {
            return str;
        }
        m158248e(5, "vivo");
        return f141436M;
    }

    /* renamed from: k */
    public String m158284k() {
        String str = f141436M;
        if (str != null) {
            return str;
        }
        m158245d(5, "vivo");
        return f141436M;
    }

    private IdentifierIdClient() {
        m158225D();
        f141439P = new DataBaseOperation(f141476y);
        this.f141478Q = m158240c(f141476y);
    }

    /* renamed from: c */
    private static int m158240c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f141456e, 0).versionCode;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: d */
    public String m158277d() {
        String str = f141431H;
        if (str != null) {
            m158242c(0, str);
            return f141431H;
        }
        m158245d(0, null);
        if (f141425B == null) {
            m158233a(f141476y, 0, null);
        }
        m158242c(0, f141431H);
        return f141431H;
    }

    /* renamed from: e */
    public String m158278e() {
        String str = f141432I;
        if (str != null) {
            m158242c(1, str);
            return f141432I;
        }
        m158248e(1, "vivo");
        if (f141426C == null) {
            m158233a(f141476y, 1, "vivo");
        }
        m158242c(1, f141432I);
        return f141432I;
    }

    /* renamed from: f */
    public String m158279f() {
        String str = f141432I;
        if (str != null) {
            m158242c(1, str);
            return f141432I;
        }
        m158245d(1, "vivo");
        if (f141426C == null) {
            m158233a(f141476y, 1, "vivo");
        }
        m158242c(1, f141432I);
        return f141432I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m158228a(int i11, int i12, int i13, int i14) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(i11);
        stringBuffer.append(",");
        stringBuffer.append(i12);
        stringBuffer.append(";");
        stringBuffer.append(i13);
        stringBuffer.append(",");
        stringBuffer.append(i14);
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static IdentifierIdClient m158237b(Context context) {
        if (m158234a()) {
            return m158232a(context);
        }
        return null;
    }

    /* renamed from: a */
    public static IdentifierIdClient m158232a(Context context) {
        if (f141476y == null) {
            if (context == null) {
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f141476y = context;
        }
        if (f141438O == null) {
            synchronized (IdentifierIdClient.class) {
                try {
                    if (f141438O == null) {
                        f141438O = new IdentifierIdClient();
                        f141438O.m158224C();
                    }
                } finally {
                }
            }
        }
        return f141438O;
    }

    /* renamed from: b */
    public String m158274b() {
        String str = f141434K;
        if (str != null) {
            return str;
        }
        m158248e(3, null);
        return f141434K;
    }

    /* renamed from: c */
    public String m158276c() {
        String str = f141431H;
        if (str != null) {
            m158242c(0, str);
            return f141431H;
        }
        m158248e(0, null);
        if (f141425B == null) {
            m158233a(f141476y, 0, null);
        }
        m158242c(0, f141431H);
        return f141431H;
    }

    /* renamed from: b */
    public List m158275b(List<String> list) {
        if (this.f141478Q < f141424A) {
            return null;
        }
        if (list == null || list.size() == 0) {
            Log.e(f141453b, "List is null when delete OAIDBLACK");
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11++) {
                String[] strArrSplit = list.get(i11).split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length == 2) {
                    arrayList.add(Boolean.valueOf(f141439P.m158220a(6, "vivo", strArrSplit[0], strArrSplit[1])));
                }
            }
            return arrayList;
        } catch (Exception unused) {
            Log.e(f141453b, "delete OAIDBLACK failure");
            return null;
        }
    }

    /* renamed from: d */
    private void m158245d(int i11, String str) {
        m158272a(i11, str);
    }

    /* renamed from: e */
    private void m158248e(int i11, String str) {
        synchronized (f141462k) {
            m158272a(i11, str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                f141462k.wait(C23470c.f86893b);
            } catch (InterruptedException unused) {
                Log.e(f141453b, "queryId: lock error");
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis >= C23470c.f86893b) {
                Log.d(f141453b, "query timeout");
            }
        }
    }

    /* renamed from: a */
    public static boolean m158234a() {
        if (!f141477z) {
            m158226E();
        }
        return f141477z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m158242c(int i11, String str) {
        if (i11 == 0) {
            if (str == null) {
                f141441S++;
                return;
            } else {
                f141440R++;
                return;
            }
        }
        if (i11 == 1) {
            if (str == null) {
                f141443U++;
                return;
            } else {
                f141442T++;
                return;
            }
        }
        if (i11 == 2) {
            if (str == null) {
                f141445W++;
                return;
            } else {
                f141444V++;
                return;
            }
        }
        switch (i11) {
            case 8:
                if (str != null) {
                    f141446X++;
                    break;
                } else {
                    f141447Y++;
                    break;
                }
            case 9:
                if (str != null) {
                    f141448Z++;
                    break;
                } else {
                    f141450aa++;
                    break;
                }
            case 10:
                if (str != null) {
                    f141451ab++;
                    break;
                } else {
                    f141452ac++;
                    break;
                }
        }
    }

    /* renamed from: a */
    public boolean m158273a(List<String> list) {
        if (this.f141478Q < f141424A) {
            return false;
        }
        if (list == null || list.size() == 0) {
            Log.e(f141453b, "List is null when insert OAIDBLACK");
            return false;
        }
        try {
            ContentValues[] contentValuesArr = new ContentValues[list.size()];
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
            for (int i11 = 0; i11 < list.size(); i11++) {
                ContentValues contentValues = new ContentValues();
                String[] strArrSplit = list.get(i11).split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length != 2) {
                    return false;
                }
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                contentValues.put("packageName", str2);
                contentValues.put("uid", str3);
                contentValues.put("value", str);
                contentValuesArr[i11] = contentValues;
            }
            return f141439P.m158221a(6, "vivo", contentValuesArr);
        } catch (Exception unused) {
            Log.e(f141453b, "insert OAIDBLACK failure");
            return false;
        }
    }

    /* renamed from: a */
    public void m158272a(int i11, String str) {
        Message messageObtainMessage = f141430G.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i11);
        if (i11 == 1 || i11 == 2 || i11 == 6) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        f141430G.sendMessage(messageObtainMessage);
    }

    /* renamed from: a */
    private static String m158230a(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, "0");
            } catch (Exception e11) {
                Log.e(f141453b, "getProperty: invoke is error" + e11.getMessage());
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: a */
    private static synchronized void m158233a(Context context, int i11, String str) {
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        if (f141427D == null) {
                            f141427D = new IdentifierIdObserver(f141438O, 2, str);
                            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/" + context.getPackageName()), false, f141427D);
                        }
                    }
                } else if (f141426C == null) {
                    f141426C = new IdentifierIdObserver(f141438O, 1, str);
                    context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str), false, f141426C);
                }
            } else if (f141425B == null) {
                f141425B = new IdentifierIdObserver(f141438O, 0, null);
                context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f141425B);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
