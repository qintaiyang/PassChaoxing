package com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import m30.c;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6772g;
import p333r6.InterfaceC6766a;
import p385w7.C7692b;
import p385w7.InterfaceC7696f;
import p385w7.InterfaceC7697g;
import p416z8.C7929i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChooseFileAnalysisView extends RelativeLayout implements AiChooseFileAnalysisAdapter.InterfaceC5532a, InterfaceC6766a, View.OnClickListener {

    /* renamed from: m */
    public static final String[] f16490m = {"提取文字", "翻译文字", "这是什么", "图片配文"};

    /* renamed from: n */
    public static final String[] f16491n = {"详细总结文档内容", "生成简短摘要", "整理文件大纲", "润色一下内容"};

    /* renamed from: a */
    public SwipeRecyclerView f16492a;

    /* renamed from: b */
    public MoreChooseView f16493b;

    /* renamed from: c */
    public SwipeRecyclerView f16494c;

    /* renamed from: d */
    public AiChooseFileAnalysisAdapter f16495d;

    /* renamed from: e */
    public FileOptionAdapter f16496e;

    /* renamed from: f */
    public AbstractC6767b f16497f;

    /* renamed from: g */
    public AbstractC6772g f16498g;

    /* renamed from: h */
    public AiPlatform f16499h;

    /* renamed from: i */
    public boolean f16500i;

    /* renamed from: j */
    public boolean f16501j;

    /* renamed from: k */
    public InterfaceC7696f f16502k;

    /* renamed from: l */
    public InterfaceC7697g f16503l;

    public AiChooseFileAnalysisView(Context context) {
        this(context, null);
    }

    private void setOptionsByFirstChoose(List<AiAnalysisFile> list) {
        if (list.get(0).m15671e() == AnalysisFileType.image) {
            this.f16496e.m18066n(Arrays.asList(f16490m));
        } else {
            this.f16496e.m18066n(Arrays.asList(f16491n));
        }
    }

    public AiChooseFileAnalysisView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: a */
    public void mo15882a(AiAnalysisFile aiAnalysisFile, String str) {
        aiAnalysisFile.m15678l(AiAnalysisFile.UploadState.failed);
        this.f16495d.m18039v(aiAnalysisFile);
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: b */
    public void mo15883b(AiAnalysisFile aiAnalysisFile) {
        aiAnalysisFile.m15678l(AiAnalysisFile.UploadState.success);
        this.f16495d.m18039v(aiAnalysisFile);
        m18045i();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter.InterfaceC5532a
    /* renamed from: d */
    public void mo18040d(AiAnalysisFile aiAnalysisFile, int i9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aiAnalysisFile);
        m18055s(arrayList, this.f16498g);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisAdapter.InterfaceC5532a
    /* renamed from: e */
    public void mo18041e(AiAnalysisFile aiAnalysisFile, int i9) {
        this.f16495d.m18037t(i9);
        this.f16497f.m22191a(aiAnalysisFile);
        m18045i();
        if (this.f16495d.getItemCount() == 0) {
            m18049m();
        }
    }

    public List<AiAnalysisFile> getChooseFileList() {
        return this.f16495d.m18036s();
    }

    public List<AiAnalysisFile> getUploadWaitList() {
        List<AiAnalysisFile> listM18036s = this.f16495d.m18036s();
        ArrayList arrayList = new ArrayList();
        for (AiAnalysisFile aiAnalysisFile : listM18036s) {
            if (aiAnalysisFile.m15673g() == AiAnalysisFile.UploadState.non) {
                arrayList.add(aiAnalysisFile);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public void m18044h(AbstractC6767b abstractC6767b, AiPlatform aiPlatform) {
        this.f16497f = abstractC6767b;
        this.f16499h = aiPlatform;
        if (abstractC6767b != null) {
            abstractC6767b.m22198k(this);
        }
    }

    /* renamed from: i */
    public final void m18045i() {
        boolean z9;
        Iterator<AiAnalysisFile> it = this.f16495d.m18036s().iterator();
        while (true) {
            if (!it.hasNext()) {
                z9 = true;
                break;
            } else if (it.next().m15673g() != AiAnalysisFile.UploadState.success) {
                z9 = false;
                break;
            }
        }
        this.f16501j = z9;
        InterfaceC7696f interfaceC7696f = this.f16502k;
        if (interfaceC7696f != null) {
            interfaceC7696f.mo17415j6(z9);
        }
    }

    /* renamed from: j */
    public void m18046j() {
        this.f16495d.m18034q();
        m18049m();
    }

    /* renamed from: k */
    public String m18047k(int i9) {
        return this.f16495d.m18035r(0) == AnalysisFileType.image ? f16490m[i9] : f16491n[i9];
    }

    /* renamed from: n */
    public final void m18050n() {
        InterfaceC7696f interfaceC7696f = this.f16502k;
        if (interfaceC7696f != null) {
            interfaceC7696f.mo17375D7();
        }
    }

    /* renamed from: o */
    public final void m18051o(View view, int i9) {
        InterfaceC7697g interfaceC7697g;
        if (this.f16501j && (interfaceC7697g = this.f16503l) != null) {
            interfaceC7697g.mo20625a(view, i9);
        }
    }

    /* renamed from: p */
    public final void m18052p() {
        AiDataModel<Boolean> aiDataModelM25193a = C7692b.m25192d(this.f16499h).m25196f(this.f16495d.m18035r(0)).m25195e(this.f16495d.getItemCount()).m25193a();
        if (!aiDataModelM25193a.getData().booleanValue()) {
            if (TextUtils.isEmpty(aiDataModelM25193a.getMsg())) {
                return;
            }
            C5138i.m15597k(getContext(), aiDataModelM25193a.getMsg()).m15614s();
        } else {
            InterfaceC7697g interfaceC7697g = this.f16503l;
            if (interfaceC7697g != null) {
                interfaceC7697g.mo20625a(this.f16493b, -1);
            }
        }
    }

    /* renamed from: q */
    public final void m18053q() {
        C7929i.m26269a(this.f16494c);
        this.f16494c.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f16494c.addItemDecoration(new AnalysisDecoration(getContext(), 15.0f, 8.0f));
        FileOptionAdapter fileOptionAdapter = new FileOptionAdapter();
        this.f16496e = fileOptionAdapter;
        this.f16494c.setAdapter(fileOptionAdapter);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, com.chaoxing.aivoiceui.ui.chat.panel.tool.display.MoreChooseView] */
    /* renamed from: r */
    public final void m18054r() {
        C7929i.m26269a(this.f16492a);
        int iM15540a = (int) C5133d.m15540a(getContext(), 50.0f);
        ?? moreChooseView = new MoreChooseView(getContext());
        this.f16493b = moreChooseView;
        moreChooseView.setLayoutParams(new ViewGroup.LayoutParams(iM15540a, iM15540a));
        this.f16493b.setOnClickListener(this);
        this.f16492a.b(this.f16493b);
        this.f16492a.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f16492a.addItemDecoration(new AnalysisDecoration(getContext(), 15.0f, 10.0f));
        AiChooseFileAnalysisAdapter aiChooseFileAnalysisAdapter = new AiChooseFileAnalysisAdapter();
        this.f16495d = aiChooseFileAnalysisAdapter;
        aiChooseFileAnalysisAdapter.m18038u(this);
        this.f16492a.setAdapter(this.f16495d);
    }

    /* renamed from: s */
    public void m18055s(List<AiAnalysisFile> list, AbstractC6772g abstractC6772g) {
        this.f16498g = abstractC6772g;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<AiAnalysisFile> it = list.iterator();
        while (it.hasNext()) {
            it.next().m15678l(AiAnalysisFile.UploadState.uploading);
        }
        this.f16497f.m22201n(list, abstractC6772g);
    }

    public void setFileChooseCallback(InterfaceC7696f interfaceC7696f) {
        this.f16502k = interfaceC7696f;
    }

    public void setFileOptionCallback(InterfaceC7697g interfaceC7697g) {
        this.f16503l = interfaceC7697g;
    }

    public void setSupportQuickOptions(boolean z9) {
        this.f16500i = z9;
    }

    public AiChooseFileAnalysisView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18048l();
        m18054r();
        m18053q();
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: c */
    public void mo15884c(AiAnalysisFile aiAnalysisFile, int i9) {
        aiAnalysisFile.m15677k(i9);
        this.f16495d.m18039v(aiAnalysisFile);
    }

    /* renamed from: g */
    public List<AiAnalysisFile> m18043g(@NonNull List<AiAnalysisFile> list, @NonNull AiPlatform aiPlatform) {
        int i9;
        if (getChooseFileList().isEmpty()) {
            setOptionsByFirstChoose(list);
            m18050n();
        }
        int i10 = 0;
        AiDataModel<List<AiAnalysisFile>> aiDataModelM25194b = C7692b.m25192d(aiPlatform).m25196f(this.f16495d.m18035r(0)).m25195e(this.f16495d.getItemCount()).m25194b(list);
        if (!TextUtils.isEmpty(aiDataModelM25194b.getMsg())) {
            C5138i.m15597k(getContext(), aiDataModelM25194b.getMsg()).m15614s();
        }
        List<AiAnalysisFile> data = aiDataModelM25194b.getData();
        this.f16495d.m18031n(data);
        if (this.f16495d.getItemCount() > 0) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        setVisibility(i9);
        SwipeRecyclerView swipeRecyclerView = this.f16494c;
        if (!this.f16500i) {
            i10 = 8;
        }
        swipeRecyclerView.setVisibility(i10);
        m18045i();
        return data;
    }

    /* renamed from: l */
    public final void m18048l() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_file_choose_display, this);
        this.f16492a = viewInflate.findViewById(C5421R.id.rv_res);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_image_option);
        this.f16494c = swipeRecyclerViewFindViewById;
        swipeRecyclerViewFindViewById.setOnItemClickListener(new c() { // from class: w7.a
            /* renamed from: a */
            public final void m25190a(View view, int i9) {
                this.f23631a.m18051o(view, i9);
            }
        });
    }

    /* renamed from: m */
    public final void m18049m() {
        if (getVisibility() == 0) {
            this.f16494c.scrollToPosition(0);
            setVisibility(8);
            InterfaceC7696f interfaceC7696f = this.f16502k;
            if (interfaceC7696f != null) {
                interfaceC7696f.mo17401Y8();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16493b) {
            m18052p();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
