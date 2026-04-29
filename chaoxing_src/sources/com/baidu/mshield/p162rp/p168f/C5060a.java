package com.baidu.mshield.p162rp.p168f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p162rp.p163b.C5055a;
import com.baidu.mshield.p162rp.p164c.C5056a;
import com.baidu.mshield.p162rp.p165d.C5057a;
import com.baidu.mshield.p162rp.p165d.C5058b;
import com.baidu.mshield.p162rp.p166e.p167a.C5059a;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5065b;
import com.baidu.mshield.utility.C5068e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.joda.time.DateTimeConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.rp.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5060a {

    /* renamed from: a */
    public static long f14323a;

    /* renamed from: b */
    public a f14324b = new a(C5068e.m15554a());

    /* renamed from: c */
    public C5061a f14325c;

    /* renamed from: d */
    public Context f14326d;

    /* renamed from: e */
    public C5059a f14327e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.rp.f.a$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                switch (message.what) {
                    case 0:
                        C5060a.this.m15412f();
                        break;
                    case 1:
                        C5056a.m15374a(C5060a.this.f14326d).m15378a((C5057a) message.obj);
                        C5036a.m15291b("sj-trigger report f ACTION_REPORT_RECORD");
                        Message message2 = new Message();
                        message2.what = 10;
                        sendMessage(message2);
                        break;
                    case 2:
                        C5036a.m15291b("sj-trigger reportACTION_REPORT_DATA");
                        C5060a.this.m15401a();
                        C5060a.this.m15412f();
                        C5060a.this.m15406b(0, C5064a.m15514d(C5060a.this.f14326d));
                        break;
                    case 3:
                        C5055a c5055a = (C5055a) message.obj;
                        if (c5055a != null) {
                            C5060a.this.m15407b(c5055a);
                            break;
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    case 4:
                        String strValueOf = String.valueOf(message.obj);
                        if (TextUtils.isEmpty(strValueOf)) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        } else {
                            C5056a.m15374a(C5060a.this.f14326d).m15379a(C5048e.m15340a(strValueOf));
                            break;
                        }
                    case 5:
                        C5060a.this.m15401a();
                        C5060a.this.m15410d();
                        Message message3 = new Message();
                        message3.what = 10;
                        sendMessage(message3);
                        break;
                    case 6:
                        C5060a c5060a = C5060a.this;
                        c5060a.m15406b(1, C5064a.m15514d(c5060a.f14326d));
                        break;
                    case 7:
                        C5060a.this.m15412f();
                        C5060a c5060a2 = C5060a.this;
                        c5060a2.m15406b(1, C5064a.m15514d(c5060a2.f14326d));
                        break;
                    case 8:
                        C5060a c5060a3 = C5060a.this;
                        c5060a3.m15406b(3, C5064a.m15514d(c5060a3.f14326d));
                        break;
                    case 9:
                        C5060a.this.m15406b(0, 2);
                        break;
                    case 10:
                        int iM15514d = C5064a.m15514d(C5060a.this.f14326d);
                        if (2 == iM15514d) {
                            C5036a.m15291b("sj-trigger report wifi ");
                            if (C5056a.m15374a(C5060a.this.f14326d).m15381b() >= C5061a.m15413a(C5060a.this.f14326d).m15455g()) {
                                C5036a.m15291b("sj-trigger reportrc condi");
                                C5060a.this.m15406b(0, iM15514d);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            List<C5057a> listM15380a = C5056a.m15374a(C5060a.this.f14326d).m15380a(true, iM15514d);
                            C5036a.m15291b("sj-trigger report Dela " + listM15380a.size());
                            if (listM15380a.size() > 0) {
                                C5036a.m15291b("sj-trigger reportde condi");
                                C5060a.this.m15406b(0, iM15514d);
                                break;
                            }
                        } else if (1 == iM15514d) {
                            C5036a.m15291b("sj-trigger reportde re");
                            C5060a.this.m15406b(4, iM15514d);
                            break;
                        }
                        break;
                    case 11:
                        String strValueOf2 = String.valueOf(message.obj);
                        if (!C5060a.this.f14327e.m15390a(new JSONArray().put(C5064a.m15503a(C5060a.this.f14326d, new JSONObject(strValueOf2))).toString(), C5060a.this.m15399a(new JSONObject(strValueOf2)), "3")) {
                            C5064a.m15512b(C5060a.this.f14326d, strValueOf2);
                            break;
                        }
                        break;
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public final void m15406b(int i11, int i12) {
        List<C5057a> listM15382b;
        try {
            if (i12 == 0) {
                C5036a.m15291b("sj-trigger EVENT_NETWORK_NONE ");
                return;
            }
            if (i11 == 1) {
                listM15382b = C5056a.m15374a(this.f14326d).m15384c();
                if (1 == i12) {
                    C5036a.m15291b("sj-trigger report 3g " + listM15382b.size());
                }
            } else if (i11 == 3) {
                listM15382b = C5056a.m15374a(this.f14326d).m15380a(false, i12);
            } else if (i11 == 4) {
                listM15382b = C5056a.m15374a(this.f14326d).m15380a(true, i12);
                C5036a.m15291b("sj-trigger report 3g to report " + listM15382b.size());
            } else {
                listM15382b = C5056a.m15374a(this.f14326d).m15382b(i12);
            }
            if (listM15382b != null && listM15382b.size() > 0) {
                long jM15444d = this.f14325c.m15444d();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jM15439c = this.f14325c.m15439c();
                int iM15417D = this.f14325c.m15417D();
                if (jM15439c == 0) {
                    this.f14325c.m15442c(jCurrentTimeMillis);
                    jM15439c = jCurrentTimeMillis;
                }
                C5036a.m15291b("begintime : " + jCurrentTimeMillis);
                C5036a.m15291b("last rp len : " + jM15444d);
                if (jCurrentTimeMillis - jM15439c < 86400000) {
                    if (i11 == 3) {
                        int iM15418E = this.f14325c.m15418E();
                        if (iM15418E >= 5) {
                            return;
                        } else {
                            this.f14325c.m15456g(iM15418E + 1);
                        }
                    }
                    if (jM15444d > iM15417D * 1048576) {
                        C5036a.m15291b("rp over limit : maxday :  : " + jM15444d);
                        return;
                    }
                } else {
                    this.f14325c.m15447d(0L);
                    this.f14325c.m15442c(jCurrentTimeMillis);
                    if (i11 == 3) {
                        this.f14325c.m15456g(0);
                    }
                }
                m15404a(listM15382b, i12, jM15444d);
                List<C5057a> listM15400a = m15400a(i11, i12);
                while (listM15400a != null && listM15400a.size() != 0) {
                    m15404a(listM15400a, i12, jM15444d);
                    if (!m15408b()) {
                        C5036a.m15291b("324 checkReportFail");
                        return;
                    }
                    listM15400a = m15400a(i11, i12);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public final void m15409c() {
        this.f14327e.m15389a();
        this.f14325c.m15429a(System.currentTimeMillis());
    }

    /* renamed from: d */
    public final void m15410d() {
        try {
            C5061a c5061aM15413a = C5061a.m15413a(this.f14326d);
            int iM15423J = c5061aM15413a.m15423J();
            C5036a.m15291b(" 2" + Integer.toString(iM15423J));
            long jCurrentTimeMillis = System.currentTimeMillis() - c5061aM15413a.m15420G();
            long j11 = (long) (iM15423J * DateTimeConstants.MILLIS_PER_HOUR);
            if (jCurrentTimeMillis < j11) {
                C5064a.m15504a(this.f14326d, j11 - jCurrentTimeMillis);
                return;
            }
            C5065b.m15520a(this.f14326d).m15528d();
            C5064a.m15504a(this.f14326d, j11);
            c5061aM15413a.m15437b(System.currentTimeMillis());
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: e */
    public void m15411e() {
        Message message = new Message();
        message.what = 7;
        m15402a(message);
    }

    /* renamed from: f */
    public final void m15412f() {
        try {
            List<C5055a> listM15482p = this.f14325c.m15482p();
            if (listM15482p == null) {
                return;
            }
            Iterator<C5055a> it = listM15482p.iterator();
            while (it.hasNext()) {
                m15403a(it.next());
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    public C5060a(Context context) {
        this.f14326d = context.getApplicationContext();
        this.f14325c = C5061a.m15413a(context);
        this.f14327e = new C5059a(this.f14326d);
    }

    /* renamed from: a */
    public void m15405a(boolean z11) {
        Message message = new Message();
        message.what = 5;
        m15402a(message);
    }

    /* renamed from: a */
    public void m15402a(Message message) {
        this.f14324b.sendMessage(message);
    }

    /* renamed from: a */
    public final String m15399a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Common_section");
            if (jSONObject2 != null && jSONObject2.has("12")) {
                return jSONObject2.optString("12", "");
            }
            return null;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public final void m15401a() {
        if (System.currentTimeMillis() - this.f14325c.m15415B() < 86400000) {
            return;
        }
        m15409c();
    }

    /* renamed from: a */
    public final List<C5057a> m15400a(int i11, int i12) {
        if (i11 == 0 && i12 == 2) {
            return C5056a.m15374a(this.f14326d).m15382b(i12);
        }
        return null;
    }

    /* renamed from: a */
    public final void m15404a(List<C5057a> list, int i11, long j11) {
        JSONObject jSONObject;
        int length;
        try {
            int iM15421H = this.f14325c.m15421H();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<C5057a> it = list.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C5057a next = it.next();
                try {
                    String string = C5064a.m15503a(this.f14326d, new JSONObject(next.f14312d)).toString();
                    try {
                        jSONObject = new JSONObject(string);
                        length = string.length() + i12;
                    } catch (Throwable th2) {
                        C5064a.m15510a(th2);
                    }
                } catch (Throwable th3) {
                    C5064a.m15510a(th3);
                }
                if (length >= 1048576 * iM15421H) {
                    C5036a.m15291b("rp once over limit : maxOnece : " + iM15421H + " : " + length);
                    break;
                }
                arrayList.add(Integer.valueOf(next.f14309a));
                arrayList2.add(new C5058b(jSONObject, next.f14318j, next.f14309a));
                i12 = length;
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList3 = new ArrayList();
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                C5058b c5058b = (C5058b) arrayList2.get(i13);
                if (c5058b != null) {
                    String strM15388c = c5058b.m15388c();
                    if (TextUtils.isEmpty(strM15388c)) {
                        jSONArray.put(c5058b.m15387b());
                        arrayList3.add(Integer.valueOf(c5058b.m15386a()));
                    } else {
                        if (map.containsKey(strM15388c)) {
                            JSONArray jSONArray2 = (JSONArray) map.get(strM15388c);
                            if (jSONArray2 == null) {
                                jSONArray2 = new JSONArray();
                            }
                            jSONArray2.put(c5058b.m15387b());
                            map.put(strM15388c, jSONArray2);
                        } else {
                            JSONArray jSONArray3 = new JSONArray();
                            jSONArray3.put(c5058b.m15387b());
                            map.put(strM15388c, jSONArray3);
                        }
                        ArrayList arrayList4 = (ArrayList) map2.get(strM15388c);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(Integer.valueOf(c5058b.m15386a()));
                        map2.put(strM15388c, arrayList4);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                if (this.f14327e.m15390a(jSONArray.toString(), null, "1")) {
                    C5056a.m15374a(this.f14326d).m15377a(arrayList3);
                } else {
                    f14323a = System.currentTimeMillis();
                    C5036a.m15291b("427 report fail,sFailTime = " + f14323a);
                }
            }
            if (map.size() > 0) {
                for (String str : map.keySet()) {
                    JSONArray jSONArray4 = (JSONArray) map.get(str);
                    if (jSONArray4 != null && jSONArray4.length() > 0) {
                        if (this.f14327e.m15390a(jSONArray4.toString(), str, "2")) {
                            C5056a.m15374a(this.f14326d).m15377a((List<Integer>) map2.get(str));
                        } else {
                            f14323a = System.currentTimeMillis();
                            C5036a.m15291b("441 report fail,sFailTime = " + f14323a);
                        }
                    }
                }
            }
            C5056a.m15374a(this.f14326d).m15375a();
            if (2 != i11) {
                this.f14325c.m15447d(i12 + j11);
            }
        } catch (Throwable th4) {
            C5064a.m15510a(th4);
        }
    }

    /* renamed from: b */
    public final boolean m15408b() {
        C5036a.m15291b("checkReportFail,sFailTime=" + f14323a);
        if (f14323a > 0) {
            if (System.currentTimeMillis() - f14323a < 300000) {
                C5036a.m15291b("checkReportFail:false");
                return false;
            }
            f14323a = 0L;
        }
        C5036a.m15291b("checkReportFail:true");
        return true;
    }

    /* renamed from: b */
    public final void m15407b(C5055a c5055a) {
        try {
            String strM15435b = this.f14325c.m15435b(c5055a.f14304e);
            C5057a c5057a = new C5057a();
            c5057a.f14310b = c5055a.f14304e;
            c5057a.f14315g = 0;
            c5057a.f14311c = 1;
            c5057a.f14313e = System.currentTimeMillis();
            c5057a.f14314f = 1;
            c5057a.f14312d = C5064a.m15501a(this.f14326d, c5055a, strM15435b, false).toString();
            C5056a.m15374a(this.f14326d).m15378a(c5057a);
            this.f14325c.m15432a(c5055a.f14304e, true);
            String strM15340a = C5048e.m15340a(C5064a.m15511b(this.f14326d).toString());
            if (C5056a.m15374a(this.f14326d).m15383b(strM15340a)) {
                c5057a.f14310b = "1067001";
                Context context = this.f14326d;
                c5057a.f14312d = C5064a.m15502a(context, c5055a.f14300a, c5055a.f14302c, "1067001", C5064a.m15511b(context).toString()).toString();
                C5056a.m15374a(this.f14326d).m15378a(c5057a);
                C5056a.m15374a(this.f14326d).m15379a(strM15340a);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: a */
    public final void m15403a(C5055a c5055a) {
        try {
            String strM15496a = C5064a.m15496a();
            if ("4.2.4".equals(this.f14325c.m15416C())) {
                C5036a.m15291b("same version=4.2.4");
                if (this.f14325c.m15445d(c5055a.f14303d).equals(strM15496a)) {
                    C5036a.m15291b("same version has reported!");
                    return;
                }
                C5036a.m15291b("same version new report");
            } else {
                C5036a.m15291b("new version set=4.2.4");
                this.f14325c.m15478n("4.2.4");
            }
            String strM15435b = this.f14325c.m15435b(c5055a.f14303d);
            C5057a c5057a = new C5057a();
            c5057a.f14310b = c5055a.f14303d;
            c5057a.f14315g = 0;
            c5057a.f14311c = 2;
            c5057a.f14313e = System.currentTimeMillis();
            c5057a.f14314f = 1;
            c5057a.f14317i = 5;
            c5057a.f14312d = C5064a.m15501a(this.f14326d, c5055a, strM15435b, true).toString();
            C5056a.m15374a(this.f14326d).m15378a(c5057a);
            String strM15340a = C5048e.m15340a(C5064a.m15511b(this.f14326d).toString());
            if (C5056a.m15374a(this.f14326d).m15383b(strM15340a)) {
                c5057a.f14310b = "1067001";
                c5057a.f14317i = 0;
                Context context = this.f14326d;
                c5057a.f14312d = C5064a.m15502a(context, c5055a.f14300a, c5055a.f14302c, "1067001", C5064a.m15511b(context).toString()).toString();
                C5056a.m15374a(this.f14326d).m15378a(c5057a);
                C5056a.m15374a(this.f14326d).m15379a(strM15340a);
            }
            this.f14325c.m15443c(c5055a.f14303d, strM15496a);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }
}
