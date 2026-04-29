package com.baidu.location.p102b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p101a.C4143a;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4280i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4161l {

    /* renamed from: d */
    public static String f9218d;

    /* renamed from: e */
    public a f9222e;

    /* renamed from: a */
    public C4250k f9219a = null;

    /* renamed from: b */
    public C4191a f9220b = null;

    /* renamed from: c */
    public HashSet<String> f9221c = null;

    /* renamed from: g */
    private boolean f9224g = true;

    /* renamed from: h */
    private boolean f9225h = true;

    /* renamed from: i */
    private boolean f9226i = false;

    /* renamed from: j */
    private long f9227j = 0;

    /* renamed from: f */
    final Handler f9223f = new b();

    /* renamed from: k */
    private String f9228k = null;

    /* renamed from: l */
    private String f9229l = null;

    /* renamed from: m */
    private boolean f9230m = false;

    /* renamed from: n */
    private long f9231n = 0;

    /* renamed from: o */
    private int f9232o = 0;

    /* renamed from: com.baidu.location.b.l$a */
    public static class a extends AbstractC4278g {

        /* renamed from: a */
        private long f9233a;

        /* renamed from: b */
        private int f9234b;

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) {
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            stringBuffer.append("&prod=");
            stringBuffer.append(C4271b.f9963e);
            stringBuffer.append("&resid=");
            stringBuffer.append(AiChannelData.channel_text_to_image);
            String str = C4271b.f9967i;
            if (str == null) {
                str = "";
            }
            stringBuffer.append("&mapver=");
            stringBuffer.append(str);
            stringBuffer.append(C4280i.m10617f(ServiceC4190f.getServiceContext()));
            stringBuffer.append("&cu=");
            stringBuffer.append(C4271b.m10541a().m10548b());
            stringBuffer.append("&error=");
            stringBuffer.append(this.f9234b);
            if (this.f9233a > 0) {
                stringBuffer.append("&tm=");
                stringBuffer.append(this.f9233a);
            }
            this.f10042dR.put("info", Jni.encodeTp4(stringBuffer.toString()));
            this.f10042dR.put("qt", "monitor");
        }

        public a() {
            this.f10042dR = new HashMap();
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.location.b.l$b */
    public class b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ServiceC4190f.isServing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i9 = message.what;
            if (i9 != 21) {
                if (i9 == 62 || i9 == 63) {
                    AbstractC4161l.this.mo9747a();
                }
            } else {
                AbstractC4161l.this.mo9748a(message);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.b.l$c */
    public class c extends AbstractC4278g {

        /* renamed from: a */
        String f9236a = null;

        /* renamed from: b */
        String f9237b = null;

        /* renamed from: c */
        long f9238c = 0;

        /* renamed from: d */
        long f9239d = 0;

        /* renamed from: e */
        long f9240e = 0;

        /* renamed from: a */
        public void m9750a(String str, long j9) {
            this.f9237b = str;
            this.f9239d = System.currentTimeMillis();
            this.f9238c = j9;
            ExecutorService executorServiceM9889b = C4172w.m9888a().m9889b();
            if (C4280i.m10604b()) {
                m10579a(executorServiceM9889b, false, null);
            } else if (executorServiceM9889b != null) {
                m10578a(executorServiceM9889b, C4275d.f10006c);
            } else {
                m10582e(C4275d.f10006c);
            }
        }

        public c() {
            this.f10042dR = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            r12 = r11.f10040dP;
         */
        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo9372a(boolean z9) {
            String strM9753b;
            BDLocation bDLocation;
            Message messageObtainMessage;
            if (!z9 || strM9753b == null) {
                Message messageObtainMessage2 = AbstractC4161l.this.f9223f.obtainMessage(63);
                messageObtainMessage2.obj = "HttpStatus error";
                messageObtainMessage2.sendToTarget();
            } else {
                try {
                    AbstractC4161l.f9218d = strM9753b;
                    if (strM9753b.contains("enc3")) {
                        strM9753b = C4280i.m10615e(strM9753b);
                    } else if (strM9753b.contains("enc") && C4162m.m9751a().m9754b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM9753b);
                            if (jSONObject.has("enc")) {
                                strM9753b = C4162m.m9751a().m9753b(jSONObject.getString("enc"));
                            }
                        } catch (Exception unused) {
                        }
                    }
                    int iOptInt = 1;
                    if (strM9753b.contains("net_loc_save")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strM9753b);
                            JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                            if (jSONObject3 != null && jSONObject3.has("net_loc_save")) {
                                iOptInt = jSONObject3.optInt("net_loc_save", 1);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strM9753b);
                        bDLocation.getLocType();
                        if (C4280i.m10626l() && bDLocation.getLocType() == 161) {
                            bDLocation.setLocType(160);
                            bDLocation.setRadius(2000.0f);
                        }
                        if (bDLocation.getLocType() == 161) {
                            C4160k.m9730a().m9738a(strM9753b);
                        }
                        if (C4169t.m9869a().m9874d()) {
                            bDLocation.setDirection(C4169t.m9869a().m9875e());
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(0);
                    }
                    this.f9236a = null;
                    if (bDLocation.getLocType() == 0 && bDLocation.getLatitude() == Double.MIN_VALUE && bDLocation.getLongitude() == Double.MIN_VALUE) {
                        messageObtainMessage = AbstractC4161l.this.f9223f.obtainMessage(63);
                        messageObtainMessage.obj = "HttpStatus error";
                    } else {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f9239d) / 1000;
                        if (jCurrentTimeMillis < 0) {
                            jCurrentTimeMillis = 0;
                        }
                        if (this.f9238c < 0) {
                            this.f9238c = 0L;
                        }
                        bDLocation.setDelayTime(this.f9238c + jCurrentTimeMillis);
                        messageObtainMessage = AbstractC4161l.this.f9223f.obtainMessage(21);
                        messageObtainMessage.obj = bDLocation;
                        messageObtainMessage.arg1 = iOptInt;
                    }
                    messageObtainMessage.sendToTarget();
                } catch (Exception unused3) {
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            if ((C4280i.f10160g || C4280i.f10162i) && AbstractC4161l.this.f9228k != null && AbstractC4161l.this.f9229l != null) {
                this.f9237b += String.format(Locale.CHINA, "&ki=%s&sn=%s", AbstractC4161l.this.f9228k, AbstractC4161l.this.f9229l);
            }
            if (C4162m.m9751a().m9754b()) {
                this.f9237b += "&enc=2";
            }
            String strM10467t = C4242f.m10413a().m10467t();
            if (strM10467t != null) {
                this.f10048dX = Jni.encodeTp4(strM10467t);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f9237b);
            this.f9237b = null;
            if (this.f9236a == null) {
                this.f9236a = C4174y.m9910b();
            }
            this.f10042dR.put("bloc", strEncodeTp4);
            String str = this.f9236a;
            if (str != null) {
                this.f10042dR.put(MapBundleKey.OfflineMapKey.OFFLINE_UPDATE, str);
            }
            this.f10042dR.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
            this.f10049dY = 0L;
        }
    }

    /* renamed from: a */
    public abstract void mo9747a();

    /* renamed from: a */
    public abstract void mo9748a(Message message);

    /* renamed from: b */
    public String m9749b() throws IOException {
        String strM9597d = C4147b.m9579a().m9597d();
        String str = C4242f.m10413a().m10460m() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(C4242f.m10413a().m10454g()));
        if (System.currentTimeMillis() - this.f9231n > 60000) {
            this.f9231n = System.currentTimeMillis();
            String strM10609c = C4280i.m10609c();
            if (!TextUtils.isEmpty(strM10609c)) {
                str = str + "&qcip6c=" + strM10609c;
            }
        }
        if (this.f9224g) {
            this.f9224g = false;
        } else if (!this.f9226i) {
            String strM9915e = C4174y.m9915e();
            if (strM9915e != null) {
                str = str + strM9915e;
            }
            this.f9226i = true;
        }
        return str + strM9597d;
    }

    /* renamed from: a */
    public String m9746a(String str) {
        C4250k c4250k;
        String strM10464q;
        if (this.f9228k == null) {
            this.f9228k = C4143a.m9555b(ServiceC4190f.getServiceContext());
        }
        if (this.f9229l == null) {
            this.f9229l = C4143a.m9556c(ServiceC4190f.getServiceContext());
        }
        C4191a c4191a = this.f9220b;
        if (c4191a == null || !c4191a.m10201a()) {
            this.f9220b = C4242f.m10413a().m10453f();
        }
        C4250k c4250k2 = this.f9219a;
        if (c4250k2 == null || !c4250k2.m10505b()) {
            this.f9219a = C4242f.m10413a().m10468u();
        }
        Location locationM10400h = C4238d.m10331a().m10403k() ? C4238d.m10331a().m10400h() : null;
        C4191a c4191a2 = this.f9220b;
        if ((c4191a2 == null || c4191a2.m10205d() || this.f9220b.m10204c()) && (((c4250k = this.f9219a) == null || c4250k.m10502a() == 0) && locationM10400h == null)) {
            return null;
        }
        String strM9749b = m9749b();
        if (C4160k.m9730a().m9741d() == -2) {
            strM9749b = strM9749b + "&imo=1";
        }
        int iM10607c = C4280i.m10607c(ServiceC4190f.getServiceContext());
        if (iM10607c >= 0) {
            strM9749b = strM9749b + "&lmd=" + iM10607c;
            if (Build.VERSION.SDK_INT >= 28 && !this.f9230m) {
                this.f9230m = true;
                try {
                    if (ServiceC4190f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strM9749b = strM9749b + "&rtt=1";
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        C4250k c4250k3 = this.f9219a;
        if ((c4250k3 == null || c4250k3.m10502a() == 0) && (strM10464q = C4242f.m10413a().m10464q()) != null) {
            strM9749b = strM10464q + strM9749b;
        }
        if (C4242f.m10413a().m10461n()) {
            strM9749b = strM9749b + "&wf_freq=1";
        }
        String str2 = strM9749b;
        if (!this.f9225h) {
            return C4280i.m10589a(this.f9220b, this.f9219a, locationM10400h, str2, 0);
        }
        this.f9225h = false;
        return C4280i.m10590a(this.f9220b, this.f9219a, locationM10400h, str2, 0, true);
    }
}
