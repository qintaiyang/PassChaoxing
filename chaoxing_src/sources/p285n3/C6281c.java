package p285n3;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.C4900g;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6281c implements InterfaceC4897d<InputStream> {

    /* renamed from: d */
    public static final String f19336d = "MediaStoreThumbFetcher";

    /* renamed from: a */
    public final Uri f19337a;

    /* renamed from: b */
    public final C6283e f19338b;

    /* renamed from: c */
    public InputStream f19339c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n3.c$a */
    public static class a implements InterfaceC6282d {

        /* renamed from: b */
        public static final String[] f19340b = {"_data"};

        /* renamed from: c */
        public static final String f19341c = "kind = 1 AND image_id = ?";

        /* renamed from: a */
        public final ContentResolver f19342a;

        public a(ContentResolver contentResolver) {
            this.f19342a = contentResolver;
        }

        @Override // p285n3.InterfaceC6282d
        /* renamed from: a */
        public Cursor mo20983a(Uri uri) {
            return this.f19342a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f19340b, f19341c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n3.c$b */
    public static class b implements InterfaceC6282d {

        /* renamed from: b */
        public static final String[] f19343b = {"_data"};

        /* renamed from: c */
        public static final String f19344c = "kind = 1 AND video_id = ?";

        /* renamed from: a */
        public final ContentResolver f19345a;

        public b(ContentResolver contentResolver) {
            this.f19345a = contentResolver;
        }

        @Override // p285n3.InterfaceC6282d
        /* renamed from: a */
        public Cursor mo20983a(Uri uri) {
            return this.f19345a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f19343b, f19344c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* renamed from: e */
    public static C6281c m20980e(Context context, Uri uri) {
        return m20979d(context, uri, new a(context.getContentResolver()));
    }

    /* renamed from: f */
    public static C6281c m20981f(Context context, Uri uri) {
        return m20979d(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo14358a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: b */
    public void mo14363b() throws IOException {
        InputStream inputStream = this.f19339c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: g */
    public final InputStream m20982g() throws Throwable {
        InputStream inputStreamM20987d = this.f19338b.m20987d(this.f19337a);
        int iM20984a = inputStreamM20987d != null ? this.f19338b.m20984a(this.f19337a) : -1;
        return iM20984a != -1 ? new C4900g(inputStreamM20987d, iM20984a) : inputStreamM20987d;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @VisibleForTesting
    public C6281c(Uri uri, C6283e c6283e) {
        this.f19337a = uri;
        this.f19338b = c6283e;
    }

    /* renamed from: d */
    public static C6281c m20979d(Context context, Uri uri, InterfaceC6282d interfaceC6282d) {
        return new C6281c(uri, new C6283e(ComponentCallbacks2C4877c.m14090e(context).m14110n().m14057g(), interfaceC6282d, ComponentCallbacks2C4877c.m14090e(context).m14105g(), context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: c */
    public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamM20982g = m20982g();
            this.f19339c = inputStreamM20982g;
            aVar.mo14370d(inputStreamM20982g);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable(f19336d, 3)) {
                Log.d(f19336d, "Failed to find thumbnail file", e10);
            }
            aVar.mo14371e(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    public void cancel() {
    }
}
