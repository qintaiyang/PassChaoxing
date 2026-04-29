package com.chaoxing.mobile.microvideo.p236ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment;
import com.chaoxing.mobile.microvideo.MicroVideoInfo;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import p015ak.C0156a;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TittleVideoCategoryFragment extends AbstractRefreshGridFragment<MicroVideoInfo> {

    /* renamed from: y */
    public static final String f61418y = "TittleVideoCategoryFragment";

    /* renamed from: z */
    public static final String f61419z = "dataUrl";

    /* renamed from: v */
    public C0156a f61420v;

    /* renamed from: w */
    public ViewOnClickListenerC17180a f61421w;

    /* renamed from: x */
    public C25836a f61422x = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.microvideo.ui.TittleVideoCategoryFragment$a */
    public class C17179a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f61423a;

        public C17179a(final String val$path) {
            this.f61423a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f61423a);
                TittleVideoCategoryFragment.this.f61421w.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: r9 */
    private void m66658r9() {
        C0156a c0156a = this.f61420v;
        if (c0156a != null) {
            if (!c0156a.m106460k()) {
                this.f61420v.m106455d(true);
            }
            this.f61420v.mo890t(null);
            this.f61420v = null;
        }
    }

    /* renamed from: u9 */
    public static Fragment m66660u9(String dataUrl) {
        TittleVideoCategoryFragment tittleVideoCategoryFragment = new TittleVideoCategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f61419z, dataUrl);
        tittleVideoCategoryFragment.setArguments(bundle);
        return tittleVideoCategoryFragment;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment
    /* renamed from: n9 */
    public int mo51920n9() {
        return C8207R.layout.tittlevideo_gridview;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment
    public void notifyDataSetChanged() {
        this.f61421w.notifyDataSetChanged();
    }

    /* renamed from: t9 */
    public static Fragment m66659t9(FragmentManager fm2, int containerId, String dataUrl, String fragmentTag) {
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag(fragmentTag);
        if (fragmentFindFragmentByTag == null) {
            TittleVideoCategoryFragment tittleVideoCategoryFragment = new TittleVideoCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString(f61419z, dataUrl);
            tittleVideoCategoryFragment.setArguments(bundle);
            C6335d.m22919d().mo22909i(f61418y, "getInstanceAndCommit add");
            fm2.beginTransaction().add(containerId, tittleVideoCategoryFragment, fragmentTag).commit();
            return tittleVideoCategoryFragment;
        }
        C6335d.m22919d().mo22909i(f61418y, "getInstanceAndCommit replace");
        fm2.beginTransaction().replace(containerId, fragmentFindFragmentByTag, fragmentTag).commit();
        return fragmentFindFragmentByTag;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment
    /* renamed from: o9 */
    public void mo51921o9() {
        m66658r9();
        C0156a c0156a = new C0156a();
        this.f61420v = c0156a;
        c0156a.mo890t(this);
        String str = String.format(getArguments().getString(f61419z), Integer.valueOf(this.f46298f), 100);
        C6335d.m22919d().mo22909i(f61418y, "loadCataListData " + str);
        this.f61420v.m106456f(str);
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        ViewOnClickListenerC17180a viewOnClickListenerC17180a = new ViewOnClickListenerC17180a(getActivity(), this.f46308p);
        this.f61421w = viewOnClickListenerC17180a;
        this.f46296d.setAdapter((ListAdapter) viewOnClickListenerC17180a);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m66658r9();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractRefreshGridFragment
    /* renamed from: s9, reason: merged with bridge method [inline-methods] */
    public void mo51919m9(MicroVideoInfo item) {
        String cover = item.getCover();
        String strM4697f = C3030c.m4697f(cover);
        if (!C26117w.m106865q(strM4697f) && !new File(strM4697f).exists()) {
            this.f61422x.m105607l(cover, new C17179a(strM4697f));
        }
    }
}
