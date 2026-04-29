package p310p3;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p017b4.C2599e;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6587b<Data> implements InterfaceC6599n<byte[], Data> {

    /* renamed from: a */
    public final b<Data> f19888a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$a */
    public static class a implements InterfaceC6600o<byte[], ByteBuffer> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.b$a$a, reason: collision with other inner class name */
        public class C7990a implements b<ByteBuffer> {
            public C7990a() {
            }

            @Override // p310p3.C6587b.b
            /* renamed from: a */
            public Class<ByteBuffer> mo21654a() {
                return ByteBuffer.class;
            }

            @Override // p310p3.C6587b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer mo21655b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<byte[], ByteBuffer> mo21650b(@NonNull C6603r c6603r) {
            return new C6587b(new C7990a());
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$b */
    public interface b<Data> {
        /* renamed from: a */
        Class<Data> mo21654a();

        /* renamed from: b */
        Data mo21655b(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$c */
    public static class c<Data> implements InterfaceC4897d<Data> {

        /* renamed from: a */
        public final byte[] f19890a;

        /* renamed from: b */
        public final b<Data> f19891b;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo14358a() {
            return this.f19891b.mo21654a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super Data> aVar) {
            aVar.mo14370d(this.f19891b.mo21655b(this.f19890a));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public c(byte[] bArr, b<Data> bVar) {
            this.f19890a = bArr;
            this.f19891b = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$d */
    public static class d implements InterfaceC6600o<byte[], InputStream> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.b$d$a */
        public class a implements b<InputStream> {
            public a() {
            }

            @Override // p310p3.C6587b.b
            /* renamed from: a */
            public Class<InputStream> mo21654a() {
                return InputStream.class;
            }

            @Override // p310p3.C6587b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream mo21655b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<byte[], InputStream> mo21650b(@NonNull C6603r c6603r) {
            return new C6587b(new a());
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull byte[] bArr) {
        return true;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull byte[] bArr, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(bArr), new c(bArr, this.f19888a));
    }

    public C6587b(b<Data> bVar) {
        this.f19888a = bVar;
    }
}
