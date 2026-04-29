package com.chaoxing.mobile.webapp;

import android.webkit.WebBackForwardList;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23296s {

    /* renamed from: b */
    public static final String f85913b = "#NEXTFUNC";

    /* renamed from: c */
    public static final String f85914c = "#INNER";

    /* renamed from: a */
    public WebClient f85915a;

    /* renamed from: c */
    public final int m93331c() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.f85915a.m106541k().copyBackForwardList();
        String url = (webBackForwardListCopyBackForwardList == null || webBackForwardListCopyBackForwardList.getCurrentItem() == null) ? null : webBackForwardListCopyBackForwardList.getCurrentItem().getUrl();
        int i11 = 0;
        if (url != null && url.contains(f85914c)) {
            for (int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex(); currentIndex >= 0 && webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex).getUrl().contains(f85914c); currentIndex--) {
                i11--;
            }
        }
        return i11;
    }

    /* renamed from: d */
    public boolean m93332d() {
        WebBackForwardList webBackForwardListCopyBackForwardList = this.f85915a.m106541k().copyBackForwardList();
        for (int i11 = 1; i11 <= webBackForwardListCopyBackForwardList.getCurrentIndex(); i11++) {
            String url = webBackForwardListCopyBackForwardList.getItemAtIndex(i11).getUrl();
            if (url != null && !url.contains(f85914c)) {
                return false;
            }
        }
        return true;
    }

    public C23296s(WebClient webClient) {
        this.f85915a = webClient;
    }

    /* renamed from: a */
    public boolean m93329a() {
        if (m93332d()) {
            return false;
        }
        int iM93331c = m93331c() - 1;
        this.f85915a.m106544n(iM93331c);
        if (iM93331c >= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public boolean m93330b() {
        if (m93331c() - 1 < 0 && !m93332d()) {
            return true;
        }
        return false;
    }
}
