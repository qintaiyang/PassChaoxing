package com.coralline.sea01;

import com.bangcle.everisk.core.CallBack;
import com.bangcle.everisk.core.OfflineCallBack;
import com.bangcle.everisk.core.OfflineType;
import com.bangcle.everisk.core.Type;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25300c0 {

    /* renamed from: h */
    public static C25300c0 f96317h = new C25300c0();

    /* renamed from: a */
    public JSONObject f96318a;

    /* renamed from: b */
    public JSONObject f96319b;

    /* renamed from: c */
    public double f96320c;

    /* renamed from: d */
    public boolean f96321d;

    /* renamed from: e */
    public boolean f96322e;

    /* renamed from: f */
    public OfflineCallBack f96323f = new a();

    /* renamed from: g */
    public CallBack f96324g = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.c0$a */
    public class a implements OfflineCallBack {
        @Override // com.bangcle.everisk.core.OfflineCallBack
        public void onResult(OfflineType offlineType, Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            Objects.toString(offlineType);
            jSONObject.toString();
            int iOrdinal = offlineType.ordinal();
            if (iOrdinal == 0) {
                C25300c0.this.m103483a("udid", jSONObject.optString("udid", ""));
                C25300c0.this.m103483a("token", jSONObject.optString("token", ""));
                C25300c0.this.m103483a("agent_id", jSONObject.optString("agent_id", ""));
                if (C25300c0.this.m103482a().optInt("is_root", 0) == 0) {
                    C25300c0.this.m103484a("is_root", 0, 1.0d);
                }
                if (C25300c0.this.m103482a().optInt("is_emulator", 0) == 0) {
                    C25300c0.this.m103484a("is_emulator", 0, 1.0d);
                    return;
                }
                return;
            }
            if (iOrdinal == 1) {
                C25300c0.this.m103484a("udid", jSONObject.optString("UDID", ""), 1.0d);
                return;
            }
            if (iOrdinal == 2) {
                double dOptDouble = jSONObject.optDouble("credibility", 1.0d);
                C25300c0.this.m103484a("is_emulator", 1, dOptDouble);
                C25300c0.this.m103484a("emulator_name", jSONObject.optString("name", ""), dOptDouble);
            } else {
                if (iOrdinal != 8) {
                    return;
                }
                C25300c0.this.m103484a("is_root", 1, jSONObject.optDouble("credibility", 1.0d));
            }
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.c0$b */
    public class b implements CallBack {
        @Override // com.bangcle.everisk.core.CallBack
        public void onResult(Type type, Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            C25291a.m103473a("callback info = ").append(jSONObject.toString());
            int iOrdinal = type.ordinal();
            if (iOrdinal == 0) {
                C25300c0.this.m103484a("udid", jSONObject.optString("UDID", ""), 1.0d);
                return;
            }
            if (iOrdinal == 3) {
                C25300c0.this.m103483a("udid", jSONObject.optString("udid", ""));
                C25300c0.this.m103483a("token", jSONObject.optString("token", ""));
                C25300c0.this.m103483a("agent_id", jSONObject.optString("agent_id", ""));
                if (C25300c0.this.m103482a().optInt("is_root", 0) == 0) {
                    C25300c0.this.m103484a("is_root", 0, 1.0d);
                }
                if (C25300c0.this.m103482a().optInt("is_emulator", 0) == 0) {
                    C25300c0.this.m103484a("is_emulator", 0, 1.0d);
                    return;
                }
                return;
            }
            if (iOrdinal == 5) {
                double dOptDouble = jSONObject.optDouble("credibility", 1.0d);
                C25300c0.this.m103484a("is_emulator", 1, dOptDouble);
                C25300c0.this.m103484a("emulator_name", jSONObject.optString("name", ""), dOptDouble);
            } else {
                if (iOrdinal != 7) {
                    return;
                }
                C25300c0.this.m103484a("is_root", 1, jSONObject.optDouble("credibility", 1.0d));
            }
        }

        public b() {
        }
    }

    /* renamed from: a */
    public JSONObject m103482a() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f96318a;
        }
        return jSONObject;
    }

    /* renamed from: b */
    public JSONObject m103487b() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f96319b;
        }
        return jSONObject;
    }

    /* renamed from: c */
    public boolean m103488c() {
        synchronized (this) {
            this.f96322e = true;
        }
        return true;
    }

    /* renamed from: a */
    public void m103483a(String str, Object obj) {
        synchronized (this) {
            try {
                this.f96319b.put(str, obj);
                Objects.toString(obj);
            } catch (JSONException unused) {
            }
        }
    }

    public C25300c0() {
        try {
            this.f96318a = new JSONObject("{\"udid\":\"0\",\"is_root\":0,\"is_emulator\":0}");
            this.f96319b = new JSONObject("{\"udid\":\"\",\"agent_id\":\"\",\"token\":\"\"}");
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    public void m103484a(String str, Object obj, double d11) {
        synchronized (this) {
            try {
                try {
                    if (d11 < this.f96320c) {
                        obj = 0;
                    }
                    this.f96318a.put(str, obj);
                    Objects.toString(obj);
                } catch (JSONException unused) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m103485a(boolean z11) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (!this.f96321d) {
            if (!this.f96322e) {
                return;
            }
            if (z11) {
                obj3 = this.f96323f;
                obj4 = OfflineType.RUN;
            } else {
                obj3 = this.f96324g;
                obj4 = Type.START;
            }
            C25372z.m103707b(obj3, obj4, 0.1d);
        }
        if (z11) {
            C25372z.m103707b(this.f96323f, OfflineType.RUN, this.f96320c);
            C25372z.m103707b(this.f96323f, OfflineType.UDID, this.f96320c);
            C25372z.m103707b(this.f96323f, OfflineType.ROOT, this.f96320c);
            obj = this.f96323f;
            obj2 = OfflineType.EMULATOR;
        } else {
            C25372z.m103707b(this.f96324g, Type.START, this.f96320c);
            C25372z.m103707b(this.f96324g, Type.UDID, this.f96320c);
            C25372z.m103707b(this.f96324g, Type.ROOT, this.f96320c);
            obj = this.f96324g;
            obj2 = Type.EMULATOR;
        }
        C25372z.m103707b(obj, obj2, this.f96320c);
    }

    /* renamed from: a */
    public boolean m103486a(double d11) {
        if (d11 < 0.0d || d11 > 1.0d) {
            return false;
        }
        synchronized (this) {
            this.f96320c = d11;
            this.f96321d = true;
        }
        return true;
    }
}
