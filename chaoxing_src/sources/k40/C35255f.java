package k40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k40.C35258i;
import m40.AbstractC37633c;
import m40.AbstractC37637g;
import m40.AbstractC37650t;
import m40.C37631a;
import m40.C37632b;
import m40.C37634d;
import m40.C37635e;
import m40.C37636f;
import m40.C37638h;
import m40.C37639i;
import m40.C37640j;
import m40.C37641k;
import m40.C37642l;
import m40.C37643m;
import m40.C37644n;
import m40.C37645o;
import m40.C37646p;
import m40.C37647q;
import m40.C37648r;
import m40.C37649s;
import m40.C37651u;
import m40.C37652v;
import m40.C37653w;
import m40.C37654x;
import m40.C37655y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k40.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35255f implements InterfaceC35254e {

    /* renamed from: b */
    public static final C35258i.a f133156b = new a();

    /* renamed from: a */
    public final Map<String, C35258i.a> f133157a = new HashMap(3);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k40.f$a */
    public class a implements C35258i.a {
        @Override // k40.C35258i.a
        @NonNull
        /* renamed from: a */
        public List<C35258i.f> mo140282a() {
            return null;
        }

        @Override // k40.C35258i.a
        @NonNull
        public String name() {
            return null;
        }
    }

    @Override // k40.InterfaceC35254e
    @NonNull
    /* renamed from: a */
    public Set<String> mo140283a() {
        HashSet hashSet = new HashSet(25);
        hashSet.add("brainfuck");
        hashSet.add("c");
        hashSet.add("clike");
        hashSet.add("clojure");
        hashSet.add("cpp");
        hashSet.add("csharp");
        hashSet.add("css");
        hashSet.add("css-extras");
        hashSet.add("dart");
        hashSet.add("git");
        hashSet.add("go");
        hashSet.add("groovy");
        hashSet.add("java");
        hashSet.add("javascript");
        hashSet.add("json");
        hashSet.add("kotlin");
        hashSet.add("latex");
        hashSet.add("makefile");
        hashSet.add("markdown");
        hashSet.add("markup");
        hashSet.add("python");
        hashSet.add("scala");
        hashSet.add("sql");
        hashSet.add("swift");
        hashSet.add("yaml");
        return hashSet;
    }

    @Override // k40.InterfaceC35254e
    @Nullable
    /* renamed from: b */
    public C35258i.a mo140284b(@NonNull C35258i c35258i, @NonNull String str) {
        String strM140286d = m140286d(str);
        C35258i.a aVar = this.f133157a.get(strM140286d);
        if (aVar != null) {
            if (f133156b == aVar) {
                return null;
            }
            return aVar;
        }
        C35258i.a aVarM140285c = m140285c(c35258i, strM140286d);
        if (aVarM140285c == null) {
            this.f133157a.put(strM140286d, f133156b);
            return aVarM140285c;
        }
        this.f133157a.put(strM140286d, aVarM140285c);
        m140287e(c35258i, strM140286d);
        return aVarM140285c;
    }

    @Nullable
    /* renamed from: c */
    public C35258i.a m140285c(@NonNull C35258i c35258i, @NonNull String str) {
        str.getClass();
        switch (str) {
            case "csharp":
                return C37636f.m154696a(c35258i);
            case "groovy":
                return C37642l.m154702a(c35258i);
            case "kotlin":
                return C37646p.m154706a(c35258i);
            case "css-extras":
                return C37638h.m154698a(c35258i);
            case "markup":
                return AbstractC37650t.m154711a(c35258i);
            case "python":
                return C37651u.m154712a(c35258i);
            case "brainfuck":
                return C37631a.m154691a(c35258i);
            case "c":
                return C37632b.m154692a(c35258i);
            case "go":
                return C37641k.m154701a(c35258i);
            case "cpp":
                return C37635e.m154695a(c35258i);
            case "css":
                return AbstractC37637g.m154697a(c35258i);
            case "git":
                return C37640j.m154700a(c35258i);
            case "sql":
                return C37653w.m154714a(c35258i);
            case "dart":
                return C37639i.m154699a(c35258i);
            case "java":
                return C37643m.m154703a(c35258i);
            case "json":
                return C37645o.m154705a(c35258i);
            case "yaml":
                return C37655y.m154716a(c35258i);
            case "makefile":
                return C37648r.m154708a(c35258i);
            case "clike":
                return AbstractC37633c.m154693a(c35258i);
            case "latex":
                return C37647q.m154707a(c35258i);
            case "scala":
                return C37652v.m154713a(c35258i);
            case "swift":
                return C37654x.m154715a(c35258i);
            case "javascript":
                return C37644n.m154704a(c35258i);
            case "markdown":
                return C37649s.m154710b(c35258i);
            case "clojure":
                return C37634d.m154694a(c35258i);
            default:
                return null;
        }
    }

    @NonNull
    /* renamed from: d */
    public String m140286d(@NonNull String str) {
        str.getClass();
        switch (str) {
            case "dotnet":
                return "csharp";
            case "mathml":
            case "svg":
            case "xml":
            case "html":
                return "markup";
            case "js":
                return "javascript";
            case "jsonp":
                return "json";
            default:
                return str;
        }
    }

    /* renamed from: e */
    public void m140287e(@NonNull C35258i c35258i, @NonNull String str) {
        str.getClass();
        if (!str.equals("markup")) {
            if (!str.equals("css")) {
                return;
            }
            c35258i.m140317a("css-extras");
        } else {
            c35258i.m140317a("css");
            c35258i.m140317a("javascript");
        }
    }
}
