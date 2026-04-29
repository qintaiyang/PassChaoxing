package cn.com.chinatelecom.account.api.external.manager;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e;
import cn.com.chinatelecom.account.api.p069b.C3234d;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.InetAddress;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SwitchNetManagerExternal implements ISwitchNetExternal {
    public static int DELAY_CHECK = 2500;
    private static final int RT_ERROR = -1;
    private static final int RT_OK = 0;
    private static final int RT_TIMEOUT = -2;
    private static final String TAG = "SwitchNetManagerExternal";
    private static Handler handler = new Handler(Looper.getMainLooper());
    private Context context;
    private boolean isCallback;
    private ConnectivityManager.NetworkCallback myNetCallback;

    public SwitchNetManagerExternal(Context context) {
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean isCallback() {
        return this.isCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setCallback() {
        this.isCallback = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int switchToMobileNetV4(String str) {
        try {
            Class<?> cls = Class.forName("android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
            int iCompareTo = connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED);
            Class<?> cls2 = Integer.TYPE;
            if (iCompareTo != 0) {
                cls.getMethod("startUsingNetworkFeature", cls2, String.class).invoke(connectivityManager, 0, "enableHIPRI");
                try {
                    int i11 = DELAY_CHECK / 500;
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (connectivityManager.getNetworkInfo(5).getState().compareTo(NetworkInfo.State.CONNECTED) == 0) {
                            break;
                        }
                        Thread.sleep(500L);
                    }
                } catch (Throwable th2) {
                    C3225a.m5673a(TAG, "STMN_V4", th2);
                }
            }
            boolean zBooleanValue = ((Boolean) cls.getMethod("requestRouteToHost", cls2, cls2).invoke(connectivityManager, 5, Integer.valueOf(lookupHost(extractAddressFromUrl(str))))).booleanValue();
            C3225a.m5672a(TAG, "STMN_V4 ：" + zBooleanValue);
            return zBooleanValue ? 0 : -2;
        } catch (Throwable th3) {
            C3225a.m5673a(TAG, "STMN_V4_T", th3);
            return -1;
        }
    }

    public SwitchNetManagerExternal(Context context, int i11) {
        this.context = context;
        DELAY_CHECK = i11;
    }

    private void checkTimeOut(final SwitchCalllBackExternal switchCalllBackExternal) {
        handler.postDelayed(new Runnable() { // from class: cn.com.chinatelecom.account.api.external.manager.SwitchNetManagerExternal.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!SwitchNetManagerExternal.this.isCallback() && switchCalllBackExternal != null) {
                    SwitchNetManagerExternal.this.setCallback();
                    switchCalllBackExternal.onSwitchTimeout();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, DELAY_CHECK);
    }

    public static String extractAddressFromUrl(String str) {
        int iIndexOf = str.indexOf(HttpConstant.SCHEME_SPLIT);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 >= 0) {
            str = str.substring(0, iIndexOf2);
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 >= 0) {
            str = str.substring(0, iIndexOf3);
        }
        int iIndexOf4 = str.indexOf(63);
        return iIndexOf4 >= 0 ? str.substring(0, iIndexOf4) : str;
    }

    @Override // cn.com.chinatelecom.account.api.external.manager.ISwitchNetExternal
    public void switchToMobileNetV4(final SwitchCalllBackExternal switchCalllBackExternal, final String str) {
        new C3234d().m5725a(new AbstractRunnableC3235e() { // from class: cn.com.chinatelecom.account.api.external.manager.SwitchNetManagerExternal.3
            @Override // cn.com.chinatelecom.account.api.p069b.AbstractRunnableC3235e
            public void runTask() {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                int iSwitchToMobileNetV4 = SwitchNetManagerExternal.this.switchToMobileNetV4(str);
                if (iSwitchToMobileNetV4 == 0) {
                    switchCalllBackExternal.onSwitchSuccess(null, System.currentTimeMillis() - jCurrentTimeMillis);
                } else if (iSwitchToMobileNetV4 == -1) {
                    SwitchNetManagerExternal.handler.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.external.manager.SwitchNetManagerExternal.3.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            switchCalllBackExternal.onSwitchError(System.currentTimeMillis() - jCurrentTimeMillis);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } else {
                    SwitchNetManagerExternal.handler.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.external.manager.SwitchNetManagerExternal.3.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            switchCalllBackExternal.onSwitchTimeout();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                }
            }
        });
    }

    @TargetApi(21)
    public void unregisterNetwork() {
        try {
            if (this.myNetCallback != null) {
                ((ConnectivityManager) this.context.getSystemService("connectivity")).unregisterNetworkCallback(this.myNetCallback);
                this.myNetCallback = null;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static int lookupHost(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            return (address[0] & 255) | ((address[3] & 255) << 24) | ((address[2] & 255) << 16) | ((address[1] & 255) << 8);
        } catch (Throwable th2) {
            C3225a.m5673a(TAG, "When InetAddress.getByName(),throws exception", th2);
            return -1;
        }
    }

    @Override // cn.com.chinatelecom.account.api.external.manager.ISwitchNetExternal
    @TargetApi(21)
    public void switchToMobileNetV5(final SwitchCalllBackExternal switchCalllBackExternal) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            checkTimeOut(switchCalllBackExternal);
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            NetworkRequest networkRequestBuild = builder.build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: cn.com.chinatelecom.account.api.external.manager.SwitchNetManagerExternal.2
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    if (SwitchNetManagerExternal.this.isCallback() || switchCalllBackExternal == null) {
                        return;
                    }
                    SwitchNetManagerExternal.this.setCallback();
                    switchCalllBackExternal.onSwitchSuccess(network, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            };
            this.myNetCallback = networkCallback;
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        } catch (Throwable unused) {
            if (!isCallback() && switchCalllBackExternal != null) {
                switchCalllBackExternal.onSwitchError(System.currentTimeMillis() - jCurrentTimeMillis);
            }
        }
    }
}
