package p849p3;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import p040b4.C2867e;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38898v<Model> implements InterfaceC38890n<Model, Model> {

    /* renamed from: a */
    public static final C38898v<?> f141876a = new C38898v<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.v$a */
    public static class a<Model> implements InterfaceC38891o<Model, Model> {

        /* renamed from: a */
        public static final a<?> f141877a = new a<>();

        /* renamed from: a */
        public static <T> a<T> m158845a() {
            return (a<T>) f141877a;
        }

        @Deprecated
        public a() {
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Model, Model> mo105584b(C38894r c38894r) {
            return C38898v.m158844c();
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.v$b */
    public static class b<Model> implements InterfaceC5423d<Model> {

        /* renamed from: a */
        public final Model f141878a;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<Model> mo17628a() {
            return (Class<Model>) this.f141878a.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super Model> aVar) {
            aVar.mo17640d(this.f141878a);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public b(Model model) {
            this.f141878a = model;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: b */
    public boolean mo105580b(@NonNull Model model) {
        return true;
    }

    /* renamed from: c */
    public static <T> C38898v<T> m158844c() {
        return (C38898v<T>) f141876a;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: a */
    public InterfaceC38890n.a<Model> mo105579a(@NonNull Model model, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(model), new b(model));
    }

    @Deprecated
    public C38898v() {
    }
}
