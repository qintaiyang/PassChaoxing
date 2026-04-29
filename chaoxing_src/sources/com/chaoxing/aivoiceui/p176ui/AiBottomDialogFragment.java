package com.chaoxing.aivoiceui.p176ui;

import a5.d;
import android.app.Dialog;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.C5422a;
import com.chaoxing.aivoiceui.p176ui.AiBottomSheetDialog;
import com.chaoxing.aivoiceui.p176ui.chat.MultiPlatformChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.StarChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5550e;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p031c7.C2681b;
import p031c7.C2682c;
import p324q7.C6701f;
import p393x5.C7756b;
import p416z8.C7927g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiBottomDialogFragment extends HubBottomSheetDialogFragment implements AiBottomSheetDialog.InterfaceC5463a {

    /* renamed from: j */
    public static final String f15996j = "chat_params";

    /* renamed from: e */
    public int f15997e;

    /* renamed from: g */
    public BottomSheetBehavior<FrameLayout> f15999g;

    /* renamed from: f */
    public int f15998f = 1;

    /* renamed from: h */
    public AiChatParams f16000h = new AiChatParams();

    /* renamed from: i */
    public final BottomSheetBehavior.BottomSheetCallback f16001i = new C5462a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.AiBottomDialogFragment$a */
    public class C5462a extends BottomSheetBehavior.BottomSheetCallback {
        public void onStateChanged(@NonNull View view, int i9) {
            if (i9 == 3) {
                AiBottomDialogFragment.this.f15998f = 2;
                return;
            }
            if (i9 == 4) {
                AiBottomDialogFragment.this.f15998f = 1;
            } else if (i9 == 5) {
                AiBottomDialogFragment.this.f15998f = 0;
                AiBottomDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        public C5462a() {
        }

        public void onSlide(@NonNull View view, float f10) {
            AiBottomDialogFragment.this.m17300A9(((f10 + 1.0f) / 2.0f) * 0.6f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.chaoxing.aivoiceui.ui.AiBottomDialogFragment] */
    /* renamed from: x9 */
    public static AiBottomDialogFragment m17299x9(AiChatParams aiChatParams) {
        ?? aiBottomDialogFragment = new AiBottomDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        aiBottomDialogFragment.setArguments(bundle);
        return aiBottomDialogFragment;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.HubBottomSheetDialogFragment
    /* renamed from: o9 */
    public int mo17302o9() {
        return C5421R.id.fl_host_container;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.Dialog, com.chaoxing.aivoiceui.ui.AiBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        ?? aiBottomSheetDialog = new AiBottomSheetDialog(getContext(), C5421R.style.cxai_bottom_sheet_dialog);
        aiBottomSheetDialog.m17309b(this);
        aiBottomSheetDialog.setDismissWithAnimation(true);
        aiBottomSheetDialog.setCanceledOnTouchOutside(true);
        Window window = aiBottomSheetDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.6f);
            if (Build.VERSION.SDK_INT >= 23) {
                C7927g.m26267c(window);
                C7927g.m26266b(window, -1);
            }
        }
        this.f15999g = aiBottomSheetDialog.getBehavior();
        return aiBottomSheetDialog;
    }

    /* renamed from: z9 */
    public void m17308z9(boolean z9) {
        this.f15999g.setDraggable(z9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u9 */
    private void m17297u9() {
        AiChatParams aiChatParams;
        Fragment fragmentM17531F9;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = this.f16000h;
        }
        this.f16000h = aiChatParams;
        if (aiChatParams.getPlatform() == AiPlatform.star) {
            fragmentM17531F9 = StarChatFragment.m17576Na(this.f16000h);
        } else {
            fragmentM17531F9 = MultiPlatformChatFragment.m17531F9(this.f16000h);
        }
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_star, fragmentM17531F9).commitAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v9 */
    private void m17298v9() {
        int iM15546c;
        boolean zM22111h = C6701f.m22111h(getContext());
        int iM17305t9 = m17305t9() - C5134e.m15547d(getContext());
        if (zM22111h) {
            iM15546c = C5134e.m15546c(getContext());
        } else {
            iM15546c = 0;
        }
        this.f15997e = (int) ((iM17305t9 - iM15546c) - C5133d.m15540a(getContext(), 48.0f));
        this.f15999g.setPeekHeight((int) C5133d.m15540a(getContext(), 353.0f), true);
        this.f15999g.setMaxHeight(this.f15997e);
        this.f15999g.setSkipCollapsed(true);
        this.f15999g.setBottomSheetCallback(this.f16001i);
        this.f15999g.setState(3);
        this.f15998f = 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A9 */
    public final void m17300A9(float f10) {
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setDimAmount(f10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dismiss() {
        BottomSheetDialog dialog = getDialog();
        if (dialog instanceof BottomSheetDialog) {
            dialog.setDismissWithAnimation(false);
        }
        dismissAllowingStateLoss();
    }

    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        EventBus.getDefault().post(new C2682c(false));
        d.i().j();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBottomSheetDialog.InterfaceC5463a
    /* renamed from: g7 */
    public boolean mo17301g7() {
        boolean zOnBackPressed = onBackPressed();
        boolean z9 = !zOnBackPressed;
        if (!zOnBackPressed) {
            C5550e.m18197c().m18201e(null);
        }
        return z9;
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_dialog_ai_voice, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroyView() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onReceiveSoftInputEvent(C2681b c2681b) {
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setSoftInputMode(48);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super/*androidx.fragment.app.Fragment*/.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        d.i().f();
        m17307y9();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.HubBottomSheetDialogFragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        EventBus.getDefault().register(this);
        m17298v9();
        m17297u9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.aivoiceui.p176ui.HubBottomSheetDialogFragment
    /* renamed from: p9 */
    public void mo17303p9(boolean z9) {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C5421R.id.fl_star);
        if ((fragmentFindFragmentById instanceof AiBaseFragment) && fragmentFindFragmentById.isAdded()) {
            ((AiBaseFragment) fragmentFindFragmentById).mo17293o9(z9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s9 */
    public View m17304s9() {
        if (getDialog() != null && getDialog().getWindow() != null) {
            return getDialog().getWindow().getDecorView();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t9 */
    public final int m17305t9() {
        try {
            Display defaultDisplay = getDialog().getWindow().getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            return point.y;
        } catch (Exception unused) {
            return getContext().getResources().getDisplayMetrics().heightPixels;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w9 */
    public boolean m17306w9() {
        if (isAdded() && getDialog() != null && getDialog().isShowing()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y9 */
    public void m17307y9() {
        if (!AiAccountManager.m15657c().m15660e() && C7756b.m25386d()) {
            C7756b.m25390h(false);
            new C5422a().m16992e(this, new C5422a.d());
        }
    }
}
