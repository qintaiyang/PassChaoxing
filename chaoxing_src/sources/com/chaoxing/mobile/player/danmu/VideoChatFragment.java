package com.chaoxing.mobile.player.danmu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.DanmakuModel;
import com.chaoxing.mobile.player.InterfaceC20656e;
import com.chaoxing.mobile.player.danmu.VideoChatAdapter;
import com.chaoxing.mobile.player.danmu.view.SendDanmuView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoChatFragment extends BaseFragment {

    /* renamed from: e */
    public RecyclerView f75839e;

    /* renamed from: f */
    public SendDanmuView f75840f;

    /* renamed from: g */
    public VideoChatAdapter f75841g;

    /* renamed from: h */
    public List<DanmakuModel> f75842h = new ArrayList();

    /* renamed from: i */
    public InterfaceC20656e f75843i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatFragment$a */
    public class C20623a implements VideoChatAdapter.InterfaceC20622c {
        public C20623a() {
        }

        @Override // com.chaoxing.mobile.player.danmu.VideoChatAdapter.InterfaceC20622c
        /* renamed from: a */
        public void mo81625a(DanmakuModel danmuItem) {
            if (VideoChatFragment.this.f75843i != null) {
                VideoChatFragment.this.f75843i.mo69073b(danmuItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatFragment$b */
    public class C20624b implements SendDanmuView.InterfaceC20640i {
        public C20624b() {
        }

        @Override // com.chaoxing.mobile.player.danmu.view.SendDanmuView.InterfaceC20640i
        /* renamed from: a */
        public void mo81631a(String message, boolean isBigSmile) {
            ChatRoomHelper.m81544I(VideoChatFragment.this.getContext()).m81595f0(VideoChatFragment.this.getContext(), VideoChatFragment.this.f75843i != null ? VideoChatFragment.this.f75843i.mo69067a() : 0L, message);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatFragment$c */
    public class C20625c implements Observer<List<DanmakuModel>> {
        public C20625c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<DanmakuModel> list) {
            VideoChatFragment.this.m81628l9(list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.VideoChatFragment$d */
    public class C20626d implements Comparator<DanmakuModel> {
        public C20626d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DanmakuModel model1, DanmakuModel model2) {
            if (model1.getTime() == model2.getTime()) {
                return 0;
            }
            if (model1.getTime() > model2.getTime()) {
                return 1;
            }
            return -1;
        }
    }

    private void initView(View rootView) {
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rvChat);
        this.f75839e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        VideoChatAdapter videoChatAdapter = new VideoChatAdapter(getContext(), this.f75842h);
        this.f75841g = videoChatAdapter;
        videoChatAdapter.m81619q(new C20623a());
        this.f75839e.setAdapter(this.f75841g);
        SendDanmuView sendDanmuView = (SendDanmuView) rootView.findViewById(C8207R.id.sendBar);
        this.f75840f = sendDanmuView;
        sendDanmuView.setSendDanmuBarListener(new C20624b());
    }

    /* renamed from: l9 */
    public final void m81628l9(List<DanmakuModel> list) {
        if (list != null) {
            this.f75842h.clear();
            m81630n9(list);
            this.f75842h.addAll(list);
            this.f75841g.notifyDataSetChanged();
        }
    }

    /* renamed from: m9 */
    public void m81629m9(InterfaceC20656e callback) {
        this.f75843i = callback;
    }

    /* renamed from: n9 */
    public final void m81630n9(List<DanmakuModel> imageList) {
        if (imageList == null || imageList.isEmpty()) {
            return;
        }
        Collections.sort(imageList, new C20626d());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_video_chat, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f75842h.clear();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        LiveData<List<DanmakuModel>> liveDataM81573F = ChatRoomHelper.m81544I(getContext()).m81573F();
        liveDataM81573F.observe(this, new C20625c());
        m81628l9(liveDataM81573F.getValue());
    }
}
