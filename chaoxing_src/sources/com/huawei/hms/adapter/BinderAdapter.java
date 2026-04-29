package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.api.BindingFailedResolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BinderAdapter implements ServiceConnection {

    /* renamed from: a */
    private final Context f102587a;

    /* renamed from: b */
    private final String f102588b;

    /* renamed from: c */
    private final String f102589c;

    /* renamed from: d */
    private BinderCallBack f102590d;

    /* renamed from: e */
    private IBinder f102591e;

    /* renamed from: f */
    private final Object f102592f = new Object();

    /* renamed from: g */
    private boolean f102593g = false;

    /* renamed from: h */
    private Handler f102594h = null;

    /* renamed from: i */
    private Handler f102595i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface BinderCallBack {
        void onBinderFailed(int i11);

        void onBinderFailed(int i11, Intent intent);

        void onNullBinding(ComponentName componentName);

        void onServiceConnected(ComponentName componentName, IBinder iBinder);

        void onServiceDisconnected(ComponentName componentName);

        void onTimedDisconnected();
    }

    public int getConnTimeOut() {
        return 0;
    }

    public int getMsgDelayDisconnect() {
        return 0;
    }

    /* renamed from: a */
    private void m109488a() {
        if (TextUtils.isEmpty(this.f102588b) || TextUtils.isEmpty(this.f102589c)) {
            m109494e();
        }
        Intent intent = new Intent(this.f102588b);
        try {
            intent.setPackage(this.f102589c);
        } catch (IllegalArgumentException unused) {
            HMSLog.m112534e("BinderAdapter", "IllegalArgumentException when bindCoreService intent.setPackage");
            m109494e();
        }
        synchronized (this.f102592f) {
            try {
                if (this.f102587a.bindService(intent, this, 1)) {
                    m109496g();
                } else {
                    this.f102593g = true;
                    m109494e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m109491b() {
        BinderCallBack binderCallBackM109495f = m109495f();
        if (binderCallBackM109495f != null) {
            binderCallBackM109495f.onBinderFailed(-1);
        }
    }

    /* renamed from: c */
    private void m109492c() {
        synchronized (this.f102592f) {
            try {
                Handler handler = this.f102594h;
                if (handler != null) {
                    handler.removeMessages(getConnTimeOut());
                    this.f102594h = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    private void m109493d() {
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message == null || message.what != BinderAdapter.this.getMsgDelayDisconnect()) {
                    return false;
                }
                HMSLog.m112536i("BinderAdapter", "The serviceConnection has been bind for 1800s, need to unbind.");
                BinderAdapter.this.unBind();
                BinderCallBack binderCallBackM109495f = BinderAdapter.this.m109495f();
                if (binderCallBackM109495f == null) {
                    return true;
                }
                binderCallBackM109495f.onTimedDisconnected();
                return true;
            }
        });
        this.f102595i = handler;
        handler.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 1800000L);
    }

    /* renamed from: e */
    private void m109494e() {
        HMSLog.m112534e("BinderAdapter", "In connect, bind core service fail");
        try {
            ComponentName componentName = new ComponentName(this.f102587a.getApplicationInfo().packageName, "com.huawei.hms.activity.BridgeActivity");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, BindingFailedResolution.class.getName());
            BinderCallBack binderCallBackM109495f = m109495f();
            if (binderCallBackM109495f != null) {
                binderCallBackM109495f.onBinderFailed(-1, intent);
            }
        } catch (RuntimeException e11) {
            HMSLog.m112534e("BinderAdapter", "getBindFailPendingIntent failed " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public BinderCallBack m109495f() {
        return this.f102590d;
    }

    /* renamed from: g */
    private void m109496g() {
        Handler handler = this.f102594h;
        if (handler != null) {
            handler.removeMessages(getConnTimeOut());
        } else {
            this.f102594h = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message == null || message.what != BinderAdapter.this.getConnTimeOut()) {
                        return false;
                    }
                    HMSLog.m112534e("BinderAdapter", "In connect, bind core service time out");
                    BinderAdapter.this.m109491b();
                    return true;
                }
            });
        }
        this.f102594h.sendEmptyMessageDelayed(getConnTimeOut(), 10000L);
    }

    /* renamed from: h */
    private void m109497h() {
        HMSLog.m112531d("BinderAdapter", "removeDelayDisconnectTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.f102595i;
                if (handler != null) {
                    handler.removeMessages(getMsgDelayDisconnect());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void binder(BinderCallBack binderCallBack) {
        if (binderCallBack == null) {
            return;
        }
        this.f102590d = binderCallBack;
        m109488a();
    }

    public String getServiceAction() {
        return this.f102588b;
    }

    public IBinder getServiceBinder() {
        return this.f102591e;
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        HMSLog.m112534e("BinderAdapter", "Enter onNullBinding, than unBind.");
        if (this.f102593g) {
            this.f102593g = false;
            return;
        }
        unBind();
        m109492c();
        BinderCallBack binderCallBackM109495f = m109495f();
        if (binderCallBackM109495f != null) {
            binderCallBackM109495f.onNullBinding(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m112536i("BinderAdapter", "BinderAdapter Enter onServiceConnected.");
        this.f102591e = iBinder;
        m109492c();
        BinderCallBack binderCallBackM109495f = m109495f();
        if (binderCallBackM109495f != null) {
            binderCallBackM109495f.onServiceConnected(componentName, iBinder);
        }
        m109493d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m112536i("BinderAdapter", "Enter onServiceDisconnected.");
        BinderCallBack binderCallBackM109495f = m109495f();
        if (binderCallBackM109495f != null) {
            binderCallBackM109495f.onServiceDisconnected(componentName);
        }
        m109497h();
    }

    public void unBind() {
        Util.unBindServiceCatchException(this.f102587a, this);
    }

    public void updateDelayTask() {
        HMSLog.m112531d("BinderAdapter", "updateDelayTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.f102595i;
                if (handler != null) {
                    handler.removeMessages(getMsgDelayDisconnect());
                    this.f102595i.sendEmptyMessageDelayed(getMsgDelayDisconnect(), 1800000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public BinderAdapter(Context context, String str, String str2) {
        this.f102587a = context;
        this.f102588b = str;
        this.f102589c = str2;
    }
}
