package com.chaoxing.imageeditlibrary.editimage.fragment;

import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.imageeditlibrary.editimage.contorl.SaveMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class BaseEditFragment extends BaseFragment {

    /* renamed from: e */
    public EditImageActivity f24092e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.editimage.fragment.BaseEditFragment$a */
    public static /* synthetic */ class C7537a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24093a;

        static {
            int[] iArr = new int[SaveMode.EditMode.values().length];
            f24093a = iArr;
            try {
                iArr[SaveMode.EditMode.PAINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        int i11 = C7537a.f24093a[SaveMode.m28171a().m28172b().ordinal()];
    }
}
