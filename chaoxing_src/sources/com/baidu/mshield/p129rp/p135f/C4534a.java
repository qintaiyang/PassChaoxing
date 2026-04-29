package com.baidu.mshield.p129rp.p135f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p129rp.p130b.C4529a;
import com.baidu.mshield.p129rp.p131c.C4530a;
import com.baidu.mshield.p129rp.p132d.C4531a;
import com.baidu.mshield.p129rp.p132d.C4532b;
import com.baidu.mshield.p129rp.p133e.p134a.C4533a;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4539b;
import com.baidu.mshield.utility.C4542e;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.rp.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4534a {

    /* renamed from: a */
    public static long f12596a;

    /* renamed from: b */
    public a f12597b = new a(C4542e.m12273a());

    /* renamed from: c */
    public C4535a f12598c;

    /* renamed from: d */
    public Context f12599d;

    /* renamed from: e */
    public C4533a f12600e;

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
                        C4534a.this.m12131f();
                        break;
                    case 1:
                        C4530a.m12093a(C4534a.this.f12599d).m12097a((C4531a) message.obj);
                        C4510a.m12010b("sj-trigger report f ACTION_REPORT_RECORD");
                        Message message2 = new Message();
                        message2.what = 10;
                        sendMessage(message2);
                        break;
                    case 2:
                        C4510a.m12010b("sj-trigger reportACTION_REPORT_DATA");
                        C4534a.this.m12120a();
                        C4534a.this.m12131f();
                        C4534a.this.m12125b(0, C4538a.m12233d(C4534a.this.f12599d));
                        break;
                    case 3:
                        C4529a c4529a = (C4529a) message.obj;
                        if (c4529a != null) {
                            C4534a.this.m12126b(c4529a);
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
                            C4530a.m12093a(C4534a.this.f12599d).m12098a(C4522e.m12059a(strValueOf));
                            break;
                        }
                    case 5:
                        C4534a.this.m12120a();
                        C4534a.this.m12129d();
                        Message message3 = new Message();
                        message3.what = 10;
                        sendMessage(message3);
                        break;
                    case 6:
                        C4534a c4534a = C4534a.this;
                        c4534a.m12125b(1, C4538a.m12233d(c4534a.f12599d));
                        break;
                    case 7:
                        C4534a.this.m12131f();
                        C4534a c4534a2 = C4534a.this;
                        c4534a2.m12125b(1, C4538a.m12233d(c4534a2.f12599d));
                        break;
                    case 8:
                        C4534a c4534a3 = C4534a.this;
                        c4534a3.m12125b(3, C4538a.m12233d(c4534a3.f12599d));
                        break;
                    case 9:
                        C4534a.this.m12125b(0, 2);
                        break;
                    case 10:
                        int iM12233d = C4538a.m12233d(C4534a.this.f12599d);
                        if (2 == iM12233d) {
                            C4510a.m12010b("sj-trigger report wifi ");
                            if (C4530a.m12093a(C4534a.this.f12599d).m12100b() >= C4535a.m12132a(C4534a.this.f12599d).m12174g()) {
                                C4510a.m12010b("sj-trigger reportrc condi");
                                C4534a.this.m12125b(0, iM12233d);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                            List<C4531a> listM12099a = C4530a.m12093a(C4534a.this.f12599d).m12099a(true, iM12233d);
                            C4510a.m12010b("sj-trigger report Dela " + listM12099a.size());
                            if (listM12099a.size() > 0) {
                                C4510a.m12010b("sj-trigger reportde condi");
                                C4534a.this.m12125b(0, iM12233d);
                                break;
                            }
                        } else if (1 == iM12233d) {
                            C4510a.m12010b("sj-trigger reportde re");
                            C4534a.this.m12125b(4, iM12233d);
                            break;
                        }
                        break;
                    case 11:
                        String strValueOf2 = String.valueOf(message.obj);
                        if (!C4534a.this.f12600e.m12109a(new JSONArray().put(C4538a.m12222a(C4534a.this.f12599d, new JSONObject(strValueOf2))).toString(), C4534a.this.m12118a(new JSONObject(strValueOf2)), "3")) {
                            C4538a.m12231b(C4534a.this.f12599d, strValueOf2);
                            break;
                        }
                        break;
                }
            } catch (Throwable th) {
                C4538a.m12229a(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public final void m12125b(int i9, int i10) {
        List<C4531a> listM12101b;
        try {
            if (i10 == 0) {
                C4510a.m12010b("sj-trigger EVENT_NETWORK_NONE ");
                return;
            }
            if (i9 == 1) {
                listM12101b = C4530a.m12093a(this.f12599d).m12103c();
                if (1 == i10) {
                    C4510a.m12010b("sj-trigger report 3g " + listM12101b.size());
                }
            } else if (i9 == 3) {
                listM12101b = C4530a.m12093a(this.f12599d).m12099a(false, i10);
            } else if (i9 == 4) {
                listM12101b = C4530a.m12093a(this.f12599d).m12099a(true, i10);
                C4510a.m12010b("sj-trigger report 3g to report " + listM12101b.size());
            } else {
                listM12101b = C4530a.m12093a(this.f12599d).m12101b(i10);
            }
            if (listM12101b != null && listM12101b.size() > 0) {
                long jM12163d = this.f12598c.m12163d();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jM12158c = this.f12598c.m12158c();
                int iM12136D = this.f12598c.m12136D();
                if (jM12158c == 0) {
                    this.f12598c.m12161c(jCurrentTimeMillis);
                    jM12158c = jCurrentTimeMillis;
                }
                C4510a.m12010b("begintime : " + jCurrentTimeMillis);
                C4510a.m12010b("last rp len : " + jM12163d);
                if (jCurrentTimeMillis - jM12158c < 86400000) {
                    if (i9 == 3) {
                        int iM12137E = this.f12598c.m12137E();
                        if (iM12137E >= 5) {
                            return;
                        } else {
                            this.f12598c.m12175g(iM12137E + 1);
                        }
                    }
                    if (jM12163d > iM12136D * 1048576) {
                        C4510a.m12010b("rp over limit : maxday :  : " + jM12163d);
                        return;
                    }
                } else {
                    this.f12598c.m12166d(0L);
                    this.f12598c.m12161c(jCurrentTimeMillis);
                    if (i9 == 3) {
                        this.f12598c.m12175g(0);
                    }
                }
                m12123a(listM12101b, i10, jM12163d);
                List<C4531a> listM12119a = m12119a(i9, i10);
                while (listM12119a != null && listM12119a.size() != 0) {
                    m12123a(listM12119a, i10, jM12163d);
                    if (!m12127b()) {
                        C4510a.m12010b("324 checkReportFail");
                        return;
                    }
                    listM12119a = m12119a(i9, i10);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public final void m12128c() {
        this.f12600e.m12108a();
        this.f12598c.m12148a(System.currentTimeMillis());
    }

    /* renamed from: d */
    public final void m12129d() {
        try {
            C4535a c4535aM12132a = C4535a.m12132a(this.f12599d);
            int iM12142J = c4535aM12132a.m12142J();
            C4510a.m12010b(" 2" + Integer.toString(iM12142J));
            long jCurrentTimeMillis = System.currentTimeMillis() - c4535aM12132a.m12139G();
            long j9 = (long) (iM12142J * 3600000);
            if (jCurrentTimeMillis < j9) {
                C4538a.m12223a(this.f12599d, j9 - jCurrentTimeMillis);
                return;
            }
            C4539b.m12239a(this.f12599d).m12247d();
            C4538a.m12223a(this.f12599d, j9);
            c4535aM12132a.m12156b(System.currentTimeMillis());
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: e */
    public void m12130e() {
        Message message = new Message();
        message.what = 7;
        m12121a(message);
    }

    /* renamed from: f */
    public final void m12131f() {
        try {
            List<C4529a> listM12201p = this.f12598c.m12201p();
            if (listM12201p == null) {
                return;
            }
            Iterator<C4529a> it = listM12201p.iterator();
            while (it.hasNext()) {
                m12122a(it.next());
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    public C4534a(Context context) {
        this.f12599d = context.getApplicationContext();
        this.f12598c = C4535a.m12132a(context);
        this.f12600e = new C4533a(this.f12599d);
    }

    /* renamed from: a */
    public void m12124a(boolean z9) {
        Message message = new Message();
        message.what = 5;
        m12121a(message);
    }

    /* renamed from: a */
    public void m12121a(Message message) {
        this.f12597b.sendMessage(message);
    }

    /* renamed from: a */
    public final String m12118a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Common_section");
            if (jSONObject2 != null && jSONObject2.has(AiChannelData.channel_text_to_image)) {
                return jSONObject2.optString(AiChannelData.channel_text_to_image, "");
            }
            return null;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return null;
        }
    }

    /* renamed from: a */
    public final void m12120a() {
        if (System.currentTimeMillis() - this.f12598c.m12134B() < 86400000) {
            return;
        }
        m12128c();
    }

    /* renamed from: a */
    public final List<C4531a> m12119a(int i9, int i10) {
        if (i9 == 0 && i10 == 2) {
            return C4530a.m12093a(this.f12599d).m12101b(i10);
        }
        return null;
    }

    /* renamed from: a */
    public final void m12123a(List<C4531a> list, int i9, long j9) {
        JSONObject jSONObject;
        int length;
        try {
            int iM12140H = this.f12598c.m12140H();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<C4531a> it = list.iterator();
            int i10 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C4531a next = it.next();
                try {
                    String string = C4538a.m12222a(this.f12599d, new JSONObject(next.f12585d)).toString();
                    try {
                        jSONObject = new JSONObject(string);
                        length = string.length() + i10;
                    } catch (Throwable th) {
                        C4538a.m12229a(th);
                    }
                } catch (Throwable th2) {
                    C4538a.m12229a(th2);
                }
                if (length >= 1048576 * iM12140H) {
                    C4510a.m12010b("rp once over limit : maxOnece : " + iM12140H + " : " + length);
                    break;
                }
                arrayList.add(Integer.valueOf(next.f12582a));
                arrayList2.add(new C4532b(jSONObject, next.f12591j, next.f12582a));
                i10 = length;
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList3 = new ArrayList();
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                C4532b c4532b = (C4532b) arrayList2.get(i11);
                if (c4532b != null) {
                    String strM12107c = c4532b.m12107c();
                    if (TextUtils.isEmpty(strM12107c)) {
                        jSONArray.put(c4532b.m12106b());
                        arrayList3.add(Integer.valueOf(c4532b.m12105a()));
                    } else {
                        if (map.containsKey(strM12107c)) {
                            JSONArray jSONArray2 = (JSONArray) map.get(strM12107c);
                            if (jSONArray2 == null) {
                                jSONArray2 = new JSONArray();
                            }
                            jSONArray2.put(c4532b.m12106b());
                            map.put(strM12107c, jSONArray2);
                        } else {
                            JSONArray jSONArray3 = new JSONArray();
                            jSONArray3.put(c4532b.m12106b());
                            map.put(strM12107c, jSONArray3);
                        }
                        ArrayList arrayList4 = (ArrayList) map2.get(strM12107c);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(Integer.valueOf(c4532b.m12105a()));
                        map2.put(strM12107c, arrayList4);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                if (this.f12600e.m12109a(jSONArray.toString(), null, "1")) {
                    C4530a.m12093a(this.f12599d).m12096a(arrayList3);
                } else {
                    f12596a = System.currentTimeMillis();
                    C4510a.m12010b("427 report fail,sFailTime = " + f12596a);
                }
            }
            if (map.size() > 0) {
                for (String str : map.keySet()) {
                    JSONArray jSONArray4 = (JSONArray) map.get(str);
                    if (jSONArray4 != null && jSONArray4.length() > 0) {
                        if (this.f12600e.m12109a(jSONArray4.toString(), str, "2")) {
                            C4530a.m12093a(this.f12599d).m12096a((List<Integer>) map2.get(str));
                        } else {
                            f12596a = System.currentTimeMillis();
                            C4510a.m12010b("441 report fail,sFailTime = " + f12596a);
                        }
                    }
                }
            }
            C4530a.m12093a(this.f12599d).m12094a();
            if (2 != i9) {
                this.f12598c.m12166d(i10 + j9);
            }
        } catch (Throwable th3) {
            C4538a.m12229a(th3);
        }
    }

    /* renamed from: b */
    public final boolean m12127b() {
        C4510a.m12010b("checkReportFail,sFailTime=" + f12596a);
        if (f12596a > 0) {
            if (System.currentTimeMillis() - f12596a < 300000) {
                C4510a.m12010b("checkReportFail:false");
                return false;
            }
            f12596a = 0L;
        }
        C4510a.m12010b("checkReportFail:true");
        return true;
    }

    /* renamed from: b */
    public final void m12126b(C4529a c4529a) {
        try {
            String strM12154b = this.f12598c.m12154b(c4529a.f12577e);
            C4531a c4531a = new C4531a();
            c4531a.f12583b = c4529a.f12577e;
            c4531a.f12588g = 0;
            c4531a.f12584c = 1;
            c4531a.f12586e = System.currentTimeMillis();
            c4531a.f12587f = 1;
            c4531a.f12585d = C4538a.m12220a(this.f12599d, c4529a, strM12154b, false).toString();
            C4530a.m12093a(this.f12599d).m12097a(c4531a);
            this.f12598c.m12151a(c4529a.f12577e, true);
            String strM12059a = C4522e.m12059a(C4538a.m12230b(this.f12599d).toString());
            if (C4530a.m12093a(this.f12599d).m12102b(strM12059a)) {
                c4531a.f12583b = "1067001";
                Context context = this.f12599d;
                c4531a.f12585d = C4538a.m12221a(context, c4529a.f12573a, c4529a.f12575c, "1067001", C4538a.m12230b(context).toString()).toString();
                C4530a.m12093a(this.f12599d).m12097a(c4531a);
                C4530a.m12093a(this.f12599d).m12098a(strM12059a);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: a */
    public final void m12122a(C4529a c4529a) {
        try {
            String strM12215a = C4538a.m12215a();
            if ("4.2.4".equals(this.f12598c.m12135C())) {
                C4510a.m12010b("same version=4.2.4");
                if (this.f12598c.m12164d(c4529a.f12576d).equals(strM12215a)) {
                    C4510a.m12010b("same version has reported!");
                    return;
                }
                C4510a.m12010b("same version new report");
            } else {
                C4510a.m12010b("new version set=4.2.4");
                this.f12598c.m12197n("4.2.4");
            }
            String strM12154b = this.f12598c.m12154b(c4529a.f12576d);
            C4531a c4531a = new C4531a();
            c4531a.f12583b = c4529a.f12576d;
            c4531a.f12588g = 0;
            c4531a.f12584c = 2;
            c4531a.f12586e = System.currentTimeMillis();
            c4531a.f12587f = 1;
            c4531a.f12590i = 5;
            c4531a.f12585d = C4538a.m12220a(this.f12599d, c4529a, strM12154b, true).toString();
            C4530a.m12093a(this.f12599d).m12097a(c4531a);
            String strM12059a = C4522e.m12059a(C4538a.m12230b(this.f12599d).toString());
            if (C4530a.m12093a(this.f12599d).m12102b(strM12059a)) {
                c4531a.f12583b = "1067001";
                c4531a.f12590i = 0;
                Context context = this.f12599d;
                c4531a.f12585d = C4538a.m12221a(context, c4529a.f12573a, c4529a.f12575c, "1067001", C4538a.m12230b(context).toString()).toString();
                C4530a.m12093a(this.f12599d).m12097a(c4531a);
                C4530a.m12093a(this.f12599d).m12098a(strM12059a);
            }
            this.f12598c.m12162c(c4529a.f12576d, strM12215a);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }
}
