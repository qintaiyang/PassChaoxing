package io.noties.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.InterfaceC34311k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.commonmark.node.Node;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34312l implements InterfaceC34311k {

    /* renamed from: a */
    public final Map<Class<? extends Node>, InterfaceC34191a0> f129820a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.l$a */
    public static class a implements InterfaceC34311k.a {

        /* renamed from: a */
        public final Map<Class<? extends Node>, InterfaceC34191a0> f129821a = new HashMap(3);

        @Override // io.noties.markwon.InterfaceC34311k.a
        @Nullable
        /* renamed from: b */
        public <N extends Node> InterfaceC34191a0 mo137763b(@NonNull Class<N> cls) {
            return this.f129821a.get(cls);
        }

        @Override // io.noties.markwon.InterfaceC34311k.a
        @NonNull
        public InterfaceC34311k build() {
            return new C34312l(Collections.unmodifiableMap(this.f129821a));
        }

        @Override // io.noties.markwon.InterfaceC34311k.a
        @NonNull
        /* renamed from: c */
        public <N extends Node> InterfaceC34311k.a mo137764c(@NonNull Class<N> cls, @NonNull InterfaceC34191a0 interfaceC34191a0) {
            InterfaceC34191a0 interfaceC34191a02 = this.f129821a.get(cls);
            if (interfaceC34191a02 == null) {
                this.f129821a.put(cls, interfaceC34191a0);
                return this;
            }
            if (interfaceC34191a02 instanceof b) {
                ((b) interfaceC34191a02).f129822a.add(interfaceC34191a0);
                return this;
            }
            this.f129821a.put(cls, new b(interfaceC34191a02, interfaceC34191a0));
            return this;
        }

        @Override // io.noties.markwon.InterfaceC34311k.a
        @NonNull
        /* renamed from: d */
        public <N extends Node> InterfaceC34311k.a mo137765d(@NonNull Class<N> cls, @NonNull InterfaceC34191a0 interfaceC34191a0) {
            InterfaceC34191a0 interfaceC34191a02 = this.f129821a.get(cls);
            if (interfaceC34191a02 == null) {
                this.f129821a.put(cls, interfaceC34191a0);
                return this;
            }
            if (interfaceC34191a02 instanceof b) {
                ((b) interfaceC34191a02).f129822a.add(0, interfaceC34191a0);
                return this;
            }
            this.f129821a.put(cls, new b(interfaceC34191a0, interfaceC34191a02));
            return this;
        }

        @Override // io.noties.markwon.InterfaceC34311k.a
        @NonNull
        /* renamed from: e */
        public <N extends Node> InterfaceC34311k.a mo137766e(@NonNull Class<N> cls, @Nullable InterfaceC34191a0 interfaceC34191a0) {
            if (interfaceC34191a0 == null) {
                this.f129821a.remove(cls);
                return this;
            }
            this.f129821a.put(cls, interfaceC34191a0);
            return this;
        }

        @Override // io.noties.markwon.InterfaceC34311k.a
        @NonNull
        /* renamed from: a */
        public <N extends Node> InterfaceC34191a0 mo137762a(@NonNull Class<N> cls) {
            InterfaceC34191a0 interfaceC34191a0Mo137763b = mo137763b(cls);
            if (interfaceC34191a0Mo137763b != null) {
                return interfaceC34191a0Mo137763b;
            }
            throw new NullPointerException(cls.getName());
        }

        @Override // io.noties.markwon.InterfaceC34311k.a
        @NonNull
        @Deprecated
        /* renamed from: f */
        public <N extends Node> InterfaceC34311k.a mo137767f(@NonNull Class<N> cls, @NonNull InterfaceC34191a0 interfaceC34191a0) {
            return mo137764c(cls, interfaceC34191a0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.noties.markwon.l$b */
    public static class b implements InterfaceC34191a0 {

        /* renamed from: a */
        public final List<InterfaceC34191a0> f129822a;

        @Override // io.noties.markwon.InterfaceC34191a0
        @Nullable
        /* renamed from: a */
        public Object mo137403a(@NonNull C34216g c34216g, @NonNull InterfaceC34326x interfaceC34326x) {
            int size = this.f129822a.size();
            Object[] objArr = new Object[size];
            for (int i11 = 0; i11 < size; i11++) {
                objArr[i11] = this.f129822a.get(i11).mo137403a(c34216g, interfaceC34326x);
            }
            return objArr;
        }

        public b(@NonNull InterfaceC34191a0 interfaceC34191a0, @NonNull InterfaceC34191a0 interfaceC34191a02) {
            ArrayList arrayList = new ArrayList(3);
            this.f129822a = arrayList;
            arrayList.add(interfaceC34191a0);
            arrayList.add(interfaceC34191a02);
        }
    }

    @Override // io.noties.markwon.InterfaceC34311k
    @Nullable
    /* renamed from: b */
    public <N extends Node> InterfaceC34191a0 mo137761b(@NonNull Class<N> cls) {
        return this.f129820a.get(cls);
    }

    public C34312l(@NonNull Map<Class<? extends Node>, InterfaceC34191a0> map) {
        this.f129820a = map;
    }

    @Override // io.noties.markwon.InterfaceC34311k
    @NonNull
    /* renamed from: a */
    public <N extends Node> InterfaceC34191a0 mo137760a(@NonNull Class<N> cls) {
        InterfaceC34191a0 interfaceC34191a0Mo137761b = mo137761b(cls);
        if (interfaceC34191a0Mo137761b != null) {
            return interfaceC34191a0Mo137761b;
        }
        throw new NullPointerException(cls.getName());
    }
}
