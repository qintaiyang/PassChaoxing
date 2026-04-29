package p911r6;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC39461b {

    /* renamed from: d */
    public static final int f143191d = 3;

    /* renamed from: a */
    public final ArrayDeque<a> f143192a = new ArrayDeque<>();

    /* renamed from: b */
    public final Map<AbstractC39464e, AiAnalysisFile> f143193b = new HashMap();

    /* renamed from: c */
    public InterfaceC39460a f143194c;

    /* renamed from: c */
    public abstract AbstractC39464e mo5283c();

    /* renamed from: d */
    public abstract AbstractC39464e mo5284d();

    /* renamed from: e */
    public abstract AbstractC39464e mo5285e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r6.b$a */
    public static class a {

        /* renamed from: a */
        public AiAnalysisFile f143195a;

        /* renamed from: b */
        public AbstractC39466g f143196b;

        public a(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
            this.f143195a = analysisFile;
            this.f143196b = uploadParam;
        }
    }

    /* renamed from: a */
    public void m160246a(@NonNull AiAnalysisFile analysisFile) {
        for (AbstractC39464e abstractC39464e : this.f143193b.keySet()) {
            if (this.f143193b.get(abstractC39464e) == analysisFile) {
                abstractC39464e.mo5280a();
                return;
            }
        }
    }

    /* renamed from: b */
    public void m160247b() {
        this.f143192a.clear();
        if (this.f143193b.isEmpty()) {
            return;
        }
        Iterator<AbstractC39464e> it = this.f143193b.keySet().iterator();
        while (it.hasNext()) {
            it.next().mo5280a();
        }
    }

    /* renamed from: f */
    public void m160248f(AiAnalysisFile analysisFile, String msg) {
        InterfaceC39460a interfaceC39460a = this.f143194c;
        if (interfaceC39460a != null) {
            interfaceC39460a.mo19142a(analysisFile, msg);
        }
    }

    /* renamed from: g */
    public void m160249g(AbstractC39464e uploader, String msg) {
        AiAnalysisFile aiAnalysisFile = this.f143193b.get(uploader);
        InterfaceC39460a interfaceC39460a = this.f143194c;
        if (interfaceC39460a != null) {
            interfaceC39460a.mo19142a(aiAnalysisFile, msg);
        }
        this.f143193b.remove(uploader);
        m160252j();
    }

    /* renamed from: h */
    public void m160250h(AbstractC39464e uploader, int progress) {
        AiAnalysisFile aiAnalysisFile = this.f143193b.get(uploader);
        InterfaceC39460a interfaceC39460a = this.f143194c;
        if (interfaceC39460a != null) {
            interfaceC39460a.mo19144c(aiAnalysisFile, progress);
        }
    }

    /* renamed from: i */
    public void m160251i(AbstractC39464e uploader) {
        AiAnalysisFile aiAnalysisFile = this.f143193b.get(uploader);
        InterfaceC39460a interfaceC39460a = this.f143194c;
        if (interfaceC39460a != null) {
            interfaceC39460a.mo19143b(aiAnalysisFile);
        }
        this.f143193b.remove(uploader);
        m160252j();
    }

    /* renamed from: j */
    public void m160252j() {
        a aVarPoll = this.f143192a.poll();
        if (aVarPoll != null) {
            m160255m(aVarPoll.f143195a, aVarPoll.f143196b);
        }
    }

    /* renamed from: k */
    public void m160253k(InterfaceC39460a callback) {
        this.f143194c = callback;
    }

    /* renamed from: m */
    public void m160255m(@NonNull AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        if (this.f143193b.size() == 3) {
            this.f143192a.add(new a(analysisFile, uploadParam));
        } else {
            m160254l(analysisFile, uploadParam);
        }
    }

    /* renamed from: l */
    public void m160254l(AiAnalysisFile analysisFile, AbstractC39466g uploadParam) {
        AbstractC39464e abstractC39464eMo5283c;
        if (analysisFile.m18931e() == AnalysisFileType.image) {
            abstractC39464eMo5283c = mo5285e();
        } else if (analysisFile.m18931e() == AnalysisFileType.file) {
            abstractC39464eMo5283c = mo5284d();
        } else if (analysisFile.m18931e() == AnalysisFileType.cloud_file) {
            abstractC39464eMo5283c = mo5283c();
        } else {
            abstractC39464eMo5283c = null;
        }
        if (abstractC39464eMo5283c == null) {
            m160248f(analysisFile, "file upload failed, not support");
        } else {
            this.f143193b.put(abstractC39464eMo5283c, analysisFile);
            abstractC39464eMo5283c.mo5281c(analysisFile, uploadParam);
        }
    }

    /* renamed from: n */
    public void m160256n(@NonNull List<AiAnalysisFile> analysisFiles, AbstractC39466g uploadParam) {
        Iterator<AiAnalysisFile> it = analysisFiles.iterator();
        while (it.hasNext()) {
            m160255m(it.next(), uploadParam);
        }
    }
}
