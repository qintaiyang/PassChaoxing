package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import ca.C3168a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.DefaultListRecyclerFragment;
import com.chaoxing.mobile.note.bean.VideoDirBean;
import com.chaoxing.mobile.note.bean.VideoFileBean;
import com.chaoxing.mobile.note.manager.C17379u;
import com.chaoxing.mobile.note.p238ui.AllVideoItemAdapter;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AllVideoItemFragment extends DefaultListRecyclerFragment implements AllVideoItemAdapter.InterfaceC17405c {

    /* renamed from: q */
    public static final int f62426q = 100;

    /* renamed from: n */
    public AllVideoItemAdapter f62427n;

    /* renamed from: o */
    public VideoDirBean f62428o;

    /* renamed from: p */
    public Executor f62429p = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoItemFragment$a */
    public class ViewOnClickListenerC17406a implements View.OnClickListener {
        public ViewOnClickListenerC17406a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllVideoItemFragment.this.getActivity().finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoItemFragment$b */
    public class C17407b implements InterfaceC40499d<Void> {
        public C17407b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(AllVideoItemFragment.this.getContext())) {
                return;
            }
            AllVideoItemFragment.this.f36749g.setVisibility(8);
            AllVideoItemFragment.this.f62427n.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AllVideoItemFragment$c */
    public class C17408c implements InterfaceC40498c<Void> {
        public C17408c() {
        }

        /* renamed from: a */
        public Void m67815a() throws IllegalArgumentException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator<VideoFileBean> it = AllVideoItemFragment.this.f62428o.getVideoList().iterator();
            while (it.hasNext()) {
                AllVideoItemFragment.this.m67813q9(it.next());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws IllegalArgumentException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM67815a = m67815a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM67815a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == -1) {
            getActivity().setResult(resultCode, data);
            getActivity().finish();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.AllVideoItemAdapter.InterfaceC17405c
    /* renamed from: J2 */
    public void mo67807J2(VideoFileBean videoFileBean) {
        if (videoFileBean == null || !videoFileBean.isFile()) {
            return;
        }
        if (C3168a.m5384c(requireContext(), Uri.fromFile(videoFileBean), 540) > 209715200) {
            C6518a.m23606k(getContext(), "文件大小超过上限！").m23623s();
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) CompressActivity.class);
        intent.putExtra("video_path", videoFileBean.getPath());
        startActivityForResult(intent, 100);
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        String string = getArguments().getString("dirPath");
        this.f36748f.setLayoutManager(new GridLayoutManager(getContext(), 3));
        VideoDirBean videoDirBeanM67659e = C17379u.m67657c(getContext()).m67659e(string);
        this.f62428o = videoDirBeanM67659e;
        if (videoDirBeanM67659e == null) {
            getActivity().finish();
            return;
        }
        this.f36747e.f36798c.setText(videoDirBeanM67659e.getDir().getName());
        this.f36747e.f36796a.setOnClickListener(new ViewOnClickListenerC17406a());
        AllVideoItemAdapter allVideoItemAdapter = new AllVideoItemAdapter(this.f62428o.getVideoList());
        this.f62427n = allVideoItemAdapter;
        this.f36748f.setAdapter(allVideoItemAdapter);
        m67812p9();
        this.f62427n.m67806s(this);
    }

    /* renamed from: p9 */
    public final void m67812p9() {
        C40496a.m164887c().mo31222a(new C17408c()).mo31204a(this, new C17407b());
    }

    /* renamed from: q9 */
    public final void m67813q9(VideoFileBean videoFileBean) throws IllegalArgumentException {
        if (videoFileBean.getVideoLength() > 0) {
            return;
        }
        try {
            new MediaMetadataRetriever().setDataSource(videoFileBean.getPath());
            videoFileBean.setVideoLength(Integer.parseInt(r0.extractMetadata(9)));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
