package com.chaoxing.aivoiceui.p209ui.chat.refsource;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.C5805k;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBottomSheetDialog;
import com.chaoxing.aivoiceui.p209ui.chat.refsource.RefSourceDetailFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p942s5.C40005o;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceDetailFragment extends AppCompatDialogFragment implements View.OnClickListener {

    /* renamed from: d */
    public ImageView f18308d;

    /* renamed from: e */
    public TextView f18309e;

    /* renamed from: f */
    public RecyclerView f18310f;

    /* renamed from: g */
    public RefSourceDetailAdapter f18311g;

    /* renamed from: h */
    public BottomSheetBehavior<FrameLayout> f18312h;

    /* renamed from: i */
    public String f18313i;

    /* renamed from: j */
    public int f18314j = -1;

    /* renamed from: k */
    public final BottomSheetBehavior.BottomSheetCallback f18315k = new C6069a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceDetailFragment$a */
    public class C6069a extends BottomSheetBehavior.BottomSheetCallback {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NonNull View view, float f11) {
            if (f11 == 0.0f || RefSourceDetailFragment.this.getDialog() == null || RefSourceDetailFragment.this.getDialog().getWindow() == null) {
                return;
            }
            RefSourceDetailFragment.this.getDialog().getWindow().setDimAmount(((f11 + 1.0f) / 2.0f) * 0.6f);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NonNull View view, int i11) {
            if (i11 == 5) {
                RefSourceDetailFragment.this.dismissAllowingStateLoss();
            }
        }

        public C6069a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceDetailFragment$b */
    public static class C6070b extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f18317a;

        public C6070b(Context context, int i11) {
            this.f18317a = (int) C5659d.m18810a(context, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i11;
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                i11 = 0;
            } else {
                i11 = this.f18317a;
            }
            rect.top = i11;
        }
    }

    /* renamed from: l9 */
    private void m21409l9() {
        if (TextUtils.isEmpty(this.f18313i)) {
            return;
        }
        C40005o.m162655w(requireContext(), this.f18313i).observe(getViewLifecycleOwner(), new Observer() { // from class: a8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RefSourceDetailFragment.m21407i9(this.f341a, (AbstractC40454m) obj);
            }
        });
    }

    /* renamed from: m9 */
    public static RefSourceDetailFragment m21410m9(String str, int i11) {
        RefSourceDetailFragment refSourceDetailFragment = new RefSourceDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString(RemoteMessageConst.MSGID, str);
        bundle.putInt("position", i11);
        refSourceDetailFragment.setArguments(bundle);
        return refSourceDetailFragment;
    }

    /* renamed from: n9 */
    public final void m21412n9(List<AiSearchTextResult> list) {
        int i11 = this.f18314j;
        if (i11 == -1 || list == null || i11 >= list.size()) {
            return;
        }
        AiSearchTextResult aiSearchTextResult = list.get(this.f18314j);
        this.f18309e.setText(aiSearchTextResult.getTitle());
        this.f18311g.m21406n(aiSearchTextResult.getRefSourceList());
    }

    /* renamed from: o9 */
    public final void m21413o9() {
        this.f18310f.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.f18310f.addItemDecoration(new C6070b(requireContext(), 10));
        RefSourceDetailAdapter refSourceDetailAdapter = new RefSourceDetailAdapter();
        this.f18311g = refSourceDetailAdapter;
        this.f18310f.setAdapter(refSourceDetailAdapter);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        AiBottomSheetDialog aiBottomSheetDialog = new AiBottomSheetDialog(requireContext(), C5947R.style.cxai_bottom_sheet_dialog);
        aiBottomSheetDialog.setDismissWithAnimation(true);
        aiBottomSheetDialog.setCanceledOnTouchOutside(true);
        Window window = aiBottomSheetDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.6f);
        }
        this.f18312h = aiBottomSheetDialog.getBehavior();
        return aiBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18309e = (TextView) view.findViewById(C5947R.id.tv_title);
        this.f18308d = (ImageView) view.findViewById(C5947R.id.iv_close);
        this.f18310f = (RecyclerView) view.findViewById(C5947R.id.rv_ref_detail);
        this.f18308d.setOnClickListener(this);
        m21411k9();
        m21408j9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m21407i9(RefSourceDetailFragment refSourceDetailFragment, AbstractC40454m abstractC40454m) {
        refSourceDetailFragment.getClass();
        refSourceDetailFragment.m21412n9(C5805k.m19375d(abstractC40454m));
    }

    /* renamed from: j9 */
    private void m21408j9() {
        if (getArguments() != null) {
            this.f18313i = getArguments().getString(RemoteMessageConst.MSGID);
            this.f18314j = getArguments().getInt("position", -1);
        }
        m21413o9();
        m21409l9();
    }

    /* renamed from: k9 */
    public final void m21411k9() {
        this.f18312h.setMaxHeight((int) (C5660e.m18814a(requireActivity()).getHeight() * 0.6f));
        this.f18312h.setSkipCollapsed(true);
        this.f18312h.setState(3);
        this.f18312h.setDraggable(false);
        this.f18312h.setBottomSheetCallback(this.f18315k);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18308d) {
            this.f18312h.setState(5);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_ref_source_detail, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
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
