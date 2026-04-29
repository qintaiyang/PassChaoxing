package p982u9;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40486a {

    /* renamed from: a */
    public final Context f147784a;

    /* renamed from: b */
    public final String f147785b;

    /* renamed from: c */
    public final List<String> f147786c;

    /* renamed from: d */
    public final boolean f147787d;

    /* renamed from: e */
    public final c f147788e;

    /* renamed from: f */
    public boolean f147789f;

    /* renamed from: g */
    public final Map<AbstractRunnableC40487b, d> f147790g;

    /* renamed from: h */
    public AbstractRunnableC40487b f147791h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u9.a$b */
    public static class b {

        /* renamed from: a */
        public Context f147792a;

        /* renamed from: b */
        public String f147793b;

        /* renamed from: c */
        public List<String> f147794c = new ArrayList();

        /* renamed from: d */
        public boolean f147795d;

        /* renamed from: e */
        public c f147796e;

        /* renamed from: d */
        public b m164604d() {
            this.f147795d = true;
            return this;
        }

        /* renamed from: a */
        public b m164601a(String guide) {
            this.f147794c.add(guide);
            return this;
        }

        /* renamed from: b */
        public C40486a m164602b() {
            return new C40486a(this);
        }

        /* renamed from: c */
        public b m164603c(String page) {
            this.f147793b = page;
            return this;
        }

        /* renamed from: e */
        public b m164605e(c listener) {
            this.f147796e = listener;
            return this;
        }

        public b(Context context) {
            this.f147792a = context.getApplicationContext();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u9.a$c */
    public interface c {
        /* renamed from: a */
        void m164606a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u9.a$d */
    public interface d {
        /* renamed from: a */
        void m164607a(String guide);
    }

    /* renamed from: i */
    public void m164600i() {
        this.f147789f = true;
    }

    public C40486a(b builder) {
        ArrayList arrayList = new ArrayList();
        this.f147786c = arrayList;
        this.f147790g = new LinkedHashMap();
        this.f147784a = builder.f147792a;
        this.f147785b = builder.f147793b;
        arrayList.addAll(builder.f147794c);
        this.f147787d = builder.f147795d;
        this.f147788e = builder.f147796e;
    }

    /* renamed from: j */
    public static b m164591j(Context context) {
        return new b(context);
    }

    /* renamed from: a */
    public void m164592a(AbstractRunnableC40487b runnable, d listener) {
        if (this.f147787d) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.f147786c) {
                if (Objects.equals(str, runnable.guide)) {
                    linkedHashMap.put(runnable, listener);
                } else {
                    Iterator<Map.Entry<AbstractRunnableC40487b, d>> it = this.f147790g.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<AbstractRunnableC40487b, d> next = it.next();
                        if (Objects.equals(next.getKey().guide, str)) {
                            linkedHashMap.put(next.getKey(), next.getValue());
                            it.remove();
                        }
                    }
                }
            }
            this.f147790g.clear();
            this.f147790g.putAll(linkedHashMap);
        } else {
            this.f147790g.put(runnable, listener);
        }
        m164599h();
    }

    /* renamed from: b */
    public void m164593b() {
        AbstractRunnableC40487b abstractRunnableC40487b = this.f147791h;
        String str = abstractRunnableC40487b != null ? abstractRunnableC40487b.guide : null;
        if (str != null) {
            m164594c(str);
        }
    }

    /* renamed from: c */
    public void m164594c(String guide) {
        if (!this.f147786c.contains(guide)) {
            throw new RuntimeException(guide + " 引导不存在");
        }
        SharedPreferencesC32779b.m133260k(this.f147784a, this.f147785b).edit().putInt(guide, 1).apply();
        this.f147790g.remove(this.f147791h);
        this.f147791h = null;
        if (m164596e()) {
            m164599h();
            return;
        }
        c cVar = this.f147788e;
        if (cVar != null) {
            cVar.m164606a();
        }
    }

    /* renamed from: d */
    public final AbstractRunnableC40487b m164595d(String guide) {
        for (Map.Entry<AbstractRunnableC40487b, d> entry : this.f147790g.entrySet()) {
            if (Objects.equals(entry.getKey().guide, guide)) {
                return entry.getKey();
            }
        }
        return null;
    }

    /* renamed from: f */
    public boolean m164597f(String guide) {
        if (this.f147786c.contains(guide)) {
            return SharedPreferencesC32779b.m133260k(this.f147784a, this.f147785b).getInt(guide, 0) > 0;
        }
        throw new RuntimeException(guide + " 引导不存在");
    }

    /* renamed from: g */
    public String m164598g() {
        for (String str : this.f147786c) {
            if (SharedPreferencesC32779b.m133260k(this.f147784a, this.f147785b).getInt(str, 0) <= 0) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: h */
    public final void m164599h() {
        if (this.f147791h != null) {
            return;
        }
        boolean z11 = this.f147789f;
        if (this.f147787d) {
            Iterator<String> it = this.f147786c.iterator();
            while (it.hasNext()) {
                if (m164595d(it.next()) == null) {
                    z11 = false;
                }
            }
        }
        if (!z11 || this.f147790g.isEmpty()) {
            return;
        }
        AbstractRunnableC40487b key = this.f147790g.entrySet().iterator().next().getKey();
        this.f147791h = key;
        key.run();
    }

    /* renamed from: e */
    public boolean m164596e() {
        if (m164598g() != null) {
            return true;
        }
        return false;
    }
}
