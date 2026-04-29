package p385w7;

import a5.b;
import a5.d;
import android.app.Application;
import android.content.Context;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5421R;
import java.util.ArrayList;
import java.util.List;
import p206f5.C5843a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w7.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7692b {

    /* renamed from: d */
    public static final int f23632d = 100;

    /* renamed from: e */
    public static final int f23633e = 101;

    /* renamed from: f */
    public static final int f23634f = 102;

    /* renamed from: a */
    public final C5843a f23635a;

    /* renamed from: b */
    public AnalysisFileType f23636b;

    /* renamed from: c */
    public int f23637c;

    /* renamed from: c */
    public static String m25191c(Context context, C5843a c5843a, int i9) {
        switch (i9) {
            case 100:
                return context.getString(C5421R.string.cxai_not_mix_image_and_file);
            case 101:
                return String.format(context.getString(C5421R.string.cxai_choose_file_limit), Integer.valueOf(c5843a.m19684g()), (c5843a.m19686i() / 1048576.0f) + "M");
            case 102:
                return String.format(context.getString(C5421R.string.cxai_choose_image_limit), Integer.valueOf(c5843a.m19687j()));
            default:
                return "";
        }
    }

    /* renamed from: b */
    public AiDataModel<List<AiAnalysisFile>> m25194b(List<AiAnalysisFile> list) {
        AnalysisFileType analysisFileTypeM15671e = list.get(0).m15671e();
        AnalysisFileType analysisFileType = this.f23636b;
        if (analysisFileType != null && !analysisFileType.same(analysisFileTypeM15671e)) {
            return m25197g(100);
        }
        if (analysisFileTypeM15671e == AnalysisFileType.image && this.f23637c + list.size() > this.f23635a.m19687j()) {
            int iM19687j = this.f23635a.m19687j() - this.f23637c;
            return m25198h(102, iM19687j > 0 ? list.subList(0, iM19687j) : new ArrayList<>());
        }
        if (analysisFileTypeM15671e != AnalysisFileType.file && analysisFileTypeM15671e != AnalysisFileType.cloud_file) {
            return m25198h(0, list);
        }
        ArrayList arrayList = new ArrayList();
        for (AiAnalysisFile aiAnalysisFile : list) {
            if (aiAnalysisFile.m15669c() != null && aiAnalysisFile.m15669c().getLength() <= this.f23635a.m19686i()) {
                arrayList.add(aiAnalysisFile);
            }
        }
        if (this.f23637c + arrayList.size() <= this.f23635a.m19684g()) {
            return m25198h(arrayList.size() != list.size() ? 101 : 0, arrayList);
        }
        int iM19684g = this.f23635a.m19684g() - this.f23637c;
        return m25198h(101, iM19684g > 0 ? arrayList.subList(0, iM19684g) : new ArrayList<>());
    }

    /* renamed from: d */
    public static C7692b m25192d(AiPlatform aiPlatform) {
        return new C7692b(aiPlatform);
    }

    /* renamed from: e */
    public C7692b m25195e(int i9) {
        this.f23637c = i9;
        return this;
    }

    /* renamed from: f */
    public C7692b m25196f(AnalysisFileType analysisFileType) {
        this.f23636b = analysisFileType;
        return this;
    }

    /* renamed from: g */
    public final AiDataModel<List<AiAnalysisFile>> m25197g(int i9) {
        return m25198h(i9, new ArrayList());
    }

    /* renamed from: h */
    public final AiDataModel<List<AiAnalysisFile>> m25198h(int i9, List<AiAnalysisFile> list) {
        AiDataModel<List<AiAnalysisFile>> aiDataModel = new AiDataModel<>();
        aiDataModel.setResult(i9);
        aiDataModel.setData(list);
        aiDataModel.setMsg(m25191c(b.f().g(), this.f23635a, i9));
        return aiDataModel;
    }

    public C7692b(AiPlatform aiPlatform) {
        this.f23635a = d.e().m15742d(aiPlatform);
    }

    /* renamed from: a */
    public AiDataModel<Boolean> m25193a() {
        Application applicationG = b.f().g();
        AiDataModel<Boolean> aiDataModel = new AiDataModel<>();
        AnalysisFileType analysisFileType = this.f23636b;
        boolean z9 = false;
        if (analysisFileType == AnalysisFileType.image) {
            if (this.f23637c < this.f23635a.m19687j()) {
                z9 = true;
            }
            aiDataModel.setData(Boolean.valueOf(z9));
            aiDataModel.setMsg(m25191c(applicationG, this.f23635a, 102));
            return aiDataModel;
        }
        if (analysisFileType != AnalysisFileType.file && analysisFileType != AnalysisFileType.cloud_file) {
            return aiDataModel;
        }
        if (this.f23637c < this.f23635a.m19684g()) {
            z9 = true;
        }
        aiDataModel.setData(Boolean.valueOf(z9));
        aiDataModel.setMsg(m25191c(applicationG, this.f23635a, 101));
        return aiDataModel;
    }
}
