package com.baidu.location.p135b;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p134a.C4669a;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4806i;
import com.google.android.material.timepicker.TimeModel;
import com.googlecode.mp4parser.boxes.dece.BaseLocationBox;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import p921rh.C39569b;

/* renamed from: com.baidu.location.b.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4687l {

    /* renamed from: d */
    public static String f10945d;

    /* renamed from: e */
    public a f10949e;

    /* renamed from: a */
    public C4776k f10946a = null;

    /* renamed from: b */
    public C4717a f10947b = null;

    /* renamed from: c */
    public HashSet<String> f10948c = null;

    /* renamed from: g */
    private boolean f10951g = true;

    /* renamed from: h */
    private boolean f10952h = true;

    /* renamed from: i */
    private boolean f10953i = false;

    /* renamed from: j */
    private long f10954j = 0;

    /* renamed from: f */
    final Handler f10950f = new b();

    /* renamed from: k */
    private String f10955k = null;

    /* renamed from: l */
    private String f10956l = null;

    /* renamed from: m */
    private boolean f10957m = false;

    /* renamed from: n */
    private long f10958n = 0;

    /* renamed from: o */
    private int f10959o = 0;

    /* renamed from: com.baidu.location.b.l$a */
    public static class a extends AbstractC4804g {

        /* renamed from: a */
        private long f10960a;

        /* renamed from: b */
        private int f10961b;

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            StringBuffer stringBuffer = new StringBuffer(256);
            stringBuffer.append("os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            stringBuffer.append("&prod=");
            stringBuffer.append(C4797b.f11690e);
            stringBuffer.append("&resid=");
            stringBuffer.append("12");
            String str = C4797b.f11694i;
            if (str == null) {
                str = "";
            }
            stringBuffer.append("&mapver=");
            stringBuffer.append(str);
            stringBuffer.append(C4806i.m13898f(ServiceC4716f.getServiceContext()));
            stringBuffer.append("&cu=");
            stringBuffer.append(C4797b.m13822a().m13829b());
            stringBuffer.append("&error=");
            stringBuffer.append(this.f10961b);
            if (this.f10960a > 0) {
                stringBuffer.append("&tm=");
                stringBuffer.append(this.f10960a);
            }
            this.f11769dR.put(C39569b.a.f143600m, Jni.encodeTp4(stringBuffer.toString()));
            this.f11769dR.put("qt", Constants.KEY_MONIROT);
        }

        public a() {
            this.f11769dR = new HashMap();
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
            if (!ServiceC4716f.isServing) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 21) {
                if (i11 == 62 || i11 == 63) {
                    AbstractC4687l.this.mo13028a();
                }
            } else {
                AbstractC4687l.this.mo13029a(message);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: com.baidu.location.b.l$c */
    public class c extends AbstractC4804g {

        /* renamed from: a */
        String f10963a = null;

        /* renamed from: b */
        String f10964b = null;

        /* renamed from: c */
        long f10965c = 0;

        /* renamed from: d */
        long f10966d = 0;

        /* renamed from: e */
        long f10967e = 0;

        /* renamed from: a */
        public void m13031a(String str, long j11) {
            this.f10964b = str;
            this.f10966d = System.currentTimeMillis();
            this.f10965c = j11;
            ExecutorService executorServiceM13170b = C4698w.m13169a().m13170b();
            if (C4806i.m13885b()) {
                m13860a(executorServiceM13170b, false, null);
            } else if (executorServiceM13170b != null) {
                m13859a(executorServiceM13170b, C4801d.f11733c);
            } else {
                m13863e(C4801d.f11733c);
            }
        }

        public c() {
            this.f11769dR = new HashMap();
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            r12 = r11.f11767dP;
         */
        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo12653a(boolean z11) {
            String strM13034b;
            BDLocation bDLocation;
            Message messageObtainMessage;
            if (!z11 || strM13034b == null) {
                Message messageObtainMessage2 = AbstractC4687l.this.f10950f.obtainMessage(63);
                messageObtainMessage2.obj = "HttpStatus error";
                messageObtainMessage2.sendToTarget();
            } else {
                try {
                    AbstractC4687l.f10945d = strM13034b;
                    if (strM13034b.contains("enc3")) {
                        strM13034b = C4806i.m13896e(strM13034b);
                    } else if (strM13034b.contains("enc") && C4688m.m13032a().m13035b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM13034b);
                            if (jSONObject.has("enc")) {
                                strM13034b = C4688m.m13032a().m13034b(jSONObject.getString("enc"));
                            }
                        } catch (Exception unused) {
                        }
                    }
                    int iOptInt = 1;
                    if (strM13034b.contains("net_loc_save")) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(strM13034b);
                            JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                            if (jSONObject3 != null && jSONObject3.has("net_loc_save")) {
                                iOptInt = jSONObject3.optInt("net_loc_save", 1);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        bDLocation = new BDLocation(strM13034b);
                        bDLocation.getLocType();
                        if (C4806i.m13907l() && bDLocation.getLocType() == 161) {
                            bDLocation.setLocType(160);
                            bDLocation.setRadius(2000.0f);
                        }
                        if (bDLocation.getLocType() == 161) {
                            C4686k.m13011a().m13019a(strM13034b);
                        }
                        if (C4695t.m13150a().m13155d()) {
                            bDLocation.setDirection(C4695t.m13150a().m13156e());
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        bDLocation = new BDLocation();
                        bDLocation.setLocType(0);
                    }
                    this.f10963a = null;
                    if (bDLocation.getLocType() == 0 && bDLocation.getLatitude() == Double.MIN_VALUE && bDLocation.getLongitude() == Double.MIN_VALUE) {
                        messageObtainMessage = AbstractC4687l.this.f10950f.obtainMessage(63);
                        messageObtainMessage.obj = "HttpStatus error";
                    } else {
                        long jCurrentTimeMillis = (System.currentTimeMillis() - this.f10966d) / 1000;
                        if (jCurrentTimeMillis < 0) {
                            jCurrentTimeMillis = 0;
                        }
                        if (this.f10965c < 0) {
                            this.f10965c = 0L;
                        }
                        bDLocation.setDelayTime(this.f10965c + jCurrentTimeMillis);
                        messageObtainMessage = AbstractC4687l.this.f10950f.obtainMessage(21);
                        messageObtainMessage.obj = bDLocation;
                        messageObtainMessage.arg1 = iOptInt;
                    }
                    messageObtainMessage.sendToTarget();
                } catch (Exception unused3) {
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            if ((C4806i.f11887g || C4806i.f11889i) && AbstractC4687l.this.f10955k != null && AbstractC4687l.this.f10956l != null) {
                this.f10964b += String.format(Locale.CHINA, "&ki=%s&sn=%s", AbstractC4687l.this.f10955k, AbstractC4687l.this.f10956l);
            }
            if (C4688m.m13032a().m13035b()) {
                this.f10964b += "&enc=2";
            }
            String strM13748t = C4768f.m13694a().m13748t();
            if (strM13748t != null) {
                this.f11775dX = Jni.encodeTp4(strM13748t);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f10964b);
            this.f10964b = null;
            if (this.f10963a == null) {
                this.f10963a = C4700y.m13191b();
            }
            this.f11769dR.put(BaseLocationBox.TYPE, strEncodeTp4);
            String str = this.f10963a;
            if (str != null) {
                this.f11769dR.put("up", str);
            }
            this.f11769dR.put("trtm", String.format(Locale.CHINA, TimeModel.NUMBER_FORMAT, Long.valueOf(System.currentTimeMillis())));
            this.f11776dY = 0L;
        }
    }

    /* renamed from: a */
    public abstract void mo13028a();

    /* renamed from: a */
    public abstract void mo13029a(Message message);

    /* renamed from: b */
    public String m13030b() throws IOException {
        String strM12878d = C4673b.m12860a().m12878d();
        String str = C4768f.m13694a().m13741m() ? "&cn=32" : String.format(Locale.CHINA, "&cn=%d", Integer.valueOf(C4768f.m13694a().m13735g()));
        if (System.currentTimeMillis() - this.f10958n > 60000) {
            this.f10958n = System.currentTimeMillis();
            String strM13890c = C4806i.m13890c();
            if (!TextUtils.isEmpty(strM13890c)) {
                str = str + "&qcip6c=" + strM13890c;
            }
        }
        if (this.f10951g) {
            this.f10951g = false;
        } else if (!this.f10953i) {
            String strM13196e = C4700y.m13196e();
            if (strM13196e != null) {
                str = str + strM13196e;
            }
            this.f10953i = true;
        }
        return str + strM12878d;
    }

    /* renamed from: a */
    public String m13027a(String str) {
        C4776k c4776k;
        String strM13745q;
        if (this.f10955k == null) {
            this.f10955k = C4669a.m12836b(ServiceC4716f.getServiceContext());
        }
        if (this.f10956l == null) {
            this.f10956l = C4669a.m12837c(ServiceC4716f.getServiceContext());
        }
        C4717a c4717a = this.f10947b;
        if (c4717a == null || !c4717a.m13482a()) {
            this.f10947b = C4768f.m13694a().m13734f();
        }
        C4776k c4776k2 = this.f10946a;
        if (c4776k2 == null || !c4776k2.m13786b()) {
            this.f10946a = C4768f.m13694a().m13749u();
        }
        Location locationM13681h = C4764d.m13612a().m13684k() ? C4764d.m13612a().m13681h() : null;
        C4717a c4717a2 = this.f10947b;
        if ((c4717a2 == null || c4717a2.m13486d() || this.f10947b.m13485c()) && (((c4776k = this.f10946a) == null || c4776k.m13783a() == 0) && locationM13681h == null)) {
            return null;
        }
        String strM13030b = m13030b();
        if (C4686k.m13011a().m13022d() == -2) {
            strM13030b = strM13030b + "&imo=1";
        }
        int iM13888c = C4806i.m13888c(ServiceC4716f.getServiceContext());
        if (iM13888c >= 0) {
            strM13030b = strM13030b + "&lmd=" + iM13888c;
            if (Build.VERSION.SDK_INT >= 28 && !this.f10957m) {
                this.f10957m = true;
                try {
                    if (ServiceC4716f.getServiceContext().getPackageManager().hasSystemFeature("android.hardware.wifi.rtt")) {
                        strM13030b = strM13030b + "&rtt=1";
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        C4776k c4776k3 = this.f10946a;
        if ((c4776k3 == null || c4776k3.m13783a() == 0) && (strM13745q = C4768f.m13694a().m13745q()) != null) {
            strM13030b = strM13745q + strM13030b;
        }
        if (C4768f.m13694a().m13742n()) {
            strM13030b = strM13030b + "&wf_freq=1";
        }
        String str2 = strM13030b;
        if (!this.f10952h) {
            return C4806i.m13870a(this.f10947b, this.f10946a, locationM13681h, str2, 0);
        }
        this.f10952h = false;
        return C4806i.m13871a(this.f10947b, this.f10946a, locationM13681h, str2, 0, true);
    }
}
