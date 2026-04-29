package p333r6;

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
public abstract class AbstractC6767b {

    /* renamed from: d */
    public static final int f20324d = 3;

    /* renamed from: a */
    public final ArrayDeque<a> f20325a = new ArrayDeque<>();

    /* renamed from: b */
    public final Map<AbstractC6770e, AiAnalysisFile> f20326b = new HashMap();

    /* renamed from: c */
    public InterfaceC6766a f20327c;

    /* renamed from: c */
    public abstract AbstractC6770e mo2213c();

    /* renamed from: d */
    public abstract AbstractC6770e mo2214d();

    /* renamed from: e */
    public abstract AbstractC6770e mo2215e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r6.b$a */
    public static class a {

        /* renamed from: a */
        public AiAnalysisFile f20328a;

        /* renamed from: b */
        public AbstractC6772g f20329b;

        public a(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
            this.f20328a = analysisFile;
            this.f20329b = uploadParam;
        }
    }

    /* renamed from: a */
    public void m22191a(@NonNull AiAnalysisFile analysisFile) {
        for (AbstractC6770e abstractC6770e : this.f20326b.keySet()) {
            if (this.f20326b.get(abstractC6770e) == analysisFile) {
                abstractC6770e.mo2210a();
                return;
            }
        }
    }

    /* renamed from: b */
    public void m22192b() {
        this.f20325a.clear();
        if (this.f20326b.isEmpty()) {
            return;
        }
        Iterator<AbstractC6770e> it = this.f20326b.keySet().iterator();
        while (it.hasNext()) {
            it.next().mo2210a();
        }
    }

    /* renamed from: f */
    public void m22193f(AiAnalysisFile analysisFile, String msg) {
        InterfaceC6766a interfaceC6766a = this.f20327c;
        if (interfaceC6766a != null) {
            interfaceC6766a.mo15882a(analysisFile, msg);
        }
    }

    /* renamed from: g */
    public void m22194g(AbstractC6770e uploader, String msg) {
        AiAnalysisFile aiAnalysisFile = this.f20326b.get(uploader);
        InterfaceC6766a interfaceC6766a = this.f20327c;
        if (interfaceC6766a != null) {
            interfaceC6766a.mo15882a(aiAnalysisFile, msg);
        }
        this.f20326b.remove(uploader);
        m22197j();
    }

    /* renamed from: h */
    public void m22195h(AbstractC6770e uploader, int progress) {
        AiAnalysisFile aiAnalysisFile = this.f20326b.get(uploader);
        InterfaceC6766a interfaceC6766a = this.f20327c;
        if (interfaceC6766a != null) {
            interfaceC6766a.mo15884c(aiAnalysisFile, progress);
        }
    }

    /* renamed from: i */
    public void m22196i(AbstractC6770e uploader) {
        AiAnalysisFile aiAnalysisFile = this.f20326b.get(uploader);
        InterfaceC6766a interfaceC6766a = this.f20327c;
        if (interfaceC6766a != null) {
            interfaceC6766a.mo15883b(aiAnalysisFile);
        }
        this.f20326b.remove(uploader);
        m22197j();
    }

    /* renamed from: j */
    public void m22197j() {
        a aVarPoll = this.f20325a.poll();
        if (aVarPoll != null) {
            m22200m(aVarPoll.f20328a, aVarPoll.f20329b);
        }
    }

    /* renamed from: k */
    public void m22198k(InterfaceC6766a callback) {
        this.f20327c = callback;
    }

    /* renamed from: m */
    public void m22200m(@NonNull AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        if (this.f20326b.size() == 3) {
            this.f20325a.add(new a(analysisFile, uploadParam));
        } else {
            m22199l(analysisFile, uploadParam);
        }
    }

    /* renamed from: l */
    public void m22199l(AiAnalysisFile analysisFile, AbstractC6772g uploadParam) {
        AbstractC6770e abstractC6770eMo2213c;
        if (analysisFile.m15671e() == AnalysisFileType.image) {
            abstractC6770eMo2213c = mo2215e();
        } else if (analysisFile.m15671e() == AnalysisFileType.file) {
            abstractC6770eMo2213c = mo2214d();
        } else if (analysisFile.m15671e() == AnalysisFileType.cloud_file) {
            abstractC6770eMo2213c = mo2213c();
        } else {
            abstractC6770eMo2213c = null;
        }
        if (abstractC6770eMo2213c == null) {
            m22193f(analysisFile, "file upload failed, not support");
        } else {
            this.f20326b.put(abstractC6770eMo2213c, analysisFile);
            abstractC6770eMo2213c.mo2211c(analysisFile, uploadParam);
        }
    }

    /* renamed from: n */
    public void m22201n(@NonNull List<AiAnalysisFile> analysisFiles, AbstractC6772g uploadParam) {
        Iterator<AiAnalysisFile> it = analysisFiles.iterator();
        while (it.hasNext()) {
            m22200m(it.next(), uploadParam);
        }
    }
}
