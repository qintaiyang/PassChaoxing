package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.note.bean.VideoDirBean;
import com.chaoxing.mobile.note.manager.C17379u;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AllVideoDirFragment extends DefaultListFragment {

    /* renamed from: q */
    public static final int f62411q = 1;

    /* renamed from: o */
    public List<VideoDirBean> f62412o;

    /* renamed from: p */
    public C18488a f62413p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoDirFragment$a */
    public class C17400a implements AdapterView.OnItemClickListener {
        public C17400a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            VideoDirBean videoDirBean = (VideoDirBean) parent.getItemAtPosition(position);
            if (videoDirBean != null) {
                AllVideoDirFragment.this.m67799s9(videoDirBean);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoDirFragment$b */
    public class ViewOnClickListenerC17401b implements View.OnClickListener {
        public ViewOnClickListenerC17401b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllVideoDirFragment.this.getActivity().finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoDirFragment$c */
    public class C17402c implements InterfaceC40499d<List<VideoDirBean>> {
        public C17402c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<VideoDirBean> videoDirBeans) {
            if (C26119y.m106919e0(AllVideoDirFragment.this.getContext())) {
                return;
            }
            AllVideoDirFragment.this.f36738g.setVisibility(8);
            AllVideoDirFragment.this.f62412o.clear();
            AllVideoDirFragment.this.f62412o.addAll(videoDirBeans);
            AllVideoDirFragment.this.m67798t9();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == -1) {
            getActivity().setResult(resultCode, data);
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m67798t9() {
        this.f62413p.notifyDataSetChanged();
    }

    /* renamed from: s9 */
    public final void m67799s9(VideoDirBean videoDirBean) {
        Bundle bundle = new Bundle();
        bundle.putString("dirPath", videoDirBean.getDir().getPath());
        C8107h.m31050e(this, AllVideoItemFragment.class, bundle, 1);
    }

    /* renamed from: r9 */
    private void m67797r9() {
        C17379u.m67657c(getContext()).m67658d(new C17402c());
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36736e.f36798c.setText("SD卡视频");
        this.f62412o = new ArrayList();
        C18488a c18488a = new C18488a(this.f62412o);
        this.f62413p = c18488a;
        this.f36737f.setAdapter((BaseAdapter) c18488a);
        this.f36738g.setVisibility(0);
        m67797r9();
        this.f36737f.setOnItemClickListener(new C17400a());
        this.f36736e.f36796a.setOnClickListener(new ViewOnClickListenerC17401b());
    }
}
