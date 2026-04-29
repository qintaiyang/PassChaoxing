package k20;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import e20.InterfaceC32702f;
import i20.InterfaceC33808a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35244a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k20.a$a */
    public class a implements AppBarLayout.OnOffsetChangedListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC33808a f133137a;

        public a(InterfaceC33808a interfaceC33808a) {
            this.f133137a = interfaceC33808a;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i11) {
            this.f133137a.mo136840a(i11 >= 0, appBarLayout.getTotalScrollRange() + i11 <= 0);
        }
    }

    /* renamed from: a */
    public static void m140254a(View view, InterfaceC32702f interfaceC32702f, InterfaceC33808a interfaceC33808a) {
        try {
            if (view instanceof CoordinatorLayout) {
                interfaceC32702f.mo121902c().mo121820A(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new a(interfaceC33808a));
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
