package p014aj;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.group.topic.SelectSmailAndTransBgActivity;
import sc.InterfaceC40042a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: aj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0155a implements InterfaceC40042a {
    @Override // sc.InterfaceC40042a
    /* renamed from: a */
    public void mo883a(Fragment fragment, int requestCode) {
        fragment.startActivityForResult(new Intent(fragment.getContext(), (Class<?>) SelectSmailAndTransBgActivity.class), requestCode);
        if (fragment.getContext() instanceof Activity) {
            fragment.getActivity().overridePendingTransition(0, 0);
        }
    }
}
