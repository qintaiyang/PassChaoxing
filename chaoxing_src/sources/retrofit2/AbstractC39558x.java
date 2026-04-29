package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39558x<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$a */
    public class a extends AbstractC39558x<Iterable<T>> {
        public a() {
        }

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC39558x.this.mo160505a(c39529c0, it.next());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$b */
    public class b extends AbstractC39558x<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i11 = 0; i11 < length; i11++) {
                AbstractC39558x.this.mo160505a(c39529c0, Array.get(obj, i11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$d */
    public static final class d<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final String f143517a;

        /* renamed from: b */
        public final InterfaceC39540i<T, String> f143518b;

        /* renamed from: c */
        public final boolean f143519c;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) throws IOException {
            String strMo19124b;
            if (t11 == null || (strMo19124b = this.f143518b.mo19124b(t11)) == null) {
                return;
            }
            c39529c0.m160381a(this.f143517a, strMo19124b, this.f143519c);
        }

        public d(String str, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f143517a = str;
            this.f143518b = interfaceC39540i;
            this.f143519c = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$f */
    public static final class f<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final String f143524a;

        /* renamed from: b */
        public final InterfaceC39540i<T, String> f143525b;

        /* renamed from: c */
        public final boolean f143526c;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) throws IOException {
            String strMo19124b;
            if (t11 == null || (strMo19124b = this.f143525b.mo19124b(t11)) == null) {
                return;
            }
            c39529c0.m160382b(this.f143524a, strMo19124b, this.f143526c);
        }

        public f(String str, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f143524a = str;
            this.f143525b = interfaceC39540i;
            this.f143526c = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$h */
    public static final class h extends AbstractC39558x<Headers> {

        /* renamed from: a */
        public final Method f143531a;

        /* renamed from: b */
        public final int f143532b;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable Headers headers) {
            if (headers == null) {
                throw C39543j0.m160474p(this.f143531a, this.f143532b, "Headers parameter must not be null.", new Object[0]);
            }
            c39529c0.m160383c(headers);
        }

        public h(Method method, int i11) {
            this.f143531a = method;
            this.f143532b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$i */
    public static final class i<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final Method f143533a;

        /* renamed from: b */
        public final int f143534b;

        /* renamed from: c */
        public final Headers f143535c;

        /* renamed from: d */
        public final InterfaceC39540i<T, RequestBody> f143536d;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) {
            if (t11 == null) {
                return;
            }
            try {
                c39529c0.m160384d(this.f143535c, this.f143536d.mo19124b(t11));
            } catch (IOException e11) {
                throw C39543j0.m160474p(this.f143533a, this.f143534b, "Unable to convert " + t11 + " to RequestBody", e11);
            }
        }

        public i(Method method, int i11, Headers headers, InterfaceC39540i<T, RequestBody> interfaceC39540i) {
            this.f143533a = method;
            this.f143534b = i11;
            this.f143535c = headers;
            this.f143536d = interfaceC39540i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$k */
    public static final class k<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final Method f143541a;

        /* renamed from: b */
        public final int f143542b;

        /* renamed from: c */
        public final String f143543c;

        /* renamed from: d */
        public final InterfaceC39540i<T, String> f143544d;

        /* renamed from: e */
        public final boolean f143545e;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) throws IOException {
            if (t11 != null) {
                c39529c0.m160386f(this.f143543c, this.f143544d.mo19124b(t11), this.f143545e);
                return;
            }
            throw C39543j0.m160474p(this.f143541a, this.f143542b, "Path parameter \"" + this.f143543c + "\" value must not be null.", new Object[0]);
        }

        public k(Method method, int i11, String str, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            this.f143541a = method;
            this.f143542b = i11;
            Objects.requireNonNull(str, "name == null");
            this.f143543c = str;
            this.f143544d = interfaceC39540i;
            this.f143545e = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$l */
    public static final class l<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final String f143546a;

        /* renamed from: b */
        public final InterfaceC39540i<T, String> f143547b;

        /* renamed from: c */
        public final boolean f143548c;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) throws IOException {
            String strMo19124b;
            if (t11 == null || (strMo19124b = this.f143547b.mo19124b(t11)) == null) {
                return;
            }
            c39529c0.m160387g(this.f143546a, strMo19124b, this.f143548c);
        }

        public l(String str, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            Objects.requireNonNull(str, "name == null");
            this.f143546a = str;
            this.f143547b = interfaceC39540i;
            this.f143548c = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$n */
    public static final class n<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final InterfaceC39540i<T, String> f143553a;

        /* renamed from: b */
        public final boolean f143554b;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) throws IOException {
            if (t11 == null) {
                return;
            }
            c39529c0.m160387g(this.f143553a.mo19124b(t11), null, this.f143554b);
        }

        public n(InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            this.f143553a = interfaceC39540i;
            this.f143554b = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$o */
    public static final class o extends AbstractC39558x<MultipartBody.Part> {

        /* renamed from: a */
        public static final o f143555a = new o();

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable MultipartBody.Part part) {
            if (part != null) {
                c39529c0.m160385e(part);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$p */
    public static final class p extends AbstractC39558x<Object> {

        /* renamed from: a */
        public final Method f143556a;

        /* renamed from: b */
        public final int f143557b;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable Object obj) {
            if (obj == null) {
                throw C39543j0.m160474p(this.f143556a, this.f143557b, "@Url parameter is null.", new Object[0]);
            }
            c39529c0.m160391m(obj);
        }

        public p(Method method, int i11) {
            this.f143556a = method;
            this.f143557b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$q */
    public static final class q<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final Class<T> f143558a;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) {
            c39529c0.m160388h(this.f143558a, t11);
        }

        public q(Class<T> cls) {
            this.f143558a = cls;
        }
    }

    /* renamed from: a */
    public abstract void mo160505a(C39529c0 c39529c0, @Nullable T t11) throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$c */
    public static final class c<T> extends AbstractC39558x<T> {

        /* renamed from: a */
        public final Method f143514a;

        /* renamed from: b */
        public final int f143515b;

        /* renamed from: c */
        public final InterfaceC39540i<T, RequestBody> f143516c;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: a */
        public void mo160505a(C39529c0 c39529c0, @Nullable T t11) {
            if (t11 == null) {
                throw C39543j0.m160474p(this.f143514a, this.f143515b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c39529c0.m160390l(this.f143516c.mo19124b(t11));
            } catch (IOException e11) {
                throw C39543j0.m160475q(this.f143514a, e11, this.f143515b, "Unable to convert " + t11 + " to RequestBody", new Object[0]);
            }
        }

        public c(Method method, int i11, InterfaceC39540i<T, RequestBody> interfaceC39540i) {
            this.f143514a = method;
            this.f143515b = i11;
            this.f143516c = interfaceC39540i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$e */
    public static final class e<T> extends AbstractC39558x<Map<String, T>> {

        /* renamed from: a */
        public final Method f143520a;

        /* renamed from: b */
        public final int f143521b;

        /* renamed from: c */
        public final InterfaceC39540i<T, String> f143522c;

        /* renamed from: d */
        public final boolean f143523d;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C39543j0.m160474p(this.f143520a, this.f143521b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C39543j0.m160474p(this.f143520a, this.f143521b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C39543j0.m160474p(this.f143520a, this.f143521b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strMo19124b = this.f143522c.mo19124b(value);
                if (strMo19124b == null) {
                    throw C39543j0.m160474p(this.f143520a, this.f143521b, "Field map value '" + value + "' converted to null by " + this.f143522c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c39529c0.m160381a(key, strMo19124b, this.f143523d);
            }
        }

        public e(Method method, int i11, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            this.f143520a = method;
            this.f143521b = i11;
            this.f143522c = interfaceC39540i;
            this.f143523d = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$g */
    public static final class g<T> extends AbstractC39558x<Map<String, T>> {

        /* renamed from: a */
        public final Method f143527a;

        /* renamed from: b */
        public final int f143528b;

        /* renamed from: c */
        public final InterfaceC39540i<T, String> f143529c;

        /* renamed from: d */
        public final boolean f143530d;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C39543j0.m160474p(this.f143527a, this.f143528b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C39543j0.m160474p(this.f143527a, this.f143528b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C39543j0.m160474p(this.f143527a, this.f143528b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                c39529c0.m160382b(key, this.f143529c.mo19124b(value), this.f143530d);
            }
        }

        public g(Method method, int i11, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            this.f143527a = method;
            this.f143528b = i11;
            this.f143529c = interfaceC39540i;
            this.f143530d = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$j */
    public static final class j<T> extends AbstractC39558x<Map<String, T>> {

        /* renamed from: a */
        public final Method f143537a;

        /* renamed from: b */
        public final int f143538b;

        /* renamed from: c */
        public final InterfaceC39540i<T, RequestBody> f143539c;

        /* renamed from: d */
        public final String f143540d;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C39543j0.m160474p(this.f143537a, this.f143538b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C39543j0.m160474p(this.f143537a, this.f143538b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C39543j0.m160474p(this.f143537a, this.f143538b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                c39529c0.m160384d(Headers.m157125of("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f143540d), this.f143539c.mo19124b(value));
            }
        }

        public j(Method method, int i11, InterfaceC39540i<T, RequestBody> interfaceC39540i, String str) {
            this.f143537a = method;
            this.f143538b = i11;
            this.f143539c = interfaceC39540i;
            this.f143540d = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$m */
    public static final class m<T> extends AbstractC39558x<Map<String, T>> {

        /* renamed from: a */
        public final Method f143549a;

        /* renamed from: b */
        public final int f143550b;

        /* renamed from: c */
        public final InterfaceC39540i<T, String> f143551c;

        /* renamed from: d */
        public final boolean f143552d;

        @Override // retrofit2.AbstractC39558x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo160505a(C39529c0 c39529c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C39543j0.m160474p(this.f143549a, this.f143550b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C39543j0.m160474p(this.f143549a, this.f143550b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C39543j0.m160474p(this.f143549a, this.f143550b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strMo19124b = this.f143551c.mo19124b(value);
                if (strMo19124b == null) {
                    throw C39543j0.m160474p(this.f143549a, this.f143550b, "Query map value '" + value + "' converted to null by " + this.f143551c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c39529c0.m160387g(key, strMo19124b, this.f143552d);
            }
        }

        public m(Method method, int i11, InterfaceC39540i<T, String> interfaceC39540i, boolean z11) {
            this.f143549a = method;
            this.f143550b = i11;
            this.f143551c = interfaceC39540i;
            this.f143552d = z11;
        }
    }

    /* renamed from: b */
    public final AbstractC39558x<Object> m160506b() {
        return new b();
    }

    /* renamed from: c */
    public final AbstractC39558x<Iterable<T>> m160507c() {
        return new a();
    }
}
