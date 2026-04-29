package com.baidu.mshield.p169x0.p178j;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p170c.C5075a;
import com.baidu.mshield.p169x0.p170c.C5077c;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b;
import com.baidu.mshield.p169x0.p171d.p172h.C5088d;
import com.baidu.mshield.p169x0.p175g.C5092a;
import com.baidu.mshield.p169x0.p177i.C5095a;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.mshield.p169x0.p180l.C5102c;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.C5131l;
import com.taobao.accs.antibrush.C30177b;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.j.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5098a {

    /* renamed from: a */
    public static C5098a f14438a;

    /* renamed from: b */
    public final Context f14439b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.j.a$a */
    public class a extends AbstractC5086b {

        /* renamed from: b */
        public final /* synthetic */ b f14440b;

        public a(b bVar) {
            this.f14440b = bVar;
        }

        @Override // com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b
        /* renamed from: a */
        public void mo15562a() {
            C5098a.this.m15690a(this.f14440b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.j.a$b */
    public interface b {
        /* renamed from: a */
        void mo15699a(int i11);
    }

    /* renamed from: b */
    public final void m15698b(JSONObject jSONObject) {
        try {
            C5036a.m15291b("handleRmfPolicy:" + jSONObject);
            if (jSONObject == null) {
                C5131l.f14529e = "";
                return;
            }
            boolean zM15962a = C5125f.m15962a(this.f14439b, false);
            C5106b c5106b = new C5106b(this.f14439b);
            if (zM15962a) {
                c5106b.m15847v(jSONObject.toString());
                C5131l.f14529e = "";
            } else {
                C5131l.f14529e = jSONObject.toString();
                c5106b.m15834p();
            }
            C5036a.m15291b("handleRmfPolicy ungz:" + new String(AbstractC5030c.m15268b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8"));
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public static synchronized C5098a m15689a(Context context) {
        try {
            if (f14438a == null) {
                f14438a = new C5098a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14438a;
    }

    public C5098a(Context context) {
        this.f14439b = context;
    }

    /* renamed from: a */
    public final int m15690a(b bVar) {
        boolean zM15696a;
        try {
            C5100a c5100a = new C5100a(this.f14439b);
            long jM15736j = c5100a.m15736j();
            long jM15739m = c5100a.m15739m() * 60000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jM15739m <= 0) {
                if (bVar != null) {
                    bVar.mo15699a(1);
                }
                return 1;
            }
            if (jCurrentTimeMillis - jM15736j >= jM15739m) {
                zM15696a = C5081d.m15621n(this.f14439b) ? m15696a() : false;
                c5100a.m15717c(jCurrentTimeMillis);
            } else {
                zM15696a = false;
            }
            if (zM15696a) {
                if (bVar != null) {
                    bVar.mo15699a(0);
                }
                return 0;
            }
            if (bVar != null) {
                bVar.mo15699a(1);
            }
            return 1;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            if (bVar != null) {
                bVar.mo15699a(2);
            }
            return 2;
        }
    }

    /* renamed from: b */
    public final void m15697b(String str) {
        try {
            C5036a.m15291b("handleFgPolicy:" + str);
            C5131l.m15993b(this.f14439b, str);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public int m15691a(b bVar, boolean z11) {
        if (z11) {
            C5088d.m15641b().m15643a(new a(bVar));
            return 0;
        }
        return m15690a(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f A[Catch: all -> 0x018e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x018e, blocks: (B:5:0x000b, B:22:0x0050, B:26:0x005f, B:82:0x0188, B:78:0x015f, B:70:0x0143, B:62:0x0127, B:54:0x00ec, B:50:0x00c1, B:42:0x00a8, B:34:0x008f, B:21:0x004b, B:27:0x0079, B:29:0x0082, B:32:0x0088, B:79:0x0162, B:51:0x00c4, B:71:0x0146, B:73:0x014f, B:76:0x0155, B:63:0x012a, B:65:0x0133, B:68:0x0139, B:43:0x00ab, B:45:0x00b4, B:48:0x00ba, B:55:0x00ef, B:57:0x00f8, B:60:0x0120, B:35:0x0092, B:37:0x009b, B:40:0x00a1), top: B:104:0x000b, inners: #1, #2, #4, #6, #8, #9, #10, #11 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m15696a() {
        String str;
        Throwable th2;
        String str2;
        HashMap<String, String> mapM15679b;
        String str3 = "";
        String str4 = "";
        try {
            C5100a c5100a = new C5100a(this.f14439b);
            try {
                mapM15679b = new C5095a(this.f14439b, null).m15679b();
            } catch (Throwable th3) {
                str = "";
                th2 = th3;
            }
            if (mapM15679b == null) {
                return false;
            }
            String str5 = mapM15679b.get("decrpt");
            try {
                str2 = mapM15679b.get("url");
            } catch (Throwable th4) {
                str = "";
                th2 = th4;
            }
            try {
                str4 = mapM15679b.get("source");
            } catch (Throwable th5) {
                th2 = th5;
                str = str2;
                str3 = str5;
                C5081d.m15594a(th2);
                str5 = str3;
                str2 = str;
                c5100a.m15721d(System.currentTimeMillis());
                if (!TextUtils.isEmpty(str5)) {
                }
            }
            c5100a.m15721d(System.currentTimeMillis());
            if (!TextUtils.isEmpty(str5)) {
                return false;
            }
            C5036a.m15291b("policy sdata====" + str5);
            JSONObject jSONObject = new JSONObject(str5);
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(C30177b.KEY_SEC);
                if (jSONObject2 != null) {
                    m15695a(jSONObject2, str5, str2, str4);
                } else {
                    C5036a.m15291b("sec sdata is empty ");
                }
            } catch (Throwable th6) {
                C5081d.m15594a(th6);
            }
            try {
                String strOptString = jSONObject.optString("fig");
                if (strOptString != null) {
                    m15697b(strOptString);
                } else {
                    C5036a.m15291b("finger sdata is empty ");
                }
            } catch (Throwable th7) {
                C5081d.m15594a(th7);
            }
            try {
                String strOptString2 = jSONObject.optString("sig");
                if (strOptString2 != null) {
                    m15693a(strOptString2);
                } else {
                    C5036a.m15291b("sig sdata is empty ");
                }
            } catch (Throwable th8) {
                C5081d.m15594a(th8);
            }
            try {
                String strOptString3 = jSONObject.optString("prv");
                C5036a.m15291b("privacyPolicy===" + strOptString3);
                new C5102c(this.f14439b).m15749c(strOptString3);
            } catch (Throwable th9) {
                C5081d.m15594a(th9);
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sgs");
                if (jSONObjectOptJSONObject != null) {
                    C5036a.m15291b("sgs data ：" + jSONObjectOptJSONObject.toString());
                    C5131l.f14526b = jSONObjectOptJSONObject.optString("3", "");
                } else {
                    C5036a.m15291b("sgs sdata is empty ");
                }
            } catch (Throwable th10) {
                C5081d.m15594a(th10);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("drf");
                if (jSONObjectOptJSONObject2 != null) {
                    m15694a(jSONObjectOptJSONObject2);
                } else {
                    C5036a.m15291b("drf sdata is empty ");
                    m15694a((JSONObject) null);
                }
            } catch (Throwable th11) {
                C5081d.m15594a(th11);
            }
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject3 != null) {
                    m15698b(jSONObjectOptJSONObject3);
                } else {
                    C5036a.m15291b("rmf sdata is empty ");
                    m15698b((JSONObject) null);
                }
            } catch (Throwable th12) {
                C5081d.m15594a(th12);
            }
            try {
                String strOptString4 = jSONObject.optString("ids");
                C5036a.m15291b("ids===" + strOptString4);
                EngineImpl.getInstance(this.f14439b).ids = strOptString4;
            } catch (Throwable th13) {
                C5081d.m15594a(th13);
            }
            return true;
        } catch (Throwable th14) {
            C5081d.m15594a(th14);
            return false;
        }
    }

    /* renamed from: a */
    public final void m15694a(JSONObject jSONObject) {
        try {
            C5036a.m15291b("handleDrfPolicy:" + jSONObject);
            C5106b c5106b = new C5106b(this.f14439b);
            if (jSONObject == null) {
                C5131l.f14528d = "";
                return;
            }
            C5131l.f14528d = jSONObject.toString();
            C5036a.m15291b("handleDrfPolicy ungz:" + new String(AbstractC5030c.m15268b(Base64.decode(jSONObject.optString("1").getBytes(), 0)), "utf-8"));
            c5106b.m15810g(jSONObject.optString("2"));
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public final void m15692a(C5100a c5100a, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5");
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("1", 0);
            if (iOptInt == 0 && c5100a.m15722d()) {
                EngineImpl.getInstance(this.f14439b).unload();
            }
            c5100a.m15711b(iOptInt);
            c5100a.m15728f(jSONObjectOptJSONObject.optInt("9", 0));
            c5100a.m15732g(jSONObjectOptJSONObject.optInt("15", 3));
        }
    }

    /* renamed from: a */
    public final void m15695a(JSONObject jSONObject, String str, String str2, String str3) {
        String str4;
        String strOptString;
        String strOptString2;
        int iOptInt;
        try {
            C5036a.m15291b("handleSecPolicy:" + jSONObject.toString());
            C5100a c5100a = new C5100a(this.f14439b);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject != null) {
                str4 = "95";
                try {
                    c5100a.m15713b("plc03", jSONObjectOptJSONObject.toString());
                    C5036a.m15291b("3" + jSONObjectOptJSONObject);
                } catch (Throwable th2) {
                    th = th2;
                    C5081d.m15594a(th);
                    return;
                }
            } else {
                str4 = "95";
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject2 != null) {
                c5100a.m15713b("plc15", jSONObjectOptJSONObject2.toString());
                C5036a.m15291b("15" + jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(Constants.VIA_REPORT_TYPE_START_WAP);
            if (jSONObjectOptJSONObject3 != null) {
                c5100a.m15713b("plc16", jSONObjectOptJSONObject3.toString());
                C5036a.m15291b(Constants.VIA_REPORT_TYPE_START_WAP + jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("18");
            if (jSONObjectOptJSONObject4 != null) {
                c5100a.m15713b("plc18", jSONObjectOptJSONObject4.toString());
                C5036a.m15291b("18" + jSONObjectOptJSONObject4);
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject5 != null) {
                c5100a.m15713b("plc20", jSONObjectOptJSONObject5.toString());
                C5036a.m15291b("20" + jSONObjectOptJSONObject5);
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("36");
            if (jSONObjectOptJSONObject6 != null) {
                c5100a.m15713b("plc36", jSONObjectOptJSONObject6.toString());
                C5036a.m15291b("36" + jSONObjectOptJSONObject6);
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("62");
            if (jSONObjectOptJSONObject7 != null) {
                c5100a.m15713b("plc62", jSONObjectOptJSONObject7.toString());
                C5036a.m15291b("62" + jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("71");
            if (jSONObjectOptJSONObject8 != null) {
                c5100a.m15713b("plc71", jSONObjectOptJSONObject8.toString());
                C5036a.m15291b("71" + jSONObjectOptJSONObject8);
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("83");
            if (jSONObjectOptJSONObject9 != null) {
                c5100a.m15713b("plc83", jSONObjectOptJSONObject9.toString());
                C5036a.m15291b("83" + jSONObjectOptJSONObject9);
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("84");
            if (jSONObjectOptJSONObject10 != null) {
                c5100a.m15713b("plc84", jSONObjectOptJSONObject10.toString());
                C5036a.m15291b("84" + jSONObjectOptJSONObject10);
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("94");
            if (jSONObjectOptJSONObject11 != null) {
                c5100a.m15713b("plc94", jSONObjectOptJSONObject11.toString());
                C5036a.m15291b("94" + jSONObjectOptJSONObject11);
            }
            String str5 = str4;
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject(str5);
            if (jSONObjectOptJSONObject12 != null) {
                c5100a.m15713b("plc95", jSONObjectOptJSONObject12.toString());
                C5036a.m15291b(str5 + jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("107");
            if (jSONObjectOptJSONObject13 != null) {
                c5100a.m15713b("plc107", jSONObjectOptJSONObject13.toString());
                C5036a.m15291b("107" + jSONObjectOptJSONObject13.toString());
                if (jSONObjectOptJSONObject13.has("5")) {
                    JSONObject jSONObjectOptJSONObject14 = jSONObjectOptJSONObject13.optJSONObject("5");
                    if (jSONObjectOptJSONObject14.has("t")) {
                        c5100a.m15720d(jSONObjectOptJSONObject14.optInt("t", 180));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("51");
            if (jSONObjectOptJSONObject15 != null) {
                c5100a.m15713b("plc51", jSONObjectOptJSONObject15.toString());
                try {
                    m15692a(c5100a, jSONObjectOptJSONObject15);
                    C5036a.m15291b("51" + jSONObjectOptJSONObject15.toString());
                } catch (Throwable th3) {
                    th = th3;
                    C5081d.m15594a(th);
                    return;
                }
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("102");
            if (jSONObjectOptJSONObject16 != null) {
                c5100a.m15713b("plc102", jSONObjectOptJSONObject16.toString());
                int iOptInt2 = jSONObjectOptJSONObject16.optJSONObject("5").optInt("1", 60);
                c5100a.m15716c(iOptInt2);
                C5092a.f14425d = iOptInt2;
                C5036a.m15291b("102" + jSONObjectOptJSONObject16.toString());
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("104");
            if (jSONObjectOptJSONObject17 != null) {
                c5100a.m15713b("plc104", jSONObjectOptJSONObject17.toString());
                C5036a.m15291b("104" + jSONObjectOptJSONObject17.toString());
            }
            JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("114");
            if (jSONObjectOptJSONObject18 != null) {
                C5036a.m15291b("114" + jSONObjectOptJSONObject18.toString());
                JSONObject jSONObjectOptJSONObject19 = jSONObjectOptJSONObject18.optJSONObject("5");
                if (jSONObjectOptJSONObject19.has("uv6") && jSONObjectOptJSONObject19.optJSONObject("uv6").has("2")) {
                    C5075a.f14375a = jSONObjectOptJSONObject19.optJSONObject("uv6").optString("2");
                    C5036a.m15291b("policy detect app encrypt===" + C5075a.f14375a);
                    jSONObjectOptJSONObject19.optJSONObject("uv6").remove("2");
                    C5036a.m15291b("policy detect encryptStr====" + C5075a.f14375a);
                    c5100a.m15713b("plc114", jSONObjectOptJSONObject18.toString());
                } else {
                    c5100a.m15713b("plc114", jSONObjectOptJSONObject18.toString());
                }
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("115");
            if (jSONObjectOptJSONObject20 != null) {
                String strM15715c = c5100a.m15715c("plc115");
                String strOptString3 = "";
                if (TextUtils.isEmpty(strM15715c)) {
                    strOptString = "";
                    strOptString2 = strOptString;
                } else {
                    JSONObject jSONObject2 = new JSONObject(strM15715c);
                    c5100a.m15705a(jSONObject2.optInt("3"));
                    JSONObject jSONObjectOptJSONObject21 = jSONObject2.optJSONObject("5");
                    strOptString2 = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("2")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("2") : "";
                    strOptString = (jSONObjectOptJSONObject21.has("uv4") && jSONObjectOptJSONObject21.optJSONObject("uv4").has("4")) ? jSONObjectOptJSONObject21.optJSONObject("uv4").optString("4") : "";
                }
                C5036a.m15291b("115" + jSONObjectOptJSONObject20.toString());
                JSONObject jSONObjectOptJSONObject22 = jSONObjectOptJSONObject20.optJSONObject("5");
                if (jSONObjectOptJSONObject22.has("uv4")) {
                    JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject22.optJSONObject("uv4");
                    if (jSONObjectOptJSONObject23.has("4")) {
                        strOptString3 = jSONObjectOptJSONObject23.optString("4");
                        c5100a.m15726e(strOptString3);
                    }
                    int i11 = 0;
                    if (jSONObjectOptJSONObject23.has("7")) {
                        int iOptInt3 = jSONObjectOptJSONObject23.optJSONObject("7").optInt("2", 0);
                        iOptInt = jSONObjectOptJSONObject23.optJSONObject("7").optInt("3", 0);
                        i11 = iOptInt3;
                    } else {
                        iOptInt = 0;
                    }
                    if (jSONObjectOptJSONObject23.has("2")) {
                        String strOptString4 = jSONObjectOptJSONObject23.optString("2");
                        if (i11 != 0 && !TextUtils.isEmpty(strOptString3)) {
                            if (TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString3) && strOptString3.equals(strOptString)) {
                                jSONObjectOptJSONObject23.put("2", strOptString2);
                            }
                        } else {
                            C5077c.f14379a = strOptString4;
                            jSONObjectOptJSONObject23.remove("2");
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString3) && !strOptString3.equals(strOptString) && iOptInt == 1) {
                        c5100a.m15706a(0L);
                    }
                    c5100a.m15713b("plc115", jSONObjectOptJSONObject20.toString());
                } else {
                    c5100a.m15713b("plc115", jSONObjectOptJSONObject20.toString());
                }
            }
            c5100a.m15708a(true);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    public final void m15693a(String str) {
        try {
            C5036a.m15291b("handleEmulatorSig:" + str);
            if (!TextUtils.isEmpty(str)) {
                String strM15340a = C5048e.m15340a(str);
                C5131l.f14527c = strM15340a;
                new C5106b(this.f14439b).m15814h(strM15340a);
                String str2 = new String(AbstractC5030c.m15268b(Base64.decode(str.getBytes(), 0)), "utf-8");
                C5036a.m15291b("handleEmulatorSig ungz:" + str2);
                C5131l.f14525a = str2;
                return;
            }
            C5125f.m15969c(this.f14439b);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }
}
