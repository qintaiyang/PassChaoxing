package com.taobao.accs.utl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.InterfaceC30178b;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.vivo.push.PushClientConstants;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.accs.AgooService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30246a {
    public static final String TAG = "a";

    /* renamed from: a */
    private static Handler f115123a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static int m122522a(Context context, Intent intent, AccsDataListener accsDataListener) {
        int i11;
        int intExtra;
        int intExtra2;
        String stringExtra;
        String str;
        String str2;
        if (accsDataListener == null || context == null) {
            ALog.m122467e(TAG, "onReceiveData listener or context null", new Object[0]);
            return 2;
        }
        if (intent == null) {
            return 2;
        }
        try {
            intExtra = intent.getIntExtra("command", -1);
            intExtra2 = intent.getIntExtra(Constants.KEY_ERROR_CODE, 0);
            stringExtra = intent.getStringExtra(Constants.KEY_USER_ID);
            i11 = 2;
        } catch (Exception e11) {
            e = e11;
            i11 = 2;
        }
        try {
            String stringExtra2 = intent.getStringExtra("dataId");
            String stringExtra3 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
            if (ALog.isPrintLog(ALog.Level.I) || "accs-impaas".equals(stringExtra3)) {
                ALog.m122467e(TAG, "onReceiveData", "dataId", stringExtra2, Constants.KEY_SERVICE_ID, stringExtra3, "command", Integer.valueOf(intExtra), PushClientConstants.TAG_CLASS_NAME, accsDataListener.getClass().getName());
            }
            if (intExtra <= 0) {
                ALog.m122471w(TAG, "onReceiveData command not handled", new Object[0]);
                return 2;
            }
            UTMini.getInstance().commitEvent(66001, "MsgToBuss5", "commandId=" + intExtra, "serviceId=" + stringExtra3 + " dataId=" + stringExtra2, 221);
            C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_TO_BUSS, "3commandId=" + intExtra + "serviceId=" + stringExtra3, 0.0d);
            if (intExtra == 5) {
                m122526a(stringExtra3, new RunnableC30247b(accsDataListener, stringExtra3, intExtra2, intent));
                return 2;
            }
            if (intExtra == 6) {
                m122526a(stringExtra3, new RunnableC30248c(accsDataListener, stringExtra3, intExtra2, intent));
                return 2;
            }
            if (intExtra == 100) {
                NetPerformanceMonitor netPerformanceMonitorM122523a = m122523a(intent);
                if (netPerformanceMonitorM122523a != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    netPerformanceMonitorM122523a.service_recv = jCurrentTimeMillis;
                    str = stringExtra3;
                    str2 = stringExtra2;
                    if (netPerformanceMonitorM122523a.start_service == 0) {
                        netPerformanceMonitorM122523a.start_service = jCurrentTimeMillis;
                    }
                } else {
                    str = stringExtra3;
                    str2 = stringExtra2;
                }
                if (TextUtils.equals(Constants.SEND_TYPE_RES, intent.getStringExtra(Constants.KEY_SEND_TYPE))) {
                    String str3 = str;
                    m122526a(str3, new RunnableC30250e(netPerformanceMonitorM122523a, str3, str2, accsDataListener, intExtra2, intent.getByteArrayExtra("data"), intent));
                    return 2;
                }
                String str4 = str;
                m122526a(str4, new RunnableC30251f(netPerformanceMonitorM122523a, str4, str2, accsDataListener, intExtra2, intent));
                return 2;
            }
            if (intExtra != 101) {
                if (intExtra != 103) {
                    if (intExtra != 104) {
                        ALog.m122471w(TAG, "onReceiveData command not handled", new Object[0]);
                        return 2;
                    }
                    boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_ANTI_BRUSH_RET, false);
                    ALog.m122467e(TAG, "onReceiveData anti brush result:" + booleanExtra, new Object[0]);
                    m122526a(stringExtra3, new RunnableC30252g(accsDataListener, booleanExtra));
                    return 2;
                }
                boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                String stringExtra4 = intent.getStringExtra("host");
                String stringExtra5 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                boolean booleanExtra4 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                if (TextUtils.isEmpty(stringExtra4)) {
                    return 2;
                }
                if (booleanExtra2) {
                    m122526a(stringExtra3, new RunnableC30253h(accsDataListener, stringExtra4, booleanExtra3, booleanExtra4));
                    return 2;
                }
                m122526a(stringExtra3, new RunnableC30254i(accsDataListener, stringExtra4, booleanExtra3, booleanExtra4, intExtra2, stringExtra5));
                return 2;
            }
            byte[] byteArrayExtra = intent.getByteArrayExtra("data");
            boolean booleanExtra5 = intent.getBooleanExtra(Constants.KEY_NEED_BUSINESS_ACK, false);
            if (byteArrayExtra == null) {
                ALog.m122467e(TAG, "onReceiveData COMMAND_RECEIVE_DATA msg null", new Object[0]);
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra3, "1", "COMMAND_RECEIVE_DATA msg null");
                return 2;
            }
            if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(stringExtra3)) {
                ALog.m122467e(TAG, "onReceiveData COMMAND_RECEIVE_DATA onData dataId:" + stringExtra2 + " serviceId:" + stringExtra3, new Object[0]);
            }
            TaoBaseService.ExtraInfo extraInfoM122528c = m122528c(intent);
            if (booleanExtra5) {
                ALog.m122468i(TAG, "onReceiveData try to send biz ack dataId " + stringExtra2, new Object[0]);
                m122525a(context, intent, stringExtra2, extraInfoM122528c.oriExtHeader);
            }
            try {
                intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                NetPerformanceMonitor netPerformanceMonitor = (NetPerformanceMonitor) intent.getExtras().getSerializable(Constants.KEY_MONIROT);
                if (netPerformanceMonitor != null) {
                    netPerformanceMonitor.onToAccsTime();
                    if (!(context instanceof AgooService)) {
                        AppMonitor.getInstance().commitStat(netPerformanceMonitor);
                    }
                }
            } catch (Exception e12) {
                ALog.m122466e(TAG, "get NetPerformanceMonitor Error:", e12, new Object[0]);
            }
            C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_TO_BUSS_SUCCESS, "1commandId=101serviceId=" + stringExtra3, 0.0d);
            m122526a(stringExtra3, new RunnableC30249d(stringExtra3, stringExtra2, intExtra, accsDataListener, stringExtra, byteArrayExtra, extraInfoM122528c));
            return 2;
        } catch (Exception e13) {
            e = e13;
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "callback error" + e.toString());
            ALog.m122466e(TAG, "onReceiveData", e, new Object[0]);
            return i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static TaoBaseService.ExtraInfo m122528c(Intent intent) {
        TaoBaseService.ExtraInfo extraInfo = new TaoBaseService.ExtraInfo();
        try {
            HashMap map = (HashMap) intent.getSerializableExtra(TaoBaseService.ExtraInfo.EXT_HEADER);
            Map<TaoBaseService.ExtHeaderType, String> mapM122524a = m122524a(map);
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("host");
            extraInfo.connType = intent.getIntExtra(Constants.KEY_CONN_TYPE, 0);
            extraInfo.extHeader = mapM122524a;
            extraInfo.oriExtHeader = map;
            extraInfo.fromPackage = stringExtra;
            extraInfo.fromHost = stringExtra2;
            return extraInfo;
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "getExtraInfo", th2, new Object[0]);
            return extraInfo;
        }
    }

    /* renamed from: a */
    private static void m122526a(String str, Runnable runnable) {
        if ("accs-impaas".equals(str) && C30265t.m122567e()) {
            ThreadPoolExecutorFactory.executeCallback(runnable);
        } else {
            f115123a.post(runnable);
        }
    }

    /* renamed from: a */
    public static NetPerformanceMonitor m122523a(Intent intent) {
        try {
            intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
            return (NetPerformanceMonitor) intent.getExtras().getSerializable(Constants.KEY_MONIROT);
        } catch (Exception e11) {
            ALog.m122466e(TAG, "get NetPerformanceMonitor Error:", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    private static Map<TaoBaseService.ExtHeaderType, String> m122524a(Map<Integer, String> map) {
        HashMap map2 = null;
        if (map == null) {
            return null;
        }
        try {
            HashMap map3 = new HashMap();
            try {
                for (TaoBaseService.ExtHeaderType extHeaderType : TaoBaseService.ExtHeaderType.values()) {
                    String str = map.get(Integer.valueOf(extHeaderType.ordinal()));
                    if (!TextUtils.isEmpty(str)) {
                        map3.put(extHeaderType, str);
                    }
                }
                return map3;
            } catch (Exception e11) {
                e = e11;
                map2 = map3;
                ALog.m122466e(TAG, "getExtHeader", e, new Object[0]);
                return map2;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: a */
    private static void m122525a(Context context, Intent intent, String str, Map<Integer, String> map) {
        try {
            ALog.m122468i(TAG, "sendBusinessAck", "dataId", str);
            if (intent != null) {
                String stringExtra = intent.getStringExtra("host");
                String stringExtra2 = intent.getStringExtra("source");
                String stringExtra3 = intent.getStringExtra("target");
                String stringExtra4 = intent.getStringExtra("appKey");
                String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                short shortExtra = intent.getShortExtra(Constants.KEY_FLAGS, (short) 0);
                InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, stringExtra4, stringExtra5);
                if (accsInstance == null) {
                    C30256k.m122537a("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, "no acsmgr", 0.0d);
                } else {
                    accsInstance.mo122217a(stringExtra3, stringExtra2, str, shortExtra, stringExtra, map);
                    C30256k.m122537a("accs", BaseMonitor.COUNT_BUSINESS_ACK_SUCC, "", 0.0d);
                }
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "sendBusinessAck", th2, new Object[0]);
            C30256k.m122537a("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, th2.toString(), 0.0d);
        }
    }
}
