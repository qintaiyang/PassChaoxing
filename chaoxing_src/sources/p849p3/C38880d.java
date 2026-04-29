package p849p3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p040b4.C2867e;
import p058c4.C3103a;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38880d implements InterfaceC38890n<File, ByteBuffer> {

    /* renamed from: a */
    public static final String f141794a = "ByteBufferFileLoader";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.d$a */
    public static final class a implements InterfaceC5423d<ByteBuffer> {

        /* renamed from: a */
        public final File f141795a;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo17628a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super ByteBuffer> aVar) {
            try {
                aVar.mo17640d(C3103a.m5034a(this.f141795a));
            } catch (IOException e11) {
                if (Log.isLoggable(C38880d.f141794a, 3)) {
                    Log.d(C38880d.f141794a, "Failed to obtain ByteBuffer for file", e11);
                }
                aVar.mo17641e(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public a(File file) {
            this.f141795a = file;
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
    /* renamed from: p3.d$b */
    public static class b implements InterfaceC38891o<File, ByteBuffer> {
        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<File, ByteBuffer> mo105584b(@NonNull C38894r c38894r) {
            return new C38880d();
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull File file) {
        return true;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<ByteBuffer> mo105579a(@NonNull File file, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(file), new a(file));
    }
}
