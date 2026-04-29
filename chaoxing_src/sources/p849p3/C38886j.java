package p849p3;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38886j implements InterfaceC38884h {

    /* renamed from: c */
    public final Map<String, List<InterfaceC38885i>> f141820c;

    /* renamed from: d */
    public volatile Map<String, String> f141821d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.j$a */
    public static final class a {

        /* renamed from: d */
        public static final String f141822d = "User-Agent";

        /* renamed from: e */
        public static final String f141823e;

        /* renamed from: f */
        public static final Map<String, List<InterfaceC38885i>> f141824f;

        /* renamed from: a */
        public boolean f141825a = true;

        /* renamed from: b */
        public Map<String, List<InterfaceC38885i>> f141826b = f141824f;

        /* renamed from: c */
        public boolean f141827c = true;

        /* renamed from: c */
        public C38886j m158792c() {
            this.f141825a = true;
            return new C38886j(this.f141826b);
        }

        @VisibleForTesting
        /* renamed from: g */
        public static String m158789g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = property.charAt(i11);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        /* renamed from: a */
        public a m158790a(@NonNull String str, @NonNull String str2) {
            return m158791b(str, new b(str2));
        }

        /* renamed from: b */
        public a m158791b(@NonNull String str, @NonNull InterfaceC38885i interfaceC38885i) {
            if (this.f141827c && "User-Agent".equalsIgnoreCase(str)) {
                return m158797i(str, interfaceC38885i);
            }
            m158794e();
            m158795f(str).add(interfaceC38885i);
            return this;
        }

        /* renamed from: d */
        public final Map<String, List<InterfaceC38885i>> m158793d() {
            HashMap map = new HashMap(this.f141826b.size());
            for (Map.Entry<String, List<InterfaceC38885i>> entry : this.f141826b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        /* renamed from: e */
        public final void m158794e() {
            if (this.f141825a) {
                this.f141825a = false;
                this.f141826b = m158793d();
            }
        }

        /* renamed from: f */
        public final List<InterfaceC38885i> m158795f(String str) {
            List<InterfaceC38885i> list = this.f141826b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f141826b.put(str, arrayList);
            return arrayList;
        }

        /* renamed from: h */
        public a m158796h(@NonNull String str, @Nullable String str2) {
            return m158797i(str, str2 == null ? null : new b(str2));
        }

        static {
            String strM158789g = m158789g();
            f141823e = strM158789g;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strM158789g)) {
                map.put("User-Agent", Collections.singletonList(new b(strM158789g)));
            }
            f141824f = Collections.unmodifiableMap(map);
        }

        /* renamed from: i */
        public a m158797i(@NonNull String str, @Nullable InterfaceC38885i interfaceC38885i) {
            m158794e();
            if (interfaceC38885i == null) {
                this.f141826b.remove(str);
            } else {
                List<InterfaceC38885i> listM158795f = m158795f(str);
                listM158795f.clear();
                listM158795f.add(interfaceC38885i);
            }
            if (this.f141827c && "User-Agent".equalsIgnoreCase(str)) {
                this.f141827c = false;
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.j$b */
    public static final class b implements InterfaceC38885i {

        /* renamed from: a */
        @NonNull
        public final String f141828a;

        @Override // p849p3.InterfaceC38885i
        /* renamed from: a */
        public String mo158786a() {
            return this.f141828a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f141828a.equals(((b) obj).f141828a);
            }
            return false;
        }

        public int hashCode() {
            return this.f141828a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f141828a + "'}";
        }

        public b(@NonNull String str) {
            this.f141828a = str;
        }
    }

    @Override // p849p3.InterfaceC38884h
    /* renamed from: a */
    public Map<String, String> mo158785a() {
        if (this.f141821d == null) {
            synchronized (this) {
                try {
                    if (this.f141821d == null) {
                        this.f141821d = Collections.unmodifiableMap(m158788c());
                    }
                } finally {
                }
            }
        }
        return this.f141821d;
    }

    @NonNull
    /* renamed from: b */
    public final String m158787b(@NonNull List<InterfaceC38885i> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strMo158786a = list.get(i11).mo158786a();
            if (!TextUtils.isEmpty(strMo158786a)) {
                sb2.append(strMo158786a);
                if (i11 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public final Map<String, String> m158788c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<InterfaceC38885i>> entry : this.f141820c.entrySet()) {
            String strM158787b = m158787b(entry.getValue());
            if (!TextUtils.isEmpty(strM158787b)) {
                map.put(entry.getKey(), strM158787b);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C38886j) {
            return this.f141820c.equals(((C38886j) obj).f141820c);
        }
        return false;
    }

    public int hashCode() {
        return this.f141820c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f141820c + '}';
    }

    public C38886j(Map<String, List<InterfaceC38885i>> map) {
        this.f141820c = Collections.unmodifiableMap(map);
    }
}
