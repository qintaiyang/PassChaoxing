package com.taobao.accs.flowcontrol;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlowControl {
    public static final int DELAY_MAX = -1;
    public static final int DELAY_MAX_BRUSH = -1000;
    public static final int HIGH_FLOW_CTRL = 2;
    public static final int HIGH_FLOW_CTRL_BRUSH = 3;
    public static final int LOW_FLOW_CTRL = 1;
    public static final int NO_FLOW_CTRL = 0;
    public static final String SERVICE_ALL = "ALL";
    public static final String SERVICE_ALL_BRUSH = "ALL_BRUSH";
    public static final int STATUS_FLOW_CTRL_ALL = 420;
    public static final int STATUS_FLOW_CTRL_BRUSH = 422;
    public static final int STATUS_FLOW_CTRL_CUR = 421;

    /* renamed from: a */
    private Context f114919a;

    /* renamed from: b */
    private FlowCtrlInfoHolder f114920b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FlowControlInfo implements Serializable {
        private static final long serialVersionUID = -2259991484877844919L;
        public String bizId;
        public long delayTime;
        public long expireTime;
        public String serviceId;
        public long startTime;
        public int status;

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("flow ctrl serviceId:");
            stringBuffer.append(this.serviceId);
            stringBuffer.append(" bizId:");
            stringBuffer.append(this.bizId);
            stringBuffer.append(" status:");
            stringBuffer.append(this.status);
            stringBuffer.append(" delayTime:");
            stringBuffer.append(this.delayTime);
            stringBuffer.append(" startTime:");
            stringBuffer.append(this.startTime);
            stringBuffer.append(" expireTime:");
            stringBuffer.append(this.expireTime);
            return stringBuffer.toString();
        }

        public FlowControlInfo(String str, String str2, int i11, long j11, long j12, long j13) {
            this.serviceId = str;
            this.bizId = str2;
            this.status = i11;
            this.delayTime = j11;
            this.expireTime = j12 <= 0 ? 0L : j12;
            this.startTime = j13 <= 0 ? 0L : j13;
        }

        public boolean isExpired() {
            if (System.currentTimeMillis() - (this.startTime + this.expireTime) > 0) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FlowCtrlInfoHolder implements Serializable {
        private static final long serialVersionUID = 6307563052429742524L;
        Map<String, FlowControlInfo> flowCtrlMap = null;

        public FlowControlInfo get(String str, String str2) {
            if (this.flowCtrlMap == null) {
                return null;
            }
            if (!TextUtils.isEmpty(str2)) {
                str = str + "_" + str2;
            }
            return this.flowCtrlMap.get(str);
        }

        public void put(String str, String str2, FlowControlInfo flowControlInfo) {
            if (!TextUtils.isEmpty(str2)) {
                str = str + "_" + str2;
            }
            if (this.flowCtrlMap == null) {
                this.flowCtrlMap = new HashMap();
            }
            this.flowCtrlMap.put(str, flowControlInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0154 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0156  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m122340a(Map<Integer, String> map, String str) {
        long jLongValue;
        int iIntValue;
        long j11;
        FlowControlInfo flowControlInfo;
        if (map != null) {
            try {
                String str2 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_STATUS.ordinal()));
                String str3 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_DELAY.ordinal()));
                String str4 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_EXPIRE.ordinal()));
                String str5 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_BUSINESS.ordinal()));
                iIntValue = TextUtils.isEmpty(str2) ? 0 : Integer.valueOf(str2).intValue();
                try {
                    jLongValue = TextUtils.isEmpty(str3) ? 0L : Long.valueOf(str3).longValue();
                    try {
                        long jLongValue2 = TextUtils.isEmpty(str4) ? 0L : Long.valueOf(str4).longValue();
                        if ((iIntValue != 420 && iIntValue != 421 && iIntValue != 422) || !m122339a(jLongValue, jLongValue2)) {
                            return 0;
                        }
                        try {
                            synchronized (this) {
                                try {
                                    if (this.f114920b == null) {
                                        this.f114920b = new FlowCtrlInfoHolder();
                                    }
                                    if (iIntValue == 420) {
                                        j11 = jLongValue;
                                        flowControlInfo = new FlowControlInfo("ALL", "", iIntValue, j11, jLongValue2, System.currentTimeMillis());
                                        this.f114920b.put("ALL", "", flowControlInfo);
                                    } else {
                                        long j12 = jLongValue2;
                                        j11 = jLongValue;
                                        if (iIntValue == 422) {
                                            flowControlInfo = new FlowControlInfo(SERVICE_ALL_BRUSH, "", iIntValue, j11, j12, System.currentTimeMillis());
                                            this.f114920b.put(SERVICE_ALL_BRUSH, "", flowControlInfo);
                                        } else if (iIntValue != 421 || TextUtils.isEmpty(str)) {
                                            flowControlInfo = null;
                                        } else {
                                            int i11 = iIntValue;
                                            jLongValue = j11;
                                            try {
                                                FlowControlInfo flowControlInfo2 = new FlowControlInfo(str, str5, i11, jLongValue, j12, System.currentTimeMillis());
                                                iIntValue = i11;
                                                j11 = jLongValue;
                                                this.f114920b.put(str, str5, flowControlInfo2);
                                                flowControlInfo = flowControlInfo2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                iIntValue = i11;
                                                long j13 = jLongValue;
                                                try {
                                                    throw th;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    jLongValue = j13;
                                                    ALog.m122466e("FlowControl", "updateFlowCtrlInfo", th, new Object[0]);
                                                    if (jLongValue <= 0) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (flowControlInfo != null) {
                                        ALog.m122467e("FlowControl", "updateFlowCtrlInfo " + flowControlInfo.toString(), new Object[0]);
                                    }
                                    jLongValue = j11;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    jLongValue = 0;
                }
            } catch (Throwable th8) {
                th = th8;
                jLongValue = 0;
                iIntValue = 0;
            }
        } else {
            jLongValue = 0;
            iIntValue = 0;
        }
        if (jLongValue <= 0) {
            return 1;
        }
        if (jLongValue == 0) {
            return 0;
        }
        return 422 == iIntValue ? 3 : 2;
    }

    public FlowControl(Context context) {
        this.f114919a = context;
    }

    /* renamed from: a */
    private boolean m122339a(long j11, long j12) {
        if (j11 != 0 && j12 > 0) {
            return true;
        }
        ALog.m122467e("FlowControl", "error flow ctrl info", new Object[0]);
        return false;
    }

    /* renamed from: a */
    public long m122341a(String str, String str2) {
        long j11;
        long j12;
        long j13;
        FlowCtrlInfoHolder flowCtrlInfoHolder = this.f114920b;
        long j14 = 0;
        if (flowCtrlInfoHolder == null || flowCtrlInfoHolder.flowCtrlMap == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        synchronized (this) {
            try {
                FlowControlInfo flowControlInfo = this.f114920b.get("ALL", null);
                FlowControlInfo flowControlInfo2 = this.f114920b.get(SERVICE_ALL_BRUSH, null);
                FlowControlInfo flowControlInfo3 = this.f114920b.get(str, null);
                FlowControlInfo flowControlInfo4 = this.f114920b.get(str, str2);
                j11 = (flowControlInfo == null || flowControlInfo.isExpired()) ? 0L : flowControlInfo.delayTime;
                long j15 = (flowControlInfo2 == null || flowControlInfo2.isExpired()) ? 0L : flowControlInfo2.delayTime;
                j12 = (flowControlInfo3 == null || flowControlInfo3.isExpired()) ? 0L : flowControlInfo3.delayTime;
                if (flowControlInfo4 != null && !flowControlInfo4.isExpired()) {
                    j14 = flowControlInfo4.delayTime;
                }
                j13 = -1;
                if (j11 != -1 && j14 != -1 && j12 != -1) {
                    if (j15 == -1) {
                        j13 = -1000;
                    } else {
                        long j16 = j11 > j14 ? j11 : j14;
                        j13 = j16 > j12 ? j16 : j12;
                    }
                }
                if ((flowControlInfo4 != null && flowControlInfo4.isExpired()) || (flowControlInfo != null && flowControlInfo.isExpired())) {
                    m122338a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ALog.m122467e("FlowControl", "getFlowCtrlDelay service " + str + " biz " + str2 + " result:" + j13 + " global:" + j11 + " serviceDelay:" + j12 + " bidDelay:" + j14, new Object[0]);
        return j13;
    }

    /* renamed from: a */
    private void m122338a() {
        FlowCtrlInfoHolder flowCtrlInfoHolder = this.f114920b;
        if (flowCtrlInfoHolder == null || flowCtrlInfoHolder.flowCtrlMap == null) {
            return;
        }
        synchronized (this) {
            try {
                Iterator<Map.Entry<String, FlowControlInfo>> it = this.f114920b.flowCtrlMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().isExpired()) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
