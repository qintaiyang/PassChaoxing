package p310p3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.File;
import java.io.FileNotFoundException;
import p017b4.C2599e;
import p275m3.C6226e;
import p285n3.C6280b;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6596k implements InterfaceC6599n<Uri, File> {

    /* renamed from: a */
    public final Context f19929a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.k$a */
    public static final class a implements InterfaceC6600o<Uri, File> {

        /* renamed from: a */
        public final Context f19930a;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Uri, File> mo21650b(C6603r c6603r) {
            return new C6596k(this.f19930a);
        }

        public a(Context context) {
            this.f19930a = context;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.k$b */
    public static class b implements InterfaceC4897d<File> {

        /* renamed from: c */
        public static final String[] f19931c = {"_data"};

        /* renamed from: a */
        public final Context f19932a;

        /* renamed from: b */
        public final Uri f19933b;

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        /* renamed from: a */
        public Class<File> mo14358a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: c */
        public void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super File> aVar) {
            Cursor cursorQuery = this.f19932a.getContentResolver().query(this.f19933b, f19931c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.mo14370d(new File(string));
                return;
            }
            aVar.mo14371e(new FileNotFoundException("Failed to find file path for: " + this.f19933b));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        public b(Context context, Uri uri) {
            this.f19932a = context;
            this.f19933b = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        /* renamed from: b */
        public void mo14363b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d
        public void cancel() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<File> mo21645a(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        return new InterfaceC6599n.a<>(new C2599e(uri), new b(this.f19929a, uri));
    }

    public C6596k(Context context) {
        this.f19929a = context;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Uri uri) {
        return C6280b.m20975b(uri);
    }
}
