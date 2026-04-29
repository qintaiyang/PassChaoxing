package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.antibrush.AntiBrush;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.accs.net.AbstractC30214a;
import com.taobao.accs.net.C30224k;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p440ut.monitor.TrafficsMonitor;
import com.taobao.accs.p440ut.p441a.C30239a;
import com.taobao.accs.p440ut.p441a.C30240b;
import com.taobao.accs.p440ut.p441a.C30242d;
import com.taobao.accs.p440ut.p441a.C30243e;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.C30261p;
import com.taobao.accs.utl.C30264s;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.data.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30199d {

    /* renamed from: b */
    public int f114889b;

    /* renamed from: c */
    protected TrafficsMonitor f114890c;

    /* renamed from: d */
    public FlowControl f114891d;

    /* renamed from: e */
    public AntiBrush f114892e;

    /* renamed from: i */
    private Context f114896i;

    /* renamed from: j */
    private C30242d f114897j;

    /* renamed from: k */
    private Message f114898k;

    /* renamed from: l */
    private AbstractC30214a f114899l;

    /* renamed from: m */
    private String f114900m;

    /* renamed from: g */
    private ConcurrentMap<Message.C30195Id, Message> f114894g = new ConcurrentHashMap();

    /* renamed from: a */
    public ConcurrentMap<String, ScheduledFuture<?>> f114888a = new ConcurrentHashMap();

    /* renamed from: h */
    private boolean f114895h = false;

    /* renamed from: f */
    public String f114893f = "";

    /* renamed from: n */
    private LinkedHashMap<String, String> f114901n = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.data.MessageHandler$1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            if (size() > 50) {
                return true;
            }
            return false;
        }
    };

    /* renamed from: o */
    private Map<String, C30196a> f114902o = new HashMap();

    /* renamed from: p */
    private Runnable f114903p = new RunnableC30201f(this);

    /* renamed from: b */
    private boolean m122301b(int i11) {
        return i11 == -1 || i11 == -9 || i11 == -10 || i11 == -11;
    }

    /* renamed from: a */
    public void m122315a(byte[] bArr) throws IOException {
        m122316a(bArr, (String) null);
    }

    /* renamed from: c */
    public boolean m122320c() {
        return this.f114895h;
    }

    /* renamed from: d */
    public int m122321d() {
        return this.f114894g.size();
    }

    /* renamed from: c */
    private boolean m122303c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f114901n.containsKey(str);
    }

    /* renamed from: d */
    private void m122304d(String str) throws IOException {
        if (TextUtils.isEmpty(str) || this.f114901n.containsKey(str)) {
            return;
        }
        this.f114901n.put(str, str);
        m122306j();
    }

    /* renamed from: i */
    private void m122305i() throws IOException {
        try {
            File file = new File(this.f114896i.getDir("accs", 0), "message" + this.f114899l.m122390i());
            if (!file.exists()) {
                ALog.m122465d(this.f114900m, "message file not exist", new Object[0]);
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return;
                }
                this.f114901n.put(line, line);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j */
    private void m122306j() throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f114896i.getDir("accs", 0), "message" + this.f114899l.m122390i()));
            fileWriter.write("");
            Iterator<String> it = this.f114901n.keySet().iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) "\r\n");
            }
            fileWriter.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m122316a(byte[] bArr, String str) throws IOException {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m122468i(this.f114900m, "onMessage", "host", str);
        }
        C30264s c30264s = new C30264s(bArr);
        try {
            int iM122556a = c30264s.m122556a();
            int i11 = (iM122556a & 240) >> 4;
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(this.f114900m, "version:" + i11, new Object[0]);
            }
            int i12 = iM122556a & 15;
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(this.f114900m, "compress:" + i12, new Object[0]);
            }
            c30264s.m122556a();
            int iM122558b = c30264s.m122558b();
            if (ALog.isPrintLog(level)) {
                ALog.m122465d(this.f114900m, "totalLen:" + iM122558b, new Object[0]);
            }
            int i13 = 0;
            while (i13 < iM122558b) {
                int iM122558b2 = c30264s.m122558b();
                int i14 = i13 + 2;
                if (iM122558b2 <= 0) {
                    throw new IOException("data format error");
                }
                byte[] bArr2 = new byte[iM122558b2];
                c30264s.read(bArr2);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m122465d(this.f114900m, "buf len:" + iM122558b2, new Object[0]);
                }
                i13 = i14 + iM122558b2;
                m122292a(i12, bArr2, str, i11);
            }
        } catch (Throwable th2) {
            try {
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.f114889b + th2.toString());
                ALog.m122466e(this.f114900m, "", th2, new Object[0]);
            } finally {
                c30264s.close();
            }
        }
    }

    /* renamed from: b */
    public void m122318b() {
        ALog.m122465d(this.f114900m, "onRcvPing", new Object[0]);
        synchronized (C30199d.class) {
            this.f114895h = false;
        }
    }

    /* renamed from: e */
    public Collection<Message> m122322e() {
        return this.f114894g.values();
    }

    /* renamed from: f */
    public Set<Message.C30195Id> m122323f() {
        return this.f114894g.keySet();
    }

    /* renamed from: g */
    public C30242d m122324g() {
        return this.f114897j;
    }

    public C30199d(Context context, AbstractC30214a abstractC30214a) throws IOException {
        String str;
        this.f114900m = "MsgRecv_";
        this.f114896i = context;
        this.f114899l = abstractC30214a;
        this.f114890c = new TrafficsMonitor(context);
        this.f114891d = new FlowControl(this.f114896i);
        this.f114892e = new AntiBrush(this.f114896i);
        if (abstractC30214a == null) {
            str = this.f114900m;
        } else {
            str = this.f114900m + abstractC30214a.f114954m;
        }
        this.f114900m = str;
        m122305i();
        m122325h();
    }

    /* renamed from: h */
    public void m122325h() {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(this.f114903p);
        } catch (Throwable th2) {
            ALog.m122466e(this.f114900m, "restoreTraffics", th2, new Object[0]);
        }
    }

    /* renamed from: c */
    private Intent m122302c(Message message) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(message.f114859m);
        intent.putExtra("command", message.command);
        intent.putExtra(Constants.KEY_SERVICE_ID, message.serviceId);
        intent.putExtra(Constants.KEY_USER_ID, message.userinfo);
        Integer num = message.command;
        if (num != null && num.intValue() == 100) {
            intent.putExtra("dataId", message.cunstomDataId);
        }
        NetPerformanceMonitor netPerformanceMonitor = message.f114845G;
        if (netPerformanceMonitor != null) {
            intent.putExtra(Constants.KEY_MONIROT, netPerformanceMonitor);
        }
        return intent;
    }

    /* renamed from: b */
    public void m122319b(Message message) {
        if (this.f114894g.keySet().size() > 0) {
            Iterator<Message.C30195Id> it = this.f114894g.keySet().iterator();
            while (it.hasNext()) {
                Message message2 = this.f114894g.get(it.next());
                if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                    switch (message.command.intValue()) {
                        case 1:
                        case 2:
                            if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                                message2.isCancel = true;
                                break;
                            }
                            break;
                        case 3:
                        case 4:
                            if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                                message2.isCancel = true;
                                break;
                            }
                            break;
                        case 5:
                        case 6:
                            if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                                message2.isCancel = true;
                                break;
                            }
                            break;
                    }
                }
                if (message2 != null && message2.isCancel) {
                    ALog.m122467e(this.f114900m, "cancelControlMessage", "command", message2.command);
                }
            }
        }
    }

    /* renamed from: b */
    public Message m122317b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f114894g.remove(new Message.C30195Id(0, str));
    }

    /* renamed from: b */
    private void m122300b(Message message, int i11) {
        if (message == null) {
            return;
        }
        String strM122513j = UtilityImpl.m122513j(this.f114896i);
        String str = System.currentTimeMillis() + "";
        boolean z11 = i11 == 200;
        int iIntValue = message.command.intValue();
        if (iIntValue == 1) {
            C30239a c30239a = new C30239a();
            c30239a.f115051a = strM122513j;
            c30239a.f115052b = str;
            c30239a.f115053c = z11;
            c30239a.m122451a(i11);
            c30239a.m122450a();
            return;
        }
        if (iIntValue != 3) {
            return;
        }
        C30240b c30240b = new C30240b();
        c30240b.f115057a = strM122513j;
        c30240b.f115058b = str;
        c30240b.f115059c = z11;
        c30240b.f115061e = message.userinfo;
        c30240b.m122455a(i11);
        c30240b.m122454a();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: a */
    private void m122292a(int r43, byte[] r44, java.lang.String r45, int r46) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.data.C30199d.m122292a(int, byte[], java.lang.String, int):void");
    }

    /* renamed from: a */
    private byte[] m122298a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = gZIPInputStream.read(bArr);
                    if (i11 <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
                return byteArray;
            } catch (Exception e11) {
                ALog.m122467e(this.f114900m, "uncompress data error " + e11.toString(), new Object[0]);
                C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.f114889b + " uncompress data error " + e11.toString());
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused2) {
                }
                return null;
            }
        } catch (Throwable th2) {
            try {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    /* renamed from: a */
    private void m122295a(Message message, byte[] bArr, byte[] bArr2, String str) {
        byte[] bArr3;
        JSONArray jSONArray;
        int i11 = -8;
        try {
            bArr3 = bArr;
        } catch (Throwable th2) {
            th = th2;
            bArr3 = bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr3));
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d(this.f114900m, "handleControlMessage parse", "json", jSONObject.toString());
            }
            i11 = message.command.intValue() == 100 ? 200 : jSONObject.getInt("code");
            if (i11 == 200) {
                int iIntValue = message.command.intValue();
                if (iIntValue == 1) {
                    UtilityImpl.m122497c(Constants.SP_FILE_NAME, this.f114896i);
                    try {
                        this.f114899l.m122391j().m122267a(this.f114896i.getPackageName());
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        this.f114893f = C30261p.m122546a(jSONObject2, Constants.KEY_DEVICE_TOKEN, null);
                        if (jSONObject2 != null && (jSONArray = jSONObject2.getJSONArray(Constants.KEY_PACKAGE_NAMES)) != null) {
                            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                String string = jSONArray.getString(i12);
                                if (UtilityImpl.m122490a(this.f114896i, string)) {
                                    this.f114899l.m122391j().m122267a(message.f114859m);
                                } else {
                                    ALog.m122465d(this.f114900m, "unbind app", "pkg", string);
                                    AbstractC30214a abstractC30214a = this.f114899l;
                                    abstractC30214a.m122381b(Message.buildUnbindApp(abstractC30214a.mo122376b((String) null), string), true);
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        ALog.m122468i(this.f114900m, "no token/invalid app", th3);
                    }
                } else if (iIntValue == 2) {
                    this.f114899l.m122391j().m122269b(message.f114859m);
                } else if (iIntValue == 3) {
                    this.f114899l.m122391j().m122268a(message.f114859m, message.userinfo);
                } else if (iIntValue != 4) {
                    if (iIntValue == 100 && (this.f114899l instanceof C30224k) && "4|sal|accs-iot".equals(message.f114855i)) {
                        ((C30224k) this.f114899l).m122417a(jSONObject);
                    }
                } else {
                    this.f114899l.m122391j().m122273e(message.f114859m);
                }
            } else if (message.command.intValue() == 3 && i11 == 300) {
                this.f114899l.m122391j().m122269b(message.f114859m);
            }
        } catch (Throwable th4) {
            th = th4;
            ALog.m122466e(this.f114900m, "handleControlMessage", th, new Object[0]);
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "handleControlMessage", "", this.f114889b + th.toString());
            m122312a(message, i11, null, bArr3, null);
            m122314a(new TrafficsMonitor.C30245a(message.serviceId, GlobalAppRuntimeInfo.isAppBackground(), str, bArr2.length));
        }
        m122312a(message, i11, null, bArr3, null);
        m122314a(new TrafficsMonitor.C30245a(message.serviceId, GlobalAppRuntimeInfo.isAppBackground(), str, bArr2.length));
    }

    /* renamed from: a */
    private Map<Integer, String> m122291a(C30264s c30264s) {
        HashMap map = null;
        if (c30264s == null) {
            return null;
        }
        try {
            int iM122558b = c30264s.m122558b();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d(this.f114900m, "extHeaderLen:" + iM122558b, new Object[0]);
            }
            int i11 = 0;
            while (i11 < iM122558b) {
                int iM122558b2 = c30264s.m122558b();
                int i12 = (64512 & iM122558b2) >> 10;
                int i13 = iM122558b2 & 1023;
                String strM122557a = c30264s.m122557a(i13);
                i11 = i11 + 2 + i13;
                if (map == null) {
                    map = new HashMap();
                }
                map.put(Integer.valueOf(i12), strM122557a);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m122465d(this.f114900m, "", "extHeaderType", Integer.valueOf(i12), "value", strM122557a);
                }
            }
            return map;
        } catch (Exception e11) {
            ALog.m122466e(this.f114900m, "parseExtHeader", e11, new Object[0]);
            return map;
        }
    }

    /* renamed from: a */
    public void m122311a(Message message, int i11) {
        m122312a(message, i11, null, null, null);
    }

    /* renamed from: a */
    public void m122313a(Message message, int i11, Map<Integer, String> map) {
        m122312a(message, i11, null, null, map);
    }

    /* renamed from: a */
    public void m122312a(Message message, int i11, Message.ReqType reqType, byte[] bArr, Map<Integer, String> map) {
        if (message.command != null && message.getType() >= 0 && message.getType() != 2) {
            String str = message.cunstomDataId;
            if (str != null) {
                this.f114888a.remove(str);
            }
            Message.ReqType reqType2 = null;
            if (this.f114892e.checkAntiBrush(message.host, map)) {
                i11 = ErrorCode.SERVIER_ANTI_BRUSH;
                reqType = null;
                bArr = null;
                map = null;
            }
            int iM122340a = this.f114891d.m122340a(map, message.serviceId);
            if (iM122340a != 0) {
                i11 = iM122340a == 2 ? ErrorCode.SERVIER_HIGH_LIMIT : iM122340a == 3 ? ErrorCode.SERVIER_HIGH_LIMIT_BRUSH : ErrorCode.SERVIER_LOW_LIMIT;
                bArr = null;
                map = null;
            } else {
                reqType2 = reqType;
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m122465d(this.f114900m, "onResult", "command", message.command, "erorcode", Integer.valueOf(i11));
            }
            if (message.command.intValue() == 102) {
                return;
            }
            if (!message.isCancel) {
                if (m122301b(i11) && message.command.intValue() != 100 && message.retryTimes <= Message.CONTROL_MAX_RETRY_TIMES) {
                    message.startSendTime = System.currentTimeMillis();
                    int i12 = message.retryTimes + 1;
                    message.retryTimes = i12;
                    ALog.m122465d(this.f114900m, "onResult", "retryTimes", Integer.valueOf(i12));
                    this.f114899l.m122381b(message, true);
                    m122294a(message, i11, true);
                } else {
                    m122294a(message, i11, false);
                    Intent intentM122302c = m122302c(message);
                    intentM122302c.putExtra(Constants.KEY_ERROR_CODE, i11);
                    Message.ReqType reqTypeValueOf = Message.ReqType.valueOf((message.f114852f >> 13) & 3);
                    if (reqType2 == Message.ReqType.RES || reqTypeValueOf == Message.ReqType.REQ) {
                        intentM122302c.putExtra(Constants.KEY_SEND_TYPE, Constants.SEND_TYPE_RES);
                    }
                    if (i11 == 200) {
                        intentM122302c.putExtra("data", bArr);
                    }
                    intentM122302c.putExtra("appKey", this.f114899l.f114943b);
                    intentM122302c.putExtra(Constants.KEY_CONFIG_TAG, this.f114899l.f114954m);
                    m122297a(map, intentM122302c);
                    C30202g.m122326a().m122337b(this.f114896i, intentM122302c);
                    if (!TextUtils.isEmpty(message.serviceId)) {
                        UTMini.getInstance().commitEvent(66001, "MsgToBuss0", "commandId=" + message.command, "serviceId=" + message.serviceId + " errorCode=" + i11 + " dataId=" + message.dataId, 221);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("1commandId=");
                        sb2.append(message.command);
                        sb2.append("serviceId=");
                        sb2.append(message.serviceId);
                        C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb2.toString(), 0.0d);
                    }
                }
            } else {
                ALog.m122467e(this.f114900m, "onResult message is cancel", "command", message.command);
                m122294a(message, i11, true);
            }
            m122300b(message, i11);
            return;
        }
        ALog.m122465d(this.f114900m, "onError, skip ping/ack", new Object[0]);
    }

    /* renamed from: a */
    private void m122294a(Message message, int i11, boolean z11) {
        boolean z12;
        try {
            NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
            if (netPermanceMonitor == null) {
                return;
            }
            netPermanceMonitor.onToBizDate();
            URL url = message.host;
            String string = url == null ? null : url.toString();
            if (i11 == 200) {
                if (message.retryTimes > 0) {
                    C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "succ", 0.0d);
                    C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "succ_" + message.retryTimes, 0.0d);
                } else {
                    C30256k.m122536a("accs", BaseMonitor.ALARM_POINT_REQUEST, string);
                }
                z12 = true;
            } else {
                if (message.retryTimes > 0) {
                    C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "fail＿" + i11, 0.0d);
                    C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "fail", 0.0d);
                } else if (i11 != -13) {
                    C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_REQUEST, string, UtilityImpl.m122479a(i11), this.f114889b + message.serviceId + message.timeout);
                }
                netPermanceMonitor.setFailReason(i11);
                z12 = false;
            }
            netPermanceMonitor.setRet(z12);
            if (z11) {
                if (message.isCancel) {
                    netPermanceMonitor.setRet(false);
                    netPermanceMonitor.setFailReason("msg cancel");
                }
                AppMonitor.getInstance().commitStat(message.getNetPermanceMonitor());
            }
        } catch (Throwable th2) {
            ALog.m122466e(this.f114900m, "monitorPerf", th2, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m122308a() {
        ALog.m122465d(this.f114900m, "onSendPing", new Object[0]);
        synchronized (C30199d.class) {
            this.f114895h = true;
        }
    }

    /* renamed from: a */
    public void m122310a(Message message) {
        String str;
        Message message2 = this.f114898k;
        if (message2 != null && (str = message.cunstomDataId) != null && message.serviceId != null && message2.cunstomDataId.equals(str) && this.f114898k.serviceId.equals(message.serviceId)) {
            UTMini.getInstance().commitEvent(66001, "SEND_REPEAT", message.serviceId, message.cunstomDataId, Long.valueOf(Thread.currentThread().getId()));
        }
        if (message.getType() == -1 || message.getType() == 2 || message.isAck) {
            return;
        }
        this.f114894g.put(message.getMsgId(), message);
    }

    /* renamed from: a */
    public void m122309a(int i11) {
        this.f114895h = false;
        Message.C30195Id[] c30195IdArr = (Message.C30195Id[]) this.f114894g.keySet().toArray(new Message.C30195Id[0]);
        if (c30195IdArr.length > 0) {
            ALog.m122465d(this.f114900m, "onNetworkFail", new Object[0]);
            for (Message.C30195Id c30195Id : c30195IdArr) {
                Message messageRemove = this.f114894g.remove(c30195Id);
                if (messageRemove != null) {
                    m122311a(messageRemove, i11);
                }
            }
        }
    }

    /* renamed from: a */
    public Message m122307a(String str) {
        return this.f114894g.get(new Message.C30195Id(0, str));
    }

    /* renamed from: a */
    private byte[] m122299a(String str, Map<Integer, String> map, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    int i11 = Integer.parseInt(map.get(17));
                    int i12 = Integer.parseInt(map.get(16));
                    if (i12 <= 1) {
                        throw new RuntimeException("burstNums <= 1");
                    }
                    if (i11 >= 0 && i11 < i12) {
                        String str2 = map.get(18);
                        long j11 = 0;
                        try {
                            String str3 = map.get(15);
                            if (!TextUtils.isEmpty(str3)) {
                                j11 = Long.parseLong(str3);
                            }
                        } catch (Throwable th2) {
                            ALog.m122470w(this.f114900m, "putBurstMessage", th2, new Object[0]);
                        }
                        C30196a c30196a = this.f114902o.get(str);
                        if (c30196a == null) {
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                ALog.m122468i(this.f114900m, "putBurstMessage", "dataId", str, "burstLength", Integer.valueOf(i12));
                            }
                            c30196a = new C30196a(str, i12, str2);
                            c30196a.m122288a(j11);
                            this.f114902o.put(str, c30196a);
                        }
                        return c30196a.m122289a(i11, i12, bArr);
                    }
                    throw new RuntimeException(String.format("burstNums:%s burstIndex:%s", Integer.valueOf(i12), Integer.valueOf(i11)));
                }
            } catch (Throwable th3) {
                ALog.m122470w(this.f114900m, "putBurstMessage", th3, new Object[0]);
                return null;
            }
        }
        throw new RuntimeException("burstLength == 0");
    }

    /* renamed from: a */
    private void m122297a(Map<Integer, String> map, Intent intent) {
        if (map == null || intent == null) {
            return;
        }
        intent.putExtra(TaoBaseService.ExtraInfo.EXT_HEADER, (HashMap) map);
    }

    /* renamed from: a */
    private void m122293a(Intent intent, String str, String str2, short s11) {
        if (intent != null) {
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("source", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra("target", str2);
            }
            intent.putExtra(Constants.KEY_FLAGS, s11);
        }
    }

    /* renamed from: a */
    private void m122296a(String str, String str2) {
        C30243e c30243e = new C30243e();
        c30243e.f115086a = UtilityImpl.m122513j(this.f114896i);
        c30243e.f115088c = str;
        c30243e.f115089d = "" + System.currentTimeMillis();
        c30243e.f115091f = "";
        c30243e.f115090e = str2;
        c30243e.f115087b = "";
        c30243e.m122459a();
    }

    /* renamed from: a */
    public void m122314a(TrafficsMonitor.C30245a c30245a) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new RunnableC30200e(this, c30245a));
        } catch (Throwable th2) {
            ALog.m122466e(this.f114900m, "addTrafficsInfo", th2, new Object[0]);
        }
    }
}
