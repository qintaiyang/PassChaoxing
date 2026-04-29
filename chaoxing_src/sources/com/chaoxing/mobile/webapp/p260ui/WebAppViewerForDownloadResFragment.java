package com.chaoxing.mobile.webapp.p260ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12044b;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.downloadcenter.p227ui.DownloadCenterFragment;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import java.io.File;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppViewerForDownloadResFragment extends WebAppViewerFragment {

    /* renamed from: f1 */
    public C12049g f86019f1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.WebAppViewerForDownloadResFragment$a */
    public class DialogInterfaceOnClickListenerC23324a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23324a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            WebAppViewerForDownloadResFragment.this.m93470nb();
        }
    }

    /* renamed from: ob */
    public static WebAppViewerForDownloadResFragment m93468ob(WebViewerParams webViewerParams) {
        WebAppViewerForDownloadResFragment webAppViewerForDownloadResFragment = new WebAppViewerForDownloadResFragment();
        WebAppViewerFragment.m93482ea(webAppViewerForDownloadResFragment, webViewerParams);
        return webAppViewerForDownloadResFragment;
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: L9 */
    public void mo93469L9(View rootView) {
        this.f86019f1 = C12049g.m46431n(this.f86062i);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: S9 */
    public int mo46778S9() {
        return C8207R.layout.layout_webapp_downloadres;
    }

    /* renamed from: nb */
    public final void m93470nb() throws InterruptedException {
        String url = this.f86070q.getUrl();
        if (url != null) {
            int iIndexOf = C23218i.f85665p ? url.indexOf("/course_detail.html") : url.contains("index") ? url.indexOf("/index.html") : url.indexOf(C12044b.f41432e);
            if (iIndexOf == -1) {
                return;
            }
            File file = new File(url.substring(8, iIndexOf));
            String name = file.getName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file.getParent());
            String str = File.separator;
            sb2.append(str);
            sb2.append(C39258a.f142641e);
            sb2.append(str);
            sb2.append(name);
            sb2.append(".zip");
            String string = sb2.toString();
            if (file.exists()) {
                C22784o.m91409i(file);
                File file2 = new File(string);
                if (file2.exists()) {
                    C22784o.m91409i(file2);
                }
                DownloadTask downloadTask = new DownloadTask(name, null, null, null, null, null, 0);
                this.f86019f1.m46436e(downloadTask);
                this.f86019f1.m46435d(downloadTask);
                MyAndFriendsSubDataFragment.m84657yc(this.f86062i);
                DownloadCenterFragment.m46476Y9(this.f86062i);
                Intent intent = new Intent();
                intent.putExtra("taskId", name);
                this.f86062i.setResult(-1, intent);
            }
            this.f86062i.finish();
        }
    }

    /* renamed from: pb */
    public void m93471pb() {
        CustomerDialog customerDialog = new CustomerDialog(this.f86062i);
        customerDialog.setTitle("提示");
        customerDialog.m24858C("真的要删除已下载的专题吗?");
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC23324a()).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        getActivity().finish();
        m93555fb(mo93435la());
        return true;
    }
}
