package com.chaoxing.aivoiceui.image;

import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.coze.C5707i;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.data.AiOcrItemResult;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.image.AiPhotoQAResultFragment;
import com.chaoxing.aivoiceui.image.crop.AiCropOverlay;
import com.chaoxing.aivoiceui.image.viewmodel.AiPhotoQAViewModel;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p006a5.C0091a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPhotoQAResultFragment extends Fragment implements View.OnClickListener {

    /* renamed from: d */
    public ImageView f17509d;

    /* renamed from: e */
    public ImageView f17510e;

    /* renamed from: f */
    public AiCropOverlay f17511f;

    /* renamed from: g */
    public ImageView f17512g;

    /* renamed from: h */
    public ImageView f17513h;

    /* renamed from: i */
    public AiPhotoQAViewModel f17514i;

    /* renamed from: j */
    public AiAgentImage f17515j;

    /* renamed from: k */
    public int f17516k;

    /* renamed from: l */
    public final Observer<List<AiOcrItemResult>> f17517l = new C5956a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.AiPhotoQAResultFragment$a */
    public class C5956a implements Observer<List<AiOcrItemResult>> {
        public C5956a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<AiOcrItemResult> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            AiPhotoQAResultFragment aiPhotoQAResultFragment = AiPhotoQAResultFragment.this;
            float fM20330n9 = aiPhotoQAResultFragment.m20330n9(aiPhotoQAResultFragment.f17515j.getWidth(), AiPhotoQAResultFragment.this.f17515j.getHeight());
            Rect rectM20501d = AiPhotoQAResultFragment.this.f17514i.m20501d(list, AiPhotoQAResultFragment.this.f17511f.m20452f(fM20330n9));
            if (rectM20501d != null) {
                AiPhotoQAResultFragment.this.f17511f.m20456j(rectM20501d, fM20330n9);
            }
        }
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m20320i9(AiPhotoQAResultFragment aiPhotoQAResultFragment, AiAgentImage aiAgentImage) {
        if (aiAgentImage == null) {
            C5664i.m18856j(aiPhotoQAResultFragment.getContext(), C5947R.string.cxai_image_crop_failed).m18874s();
            return;
        }
        aiPhotoQAResultFragment.getClass();
        C5707i.m19141f().m19145d(aiAgentImage);
        C0091a.m362k(aiPhotoQAResultFragment.getContext());
        aiPhotoQAResultFragment.m20326p9();
    }

    /* renamed from: o9 */
    private void m20325o9() {
        if (TextUtils.isEmpty(this.f17515j.getLocalUri())) {
            return;
        }
        Rect rectM20452f = this.f17511f.m20452f(m20330n9(this.f17515j.getWidth(), this.f17515j.getHeight()));
        this.f17514i.m20502e(Uri.parse(this.f17515j.getLocalUri()), rectM20452f, this.f17516k).observe(this, new Observer() { // from class: d7.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiPhotoQAResultFragment.m20320i9(this.f125440a, (AiAgentImage) obj);
            }
        });
    }

    /* renamed from: r9 */
    public static Fragment m20328r9(AiAgentImage aiAgentImage, int i11) {
        AiPhotoQAResultFragment aiPhotoQAResultFragment = new AiPhotoQAResultFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("image", aiAgentImage);
        bundle.putInt("screen_rotation", i11);
        aiPhotoQAResultFragment.setArguments(bundle);
        return aiPhotoQAResultFragment;
    }

    /* renamed from: s9 */
    private void m20329s9() {
        this.f17514i.m20504g().observe(getViewLifecycleOwner(), this.f17517l);
    }

    /* renamed from: n9 */
    public final float m20330n9(int i11, int i12) {
        int measuredWidth = this.f17510e.getMeasuredWidth();
        int measuredHeight = this.f17510e.getMeasuredHeight();
        float f11 = i11;
        float f12 = i12;
        float f13 = measuredWidth * 1.0f;
        float f14 = measuredHeight;
        if ((f11 * 1.0f) / f12 == f13 / f14) {
            return f13 / f11;
        }
        float f15 = f13 / f11;
        return ((int) (f12 * f15)) > measuredHeight ? (f14 * 1.0f) / f12 : f15;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17509d = (ImageView) view.findViewById(C5947R.id.iv_close);
        this.f17510e = (ImageView) view.findViewById(C5947R.id.iv_photo);
        this.f17511f = (AiCropOverlay) view.findViewById(C5947R.id.crop_overlay);
        this.f17512g = (ImageView) view.findViewById(C5947R.id.iv_confirm);
        this.f17513h = (ImageView) view.findViewById(C5947R.id.iv_back);
        this.f17509d.setOnClickListener(this);
        this.f17512g.setOnClickListener(this);
        this.f17513h.setOnClickListener(this);
        m20329s9();
        m20327q9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: t9 */
    public final void m20331t9(int i11) {
        this.f17511f.setRotation(i11);
        float f11 = i11;
        this.f17513h.setRotation(f11);
        this.f17512g.setRotation(f11);
    }

    /* renamed from: p9 */
    private void m20326p9() {
        if (getActivity() != null && !getActivity().isFinishing()) {
            getActivity().finish();
        }
    }

    /* renamed from: q9 */
    private void m20327q9() {
        AiAgentImage aiAgentImage;
        int i11;
        if (getArguments() != null) {
            aiAgentImage = (AiAgentImage) getArguments().getParcelable("image");
        } else {
            aiAgentImage = null;
        }
        this.f17515j = aiAgentImage;
        if (aiAgentImage == null) {
            aiAgentImage = new AiAgentImage();
        }
        this.f17515j = aiAgentImage;
        if (getArguments() != null) {
            i11 = getArguments().getInt("screen_rotation");
        } else {
            i11 = 0;
        }
        this.f17516k = i11;
        int iM18810a = (int) C5659d.m18810a(getContext(), 30.0f);
        int iM18810a2 = (int) C5659d.m18810a(getContext(), 180.0f);
        int iM18810a3 = (int) C5659d.m18810a(getContext(), 6.0f);
        this.f17511f.setEnableMove(true);
        this.f17511f.setBgColor(-1711276032);
        this.f17511f.m20455i(this.f17515j.getWidth(), this.f17515j.getHeight(), iM18810a, iM18810a2, iM18810a3);
        m20331t9(360 - this.f17516k);
        if (!TextUtils.isEmpty(this.f17515j.getLocalUri())) {
            Uri uri = Uri.parse(this.f17515j.getLocalUri());
            ComponentCallbacks2C5403c.m17356G(this).mo17509k(uri).m17547m1(this.f17510e);
            this.f17514i.m20506i(uri);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17509d) {
            m20326p9();
        } else if (view == this.f17512g) {
            m20325o9();
        } else if (view == this.f17513h && getActivity() != null && !getActivity().isFinishing()) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17514i = (AiPhotoQAViewModel) new ViewModelProvider(this).get(AiPhotoQAViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_photo_qa_result, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
