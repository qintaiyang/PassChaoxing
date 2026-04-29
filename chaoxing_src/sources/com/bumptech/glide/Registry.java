package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C5425f;
import com.bumptech.glide.load.data.InterfaceC5424e;
import com.bumptech.glide.load.engine.C5466g;
import com.bumptech.glide.load.engine.C5480q;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p1037w3.C41114f;
import p1037w3.InterfaceC41113e;
import p1109y3.C41518a;
import p1109y3.C41519b;
import p1109y3.C41520c;
import p1109y3.C41521d;
import p1109y3.C41522e;
import p1109y3.C41523f;
import p504d4.C32386a;
import p758m3.InterfaceC37611a;
import p758m3.InterfaceC37616f;
import p758m3.InterfaceC37617g;
import p849p3.C38892p;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Registry {

    /* renamed from: k */
    public static final String f15621k = "Animation";

    /* renamed from: l */
    @Deprecated
    public static final String f15622l = "Animation";

    /* renamed from: m */
    public static final String f15623m = "Bitmap";

    /* renamed from: n */
    public static final String f15624n = "BitmapDrawable";

    /* renamed from: o */
    public static final String f15625o = "legacy_prepend_all";

    /* renamed from: p */
    public static final String f15626p = "legacy_append";

    /* renamed from: a */
    public final C38892p f15627a;

    /* renamed from: b */
    public final C41518a f15628b;

    /* renamed from: c */
    public final C41522e f15629c;

    /* renamed from: d */
    public final C41523f f15630d;

    /* renamed from: e */
    public final C5425f f15631e;

    /* renamed from: f */
    public final C41114f f15632f;

    /* renamed from: g */
    public final C41519b f15633g;

    /* renamed from: h */
    public final C41521d f15634h = new C41521d();

    /* renamed from: i */
    public final C41520c f15635i = new C41520c();

    /* renamed from: j */
    public final Pools.Pool<List<Throwable>> f15636j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m11, @NonNull List<InterfaceC38890n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m11);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    @NonNull
    /* renamed from: a */
    public <Data, TResource> Registry m17321a(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull InterfaceC37616f<Data, TResource> interfaceC37616f) {
        m17325e(f15626p, cls, cls2, interfaceC37616f);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <Model, Data> Registry m17322b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<Model, Data> interfaceC38891o) {
        this.f15627a.m158809a(cls, cls2, interfaceC38891o);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Data> Registry m17323c(@NonNull Class<Data> cls, @NonNull InterfaceC37611a<Data> interfaceC37611a) {
        this.f15628b.m167989a(cls, interfaceC37611a);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public <TResource> Registry m17324d(@NonNull Class<TResource> cls, @NonNull InterfaceC37617g<TResource> interfaceC37617g) {
        this.f15630d.m168009a(cls, interfaceC37617g);
        return this;
    }

    @NonNull
    /* renamed from: e */
    public <Data, TResource> Registry m17325e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull InterfaceC37616f<Data, TResource> interfaceC37616f) {
        this.f15629c.m168002a(str, interfaceC37616f, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: f */
    public final <Data, TResource, Transcode> List<C5466g<Data, TResource, Transcode>> m17326f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f15629c.m168005d(cls, cls2)) {
            for (Class cls5 : this.f15632f.m166213b(cls4, cls3)) {
                arrayList.add(new C5466g(cls, cls4, cls5, this.f15629c.m168003b(cls, cls4), this.f15632f.m166212a(cls4, cls5), this.f15636j));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: g */
    public List<ImageHeaderParser> m17327g() {
        List<ImageHeaderParser> listM167994b = this.f15633g.m167994b();
        if (listM167994b.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listM167994b;
    }

    @Nullable
    /* renamed from: h */
    public <Data, TResource, Transcode> C5480q<Data, TResource, Transcode> m17328h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        C5480q<Data, TResource, Transcode> c5480qM167995a = this.f15635i.m167995a(cls, cls2, cls3);
        C5480q<Data, TResource, Transcode> c5480q = null;
        if (this.f15635i.m167997c(c5480qM167995a)) {
            return null;
        }
        if (c5480qM167995a != null) {
            return c5480qM167995a;
        }
        List<C5466g<Data, TResource, Transcode>> listM17326f = m17326f(cls, cls2, cls3);
        if (listM17326f.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            c5480q = new C5480q<>(cls4, cls5, cls6, listM17326f, this.f15636j);
        }
        this.f15635i.m167998d(cls4, cls5, cls6, c5480q);
        return c5480q;
    }

    @NonNull
    /* renamed from: i */
    public <Model> List<InterfaceC38890n<Model, ?>> m17329i(@NonNull Model model) {
        return this.f15627a.m158812e(model);
    }

    @NonNull
    /* renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> m17330j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> listM168000b = this.f15634h.m168000b(cls, cls2, cls3);
        if (listM168000b == null) {
            listM168000b = new ArrayList<>();
            Iterator<Class<?>> it = this.f15627a.m158811d(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f15629c.m168005d(it.next(), cls2)) {
                    if (!this.f15632f.m166213b(cls4, cls3).isEmpty() && !listM168000b.contains(cls4)) {
                        listM168000b.add(cls4);
                    }
                }
            }
            this.f15634h.m168001c(cls, cls2, cls3, Collections.unmodifiableList(listM168000b));
        }
        return listM168000b;
    }

    @NonNull
    /* renamed from: k */
    public <X> InterfaceC37617g<X> m17331k(@NonNull InterfaceC5482s<X> interfaceC5482s) throws NoResultEncoderAvailableException {
        InterfaceC37617g<X> interfaceC37617gM168010b = this.f15630d.m168010b(interfaceC5482s.mo17880a());
        if (interfaceC37617gM168010b != null) {
            return interfaceC37617gM168010b;
        }
        throw new NoResultEncoderAvailableException(interfaceC5482s.mo17880a());
    }

    @NonNull
    /* renamed from: l */
    public <X> InterfaceC5424e<X> m17332l(@NonNull X x11) {
        return this.f15631e.m17642a(x11);
    }

    @NonNull
    /* renamed from: m */
    public <X> InterfaceC37611a<X> m17333m(@NonNull X x11) throws NoSourceEncoderAvailableException {
        InterfaceC37611a<X> interfaceC37611aM167990b = this.f15628b.m167990b(x11.getClass());
        if (interfaceC37611aM167990b != null) {
            return interfaceC37611aM167990b;
        }
        throw new NoSourceEncoderAvailableException(x11.getClass());
    }

    /* renamed from: n */
    public boolean m17334n(@NonNull InterfaceC5482s<?> interfaceC5482s) {
        return this.f15630d.m168010b(interfaceC5482s.mo17880a()) != null;
    }

    @NonNull
    /* renamed from: o */
    public <Data, TResource> Registry m17335o(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull InterfaceC37616f<Data, TResource> interfaceC37616f) {
        m17339s(f15625o, cls, cls2, interfaceC37616f);
        return this;
    }

    @NonNull
    /* renamed from: p */
    public <Model, Data> Registry m17336p(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<Model, Data> interfaceC38891o) {
        this.f15627a.m158814g(cls, cls2, interfaceC38891o);
        return this;
    }

    @NonNull
    /* renamed from: q */
    public <Data> Registry m17337q(@NonNull Class<Data> cls, @NonNull InterfaceC37611a<Data> interfaceC37611a) {
        this.f15628b.m167991c(cls, interfaceC37611a);
        return this;
    }

    @NonNull
    /* renamed from: r */
    public <TResource> Registry m17338r(@NonNull Class<TResource> cls, @NonNull InterfaceC37617g<TResource> interfaceC37617g) {
        this.f15630d.m168011c(cls, interfaceC37617g);
        return this;
    }

    @NonNull
    /* renamed from: s */
    public <Data, TResource> Registry m17339s(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull InterfaceC37616f<Data, TResource> interfaceC37616f) {
        this.f15629c.m168006e(str, interfaceC37616f, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: t */
    public Registry m17340t(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f15633g.m167993a(imageHeaderParser);
        return this;
    }

    @NonNull
    /* renamed from: u */
    public Registry m17341u(@NonNull InterfaceC5424e.a<?> aVar) {
        this.f15631e.m17643b(aVar);
        return this;
    }

    @NonNull
    /* renamed from: v */
    public <TResource, Transcode> Registry m17342v(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull InterfaceC41113e<TResource, Transcode> interfaceC41113e) {
        this.f15632f.m166214c(cls, cls2, interfaceC41113e);
        return this;
    }

    @NonNull
    /* renamed from: y */
    public <Model, Data> Registry m17345y(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC38891o<? extends Model, ? extends Data> interfaceC38891o) {
        this.f15627a.m158816i(cls, cls2, interfaceC38891o);
        return this;
    }

    @NonNull
    /* renamed from: z */
    public final Registry m17346z(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add(f15625o);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(f15626p);
        this.f15629c.m168007f(arrayList);
        return this;
    }

    public Registry() {
        Pools.Pool<List<Throwable>> poolM131945f = C32386a.m131945f();
        this.f15636j = poolM131945f;
        this.f15627a = new C38892p(poolM131945f);
        this.f15628b = new C41518a();
        this.f15629c = new C41522e();
        this.f15630d = new C41523f();
        this.f15631e = new C5425f();
        this.f15632f = new C41114f();
        this.f15633g = new C41519b();
        m17346z(Arrays.asList("Animation", f15623m, f15624n));
    }

    @NonNull
    @Deprecated
    /* renamed from: w */
    public <Data> Registry m17343w(@NonNull Class<Data> cls, @NonNull InterfaceC37611a<Data> interfaceC37611a) {
        return m17323c(cls, interfaceC37611a);
    }

    @NonNull
    @Deprecated
    /* renamed from: x */
    public <TResource> Registry m17344x(@NonNull Class<TResource> cls, @NonNull InterfaceC37617g<TResource> interfaceC37617g) {
        return m17324d(cls, interfaceC37617g);
    }
}
