package com.chaoxing.aivoiceui.p209ui.chat.panel.tool;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiToolItem;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.chat.AiChatViewModel;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolPanelFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiCustomerDialog;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p006a5.AbstractC0095e;
import p006a5.C0091a;
import p006a5.C0094d;
import p1147z6.C41879b;
import p1149z8.C41897d;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolPanelFragment extends AiBaseFragment implements AbstractC0095e.a, AiToolAdapter.InterfaceC6056b {

    /* renamed from: k */
    public static final String f18200k = "AiToolPanelFragment";

    /* renamed from: l */
    public static final String f18201l = "chat_params";

    /* renamed from: m */
    public static final int f18202m = 4;

    /* renamed from: n */
    public static final int f18203n = 8192;

    /* renamed from: o */
    public static final int f18204o = 8193;

    /* renamed from: p */
    public static final int f18205p = 8194;

    /* renamed from: q */
    public static final int f18206q = 8195;

    /* renamed from: e */
    public AiToolAdapter f18207e;

    /* renamed from: f */
    public AbstractC0095e f18208f;

    /* renamed from: g */
    public final C41897d f18209g = new C41897d();

    /* renamed from: h */
    public AiToolPanelViewModel f18210h;

    /* renamed from: i */
    public AiChatViewModel f18211i;

    /* renamed from: j */
    public AiPlatform f18212j;

    /* renamed from: A9 */
    public static AiToolPanelFragment m21250A9(AiChatParams aiChatParams) {
        AiToolPanelFragment aiToolPanelFragment = new AiToolPanelFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        aiToolPanelFragment.setArguments(bundle);
        return aiToolPanelFragment;
    }

    /* renamed from: E9 */
    private void m21251E9(Intent intent) {
        this.f18210h.m21278h(intent, this.f18212j).observe(this, new Observer() { // from class: v7.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelFragment.m21256t9(this.f148294a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m21252F9() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getContext().getPackageName(), null));
        startActivityForResult(intent, 8194);
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m21261y9(Throwable th2) {
        if (th2 != null) {
            C6335d.m22919d().m23008u().mo22905d(f18200k, "system_camera_err:" + th2.getMessage());
        }
    }

    /* renamed from: C9 */
    public final void m21264C9(Uri uri) {
        this.f18210h.m21276f(uri, this.f18212j).observe(this, new Observer() { // from class: v7.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelFragment.m21260x9(this.f148299a, (List) obj);
            }
        });
    }

    /* renamed from: D9 */
    public final void m21265D9(Intent intent) {
        this.f18210h.m21277g(intent).observe(this, new Observer() { // from class: v7.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelFragment.m21254r9(this.f148292a, (List) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m21266G9() {
        AiCustomerDialog aiCustomerDialog = new AiCustomerDialog(getContext());
        aiCustomerDialog.m22085u(C5947R.string.cxai_permission_prompt);
        aiCustomerDialog.m22061C(getString(C5947R.string.cxai_permission_camera_content));
        aiCustomerDialog.m22070L(C5947R.string.cxai_permission_to_set, new DialogInterface.OnClickListener() { // from class: v7.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f148296a.m21252F9();
            }
        });
        aiCustomerDialog.m22065G(C5947R.string.cxai_permission_cancel, new DialogInterface.OnClickListener() { // from class: v7.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AiToolPanelFragment.m21258v9(dialogInterface, i11);
            }
        });
        aiCustomerDialog.setCancelable(false);
        aiCustomerDialog.show();
    }

    /* renamed from: J9 */
    public void m21269J9() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        if (C0094d.m405e().m19002d(this.f18212j).m134016j() > 1) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        startActivityForResult(intent, 8192);
    }

    /* renamed from: K9 */
    public void m21270K9() {
        new C38876c(this).m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: v7.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AiToolPanelFragment.m21257u9(this.f148293a, (C38875b) obj);
            }
        }, new InterfaceC39432g() { // from class: v7.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AiToolPanelFragment.m21261y9((Throwable) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolAdapter.InterfaceC6056b
    /* renamed from: Z3 */
    public void mo21249Z3(AiToolItem aiToolItem) {
        if (aiToolItem == AiToolItem.camera) {
            m21270K9();
            return;
        }
        if (aiToolItem == AiToolItem.image) {
            m21269J9();
            return;
        }
        if (aiToolItem == AiToolItem.file) {
            m21268I9();
        } else if (aiToolItem == AiToolItem.cloud) {
            m21267H9();
        } else {
            AiToolItem aiToolItem2 = AiToolItem.call;
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C5947R.id.rv_tool);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        recyclerView.addItemDecoration(new AiToolItemDecoration(getContext(), 4, 20.0f));
        AiToolAdapter aiToolAdapter = new AiToolAdapter();
        this.f18207e = aiToolAdapter;
        recyclerView.setAdapter(aiToolAdapter);
        this.f18207e.m21247r(this);
        m21262z9();
    }

    @Override // p006a5.AbstractC0095e.a
    /* renamed from: r7 */
    public void mo427r7(List<AiAnalysisFile> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m21263B9(list, AnalysisFileType.cloud_file);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m21254r9(AiToolPanelFragment aiToolPanelFragment, List list) {
        aiToolPanelFragment.getClass();
        if (list != null && !list.isEmpty()) {
            aiToolPanelFragment.m21263B9(list, AnalysisFileType.file);
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m21256t9(AiToolPanelFragment aiToolPanelFragment, List list) {
        aiToolPanelFragment.getClass();
        if (list != null && !list.isEmpty()) {
            aiToolPanelFragment.m21263B9(list, AnalysisFileType.image);
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m21257u9(AiToolPanelFragment aiToolPanelFragment, C38875b c38875b) {
        aiToolPanelFragment.getClass();
        if (c38875b.f141759b) {
            aiToolPanelFragment.f18209g.m169426c(aiToolPanelFragment, 8195);
        } else {
            aiToolPanelFragment.m21266G9();
        }
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m21260x9(AiToolPanelFragment aiToolPanelFragment, List list) {
        aiToolPanelFragment.getClass();
        if (list != null && !list.isEmpty()) {
            aiToolPanelFragment.m21263B9(list, AnalysisFileType.image);
        }
    }

    /* renamed from: z9 */
    private void m21262z9() {
        AiChatParams aiChatParams;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = new AiChatParams();
        }
        AiPlatform platform = aiChatParams.getPlatform();
        this.f18212j = platform;
        this.f18207e.m21248s(this.f18210h.m21275e(platform));
    }

    /* renamed from: B9 */
    public final void m21263B9(@NonNull final List<AiAnalysisFile> list, @NonNull AnalysisFileType analysisFileType) {
        m20547j9().postDelayed(new Runnable() { // from class: v7.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f148297a.f18211i.m20730o().postValue(list);
            }
        }, 200L);
    }

    /* renamed from: H9 */
    public final void m21267H9() {
        C0091a.m369r(getContext());
        if (this.f18208f == null) {
            this.f18208f = C41879b.m169325b().mo91637i(this);
        }
        AbstractC0095e abstractC0095e = this.f18208f;
        if (abstractC0095e != null) {
            abstractC0095e.m426b(this);
            this.f18208f.mo425a(this, this.f18210h.m21273c(this.f18212j));
        }
    }

    /* renamed from: I9 */
    public final void m21268I9() {
        C0091a.m371t(getContext());
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType("*/*");
        if (C0094d.m405e().m19002d(this.f18212j).m134013g() > 1) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        intent.putExtra("android.intent.extra.MIME_TYPES", this.f18210h.m21274d(this.f18212j));
        startActivityForResult(intent, 8193);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 8192) {
            m21251E9(intent);
            return;
        }
        if (i11 == 8193) {
            m21265D9(intent);
            return;
        }
        if (i11 == 8194) {
            if (ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") != 0) {
                C5664i.m18856j(getContext(), C5947R.string.cxai_permission_camera_failed).m18874s();
            }
        } else if (i11 == 8195 && i12 == -1) {
            this.f18209g.m169425b(getContext()).observe(this, new Observer() { // from class: v7.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f148295a.m21264C9((Uri) obj);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18210h = (AiToolPanelViewModel) new ViewModelProvider(this).get(AiToolPanelViewModel.class);
        this.f18211i = (AiChatViewModel) new ViewModelProvider(requireParentFragment()).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_panel_tool, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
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

    /* renamed from: v9 */
    public static /* synthetic */ void m21258v9(DialogInterface dialogInterface, int i11) {
    }
}
