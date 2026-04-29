package p987uf;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.gallery.AbsEditHandler;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.mobile.main.branch.C16960q;
import ie.C33960f;
import java.io.File;
import p681jc.C35133c;
import p878q9.C39258a;
import p878q9.C39260c;
import p878q9.C39261d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40505d extends AbsEditHandler {

    /* renamed from: b */
    public static final int f147855b = 40961;

    /* renamed from: f */
    public static /* synthetic */ void m164890f(Activity activity, UriFile uriFile) {
        if (uriFile == null) {
            return;
        }
        String strM159710c = C39260c.m159710c(uriFile.getName());
        if (C33960f.m137127c(strM159710c)) {
            return;
        }
        String str = C39258a.m159705g(activity, "image", new String[0]).getDirectory().getAbsolutePath() + "/" + C39261d.m159734k(strM159710c);
        EditorParams editorParams = new EditorParams();
        editorParams.setImageUri(uriFile.getUri());
        editorParams.setShowMenu(0);
        editorParams.setInsertGallery(C16960q.m65651a().m65653c(activity));
        editorParams.setOutputPath(str);
        activity.startActivityForResult(C35133c.m139305e(activity, editorParams), 40961);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.gallery.AbsEditHandler
    /* renamed from: e */
    public void mo27587e(final Activity activity, Uri uri) {
        if (uri == null) {
            return;
        }
        if (UriFile.isFileUri(uri) || UriFile.isMediaUri(uri)) {
            UriFile.factory().mo22841d().mo22828a(activity, uri).observe((LifecycleOwner) activity, new Observer() { // from class: uf.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C40505d.m164890f(activity, (UriFile) obj);
                }
            });
        }
    }

    /* renamed from: g */
    public final String m164891g(String[] split) {
        if (split == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < split.length - 1; i11++) {
            sb2.append(split[i11]);
        }
        return sb2.toString();
    }

    @Override // com.chaoxing.gallery.AbsEditHandler
    /* renamed from: c */
    public boolean mo27585c(int requestCode, int resultCode, Intent data) {
        if (requestCode == 40961 && data != null && resultCode == -1) {
            boolean booleanExtra = data.getBooleanExtra(EditImageActivity.f23952W, false);
            String stringExtra = data.getStringExtra(EditImageActivity.f23951V);
            if (booleanExtra && C33960f.m137137m(stringExtra)) {
                File file = new File(stringExtra);
                if (file.exists()) {
                    m27584b(Uri.fromFile(file));
                    return true;
                }
            }
        }
        return false;
    }
}
