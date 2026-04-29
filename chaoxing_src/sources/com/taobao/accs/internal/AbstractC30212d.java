package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.IBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.net.AbstractC30214a;
import com.taobao.accs.net.C30235v;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30267v;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.internal.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30212d implements IBaseService {

    /* renamed from: a */
    protected static ConcurrentHashMap<String, AbstractC30214a> f114936a = new ConcurrentHashMap<>(2);

    /* renamed from: b */
    private Context f114937b;

    /* renamed from: c */
    private Service f114938c;

    /* renamed from: a */
    public static AbstractC30214a m122363a(Context context, String str, boolean z11) {
        AbstractC30214a c30235v;
        try {
            if (TextUtils.isEmpty(str)) {
                ALog.m122471w("ElectionServiceImpl", "getConnection configTag null or env invalid", "conns.size", Integer.valueOf(f114936a.size()));
                if (f114936a.size() > 0) {
                    return f114936a.elements().nextElement();
                }
                return null;
            }
            ALog.m122468i("ElectionServiceImpl", "getConnection", Constants.KEY_CONFIG_TAG, str, "start", Boolean.valueOf(z11));
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
            if (configByTag != null && configByTag.getDisableChannel()) {
                ALog.m122467e("ElectionServiceImpl", "getConnection channel disabled!", Constants.KEY_CONFIG_TAG, str);
                return null;
            }
            int iM122573b = C30267v.m122573b(context);
            String str2 = str + "|" + iM122573b;
            synchronized (AbstractC30212d.class) {
                try {
                    AbstractC30214a abstractC30214a = f114936a.get(str2);
                    if (abstractC30214a == null) {
                        try {
                            AccsClientConfig.mEnv = iM122573b;
                            c30235v = new C30235v(context, 0, str);
                            f114936a.put(str2, c30235v);
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } else {
                        c30235v = abstractC30214a;
                    }
                    if (z11) {
                        c30235v.mo122367a();
                    }
                    return c30235v;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            ALog.m122466e("ElectionServiceImpl", "getConnection", th4, new Object[0]);
            return null;
        }
    }

    /* renamed from: b */
    private void m122365b(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("appKey");
            String stringExtra3 = intent.getStringExtra(Constants.KEY_TTID);
            String stringExtra4 = intent.getStringExtra("app_sercet");
            String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
            int intExtra = intent.getIntExtra("mode", 0);
            ALog.m122468i("ElectionServiceImpl", "handleStartCommand", Constants.KEY_CONFIG_TAG, stringExtra5, "appkey", stringExtra2, C27108b.f102090A, stringExtra4, Constants.KEY_TTID, stringExtra3, "pkg", stringExtra);
            if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2) || !stringExtra.equals(this.f114937b.getPackageName())) {
                return;
            }
            C30267v.m122570a(this.f114937b, intExtra);
            AbstractC30214a abstractC30214aM122363a = m122363a(this.f114937b, stringExtra5, false);
            if (abstractC30214aM122363a != null) {
                abstractC30214aM122363a.f114942a = stringExtra3;
            } else {
                ALog.m122467e("ElectionServiceImpl", "handleStartCommand start action, no connection", Constants.KEY_CONFIG_TAG, stringExtra5);
            }
        } catch (Throwable th2) {
            ALog.m122466e("ElectionServiceImpl", "handleStartCommand", th2, new Object[0]);
        }
    }

    /* renamed from: a */
    public abstract int mo122360a(Intent intent);

    @Override // com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onDestroy() {
        ALog.m122467e("ElectionServiceImpl", "Service onDestroy", new Object[0]);
        this.f114937b = null;
        this.f114938c = null;
    }

    @Override // com.taobao.accs.base.IBaseService
    public int onStartCommand(Intent intent, int i11, int i12) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        ALog.m122468i("ElectionServiceImpl", "onStartCommand begin", "action", action);
        if (TextUtils.equals(action, Constants.ACTION_START_SERVICE)) {
            m122365b(intent);
        }
        return mo122360a(intent);
    }

    @Override // com.taobao.accs.base.IBaseService
    public boolean onUnbind(Intent intent) {
        return false;
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onCreate() {
        ALog.m122468i("ElectionServiceImpl", "onCreate,", "sdkVersion", 221);
    }

    public AbstractC30212d(Service service) {
        this.f114938c = service;
        this.f114937b = service.getApplicationContext();
    }

    /* renamed from: b */
    public static AbstractC30214a m122364b(Context context, String str, boolean z11) {
        return m122363a(context, str, z11);
    }
}
