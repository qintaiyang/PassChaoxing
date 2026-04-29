package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import p1041w7.C41140b;
import p1041w7.InterfaceC41144f;
import p1041w7.InterfaceC41145g;
import p1149z8.C41902i;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39466g;
import p911r6.InterfaceC39460a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChooseFileAnalysisView extends RelativeLayout implements AiChooseFileAnalysisAdapter.InterfaceC6058a, InterfaceC39460a, View.OnClickListener {

    /* renamed from: m */
    public static final String[] f18217m = {"提取文字", "翻译文字", "这是什么", "图片配文"};

    /* renamed from: n */
    public static final String[] f18218n = {"详细总结文档内容", "生成简短摘要", "整理文件大纲", "润色一下内容"};

    /* renamed from: a */
    public SwipeRecyclerView f18219a;

    /* renamed from: b */
    public MoreChooseView f18220b;

    /* renamed from: c */
    public SwipeRecyclerView f18221c;

    /* renamed from: d */
    public AiChooseFileAnalysisAdapter f18222d;

    /* renamed from: e */
    public FileOptionAdapter f18223e;

    /* renamed from: f */
    public AbstractC39461b f18224f;

    /* renamed from: g */
    public AbstractC39466g f18225g;

    /* renamed from: h */
    public AiPlatform f18226h;

    /* renamed from: i */
    public boolean f18227i;

    /* renamed from: j */
    public boolean f18228j;

    /* renamed from: k */
    public InterfaceC41144f f18229k;

    /* renamed from: l */
    public InterfaceC41145g f18230l;

    public AiChooseFileAnalysisView(Context context) {
        this(context, null);
    }

    private void setOptionsByFirstChoose(List<AiAnalysisFile> list) {
        if (list.get(0).m18931e() == AnalysisFileType.image) {
            this.f18223e.m21316n(Arrays.asList(f18217m));
        } else {
            this.f18223e.m21316n(Arrays.asList(f18218n));
        }
    }

    public AiChooseFileAnalysisView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: a */
    public void mo19142a(AiAnalysisFile aiAnalysisFile, String str) {
        aiAnalysisFile.m18938l(AiAnalysisFile.UploadState.failed);
        this.f18222d.m21289v(aiAnalysisFile);
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: b */
    public void mo19143b(AiAnalysisFile aiAnalysisFile) {
        aiAnalysisFile.m18938l(AiAnalysisFile.UploadState.success);
        this.f18222d.m21289v(aiAnalysisFile);
        m21295i();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter.InterfaceC6058a
    /* renamed from: d */
    public void mo21290d(AiAnalysisFile aiAnalysisFile, int i11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aiAnalysisFile);
        m21305s(arrayList, this.f18225g);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter.InterfaceC6058a
    /* renamed from: e */
    public void mo21291e(AiAnalysisFile aiAnalysisFile, int i11) {
        this.f18222d.m21287t(i11);
        this.f18224f.m160246a(aiAnalysisFile);
        m21295i();
        if (this.f18222d.getItemCount() == 0) {
            m21299m();
        }
    }

    public List<AiAnalysisFile> getChooseFileList() {
        return this.f18222d.m21286s();
    }

    public List<AiAnalysisFile> getUploadWaitList() {
        List<AiAnalysisFile> listM21286s = this.f18222d.m21286s();
        ArrayList arrayList = new ArrayList();
        for (AiAnalysisFile aiAnalysisFile : listM21286s) {
            if (aiAnalysisFile.m18933g() == AiAnalysisFile.UploadState.non) {
                arrayList.add(aiAnalysisFile);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public void m21294h(AbstractC39461b abstractC39461b, AiPlatform aiPlatform) {
        this.f18224f = abstractC39461b;
        this.f18226h = aiPlatform;
        if (abstractC39461b != null) {
            abstractC39461b.m160253k(this);
        }
    }

    /* renamed from: i */
    public final void m21295i() {
        boolean z11;
        Iterator<AiAnalysisFile> it = this.f18222d.m21286s().iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = true;
                break;
            } else if (it.next().m18933g() != AiAnalysisFile.UploadState.success) {
                z11 = false;
                break;
            }
        }
        this.f18228j = z11;
        InterfaceC41144f interfaceC41144f = this.f18229k;
        if (interfaceC41144f != null) {
            interfaceC41144f.mo20674j6(z11);
        }
    }

    /* renamed from: j */
    public void m21296j() {
        this.f18222d.m21284q();
        m21299m();
    }

    /* renamed from: k */
    public String m21297k(int i11) {
        return this.f18222d.m21285r(0) == AnalysisFileType.image ? f18217m[i11] : f18218n[i11];
    }

    /* renamed from: n */
    public final void m21300n() {
        InterfaceC41144f interfaceC41144f = this.f18229k;
        if (interfaceC41144f != null) {
            interfaceC41144f.mo20634D7();
        }
    }

    /* renamed from: o */
    public final void m21301o(View view, int i11) {
        InterfaceC41145g interfaceC41145g;
        if (this.f18228j && (interfaceC41145g = this.f18230l) != null) {
            interfaceC41145g.mo153604a(view, i11);
        }
    }

    /* renamed from: p */
    public final void m21302p() {
        AiDataModel<Boolean> aiDataModelM166434a = C41140b.m166433d(this.f18226h).m166437f(this.f18222d.m21285r(0)).m166436e(this.f18222d.getItemCount()).m166434a();
        if (!aiDataModelM166434a.getData().booleanValue()) {
            if (TextUtils.isEmpty(aiDataModelM166434a.getMsg())) {
                return;
            }
            C5664i.m18857k(getContext(), aiDataModelM166434a.getMsg()).m18874s();
        } else {
            InterfaceC41145g interfaceC41145g = this.f18230l;
            if (interfaceC41145g != null) {
                interfaceC41145g.mo153604a(this.f18220b, -1);
            }
        }
    }

    /* renamed from: q */
    public final void m21303q() {
        C41902i.m169432a(this.f18221c);
        this.f18221c.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f18221c.addItemDecoration(new AnalysisDecoration(getContext(), 15.0f, 8.0f));
        FileOptionAdapter fileOptionAdapter = new FileOptionAdapter();
        this.f18223e = fileOptionAdapter;
        this.f18221c.setAdapter(fileOptionAdapter);
    }

    /* renamed from: r */
    public final void m21304r() {
        C41902i.m169432a(this.f18219a);
        int iM18810a = (int) C5659d.m18810a(getContext(), 50.0f);
        MoreChooseView moreChooseView = new MoreChooseView(getContext());
        this.f18220b = moreChooseView;
        moreChooseView.setLayoutParams(new ViewGroup.LayoutParams(iM18810a, iM18810a));
        this.f18220b.setOnClickListener(this);
        this.f18219a.m131409b(this.f18220b);
        this.f18219a.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f18219a.addItemDecoration(new AnalysisDecoration(getContext(), 15.0f, 10.0f));
        AiChooseFileAnalysisAdapter aiChooseFileAnalysisAdapter = new AiChooseFileAnalysisAdapter();
        this.f18222d = aiChooseFileAnalysisAdapter;
        aiChooseFileAnalysisAdapter.m21288u(this);
        this.f18219a.setAdapter(this.f18222d);
    }

    /* renamed from: s */
    public void m21305s(List<AiAnalysisFile> list, AbstractC39466g abstractC39466g) {
        this.f18225g = abstractC39466g;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<AiAnalysisFile> it = list.iterator();
        while (it.hasNext()) {
            it.next().m18938l(AiAnalysisFile.UploadState.uploading);
        }
        this.f18224f.m160256n(list, abstractC39466g);
    }

    public void setFileChooseCallback(InterfaceC41144f interfaceC41144f) {
        this.f18229k = interfaceC41144f;
    }

    public void setFileOptionCallback(InterfaceC41145g interfaceC41145g) {
        this.f18230l = interfaceC41145g;
    }

    public void setSupportQuickOptions(boolean z11) {
        this.f18227i = z11;
    }

    public AiChooseFileAnalysisView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21298l();
        m21304r();
        m21303q();
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: c */
    public void mo19144c(AiAnalysisFile aiAnalysisFile, int i11) {
        aiAnalysisFile.m18937k(i11);
        this.f18222d.m21289v(aiAnalysisFile);
    }

    /* renamed from: g */
    public List<AiAnalysisFile> m21293g(@NonNull List<AiAnalysisFile> list, @NonNull AiPlatform aiPlatform) {
        int i11;
        if (getChooseFileList().isEmpty()) {
            setOptionsByFirstChoose(list);
            m21300n();
        }
        int i12 = 0;
        AiDataModel<List<AiAnalysisFile>> aiDataModelM166435b = C41140b.m166433d(aiPlatform).m166437f(this.f18222d.m21285r(0)).m166436e(this.f18222d.getItemCount()).m166435b(list);
        if (!TextUtils.isEmpty(aiDataModelM166435b.getMsg())) {
            C5664i.m18857k(getContext(), aiDataModelM166435b.getMsg()).m18874s();
        }
        List<AiAnalysisFile> data = aiDataModelM166435b.getData();
        this.f18222d.m21281n(data);
        if (this.f18222d.getItemCount() > 0) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setVisibility(i11);
        SwipeRecyclerView swipeRecyclerView = this.f18221c;
        if (!this.f18227i) {
            i12 = 8;
        }
        swipeRecyclerView.setVisibility(i12);
        m21295i();
        return data;
    }

    /* renamed from: l */
    public final void m21298l() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_file_choose_display, this);
        this.f18219a = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_res);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_image_option);
        this.f18221c = swipeRecyclerView;
        swipeRecyclerView.setOnItemClickListener(new InterfaceC37621c() { // from class: w7.a
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                this.f149402a.m21301o(view, i11);
            }
        });
    }

    /* renamed from: m */
    public final void m21299m() {
        if (getVisibility() == 0) {
            this.f18221c.scrollToPosition(0);
            setVisibility(8);
            InterfaceC41144f interfaceC41144f = this.f18229k;
            if (interfaceC41144f != null) {
                interfaceC41144f.mo20660Y8();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18220b) {
            m21302p();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
