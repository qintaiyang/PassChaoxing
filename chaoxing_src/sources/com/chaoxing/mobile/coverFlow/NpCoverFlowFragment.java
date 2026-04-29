package com.chaoxing.mobile.coverFlow;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import bw.C3030c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.coverFlow.CoverFlowFragment;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41657m;
import p1135yv.InterfaceC41779f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NpCoverFlowFragment extends CoverFlowFragment {

    /* renamed from: n */
    public List<RssChannelInfo> f41358n;

    /* renamed from: o */
    public C41657m f41359o;

    /* renamed from: p */
    public C12028c<RssChannelInfo> f41360p;

    /* renamed from: q */
    public C25836a f41361q = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.coverFlow.NpCoverFlowFragment$a */
    public class C12024a extends C26058b {
        public C12024a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            NpCoverFlowFragment.this.f41360p.notifyDataSetChanged();
            if (NpCoverFlowFragment.this.f41358n.size() > 2) {
                NpCoverFlowFragment.this.f41335e.setSelection(1, true);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            NpCoverFlowFragment.this.f41358n.clear();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
            NpCoverFlowFragment.this.f41358n.add(rssChannelInfo);
            NpCoverFlowFragment.this.m46352n9(rssChannelInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.coverFlow.NpCoverFlowFragment$b */
    public class C12025b implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f41363a;

        public C12025b(final String val$path) {
            this.f41363a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f41363a);
                NpCoverFlowFragment.this.f41335e.requestLayout();
                NpCoverFlowFragment.this.f41360p.notifyDataSetChanged();
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* renamed from: p9 */
    public static NpCoverFlowFragment m46351p9() {
        NpCoverFlowFragment npCoverFlowFragment = new NpCoverFlowFragment();
        Bundle arguments = npCoverFlowFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        npCoverFlowFragment.setArguments(arguments);
        return npCoverFlowFragment;
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment
    /* renamed from: i9 */
    public void mo46342i9() {
        if (this.f41358n.size() > 0) {
            this.f41335e.onKeyDown(22, null);
        }
    }

    /* renamed from: o9 */
    public void m46353o9() {
        C41657m c41657m = new C41657m(new C12024a());
        this.f41359o = c41657m;
        c41657m.m106456f(C21883s.m86662E6());
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C41657m c41657m = this.f41359o;
        if (c41657m != null && !c41657m.m106461l()) {
            this.f41359o.m106455d(true);
        }
        super.onDestroy();
    }

    /* renamed from: n9 */
    public final void m46352n9(RssChannelInfo channelInfo) {
        String strM4694c = C3030c.m4694c(channelInfo.getImgUrl());
        if (!C26117w.m106865q(strM4694c) && !new File(strM4694c).exists()) {
            this.f41361q.m105607l(channelInfo.getImgUrl(), new C12025b(strM4694c));
        }
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f41358n = new ArrayList();
        C12028c<RssChannelInfo> c12028c = new C12028c<>(getActivity(), this.f41358n, 1);
        this.f41360p = c12028c;
        this.f41335e.setAdapter((SpinnerAdapter) c12028c);
        m46353o9();
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        int size;
        RssChannelInfo rssChannelInfo;
        CoverFlowFragment.InterfaceC12022c interfaceC12022c;
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        if (this.f41358n.size() > 0 && (size = arg2 % this.f41358n.size()) < this.f41358n.size() && (rssChannelInfo = this.f41358n.get(size)) != null && (interfaceC12022c = this.f41342l) != null) {
            interfaceC12022c.mo43985X1(rssChannelInfo);
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
