package com.coralline.sea01;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.bangcle.everisk.core.ActivityC5393c;
import com.bangcle.everisk.core.OfflineType;
import com.bangcle.everisk.core.OnRiskDeviceListener;
import com.bangcle.everisk.core.Type;
import com.coralline.sea01.C25322i0;
import com.taobao.accs.common.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25342p {

    /* renamed from: h */
    public static volatile C25342p f96450h;

    /* renamed from: a */
    public Map<Integer, Object> f96451a = new ConcurrentHashMap();

    /* renamed from: b */
    public boolean f96452b;

    /* renamed from: c */
    public boolean f96453c;

    /* renamed from: d */
    public Looper f96454d;

    /* renamed from: e */
    public Handler f96455e;

    /* renamed from: f */
    public Handler f96456f;

    /* renamed from: g */
    public Class<?> f96457g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.p$a */
    public static class a {

        /* renamed from: a */
        public static Integer f96458a = 23;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.p$b */
    public class b implements Handler.Callback {

        /* renamed from: a */
        public List<Pair<Integer, Object>> f96459a = new LinkedList();

        public b() {
        }

        /* renamed from: a */
        public final void m103593a(Object obj) {
            try {
                if (obj instanceof JSONObject) {
                    C25372z.m103706b((JSONObject) obj);
                } else {
                    obj.getClass();
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            Handler handler;
            int i11 = message.what;
            if (i11 == 210) {
                C25369y.m103699a().f96559b = ((Integer) message.obj).intValue();
            } else if (i11 == 211) {
                C25369y c25369yM103699a = C25369y.m103699a();
                JSONObject jSONObject = (JSONObject) message.obj;
                OnRiskDeviceListener onRiskDeviceListener = c25369yM103699a.f96558a;
                if (onRiskDeviceListener != null) {
                    onRiskDeviceListener.onResult(jSONObject);
                }
            } else if (i11 != 1000) {
                try {
                    switch (i11) {
                        case 200:
                            Object obj = message.obj;
                            if (obj instanceof Handler) {
                                C25342p c25342p = C25342p.this;
                                c25342p.f96456f = (Handler) obj;
                                c25342p.f96453c = true;
                                for (int i12 = 0; i12 < this.f96459a.size(); i12++) {
                                    Pair<Integer, Object> pair = this.f96459a.get(i12);
                                    C25342p.this.f96456f.sendMessage(C25342p.this.f96456f.obtainMessage(((Integer) pair.first).intValue(), pair.second));
                                }
                                this.f96459a = null;
                                break;
                            } else {
                                obj.getClass();
                                break;
                            }
                        case 201:
                            m103593a(message.obj);
                            break;
                        case 202:
                            Object obj2 = message.obj;
                            obj2.toString();
                            if (obj2 instanceof HashMap) {
                                Context context = C25348r.f96470g.f96472a;
                                HashMap map = (HashMap) obj2;
                                String str = C25319h0.m103519b().f96365a;
                                if (TextUtils.isEmpty(str)) {
                                    str = (String) map.get("title");
                                }
                                String str2 = (String) map.get("message");
                                String str3 = (String) map.get("action");
                                String str4 = (String) map.get("type");
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("title", str);
                                jSONObject2.put("body", str2);
                                jSONObject2.put("action", str3);
                                jSONObject2.put("type", str4);
                                jSONObject2.put("protol_type", Constants.KEY_STRATEGY);
                                jSONObject2.put("userScenario", map.get("userScenario"));
                                jSONObject2.put("isOnDemand", map.get("isOnDemand"));
                                if ("quit".equals(str3)) {
                                    new Handler().postDelayed(new RunnableC25345q(this, context), 3000L);
                                    break;
                                } else {
                                    C25372z c25372z = C25372z.f96562g;
                                    if (c25372z == null || (!c25372z.f96565c.containsKey(Type.STRATEGY) && !C25372z.f96562g.f96565c.containsKey(OfflineType.STRATEGY))) {
                                        C25354t.m103639a(context, jSONObject2);
                                        break;
                                    } else {
                                        m103593a(jSONObject2);
                                        break;
                                    }
                                }
                            } else {
                                break;
                            }
                        case 203:
                            C25366x.m103665a().m103668a(message.obj);
                            break;
                        case 204:
                            C25357u.f96512j.m103651a(message.obj);
                            break;
                        case 205:
                            C25363w.m103662a().m103664b(message.obj);
                            break;
                        case 206:
                            C25363w.m103662a().m103663a(message.obj);
                            break;
                        case 207:
                            C25369y.m103699a().m103701a(message.obj);
                            break;
                        default:
                            C25291a.m103473a("unexpected message : ").append(message.what);
                            break;
                    }
                } catch (Exception unused) {
                }
            } else {
                Object obj3 = message.obj;
                if (obj3 instanceof Pair) {
                    Pair<Integer, Object> pair2 = (Pair) obj3;
                    List<Pair<Integer, Object>> list = this.f96459a;
                    if (list == null && (handler = C25342p.this.f96456f) != null) {
                        C25342p.this.f96456f.sendMessage(handler.obtainMessage(((Integer) pair2.first).intValue(), pair2.second));
                    } else if (list != null && C25342p.this.f96456f == null) {
                        list.add(pair2);
                    }
                } else {
                    C25291a.m103473a("object to send is not pair, but ").append(obj3.getClass().getName());
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    public static C25342p m103589a() {
        if (f96450h == null) {
            synchronized (C25342p.class) {
                try {
                    if (f96450h == null) {
                        f96450h = new C25342p();
                    }
                } finally {
                }
            }
        }
        return f96450h;
    }

    /* renamed from: a */
    public void m103592a(Object obj, int i11) {
        this.f96455e.sendMessage(this.f96455e.obtainMessage(1000, new Pair(Integer.valueOf(i11), obj)));
    }

    public C25342p() {
        HandlerThread handlerThread = new HandlerThread("Risk-Thread-Negotiator");
        handlerThread.start();
        this.f96454d = handlerThread.getLooper();
        this.f96455e = new Handler(this.f96454d, new b());
        this.f96456f = null;
    }

    /* renamed from: a */
    public void m103591a(ClassLoader classLoader, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sbM103473a = C25291a.m103473a("com.coralline.sea");
        sbM103473a.append(C25348r.m103603d());
        sbM103473a.append(".checkers.RiskRealTimeAPI");
        this.f96457g = classLoader.loadClass(sbM103473a.toString());
        ActivityC5393c.m17184b();
        if (!this.f96452b) {
            Context context = C25348r.f96470g.f96472a;
            this.f96451a.put(1, context);
            this.f96451a.put(2, C25354t.m103643b());
            this.f96451a.put(4, this.f96454d);
            this.f96451a.put(5, this.f96455e);
            this.f96451a.put(6, C25357u.f96512j.m103653b());
            this.f96451a.put(7, C25357u.f96512j.m103654c());
            this.f96451a.put(19, C25348r.m103603d());
            this.f96451a.put(10, Boolean.valueOf(C25348r.f96470g.f96474c.f96354c));
            this.f96451a.put(11, 1669);
            this.f96451a.put(12, Integer.valueOf(C25348r.f96470g.f96475d));
            this.f96451a.put(13, Integer.valueOf(C25348r.f96470g.f96476e));
            this.f96451a.put(14, C25348r.f96470g.m103604a());
            this.f96451a.put(15, C25348r.f96470g.m103607b());
            this.f96451a.put(16, C25348r.f96470g.f96473b);
            this.f96451a.put(17, C25348r.f96470g.f96474c.f96352a);
            this.f96451a.put(18, Boolean.TRUE);
            this.f96451a.put(20, "public");
            this.f96451a.put(a.f96458a, "5.1.2.SP4.SJCX.2511070");
            this.f96451a.put(24, Boolean.valueOf(C25322i0.m103538a().f96394a));
            this.f96451a.put(36, Boolean.valueOf(C25322i0.b.f96399a.f96396c));
            this.f96451a.put(32, Boolean.valueOf(C25322i0.b.f96399a.f96395b));
            this.f96451a.put(34, Boolean.valueOf(C25322i0.b.f96399a.f96397d));
            this.f96451a.put(25, C25322i0.b.f96399a.f96398e);
            this.f96451a.put(26, C25351s.f96482h);
            this.f96451a.put(27, C25351s.f96483i);
            this.f96451a.put(28, C25351s.f96484j);
            this.f96451a.put(29, C25351s.f96485k);
            this.f96451a.put(30, C25351s.f96486l);
            this.f96451a.put(33, C25351s.m103609a(context).f96497b);
            if (C25308e0.m103504b() != null) {
                this.f96451a.put(31, C25308e0.m103504b());
            }
            if (C25308e0.m103502a() != null) {
                this.f96451a.put(35, C25308e0.m103502a());
            }
            if (C25348r.f96470g.m103608c() != null) {
                this.f96451a.put(21, C25348r.f96470g.m103608c());
            }
            if (C25348r.f96470g.f96474c.f96354c && C25372z.m103705a() != null) {
                this.f96451a.put(22, C25372z.m103705a());
            }
            this.f96452b = true;
        }
        this.f96451a.put(3, str);
        classLoader.loadClass("com.coralline.sea" + C25348r.m103603d() + ".a.a").getMethod("a", Map.class).invoke(null, this.f96451a);
    }
}
