package p820ol;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.contentcenter.audio.p220ui.ContentCenterAudioActivity;
import com.chaoxing.mobile.contentcenter.p222ui.ContentCenterResourceActivity;
import com.chaoxing.mobile.contentcenter.video.p223ui.ContentCenterVideoActivity;
import com.chaoxing.mobile.main.subscribemarket.p234ui.AppSubscribeMarketActivity;
import com.chaoxing.mobile.main.subscribemarket.p234ui.NpSubscribeMarketActivity;
import com.chaoxing.mobile.main.subscribemarket.p234ui.RssSubscribeMarketActivity;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.market.ResourceMarketFragment;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewerFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ol.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C38254a {

    /* renamed from: a */
    public Activity f141164a;

    /* renamed from: b */
    public ChildFragment.InterfaceC6755a f141165b;

    /* renamed from: a */
    public final Intent m157936a() {
        Intent intent = new Intent(this.f141164a, (Class<?>) ContentCenterAudioActivity.class);
        RssCataInfo rssCataInfo = new RssCataInfo();
        rssCataInfo.setCataName("有声读物");
        rssCataInfo.setResourceType(4);
        rssCataInfo.setCataId("-4");
        intent.putExtra("cata", rssCataInfo);
        return intent;
    }

    /* renamed from: b */
    public Intent m157937b() {
        Intent intent = new Intent(this.f141164a, (Class<?>) ContentCenterResourceActivity.class);
        Activity activity = this.f141164a;
        intent.putExtra("url", C21883s.m87293v7(activity, activity.getString(C8207R.string.app_cataid_library)));
        intent.putExtra("title", "图书馆市场");
        intent.putExtra("resType", 15);
        intent.putExtra("isCata", 0);
        return intent;
    }

    /* renamed from: c */
    public final Intent m157938c() {
        Intent intent = new Intent(this.f141164a, (Class<?>) ContentCenterVideoActivity.class);
        RssCataInfo rssCataInfo = new RssCataInfo();
        rssCataInfo.setCataName("视频");
        rssCataInfo.setResourceType(3);
        rssCataInfo.setCataId("-3");
        intent.putExtra("cata", rssCataInfo);
        return intent;
    }

    /* renamed from: h */
    public void m157943h(Intent intent) {
        this.f141164a.startActivity(intent);
    }

    public C38254a(Activity mActivity, ChildFragment.InterfaceC6755a onStartFragmentInChildListener) {
        this.f141164a = mActivity;
        this.f141165b = onStartFragmentInChildListener;
    }

    /* renamed from: d */
    public final Fragment m157939d(AppInfo appInfo) {
        int useClientTool = appInfo.getUseClientTool();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(useClientTool);
        webViewerParams.setUrl(appInfo.getUrl());
        webViewerParams.setTitle(appInfo.getName());
        if (useClientTool == 2) {
            return WebAppCommonViewerFragment.m93434qa(webViewerParams);
        }
        return WebAppViewerFragment.m93488qa(webViewerParams);
    }

    /* renamed from: e */
    public final Intent m157940e(AppInfo appInfo) {
        Intent intent;
        int useClientTool = appInfo.getUseClientTool();
        if (useClientTool == 2) {
            intent = new Intent(this.f141164a, (Class<?>) WebAppCommonViewer.class);
        } else {
            intent = new Intent(this.f141164a, (Class<?>) WebAppViewerActivity.class);
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(useClientTool);
        webViewerParams.setUrl(appInfo.getUrl());
        webViewerParams.setTitle(appInfo.getName());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        intent.putExtra("webViewerParams", webViewerParams);
        return intent;
    }

    /* renamed from: f */
    public void m157941f(AppInfo appInfo) {
        if (!C26117w.m106867s(appInfo.getMsg())) {
            C6518a.m23606k(this.f141164a.getApplicationContext(), appInfo.getMsg()).m23623s();
        }
        if (appInfo.getAvailable() != 0) {
            if (appInfo.getAppId().equals(this.f141164a.getString(C8207R.string.site_id_my_newspaper))) {
                m157943h(new Intent(this.f141164a, (Class<?>) NpSubscribeMarketActivity.class));
                return;
            }
            if (appInfo.getAppId().equals(this.f141164a.getString(C8207R.string.site_id_rss))) {
                m157943h(new Intent(this.f141164a, (Class<?>) RssSubscribeMarketActivity.class));
                return;
            }
            if (appInfo.getAppId().equals(this.f141164a.getString(C8207R.string.site_id_app))) {
                m157943h(new Intent(this.f141164a, (Class<?>) AppSubscribeMarketActivity.class));
                return;
            }
            if (appInfo.getAppId().equals(this.f141164a.getString(C8207R.string.site_id_my_video))) {
                m157943h(m157938c());
                return;
            }
            if (appInfo.getAppId().equals(this.f141164a.getString(C8207R.string.site_id_my_audio))) {
                m157943h(m157936a());
                return;
            }
            Fragment fragmentM157939d = m157939d(appInfo);
            ChildFragment.InterfaceC6755a interfaceC6755a = this.f141165b;
            if (interfaceC6755a != null) {
                interfaceC6755a.mo24543i7(fragmentM157939d);
            }
        }
    }

    /* renamed from: g */
    public void m157942g(Resource resource) {
        WebAppViewerFragment webAppViewerFragmentM93488qa;
        Intent intent;
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            FolderInfo folderInfoM82702u = ResourceClassBridge.m82702u(resource);
            if (folderInfoM82702u.getHasSubItem() == 0) {
                int useClientTool = folderInfoM82702u.getUseClientTool();
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUseClientTool(useClientTool);
                webViewerParams.setUrl(folderInfoM82702u.getResurl());
                webViewerParams.setTitle(folderInfoM82702u.getFolderName());
                if (useClientTool == 2) {
                    webAppViewerFragmentM93488qa = WebAppCommonViewerFragment.m93434qa(webViewerParams);
                } else {
                    webAppViewerFragmentM93488qa = WebAppViewerFragment.m93488qa(webViewerParams);
                }
                ChildFragment.InterfaceC6755a interfaceC6755a = this.f141165b;
                if (interfaceC6755a != null && webAppViewerFragmentM93488qa != null) {
                    interfaceC6755a.mo24543i7(webAppViewerFragmentM93488qa);
                    return;
                }
                if (useClientTool == 2) {
                    intent = new Intent(this.f141164a, (Class<?>) WebAppCommonViewer.class);
                } else {
                    intent = new Intent(this.f141164a, (Class<?>) WebAppViewerActivity.class);
                }
                intent.putExtra("webViewerParams", webViewerParams);
                m157943h(intent);
                return;
            }
            String strM87129k8 = C21883s.m87129k8(this.f141164a, folderInfoM82702u.getCfid());
            String folderName = folderInfoM82702u.getFolderName();
            ChildFragment.InterfaceC6755a interfaceC6755a2 = this.f141165b;
            if (interfaceC6755a2 != null) {
                interfaceC6755a2.mo24543i7(ResourceMarketFragment.m83819H9(strM87129k8, folderName));
                return;
            }
            Intent intent2 = new Intent(this.f141164a, (Class<?>) FragmentContainerActivity.class);
            intent2.putExtra("url", strM87129k8);
            intent2.putExtra("title", folderName);
            intent2.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, ResourceMarketFragment.class.getName());
            m157943h(intent2);
            return;
        }
        m157941f(ResourceClassBridge.m82701t(resource));
    }
}
