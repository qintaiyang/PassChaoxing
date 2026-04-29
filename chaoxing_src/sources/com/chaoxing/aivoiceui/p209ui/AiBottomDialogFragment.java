package com.chaoxing.aivoiceui.p209ui;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.C5948a;
import com.chaoxing.aivoiceui.p209ui.AiBottomSheetDialog;
import com.chaoxing.aivoiceui.p209ui.chat.MultiPlatformChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.StarChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6076e;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p006a5.C0094d;
import p061c7.C3145b;
import p061c7.C3146c;
import p1074x5.C41309b;
import p1149z8.C41900g;
import p876q7.C39232f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiBottomDialogFragment extends HubBottomSheetDialogFragment implements AiBottomSheetDialog.InterfaceC5989a {

    /* renamed from: j */
    public static final String f17723j = "chat_params";

    /* renamed from: e */
    public int f17724e;

    /* renamed from: g */
    public BottomSheetBehavior<FrameLayout> f17726g;

    /* renamed from: f */
    public int f17725f = 1;

    /* renamed from: h */
    public AiChatParams f17727h = new AiChatParams();

    /* renamed from: i */
    public final BottomSheetBehavior.BottomSheetCallback f17728i = new C5988a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.AiBottomDialogFragment$a */
    public class C5988a extends BottomSheetBehavior.BottomSheetCallback {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NonNull View view, int i11) {
            if (i11 == 3) {
                AiBottomDialogFragment.this.f17725f = 2;
                return;
            }
            if (i11 == 4) {
                AiBottomDialogFragment.this.f17725f = 1;
            } else if (i11 == 5) {
                AiBottomDialogFragment.this.f17725f = 0;
                AiBottomDialogFragment.this.dismissAllowingStateLoss();
            }
        }

        public C5988a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NonNull View view, float f11) {
            AiBottomDialogFragment.this.m20559A9(((f11 + 1.0f) / 2.0f) * 0.6f);
        }
    }

    /* renamed from: x9 */
    public static AiBottomDialogFragment m20558x9(AiChatParams aiChatParams) {
        AiBottomDialogFragment aiBottomDialogFragment = new AiBottomDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        aiBottomDialogFragment.setArguments(bundle);
        return aiBottomDialogFragment;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.HubBottomSheetDialogFragment
    /* renamed from: o9 */
    public int mo20561o9() {
        return C5947R.id.fl_host_container;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        AiBottomSheetDialog aiBottomSheetDialog = new AiBottomSheetDialog(getContext(), C5947R.style.cxai_bottom_sheet_dialog);
        aiBottomSheetDialog.m20568b(this);
        aiBottomSheetDialog.setDismissWithAnimation(true);
        aiBottomSheetDialog.setCanceledOnTouchOutside(true);
        Window window = aiBottomSheetDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.6f);
            if (Build.VERSION.SDK_INT >= 23) {
                C41900g.m169430c(window);
                C41900g.m169429b(window, -1);
            }
        }
        this.f17726g = aiBottomSheetDialog.getBehavior();
        return aiBottomSheetDialog;
    }

    /* renamed from: z9 */
    public void m20567z9(boolean z11) {
        this.f17726g.setDraggable(z11);
    }

    /* renamed from: u9 */
    private void m20556u9() {
        AiChatParams aiChatParams;
        Fragment fragmentM20790F9;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = this.f17727h;
        }
        this.f17727h = aiChatParams;
        if (aiChatParams.getPlatform() == AiPlatform.star) {
            fragmentM20790F9 = StarChatFragment.m20835Na(this.f17727h);
        } else {
            fragmentM20790F9 = MultiPlatformChatFragment.m20790F9(this.f17727h);
        }
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_star, fragmentM20790F9).commitAllowingStateLoss();
    }

    /* renamed from: v9 */
    private void m20557v9() {
        int iM18816c;
        boolean zM159661h = C39232f.m159661h(getContext());
        int iM20564t9 = m20564t9() - C5660e.m18817d(getContext());
        if (zM159661h) {
            iM18816c = C5660e.m18816c(getContext());
        } else {
            iM18816c = 0;
        }
        this.f17724e = (int) ((iM20564t9 - iM18816c) - C5659d.m18810a(getContext(), 48.0f));
        this.f17726g.setPeekHeight((int) C5659d.m18810a(getContext(), 353.0f), true);
        this.f17726g.setMaxHeight(this.f17724e);
        this.f17726g.setSkipCollapsed(true);
        this.f17726g.setBottomSheetCallback(this.f17728i);
        this.f17726g.setState(3);
        this.f17725f = 2;
    }

    /* renamed from: A9 */
    public final void m20559A9(float f11) {
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setDimAmount(f11);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        Dialog dialog = getDialog();
        if (dialog instanceof BottomSheetDialog) {
            ((BottomSheetDialog) dialog).setDismissWithAnimation(false);
        }
        dismissAllowingStateLoss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        EventBus.getDefault().post(new C3146c(false));
        C0094d.m406i().m414j();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBottomSheetDialog.InterfaceC5989a
    /* renamed from: g7 */
    public boolean mo20560g7() {
        boolean zOnBackPressed = onBackPressed();
        boolean z11 = !zOnBackPressed;
        if (!zOnBackPressed) {
            C6076e.m21446c().m21450e(null);
        }
        return z11;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_dialog_ai_voice, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        super.onDestroyView();
    }

    @Subscribe
    public void onReceiveSoftInputEvent(C3145b c3145b) {
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setSoftInputMode(48);
        }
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
        C0094d.m406i().m411f();
        m20566y9();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.HubBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        EventBus.getDefault().register(this);
        m20557v9();
        m20556u9();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.HubBottomSheetDialogFragment
    /* renamed from: p9 */
    public void mo20562p9(boolean z11) {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C5947R.id.fl_star);
        if ((fragmentFindFragmentById instanceof AiBaseFragment) && fragmentFindFragmentById.isAdded()) {
            ((AiBaseFragment) fragmentFindFragmentById).mo20552o9(z11);
        }
    }

    /* renamed from: s9 */
    public View m20563s9() {
        if (getDialog() != null && getDialog().getWindow() != null) {
            return getDialog().getWindow().getDecorView();
        }
        return null;
    }

    /* renamed from: t9 */
    public final int m20564t9() {
        try {
            Display defaultDisplay = getDialog().getWindow().getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            return point.y;
        } catch (Exception unused) {
            return getContext().getResources().getDisplayMetrics().heightPixels;
        }
    }

    /* renamed from: w9 */
    public boolean m20565w9() {
        if (isAdded() && getDialog() != null && getDialog().isShowing()) {
            return true;
        }
        return false;
    }

    /* renamed from: y9 */
    public void m20566y9() {
        if (!AiAccountManager.m18917c().m18920e() && C41309b.m167129d()) {
            C41309b.m167133h(false);
            new C5948a().m20251e(this, new C5948a.d());
        }
    }
}
