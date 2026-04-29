package p990uj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import fj.InterfaceC33090c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uj.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40530m {

    /* renamed from: a */
    public static final InterfaceC40530m f147901a = new a();

    /* renamed from: a */
    void mo63316a(Activity activity, Fragment fragment, Bundle args, int requestCode);

    /* renamed from: b */
    PopupWindow mo63317b(View rootView, String imageHtml, String path, int y11, boolean isEdit, Context context, InterfaceC33090c listener);

    /* renamed from: c */
    void mo63318c(Activity activity, Fragment fragment, String mImagePath, int resultImageType, int position, int requestCode);

    /* renamed from: d */
    void mo63319d(String path, InterfaceC10351d0 uploadFileToCloudListener);

    /* renamed from: e */
    String mo63320e(Intent data);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.m$a */
    public static class a implements InterfaceC40530m {
        @Override // p990uj.InterfaceC40530m
        /* renamed from: b */
        public PopupWindow mo63317b(View rootView, String imageHtml, String path, int y11, boolean isEdit, Context context, InterfaceC33090c listener) {
            return null;
        }

        @Override // p990uj.InterfaceC40530m
        /* renamed from: e */
        public String mo63320e(Intent data) {
            return null;
        }

        @Override // p990uj.InterfaceC40530m
        /* renamed from: d */
        public void mo63319d(String path, InterfaceC10351d0 uploadFileToCloudListener) {
        }

        @Override // p990uj.InterfaceC40530m
        /* renamed from: a */
        public void mo63316a(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        }

        @Override // p990uj.InterfaceC40530m
        /* renamed from: c */
        public void mo63318c(Activity activity, Fragment fragment, String mImagePath, int resultImageType, int position, int requestCode) {
        }
    }
}
