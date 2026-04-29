package com.meizu.p350j0;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.meizu.p348i0.C28954b;
import com.meizu.p348i0.InterfaceC28953a;
import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29007e;
import com.meizu.p367t.AbstractC29028j;
import com.meizu.p367t.C29023e;
import com.meizu.p367t.C29025g;
import com.meizu.p367t.C29027i;
import com.meizu.p367t.C29029k;
import com.meizu.p367t.InterfaceC29019a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.j0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28957a {

    /* renamed from: a */
    private final String f108924a;

    /* renamed from: b */
    private final C29025g f108925b;

    /* renamed from: c */
    protected final Context f108926c;

    /* renamed from: d */
    private Uri.Builder f108927d;

    /* renamed from: e */
    private EnumC28960d f108928e;

    /* renamed from: f */
    private EnumC28958b f108929f;

    /* renamed from: g */
    private final SSLSocketFactory f108930g;

    /* renamed from: h */
    private final HostnameVerifier f108931h;

    /* renamed from: i */
    private String f108932i;

    /* renamed from: j */
    protected final int f108933j;

    /* renamed from: k */
    protected final int f108934k;

    /* renamed from: l */
    protected final int f108935l;

    /* renamed from: m */
    private final long f108936m;

    /* renamed from: n */
    private final long f108937n;

    /* renamed from: o */
    protected final TimeUnit f108938o;

    /* renamed from: p */
    private final InterfaceC29019a f108939p;

    /* renamed from: q */
    protected final AtomicBoolean f108940q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.j0.a$a */
    public static class a {

        /* renamed from: a */
        protected final String f108941a;

        /* renamed from: b */
        protected final Context f108942b;

        /* renamed from: k */
        protected SSLSocketFactory f108951k;

        /* renamed from: l */
        protected HostnameVerifier f108952l;

        /* renamed from: c */
        protected EnumC28960d f108943c = EnumC28960d.POST;

        /* renamed from: d */
        protected EnumC28958b f108944d = EnumC28958b.Single;

        /* renamed from: e */
        protected int f108945e = 5;

        /* renamed from: f */
        protected int f108946f = 250;

        /* renamed from: g */
        protected int f108947g = 5;

        /* renamed from: h */
        protected long f108948h = 40000;

        /* renamed from: i */
        protected long f108949i = 40000;

        /* renamed from: j */
        protected TimeUnit f108950j = TimeUnit.SECONDS;

        /* renamed from: m */
        protected InterfaceC29019a f108953m = new C29023e();

        /* renamed from: a */
        public a m115830a(int i11) {
            this.f108947g = i11;
            return this;
        }

        /* renamed from: a */
        public a m115831a(EnumC28958b enumC28958b) {
            this.f108944d = enumC28958b;
            return this;
        }

        /* renamed from: b */
        public a m115834b(int i11) {
            this.f108946f = i11;
            return this;
        }

        /* renamed from: c */
        public a m115835c(int i11) {
            this.f108945e = i11;
            return this;
        }

        public a(String str, Context context, Class<? extends AbstractC28957a> cls) {
            this.f108941a = str;
            this.f108942b = context;
        }

        /* renamed from: a */
        public a m115832a(InterfaceC28962f interfaceC28962f) {
            return this;
        }

        /* renamed from: a */
        public a m115833a(InterfaceC29019a interfaceC29019a) {
            if (interfaceC29019a != null) {
                this.f108953m = interfaceC29019a;
                C29005c.m116086c(a.class.getSimpleName(), "set new call " + interfaceC29019a, new Object[0]);
            }
            return this;
        }
    }

    /* renamed from: a */
    public int m115824a(C29027i c29027i) {
        C29029k c29029kMo116271a = null;
        try {
            try {
                C29005c.m116084a(this.f108924a, "Sending request: %s", c29027i);
                c29029kMo116271a = this.f108939p.mo116271a(c29027i);
                return c29029kMo116271a.m116385b();
            } catch (IOException e11) {
                C29005c.m116085b(this.f108924a, "Request sending failed: %s", Log.getStackTraceString(e11));
                m115823a(c29029kMo116271a);
                return -1;
            }
        } finally {
            m115823a(c29029kMo116271a);
        }
    }

    /* renamed from: a */
    public abstract void mo115826a(InterfaceC28953a interfaceC28953a, boolean z11);

    /* renamed from: b */
    public abstract void mo115828b();

    /* renamed from: a */
    private C29027i m115819a(InterfaceC28953a interfaceC28953a) {
        m115822a(interfaceC28953a, "");
        this.f108927d.clearQuery();
        HashMap map = (HashMap) interfaceC28953a.mo115807b();
        for (String str : map.keySet()) {
            this.f108927d.appendQueryParameter(str, (String) map.get(str));
        }
        return new C29027i.b().m116371a(this.f108927d.build().toString()).m116375b().m116374a();
    }

    /* renamed from: c */
    public String m115829c() {
        return this.f108927d.clearQuery().build().toString();
    }

    public AbstractC28957a(a aVar) {
        String simpleName = AbstractC28957a.class.getSimpleName();
        this.f108924a = simpleName;
        this.f108925b = C29025g.m116346a("application/json; charset=utf-8");
        this.f108940q = new AtomicBoolean(false);
        this.f108928e = aVar.f108943c;
        this.f108926c = aVar.f108942b;
        this.f108929f = aVar.f108944d;
        this.f108930g = aVar.f108951k;
        this.f108931h = aVar.f108952l;
        this.f108933j = aVar.f108945e;
        this.f108934k = aVar.f108947g;
        this.f108935l = aVar.f108946f;
        this.f108936m = aVar.f108948h;
        this.f108937n = aVar.f108949i;
        this.f108932i = aVar.f108941a;
        this.f108938o = aVar.f108950j;
        this.f108939p = aVar.f108953m;
        m115821a();
        C29005c.m116086c(simpleName, "Emitter created successfully!", new Object[0]);
    }

    /* renamed from: a */
    private C29027i m115820a(ArrayList<InterfaceC28953a> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<InterfaceC28953a> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().mo115807b());
        }
        C28954b c28954b = new C28954b("push_group_data", arrayList2);
        C29005c.m116084a(this.f108924a, "final SelfDescribingJson " + c28954b, new Object[0]);
        return new C29027i.b().m116371a(this.f108927d.build().toString()).m116378c(AbstractC29028j.m116381a(this.f108925b, c28954b.toString())).m116374a();
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: a */
    public LinkedList<C28961e> m115825a(C28959c c28959c) {
        int size = c28959c.m115838b().size();
        LinkedList<Long> linkedListM115837a = c28959c.m115837a();
        LinkedList<C28961e> linkedList = new LinkedList<>();
        long j11 = 22;
        boolean z11 = true;
        if (this.f108928e == EnumC28960d.GET) {
            for (int i11 = 0; i11 < size; i11++) {
                LinkedList linkedList2 = new LinkedList();
                linkedList2.add(linkedListM115837a.get(i11));
                InterfaceC28953a interfaceC28953a = c28959c.m115838b().get(i11);
                linkedList.add(new C28961e(interfaceC28953a.mo115805a() + 22 > this.f108936m, m115819a(interfaceC28953a), linkedList2));
            }
        } else {
            int iM115836a = 0;
            while (iM115836a < size) {
                LinkedList linkedList3 = new LinkedList();
                ArrayList<InterfaceC28953a> arrayList = new ArrayList<>();
                long j12 = 0;
                int i12 = iM115836a;
                ?? r82 = z11;
                while (i12 < this.f108929f.m115836a() + iM115836a && i12 < size) {
                    InterfaceC28953a interfaceC28953a2 = c28959c.m115838b().get(i12);
                    long jMo115805a = interfaceC28953a2.mo115805a();
                    long j13 = jMo115805a + j11;
                    if (jMo115805a + 110 > this.f108937n) {
                        ArrayList<InterfaceC28953a> arrayList2 = new ArrayList<>();
                        LinkedList linkedList4 = new LinkedList();
                        arrayList2.add(interfaceC28953a2);
                        linkedList4.add(linkedListM115837a.get(i12));
                        linkedList.add(new C28961e(r82, m115820a(arrayList2), linkedList4));
                    } else {
                        j12 += j13;
                        if (88 + j12 + (arrayList.size() - r82) > this.f108937n) {
                            linkedList.add(new C28961e(false, m115820a(arrayList), linkedList3));
                            ArrayList<InterfaceC28953a> arrayList3 = new ArrayList<>();
                            LinkedList linkedList5 = new LinkedList();
                            arrayList3.add(interfaceC28953a2);
                            linkedList5.add(linkedListM115837a.get(i12));
                            arrayList = arrayList3;
                            linkedList3 = linkedList5;
                            j12 = j13;
                        } else {
                            arrayList.add(interfaceC28953a2);
                            linkedList3.add(linkedListM115837a.get(i12));
                        }
                    }
                    i12++;
                    j11 = 22;
                    r82 = 1;
                }
                if (!arrayList.isEmpty()) {
                    linkedList.add(new C28961e(false, m115820a(arrayList), linkedList3));
                }
                iM115836a += this.f108929f.m115836a();
                j11 = 22;
                z11 = true;
            }
        }
        return linkedList;
    }

    /* renamed from: a */
    private void m115821a() {
        Uri.Builder builderBuildUpon = Uri.parse("https://" + this.f108932i).buildUpon();
        this.f108927d = builderBuildUpon;
        if (this.f108928e == EnumC28960d.GET) {
            builderBuildUpon.appendPath("i");
        } else {
            builderBuildUpon.appendEncodedPath("push_data_report/mobile");
        }
    }

    /* renamed from: a */
    private void m115822a(InterfaceC28953a interfaceC28953a, String str) {
        if ("".equals(str)) {
            str = C29007e.m116097b();
        }
        interfaceC28953a.mo115806a("stm", str);
    }

    /* renamed from: a */
    private void m115823a(C29029k c29029k) {
        if (c29029k != null) {
            try {
                if (c29029k.m116384a() != null) {
                    c29029k.m116384a().close();
                }
            } catch (Exception unused) {
                C29005c.m116084a(this.f108924a, "Unable to close source data", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public boolean m115827a(int i11) {
        return i11 >= 200 && i11 < 300;
    }
}
