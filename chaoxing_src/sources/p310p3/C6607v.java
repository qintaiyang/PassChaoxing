package p310p3;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import p017b4.C2599e;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6607v<Model> implements InterfaceC6599n<Model, Model> {

    /* renamed from: a */
    public static final C6607v<?> f19976a = new C6607v<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.v$a */
    public static class a<Model> implements InterfaceC6600o<Model, Model> {

        /* renamed from: a */
        public static final a<?> f19977a = new a<>();

        /* renamed from: a */
        public static <T> a<T> m21739a() {
            return (a<T>) f19977a;
        }

        @Deprecated
        public a() {
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Model, Model> mo21650b(C6603r c6603r) {
            return C6607v.m21738c();
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.v$b */
    public static class b<Model> implements InterfaceC4897d<Model> {

        /* renamed from: a */
        public final Model f19978a;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<Model> mo14358a() {
            return (Class<Model>) this.f19978a.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super Model> aVar) {
            aVar.mo14370d(this.f19978a);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public b(Model model) {
            this.f19978a = model;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: b */
    public boolean mo21646b(@NonNull Model model) {
        return true;
    }

    /* renamed from: c */
    public static <T> C6607v<T> m21738c() {
        return (C6607v<T>) f19976a;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: a */
    public InterfaceC6599n.a<Model> mo21645a(@NonNull Model model, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(model), new b(model));
    }

    @Deprecated
    public C6607v() {
    }
}
