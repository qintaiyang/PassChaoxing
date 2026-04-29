package p310p3;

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
public final class C6595j implements InterfaceC6593h {

    /* renamed from: c */
    public final Map<String, List<InterfaceC6594i>> f19920c;

    /* renamed from: d */
    public volatile Map<String, String> f19921d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.j$a */
    public static final class a {

        /* renamed from: d */
        public static final String f19922d = "User-Agent";

        /* renamed from: e */
        public static final String f19923e;

        /* renamed from: f */
        public static final Map<String, List<InterfaceC6594i>> f19924f;

        /* renamed from: a */
        public boolean f19925a = true;

        /* renamed from: b */
        public Map<String, List<InterfaceC6594i>> f19926b = f19924f;

        /* renamed from: c */
        public boolean f19927c = true;

        /* renamed from: c */
        public C6595j m21686c() {
            this.f19925a = true;
            return new C6595j(this.f19926b);
        }

        @VisibleForTesting
        /* renamed from: g */
        public static String m21683g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i9 = 0; i9 < length; i9++) {
                char cCharAt = property.charAt(i9);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        /* renamed from: a */
        public a m21684a(@NonNull String str, @NonNull String str2) {
            return m21685b(str, new b(str2));
        }

        /* renamed from: b */
        public a m21685b(@NonNull String str, @NonNull InterfaceC6594i interfaceC6594i) {
            if (this.f19927c && f19922d.equalsIgnoreCase(str)) {
                return m21691i(str, interfaceC6594i);
            }
            m21688e();
            m21689f(str).add(interfaceC6594i);
            return this;
        }

        /* renamed from: d */
        public final Map<String, List<InterfaceC6594i>> m21687d() {
            HashMap map = new HashMap(this.f19926b.size());
            for (Map.Entry<String, List<InterfaceC6594i>> entry : this.f19926b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        /* renamed from: e */
        public final void m21688e() {
            if (this.f19925a) {
                this.f19925a = false;
                this.f19926b = m21687d();
            }
        }

        /* renamed from: f */
        public final List<InterfaceC6594i> m21689f(String str) {
            List<InterfaceC6594i> list = this.f19926b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f19926b.put(str, arrayList);
            return arrayList;
        }

        /* renamed from: h */
        public a m21690h(@NonNull String str, @Nullable String str2) {
            return m21691i(str, str2 == null ? null : new b(str2));
        }

        static {
            String strM21683g = m21683g();
            f19923e = strM21683g;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strM21683g)) {
                map.put(f19922d, Collections.singletonList(new b(strM21683g)));
            }
            f19924f = Collections.unmodifiableMap(map);
        }

        /* renamed from: i */
        public a m21691i(@NonNull String str, @Nullable InterfaceC6594i interfaceC6594i) {
            m21688e();
            if (interfaceC6594i == null) {
                this.f19926b.remove(str);
            } else {
                List<InterfaceC6594i> listM21689f = m21689f(str);
                listM21689f.clear();
                listM21689f.add(interfaceC6594i);
            }
            if (this.f19927c && f19922d.equalsIgnoreCase(str)) {
                this.f19927c = false;
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.j$b */
    public static final class b implements InterfaceC6594i {

        /* renamed from: a */
        @NonNull
        public final String f19928a;

        @Override // p310p3.InterfaceC6594i
        /* renamed from: a */
        public String mo21680a() {
            return this.f19928a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f19928a.equals(((b) obj).f19928a);
            }
            return false;
        }

        public int hashCode() {
            return this.f19928a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f19928a + "'}";
        }

        public b(@NonNull String str) {
            this.f19928a = str;
        }
    }

    @Override // p310p3.InterfaceC6593h
    /* renamed from: a */
    public Map<String, String> mo21679a() {
        if (this.f19921d == null) {
            synchronized (this) {
                try {
                    if (this.f19921d == null) {
                        this.f19921d = Collections.unmodifiableMap(m21682c());
                    }
                } finally {
                }
            }
        }
        return this.f19921d;
    }

    @NonNull
    /* renamed from: b */
    public final String m21681b(@NonNull List<InterfaceC6594i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            String strMo21680a = list.get(i9).mo21680a();
            if (!TextUtils.isEmpty(strMo21680a)) {
                sb.append(strMo21680a);
                if (i9 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public final Map<String, String> m21682c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<InterfaceC6594i>> entry : this.f19920c.entrySet()) {
            String strM21681b = m21681b(entry.getValue());
            if (!TextUtils.isEmpty(strM21681b)) {
                map.put(entry.getKey(), strM21681b);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6595j) {
            return this.f19920c.equals(((C6595j) obj).f19920c);
        }
        return false;
    }

    public int hashCode() {
        return this.f19920c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f19920c + '}';
    }

    public C6595j(Map<String, List<InterfaceC6594i>> map) {
        this.f19920c = Collections.unmodifiableMap(map);
    }
}
