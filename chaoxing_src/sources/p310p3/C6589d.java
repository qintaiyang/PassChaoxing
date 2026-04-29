package p310p3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p017b4.C2599e;
import p028c4.C2658a;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6589d implements InterfaceC6599n<File, ByteBuffer> {

    /* renamed from: a */
    public static final String f19894a = "ByteBufferFileLoader";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.d$a */
    public static final class a implements InterfaceC4897d<ByteBuffer> {

        /* renamed from: a */
        public final File f19895a;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo14358a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super ByteBuffer> aVar) {
            try {
                aVar.mo14370d(C2658a.m2103a(this.f19895a));
            } catch (IOException e10) {
                if (Log.isLoggable(C6589d.f19894a, 3)) {
                    Log.d(C6589d.f19894a, "Failed to obtain ByteBuffer for file", e10);
                }
                aVar.mo14371e(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public a(File file) {
            this.f19895a = file;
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
    /* renamed from: p3.d$b */
    public static class b implements InterfaceC6600o<File, ByteBuffer> {
        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<File, ByteBuffer> mo21650b(@NonNull C6603r c6603r) {
            return new C6589d();
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull File file) {
        return true;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<ByteBuffer> mo21645a(@NonNull File file, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(file), new a(file));
    }
}
