package com.baidu.mshield.p136x0.p145j;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p137c.C4549a;
import com.baidu.mshield.p136x0.p137c.C4551c;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b;
import com.baidu.mshield.p136x0.p138d.p139h.C4562d;
import com.baidu.mshield.p136x0.p142g.C4566a;
import com.baidu.mshield.p136x0.p144i.C4569a;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.mshield.p136x0.p147l.C4576c;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.C4605l;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.util.HashMap;
import org.json.JSONObject;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.j.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4572a {

    /* renamed from: a */
    public static C4572a f12711a;

    /* renamed from: b */
    public final Context f12712b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.j.a$a */
    public class a extends AbstractC4560b {

        /* renamed from: b */
        public final /* synthetic */ b f12713b;

        public a(b bVar) {
            this.f12713b = bVar;
        }

        @Override // com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b
        /* renamed from: a */
        public void mo12281a() {
            C4572a.this.m12409a(this.f12713b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.j.a$b */
    public interface b {
        /* renamed from: a */
        void mo12418a(int i9);
    }

    /* renamed from: b */
    public final void m12417b(JSONObject jSONObject) {
        try {
            C4510a.m12010b("handleRmfPolicy:" + jSONObject);
            if (jSONObject == null) {
                C4605l.f12802e = "";
                return;
            }
            boolean zM12681a = C4599f.m12681a(this.f12712b, false);
            C4580b c4580b = new C4580b(this.f12712b);
            if (zM12681a) {
                c4580b.m12566v(jSONObject.toString());
                C4605l.f12802e = "";
            } else {
                C4605l.f12802e = jSONObject.toString();
                c4580b.m12553p();
            }
            C4510a.m12010b("handleRmfPolicy ungz:" + new String(AbstractC4504c.m11987b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8"));
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public static synchronized C4572a m12408a(Context context) {
        try {
            if (f12711a == null) {
                f12711a = new C4572a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12711a;
    }

    public C4572a(Context context) {
        this.f12712b = context;
    }

    /* renamed from: a */
    public final int m12409a(b bVar) {
        boolean zM12415a;
        try {
            C4574a c4574a = new C4574a(this.f12712b);
            long jM12455j = c4574a.m12455j();
            long jM12458m = c4574a.m12458m() * 60000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jM12458m <= 0) {
                if (bVar != null) {
                    bVar.mo12418a(1);
                }
                return 1;
            }
            if (jCurrentTimeMillis - jM12455j >= jM12458m) {
                zM12415a = C4555d.m12340n(this.f12712b) ? m12415a() : false;
                c4574a.m12436c(jCurrentTimeMillis);
            } else {
                zM12415a = false;
            }
            if (zM12415a) {
                if (bVar != null) {
                    bVar.mo12418a(0);
                }
                return 0;
            }
            if (bVar != null) {
                bVar.mo12418a(1);
            }
            return 1;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            if (bVar != null) {
                bVar.mo12418a(2);
            }
            return 2;
        }
    }

    /* renamed from: b */
    public final void m12416b(String str) {
        try {
            C4510a.m12010b("handleFgPolicy:" + str);
            C4605l.m12712b(this.f12712b, str);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public int m12410a(b bVar, boolean z9) {
        if (z9) {
            C4562d.m12360b().m12362a(new a(bVar));
            return 0;
        }
        return m12409a(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f A[Catch: all -> 0x018e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x018e, blocks: (B:5:0x000b, B:22:0x0050, B:26:0x005f, B:82:0x0188, B:78:0x015f, B:70:0x0143, B:62:0x0127, B:54:0x00ec, B:50:0x00c1, B:42:0x00a8, B:34:0x008f, B:21:0x004b, B:27:0x0079, B:29:0x0082, B:32:0x0088, B:79:0x0162, B:51:0x00c4, B:71:0x0146, B:73:0x014f, B:76:0x0155, B:63:0x012a, B:65:0x0133, B:68:0x0139, B:43:0x00ab, B:45:0x00b4, B:48:0x00ba, B:55:0x00ef, B:57:0x00f8, B:60:0x0120, B:35:0x0092, B:37:0x009b, B:40:0x00a1), top: B:104:0x000b, inners: #1, #2, #4, #6, #8, #9, #10, #11 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m12415a() {
        String str;
        Throwable th;
        String str2;
        HashMap<String, String> mapM12398b;
        String str3 = "";
        String str4 = "";
        try {
            C4574a c4574a = new C4574a(this.f12712b);
            try {
                mapM12398b = new C4569a(this.f12712b, null).m12398b();
            } catch (Throwable th2) {
                str = "";
                th = th2;
            }
            if (mapM12398b == null) {
                return false;
            }
            String str5 = mapM12398b.get("decrpt");
            try {
                str2 = mapM12398b.get("url");
            } catch (Throwable th3) {
                str = "";
                th = th3;
            }
            try {
                str4 = mapM12398b.get(ExecutorServiceC4937a.f14218b);
            } catch (Throwable th4) {
                th = th4;
                str = str2;
                str3 = str5;
                C4555d.m12313a(th);
                str5 = str3;
                str2 = str;
                c4574a.m12440d(System.currentTimeMillis());
                if (!TextUtils.isEmpty(str5)) {
                }
            }
            c4574a.m12440d(System.currentTimeMillis());
            if (!TextUtils.isEmpty(str5)) {
                return false;
            }
            C4510a.m12010b("policy sdata====" + str5);
            JSONObject jSONObject = new JSONObject(str5);
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("sec");
                if (jSONObject2 != null) {
                    m12414a(jSONObject2, str5, str2, str4);
                } else {
                    C4510a.m12010b("sec sdata is empty ");
                }
            } catch (Throwable th5) {
                C4555d.m12313a(th5);
            }
            try {
                String strOptString = jSONObject.optString("fig");
                if (strOptString != null) {
                    m12416b(strOptString);
                } else {
                    C4510a.m12010b("finger sdata is empty ");
                }
            } catch (Throwable th6) {
                C4555d.m12313a(th6);
            }
            try {
                String strOptString2 = jSONObject.optString("sig");
                if (strOptString2 != null) {
                    m12412a(strOptString2);
                } else {
                    C4510a.m12010b("sig sdata is empty ");
                }
            } catch (Throwable th7) {
                C4555d.m12313a(th7);
            }
            try {
                String strOptString3 = jSONObject.optString("prv");
                C4510a.m12010b("privacyPolicy===" + strOptString3);
                new C4576c(this.f12712b).m12468c(strOptString3);
            } catch (Throwable th8) {
                C4555d.m12313a(th8);
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sgs");
                if (jSONObjectOptJSONObject != null) {
                    C4510a.m12010b("sgs data ：" + jSONObjectOptJSONObject.toString());
                    C4605l.f12799b = jSONObjectOptJSONObject.optString("3", "");
                } else {
                    C4510a.m12010b("sgs sdata is empty ");
                }
            } catch (Throwable th9) {
                C4555d.m12313a(th9);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("drf");
                if (jSONObjectOptJSONObject2 != null) {
                    m12413a(jSONObjectOptJSONObject2);
                } else {
                    C4510a.m12010b("drf sdata is empty ");
                    m12413a((JSONObject) null);
                }
            } catch (Throwable th10) {
                C4555d.m12313a(th10);
            }
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject3 != null) {
                    m12417b(jSONObjectOptJSONObject3);
                } else {
                    C4510a.m12010b("rmf sdata is empty ");
                    m12417b((JSONObject) null);
                }
            } catch (Throwable th11) {
                C4555d.m12313a(th11);
            }
            try {
                String strOptString4 = jSONObject.optString("ids");
                C4510a.m12010b("ids===" + strOptString4);
                EngineImpl.getInstance(this.f12712b).ids = strOptString4;
            } catch (Throwable th12) {
                C4555d.m12313a(th12);
            }
            return true;
        } catch (Throwable th13) {
            C4555d.m12313a(th13);
            return false;
        }
    }

    /* renamed from: a */
    public final void m12413a(JSONObject jSONObject) {
        try {
            C4510a.m12010b("handleDrfPolicy:" + jSONObject);
            C4580b c4580b = new C4580b(this.f12712b);
            if (jSONObject == null) {
                C4605l.f12801d = "";
                return;
            }
            C4605l.f12801d = jSONObject.toString();
            C4510a.m12010b("handleDrfPolicy ungz:" + new String(AbstractC4504c.m11987b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8"));
            c4580b.m12529g(jSONObject.optString("2"));
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public final void m12411a(C4574a c4574a, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("1", 0);
            if (iOptInt == 0 && c4574a.m12441d()) {
                EngineImpl.getInstance(this.f12712b).unload();
            }
            c4574a.m12430b(iOptInt);
            c4574a.m12447f(jSONObjectOptJSONObject.optInt(AiChannelData.channel_translation, 0));
            c4574a.m12451g(jSONObjectOptJSONObject.optInt("15", 3));
        }
    }

    /* renamed from: a */
    public final void m12414a(JSONObject jSONObject, String str, String str2, String str3) {
        String str4;
        String strOptString;
        String strOptString2;
        int iOptInt;
        try {
            C4510a.m12010b("handleSecPolicy:" + jSONObject.toString());
            C4574a c4574a = new C4574a(this.f12712b);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject != null) {
                str4 = "95";
                try {
                    c4574a.m12432b("plc03", jSONObjectOptJSONObject.toString());
                    C4510a.m12010b("3" + jSONObjectOptJSONObject);
                } catch (Throwable th) {
                    th = th;
                    C4555d.m12313a(th);
                    return;
                }
            } else {
                str4 = "95";
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject2 != null) {
                c4574a.m12432b("plc15", jSONObjectOptJSONObject2.toString());
                C4510a.m12010b("15" + jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("16");
            if (jSONObjectOptJSONObject3 != null) {
                c4574a.m12432b("plc16", jSONObjectOptJSONObject3.toString());
                C4510a.m12010b("16" + jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("18");
            if (jSONObjectOptJSONObject4 != null) {
                c4574a.m12432b("plc18", jSONObjectOptJSONObject4.toString());
                C4510a.m12010b("18" + jSONObjectOptJSONObject4);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject5 != null) {
                c4574a.m12432b("plc20", jSONObjectOptJSONObject5.toString());
                C4510a.m12010b("20" + jSONObjectOptJSONObject5);
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("36");
            if (jSONObjectOptJSONObject6 != null) {
                c4574a.m12432b("plc36", jSONObjectOptJSONObject6.toString());
                C4510a.m12010b("36" + jSONObjectOptJSONObject6);
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("62");
            if (jSONObjectOptJSONObject7 != null) {
                c4574a.m12432b("plc62", jSONObjectOptJSONObject7.toString());
                C4510a.m12010b("62" + jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("71");
            if (jSONObjectOptJSONObject8 != null) {
                c4574a.m12432b("plc71", jSONObjectOptJSONObject8.toString());
                C4510a.m12010b("71" + jSONObjectOptJSONObject8);
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("83");
            if (jSONObjectOptJSONObject9 != null) {
                c4574a.m12432b("plc83", jSONObjectOptJSONObject9.toString());
                C4510a.m12010b("83" + jSONObjectOptJSONObject9);
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("84");
            if (jSONObjectOptJSONObject10 != null) {
                c4574a.m12432b("plc84", jSONObjectOptJSONObject10.toString());
                C4510a.m12010b("84" + jSONObjectOptJSONObject10);
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("94");
            if (jSONObjectOptJSONObject11 != null) {
                c4574a.m12432b("plc94", jSONObjectOptJSONObject11.toString());
                C4510a.m12010b("94" + jSONObjectOptJSONObject11);
            }
            String str5 = str4;
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject(str5);
            if (jSONObjectOptJSONObject12 != null) {
                c4574a.m12432b("plc95", jSONObjectOptJSONObject12.toString());
                C4510a.m12010b(str5 + jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("107");
            if (jSONObjectOptJSONObject13 != null) {
                c4574a.m12432b("plc107", jSONObjectOptJSONObject13.toString());
                C4510a.m12010b("107" + jSONObjectOptJSONObject13.toString());
                if (jSONObjectOptJSONObject13.has(GeoFence.BUNDLE_KEY_FENCE)) {
                    JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject13.optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
                    if (jSONObjectOptJSONObject14.has(DispatchConstants.TIMESTAMP)) {
                        c4574a.m12439d(jSONObjectOptJSONObject14.optInt(DispatchConstants.TIMESTAMP, InterfaceC5687r.f17547g1));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("51");
            if (jSONObjectOptJSONObject15 != null) {
                c4574a.m12432b("plc51", jSONObjectOptJSONObject15.toString());
                try {
                    m12411a(c4574a, jSONObjectOptJSONObject15);
                    C4510a.m12010b("51" + jSONObjectOptJSONObject15.toString());
                } catch (Throwable th2) {
                    th = th2;
                    C4555d.m12313a(th);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("102");
            if (jSONObjectOptJSONObject16 != null) {
                c4574a.m12432b("plc102", jSONObjectOptJSONObject16.toString());
                int iOptInt2 = jSONObjectOptJSONObject16.optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optInt("1", 60);
                c4574a.m12435c(iOptInt2);
                C4566a.f12698d = iOptInt2;
                C4510a.m12010b("102" + jSONObjectOptJSONObject16.toString());
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("104");
            if (jSONObjectOptJSONObject17 != null) {
                c4574a.m12432b("plc104", jSONObjectOptJSONObject17.toString());
                C4510a.m12010b("104" + jSONObjectOptJSONObject17.toString());
            }
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("114");
            if (jSONObjectOptJSONObject18 != null) {
                C4510a.m12010b("114" + jSONObjectOptJSONObject18.toString());
                JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject18.optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
                if (jSONObjectOptJSONObject19.has("uv6") && jSONObjectOptJSONObject19.optJSONObject("uv6").has("2")) {
                    C4549a.f12648a = jSONObjectOptJSONObject19.optJSONObject("uv6").optString("2");
                    C4510a.m12010b("policy detect app encrypt===" + C4549a.f12648a);
                    jSONObjectOptJSONObject19.optJSONObject("uv6").remove("2");
                    C4510a.m12010b("policy detect encryptStr====" + C4549a.f12648a);
                    c4574a.m12432b("plc114", jSONObjectOptJSONObject18.toString());
                } else {
                    c4574a.m12432b("plc114", jSONObjectOptJSONObject18.toString());
                }
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("115");
            if (jSONObjectOptJSONObject20 != null) {
                String strM12434c = c4574a.m12434c("plc115");
                String strOptString3 = "";
                if (TextUtils.isEmpty(strM12434c)) {
                    strOptString = "";
                    strOptString2 = strOptString;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strM12434c);
                    c4574a.m12424a(jSONObject2.optInt("3"));
                    JSONObject jSONObjectOptJSONObject21 = jSONObject2.optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
                    strOptString2 = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("2")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("2") : "";
                    strOptString = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString(GeoFence.BUNDLE_KEY_LOCERRORCODE) : "";
                }
                C4510a.m12010b("115" + jSONObjectOptJSONObject20.toString());
                JSONObject jSONObjectOptJSONObject22 = jSONObjectOptJSONObject20.optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
                if (jSONObjectOptJSONObject22.has("uv4")) {
                    JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject22.optJSONObject("uv4");
                    if (jSONObjectOptJSONObject23.has(GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
                        strOptString3 = jSONObjectOptJSONObject23.optString(GeoFence.BUNDLE_KEY_LOCERRORCODE);
                        c4574a.m12445e(strOptString3);
                    }
                    int i9 = 0;
                    if (jSONObjectOptJSONObject23.has("7")) {
                        int iOptInt3 = jSONObjectOptJSONObject23.optJSONObject("7").optInt("2", 0);
                        iOptInt = jSONObjectOptJSONObject23.optJSONObject("7").optInt("3", 0);
                        i9 = iOptInt3;
                    } else {
                        iOptInt = 0;
                    }
                    if (jSONObjectOptJSONObject23.has("2")) {
                        String strOptString4 = jSONObjectOptJSONObject23.optString("2");
                        if (i9 != 0 && !TextUtils.isEmpty(strOptString3)) {
                            if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString3) && strOptString3.equals(strOptString)) {
                                jSONObjectOptJSONObject23.put("2", strOptString2);
                            }
                        } else {
                            C4551c.f12652a = strOptString4;
                            jSONObjectOptJSONObject23.remove("2");
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString3) && !strOptString3.equals(strOptString) && iOptInt == 1) {
                        c4574a.m12425a(0L);
                    }
                    c4574a.m12432b("plc115", jSONObjectOptJSONObject20.toString());
                } else {
                    c4574a.m12432b("plc115", jSONObjectOptJSONObject20.toString());
                }
            }
            c4574a.m12427a(true);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public final void m12412a(String str) {
        try {
            C4510a.m12010b("handleEmulatorSig:" + str);
            if (!TextUtils.isEmpty(str)) {
                String strM12059a = C4522e.m12059a(str);
                C4605l.f12800c = strM12059a;
                new C4580b(this.f12712b).m12533h(strM12059a);
                String str2 = new String(AbstractC4504c.m11987b(Base64.decode(str.getBytes(), 0)), "utf-8");
                C4510a.m12010b("handleEmulatorSig ungz:" + str2);
                C4605l.f12798a = str2;
                return;
            }
            C4599f.m12688c(this.f12712b);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }
}
