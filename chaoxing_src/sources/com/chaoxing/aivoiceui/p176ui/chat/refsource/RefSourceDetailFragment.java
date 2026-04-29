package com.chaoxing.aivoiceui.p176ui.chat.refsource;

import a8.a;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.C5279k;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p343s5.C7202o;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceDetailFragment extends AppCompatDialogFragment implements View.OnClickListener {

    /* renamed from: d */
    public ImageView f16581d;

    /* renamed from: e */
    public TextView f16582e;

    /* renamed from: f */
    public RecyclerView f16583f;

    /* renamed from: g */
    public RefSourceDetailAdapter f16584g;

    /* renamed from: h */
    public BottomSheetBehavior<FrameLayout> f16585h;

    /* renamed from: i */
    public String f16586i;

    /* renamed from: j */
    public int f16587j = -1;

    /* renamed from: k */
    public final BottomSheetBehavior.BottomSheetCallback f16588k = new C5543a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceDetailFragment$a */
    public class C5543a extends BottomSheetBehavior.BottomSheetCallback {
        public void onSlide(@NonNull View view, float f10) {
            if (f10 == 0.0f || RefSourceDetailFragment.this.getDialog() == null || RefSourceDetailFragment.this.getDialog().getWindow() == null) {
                return;
            }
            RefSourceDetailFragment.this.getDialog().getWindow().setDimAmount(((f10 + 1.0f) / 2.0f) * 0.6f);
        }

        public void onStateChanged(@NonNull View view, int i9) {
            if (i9 == 5) {
                RefSourceDetailFragment.this.dismissAllowingStateLoss();
            }
        }

        public C5543a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceDetailFragment$b */
    public static class C5544b extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f16590a;

        public C5544b(Context context, int i9) {
            this.f16590a = (int) C5133d.m15540a(context, i9);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int i9;
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                i9 = 0;
            } else {
                i9 = this.f16590a;
            }
            rect.top = i9;
        }
    }

    /* renamed from: l9 */
    private void m18159l9() {
        if (TextUtils.isEmpty(this.f16586i)) {
            return;
        }
        C7202o.m24140w(requireContext(), this.f16586i).observe(getViewLifecycleOwner(), new a(this));
    }

    /* renamed from: m9 */
    public static RefSourceDetailFragment m18160m9(String str, int i9) {
        RefSourceDetailFragment refSourceDetailFragment = new RefSourceDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("msgId", str);
        bundle.putInt("position", i9);
        refSourceDetailFragment.setArguments(bundle);
        return refSourceDetailFragment;
    }

    /* renamed from: n9 */
    public final void m18162n9(List<AiSearchTextResult> list) {
        int i9 = this.f16587j;
        if (i9 == -1 || list == null || i9 >= list.size()) {
            return;
        }
        AiSearchTextResult aiSearchTextResult = list.get(this.f16587j);
        this.f16582e.setText(aiSearchTextResult.getTitle());
        this.f16584g.m18156n(aiSearchTextResult.getRefSourceList());
    }

    /* renamed from: o9 */
    public final void m18163o9() {
        this.f16583f.setLayoutManager(new LinearLayoutManager(requireContext()));
        this.f16583f.addItemDecoration(new C5544b(requireContext(), 10));
        RefSourceDetailAdapter refSourceDetailAdapter = new RefSourceDetailAdapter();
        this.f16584g = refSourceDetailAdapter;
        this.f16583f.setAdapter(refSourceDetailAdapter);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        BottomSheetDialog aiBottomSheetDialog = new AiBottomSheetDialog(requireContext(), C5421R.style.cxai_bottom_sheet_dialog);
        aiBottomSheetDialog.setDismissWithAnimation(true);
        aiBottomSheetDialog.setCanceledOnTouchOutside(true);
        Window window = aiBottomSheetDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.6f);
        }
        this.f16585h = aiBottomSheetDialog.getBehavior();
        return aiBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16582e = (TextView) view.findViewById(C5421R.id.tv_title);
        this.f16581d = (ImageView) view.findViewById(C5421R.id.iv_close);
        this.f16583f = (RecyclerView) view.findViewById(C5421R.id.rv_ref_detail);
        this.f16581d.setOnClickListener(this);
        m18161k9();
        m18158j9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: i9 */
    public static /* synthetic */ void m18157i9(RefSourceDetailFragment refSourceDetailFragment, AbstractC7384m abstractC7384m) {
        refSourceDetailFragment.getClass();
        refSourceDetailFragment.m18162n9(C5279k.m16115d(abstractC7384m));
    }

    /* renamed from: j9 */
    private void m18158j9() {
        if (getArguments() != null) {
            this.f16586i = getArguments().getString("msgId");
            this.f16587j = getArguments().getInt("position", -1);
        }
        m18163o9();
        m18159l9();
    }

    /* renamed from: k9 */
    public final void m18161k9() {
        this.f16585h.setMaxHeight((int) (C5134e.m15544a(requireActivity()).getHeight() * 0.6f));
        this.f16585h.setSkipCollapsed(true);
        this.f16585h.setState(3);
        this.f16585h.setDraggable(false);
        this.f16585h.setBottomSheetCallback(this.f16588k);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16581d) {
            this.f16585h.setState(5);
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
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_ref_source_detail, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z9) {
        super.onHiddenChanged(z9);
        FragmentTrackHelper.trackOnHiddenChanged(this, z9);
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
    public void setUserVisibleHint(boolean z9) {
        super.setUserVisibleHint(z9);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z9);
    }
}
