package com.chaoxing.mobile.contentcenter.audio.p220ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.fragment.app.ListFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.C11486c;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p654ig.C33970a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AudioCataFragment extends ListFragment {

    /* renamed from: d */
    public InterfaceC11446b f39043d;

    /* renamed from: e */
    public List<RssCataInfo> f39044e;

    /* renamed from: f */
    public C11486c f39045f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.audio.ui.AudioCataFragment$a */
    public class C11445a extends C26058b {
        public C11445a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AudioCataFragment.this.f39045f.notifyDataSetChanged();
            if (AudioCataFragment.this.f39044e.size() > 0) {
                AudioCataFragment.this.f39043d.m43938r(((RssCataInfo) AudioCataFragment.this.f39044e.get(0)).getCataId());
                AudioCataFragment.this.f39045f.m44127e(0);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AudioCataFragment.this.f39045f.m44124b();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            AudioCataFragment.this.f39045f.m44123a((RssCataInfo) obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.audio.ui.AudioCataFragment$b */
    public interface InterfaceC11446b {
        /* renamed from: r */
        void m43938r(String cataId);
    }

    /* renamed from: l9 */
    private void m43937l9() {
        C33970a c33970a = new C33970a(getActivity());
        c33970a.mo890t(new C11445a());
        c33970a.m106456f(C21883s.m86753K7(4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f39043d = (InterfaceC11446b) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f39044e = new ArrayList();
        C11486c c11486c = new C11486c(getActivity(), this.f39044e, C8207R.layout.audio_cata_list_item);
        this.f39045f = c11486c;
        c11486c.m44128f(4);
        setListAdapter(this.f39045f);
        m43937l9();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.ListFragment
    public void onListItemClick(ListView l11, View v11, int position, long id2) {
        super.onListItemClick(l11, v11, position, id2);
        this.f39043d.m43938r(this.f39044e.get(position).getCataId());
        this.f39045f.m44127e(position);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        getListView().setChoiceMode(1);
        super.onStart();
    }

    @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
