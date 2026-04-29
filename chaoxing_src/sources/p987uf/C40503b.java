package p987uf;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.chaoxing.gallery.AbsCropHandler;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.theartofdev.edmodo.cropper.CropImage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40503b extends AbsCropHandler {
    @Override // com.chaoxing.gallery.AbsCropHandler
    /* renamed from: c */
    public boolean mo27579c(int requestCode, int resultCode, Intent data) {
        if (requestCode != 203) {
            return false;
        }
        CropImage.ActivityResult activityResultM123342c = CropImage.m123342c(data);
        if (resultCode != -1) {
            return true;
        }
        m27578b(activityResultM123342c.getUri());
        return true;
    }

    @Override // com.chaoxing.gallery.AbsCropHandler
    /* renamed from: e */
    public void mo27581e(final Activity activity, final Uri uri, final CropConfig cropConfig) {
        if (cropConfig == null || !cropConfig.supportCrop) {
            return;
        }
        final int i11 = cropConfig.aspectRatioX;
        final int i12 = cropConfig.aspectRatioY;
        if (cropConfig.supportSettingSize) {
            C15916q.m61446l(activity.getApplicationContext(), uri).observe((AppCompatActivity) activity, new Observer() { // from class: uf.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C40503b.m164889f(i11, i12, activity, uri, cropConfig, (Integer) obj);
                }
            });
        } else {
            C15916q.m61437c(activity, uri.toString(), i11, i12, cropConfig.supportFitScreenWidth ? 1 : 0, 203);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m164889f(int i11, int i12, Activity activity, Uri uri, CropConfig cropConfig, Integer num) {
        if (num.intValue() < 0) {
            return;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = num.intValue();
        if (i11 != i12) {
            iIntValue2 = (int) (iIntValue / (i11 / i12));
        }
        C15916q.m61439e(activity, uri.toString(), i11, i12, iIntValue, iIntValue2, cropConfig.supportFitScreenWidth ? 1 : 0, 203);
    }
}
