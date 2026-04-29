package p310p3;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p017b4.C2599e;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6590e<Model, Data> implements InterfaceC6599n<Model, Data> {

    /* renamed from: b */
    public static final String f19896b = "data:image";

    /* renamed from: c */
    public static final String f19897c = ";base64";

    /* renamed from: a */
    public final a<Data> f19898a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.e$a */
    public interface a<Data> {
        /* renamed from: a */
        Class<Data> mo21661a();

        void close(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.e$b */
    public static final class b<Data> implements InterfaceC4897d<Data> {

        /* renamed from: a */
        public final String f19899a;

        /* renamed from: b */
        public final a<Data> f19900b;

        /* renamed from: c */
        public Data f19901c;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo14358a() {
            return this.f19900b.mo21661a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
            try {
                this.f19900b.close(this.f19901c);
            } catch (IOException unused) {
            }
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super Data> aVar) {
            try {
                Data dataDecode = this.f19900b.decode(this.f19899a);
                this.f19901c = dataDecode;
                aVar.mo14370d(dataDecode);
            } catch (IllegalArgumentException e10) {
                aVar.mo14371e(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public b(String str, a<Data> aVar) {
            this.f19899a = str;
            this.f19900b = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.e$c */
    public static final class c<Model> implements InterfaceC6600o<Model, InputStream> {

        /* renamed from: a */
        public final a<InputStream> f19902a = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.e$c$a */
        public class a implements a<InputStream> {
            public a() {
            }

            @Override // p310p3.C6590e.a
            /* renamed from: a */
            public Class<InputStream> mo21661a() {
                return InputStream.class;
            }

            @Override // p310p3.C6590e.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream decode(String str) {
                if (!str.startsWith(C6590e.f19896b)) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(C6590e.f19897c)) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // p310p3.C6590e.a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Model, InputStream> mo21650b(@NonNull C6603r c6603r) {
            return new C6590e(this.f19902a);
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: a */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull Model model, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(model), new b(model.toString(), this.f19898a));
    }

    public C6590e(a<Data> aVar) {
        this.f19898a = aVar;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: b */
    public boolean mo21646b(@NonNull Model model) {
        return model.toString().startsWith(f19896b);
    }
}
