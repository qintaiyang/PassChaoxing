package gn;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.study.home.mainpage.p253ui.HomeMicroAppFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_HOMEPAGE_PARAMS")
/* renamed from: gn.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33373a extends AbstractC22898a {
    public C33373a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137137m(value)) {
            try {
                boolean z11 = false;
                int iOptInt = new JSONObject(value).optInt("status", 0);
                WebAppViewerFragment webAppViewerFragment = this.f84531b;
                if (webAppViewerFragment != null) {
                    Fragment parentFragment = webAppViewerFragment.getParentFragment();
                    if (parentFragment instanceof HomeMicroAppFragment) {
                        HomeMicroAppFragment homeMicroAppFragment = (HomeMicroAppFragment) parentFragment;
                        if (iOptInt == 1) {
                            z11 = true;
                        }
                        homeMicroAppFragment.m88598v9(z11);
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
