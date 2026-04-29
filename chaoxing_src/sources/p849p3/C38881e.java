package p849p3;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p040b4.C2867e;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38881e<Model, Data> implements InterfaceC38890n<Model, Data> {

    /* renamed from: b */
    public static final String f141796b = "data:image";

    /* renamed from: c */
    public static final String f141797c = ";base64";

    /* renamed from: a */
    public final a<Data> f141798a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.e$a */
    public interface a<Data> {
        /* renamed from: a */
        Class<Data> mo158767a();

        void close(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.e$b */
    public static final class b<Data> implements InterfaceC5423d<Data> {

        /* renamed from: a */
        public final String f141799a;

        /* renamed from: b */
        public final a<Data> f141800b;

        /* renamed from: c */
        public Data f141801c;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo17628a() {
            return this.f141800b.mo158767a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
            try {
                this.f141800b.close(this.f141801c);
            } catch (IOException unused) {
            }
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super Data> aVar) {
            try {
                Data dataDecode = this.f141800b.decode(this.f141799a);
                this.f141801c = dataDecode;
                aVar.mo17640d(dataDecode);
            } catch (IllegalArgumentException e11) {
                aVar.mo17641e(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public b(String str, a<Data> aVar) {
            this.f141799a = str;
            this.f141800b = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.e$c */
    public static final class c<Model> implements InterfaceC38891o<Model, InputStream> {

        /* renamed from: a */
        public final a<InputStream> f141802a = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.e$c$a */
        public class a implements a<InputStream> {
            public a() {
            }

            @Override // p849p3.C38881e.a
            /* renamed from: a */
            public Class<InputStream> mo158767a() {
                return InputStream.class;
            }

            @Override // p849p3.C38881e.a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream decode(String str) {
                if (!str.startsWith(C38881e.f141796b)) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(C38881e.f141797c)) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // p849p3.C38881e.a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Model, InputStream> mo105584b(@NonNull C38894r c38894r) {
            return new C38881e(this.f141802a);
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: a */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull Model model, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(model), new b(model.toString(), this.f141798a));
    }

    public C38881e(a<Data> aVar) {
        this.f141798a = aVar;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: b */
    public boolean mo105580b(@NonNull Model model) {
        return model.toString().startsWith(f141796b);
    }
}
