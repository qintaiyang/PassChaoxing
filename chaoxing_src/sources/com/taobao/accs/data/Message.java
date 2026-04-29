package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.net.AbstractC30214a;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.C30260o;
import com.taobao.accs.utl.C30261p;
import com.taobao.accs.utl.C30263r;
import com.taobao.accs.utl.UtilityImpl;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Message implements Serializable {
    public static int CONTROL_MAX_RETRY_TIMES = 5;
    public static final int EXT_HEADER_VALUE_MAX_LEN = 1023;
    public static final int FLAG_ACK_TYPE = 32;
    public static final int FLAG_BIZ_RET = 64;
    public static final int FLAG_DATA_TYPE = 32768;
    public static final int FLAG_ERR = 4096;
    public static final int FLAG_REQ_BIT1 = 16384;
    public static final int FLAG_REQ_BIT2 = 8192;
    public static final int FLAG_RET = 2048;
    public static final String KEY_BINDAPP = "ctrl_bindapp";
    public static final String KEY_BINDSERVICE = "ctrl_bindservice";
    public static final String KEY_BINDUSER = "ctrl_binduser";
    public static final String KEY_UNBINDAPP = "ctrl_unbindapp";
    public static final String KEY_UNBINDSERVICE = "ctrl_unbindservice";
    public static final String KEY_UNBINDUSER = "ctrl_unbinduser";
    public static final int MAX_RETRY_TIMES = 3;

    /* renamed from: a */
    static long f114838a = 1;

    /* renamed from: D */
    byte[] f114842D;

    /* renamed from: E */
    int f114843E;

    /* renamed from: F */
    long f114844F;

    /* renamed from: G */
    transient NetPerformanceMonitor f114845G;

    /* renamed from: I */
    C30195Id f114847I;
    public String cunstomDataId;

    /* renamed from: d */
    short f114850d;
    public String dataId;

    /* renamed from: e */
    short f114851e;

    /* renamed from: f */
    short f114852f;

    /* renamed from: g */
    byte f114853g;

    /* renamed from: h */
    byte f114854h;
    public URL host;

    /* renamed from: i */
    String f114855i;

    /* renamed from: j */
    String f114856j;

    /* renamed from: l */
    Map<Integer, String> f114858l;
    public long startSendTime;
    public boolean isAck = false;
    public boolean force = false;
    public boolean isCancel = false;

    /* renamed from: b */
    byte f114848b = 0;

    /* renamed from: c */
    byte f114849c = 0;

    /* renamed from: k */
    int f114857k = -1;

    /* renamed from: m */
    String f114859m = null;
    public Integer command = null;

    /* renamed from: n */
    Integer f114860n = 0;

    /* renamed from: o */
    String f114861o = null;
    public String appSign = null;

    /* renamed from: p */
    Integer f114862p = null;

    /* renamed from: q */
    String f114863q = null;

    /* renamed from: r */
    String f114864r = null;

    /* renamed from: s */
    String f114865s = null;

    /* renamed from: t */
    String f114866t = null;

    /* renamed from: u */
    String f114867u = null;

    /* renamed from: v */
    Integer f114868v = null;

    /* renamed from: w */
    String f114869w = null;

    /* renamed from: x */
    String f114870x = null;
    public String userinfo = null;
    public String serviceId = null;

    /* renamed from: y */
    String f114871y = null;

    /* renamed from: z */
    String f114872z = null;

    /* renamed from: A */
    String f114839A = null;

    /* renamed from: B */
    String f114840B = null;

    /* renamed from: C */
    String f114841C = null;
    public long delyTime = 0;
    public int retryTimes = 0;
    public int timeout = AbstractC30214a.ACCS_RECEIVE_TIMEOUT;
    public String bizId = null;

    /* renamed from: H */
    String f114846H = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.data.Message$Id */
    public static class C30195Id implements Serializable {

        /* renamed from: a */
        private int f114873a;

        /* renamed from: b */
        private String f114874b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C30195Id c30195Id = (C30195Id) obj;
            return this.f114873a == c30195Id.getId() || this.f114874b.equals(c30195Id.getDataId());
        }

        public String getDataId() {
            return this.f114874b;
        }

        public int getId() {
            return this.f114873a;
        }

        public int hashCode() {
            return this.f114874b.hashCode();
        }

        public C30195Id(int i11, String str) {
            this.f114873a = i11;
            this.f114874b = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MsgResType implements Serializable {
        public static final int INVALID = -1;
        public static final int NEED_ACK = 1;
        public static final int NO_ACK = 0;

        public static String name(int i11) {
            return i11 != 0 ? i11 != 1 ? "INVALID" : "NEED_ACK" : "NO_ACK";
        }

        public static int valueOf(int i11) {
            return i11 != 0 ? 1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MsgType implements Serializable {
        public static final int CONTROL = 0;
        public static final int DATA = 1;
        public static final int HANDSHAKE = 3;
        public static final int INVALID = -1;
        public static final int PING = 2;

        public static int valueOf(int i11) {
            int i12 = 1;
            if (i11 != 1) {
                i12 = 2;
                if (i11 != 2) {
                    i12 = 3;
                    if (i11 != 3) {
                        return 0;
                    }
                }
            }
            return i12;
        }

        public static String name(int i11) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "INVALID" : "HANDSHAKE" : "PING" : "DATA" : "CONTROL";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReqType {
        DATA,
        ACK,
        REQ,
        RES;

        public static ReqType valueOf(int i11) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? DATA : RES : REQ : ACK : DATA;
        }
    }

    @Deprecated
    public static Message buildBindApp(AbstractC30214a abstractC30214a, Context context, Intent intent) {
        return buildBindApp(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, context, intent);
    }

    @Deprecated
    public static Message buildBindService(AbstractC30214a abstractC30214a, Context context, Intent intent) {
        return buildBindService(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, intent);
    }

    @Deprecated
    public static Message buildBindUser(AbstractC30214a abstractC30214a, Context context, Intent intent) {
        return buildBindUser(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, intent);
    }

    @Deprecated
    public static Message buildPushAck(AbstractC30214a abstractC30214a, String str, String str2, String str3, boolean z11, short s11, String str4, Map<Integer, String> map) {
        return buildPushAck(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, str, str2, str3, z11, s11, str4, map);
    }

    @Deprecated
    public static Message buildRequest(AbstractC30214a abstractC30214a, Context context, String str, String str2, String str3, ACCSManager.AccsRequest accsRequest, boolean z11) {
        return buildRequest(context, abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, abstractC30214a.f114950i.getStoreId(), str, str2, accsRequest, z11);
    }

    @Deprecated
    public static Message buildSendData(AbstractC30214a abstractC30214a, Context context, String str, String str2, ACCSManager.AccsRequest accsRequest) {
        return buildSendData(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, abstractC30214a.f114950i.getStoreId(), context, str, accsRequest, true);
    }

    @Deprecated
    public static Message buildUnbindApp(AbstractC30214a abstractC30214a, Context context, Intent intent) {
        return buildUnbindApp(abstractC30214a.mo122376b((String) null), intent);
    }

    @Deprecated
    public static Message buildUnbindService(AbstractC30214a abstractC30214a, Context context, Intent intent) {
        return buildUnbindService(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, intent);
    }

    @Deprecated
    public static Message buildUnbindUser(AbstractC30214a abstractC30214a, Context context, Intent intent) {
        return buildUnbindUser(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, intent);
    }

    /* renamed from: a */
    public short m122280a(Map<Integer, String> map) {
        short length = 0;
        if (map != null) {
            try {
                for (Integer num : map.keySet()) {
                    num.intValue();
                    String str = map.get(num);
                    if (!TextUtils.isEmpty(str)) {
                        length = (short) (length + ((short) (str.getBytes("utf-8").length & 1023)) + 2);
                    }
                }
                return length;
            } catch (Exception e11) {
                e11.toString();
            }
        }
        return length;
    }

    public static Message BuildPing(boolean z11, int i11) {
        Message message = new Message();
        message.f114857k = 2;
        message.command = 201;
        message.force = z11;
        message.delyTime = i11;
        return message;
    }

    public static Message buildBackground(String str) {
        Message message = new Message();
        message.m122274a(1, ReqType.DATA, 0);
        message.command = 100;
        message.f114855i = Constants.TARGET_BACK;
        m122276a(str, message);
        return message;
    }

    public static Message buildBindApp(String str, String str2, Context context, Intent intent) {
        Message messageBuildBindApp = null;
        try {
            messageBuildBindApp = buildBindApp(context, str2, intent.getStringExtra("appKey"), intent.getStringExtra("app_sercet"), intent.getStringExtra("packageName"), intent.getStringExtra(Constants.KEY_TTID), intent.getStringExtra("appVersion"));
            m122276a(str, messageBuildBindApp);
            return messageBuildBindApp;
        } catch (Exception e11) {
            ALog.m122467e("Msg", "buildBindApp", e11.getMessage());
            return messageBuildBindApp;
        }
    }

    public static Message buildBindService(String str, String str2, Intent intent) {
        Message messageBuildBindService = null;
        try {
            messageBuildBindService = buildBindService(intent.getStringExtra("packageName"), intent.getStringExtra(Constants.KEY_SERVICE_ID));
            messageBuildBindService.f114846H = str2;
            m122276a(str, messageBuildBindService);
            return messageBuildBindService;
        } catch (Exception e11) {
            ALog.m122466e("Msg", "buildBindService", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildBindService;
        }
    }

    public static Message buildBindUser(String str, String str2, Intent intent) {
        Message messageBuildBindUser = null;
        try {
            messageBuildBindUser = buildBindUser(intent.getStringExtra("packageName"), intent.getStringExtra(Constants.KEY_USER_ID));
            if (messageBuildBindUser == null) {
                return messageBuildBindUser;
            }
            messageBuildBindUser.f114846H = str2;
            m122276a(str, messageBuildBindUser);
            return messageBuildBindUser;
        } catch (Exception e11) {
            ALog.m122466e("Msg", "buildBindUser", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildBindUser;
        }
    }

    public static Message buildErrorReportMessage(String str, String str2, String str3, int i11) {
        Message message = new Message();
        try {
            message.host = new URL(str3);
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
        }
        message.f114855i = Constants.TARGET_SERVICE_ST;
        message.m122274a(1, ReqType.DATA, 0);
        message.command = 100;
        message.f114842D = ("0|" + i11 + "|" + str + "|" + C30255j.m122534b(GlobalClientInfo.getContext()) + "|" + str2).getBytes();
        return message;
    }

    public static Message buildForeground(String str) {
        Message message = new Message();
        message.m122274a(1, ReqType.DATA, 0);
        message.command = 100;
        message.f114855i = Constants.TARGET_FORE;
        m122276a(str, message);
        return message;
    }

    public static Message buildHandshake(String str) {
        Message message = new Message();
        message.m122274a(3, ReqType.DATA, 1);
        message.f114859m = str;
        message.f114855i = Constants.TARGET_CONTROL;
        message.command = 200;
        return message;
    }

    public static Message buildParameterError(String str, int i11) {
        Message message = new Message();
        message.m122274a(1, ReqType.ACK, 0);
        message.command = Integer.valueOf(i11);
        message.f114859m = str;
        return message;
    }

    public static Message buildPushAck(String str, String str2, String str3, String str4, String str5, boolean z11, short s11, String str6, Map<Integer, String> map) {
        Message message = new Message();
        message.f114843E = 1;
        message.m122278a(s11, z11);
        message.f114856j = str3;
        message.f114855i = str4;
        message.dataId = str5;
        message.isAck = true;
        message.f114858l = map;
        try {
            try {
                if (TextUtils.isEmpty(str6)) {
                    message.host = new URL(str);
                } else {
                    message.host = new URL(str6);
                }
                message.f114846H = str2;
                if (message.host == null) {
                    message.host = new URL(str);
                    return message;
                }
            } catch (Throwable th2) {
                try {
                    ALog.m122466e("Msg", "buildPushAck", th2, new Object[0]);
                    if (message.host == null) {
                        message.host = new URL(str);
                    }
                } catch (Throwable th3) {
                    if (message.host == null) {
                        try {
                            message.host = new URL(str);
                        } catch (MalformedURLException e11) {
                            e11.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } catch (MalformedURLException e12) {
            e12.printStackTrace();
        }
        return message;
    }

    public static Message buildRequest(Context context, String str, String str2, String str3, String str4, String str5, ACCSManager.AccsRequest accsRequest, boolean z11) {
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.REQ, 1);
        message.command = 100;
        message.f114859m = str4;
        message.serviceId = accsRequest.serviceId;
        message.userinfo = accsRequest.userId;
        message.f114842D = accsRequest.data;
        String str6 = TextUtils.isEmpty(accsRequest.targetServiceName) ? accsRequest.serviceId : accsRequest.targetServiceName;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str5);
        sb2.append(str6);
        sb2.append("|");
        String str7 = accsRequest.target;
        if (str7 == null) {
            str7 = "";
        }
        sb2.append(str7);
        message.f114855i = sb2.toString();
        if (TextUtils.isEmpty(accsRequest.dataId)) {
            accsRequest.dataId = message.getMsgId().getDataId();
        }
        message.cunstomDataId = accsRequest.dataId;
        message.bizId = accsRequest.businessId;
        message.f114846H = str2;
        int i11 = accsRequest.timeout;
        if (i11 > 0) {
            message.timeout = i11;
        }
        if (z11) {
            m122277a(str, message, accsRequest);
        } else {
            message.host = accsRequest.host;
        }
        m122275a(message, GlobalClientInfo.getInstance(context).getSid(str2), GlobalClientInfo.getInstance(context).getUserId(str2), str3, GlobalClientInfo.f114809c, accsRequest.businessId, accsRequest.tag);
        NetPerformanceMonitor netPerformanceMonitor = new NetPerformanceMonitor();
        message.f114845G = netPerformanceMonitor;
        netPerformanceMonitor.setDataId(accsRequest.dataId);
        message.f114845G.setServiceId(accsRequest.serviceId);
        message.f114845G.setHost(message.host.toString());
        message.f114846H = str2;
        return message;
    }

    @Deprecated
    public static Message buildSendData(AbstractC30214a abstractC30214a, Context context, String str, String str2, ACCSManager.AccsRequest accsRequest, boolean z11) {
        return buildSendData(abstractC30214a.mo122376b((String) null), abstractC30214a.f114954m, abstractC30214a.f114950i.getStoreId(), context, str, accsRequest, z11);
    }

    public static Message buildUnbindApp(String str, Intent intent) {
        ALog.m122467e("Msg", "buildUnbindApp1" + UtilityImpl.m122483a(new Exception()), new Object[0]);
        Message messageBuildUnbindApp = null;
        try {
            messageBuildUnbindApp = buildUnbindApp(str, intent.getStringExtra("packageName"));
            m122276a(str, messageBuildUnbindApp);
            return messageBuildUnbindApp;
        } catch (Exception e11) {
            ALog.m122467e("Msg", "buildUnbindApp1", e11.getMessage());
            return messageBuildUnbindApp;
        }
    }

    public static Message buildUnbindService(String str, String str2, Intent intent) {
        Message messageBuildUnbindService = null;
        try {
            messageBuildUnbindService = buildUnbindService(intent.getStringExtra("packageName"), intent.getStringExtra(Constants.KEY_SERVICE_ID));
            messageBuildUnbindService.f114846H = str2;
            m122276a(str, messageBuildUnbindService);
            return messageBuildUnbindService;
        } catch (Exception e11) {
            ALog.m122466e("Msg", "buildUnbindService", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildUnbindService;
        }
    }

    public static Message buildUnbindUser(String str, String str2, Intent intent) {
        Message messageBuildUnbindUser = null;
        try {
            messageBuildUnbindUser = buildUnbindUser(intent.getStringExtra("packageName"));
            messageBuildUnbindUser.f114846H = str2;
            m122276a(str, messageBuildUnbindUser);
            return messageBuildUnbindUser;
        } catch (Exception e11) {
            ALog.m122466e("Msg", "buildUnbindUser", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildUnbindUser;
        }
    }

    /* renamed from: c */
    private String m122279c() {
        return "Msg_" + this.f114846H;
    }

    /* renamed from: b */
    public void m122282b() throws JSONException, UnsupportedEncodingException {
        Integer num = this.command;
        if (num == null || num.intValue() == 100 || this.command.intValue() == 102) {
            return;
        }
        this.f114842D = new C30261p.a().m122547a("command", this.command.intValue() == 100 ? null : this.command).m122549a("appKey", this.f114861o).m122547a(Constants.KEY_OS_TYPE, this.f114862p).m122549a("sign", this.appSign).m122547a("sdkVersion", this.f114868v).m122549a("appVersion", this.f114867u).m122549a(Constants.KEY_TTID, this.f114869w).m122549a(Constants.KEY_MODEL, this.f114871y).m122549a("brand", this.f114872z).m122549a("imei", this.f114839A).m122549a(Constants.KEY_IMSI, this.f114840B).m122549a(Constants.KYE_MAC_ADDRESS, this.f114870x).m122549a("os", this.f114863q).m122549a(Constants.KEY_EXTS, this.f114866t).m122550a().toString().getBytes("utf-8");
    }

    public String getDataId() {
        return this.dataId;
    }

    public long getDelyTime() {
        return this.delyTime;
    }

    public C30195Id getMsgId() {
        return this.f114847I;
    }

    public NetPerformanceMonitor getNetPermanceMonitor() {
        return this.f114845G;
    }

    public int getNode() {
        return this.f114843E;
    }

    public String getPackageName() {
        String str = this.f114859m;
        return str == null ? "" : str;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public int getType() {
        return this.f114857k;
    }

    public boolean isControlFrame() {
        return Constants.TARGET_CONTROL.equals(this.f114855i);
    }

    public void setSendTime(long j11) {
        this.f114844F = j11;
    }

    private Message() {
        synchronized (Message.class) {
            this.startSendTime = System.currentTimeMillis();
            String str = this.startSendTime + C3734b.f7400h + f114838a;
            this.dataId = str;
            long j11 = f114838a;
            f114838a = 1 + j11;
            this.f114847I = new C30195Id((int) j11, str);
        }
    }

    public static Message buildSendData(String str, String str2, String str3, Context context, String str4, ACCSManager.AccsRequest accsRequest) {
        return buildSendData(str, str2, str3, context, str4, accsRequest, true);
    }

    public byte[] build(Context context, int i11) throws IOException {
        String str;
        byte[] bytes;
        int length;
        try {
            m122282b();
        } catch (UnsupportedEncodingException e11) {
            ALog.m122466e(m122279c(), "build2", e11, new Object[0]);
        } catch (JSONException e12) {
            ALog.m122466e(m122279c(), "build1", e12, new Object[0]);
        }
        byte[] bArr = this.f114842D;
        if (bArr == null) {
            str = "";
        } else {
            str = new String(bArr);
        }
        m122281a();
        if (!this.isAck) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(UtilityImpl.m122513j(context));
            sb2.append("|");
            sb2.append(this.f114859m);
            sb2.append("|");
            String str2 = this.serviceId;
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append("|");
            String str3 = this.userinfo;
            if (str3 == null) {
                str3 = "";
            }
            sb2.append(str3);
            this.f114856j = sb2.toString();
        }
        try {
            bytes = (this.dataId + "").getBytes("utf-8");
            this.f114854h = (byte) this.f114856j.getBytes("utf-8").length;
            this.f114853g = (byte) this.f114855i.getBytes("utf-8").length;
        } catch (Exception e13) {
            e13.printStackTrace();
            ALog.m122466e(m122279c(), "build3", e13, new Object[0]);
            bytes = (this.dataId + "").getBytes();
            this.f114854h = (byte) this.f114856j.getBytes().length;
            this.f114853g = (byte) this.f114855i.getBytes().length;
        }
        short sM122280a = m122280a(this.f114858l);
        int length2 = this.f114853g + 4 + this.f114854h + 1 + bytes.length;
        byte[] bArr2 = this.f114842D;
        if (bArr2 == null) {
            length = 0;
        } else {
            length = bArr2.length;
        }
        short s11 = (short) (length2 + length + sM122280a + 2);
        this.f114851e = s11;
        this.f114850d = (short) (s11 + 2);
        C30263r c30263r = new C30263r(this.f114850d + 6);
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            ALog.m122465d(m122279c(), "Build Message", "dataId", new String(bytes));
        }
        try {
            c30263r.m122554a((byte) (this.f114848b | ISO7816.INS_VERIFY_20));
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tversion:2 compress:" + ((int) this.f114848b), new Object[0]);
            }
            if (i11 == 0) {
                c30263r.m122554a(Byte.MIN_VALUE);
                if (ALog.isPrintLog(level)) {
                    ALog.m122465d(m122279c(), "\tflag: 0x80", new Object[0]);
                }
            } else {
                c30263r.m122554a(InterfaceC3877j.a.f7832g0);
                if (ALog.isPrintLog(level)) {
                    ALog.m122465d(m122279c(), "\tflag: 0x40", new Object[0]);
                }
            }
            c30263r.m122555a(this.f114850d);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\ttotalLength:" + ((int) this.f114850d), new Object[0]);
            }
            c30263r.m122555a(this.f114851e);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tdataLength:" + ((int) this.f114851e), new Object[0]);
            }
            c30263r.m122555a(this.f114852f);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tflags:" + Integer.toHexString(this.f114852f), new Object[0]);
            }
            c30263r.m122554a(this.f114853g);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\ttargetLength:" + ((int) this.f114853g), new Object[0]);
            }
            c30263r.write(this.f114855i.getBytes("utf-8"));
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\ttarget:" + this.f114855i, new Object[0]);
            }
            c30263r.m122554a(this.f114854h);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tsourceLength:" + ((int) this.f114854h), new Object[0]);
            }
            c30263r.write(this.f114856j.getBytes("utf-8"));
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tsource:" + this.f114856j, new Object[0]);
            }
            c30263r.m122554a((byte) bytes.length);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tdataIdLength:" + bytes.length, new Object[0]);
            }
            c30263r.write(bytes);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\tdataId:" + new String(bytes), new Object[0]);
            }
            c30263r.m122555a(sM122280a);
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(m122279c(), "\textHeader len:" + ((int) sM122280a), new Object[0]);
            }
            Map<Integer, String> map = this.f114858l;
            if (map != null) {
                for (Integer num : map.keySet()) {
                    int iIntValue = num.intValue();
                    String str4 = this.f114858l.get(num);
                    if (!TextUtils.isEmpty(str4)) {
                        c30263r.m122555a((short) ((((short) iIntValue) << 10) | ((short) (str4.getBytes("utf-8").length & 1023))));
                        c30263r.write(str4.getBytes("utf-8"));
                        if (ALog.isPrintLog(ALog.Level.D)) {
                            ALog.m122465d(m122279c(), "\textHeader key:" + iIntValue + " value:" + str4, new Object[0]);
                        }
                    }
                }
            }
            byte[] bArr3 = this.f114842D;
            if (bArr3 != null) {
                c30263r.write(bArr3);
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d(m122279c(), "\toriData:" + str, new Object[0]);
            }
            c30263r.flush();
        } catch (IOException e14) {
            ALog.m122466e(m122279c(), "build4", e14, new Object[0]);
        }
        byte[] byteArray = c30263r.toByteArray();
        try {
            c30263r.close();
        } catch (IOException e15) {
            ALog.m122466e(m122279c(), "build5", e15, new Object[0]);
        }
        return byteArray;
    }

    public boolean isTimeOut() {
        boolean z11;
        if ((System.currentTimeMillis() - this.startSendTime) + this.delyTime >= this.timeout) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            ALog.m122467e(m122279c(), "delay time:" + this.delyTime + " beforeSendTime:" + (System.currentTimeMillis() - this.startSendTime) + " timeout" + this.timeout, new Object[0]);
        }
        return z11;
    }

    public static Message buildSendData(String str, String str2, String str3, Context context, String str4, ACCSManager.AccsRequest accsRequest, boolean z11) {
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.DATA, 1);
        message.command = 100;
        message.f114859m = str4;
        message.serviceId = accsRequest.serviceId;
        message.userinfo = accsRequest.userId;
        message.f114842D = accsRequest.data;
        String str5 = TextUtils.isEmpty(accsRequest.targetServiceName) ? accsRequest.serviceId : accsRequest.targetServiceName;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Constants.TARGET_SERVICE_PRE);
        sb2.append(str5);
        sb2.append("|");
        String str6 = accsRequest.target;
        if (str6 == null) {
            str6 = "";
        }
        sb2.append(str6);
        message.f114855i = sb2.toString();
        if (TextUtils.isEmpty(accsRequest.dataId)) {
            accsRequest.dataId = message.getMsgId().getDataId();
        }
        message.cunstomDataId = accsRequest.dataId;
        message.bizId = accsRequest.businessId;
        int i11 = accsRequest.timeout;
        if (i11 > 0) {
            message.timeout = i11;
        }
        if (z11) {
            m122277a(str, message, accsRequest);
        } else {
            message.host = accsRequest.host;
        }
        m122275a(message, GlobalClientInfo.getInstance(context).getSid(str2), GlobalClientInfo.getInstance(context).getUserId(str2), str3, GlobalClientInfo.f114809c, accsRequest.businessId, accsRequest.tag);
        NetPerformanceMonitor netPerformanceMonitor = new NetPerformanceMonitor();
        message.f114845G = netPerformanceMonitor;
        netPerformanceMonitor.setMsgType(0);
        message.f114845G.setDataId(accsRequest.dataId);
        message.f114845G.setServiceId(accsRequest.serviceId);
        message.f114845G.setHost(message.host.toString());
        message.f114846H = str2;
        return message;
    }

    /* renamed from: a */
    public void m122281a() throws IOException {
        GZIPOutputStream gZIPOutputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            try {
                if (this.f114842D == null) {
                    return;
                }
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th3) {
                    gZIPOutputStream = null;
                    th2 = th3;
                }
                try {
                    gZIPOutputStream.write(this.f114842D);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (byteArray != null && byteArray.length < this.f114842D.length) {
                        this.f114842D = byteArray;
                        this.f114848b = (byte) 1;
                    }
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        Log.e(m122279c(), th2.toString());
                        th2.printStackTrace();
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    } catch (Throwable th5) {
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Exception unused) {
                                throw th5;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                gZIPOutputStream = null;
                th2 = th6;
                byteArrayOutputStream = null;
            }
        } catch (Exception unused2) {
        }
    }

    @Deprecated
    public static Message buildUnbindApp(AbstractC30214a abstractC30214a, Context context, String str, String str2, String str3, String str4) {
        return buildUnbindApp(abstractC30214a.mo122376b((String) null), str);
    }

    public static Message buildUnbindApp(String str, String str2) {
        Message message = null;
        try {
            ALog.m122465d("Msg", "buildUnbindApp", new Object[0]);
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            Message message2 = new Message();
            try {
                message2.f114843E = 1;
                message2.m122274a(1, ReqType.DATA, 1);
                message2.f114859m = str2;
                message2.f114855i = Constants.TARGET_CONTROL;
                message2.command = 2;
                message2.f114859m = str2;
                message2.f114868v = 221;
                message2.cunstomDataId = KEY_UNBINDAPP;
                m122276a(str, message2);
                return message2;
            } catch (Exception e11) {
                e = e11;
                message = message2;
                ALog.m122467e("Msg", "buildUnbindApp", e.getMessage());
                return message;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    @Deprecated
    public static Message buildUnbindUser(Context context, String str, String str2, String str3, String str4, String str5) {
        return buildUnbindUser(str);
    }

    public static Message buildUnbindUser(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.DATA, 1);
        message.f114859m = str;
        message.f114855i = Constants.TARGET_CONTROL;
        message.command = 4;
        message.f114868v = 221;
        message.cunstomDataId = KEY_UNBINDUSER;
        return message;
    }

    @Deprecated
    public static Message buildBindService(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        return buildBindService(str, str3);
    }

    @Deprecated
    public static Message buildBindUser(Context context, String str, String str2, String str3, String str4, String str5) {
        return buildBindUser(str, str4);
    }

    @Deprecated
    public static Message buildUnbindService(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        return buildUnbindService(str, str3);
    }

    @Deprecated
    public static Message buildBindApp(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return buildBindApp(context, str, str2, str3, str4, str5, str6);
    }

    public static Message buildBindService(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.DATA, 1);
        message.f114859m = str;
        message.serviceId = str2;
        message.f114855i = Constants.TARGET_CONTROL;
        message.command = 5;
        message.f114859m = str;
        message.serviceId = str2;
        message.f114868v = 221;
        message.cunstomDataId = KEY_BINDSERVICE;
        return message;
    }

    public static Message buildBindUser(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.DATA, 1);
        message.f114859m = str;
        message.userinfo = str2;
        message.f114855i = Constants.TARGET_CONTROL;
        message.command = 3;
        message.f114859m = str;
        message.userinfo = str2;
        message.f114868v = 221;
        message.cunstomDataId = KEY_BINDUSER;
        return message;
    }

    public static Message buildUnbindService(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.DATA, 1);
        message.f114859m = str;
        message.serviceId = str2;
        message.f114855i = Constants.TARGET_CONTROL;
        message.command = 6;
        message.f114859m = str;
        message.serviceId = str2;
        message.f114868v = 221;
        message.cunstomDataId = KEY_UNBINDSERVICE;
        return message;
    }

    public static Message buildBindApp(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.f114843E = 1;
        message.m122274a(1, ReqType.DATA, 1);
        message.f114862p = 1;
        message.f114863q = Build.VERSION.SDK_INT + "";
        message.f114859m = str4;
        message.f114855i = Constants.TARGET_CONTROL;
        message.command = 1;
        message.f114861o = str2;
        message.appSign = UtilityImpl.m122482a(str2, str3, UtilityImpl.m122513j(context));
        message.f114868v = 221;
        message.f114867u = str6;
        message.f114859m = str4;
        message.f114869w = str5;
        message.f114871y = Build.MODEL;
        message.f114872z = Build.BRAND;
        message.cunstomDataId = KEY_BINDAPP;
        message.f114846H = str;
        C30261p.a aVar = new C30261p.a();
        aVar.m122549a("notifyEnable", UtilityImpl.m122520o(context));
        aVar.m122549a("romInfo", new C30260o().mo122545a());
        message.f114866t = aVar.m122550a().toString();
        UtilityImpl.m122487a(context, Constants.SP_FILE_NAME, UtilityImpl.m122520o(context));
        return message;
    }

    /* renamed from: a */
    private static void m122277a(String str, Message message, ACCSManager.AccsRequest accsRequest) {
        URL url = accsRequest.host;
        if (url == null) {
            try {
                message.host = new URL(str);
                return;
            } catch (MalformedURLException e11) {
                ALog.m122466e("Msg", "setUnit", e11, new Object[0]);
                e11.printStackTrace();
                return;
            }
        }
        message.host = url;
    }

    /* renamed from: a */
    private static void m122276a(String str, Message message) {
        try {
            message.host = new URL(str);
        } catch (Exception e11) {
            ALog.m122466e("Msg", "setControlHost", e11, new Object[0]);
        }
    }

    /* renamed from: a */
    private static void m122275a(Message message, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str6) && str4 == null) {
            return;
        }
        message.f114858l = new HashMap();
        if (str5 != null && UtilityImpl.m122478a(str5) <= 1023) {
            message.f114858l.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_BUSINESS.ordinal()), str5);
        }
        if (str != null && UtilityImpl.m122478a(str) <= 1023) {
            message.f114858l.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_SID.ordinal()), str);
        }
        if (str2 != null && UtilityImpl.m122478a(str2) <= 1023) {
            message.f114858l.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_USERID.ordinal()), str2);
        }
        if (str6 != null && UtilityImpl.m122478a(str6) <= 1023) {
            message.f114858l.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_TAG.ordinal()), str6);
        }
        if (str4 != null && UtilityImpl.m122478a(str4) <= 1023) {
            message.f114858l.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_COOKIE.ordinal()), str4);
        }
        if (str3 == null || UtilityImpl.m122478a(str3) > 1023) {
            return;
        }
        message.f114858l.put(19, str3);
    }

    /* renamed from: a */
    private void m122274a(int i11, ReqType reqType, int i12) {
        this.f114857k = i11;
        if (i11 != 2) {
            this.f114852f = (short) (((((i11 & 1) << 4) | (reqType.ordinal() << 2)) | i12) << 11);
        }
    }

    /* renamed from: a */
    private void m122278a(short s11, boolean z11) {
        this.f114857k = 1;
        short s12 = (short) (((short) (((short) (((short) (s11 & (-16385))) | 8192)) & (-2049))) & (-65));
        this.f114852f = s12;
        if (z11) {
            this.f114852f = (short) (s12 | 32);
        }
    }
}
