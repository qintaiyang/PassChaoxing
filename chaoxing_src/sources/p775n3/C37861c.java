package p775n3;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.C5426g;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37861c implements InterfaceC5423d<InputStream> {

    /* renamed from: d */
    public static final String f139808d = "MediaStoreThumbFetcher";

    /* renamed from: a */
    public final Uri f139809a;

    /* renamed from: b */
    public final C37863e f139810b;

    /* renamed from: c */
    public InputStream f139811c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n3.c$a */
    public static class a implements InterfaceC37862d {

        /* renamed from: b */
        public static final String[] f139812b = {"_data"};

        /* renamed from: c */
        public static final String f139813c = "kind = 1 AND image_id = ?";

        /* renamed from: a */
        public final ContentResolver f139814a;

        public a(ContentResolver contentResolver) {
            this.f139814a = contentResolver;
        }

        @Override // p775n3.InterfaceC37862d
        /* renamed from: a */
        public Cursor mo155825a(Uri uri) {
            return this.f139814a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f139812b, f139813c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n3.c$b */
    public static class b implements InterfaceC37862d {

        /* renamed from: b */
        public static final String[] f139815b = {"_data"};

        /* renamed from: c */
        public static final String f139816c = "kind = 1 AND video_id = ?";

        /* renamed from: a */
        public final ContentResolver f139817a;

        public b(ContentResolver contentResolver) {
            this.f139817a = contentResolver;
        }

        @Override // p775n3.InterfaceC37862d
        /* renamed from: a */
        public Cursor mo155825a(Uri uri) {
            return this.f139817a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f139815b, f139816c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* renamed from: e */
    public static C37861c m155822e(Context context, Uri uri) {
        return m155821d(context, uri, new a(context.getContentResolver()));
    }

    /* renamed from: f */
    public static C37861c m155823f(Context context, Uri uri) {
        return m155821d(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo17628a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: b */
    public void mo17633b() throws IOException {
        InputStream inputStream = this.f139811c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: g */
    public final InputStream m155824g() throws Throwable {
        InputStream inputStreamM155829d = this.f139810b.m155829d(this.f139809a);
        int iM155826a = inputStreamM155829d != null ? this.f139810b.m155826a(this.f139809a) : -1;
        return iM155826a != -1 ? new C5426g(inputStreamM155829d, iM155826a) : inputStreamM155829d;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @VisibleForTesting
    public C37861c(Uri uri, C37863e c37863e) {
        this.f139809a = uri;
        this.f139810b = c37863e;
    }

    /* renamed from: d */
    public static C37861c m155821d(Context context, Uri uri, InterfaceC37862d interfaceC37862d) {
        return new C37861c(uri, new C37863e(ComponentCallbacks2C5403c.m17360e(context).m17380n().m17327g(), interfaceC37862d, ComponentCallbacks2C5403c.m17360e(context).m17375g(), context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    /* renamed from: c */
    public void mo17634c(@NonNull Priority priority, @NonNull InterfaceC5423d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamM155824g = m155824g();
            this.f139811c = inputStreamM155824g;
            aVar.mo17640d(inputStreamM155824g);
        } catch (FileNotFoundException e11) {
            if (Log.isLoggable(f139808d, 3)) {
                Log.d(f139808d, "Failed to find thumbnail file", e11);
            }
            aVar.mo17641e(e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    public void cancel() {
    }
}
