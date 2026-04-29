package md;

import ac.C0121a;
import android.app.Activity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.internal.AlbumOptions;
import p602gc.C33333c;
import p602gc.InterfaceC33332b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: md.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37735e implements InterfaceC33332b {
    @Override // p602gc.InterfaceC33332b
    /* renamed from: a */
    public boolean mo55420a(Activity activity, AlbumOptions albumOptions, C33333c c33333c) {
        if (c33333c.m135113a().isImage() && c33333c.m135115c() >= albumOptions.selectedImageMaxCount) {
            C6518a.m23606k(activity, String.format(activity.getString(C7441R.string.cx_gallery_tip_add_picture), Integer.valueOf(albumOptions.selectedMaxCount))).m23623s();
            return true;
        }
        if (c33333c.m135114b() < albumOptions.selectedMaxCount) {
            return false;
        }
        C6518a.m23606k(activity, String.format(activity.getString(C7441R.string.cx_gallery_tip_choose), Integer.valueOf(albumOptions.selectedMaxCount), C0121a.m610b(activity, albumOptions.selectMode))).m23623s();
        return true;
    }
}
