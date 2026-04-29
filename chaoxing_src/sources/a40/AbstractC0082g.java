package a40;

import a40.InterfaceC0081f;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0082g implements InterfaceC0081f {

    /* renamed from: b */
    public final String f259b;

    /* renamed from: c */
    public final int f260c;

    /* renamed from: d */
    public final Map<String, String> f261d;

    /* renamed from: e */
    public int f262e = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.g$a */
    public static class a extends AbstractC0082g implements InterfaceC0081f.a {

        /* renamed from: f */
        public final a f263f;

        /* renamed from: g */
        public List<a> f264g;

        @Override // a40.InterfaceC0081f
        /* renamed from: g */
        public boolean mo304g() {
            return true;
        }

        @Override // a40.InterfaceC0081f
        public boolean isInline() {
            return false;
        }

        @NonNull
        /* renamed from: i */
        public static a m309i(@NonNull String str, int i11, @NonNull Map<String, String> map, @Nullable a aVar) {
            return new a(str, i11, map, aVar);
        }

        @NonNull
        /* renamed from: j */
        public static a m310j() {
            return new a("", 0, Collections.EMPTY_MAP, null);
        }

        @Override // a40.InterfaceC0081f.a
        @NonNull
        /* renamed from: b */
        public List<InterfaceC0081f.a> mo305b() {
            List<a> list = this.f264g;
            return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
        }

        @Override // a40.AbstractC0082g, a40.InterfaceC0081f
        @NonNull
        /* renamed from: c */
        public Map<String, String> mo302c() {
            return this.f261d;
        }

        @Override // a40.InterfaceC0081f
        @NonNull
        /* renamed from: d */
        public InterfaceC0081f.b mo303d() {
            throw new ClassCastException("Cannot cast Block instance to Inline");
        }

        @Override // a40.InterfaceC0081f.a
        @Nullable
        /* renamed from: e */
        public InterfaceC0081f.a mo306e() {
            return this.f263f;
        }

        @Override // a40.InterfaceC0081f.a
        /* renamed from: f */
        public boolean mo307f() {
            return this.f263f == null;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BlockImpl{name='");
            sb2.append(this.f259b);
            sb2.append('\'');
            sb2.append(", start=");
            sb2.append(this.f260c);
            sb2.append(", end=");
            sb2.append(this.f262e);
            sb2.append(", attributes=");
            sb2.append(this.f261d);
            sb2.append(", parent=");
            a aVar = this.f263f;
            sb2.append(aVar != null ? aVar.f259b : null);
            sb2.append(", children=");
            sb2.append(this.f264g);
            sb2.append('}');
            return sb2.toString();
        }

        public a(@NonNull String str, int i11, @NonNull Map<String, String> map, @Nullable a aVar) {
            super(str, i11, map);
            this.f263f = aVar;
        }

        @Override // a40.AbstractC0082g
        /* renamed from: h */
        public void mo308h(int i11) {
            if (!isClosed()) {
                this.f262e = i11;
                List<a> list = this.f264g;
                if (list != null) {
                    Iterator<a> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().mo308h(i11);
                    }
                }
            }
        }

        @Override // a40.InterfaceC0081f
        @NonNull
        /* renamed from: a */
        public InterfaceC0081f.a mo301a() {
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a40.g$b */
    public static class b extends AbstractC0082g implements InterfaceC0081f.b {
        @Override // a40.InterfaceC0081f
        /* renamed from: g */
        public boolean mo304g() {
            return false;
        }

        @Override // a40.InterfaceC0081f
        public boolean isInline() {
            return true;
        }

        @Override // a40.InterfaceC0081f
        @NonNull
        /* renamed from: a */
        public InterfaceC0081f.a mo301a() {
            throw new ClassCastException("Cannot cast Inline instance to Block");
        }

        public String toString() {
            return "InlineImpl{name='" + this.f259b + "', start=" + this.f260c + ", end=" + this.f262e + ", attributes=" + this.f261d + '}';
        }

        public b(@NonNull String str, int i11, @NonNull Map<String, String> map) {
            super(str, i11, map);
        }

        @Override // a40.AbstractC0082g
        /* renamed from: h */
        public void mo308h(int i11) {
            if (!isClosed()) {
                this.f262e = i11;
            }
        }

        @Override // a40.InterfaceC0081f
        @NonNull
        /* renamed from: d */
        public InterfaceC0081f.b mo303d() {
            return this;
        }
    }

    /* renamed from: h */
    public abstract void mo308h(int i11);

    @Override // a40.InterfaceC0081f
    @NonNull
    /* renamed from: c */
    public Map<String, String> mo302c() {
        return this.f261d;
    }

    @Override // a40.InterfaceC0081f
    public int end() {
        return this.f262e;
    }

    @Override // a40.InterfaceC0081f
    public boolean isClosed() {
        return this.f262e > -1;
    }

    @Override // a40.InterfaceC0081f
    public boolean isEmpty() {
        return this.f260c == this.f262e;
    }

    @Override // a40.InterfaceC0081f
    @NonNull
    public String name() {
        return this.f259b;
    }

    @Override // a40.InterfaceC0081f
    public int start() {
        return this.f260c;
    }

    public AbstractC0082g(@NonNull String str, int i11, @NonNull Map<String, String> map) {
        this.f259b = str;
        this.f260c = i11;
        this.f261d = map;
    }
}
