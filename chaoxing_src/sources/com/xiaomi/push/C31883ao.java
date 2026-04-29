package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ao */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31883ao implements InterfaceC31877ai {

    /* renamed from: a */
    private static boolean f121969a;

    /* renamed from: a */
    private Context f121971a;

    /* renamed from: a */
    private ServiceConnection f121972a;

    /* renamed from: a */
    private volatile int f121970a = 0;

    /* renamed from: a */
    private volatile a f121973a = null;

    /* renamed from: a */
    private final Object f121974a = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ao$a */
    public class a {

        /* renamed from: a */
        String f121976a;

        /* renamed from: b */
        String f121977b;

        /* renamed from: c */
        String f121978c;

        /* renamed from: d */
        String f121979d;

        private a() {
            this.f121976a = null;
            this.f121977b = null;
            this.f121978c = null;
            this.f121979d = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ao$b */
    public class b implements ServiceConnection {
        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (C31883ao.this.f121973a != null) {
                return;
            }
            new Thread(new Runnable() { // from class: com.xiaomi.push.ao.b.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        String packageName = C31883ao.this.f121971a.getPackageName();
                        String strM128653b = C31883ao.this.m128653b();
                        a aVar = new a();
                        aVar.f121977b = c.m128655a(iBinder, packageName, strM128653b, "OUID");
                        C31883ao.this.f121973a = aVar;
                        C31883ao.this.m128654b();
                        C31883ao.this.f121970a = 2;
                        synchronized (C31883ao.this.f121974a) {
                            try {
                                try {
                                    C31883ao.this.f121974a.notifyAll();
                                } catch (Exception unused) {
                                }
                            } finally {
                            }
                        }
                    } catch (Exception unused2) {
                        C31883ao.this.m128654b();
                        C31883ao.this.f121970a = 2;
                        synchronized (C31883ao.this.f121974a) {
                            try {
                                try {
                                    C31883ao.this.f121974a.notifyAll();
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            } catch (Exception unused3) {
                            }
                        }
                    } catch (Throwable th2) {
                        C31883ao.this.m128654b();
                        C31883ao.this.f121970a = 2;
                        synchronized (C31883ao.this.f121974a) {
                            try {
                                try {
                                    C31883ao.this.f121974a.notifyAll();
                                } finally {
                                }
                            } catch (Exception unused4) {
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }).start();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m128654b() {
        ServiceConnection serviceConnection = this.f121972a;
        if (serviceConnection != null) {
            try {
                this.f121971a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ao$c */
    public static class c {
        /* renamed from: a */
        public static String m128655a(IBinder iBinder, String str, String str2, String str3) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str3);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public C31883ao(Context context) {
        this.f121971a = context;
        m128649a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public String m128653b() throws NoSuchAlgorithmException {
        try {
            Signature[] signatureArr = this.f121971a.getPackageManager().getPackageInfo(this.f121971a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb2.append(Integer.toHexString((b11 & 255) | 256).substring(1, 3));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public boolean mo128618a() {
        return f121969a;
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public String mo128617a() {
        m128651a("getOAID");
        if (this.f121973a == null) {
            return null;
        }
        return this.f121973a.f121977b;
    }

    /* renamed from: a */
    private void m128649a() {
        boolean zBindService;
        this.f121972a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            zBindService = this.f121971a.bindService(intent, this.f121972a, 1);
        } catch (Exception unused) {
            zBindService = false;
        }
        this.f121970a = zBindService ? 1 : 2;
    }

    /* renamed from: a */
    private void m128651a(String str) {
        if (this.f121970a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f121974a) {
            try {
                AbstractC31818b.m128227a("oppo's " + str + " wait...");
                this.f121974a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m128652a(Context context) throws PackageManager.NameNotFoundException {
        long longVersionCode;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = packageInfo.getLongVersionCode();
                } else {
                    longVersionCode = packageInfo.versionCode;
                }
                boolean z11 = (packageInfo.applicationInfo.flags & 1) != 0;
                f121969a = longVersionCode >= 1;
                if (z11) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
