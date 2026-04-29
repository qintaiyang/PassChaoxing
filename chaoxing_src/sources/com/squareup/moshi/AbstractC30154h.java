package com.squareup.moshi;

import com.squareup.moshi.JsonReader;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import n20.C37856a;
import n20.C37857b;
import okio.BufferedSource;
import okio.C38223l;
import okio.InterfaceC38226m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30154h<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.h$a */
    public class a extends AbstractC30154h<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC30154h f114646a;

        public a(AbstractC30154h abstractC30154h) {
            this.f114646a = abstractC30154h;
        }

        @Override // com.squareup.moshi.AbstractC30154h
        @Nullable
        /* renamed from: b */
        public T mo121129b(JsonReader jsonReader) throws IOException {
            return (T) this.f114646a.mo121129b(jsonReader);
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: g */
        public boolean mo122041g() {
            return this.f114646a.mo122041g();
        }

        public String toString() {
            return this.f114646a + ".serializeNulls()";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, @Nullable T t11) throws IOException {
            boolean zM122100c0 = abstractC30163q.m122100c0();
            abstractC30163q.m122111u0(true);
            try {
                this.f114646a.mo121130m(abstractC30163q, t11);
            } finally {
                abstractC30163q.m122111u0(zM122100c0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.h$b */
    public class b extends AbstractC30154h<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC30154h f114648a;

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: g */
        public boolean mo122041g() {
            return true;
        }

        public b(AbstractC30154h abstractC30154h) {
            this.f114648a = abstractC30154h;
        }

        public String toString() {
            return this.f114648a + ".lenient()";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        @Nullable
        /* renamed from: b */
        public T mo121129b(JsonReader jsonReader) throws IOException {
            boolean zM121994v = jsonReader.m121994v();
            jsonReader.m121998y0(true);
            try {
                return (T) this.f114648a.mo121129b(jsonReader);
            } finally {
                jsonReader.m121998y0(zM121994v);
            }
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, @Nullable T t11) throws IOException {
            boolean zM122101f0 = abstractC30163q.m122101f0();
            abstractC30163q.m122110t0(true);
            try {
                this.f114648a.mo121130m(abstractC30163q, t11);
            } finally {
                abstractC30163q.m122110t0(zM122101f0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.h$c */
    public class c extends AbstractC30154h<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC30154h f114650a;

        public c(AbstractC30154h abstractC30154h) {
            this.f114650a = abstractC30154h;
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: g */
        public boolean mo122041g() {
            return this.f114650a.mo122041g();
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, @Nullable T t11) throws IOException {
            this.f114650a.mo121130m(abstractC30163q, t11);
        }

        public String toString() {
            return this.f114650a + ".failOnUnknown()";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        @Nullable
        /* renamed from: b */
        public T mo121129b(JsonReader jsonReader) throws IOException {
            boolean zM121987p = jsonReader.m121987p();
            jsonReader.m121997x0(true);
            try {
                return (T) this.f114650a.mo121129b(jsonReader);
            } finally {
                jsonReader.m121997x0(zM121987p);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.h$d */
    public class d extends AbstractC30154h<T> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC30154h f114652a;

        /* renamed from: b */
        public final /* synthetic */ String f114653b;

        public d(AbstractC30154h abstractC30154h, String str) {
            this.f114652a = abstractC30154h;
            this.f114653b = str;
        }

        @Override // com.squareup.moshi.AbstractC30154h
        @Nullable
        /* renamed from: b */
        public T mo121129b(JsonReader jsonReader) throws IOException {
            return (T) this.f114652a.mo121129b(jsonReader);
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: g */
        public boolean mo122041g() {
            return this.f114652a.mo122041g();
        }

        public String toString() {
            return this.f114652a + ".indent(\"" + this.f114653b + "\")";
        }

        @Override // com.squareup.moshi.AbstractC30154h
        /* renamed from: m */
        public void mo121130m(AbstractC30163q abstractC30163q, @Nullable T t11) throws IOException {
            String strM122099D = abstractC30163q.m122099D();
            abstractC30163q.mo122082s0(this.f114653b);
            try {
                this.f114652a.mo121130m(abstractC30163q, t11);
            } finally {
                abstractC30163q.mo122082s0(strM122099D);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.h$e */
    public interface e {
        @CheckReturnValue
        @Nullable
        /* renamed from: a */
        AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t);
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: b */
    public abstract T mo121129b(JsonReader jsonReader) throws IOException;

    /* renamed from: g */
    public boolean mo122041g() {
        return false;
    }

    /* renamed from: m */
    public abstract void mo121130m(AbstractC30163q abstractC30163q, @Nullable T t11) throws IOException;

    @CheckReturnValue
    /* renamed from: a */
    public final AbstractC30154h<T> m122036a() {
        return new c(this);
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: c */
    public final T m122037c(String str) throws IOException {
        JsonReader jsonReaderM121969p0 = JsonReader.m121969p0(new C38223l().mo157238V(str));
        T tMo121129b = mo121129b(jsonReaderM121969p0);
        if (mo122041g() || jsonReaderM121969p0.mo121989q0() == JsonReader.Token.END_DOCUMENT) {
            return tMo121129b;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: e */
    public final T m122039e(@Nullable Object obj) {
        try {
            return mo121129b(new C30160n(obj));
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    @CheckReturnValue
    /* renamed from: f */
    public AbstractC30154h<T> m122040f(String str) {
        if (str != null) {
            return new d(this, str);
        }
        throw new NullPointerException("indent == null");
    }

    @CheckReturnValue
    /* renamed from: h */
    public final AbstractC30154h<T> m122042h() {
        return new b(this);
    }

    @CheckReturnValue
    /* renamed from: i */
    public final AbstractC30154h<T> m122043i() {
        return this instanceof C37856a ? this : new C37856a(this);
    }

    @CheckReturnValue
    /* renamed from: j */
    public final AbstractC30154h<T> m122044j() {
        return this instanceof C37857b ? this : new C37857b(this);
    }

    @CheckReturnValue
    /* renamed from: k */
    public final AbstractC30154h<T> m122045k() {
        return new a(this);
    }

    @CheckReturnValue
    /* renamed from: l */
    public final String m122046l(@Nullable T t11) {
        C38223l c38223l = new C38223l();
        try {
            m122047n(c38223l, t11);
            return c38223l.mo157140K();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: o */
    public final Object m122048o(@Nullable T t11) {
        C30162p c30162p = new C30162p();
        try {
            mo121130m(c30162p, t11);
            return c30162p.m122096H0();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    @CheckReturnValue
    @Nullable
    /* renamed from: d */
    public final T m122038d(BufferedSource bufferedSource) throws IOException {
        return mo121129b(JsonReader.m121969p0(bufferedSource));
    }

    /* renamed from: n */
    public final void m122047n(InterfaceC38226m interfaceC38226m, @Nullable T t11) throws IOException {
        mo121130m(AbstractC30163q.m122097n0(interfaceC38226m), t11);
    }
}
