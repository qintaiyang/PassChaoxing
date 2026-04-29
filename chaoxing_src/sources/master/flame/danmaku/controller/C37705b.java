package master.flame.danmaku.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import l70.AbstractC37394d;
import l70.C37396f;
import l70.C37397g;
import l70.InterfaceC37403m;
import m70.C37691c;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import s70.C40025c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.controller.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37705b {

    /* renamed from: f */
    public static final int f138895f = 1;

    /* renamed from: g */
    public static final int f138896g = 2;

    /* renamed from: h */
    public static final int f138897h = 4;

    /* renamed from: i */
    public static final int f138898i = 8;

    /* renamed from: j */
    public static final int f138899j = 16;

    /* renamed from: k */
    public static final int f138900k = 32;

    /* renamed from: l */
    public static final int f138901l = 64;

    /* renamed from: m */
    public static final int f138902m = 128;

    /* renamed from: n */
    public static final int f138903n = 256;

    /* renamed from: o */
    public static final int f138904o = 512;

    /* renamed from: p */
    public static final String f138905p = "1010_Filter";

    /* renamed from: q */
    public static final String f138906q = "1011_Filter";

    /* renamed from: r */
    public static final String f138907r = "1012_Filter";

    /* renamed from: s */
    public static final String f138908s = "1013_Filter";

    /* renamed from: t */
    public static final String f138909t = "1014_Filter";

    /* renamed from: u */
    public static final String f138910u = "1015_Filter";

    /* renamed from: v */
    public static final String f138911v = "1016_Filter";

    /* renamed from: w */
    public static final String f138912w = "1017_Filter";

    /* renamed from: x */
    public static final String f138913x = "1018_Filter";

    /* renamed from: y */
    public static final String f138914y = "1019_Filter";

    /* renamed from: z */
    public static final String f138915z = "2000_Primary_Custom_Filter";

    /* renamed from: a */
    public final Exception f138916a = new Exception("not suuport this filter tag");

    /* renamed from: b */
    public final Map<String, e<?>> f138917b = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: c */
    public final Map<String, e<?>> f138918c = Collections.synchronizedSortedMap(new TreeMap());

    /* renamed from: d */
    public e<?>[] f138919d = new e[0];

    /* renamed from: e */
    public e<?>[] f138920e = new e[0];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$b */
    public static class b extends a<Void> {

        /* renamed from: a */
        public final InterfaceC37403m f138921a = new C37691c(4);

        /* renamed from: b */
        public final LinkedHashMap<String, AbstractC37394d> f138922b = new LinkedHashMap<>();

        /* renamed from: c */
        public final InterfaceC37403m f138923c = new C37691c(4);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.controller.b$b$a */
        public class a extends InterfaceC37403m.c<AbstractC37394d> {

            /* renamed from: e */
            public long f138924e = C40025c.m162717b();

            /* renamed from: f */
            public final /* synthetic */ long f138925f;

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                if (C40025c.m162717b() - this.f138924e > this.f138925f) {
                    return 1;
                }
                return abstractC37394d.m153653y() ? 2 : 1;
            }

            public a(long j11) {
                this.f138925f = j11;
            }
        }

        /* renamed from: c */
        public synchronized boolean m154957c(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11) {
            m154959e(this.f138921a, 2L);
            m154959e(this.f138923c, 2L);
            m154958d(this.f138922b, 3);
            if (this.f138921a.mo153676g(abstractC37394d) && !abstractC37394d.m153649u()) {
                return true;
            }
            if (this.f138923c.mo153676g(abstractC37394d)) {
                return false;
            }
            if (!this.f138922b.containsKey(abstractC37394d.f137998c)) {
                this.f138922b.put(String.valueOf(abstractC37394d.f137998c), abstractC37394d);
                this.f138923c.mo153671b(abstractC37394d);
                return false;
            }
            this.f138922b.put(String.valueOf(abstractC37394d.f137998c), abstractC37394d);
            this.f138921a.mo153670a(abstractC37394d);
            this.f138921a.mo153671b(abstractC37394d);
            return true;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public synchronized void reset() {
            this.f138923c.clear();
            this.f138921a.clear();
            this.f138922b.clear();
        }

        /* renamed from: e */
        public final void m154959e(InterfaceC37403m interfaceC37403m, long j11) {
            interfaceC37403m.mo153675f(new a(j11));
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean zM154957c = m154957c(abstractC37394d, i11, i12, c37396f, z11);
            if (zM154957c) {
                abstractC37394d.f137990G |= 128;
            }
            return zM154957c;
        }

        @Override // master.flame.danmaku.controller.C37705b.a, master.flame.danmaku.controller.C37705b.e
        public void clear() {
            reset();
        }

        /* renamed from: d */
        public final void m154958d(LinkedHashMap<String, AbstractC37394d> linkedHashMap, int i11) {
            Iterator<Map.Entry<String, AbstractC37394d>> it = linkedHashMap.entrySet().iterator();
            long jM162717b = C40025c.m162717b();
            while (it.hasNext()) {
                try {
                    if (it.next().getValue().m153653y()) {
                        it.remove();
                        if (C40025c.m162717b() - jM162717b > i11) {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    return;
                }
            }
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo154956b(Void r12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$d */
    public static class d extends a<Boolean> {

        /* renamed from: a */
        public Boolean f138928a = Boolean.FALSE;

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean z12 = this.f138928a.booleanValue() && abstractC37394d.f137987D;
            if (z12) {
                abstractC37394d.f137990G |= 64;
            }
            return z12;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo154956b(Boolean bool) {
            this.f138928a = bool;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public void reset() {
            this.f138928a = Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$e */
    public interface e<T> {
        /* renamed from: a */
        boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext);

        /* renamed from: b */
        void mo154956b(T t11);

        void clear();

        void reset();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$f */
    public static class f extends a<Map<Integer, Integer>> {

        /* renamed from: a */
        public Map<Integer, Integer> f138929a;

        @Override // master.flame.danmaku.controller.C37705b.e
        public void reset() {
            this.f138929a = null;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            Map<Integer, Integer> map = this.f138929a;
            boolean z12 = false;
            if (map != null) {
                Integer num = map.get(Integer.valueOf(abstractC37394d.mo153642n()));
                if (num != null && i11 >= num.intValue()) {
                    z12 = true;
                }
                if (z12) {
                    abstractC37394d.f137990G |= 256;
                }
            }
            return z12;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo154956b(Map<Integer, Integer> map) {
            this.f138929a = map;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$g */
    public static class g extends a<Map<Integer, Boolean>> {

        /* renamed from: a */
        public Map<Integer, Boolean> f138930a;

        @Override // master.flame.danmaku.controller.C37705b.e
        public void reset() {
            this.f138930a = null;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            Map<Integer, Boolean> map = this.f138930a;
            boolean z12 = false;
            if (map != null) {
                Boolean bool = map.get(Integer.valueOf(abstractC37394d.mo153642n()));
                if (bool != null && bool.booleanValue() && z11) {
                    z12 = true;
                }
                if (z12) {
                    abstractC37394d.f137990G |= 512;
                }
            }
            return z12;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo154956b(Map<Integer, Boolean> map) {
            this.f138930a = map;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$h */
    public static class h extends a<Integer> {

        /* renamed from: a */
        public int f138931a = -1;

        /* renamed from: b */
        public AbstractC37394d f138932b = null;

        /* renamed from: c */
        public float f138933c = 1.0f;

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public synchronized boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) throws Throwable {
            try {
                try {
                    boolean zM154966c = m154966c(abstractC37394d, i11, i12, c37396f, z11, danmakuContext);
                    if (zM154966c) {
                        abstractC37394d.f137990G |= 2;
                    }
                    return zM154966c;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public synchronized void reset() {
            this.f138932b = null;
        }

        /* renamed from: c */
        public final boolean m154966c(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            if (this.f138931a > 0 && abstractC37394d.mo153642n() == 1) {
                AbstractC37394d abstractC37394d2 = this.f138932b;
                if (abstractC37394d2 != null && !abstractC37394d2.m153653y()) {
                    long jM153630b = abstractC37394d.m153630b() - this.f138932b.m153630b();
                    C37397g c37397g = danmakuContext.f138984A.f138807f;
                    if ((jM153630b >= 0 && c37397g != null && jM153630b < c37397g.f138026c * this.f138933c) || i11 > this.f138931a) {
                        return true;
                    }
                    this.f138932b = abstractC37394d;
                    return false;
                }
                this.f138932b = abstractC37394d;
            }
            return false;
        }

        @Override // master.flame.danmaku.controller.C37705b.a, master.flame.danmaku.controller.C37705b.e
        public void clear() {
            reset();
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo154956b(Integer num) {
            reset();
            if (num != null && num.intValue() != this.f138931a) {
                int iIntValue = num.intValue() + (num.intValue() / 5);
                this.f138931a = iIntValue;
                this.f138933c = 1.0f / iIntValue;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$i */
    public static class i extends a<List<Integer>> {

        /* renamed from: a */
        public List<Integer> f138934a = new ArrayList();

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean z12 = (abstractC37394d == null || this.f138934a.contains(Integer.valueOf(abstractC37394d.f138002g))) ? false : true;
            if (z12) {
                abstractC37394d.f137990G |= 8;
            }
            return z12;
        }

        /* renamed from: c */
        public final void m154968c(Integer num) {
            if (this.f138934a.contains(num)) {
                return;
            }
            this.f138934a.add(num);
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public void reset() {
            this.f138934a.clear();
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo154956b(List<Integer> list) {
            reset();
            if (list != null) {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    m154968c(it.next());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$j */
    public static class j extends a<List<Integer>> {

        /* renamed from: a */
        public final List<Integer> f138935a = Collections.synchronizedList(new ArrayList());

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean z12 = abstractC37394d != null && this.f138935a.contains(Integer.valueOf(abstractC37394d.mo153642n()));
            if (z12) {
                abstractC37394d.f137990G = 1 | abstractC37394d.f137990G;
            }
            return z12;
        }

        /* renamed from: c */
        public void m154970c(Integer num) {
            if (this.f138935a.contains(num)) {
                this.f138935a.remove(num);
            }
        }

        /* renamed from: d */
        public void m154971d(Integer num) {
            if (this.f138935a.contains(num)) {
                return;
            }
            this.f138935a.add(num);
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public void reset() {
            this.f138935a.clear();
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo154956b(List<Integer> list) {
            reset();
            if (list != null) {
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    m154971d(it.next());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$k */
    public static abstract class k<T> extends a<List<T>> {

        /* renamed from: a */
        public List<T> f138936a = new ArrayList();

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public abstract boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext);

        /* renamed from: c */
        public final void m154973c(T t11) {
            if (this.f138936a.contains(t11)) {
                return;
            }
            this.f138936a.add(t11);
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public void reset() {
            this.f138936a.clear();
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo154956b(List<T> list) {
            reset();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m154973c(it.next());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$l */
    public static class l extends k<String> {
        @Override // master.flame.danmaku.controller.C37705b.k, master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean z12 = abstractC37394d != null && this.f138936a.contains(abstractC37394d.f137986C);
            if (z12) {
                abstractC37394d.f137990G |= 32;
            }
            return z12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$m */
    public static class m extends k<Integer> {
        @Override // master.flame.danmaku.controller.C37705b.k, master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean z12 = abstractC37394d != null && this.f138936a.contains(Integer.valueOf(abstractC37394d.f137985B));
            if (z12) {
                abstractC37394d.f137990G |= 16;
            }
            return z12;
        }
    }

    /* renamed from: d */
    public e<?> m154944d(String str) {
        return m154945e(str, true);
    }

    /* renamed from: f */
    public e<?> m154946f(String str) {
        return m154947g(str, true);
    }

    /* renamed from: g */
    public e<?> m154947g(String str, boolean z11) throws Exception {
        if (str == null) {
            m154951k();
            return null;
        }
        e<?> gVar = this.f138917b.get(str);
        if (gVar == null) {
            if (f138905p.equals(str)) {
                gVar = new j();
            } else if (f138906q.equals(str)) {
                gVar = new h();
            } else if (f138907r.equals(str)) {
                gVar = new c();
            } else if (f138908s.equals(str)) {
                gVar = new i();
            } else if (f138909t.equals(str)) {
                gVar = new m();
            } else if (f138910u.equals(str)) {
                gVar = new l();
            } else if (f138911v.equals(str)) {
                gVar = new d();
            } else if (f138912w.equals(str)) {
                gVar = new b();
            } else if (f138913x.equals(str)) {
                gVar = new f();
            } else if (f138914y.equals(str)) {
                gVar = new g();
            }
        }
        if (gVar == null) {
            m154951k();
            return null;
        }
        gVar.mo154956b(null);
        if (z11) {
            this.f138917b.put(str, gVar);
            this.f138919d = (e[]) this.f138917b.values().toArray(this.f138919d);
            return gVar;
        }
        this.f138918c.put(str, gVar);
        this.f138920e = (e[]) this.f138918c.values().toArray(this.f138920e);
        return gVar;
    }

    /* renamed from: l */
    public void m154952l(String str) {
        m154953m(str, true);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$c */
    public static class c extends a<Object> {

        /* renamed from: a */
        public long f138927a = 20;

        /* renamed from: c */
        private synchronized boolean m154962c(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11) {
            if (c37396f != null) {
                if (abstractC37394d.m153649u()) {
                    return C40025c.m162717b() - c37396f.f138022a >= this.f138927a;
                }
            }
            return false;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        public synchronized void reset() {
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: a */
        public boolean mo154955a(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
            boolean zM154962c = m154962c(abstractC37394d, i11, i12, c37396f, z11);
            if (zM154962c) {
                abstractC37394d.f137990G |= 4;
            }
            return zM154962c;
        }

        @Override // master.flame.danmaku.controller.C37705b.e
        /* renamed from: b */
        public void mo154956b(Object obj) {
            reset();
        }

        @Override // master.flame.danmaku.controller.C37705b.a, master.flame.danmaku.controller.C37705b.e
        public void clear() {
            reset();
        }
    }

    /* renamed from: a */
    public void m154941a() {
        for (e<?> eVar : this.f138919d) {
            if (eVar != null) {
                eVar.clear();
            }
        }
        for (e<?> eVar2 : this.f138920e) {
            if (eVar2 != null) {
                eVar2.clear();
            }
        }
    }

    /* renamed from: b */
    public void m154942b(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
        for (e<?> eVar : this.f138919d) {
            if (eVar != null) {
                boolean zMo154955a = eVar.mo154955a(abstractC37394d, i11, i12, c37396f, z11, danmakuContext);
                abstractC37394d.f137991H = danmakuContext.f139012y.f138035c;
                if (zMo154955a) {
                    return;
                }
            }
        }
    }

    /* renamed from: c */
    public boolean m154943c(AbstractC37394d abstractC37394d, int i11, int i12, C37396f c37396f, boolean z11, DanmakuContext danmakuContext) {
        for (e<?> eVar : this.f138920e) {
            if (eVar != null) {
                boolean zMo154955a = eVar.mo154955a(abstractC37394d, i11, i12, c37396f, z11, danmakuContext);
                abstractC37394d.f137991H = danmakuContext.f139012y.f138035c;
                if (zMo154955a) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public e<?> m154945e(String str, boolean z11) {
        e<?> eVar = (z11 ? this.f138917b : this.f138918c).get(str);
        return eVar == null ? m154947g(str, z11) : eVar;
    }

    /* renamed from: h */
    public void m154948h(a aVar) {
        this.f138917b.put("2000_Primary_Custom_Filter_" + aVar.hashCode(), aVar);
        this.f138919d = (e[]) this.f138917b.values().toArray(this.f138919d);
    }

    /* renamed from: j */
    public void m154950j() {
        for (e<?> eVar : this.f138919d) {
            if (eVar != null) {
                eVar.reset();
            }
        }
        for (e<?> eVar2 : this.f138920e) {
            if (eVar2 != null) {
                eVar2.reset();
            }
        }
    }

    /* renamed from: k */
    public final void m154951k() throws Exception {
        try {
            throw this.f138916a;
        } catch (Exception unused) {
        }
    }

    /* renamed from: m */
    public void m154953m(String str, boolean z11) {
        e<?> eVarRemove = (z11 ? this.f138917b : this.f138918c).remove(str);
        if (eVarRemove != null) {
            eVarRemove.clear();
            if (z11) {
                this.f138919d = (e[]) this.f138917b.values().toArray(this.f138919d);
            } else {
                this.f138920e = (e[]) this.f138918c.values().toArray(this.f138920e);
            }
        }
    }

    /* renamed from: n */
    public void m154954n(a aVar) {
        this.f138917b.remove("2000_Primary_Custom_Filter_" + aVar.hashCode());
        this.f138919d = (e[]) this.f138917b.values().toArray(this.f138919d);
    }

    /* renamed from: i */
    public void m154949i() {
        m154941a();
        this.f138917b.clear();
        this.f138919d = new e[0];
        this.f138918c.clear();
        this.f138920e = new e[0];
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.b$a */
    public static abstract class a<T> implements e<T> {
        @Override // master.flame.danmaku.controller.C37705b.e
        public void clear() {
        }
    }
}
