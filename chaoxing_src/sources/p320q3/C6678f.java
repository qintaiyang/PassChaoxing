package p320q3;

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
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p017b4.C2599e;
import p275m3.C6226e;
import p285n3.C6280b;
import p310p3.C6603r;
import p310p3.InterfaceC6599n;
import p310p3.InterfaceC6600o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(29)
/* renamed from: q3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6678f<DataT> implements InterfaceC6599n<Uri, DataT> {

    /* renamed from: a */
    public final Context f20143a;

    /* renamed from: b */
    public final InterfaceC6599n<File, DataT> f20144b;

    /* renamed from: c */
    public final InterfaceC6599n<Uri, DataT> f20145c;

    /* renamed from: d */
    public final Class<DataT> f20146d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q3.f$a */
    public static abstract class a<DataT> implements InterfaceC6600o<Uri, DataT> {

        /* renamed from: a */
        public final Context f20147a;

        /* renamed from: b */
        public final Class<DataT> f20148b;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public final InterfaceC6599n<Uri, DataT> mo21650b(@NonNull C6603r c6603r) {
            return new C6678f(this.f20147a, c6603r.m21720d(File.class, this.f20148b), c6603r.m21720d(Uri.class, this.f20148b), this.f20148b);
        }

        public a(Context context, Class<DataT> cls) {
            this.f20147a = context;
            this.f20148b = cls;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public final void mo21651c() {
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
    public static final class d<DataT> implements InterfaceC4897d<DataT> {

        /* renamed from: k */
        public static final String[] f20149k = {"_data"};

        /* renamed from: a */
        public final Context f20150a;

        /* renamed from: b */
        public final InterfaceC6599n<File, DataT> f20151b;

        /* renamed from: c */
        public final InterfaceC6599n<Uri, DataT> f20152c;

        /* renamed from: d */
        public final Uri f20153d;

        /* renamed from: e */
        public final int f20154e;

        /* renamed from: f */
        public final int f20155f;

        /* renamed from: g */
        public final C6226e f20156g;

        /* renamed from: h */
        public final Class<DataT> f20157h;

        /* renamed from: i */
        public volatile boolean f20158i;

        /* renamed from: j */
        @Nullable
        public volatile InterfaceC4897d<DataT> f20159j;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
            this.f20158i = true;
            InterfaceC4897d<DataT> interfaceC4897d = this.f20159j;
            if (interfaceC4897d != null) {
                interfaceC4897d.cancel();
            }
        }

        @NonNull
        /* renamed from: g */
        public final File m22059g(Uri uri) throws FileNotFoundException {
            try {
                Cursor cursorQuery = this.f20150a.getContentResolver().query(uri, f20149k, null, null, null);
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

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<DataT> mo14358a() {
            return this.f20157h;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
            InterfaceC4897d<DataT> interfaceC4897d = this.f20159j;
            if (interfaceC4897d != null) {
                interfaceC4897d.mo14363b();
            }
        }

        /* renamed from: f */
        public final boolean m22058f() {
            return this.f20150a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public d(Context context, InterfaceC6599n<File, DataT> interfaceC6599n, InterfaceC6599n<Uri, DataT> interfaceC6599n2, Uri uri, int i9, int i10, C6226e c6226e, Class<DataT> cls) {
            this.f20150a = context.getApplicationContext();
            this.f20151b = interfaceC6599n;
            this.f20152c = interfaceC6599n2;
            this.f20153d = uri;
            this.f20154e = i9;
            this.f20155f = i10;
            this.f20156g = c6226e;
            this.f20157h = cls;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super DataT> aVar) {
            try {
                InterfaceC4897d<DataT> interfaceC4897dM22057e = m22057e();
                if (interfaceC4897dM22057e == null) {
                    aVar.mo14371e(new IllegalArgumentException("Failed to build fetcher for: " + this.f20153d));
                    return;
                }
                this.f20159j = interfaceC4897dM22057e;
                if (this.f20158i) {
                    cancel();
                } else {
                    interfaceC4897dM22057e.mo14364c(priority, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.mo14371e(e10);
            }
        }

        @Nullable
        /* renamed from: d */
        public final InterfaceC6599n.a<DataT> m22056d() throws FileNotFoundException {
            Uri requireOriginal;
            if (Environment.isExternalStorageLegacy()) {
                return this.f20151b.mo21645a(m22059g(this.f20153d), this.f20154e, this.f20155f, this.f20156g);
            }
            if (m22058f()) {
                requireOriginal = MediaStore.setRequireOriginal(this.f20153d);
            } else {
                requireOriginal = this.f20153d;
            }
            return this.f20152c.mo21645a(requireOriginal, this.f20154e, this.f20155f, this.f20156g);
        }

        @Nullable
        /* renamed from: e */
        public final InterfaceC4897d<DataT> m22057e() throws FileNotFoundException {
            InterfaceC6599n.a<DataT> aVarM22056d = m22056d();
            if (aVarM22056d != null) {
                return aVarM22056d.f19943c;
            }
            return null;
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<DataT> mo21645a(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(uri), new d(this.f20143a, this.f20144b, this.f20145c, uri, i9, i10, c6226e, this.f20146d));
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C6280b.m20975b(uri);
    }

    public C6678f(Context context, InterfaceC6599n<File, DataT> interfaceC6599n, InterfaceC6599n<Uri, DataT> interfaceC6599n2, Class<DataT> cls) {
        this.f20143a = context.getApplicationContext();
        this.f20144b = interfaceC6599n;
        this.f20145c = interfaceC6599n2;
        this.f20146d = cls;
    }
}
