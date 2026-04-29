package p849p3;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p040b4.C2867e;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38882f<Data> implements InterfaceC38890n<File, Data> {

    /* renamed from: b */
    public static final String f141804b = "FileLoader";

    /* renamed from: a */
    public final d<Data> f141805a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$a */
    public static class a<Data> implements InterfaceC38891o<File, Data> {

        /* renamed from: a */
        public final d<Data> f141806a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public final InterfaceC38890n<File, Data> mo105584b(@NonNull C38894r c38894r) {
            return new C38882f(this.f141806a);
        }

        public a(d<Data> dVar) {
            this.f141806a = dVar;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public final void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$b */
    public static class b extends a<ParcelFileDescriptor> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.f$b$a */
        public class a implements d<ParcelFileDescriptor> {
            @Override // p849p3.C38882f.d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo158772a() {
                return ParcelFileDescriptor.class;
            }

            @Override // p849p3.C38882f.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo158773b(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // p849p3.C38882f.d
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
    public static final class c<Data> implements InterfaceC5423d<Data> {

        /* renamed from: a */
        public final File f141807a;

        /* renamed from: b */
        public final d<Data> f141808b;

        /* renamed from: c */
        public Data f141809c;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo17628a() {
            return this.f141808b.mo158772a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
            Data data = this.f141809c;
            if (data != null) {
                try {
                    this.f141808b.close(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super Data> aVar) {
            try {
                Data dataMo158773b = this.f141808b.mo158773b(this.f141807a);
                this.f141809c = dataMo158773b;
                aVar.mo17640d(dataMo158773b);
            } catch (FileNotFoundException e11) {
                if (Log.isLoggable(C38882f.f141804b, 3)) {
                    Log.d(C38882f.f141804b, "Failed to open file", e11);
                }
                aVar.mo17641e(e11);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public c(File file, d<Data> dVar) {
            this.f141807a = file;
            this.f141808b = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$d */
    public interface d<Data> {
        /* renamed from: a */
        Class<Data> mo158772a();

        /* renamed from: b */
        Data mo158773b(File file) throws FileNotFoundException;

        void close(Data data) throws IOException;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.f$e */
    public static class e extends a<InputStream> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: p3.f$e$a */
        public class a implements d<InputStream> {
            @Override // p849p3.C38882f.d
            /* renamed from: a */
            public Class<InputStream> mo158772a() {
                return InputStream.class;
            }

            @Override // p849p3.C38882f.d
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream mo158773b(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }

            @Override // p849p3.C38882f.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull File file) {
        return true;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull File file, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(file), new c(file, this.f141805a));
    }

    public C38882f(d<Data> dVar) {
        this.f141805a = dVar;
    }
}
