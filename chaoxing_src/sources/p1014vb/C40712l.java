package p1014vb;

import java.util.Hashtable;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40712l {

    /* renamed from: a */
    public String f148328a = "";

    /* renamed from: b */
    public String f148329b = "";

    /* renamed from: c */
    public String f148330c = "";

    /* renamed from: d */
    public String f148331d = "";

    /* renamed from: e */
    public String f148332e = "";

    /* renamed from: f */
    public String f148333f = "";

    /* renamed from: k */
    public boolean f148338k = true;

    /* renamed from: l */
    public int f148339l = 0;

    /* renamed from: m */
    public boolean f148340m = false;

    /* renamed from: g */
    public Hashtable<String, C40708h> f148334g = new Hashtable<>();

    /* renamed from: h */
    public Hashtable<String, C40707g> f148335h = new Hashtable<>();

    /* renamed from: i */
    public TreeMap<Integer, C40701a> f148336i = new TreeMap<>();

    /* renamed from: j */
    public String f148337j = "List of non fatal errors produced during parsing:\n\n";

    /* renamed from: a */
    public void m165569a() {
        Hashtable<String, C40708h> hashtable = new Hashtable<>();
        for (C40701a c40701a : this.f148336i.values()) {
            C40708h c40708h = c40701a.f148307a;
            if (c40708h != null) {
                String str = c40708h.f148313a;
                if (!hashtable.containsKey(str)) {
                    hashtable.put(str, c40701a.f148307a);
                }
            }
        }
        this.f148334g = hashtable;
    }

    /* renamed from: b */
    public String[] m165570b() {
        return new C40702b().mo165543b(this);
    }

    /* renamed from: c */
    public String[] m165571c() {
        return new C40703c().mo165543b(this);
    }

    /* renamed from: d */
    public String[] m165572d() {
        return new C40704d().mo165543b(this);
    }

    /* renamed from: e */
    public byte[] m165573e() {
        return new C40705e().mo165543b(this);
    }

    /* renamed from: f */
    public String[] m165574f() {
        return new C40706f().mo165543b(this);
    }
}
