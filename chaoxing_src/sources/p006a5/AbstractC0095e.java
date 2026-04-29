package p006a5;

import androidx.fragment.app.Fragment;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a5.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0095e {

    /* renamed from: a */
    public a f295a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a5.e$a */
    public interface a {
        /* renamed from: r7 */
        void mo427r7(List<AiAnalysisFile> analysisFileList);
    }

    /* renamed from: a */
    public abstract void mo425a(Fragment fragment, List<String> ext);

    /* renamed from: b */
    public void m426b(a callback) {
        this.f295a = callback;
    }
}
