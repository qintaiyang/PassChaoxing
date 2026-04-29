package p1041w7;

import android.app.Application;
import android.content.Context;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5947R;
import java.util.ArrayList;
import java.util.List;
import p006a5.C0092b;
import p006a5.C0094d;
import p566f5.C32965a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w7.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41140b {

    /* renamed from: d */
    public static final int f149403d = 100;

    /* renamed from: e */
    public static final int f149404e = 101;

    /* renamed from: f */
    public static final int f149405f = 102;

    /* renamed from: a */
    public final C32965a f149406a;

    /* renamed from: b */
    public AnalysisFileType f149407b;

    /* renamed from: c */
    public int f149408c;

    /* renamed from: c */
    public static String m166432c(Context context, C32965a c32965a, int i11) {
        switch (i11) {
            case 100:
                return context.getString(C5947R.string.cxai_not_mix_image_and_file);
            case 101:
                return String.format(context.getString(C5947R.string.cxai_choose_file_limit), Integer.valueOf(c32965a.m134013g()), (c32965a.m134015i() / 1048576.0f) + "M");
            case 102:
                return String.format(context.getString(C5947R.string.cxai_choose_image_limit), Integer.valueOf(c32965a.m134016j()));
            default:
                return "";
        }
    }

    /* renamed from: b */
    public AiDataModel<List<AiAnalysisFile>> m166435b(List<AiAnalysisFile> list) {
        AnalysisFileType analysisFileTypeM18931e = list.get(0).m18931e();
        AnalysisFileType analysisFileType = this.f149407b;
        if (analysisFileType != null && !analysisFileType.same(analysisFileTypeM18931e)) {
            return m166438g(100);
        }
        if (analysisFileTypeM18931e == AnalysisFileType.image && this.f149408c + list.size() > this.f149406a.m134016j()) {
            int iM134016j = this.f149406a.m134016j() - this.f149408c;
            return m166439h(102, iM134016j > 0 ? list.subList(0, iM134016j) : new ArrayList<>());
        }
        if (analysisFileTypeM18931e != AnalysisFileType.file && analysisFileTypeM18931e != AnalysisFileType.cloud_file) {
            return m166439h(0, list);
        }
        ArrayList arrayList = new ArrayList();
        for (AiAnalysisFile aiAnalysisFile : list) {
            if (aiAnalysisFile.m18929c() != null && aiAnalysisFile.m18929c().getLength() <= this.f149406a.m134015i()) {
                arrayList.add(aiAnalysisFile);
            }
        }
        if (this.f149408c + arrayList.size() <= this.f149406a.m134013g()) {
            return m166439h(arrayList.size() != list.size() ? 101 : 0, arrayList);
        }
        int iM134013g = this.f149406a.m134013g() - this.f149408c;
        return m166439h(101, iM134013g > 0 ? arrayList.subList(0, iM134013g) : new ArrayList<>());
    }

    /* renamed from: d */
    public static C41140b m166433d(AiPlatform aiPlatform) {
        return new C41140b(aiPlatform);
    }

    /* renamed from: e */
    public C41140b m166436e(int i11) {
        this.f149408c = i11;
        return this;
    }

    /* renamed from: f */
    public C41140b m166437f(AnalysisFileType analysisFileType) {
        this.f149407b = analysisFileType;
        return this;
    }

    /* renamed from: g */
    public final AiDataModel<List<AiAnalysisFile>> m166438g(int i11) {
        return m166439h(i11, new ArrayList());
    }

    /* renamed from: h */
    public final AiDataModel<List<AiAnalysisFile>> m166439h(int i11, List<AiAnalysisFile> list) {
        AiDataModel<List<AiAnalysisFile>> aiDataModel = new AiDataModel<>();
        aiDataModel.setResult(i11);
        aiDataModel.setData(list);
        aiDataModel.setMsg(m166432c(C0092b.m378f().m385g(), this.f149406a, i11));
        return aiDataModel;
    }

    public C41140b(AiPlatform aiPlatform) {
        this.f149406a = C0094d.m405e().m19002d(aiPlatform);
    }

    /* renamed from: a */
    public AiDataModel<Boolean> m166434a() {
        Application applicationM385g = C0092b.m378f().m385g();
        AiDataModel<Boolean> aiDataModel = new AiDataModel<>();
        AnalysisFileType analysisFileType = this.f149407b;
        boolean z11 = false;
        if (analysisFileType == AnalysisFileType.image) {
            if (this.f149408c < this.f149406a.m134016j()) {
                z11 = true;
            }
            aiDataModel.setData(Boolean.valueOf(z11));
            aiDataModel.setMsg(m166432c(applicationM385g, this.f149406a, 102));
            return aiDataModel;
        }
        if (analysisFileType != AnalysisFileType.file && analysisFileType != AnalysisFileType.cloud_file) {
            return aiDataModel;
        }
        if (this.f149408c < this.f149406a.m134013g()) {
            z11 = true;
        }
        aiDataModel.setData(Boolean.valueOf(z11));
        aiDataModel.setMsg(m166432c(applicationM385g, this.f149406a, 101));
        return aiDataModel;
    }
}
