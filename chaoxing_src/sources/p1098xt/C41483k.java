package p1098xt;

import java.util.Hashtable;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41483k {

    /* renamed from: a */
    public String f150807a = "";

    /* renamed from: b */
    public String f150808b = "";

    /* renamed from: c */
    public String f150809c = "";

    /* renamed from: d */
    public String f150810d = "";

    /* renamed from: e */
    public String f150811e = "";

    /* renamed from: f */
    public String f150812f = "";

    /* renamed from: k */
    public boolean f150817k = true;

    /* renamed from: l */
    public int f150818l = 0;

    /* renamed from: m */
    public boolean f150819m = false;

    /* renamed from: g */
    public Hashtable<String, C41480h> f150813g = new Hashtable<>();

    /* renamed from: h */
    public Hashtable<String, C41479g> f150814h = new Hashtable<>();

    /* renamed from: i */
    public TreeMap<Integer, C41473a> f150815i = new TreeMap<>();

    /* renamed from: j */
    public String f150816j = "List of non fatal errors produced during parsing:\n\n";

    /* renamed from: a */
    public void m167891a() {
        Hashtable<String, C41480h> hashtable = new Hashtable<>();
        for (C41473a c41473a : this.f150815i.values()) {
            C41480h c41480h = c41473a.f150791a;
            if (c41480h != null) {
                String str = c41480h.f150797a;
                if (!hashtable.containsKey(str)) {
                    hashtable.put(str, c41473a.f150791a);
                }
            }
        }
        this.f150813g = hashtable;
    }

    /* renamed from: b */
    public String[] m167892b() {
        return new C41474b().mo167866b(this);
    }

    /* renamed from: c */
    public String[] m167893c() {
        return new C41475c().mo167866b(this);
    }

    /* renamed from: d */
    public String[] m167894d() {
        return new C41476d().mo167866b(this);
    }

    /* renamed from: e */
    public byte[] m167895e() {
        return new C41477e().mo167866b(this);
    }

    /* renamed from: f */
    public String[] m167896f() {
        return new C41478f().mo167866b(this);
    }
}
