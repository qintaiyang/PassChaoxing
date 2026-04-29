package p872q3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p040b4.C2867e;
import p758m3.C37615e;
import p775n3.C37860b;
import p849p3.C38894r;
import p849p3.InterfaceC38890n;
import p849p3.InterfaceC38891o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(29)
/* renamed from: q3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39180f<DataT> implements InterfaceC38890n<Uri, DataT> {

    /* renamed from: a */
    public final Context f142458a;

    /* renamed from: b */
    public final InterfaceC38890n<File, DataT> f142459b;

    /* renamed from: c */
    public final InterfaceC38890n<Uri, DataT> f142460c;

    /* renamed from: d */
    public final Class<DataT> f142461d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.f$a */
    public static abstract class a<DataT> implements InterfaceC38891o<Uri, DataT> {

        /* renamed from: a */
        public final Context f142462a;

        /* renamed from: b */
        public final Class<DataT> f142463b;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public final InterfaceC38890n<Uri, DataT> mo105584b(@NonNull C38894r c38894r) {
            return new C39180f(this.f142462a, c38894r.m158826d(File.class, this.f142463b), c38894r.m158826d(Uri.class, this.f142463b), this.f142463b);
        }

        public a(Context context, Class<DataT> cls) {
            this.f142462a = context;
            this.f142463b = cls;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public final void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(29)
    /* renamed from: q3.f$b */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(29)
    /* renamed from: q3.f$c */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.f$d */
    public static final class d<DataT> implements InterfaceC5423d<DataT> {

        /* renamed from: k */
        public static final String[] f142464k = {"_data"};

        /* renamed from: a */
        public final Context f142465a;

        /* renamed from: b */
        public final InterfaceC38890n<File, DataT> f142466b;

        /* renamed from: c */
        public final InterfaceC38890n<Uri, DataT> f142467c;

        /* renamed from: d */
        public final Uri f142468d;

        /* renamed from: e */
        public final int f142469e;

        /* renamed from: f */
        public final int f142470f;

        /* renamed from: g */
        public final C37615e f142471g;

        /* renamed from: h */
        public final Class<DataT> f142472h;

        /* renamed from: i */
        public volatile boolean f142473i;

        /* renamed from: j */
        @Nullable
        public volatile InterfaceC5423d<DataT> f142474j;

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        public void cancel() {
            this.f142473i = true;
            InterfaceC5423d<DataT> interfaceC5423d = this.f142474j;
            if (interfaceC5423d != null) {
                interfaceC5423d.cancel();
            }
        }

        @NonNull
        /* renamed from: g */
        public final File m159597g(Uri uri) throws FileNotFoundException {
            try {
                Cursor cursorQuery = this.f142465a.getContentResolver().query(uri, f142464k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo17628a() {
            return this.f142472h;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: b */
        public void mo17633b() {
            InterfaceC5423d<DataT> interfaceC5423d = this.f142474j;
            if (interfaceC5423d != null) {
                interfaceC5423d.mo17633b();
            }
        }

        /* renamed from: f */
        public final boolean m159596f() {
            return this.f142465a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public d(Context context, InterfaceC38890n<File, DataT> interfaceC38890n, InterfaceC38890n<Uri, DataT> interfaceC38890n2, Uri uri, int i11, int i12, C37615e c37615e, Class<DataT> cls) {
            this.f142465a = context.getApplicationContext();
            this.f142466b = interfaceC38890n;
            this.f142467c = interfaceC38890n2;
            this.f142468d = uri;
            this.f142469e = i11;
            this.f142470f = i12;
            this.f142471g = c37615e;
            this.f142472h = cls;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d
        /* renamed from: c */
        public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super DataT> aVar) {
            try {
                InterfaceC5423d<DataT> interfaceC5423dM159595e = m159595e();
                if (interfaceC5423dM159595e == null) {
                    aVar.mo17641e(new IllegalArgumentException("Failed to build fetcher for: " + this.f142468d));
                    return;
                }
                this.f142474j = interfaceC5423dM159595e;
                if (this.f142473i) {
                    cancel();
                } else {
                    interfaceC5423dM159595e.mo17634c(priority, aVar);
                }
            } catch (FileNotFoundException e11) {
                aVar.mo17641e(e11);
            }
        }

        @Nullable
        /* renamed from: d */
        public final InterfaceC38890n.a<DataT> m159594d() throws FileNotFoundException {
            Uri requireOriginal;
            if (Environment.isExternalStorageLegacy()) {
                return this.f142466b.mo105579a(m159597g(this.f142468d), this.f142469e, this.f142470f, this.f142471g);
            }
            if (m159596f()) {
                requireOriginal = MediaStore.setRequireOriginal(this.f142468d);
            } else {
                requireOriginal = this.f142468d;
            }
            return this.f142467c.mo105579a(requireOriginal, this.f142469e, this.f142470f, this.f142471g);
        }

        @Nullable
        /* renamed from: e */
        public final InterfaceC5423d<DataT> m159595e() throws FileNotFoundException {
            InterfaceC38890n.a<DataT> aVarM159594d = m159594d();
            if (aVarM159594d != null) {
                return aVarM159594d.f141843c;
            }
            return null;
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<DataT> mo105579a(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        return new InterfaceC38890n.a<>(new C2867e(uri), new d(this.f142458a, this.f142459b, this.f142460c, uri, i11, i12, c37615e, this.f142461d));
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C37860b.m155817b(uri);
    }

    public C39180f(Context context, InterfaceC38890n<File, DataT> interfaceC38890n, InterfaceC38890n<Uri, DataT> interfaceC38890n2, Class<DataT> cls) {
        this.f142458a = context.getApplicationContext();
        this.f142459b = interfaceC38890n;
        this.f142460c = interfaceC38890n2;
        this.f142461d = cls;
    }
}
