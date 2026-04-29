package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31876ah implements InterfaceC31877ai {

    /* renamed from: a */
    private static boolean f121922a;

    /* renamed from: a */
    private Context f121924a;

    /* renamed from: a */
    private ServiceConnection f121925a;

    /* renamed from: a */
    private volatile int f121923a = 0;

    /* renamed from: a */
    private volatile String f121927a = null;

    /* renamed from: b */
    private volatile boolean f121929b = false;

    /* renamed from: b */
    private volatile String f121928b = null;

    /* renamed from: a */
    private final Object f121926a = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ah$a */
    public class a implements ServiceConnection {
        private a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            new Thread(new Runnable() { // from class: com.xiaomi.push.ah.a.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        C31876ah.this.f121927a = b.m128619a(iBinder);
                        C31876ah.this.f121929b = b.m128620a(iBinder);
                        C31876ah.this.m128616b();
                        C31876ah.this.f121923a = 2;
                        synchronized (C31876ah.this.f121926a) {
                            try {
                                try {
                                    C31876ah.this.f121926a.notifyAll();
                                } finally {
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                        C31876ah.this.m128616b();
                        C31876ah.this.f121923a = 2;
                        synchronized (C31876ah.this.f121926a) {
                            try {
                                try {
                                    C31876ah.this.f121926a.notifyAll();
                                } catch (Exception unused3) {
                                }
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                    } catch (Throwable th2) {
                        C31876ah.this.m128616b();
                        C31876ah.this.f121923a = 2;
                        synchronized (C31876ah.this.f121926a) {
                            try {
                                try {
                                    C31876ah.this.f121926a.notifyAll();
                                } catch (Exception unused4) {
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th2;
                            } finally {
                            }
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
    public void m128616b() {
        ServiceConnection serviceConnection = this.f121925a;
        if (serviceConnection != null) {
            try {
                this.f121924a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    public C31876ah(Context context) {
        this.f121924a = context;
        m128611a();
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public boolean mo128618a() {
        return f121922a;
    }

    @Override // com.xiaomi.push.InterfaceC31877ai
    /* renamed from: a */
    public String mo128617a() {
        m128613a("getOAID");
        return this.f121927a;
    }

    /* renamed from: a */
    private void m128611a() {
        boolean zBindService;
        this.f121925a = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            zBindService = this.f121924a.bindService(intent, this.f121925a, 1);
        } catch (Exception unused) {
            zBindService = false;
        }
        this.f121923a = zBindService ? 1 : 2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ah$b */
    public static class b {
        /* renamed from: a */
        public static String m128619a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* renamed from: a */
        public static boolean m128620a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* renamed from: a */
    private void m128613a(String str) {
        if (this.f121923a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f121926a) {
            try {
                AbstractC31818b.m128227a("huawei's " + str + " wait...");
                this.f121926a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m128614a(Context context) throws PackageManager.NameNotFoundException {
        boolean z11;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z11 = (packageInfo.applicationInfo.flags & 1) != 0;
            f121922a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z11;
    }
}
