package com.chaoxing.mobile.main.p235ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.contentcenter.p222ui.ContentCenterResourceActivity;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.chaoxing.mobile.widget.DragGridView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.main.ui.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17124l implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Activity f61129a;

    /* renamed from: b */
    public C17123k f61130b;

    /* renamed from: c */
    public void m66369c(C17123k adapter) {
        this.f61130b = adapter;
    }

    /* renamed from: e */
    public void m66371e(Intent intent) {
        this.f61129a.startActivity(intent);
    }

    /* renamed from: f */
    public void m66372f() {
        Intent intent = new Intent(this.f61129a, (Class<?>) ContentCenterResourceActivity.class);
        intent.putExtra("url", C21883s.m87293v7(this.f61129a, "0"));
        intent.putExtra("title", "应用市场");
        intent.putExtra("resType", 15);
        intent.putExtra("isCata", 0);
        this.f61129a.startActivity(intent);
    }

    public C17124l(Activity mActivity) {
        this.f61129a = mActivity;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        DragGridView dragGridView = (DragGridView) parent;
        int headerViewCount = position - (dragGridView.getHeaderViewCount() * dragGridView.getNumColumns());
        if (headerViewCount >= 0 && headerViewCount < this.f61130b.getCount()) {
            if (this.f61130b.m66361e()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            IResourceInfo iResourceInfo = (IResourceInfo) this.f61130b.getItem(headerViewCount);
            if (iResourceInfo == null) {
                m66372f();
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (iResourceInfo instanceof AppInfo) {
                m66368b((AppInfo) iResourceInfo);
            } else if (iResourceInfo instanceof RssChannelInfo) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
                rssChannelInfo.setAddState(2);
                Intent intent = new Intent(this.f61129a, (Class<?>) RssChannelContentActivity.class);
                intent.putExtra("channelInfo", rssChannelInfo);
                this.f61129a.startActivity(intent);
                this.f61129a.overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
                C26112r.m106722I0(this.f61129a);
            }
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    /* renamed from: b */
    public void m66368b(AppInfo appInfo) {
    }

    /* renamed from: d */
    public void m66370d(ChildFragment.InterfaceC6755a onStartFragmentInChildListener) {
    }

    /* renamed from: a */
    public void m66367a() {
    }
}
