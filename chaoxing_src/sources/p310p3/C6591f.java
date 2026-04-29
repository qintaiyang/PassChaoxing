package p310p3;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p017b4.C2599e;
import p179d1.C5684o;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6591f<Data> implements InterfaceC6599n<File, Data> {

    /* renamed from: b */
    public static final String f19904b = "FileLoader";

    /* renamed from: a */
    public final d<Data> f19905a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$a */
    public static class a<Data> implements InterfaceC6600o<File, Data> {

        /* renamed from: a */
        public final d<Data> f19906a;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public final InterfaceC6599n<File, Data> mo21650b(@NonNull C6603r c6603r) {
            return new C6591f(this.f19906a);
        }

        public a(d<Data> dVar) {
            this.f19906a = dVar;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public final void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$b */
    public static class b extends a<ParcelFileDescriptor> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.f$b$a */
        public class a implements d<ParcelFileDescriptor> {
            @Override // p310p3.C6591f.d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo21666a() {
                return ParcelFileDescriptor.class;
            }

            @Override // p310p3.C6591f.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo21667b(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, C5684o.f17438p);
            }

            @Override // p310p3.C6591f.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$c */
    public static final class c<Data> implements InterfaceC4897d<Data> {

        /* renamed from: a */
        public final File f19907a;

        /* renamed from: b */
        public final d<Data> f19908b;

        /* renamed from: c */
        public Data f19909c;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo14358a() {
            return this.f19908b.mo21666a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
            Data data = this.f19909c;
            if (data != null) {
                try {
                    this.f19908b.close(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super Data> aVar) {
            try {
                Data dataMo21667b = this.f19908b.mo21667b(this.f19907a);
                this.f19909c = dataMo21667b;
                aVar.mo14370d(dataMo21667b);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable(C6591f.f19904b, 3)) {
                    Log.d(C6591f.f19904b, "Failed to open file", e10);
                }
                aVar.mo14371e(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public c(File file, d<Data> dVar) {
            this.f19907a = file;
            this.f19908b = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$d */
    public interface d<Data> {
        /* renamed from: a */
        Class<Data> mo21666a();

        /* renamed from: b */
        Data mo21667b(File file) throws FileNotFoundException;

        void close(Data data) throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$e */
    public static class e extends a<InputStream> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.f$e$a */
        public class a implements d<InputStream> {
            @Override // p310p3.C6591f.d
            /* renamed from: a */
            public Class<InputStream> mo21666a() {
                return InputStream.class;
            }

            @Override // p310p3.C6591f.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream mo21667b(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }

            @Override // p310p3.C6591f.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull File file) {
        return true;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull File file, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(file), new c(file, this.f19905a));
    }

    public C6591f(d<Data> dVar) {
        this.f19905a = dVar;
    }
}
