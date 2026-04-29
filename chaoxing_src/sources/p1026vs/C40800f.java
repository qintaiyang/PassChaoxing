package p1026vs;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.screencast.websocket.core.C24802b;
import com.chaoxing.study.screencast.websocket.core.C24805e;
import com.chaoxing.study.screencast.websocket.core.InterfaceC24801a;
import com.chaoxing.study.screencast.websocket.core.InterfaceC24803c;
import com.chaoxing.study.screencast.websocket.core.InterfaceC24804d;
import com.chaoxing.study.screencast.websocket.stomp.heartbeat.C24808b;
import com.chaoxing.study.screencast.websocket.stomp.heartbeat.InterfaceC24807a;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34335c;
import io.reactivex.InterfaceC34343e;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.processors.BehaviorProcessor;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.C34864b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import o40.C38092b;
import p1097xs.C41470b;
import p1133ys.C41760a;
import p1133ys.C41761b;
import p1133ys.C41762c;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;
import r40.InterfaceC39443r;
import ws.InterfaceC41231a;
import ws.InterfaceC41232b;
import ws.InterfaceC41233c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vs.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40800f {

    /* renamed from: u */
    public static final String f148516u = "f";

    /* renamed from: v */
    public static final String f148517v = "1.1,1.0";

    /* renamed from: a */
    public String f148518a;

    /* renamed from: b */
    public long f148519b;

    /* renamed from: c */
    public long f148520c;

    /* renamed from: d */
    public List<C41761b> f148521d;

    /* renamed from: e */
    public int f148522e;

    /* renamed from: f */
    public long f148523f;

    /* renamed from: g */
    public int f148524g;

    /* renamed from: h */
    public InterfaceC24801a f148525h;

    /* renamed from: i */
    public PublishProcessor<C41762c> f148526i;

    /* renamed from: j */
    public AbstractC34821j<C41762c> f148527j;

    /* renamed from: k */
    public BehaviorProcessor<Boolean> f148528k;

    /* renamed from: l */
    public ConcurrentHashMap<String, AbstractC34821j<C41762c>> f148529l;

    /* renamed from: m */
    public ConcurrentHashMap<String, String> f148530m;

    /* renamed from: n */
    public C24808b f148531n;

    /* renamed from: o */
    public C41470b f148532o;

    /* renamed from: p */
    public C24805e f148533p;

    /* renamed from: q */
    public int f148534q;

    /* renamed from: r */
    public List<InterfaceC41233c> f148535r;

    /* renamed from: s */
    public Map<String, InterfaceC34340b> f148536s;

    /* renamed from: t */
    public Map<String, List<InterfaceC41232b>> f148537t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$a */
    public class a implements InterfaceC34343e {

        /* renamed from: a */
        public final /* synthetic */ String f148538a;

        public a(String str) {
            this.f148538a = str;
        }

        @Override // io.reactivex.InterfaceC34343e
        /* renamed from: a */
        public void mo137955a(InterfaceC34335c interfaceC34335c) throws Exception {
            try {
                if (C40800f.this.f148525h.mo101429a(this.f148538a)) {
                    interfaceC34335c.onComplete();
                } else {
                    interfaceC34335c.onError(new Exception("send message error"));
                }
            } catch (Exception e11) {
                interfaceC34335c.onError(e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$b */
    public class b implements InterfaceC39426a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC41231a f148540a;

        /* renamed from: b */
        public final /* synthetic */ C41762c f148541b;

        public b(InterfaceC41231a interfaceC41231a, C41762c c41762c) {
            this.f148540a = interfaceC41231a;
            this.f148541b = c41762c;
        }

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            InterfaceC41231a interfaceC41231a = this.f148540a;
            if (interfaceC41231a != null) {
                interfaceC41231a.m166744b(this.f148541b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$c */
    public class c implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC41231a f148543a;

        public c(InterfaceC41231a interfaceC41231a) {
            this.f148543a = interfaceC41231a;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            InterfaceC41231a interfaceC41231a = this.f148543a;
            if (interfaceC41231a != null) {
                interfaceC41231a.m166743a(th2.getMessage());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$d */
    public class d implements InterfaceC39443r<Boolean> {
        public d() {
        }

        @Override // r40.InterfaceC39443r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$e */
    public class e implements InterfaceC24807a {
        public e() {
        }

        @Override // com.chaoxing.study.screencast.websocket.stomp.heartbeat.InterfaceC24807a
        public void onTimeout() {
            C40800f.this.f148528k.onNext(Boolean.FALSE);
            C24805e c24805eM101449f = C24805e.m101449f("heartbeat timeout");
            C40800f.this.f148533p = c24805eM101449f;
            C40800f.this.m165698w(c24805eM101449f);
            if (C40800f.this.f148525h != null) {
                C40800f.this.f148525h.mo101432d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$f */
    public class f implements InterfaceC24803c {
        public f() {
        }

        @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24803c
        /* renamed from: a */
        public void mo101442a(C24805e c24805e) {
            C40800f.this.f148533p = c24805e;
            if (c24805e.m101454k()) {
                C40800f.this.m165698w(c24805e);
                return;
            }
            if (c24805e.m101453j()) {
                C40800f.this.m165687D();
            } else if (c24805e.m101455l() || c24805e.m101452i()) {
                C40800f.this.f148531n.m101465h();
                C40800f.this.f148528k.onNext(Boolean.FALSE);
                C40800f.this.m165698w(c24805e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$g */
    public class g implements InterfaceC24804d {
        public g() {
        }

        @Override // com.chaoxing.study.screencast.websocket.core.InterfaceC24804d
        /* renamed from: a */
        public void mo101443a(String str) {
            C41762c c41762cMo167859b = C40800f.this.f148532o.mo167860a().mo167859b(str);
            if (!C41760a.f151449j.m168868b().equals(c41762cMo167859b.m168872b().m168868b())) {
                if (C40800f.this.f148531n.m101459b(c41762cMo167859b)) {
                    C40800f.this.m165699x(c41762cMo167859b);
                    return;
                }
                return;
            }
            C40800f.this.f148528k.onNext(Boolean.TRUE);
            C40800f.this.m165698w(C24805e.m101445b());
            C41761b c41761bM168873c = c41762cMo167859b.m168873c(C41761b.f151457e);
            if (C40800f.this.f148531n.m101460c()) {
                C40800f.this.f148531n.m101465h();
            }
            C40800f.this.f148531n.m101462e(c41761bM168873c.m168870b());
            C40800f.this.f148531n.m101464g();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$h */
    public class h implements InterfaceC39443r<C41762c> {

        /* renamed from: a */
        public final /* synthetic */ String f148549a;

        @Override // r40.InterfaceC39443r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C41762c c41762c) throws Exception {
            C41761b c41761bM168873c;
            try {
                if (C41760a.f151450k.m168868b().equals(c41762c.m168872b().m168868b()) && (c41761bM168873c = c41762c.m168873c(C41761b.f151458f)) != null) {
                    if (this.f148549a.equals(c41761bM168873c.m168870b())) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            return false;
        }

        public h(String str) {
            this.f148549a = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$i */
    public class i implements InterfaceC39432g<C41762c> {

        /* renamed from: a */
        public final /* synthetic */ String f148551a;

        public i(String str) {
            this.f148551a = str;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C41762c c41762c) throws Exception {
            C40800f.this.m165700y(this.f148551a, c41762c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$j */
    public class j implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ String f148553a;

        public j(String str) {
            this.f148553a = str;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            C6335d.m22919d().mo22905d(C40800f.f148516u, "receive subscribe " + this.f148553a + " message error:" + th2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$k */
    public class k implements InterfaceC39426a {

        /* renamed from: a */
        public final /* synthetic */ String f148555a;

        public k(String str) {
            this.f148555a = str;
        }

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            C6335d.m22919d().mo22905d(C40800f.f148516u, "unSubscribe:" + this.f148555a + " success");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$l */
    public class l implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ String f148557a;

        public l(String str) {
            this.f148557a = str;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            C6335d.m22919d().mo22905d(C40800f.f148516u, "unSubscribe:" + this.f148557a + " error:" + th2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$m */
    public class m implements InterfaceC39426a {

        /* renamed from: a */
        public final /* synthetic */ String f148559a;

        public m(String str) {
            this.f148559a = str;
        }

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            C40800f.this.f148529l.remove(this.f148559a);
            C40800f.this.f148530m.remove(this.f148559a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vs.f$n */
    public static class n {

        /* renamed from: a */
        public String f148561a = "";

        /* renamed from: b */
        public long f148562b;

        /* renamed from: c */
        public long f148563c;

        /* renamed from: d */
        public List<C41761b> f148564d;

        /* renamed from: e */
        public int f148565e;

        /* renamed from: f */
        public long f148566f;

        /* renamed from: g */
        public int f148567g;

        /* renamed from: h */
        public C40800f m165715h() {
            return new C40800f(this, null);
        }

        /* renamed from: i */
        public n m165716i(List<C41761b> list) {
            this.f148564d = list;
            return this;
        }

        /* renamed from: j */
        public n m165717j(long j11) {
            this.f148562b = j11;
            return this;
        }

        /* renamed from: k */
        public n m165718k(String str) {
            this.f148561a = str;
            return this;
        }

        /* renamed from: l */
        public n m165719l(long j11) {
            this.f148563c = j11;
            return this;
        }

        /* renamed from: m */
        public n m165720m(int i11) {
            this.f148565e = i11;
            return this;
        }

        /* renamed from: n */
        public n m165721n(long j11) {
            this.f148566f = j11;
            return this;
        }

        /* renamed from: o */
        public n m165722o(int i11) {
            this.f148567g = i11;
            return this;
        }
    }

    public /* synthetic */ C40800f(n nVar, e eVar) {
        this(nVar);
    }

    /* renamed from: G */
    public synchronized void m165690G(String str, InterfaceC41232b interfaceC41232b) {
        if (interfaceC41232b == null) {
            return;
        }
        try {
            List<InterfaceC41232b> arrayList = this.f148537t.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f148537t.put(str, arrayList);
            }
            if (!arrayList.contains(interfaceC41232b)) {
                arrayList.add(interfaceC41232b);
            }
            InterfaceC34340b interfaceC34340b = this.f148536s.get(str);
            if (interfaceC34340b == null || interfaceC34340b.isDisposed()) {
                this.f148536s.put(str, m165697v(str).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new i(str), new j(str)));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: I */
    public synchronized void m165692I(String str, InterfaceC41232b interfaceC41232b) {
        try {
            List<InterfaceC41232b> list = this.f148537t.get(str);
            if (list != null) {
                list.remove(interfaceC41232b);
                if (list.isEmpty()) {
                    InterfaceC34340b interfaceC34340b = this.f148536s.get(str);
                    if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
                        interfaceC34340b.dispose();
                    }
                    this.f148536s.remove(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public synchronized void m165695t() {
        try {
            if (this.f148528k.m138607o().booleanValue()) {
                this.f148531n.m101465h();
                this.f148525h.close();
            }
            this.f148537t.clear();
            Iterator<String> it = this.f148536s.keySet().iterator();
            while (it.hasNext()) {
                InterfaceC34340b interfaceC34340b = this.f148536s.get(it.next());
                if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
                    interfaceC34340b.dispose();
                }
            }
            this.f148536s.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C40800f(n nVar) {
        this.f148535r = new ArrayList();
        this.f148536s = new HashMap();
        this.f148537t = new HashMap();
        this.f148518a = nVar.f148561a;
        this.f148519b = nVar.f148562b;
        this.f148520c = nVar.f148563c;
        this.f148521d = nVar.f148564d;
        this.f148522e = nVar.f148565e;
        this.f148523f = nVar.f148566f;
        this.f148524g = nVar.f148567g == 0 ? 3 : nVar.f148567g;
        m165684A();
    }

    /* renamed from: A */
    public final void m165684A() {
        TreeMap treeMap = new TreeMap();
        List<C41761b> list = this.f148521d;
        if (list != null) {
            for (C41761b c41761b : list) {
                treeMap.put(c41761b.m168869a(), c41761b.m168870b());
            }
        }
        this.f148525h = new C24802b(this.f148518a, this.f148519b, this.f148522e, this.f148523f, treeMap);
        this.f148529l = new ConcurrentHashMap<>();
        this.f148530m = new ConcurrentHashMap<>();
        PublishProcessor<C41762c> publishProcessorM138626m = PublishProcessor.m138626m();
        this.f148526i = publishProcessorM138626m;
        this.f148527j = publishProcessorM138626m.onBackpressureBuffer().share();
        this.f148528k = BehaviorProcessor.m138605n(Boolean.FALSE);
        this.f148532o = C41470b.m167862c();
        this.f148531n = new C24808b(this.f148525h);
        this.f148533p = C24805e.m101448e();
        m165685B();
    }

    /* renamed from: B */
    public final void m165685B() {
        this.f148531n.m101463f(new e());
        this.f148525h.mo101431c(new f());
        this.f148525h.mo101433e(new g());
    }

    /* renamed from: C */
    public void m165686C(InterfaceC41233c interfaceC41233c) {
        if (interfaceC41233c != null) {
            this.f148535r.remove(interfaceC41233c);
        }
    }

    /* renamed from: D */
    public final void m165687D() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C41761b("version", f148517v));
        arrayList.add(new C41761b(C41761b.f151457e, this.f148520c + "," + this.f148520c));
        m165688E(new C41762c(C41760a.f151448i, arrayList)).m137875H0(new InterfaceC39426a() { // from class: vs.a
            @Override // r40.InterfaceC39426a
            public final void run() {
                C6335d.m22919d().mo22905d(C40800f.f148516u, "send connect message success");
            }
        }, new InterfaceC39432g() { // from class: vs.b
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C40800f.m165670d(this.f148510a, (Throwable) obj);
            }
        });
    }

    /* renamed from: E */
    public AbstractC34329a m165688E(C41762c c41762c) {
        String strMo167859b = this.f148532o.mo167861b().mo167859b(c41762c);
        C6335d.m22919d().mo22905d(f148516u + " send message:", strMo167859b);
        return AbstractC34329a.m137860z(new a(strMo167859b));
    }

    /* renamed from: F */
    public void m165689F(C41762c c41762c, InterfaceC41231a interfaceC41231a) {
        String strMo167859b = this.f148532o.mo167861b().mo167859b(c41762c);
        C6335d.m22919d().mo22905d(f148516u + " send message:", strMo167859b);
        m165688E(c41762c).m137875H0(new b(interfaceC41231a, c41762c), new c(interfaceC41231a));
    }

    /* renamed from: H */
    public final void m165691H(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C41761b("id", this.f148530m.get(str)));
        arrayList.add(new C41761b(C41761b.f151458f, str));
        m165688E(new C41762c(C41760a.f151443d, arrayList)).m137865C0(m165694s()).m137874H(new m(str)).m137875H0(new k(str), new l(str));
    }

    /* renamed from: r */
    public void m165693r(InterfaceC41233c interfaceC41233c) {
        if (interfaceC41233c == null || this.f148535r.contains(interfaceC41233c)) {
            return;
        }
        this.f148535r.add(interfaceC41233c);
    }

    /* renamed from: s */
    public final AbstractC34329a m165694s() {
        return this.f148528k.filter(new d()).firstElement().ignoreElement();
    }

    /* renamed from: u */
    public void m165696u() {
        if (this.f148533p.m101455l() || this.f148533p.m101452i()) {
            this.f148525h.connect();
        }
    }

    /* renamed from: v */
    public final AbstractC34821j<C41762c> m165697v(final String str) {
        if (this.f148529l.containsKey(str)) {
            return this.f148529l.get(str);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sub-");
        int i11 = this.f148534q;
        this.f148534q = i11 + 1;
        sb2.append(i11);
        String string = sb2.toString();
        this.f148530m.put(str, string);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C41761b("id", string));
        arrayList.add(new C41761b(C41761b.f151458f, str));
        AbstractC34821j<C41762c> abstractC34821jDoFinally = m165688E(new C41762c(C41760a.f151442c, arrayList)).m137931y0(this.f148524g, new InterfaceC39443r() { // from class: vs.c
            @Override // r40.InterfaceC39443r
            public final boolean test(Object obj) {
                return C40800f.m165668b(this.f148511a, str, (Throwable) obj);
            }
        }).m137865C0(m165694s()).m137907i(m165701z(str)).retry(new InterfaceC39443r() { // from class: vs.d
            @Override // r40.InterfaceC39443r
            public final boolean test(Object obj) {
                return C40800f.m165667a(str, (Throwable) obj);
            }
        }).doFinally(new InterfaceC39426a() { // from class: vs.e
            @Override // r40.InterfaceC39426a
            public final void run() {
                this.f148514a.m165691H(str);
            }
        });
        this.f148529l.put(str, abstractC34821jDoFinally);
        return abstractC34821jDoFinally;
    }

    /* renamed from: w */
    public final void m165698w(C24805e c24805e) {
        if (this.f148535r.isEmpty()) {
            return;
        }
        Iterator<InterfaceC41233c> it = this.f148535r.iterator();
        while (it.hasNext()) {
            it.next().mo101305a(c24805e);
        }
    }

    /* renamed from: x */
    public final void m165699x(C41762c c41762c) {
        this.f148526i.onNext(c41762c);
    }

    /* renamed from: y */
    public final void m165700y(String str, C41762c c41762c) {
        List<InterfaceC41232b> list = this.f148537t.get(str);
        if (list != null) {
            Iterator<InterfaceC41232b> it = list.iterator();
            while (it.hasNext()) {
                it.next().mo101275a(c41762c);
            }
        }
    }

    /* renamed from: z */
    public final AbstractC34821j<C41762c> m165701z(String str) {
        return this.f148527j.filter(new h(str));
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m165667a(String str, Throwable th2) {
        C6335d.m22919d().mo22905d(f148516u, "receive subscribe " + str + " message error:" + th2.getMessage());
        return true;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m165668b(C40800f c40800f, String str, Throwable th2) {
        c40800f.getClass();
        C6335d.m22919d().mo22905d(f148516u, "subscribe " + str + " error:" + th2.getMessage());
        return c40800f.f148528k.m138607o().booleanValue();
    }

    /* renamed from: d */
    public static /* synthetic */ void m165670d(C40800f c40800f, Throwable th2) {
        c40800f.getClass();
        C6335d.m22919d().mo22905d(f148516u, "send connect message error");
        c40800f.f148528k.onNext(Boolean.FALSE);
        c40800f.m165698w(C24805e.m101449f(th2.getMessage()));
    }
}
