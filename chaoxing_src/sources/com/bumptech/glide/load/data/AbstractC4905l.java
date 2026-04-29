package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4905l<T> implements InterfaceC4897d<T> {

    /* renamed from: d */
    public static final String f14108d = "LocalUriFetcher";

    /* renamed from: a */
    public final Uri f14109a;

    /* renamed from: b */
    public final ContentResolver f14110b;

    /* renamed from: c */
    public T f14111c;

    /* renamed from: d */
    public abstract void mo14359d(T t9) throws IOException;

    /* renamed from: e */
    public abstract T mo14360e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: b */
    public void mo14363b() {
        T t9 = this.f14111c;
        if (t9 != null) {
            try {
                mo14359d(t9);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    /* renamed from: c */
    public final void mo14364c(@NonNull Priority priority, @NonNull InterfaceC4897d.a<? super T> aVar) {
        try {
            T tMo14360e = mo14360e(this.f14109a, this.f14110b);
            this.f14111c = tMo14360e;
            aVar.mo14370d(tMo14360e);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable(f14108d, 3)) {
                Log.d(f14108d, "Failed to open Uri", e10);
            }
            aVar.mo14371e(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    public AbstractC4905l(ContentResolver contentResolver, Uri uri) {
        this.f14110b = contentResolver;
        this.f14109a = uri;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d
    public void cancel() {
    }
}
