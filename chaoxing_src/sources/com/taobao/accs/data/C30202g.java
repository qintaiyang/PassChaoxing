package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.liulishuo.okdownload.core.download.C28841g;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.IAppReceiverV1;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p438a.C30174a;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30246a;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30265t;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.vivo.push.PushClientConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.Config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.data.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30202g {

    /* renamed from: a */
    private static Set<String> f114907a;

    /* renamed from: b */
    private static volatile C30202g f114908b;

    /* renamed from: a */
    public static C30202g m122326a() {
        if (f114908b == null) {
            synchronized (C30202g.class) {
                try {
                    if (f114908b == null) {
                        f114908b = new C30202g();
                    }
                } finally {
                }
            }
        }
        return f114908b;
    }

    /* renamed from: b */
    public void m122337b(Context context, Intent intent) {
        long j11;
        NetPerformanceMonitor netPerformanceMonitorM122523a;
        String str;
        Object obj;
        Object obj2;
        String str2;
        String str3;
        int i11;
        int i12;
        int intExtra;
        int i13;
        String stringExtra;
        int intExtra2;
        String stringExtra2;
        String str4;
        long jCurrentTimeMillis;
        String str5;
        Object[] objArr;
        long jCurrentTimeMillis2;
        long jCurrentTimeMillis3;
        boolean zM122335a;
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        String stringExtra3 = intent.getStringExtra("dataId");
        String stringExtra4 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
        String action = intent.getAction();
        ALog.Level level = ALog.Level.D;
        char c11 = 2;
        IAppReceiver iAppReceiver = null;
        if (ALog.isPrintLog(level) || ("accs-impaas".equals(stringExtra4) && C30265t.m122567e())) {
            j11 = jCurrentTimeMillis4;
            ALog.m122467e("MsgDistribute", "distribute ready", "action", action, "dataId", stringExtra3, Constants.KEY_SERVICE_ID, stringExtra4);
            netPerformanceMonitorM122523a = C30246a.m122523a(intent);
        } else {
            j11 = jCurrentTimeMillis4;
            netPerformanceMonitorM122523a = null;
        }
        if (netPerformanceMonitorM122523a != null) {
            str = "MsgDistribute";
            netPerformanceMonitorM122523a.thread_schedule_time = System.currentTimeMillis() - j11;
        } else {
            str = "MsgDistribute";
        }
        if (TextUtils.isEmpty(action)) {
            ALog.m122467e(str, "action null", new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss9", "action null", 221);
            return;
        }
        String str6 = str;
        try {
        } catch (Throwable th2) {
            th = th2;
            obj = "dataId";
            obj2 = Constants.KEY_SERVICE_ID;
        }
        if (!TextUtils.equals(action, Constants.ACTION_RECEIVE)) {
            obj = "dataId";
            obj2 = Constants.KEY_SERVICE_ID;
            str2 = str6;
            str3 = stringExtra3;
            try {
                ALog.m122467e(str2, "distribMessage action error", new Object[0]);
                UTMini.getInstance().commitEvent(66001, "MsgToBuss10", action, 221);
                return;
            } catch (Throwable th3) {
                th = th3;
                i11 = 4;
                i12 = 0;
                Object[] objArr2 = new Object[i11];
                objArr2[0] = obj;
                objArr2[1] = str3;
                objArr2[c11] = obj2;
                objArr2[3] = stringExtra4;
                ALog.m122466e(str2, "distribMessage", th, objArr2);
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
            }
        }
        try {
            intExtra = intent.getIntExtra("command", -1);
            try {
                stringExtra = intent.getStringExtra(Constants.KEY_USER_ID);
                intExtra2 = intent.getIntExtra(Constants.KEY_ERROR_CODE, 0);
                stringExtra2 = intent.getStringExtra("appKey");
                String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                if (intent.getPackage() == null) {
                    try {
                        intent.setPackage(context.getPackageName());
                    } catch (Throwable th4) {
                        th = th4;
                        i12 = intExtra;
                        obj = "dataId";
                        obj2 = Constants.KEY_SERVICE_ID;
                        i11 = 4;
                        str2 = str6;
                        str3 = stringExtra3;
                        Object[] objArr22 = new Object[i11];
                        objArr22[0] = obj;
                        objArr22[1] = str3;
                        objArr22[c11] = obj2;
                        objArr22[3] = stringExtra4;
                        ALog.m122466e(str2, "distribMessage", th, objArr22);
                        C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
                    }
                }
                if ("accs".equals(stringExtra4) || "accs-impaas".equals(stringExtra4)) {
                    str4 = stringExtra5;
                    i11 = 4;
                    try {
                        Object[] objArr3 = new Object[4];
                        try {
                            objArr3[0] = "appkey";
                            objArr3[1] = stringExtra2;
                            objArr3[2] = "config";
                            objArr3[3] = str4;
                            try {
                                ALog.m122467e(str6, "distribute start", objArr3);
                            } catch (Throwable th5) {
                                th = th5;
                                i13 = intExtra;
                                obj = "dataId";
                                obj2 = Constants.KEY_SERVICE_ID;
                                str2 = str6;
                                str3 = stringExtra3;
                                i12 = i13;
                                i11 = 4;
                                Object[] objArr222 = new Object[i11];
                                objArr222[0] = obj;
                                objArr222[1] = str3;
                                objArr222[c11] = obj2;
                                objArr222[3] = stringExtra4;
                                ALog.m122466e(str2, "distribMessage", th, objArr222);
                                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i13 = intExtra;
                            obj = "dataId";
                            obj2 = Constants.KEY_SERVICE_ID;
                            str2 = str6;
                            str3 = stringExtra3;
                            i12 = i13;
                            i11 = 4;
                            Object[] objArr2222 = new Object[i11];
                            objArr2222[0] = obj;
                            objArr2222[1] = str3;
                            objArr2222[c11] = obj2;
                            objArr2222[3] = stringExtra4;
                            ALog.m122466e(str2, "distribMessage", th, objArr2222);
                            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        i13 = intExtra;
                        obj = "dataId";
                        obj2 = Constants.KEY_SERVICE_ID;
                    }
                } else {
                    str4 = stringExtra5;
                    ALog.m122465d(str6, "distribute start", "appkey", stringExtra2, "config", str4);
                    i11 = 4;
                }
                jCurrentTimeMillis = System.currentTimeMillis();
            } catch (Throwable th8) {
                th = th8;
                i13 = intExtra;
                obj = "dataId";
                obj2 = Constants.KEY_SERVICE_ID;
            }
        } catch (Throwable th9) {
            th = th9;
            obj = "dataId";
            obj2 = Constants.KEY_SERVICE_ID;
            str2 = str6;
            str3 = stringExtra3;
            i11 = 4;
            i12 = 0;
            Object[] objArr22222 = new Object[i11];
            objArr22222[0] = obj;
            objArr22222[1] = str3;
            objArr22222[c11] = obj2;
            objArr22222[3] = stringExtra4;
            ALog.m122466e(str2, "distribMessage", th, objArr22222);
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
        }
        if (m122329a(context, intent, stringExtra3, stringExtra4)) {
            return;
        }
        long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis6 = System.currentTimeMillis();
        if (intExtra < 0) {
            try {
                str5 = "command error:" + intExtra;
                try {
                    objArr = new Object[2];
                } catch (Throwable th10) {
                    th = th10;
                    i12 = intExtra;
                    obj = "dataId";
                    obj2 = Constants.KEY_SERVICE_ID;
                    c11 = 2;
                    str2 = str6;
                    str3 = stringExtra3;
                    Object[] objArr222222 = new Object[i11];
                    objArr222222[0] = obj;
                    objArr222222[1] = str3;
                    objArr222222[c11] = obj2;
                    objArr222222[3] = stringExtra4;
                    ALog.m122466e(str2, "distribMessage", th, objArr222222);
                    C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
                }
            } catch (Throwable th11) {
                th = th11;
            }
            try {
                objArr[0] = Constants.KEY_SERVICE_ID;
                objArr[1] = stringExtra4;
                ALog.m122467e(str6, str5, objArr);
                return;
            } catch (Throwable th12) {
                th = th12;
                i12 = intExtra;
                obj = "dataId";
                obj2 = Constants.KEY_SERVICE_ID;
                c11 = 2;
                str2 = str6;
                str3 = stringExtra3;
                Object[] objArr2222222 = new Object[i11];
                objArr2222222[0] = obj;
                objArr2222222[1] = str3;
                objArr2222222[c11] = obj2;
                objArr2222222[3] = stringExtra4;
                ALog.m122466e(str2, "distribMessage", th, objArr2222222);
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
            }
        }
        try {
            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis6;
            jCurrentTimeMillis3 = System.currentTimeMillis();
        } catch (Throwable th13) {
            th = th13;
            i13 = intExtra;
            obj = "dataId";
            obj2 = Constants.KEY_SERVICE_ID;
            str2 = str6;
            str3 = stringExtra3;
            i12 = i13;
            i11 = 4;
            Object[] objArr22222222 = new Object[i11];
            objArr22222222[0] = obj;
            objArr22222222[1] = str3;
            objArr22222222[c11] = obj2;
            objArr22222222[3] = stringExtra4;
            ALog.m122466e(str2, "distribMessage", th, objArr22222222);
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
        }
        if (m122334a(intExtra, stringExtra4)) {
            return;
        }
        long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis3;
        long jCurrentTimeMillis8 = System.currentTimeMillis();
        String str7 = stringExtra3;
        String str8 = stringExtra4;
        String str9 = str4;
        try {
        } catch (Throwable th14) {
            th = th14;
            stringExtra4 = str8;
        }
        if (m122330a(context, intent, str7, str8, str9)) {
            return;
        }
        long jCurrentTimeMillis9 = System.currentTimeMillis() - jCurrentTimeMillis8;
        long jCurrentTimeMillis10 = System.currentTimeMillis();
        Map<String, IAppReceiver> appReceiver = GlobalClientInfo.getInstance(context).getAppReceiver();
        if (!TextUtils.isEmpty(str9) && appReceiver != null) {
            try {
                iAppReceiver = appReceiver.get(str9);
            } catch (Throwable th15) {
                th = th15;
                stringExtra4 = str8;
                i12 = intExtra;
                obj = "dataId";
                obj2 = Constants.KEY_SERVICE_ID;
                i11 = 4;
                str2 = str6;
                str3 = str7;
            }
        }
        IAppReceiver iAppReceiver2 = iAppReceiver;
        try {
            zM122335a = m122335a(context, str8, str7, intent, iAppReceiver2);
            str8 = str8;
        } catch (Throwable th16) {
            th = th16;
            stringExtra4 = str8;
            i13 = intExtra;
            obj = "dataId";
            obj2 = Constants.KEY_SERVICE_ID;
            str2 = str6;
            str3 = str7;
            i12 = i13;
            i11 = 4;
            Object[] objArr222222222 = new Object[i11];
            objArr222222222[0] = obj;
            objArr222222222[1] = str3;
            objArr222222222[c11] = obj2;
            objArr222222222[3] = stringExtra4;
            ALog.m122466e(str2, "distribMessage", th, objArr222222222);
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
        }
        if (zM122335a) {
            return;
        }
        long jCurrentTimeMillis11 = System.currentTimeMillis() - jCurrentTimeMillis10;
        long jCurrentTimeMillis12 = System.currentTimeMillis();
        str3 = str7;
        stringExtra4 = str8;
        obj2 = Constants.KEY_SERVICE_ID;
        str2 = str6;
        obj = "dataId";
        try {
            m122328a(context, intent, str9, stringExtra2, intExtra, stringExtra, stringExtra4, str3, iAppReceiver2, intExtra2);
            i13 = intExtra;
            str7 = str3;
            try {
                long jCurrentTimeMillis13 = System.currentTimeMillis() - jCurrentTimeMillis12;
                if (TextUtils.isEmpty(stringExtra4)) {
                    stringExtra4 = stringExtra4;
                    str3 = str7;
                    try {
                        m122333a(context, appReceiver, intent, i13, intExtra2);
                        return;
                    } catch (Throwable th17) {
                        th = th17;
                    }
                } else {
                    if (ALog.isPrintLog(level) || ("accs-impaas".equals(stringExtra4) && C30265t.m122567e())) {
                        try {
                            ALog.m122467e(str2, "handleBusinessMsg start", obj, str7, obj2, stringExtra4, "command", Integer.valueOf(i13), "t1", Long.valueOf(jCurrentTimeMillis5), "t2", Long.valueOf(jCurrentTimeMillis2), "t3", Long.valueOf(jCurrentTimeMillis7), "t4", Long.valueOf(jCurrentTimeMillis9), "t5", Long.valueOf(jCurrentTimeMillis11), "t6", Long.valueOf(jCurrentTimeMillis13));
                        } catch (Throwable th18) {
                            th = th18;
                            stringExtra4 = stringExtra4;
                            str3 = str7;
                            i12 = i13;
                            i11 = 4;
                            Object[] objArr2222222222 = new Object[i11];
                            objArr2222222222[0] = obj;
                            objArr2222222222[1] = str3;
                            objArr2222222222[c11] = obj2;
                            objArr2222222222[3] = stringExtra4;
                            ALog.m122466e(str2, "distribMessage", th, objArr2222222222);
                            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
                        }
                    }
                    try {
                        m122332a(context, iAppReceiver2, intent, stringExtra4, str7, i13, intExtra2);
                        return;
                    } catch (Throwable th19) {
                        th = th19;
                        stringExtra4 = stringExtra4;
                        str3 = str7;
                        i13 = i13;
                    }
                }
            } catch (Throwable th20) {
                th = th20;
                stringExtra4 = stringExtra4;
            }
        } catch (Throwable th21) {
            th = th21;
            i13 = intExtra;
        }
        i12 = i13;
        i11 = 4;
        Object[] objArr22222222222 = new Object[i11];
        objArr22222222222[0] = obj;
        objArr22222222222[1] = str3;
        objArr22222222222[c11] = obj2;
        objArr22222222222[3] = stringExtra4;
        ALog.m122466e(str2, "distribMessage", th, objArr22222222222);
        C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra4, "1", "distribute error " + i12 + UtilityImpl.m122483a(th));
    }

    /* renamed from: a */
    public static void m122327a(Context context, Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("dataId");
            String stringExtra2 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
            if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(stringExtra2)) {
                ALog.m122467e("MsgDistribute", "distribMessage", "dataId", stringExtra);
            }
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new RunnableC30203h(context, intent));
        } catch (Throwable th2) {
            ALog.m122466e("MsgDistribute", "distribMessage", th2, new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss8", "distribMessage" + th2.toString(), 221);
        }
    }

    /* renamed from: a */
    public boolean m122334a(int i11, String str) {
        if (i11 == 100 || GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            return false;
        }
        long jM122503e = UtilityImpl.m122503e();
        if (jM122503e == -1 || jM122503e > C28841g.f108546e) {
            return false;
        }
        C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "space low");
        ALog.m122467e("MsgDistribute", "user space low, don't distribute", "size", Long.valueOf(jM122503e), Constants.KEY_SERVICE_ID, str);
        return true;
    }

    /* renamed from: a */
    public boolean m122335a(Context context, String str, String str2, Intent intent, IAppReceiver iAppReceiver) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String service = GlobalClientInfo.getInstance(context).getService(intent.getStringExtra(Constants.KEY_CONFIG_TAG), str);
                if (TextUtils.isEmpty(service) && iAppReceiver != null) {
                    service = iAppReceiver.getService(str);
                }
                if (TextUtils.isEmpty(service)) {
                    service = GlobalClientInfo.getInstance(context).getService(str);
                }
                if (TextUtils.isEmpty(service) && !UtilityImpl.isMainProcess(context)) {
                    if ("accs".equals(str)) {
                        ALog.m122467e("MsgDistribute", "start MsgDistributeService", "dataId", str2);
                    } else {
                        ALog.m122468i("MsgDistribute", "start MsgDistributeService", "dataId", str2);
                    }
                    intent.setClassName(intent.getPackage(), m122336b());
                    C30174a.m122193a(context, intent);
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            ALog.m122466e("MsgDistribute", "handleMsgInChannelProcess", th2, new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    private void m122328a(Context context, Intent intent, String str, String str2, int i11, String str3, String str4, String str5, IAppReceiver iAppReceiver, int i12) {
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m122465d("MsgDistribute", "handleControlMsg", Constants.KEY_CONFIG_TAG, str, "dataId", str5, Constants.KEY_SERVICE_ID, str4, "command", Integer.valueOf(i11), Constants.KEY_ERROR_CODE, Integer.valueOf(i12), "appReceiver", iAppReceiver == null ? null : iAppReceiver.getClass().getName());
        }
        if (iAppReceiver != null) {
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i12 == 200) {
                        UtilityImpl.disableService(context);
                    }
                    iAppReceiver.onUnbindApp(i12);
                } else if (i11 == 3) {
                    iAppReceiver.onBindUser(str3, i12);
                } else if (i11 == 4) {
                    iAppReceiver.onUnbindUser(i12);
                } else if (i11 != 100) {
                    if (i11 == 101 && TextUtils.isEmpty(str4)) {
                        ALog.m122465d("MsgDistribute", "handleControlMsg serviceId isEmpty", new Object[0]);
                        byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                        if (byteArrayExtra != null) {
                            iAppReceiver.onData(str3, str5, byteArrayExtra);
                        }
                    }
                } else if (TextUtils.isEmpty(str4)) {
                    iAppReceiver.onSendData(str5, i12);
                }
            } else if (iAppReceiver instanceof IAppReceiverV1) {
                ((IAppReceiverV1) iAppReceiver).onBindApp(i12, null);
            } else {
                iAppReceiver.onBindApp(i12);
            }
        }
        if (i11 == 1 && GlobalClientInfo.f114808b != null && str2 != null && str2.equals(Config.m158019a(context))) {
            ALog.m122465d("MsgDistribute", "handleControlMsg agoo receiver onBindApp", new Object[0]);
            GlobalClientInfo.f114808b.onBindApp(i12, null);
            return;
        }
        if (iAppReceiver != null || i11 == 100 || i11 == 104 || i11 == 103) {
            return;
        }
        C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str4, "1", "appReceiver null return");
        UTMini.getInstance().commitEvent(66001, "MsgToBuss7", "commandId=" + i11, "serviceId=" + str4 + " errorCode=" + i12 + " dataId=" + str5, 221);
    }

    /* renamed from: a */
    public void m122332a(Context context, IAppReceiver iAppReceiver, Intent intent, String str, String str2, int i11, int i12) {
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(str)) {
            ALog.m122467e("MsgDistribute", "handleBusinessMsg start", "dataId", str2, Constants.KEY_SERVICE_ID, str, "command", Integer.valueOf(i11));
        }
        String service = GlobalClientInfo.getInstance(context).getService(intent.getStringExtra(Constants.KEY_CONFIG_TAG), str);
        if (TextUtils.isEmpty(service) && iAppReceiver != null) {
            service = iAppReceiver.getService(str);
        }
        if (TextUtils.isEmpty(service)) {
            service = GlobalClientInfo.getInstance(context).getService(str);
        }
        if (!TextUtils.isEmpty(service)) {
            if (ALog.isPrintLog(level) || "accs-impaas".equals(str)) {
                ALog.m122467e("MsgDistribute", "handleBusinessMsg to start service", PushClientConstants.TAG_CLASS_NAME, service);
            }
            NetPerformanceMonitor netPerformanceMonitorM122523a = C30246a.m122523a(intent);
            if (netPerformanceMonitorM122523a != null) {
                netPerformanceMonitorM122523a.start_service = System.currentTimeMillis();
            }
            intent.setClassName(context, service);
            C30174a.m122193a(context, intent);
        } else {
            AccsDataListener listener = GlobalClientInfo.getInstance(context).getListener(str);
            if (listener != null) {
                if (ALog.isPrintLog(level) || "accs-impaas".equals(str)) {
                    ALog.m122467e("MsgDistribute", "handleBusinessMsg getListener not null", new Object[0]);
                }
                C30246a.m122522a(context, intent, listener);
            } else {
                ALog.m122467e("MsgDistribute", "handleBusinessMsg getListener also null", new Object[0]);
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "service is null");
            }
        }
        UTMini.getInstance().commitEvent(66001, "MsgToBuss", "commandId=" + i11, "serviceId=" + str + " errorCode=" + i12 + " dataId=" + str2, 221);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("2commandId=");
        sb2.append(i11);
        sb2.append("serviceId=");
        sb2.append(str);
        C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb2.toString(), 0.0d);
    }

    /* renamed from: b */
    public String m122336b() {
        return C30255j.msgService;
    }

    /* renamed from: a */
    public void m122333a(Context context, Map<String, IAppReceiver> map, Intent intent, int i11, int i12) {
        TaoBaseService.ConnectInfo connectInfo;
        ALog.m122467e("MsgDistribute", "handBroadCastMsg", "command", Integer.valueOf(i11));
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, IAppReceiver> entry : map.entrySet()) {
                Map<String, String> allService = GlobalClientInfo.getInstance(context).getAllService(entry.getKey());
                if (allService == null) {
                    allService = entry.getValue().getAllServices();
                }
                if (allService != null) {
                    map2.putAll(allService);
                }
            }
        }
        if (i11 != 103) {
            if (i11 == 104) {
                for (String str : map2.keySet()) {
                    String service = (String) map2.get(str);
                    if (TextUtils.isEmpty(service)) {
                        service = GlobalClientInfo.getInstance(context).getService(str);
                    }
                    if (!TextUtils.isEmpty(service)) {
                        intent.setClassName(context, service);
                        C30174a.m122193a(context, intent);
                    }
                }
                return;
            }
            ALog.m122471w("MsgDistribute", "handBroadCastMsg not handled command", new Object[0]);
            return;
        }
        for (String str2 : map2.keySet()) {
            if ("accs".equals(str2) || "windvane".equals(str2) || "motu-remote".equals(str2)) {
                String service2 = (String) map2.get(str2);
                if (TextUtils.isEmpty(service2)) {
                    service2 = GlobalClientInfo.getInstance(context).getService(str2);
                }
                if (!TextUtils.isEmpty(service2)) {
                    intent.setClassName(context, service2);
                    C30174a.m122193a(context, intent);
                }
            }
        }
        boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
        String stringExtra = intent.getStringExtra("host");
        String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
        boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
        boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
        if (TextUtils.isEmpty(stringExtra)) {
            connectInfo = null;
        } else {
            if (booleanExtra) {
                connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3);
            } else {
                connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, i12, stringExtra2);
            }
            connectInfo.connected = booleanExtra;
        }
        if (connectInfo != null) {
            ALog.m122465d("MsgDistribute", "handBroadCastMsg ACTION_CONNECT_INFO", connectInfo);
            Intent intent2 = new Intent(Constants.ACTION_CONNECT_INFO);
            intent2.setPackage(context.getPackageName());
            intent2.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
            context.sendBroadcast(intent2);
            return;
        }
        ALog.m122467e("MsgDistribute", "handBroadCastMsg connect info null, host empty", new Object[0]);
    }

    /* renamed from: a */
    private boolean m122329a(Context context, Intent intent, String str, String str2) {
        boolean z11;
        boolean booleanExtra = intent.getBooleanExtra("routingAck", false);
        boolean booleanExtra2 = intent.getBooleanExtra("routingMsg", false);
        if (booleanExtra) {
            ALog.m122467e("MsgDistribute", "recieve routiong ack", "dataId", str, Constants.KEY_SERVICE_ID, str2);
            Set<String> set = f114907a;
            if (set != null) {
                set.remove(str);
            }
            C30256k.m122536a("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "");
            z11 = true;
        } else {
            z11 = false;
        }
        if (booleanExtra2) {
            try {
                String stringExtra = intent.getStringExtra("packageName");
                ALog.m122467e("MsgDistribute", "send routiong ack", "dataId", str, "to pkg", stringExtra, Constants.KEY_SERVICE_ID, str2);
                Intent intent2 = new Intent(Constants.ACTION_COMMAND);
                intent2.putExtra("command", 106);
                intent2.setClassName(stringExtra, C30255j.channelService);
                intent2.putExtra("routingAck", true);
                intent2.putExtra("packageName", stringExtra);
                intent2.putExtra("dataId", str);
                C30174a.m122193a(context, intent2);
                return z11;
            } catch (Throwable th2) {
                ALog.m122466e("MsgDistribute", "send routing ack", th2, Constants.KEY_SERVICE_ID, str2);
            }
        }
        return z11;
    }

    /* renamed from: a */
    private boolean m122330a(Context context, Intent intent, String str, String str2, String str3) {
        AccsClientConfig configByTag = !TextUtils.isEmpty(str3) ? AccsClientConfig.getConfigByTag(str3) : null;
        if (context.getPackageName().equals(intent.getPackage()) || !(configByTag == null || configByTag.isPullUpEnable())) {
            return false;
        }
        try {
            ALog.m122467e("MsgDistribute", "start MsgDistributeService", "receive pkg", context.getPackageName(), "target pkg", intent.getPackage(), Constants.KEY_SERVICE_ID, str2);
            intent.setClassName(intent.getPackage(), C30255j.msgService);
            intent.putExtra("routingMsg", true);
            intent.putExtra("packageName", context.getPackageName());
            C30174a.m122193a(context, intent);
            if (f114907a == null) {
                f114907a = new HashSet();
            }
            f114907a.add(str);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ThreadPoolExecutorFactory.schedule(new RunnableC30204i(this, str, str2, intent), 10L, TimeUnit.SECONDS);
        } catch (Throwable th3) {
            th = th3;
            C30256k.m122538a("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", "exception", th.toString());
            ALog.m122466e("MsgDistribute", "routing msg error, try election", th, Constants.KEY_SERVICE_ID, str2, "dataId", str);
            return true;
        }
        return true;
    }
}
