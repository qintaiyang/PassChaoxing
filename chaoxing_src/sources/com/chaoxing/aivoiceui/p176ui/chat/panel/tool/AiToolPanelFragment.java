package com.chaoxing.aivoiceui.p176ui.chat.panel.tool;

import a5.a;
import a5.e;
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
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiToolItem;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.chat.AiChatViewModel;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolPanelFragment;
import com.chaoxing.aivoiceui.p176ui.view.AiCustomerDialog;
import com.chaoxing.android.log.d;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p20.b;
import p20.c;
import p414z6.C7910b;
import p416z8.C7924d;
import r40.g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolPanelFragment extends AiBaseFragment implements e.a, AiToolAdapter.InterfaceC5530b {

    /* renamed from: k */
    public static final String f16473k = "AiToolPanelFragment";

    /* renamed from: l */
    public static final String f16474l = "chat_params";

    /* renamed from: m */
    public static final int f16475m = 4;

    /* renamed from: n */
    public static final int f16476n = 8192;

    /* renamed from: o */
    public static final int f16477o = 8193;

    /* renamed from: p */
    public static final int f16478p = 8194;

    /* renamed from: q */
    public static final int f16479q = 8195;

    /* renamed from: e */
    public AiToolAdapter f16480e;

    /* renamed from: f */
    public e f16481f;

    /* renamed from: g */
    public final C7924d f16482g = new C7924d();

    /* renamed from: h */
    public AiToolPanelViewModel f16483h;

    /* renamed from: i */
    public AiChatViewModel f16484i;

    /* renamed from: j */
    public AiPlatform f16485j;

    /* renamed from: A9 */
    public static AiToolPanelFragment m17999A9(AiChatParams aiChatParams) {
        AiToolPanelFragment aiToolPanelFragment = new AiToolPanelFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        aiToolPanelFragment.setArguments(bundle);
        return aiToolPanelFragment;
    }

    /* renamed from: E9 */
    private void m18000E9(Intent intent) {
        this.f16483h.m18028h(intent, this.f16485j).observe(this, new Observer() { // from class: v7.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelFragment.m18005t9(this.f23147a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m18001F9() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getContext().getPackageName(), null));
        startActivityForResult(intent, 8194);
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m18010y9(Throwable th) {
        if (th != null) {
            d.d().u().d(f16473k, "system_camera_err:" + th.getMessage());
        }
    }

    /* renamed from: C9 */
    public final void m18013C9(Uri uri) {
        this.f16483h.m18026f(uri, this.f16485j).observe(this, new Observer() { // from class: v7.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelFragment.m18009x9(this.f23152a, (List) obj);
            }
        });
    }

    /* renamed from: D9 */
    public final void m18014D9(Intent intent) {
        this.f16483h.m18027g(intent).observe(this, new Observer() { // from class: v7.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelFragment.m18003r9(this.f23145a, (List) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m18015G9() {
        AiCustomerDialog aiCustomerDialog = new AiCustomerDialog(getContext());
        aiCustomerDialog.m18846u(C5421R.string.cxai_permission_prompt);
        aiCustomerDialog.m18822C(getString(C5421R.string.cxai_permission_camera_content));
        aiCustomerDialog.m18831L(C5421R.string.cxai_permission_to_set, new DialogInterface.OnClickListener() { // from class: v7.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                this.f23149a.m18001F9();
            }
        });
        aiCustomerDialog.m18826G(C5421R.string.cxai_permission_cancel, new DialogInterface.OnClickListener() { // from class: v7.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i9) {
                AiToolPanelFragment.m18007v9(dialogInterface, i9);
            }
        });
        aiCustomerDialog.setCancelable(false);
        aiCustomerDialog.show();
    }

    /* renamed from: J9 */
    public void m18018J9() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        if (a5.d.e().m15742d(this.f16485j).m19687j() > 1) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        startActivityForResult(intent, 8192);
    }

    /* renamed from: K9 */
    public void m18019K9() {
        new c(this).r(new String[]{"android.permission.CAMERA"}).subscribe(new g() { // from class: v7.c
            public final void accept(Object obj) {
                AiToolPanelFragment.m18006u9(this.f23146a, (b) obj);
            }
        }, new g() { // from class: v7.d
            public final void accept(Object obj) {
                AiToolPanelFragment.m18010y9((Throwable) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolAdapter.InterfaceC5530b
    /* renamed from: Z3 */
    public void mo17998Z3(AiToolItem aiToolItem) {
        if (aiToolItem == AiToolItem.camera) {
            m18019K9();
            return;
        }
        if (aiToolItem == AiToolItem.image) {
            m18018J9();
            return;
        }
        if (aiToolItem == AiToolItem.file) {
            m18017I9();
        } else if (aiToolItem == AiToolItem.cloud) {
            m18016H9();
        } else {
            AiToolItem aiToolItem2 = AiToolItem.call;
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C5421R.id.rv_tool);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        recyclerView.addItemDecoration(new AiToolItemDecoration(getContext(), 4, 20.0f));
        AiToolAdapter aiToolAdapter = new AiToolAdapter();
        this.f16480e = aiToolAdapter;
        recyclerView.setAdapter(aiToolAdapter);
        this.f16480e.m17996r(this);
        m18011z9();
    }

    /* renamed from: r7 */
    public void m18020r7(List<AiAnalysisFile> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m18012B9(list, AnalysisFileType.cloud_file);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m18003r9(AiToolPanelFragment aiToolPanelFragment, List list) {
        aiToolPanelFragment.getClass();
        if (list != null && !list.isEmpty()) {
            aiToolPanelFragment.m18012B9(list, AnalysisFileType.file);
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m18005t9(AiToolPanelFragment aiToolPanelFragment, List list) {
        aiToolPanelFragment.getClass();
        if (list != null && !list.isEmpty()) {
            aiToolPanelFragment.m18012B9(list, AnalysisFileType.image);
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m18006u9(AiToolPanelFragment aiToolPanelFragment, b bVar) {
        aiToolPanelFragment.getClass();
        if (bVar.b) {
            aiToolPanelFragment.f16482g.m26263c(aiToolPanelFragment, 8195);
        } else {
            aiToolPanelFragment.m18015G9();
        }
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m18009x9(AiToolPanelFragment aiToolPanelFragment, List list) {
        aiToolPanelFragment.getClass();
        if (list != null && !list.isEmpty()) {
            aiToolPanelFragment.m18012B9(list, AnalysisFileType.image);
        }
    }

    /* renamed from: z9 */
    private void m18011z9() {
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
        this.f16485j = platform;
        this.f16480e.m17997s(this.f16483h.m18025e(platform));
    }

    /* renamed from: B9 */
    public final void m18012B9(@NonNull final List<AiAnalysisFile> list, @NonNull AnalysisFileType analysisFileType) {
        m17288j9().postDelayed(new Runnable() { // from class: v7.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f23150a.f16484i.m17471o().postValue(list);
            }
        }, 200L);
    }

    /* renamed from: H9 */
    public final void m18016H9() {
        a.r(getContext());
        if (this.f16481f == null) {
            this.f16481f = C7910b.m26178b().mo26159i(this);
        }
        e eVar = this.f16481f;
        if (eVar != null) {
            eVar.b(this);
            this.f16481f.a(this, this.f16483h.m18023c(this.f16485j));
        }
    }

    /* renamed from: I9 */
    public final void m18017I9() {
        a.t(getContext());
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType("*/*");
        if (a5.d.e().m15742d(this.f16485j).m19684g() > 1) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        intent.putExtra("android.intent.extra.MIME_TYPES", this.f16483h.m18024d(this.f16485j));
        startActivityForResult(intent, 8193);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i9, int i10, @Nullable Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i9 == 8192) {
            m18000E9(intent);
            return;
        }
        if (i9 == 8193) {
            m18014D9(intent);
            return;
        }
        if (i9 == 8194) {
            if (ContextCompat.checkSelfPermission(getContext(), "android.permission.CAMERA") != 0) {
                C5138i.m15596j(getContext(), C5421R.string.cxai_permission_camera_failed).m15614s();
            }
        } else if (i9 == 8195 && i10 == -1) {
            this.f16482g.m26262b(getContext()).observe(this, new Observer() { // from class: v7.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f23148a.m18013C9((Uri) obj);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16483h = (AiToolPanelViewModel) new ViewModelProvider(this).get(AiToolPanelViewModel.class);
        this.f16484i = (AiChatViewModel) new ViewModelProvider(requireParentFragment()).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_panel_tool, viewGroup, false);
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
    public static /* synthetic */ void m18007v9(DialogInterface dialogInterface, int i9) {
    }
}
