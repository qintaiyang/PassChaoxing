package p510da;

import android.app.Application;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import p510da.AbstractC32509a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: da.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32511c {

    /* renamed from: c */
    public static final C32513e f125834c = new C32513e();

    /* renamed from: a */
    public final a f125835a;

    /* renamed from: b */
    public final C32513e f125836b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: da.c$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        <T extends AbstractC32509a> T mo132356a(@NonNull Class<T> moduleClass, @NonNull String name, @NonNull AbstractC32509a.b bridge);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: da.c$b */
    public static class b implements a {

        /* renamed from: b */
        public static b f125837b;

        /* renamed from: a */
        public Application f125838a;

        /* renamed from: b */
        public static b m132357b(Application application) {
            if (f125837b == null) {
                f125837b = new b(application);
            }
            return f125837b;
        }

        @Override // p510da.C32511c.a
        @NonNull
        /* renamed from: a */
        public <T extends AbstractC32509a> T mo132356a(@NonNull Class<T> moduleClass, @NonNull String name, @NonNull AbstractC32509a.b bridge) {
            try {
                return moduleClass.getConstructor(Application.class, String.class, AbstractC32509a.b.class).newInstance(this.f125838a, name, bridge);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + moduleClass, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + moduleClass, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + moduleClass, e13);
            } catch (InvocationTargetException e14) {
                throw new RuntimeException("Cannot create an instance of " + moduleClass, e14);
            }
        }

        public b(Application application) {
            this.f125838a = application;
        }
    }

    /* renamed from: a */
    public <T extends AbstractC32509a> T m132355a(Class<T> cls, @NonNull String str, @NonNull AbstractC32509a.b bVar) {
        T t11 = (T) this.f125836b.m132361a(cls.getName());
        if (cls.isInstance(t11)) {
            return t11;
        }
        T t12 = (T) this.f125835a.mo132356a(cls, str, bVar);
        this.f125836b.m132362b(cls.getName(), t12);
        return t12;
    }

    public C32511c(@NonNull a factory, @NonNull C32513e moduleStore) {
        this.f125835a = factory;
        this.f125836b = moduleStore;
    }
}
