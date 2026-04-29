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
public abstract class AbstractC6832x<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$a */
    public class a extends AbstractC6832x<Iterable<T>> {
        public a() {
        }

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                AbstractC6832x.this.mo22375a(c6803c0, it.next());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$b */
    public class b extends AbstractC6832x<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable Object obj) throws IOException {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i9 = 0; i9 < length; i9++) {
                AbstractC6832x.this.mo22375a(c6803c0, Array.get(obj, i9));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$d */
    public static final class d<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final String f20531a;

        /* renamed from: b */
        public final InterfaceC6814i<T, String> f20532b;

        /* renamed from: c */
        public final boolean f20533c;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) throws IOException {
            String strMo15864b;
            if (t9 == null || (strMo15864b = this.f20532b.mo15864b(t9)) == null) {
                return;
            }
            c6803c0.m22250a(this.f20531a, strMo15864b, this.f20533c);
        }

        public d(String str, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            Objects.requireNonNull(str, "name == null");
            this.f20531a = str;
            this.f20532b = interfaceC6814i;
            this.f20533c = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$f */
    public static final class f<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final String f20538a;

        /* renamed from: b */
        public final InterfaceC6814i<T, String> f20539b;

        /* renamed from: c */
        public final boolean f20540c;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) throws IOException {
            String strMo15864b;
            if (t9 == null || (strMo15864b = this.f20539b.mo15864b(t9)) == null) {
                return;
            }
            c6803c0.m22251b(this.f20538a, strMo15864b, this.f20540c);
        }

        public f(String str, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            Objects.requireNonNull(str, "name == null");
            this.f20538a = str;
            this.f20539b = interfaceC6814i;
            this.f20540c = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$h */
    public static final class h extends AbstractC6832x<Headers> {

        /* renamed from: a */
        public final Method f20545a;

        /* renamed from: b */
        public final int f20546b;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable Headers headers) {
            if (headers == null) {
                throw C6817j0.m22344p(this.f20545a, this.f20546b, "Headers parameter must not be null.", new Object[0]);
            }
            c6803c0.m22252c(headers);
        }

        public h(Method method, int i9) {
            this.f20545a = method;
            this.f20546b = i9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$i */
    public static final class i<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final Method f20547a;

        /* renamed from: b */
        public final int f20548b;

        /* renamed from: c */
        public final Headers f20549c;

        /* renamed from: d */
        public final InterfaceC6814i<T, RequestBody> f20550d;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) {
            if (t9 == null) {
                return;
            }
            try {
                c6803c0.m22253d(this.f20549c, this.f20550d.mo15864b(t9));
            } catch (IOException e10) {
                throw C6817j0.m22344p(this.f20547a, this.f20548b, "Unable to convert " + t9 + " to RequestBody", e10);
            }
        }

        public i(Method method, int i9, Headers headers, InterfaceC6814i<T, RequestBody> interfaceC6814i) {
            this.f20547a = method;
            this.f20548b = i9;
            this.f20549c = headers;
            this.f20550d = interfaceC6814i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$k */
    public static final class k<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final Method f20555a;

        /* renamed from: b */
        public final int f20556b;

        /* renamed from: c */
        public final String f20557c;

        /* renamed from: d */
        public final InterfaceC6814i<T, String> f20558d;

        /* renamed from: e */
        public final boolean f20559e;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) throws IOException {
            if (t9 != null) {
                c6803c0.m22255f(this.f20557c, this.f20558d.mo15864b(t9), this.f20559e);
                return;
            }
            throw C6817j0.m22344p(this.f20555a, this.f20556b, "Path parameter \"" + this.f20557c + "\" value must not be null.", new Object[0]);
        }

        public k(Method method, int i9, String str, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            this.f20555a = method;
            this.f20556b = i9;
            Objects.requireNonNull(str, "name == null");
            this.f20557c = str;
            this.f20558d = interfaceC6814i;
            this.f20559e = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$l */
    public static final class l<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final String f20560a;

        /* renamed from: b */
        public final InterfaceC6814i<T, String> f20561b;

        /* renamed from: c */
        public final boolean f20562c;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) throws IOException {
            String strMo15864b;
            if (t9 == null || (strMo15864b = this.f20561b.mo15864b(t9)) == null) {
                return;
            }
            c6803c0.m22256g(this.f20560a, strMo15864b, this.f20562c);
        }

        public l(String str, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            Objects.requireNonNull(str, "name == null");
            this.f20560a = str;
            this.f20561b = interfaceC6814i;
            this.f20562c = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$n */
    public static final class n<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final InterfaceC6814i<T, String> f20567a;

        /* renamed from: b */
        public final boolean f20568b;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) throws IOException {
            if (t9 == null) {
                return;
            }
            c6803c0.m22256g(this.f20567a.mo15864b(t9), null, this.f20568b);
        }

        public n(InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            this.f20567a = interfaceC6814i;
            this.f20568b = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$o */
    public static final class o extends AbstractC6832x<MultipartBody.Part> {

        /* renamed from: a */
        public static final o f20569a = new o();

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable MultipartBody.Part part) {
            if (part != null) {
                c6803c0.m22254e(part);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$p */
    public static final class p extends AbstractC6832x<Object> {

        /* renamed from: a */
        public final Method f20570a;

        /* renamed from: b */
        public final int f20571b;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable Object obj) {
            if (obj == null) {
                throw C6817j0.m22344p(this.f20570a, this.f20571b, "@Url parameter is null.", new Object[0]);
            }
            c6803c0.m22260m(obj);
        }

        public p(Method method, int i9) {
            this.f20570a = method;
            this.f20571b = i9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$q */
    public static final class q<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final Class<T> f20572a;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) {
            c6803c0.m22257h(this.f20572a, t9);
        }

        public q(Class<T> cls) {
            this.f20572a = cls;
        }
    }

    /* renamed from: a */
    public abstract void mo22375a(C6803c0 c6803c0, @Nullable T t9) throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$c */
    public static final class c<T> extends AbstractC6832x<T> {

        /* renamed from: a */
        public final Method f20528a;

        /* renamed from: b */
        public final int f20529b;

        /* renamed from: c */
        public final InterfaceC6814i<T, RequestBody> f20530c;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: a */
        public void mo22375a(C6803c0 c6803c0, @Nullable T t9) {
            if (t9 == null) {
                throw C6817j0.m22344p(this.f20528a, this.f20529b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                c6803c0.m22259l(this.f20530c.mo15864b(t9));
            } catch (IOException e10) {
                throw C6817j0.m22345q(this.f20528a, e10, this.f20529b, "Unable to convert " + t9 + " to RequestBody", new Object[0]);
            }
        }

        public c(Method method, int i9, InterfaceC6814i<T, RequestBody> interfaceC6814i) {
            this.f20528a = method;
            this.f20529b = i9;
            this.f20530c = interfaceC6814i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$e */
    public static final class e<T> extends AbstractC6832x<Map<String, T>> {

        /* renamed from: a */
        public final Method f20534a;

        /* renamed from: b */
        public final int f20535b;

        /* renamed from: c */
        public final InterfaceC6814i<T, String> f20536c;

        /* renamed from: d */
        public final boolean f20537d;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C6817j0.m22344p(this.f20534a, this.f20535b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C6817j0.m22344p(this.f20534a, this.f20535b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C6817j0.m22344p(this.f20534a, this.f20535b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strMo15864b = this.f20536c.mo15864b(value);
                if (strMo15864b == null) {
                    throw C6817j0.m22344p(this.f20534a, this.f20535b, "Field map value '" + value + "' converted to null by " + this.f20536c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c6803c0.m22250a(key, strMo15864b, this.f20537d);
            }
        }

        public e(Method method, int i9, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            this.f20534a = method;
            this.f20535b = i9;
            this.f20536c = interfaceC6814i;
            this.f20537d = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$g */
    public static final class g<T> extends AbstractC6832x<Map<String, T>> {

        /* renamed from: a */
        public final Method f20541a;

        /* renamed from: b */
        public final int f20542b;

        /* renamed from: c */
        public final InterfaceC6814i<T, String> f20543c;

        /* renamed from: d */
        public final boolean f20544d;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C6817j0.m22344p(this.f20541a, this.f20542b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C6817j0.m22344p(this.f20541a, this.f20542b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C6817j0.m22344p(this.f20541a, this.f20542b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                c6803c0.m22251b(key, this.f20543c.mo15864b(value), this.f20544d);
            }
        }

        public g(Method method, int i9, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            this.f20541a = method;
            this.f20542b = i9;
            this.f20543c = interfaceC6814i;
            this.f20544d = z9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$j */
    public static final class j<T> extends AbstractC6832x<Map<String, T>> {

        /* renamed from: a */
        public final Method f20551a;

        /* renamed from: b */
        public final int f20552b;

        /* renamed from: c */
        public final InterfaceC6814i<T, RequestBody> f20553c;

        /* renamed from: d */
        public final String f20554d;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C6817j0.m22344p(this.f20551a, this.f20552b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C6817j0.m22344p(this.f20551a, this.f20552b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C6817j0.m22344p(this.f20551a, this.f20552b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                c6803c0.m22253d(Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f20554d}), this.f20553c.mo15864b(value));
            }
        }

        public j(Method method, int i9, InterfaceC6814i<T, RequestBody> interfaceC6814i, String str) {
            this.f20551a = method;
            this.f20552b = i9;
            this.f20553c = interfaceC6814i;
            this.f20554d = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.x$m */
    public static final class m<T> extends AbstractC6832x<Map<String, T>> {

        /* renamed from: a */
        public final Method f20563a;

        /* renamed from: b */
        public final int f20564b;

        /* renamed from: c */
        public final InterfaceC6814i<T, String> f20565c;

        /* renamed from: d */
        public final boolean f20566d;

        @Override // retrofit2.AbstractC6832x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo22375a(C6803c0 c6803c0, @Nullable Map<String, T> map) throws IOException {
            if (map == null) {
                throw C6817j0.m22344p(this.f20563a, this.f20564b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw C6817j0.m22344p(this.f20563a, this.f20564b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw C6817j0.m22344p(this.f20563a, this.f20564b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String strMo15864b = this.f20565c.mo15864b(value);
                if (strMo15864b == null) {
                    throw C6817j0.m22344p(this.f20563a, this.f20564b, "Query map value '" + value + "' converted to null by " + this.f20565c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                c6803c0.m22256g(key, strMo15864b, this.f20566d);
            }
        }

        public m(Method method, int i9, InterfaceC6814i<T, String> interfaceC6814i, boolean z9) {
            this.f20563a = method;
            this.f20564b = i9;
            this.f20565c = interfaceC6814i;
            this.f20566d = z9;
        }
    }

    /* renamed from: b */
    public final AbstractC6832x<Object> m22376b() {
        return new b();
    }

    /* renamed from: c */
    public final AbstractC6832x<Iterable<T>> m22377c() {
        return new a();
    }
}
