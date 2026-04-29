package p849p3;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p040b4.C2867e;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38878b<Data> implements InterfaceC38890n<byte[], Data> {

    /* renamed from: a */
    public final b<Data> f141788a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$a */
    public static class a implements InterfaceC38891o<byte[], ByteBuffer> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.b$a$a, reason: collision with other inner class name */
        public class C42278a implements b<ByteBuffer> {
            public C42278a() {
            }

            @Override // p849p3.C38878b.b
            /* renamed from: a */
            public Class<ByteBuffer> mo158760a() {
                return ByteBuffer.class;
            }

            @Override // p849p3.C38878b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer mo158761b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<byte[], ByteBuffer> mo105584b(@NonNull C38894r c38894r) {
            return new C38878b(new C42278a());
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$b */
    public interface b<Data> {
        /* renamed from: a */
        Class<Data> mo158760a();

        /* renamed from: b */
        Data mo158761b(byte[] bArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$c */
    public static class c<Data> implements InterfaceC5423d<Data> {

        /* renamed from: a */
        public final byte[] f141790a;

        /* renamed from: b */
        public final b<Data> f141791b;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo17628a() {
            return this.f141791b.mo158760a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super Data> aVar) {
            aVar.mo17640d(this.f141791b.mo158761b(this.f141790a));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public c(byte[] bArr, b<Data> bVar) {
            this.f141790a = bArr;
            this.f141791b = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.b$d */
    public static class d implements InterfaceC38891o<byte[], InputStream> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.b$d$a */
        public class a implements b<InputStream> {
            public a() {
            }

            @Override // p849p3.C38878b.b
            /* renamed from: a */
            public Class<InputStream> mo158760a() {
                return InputStream.class;
            }

            @Override // p849p3.C38878b.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream mo158761b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<byte[], InputStream> mo105584b(@NonNull C38894r c38894r) {
            return new C38878b(new a());
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull byte[] bArr) {
        return true;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull byte[] bArr, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(bArr), new c(bArr, this.f141788a));
    }

    public C38878b(b<Data> bVar) {
        this.f141788a = bVar;
    }
}
