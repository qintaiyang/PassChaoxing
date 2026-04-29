package p512dc;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LiveData;
import com.chaoxing.gallery.AbsCropHandler;
import com.chaoxing.gallery.AbsEditHandler;
import com.chaoxing.gallery.album.widget.AlbumLazyFragment;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC32515a {
    /* renamed from: a */
    void mo41525a(boolean z11);

    /* renamed from: b */
    AbsCropHandler mo41526b();

    /* renamed from: c */
    LiveData<Boolean> mo41527c(Activity activity);

    /* renamed from: d */
    AlbumLazyFragment mo41528d(Uri uri);

    /* renamed from: e */
    AbsEditHandler mo41529e();

    Uri getUriForFile(Context context, File file);
}
