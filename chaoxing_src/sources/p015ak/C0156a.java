package p015ak;

import com.chaoxing.mobile.microvideo.MicroVideoInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.task.MyAsyncTask;
import com.fanzhou.util.C26107m;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ht.C33688c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ak.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0156a extends MyAsyncTask<String, MicroVideoInfo, C35200b> {

    /* renamed from: h */
    public InterfaceC26057a f648h;

    /* renamed from: y */
    public static void m885y(C35200b pageInfo, JSONObject json) {
        pageInfo.m139993e(json.optInt("allCount"));
        pageInfo.m139994f(json.optInt("page"));
        pageInfo.m139995g(json.optInt("pageSize"));
        pageInfo.m139996h(json.optInt("pageCount"));
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f648h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f648h = asyncTaskListener;
    }

    /* renamed from: v */
    public static C35200b m884v(String url, List<MicroVideoInfo> videoInfos) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return null;
        }
        C35200b c35200b = new C35200b();
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("msg");
                m885y(c35200b, jSONObject2);
                JSONArray jSONArray = jSONObject2.getJSONArray("list");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        MicroVideoInfo microVideoInfo = new MicroVideoInfo();
                        microVideoInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        microVideoInfo.setAuthorIntroductor(jSONObjectOptJSONObject.optString("auIntroductor"));
                        microVideoInfo.setKeyword(jSONObjectOptJSONObject.optString("keyword"));
                        microVideoInfo.setCover(jSONObjectOptJSONObject.optString("cover"));
                        microVideoInfo.setDownloadTimes(jSONObjectOptJSONObject.optInt("downloadTimes"));
                        microVideoInfo.setInserttime(jSONObjectOptJSONObject.optLong("inserttime"));
                        microVideoInfo.setIphoneAddr(jSONObjectOptJSONObject.optString("iphoneAddr"));
                        microVideoInfo.setLonger(jSONObjectOptJSONObject.optString("longer"));
                        microVideoInfo.setPath(jSONObjectOptJSONObject.optString("path"));
                        microVideoInfo.setPlaytimes(jSONObjectOptJSONObject.optInt(C33688c.d.f128922o));
                        microVideoInfo.setSource(jSONObjectOptJSONObject.optString("source"));
                        microVideoInfo.setSummary(jSONObjectOptJSONObject.optString("summary"));
                        microVideoInfo.setUnit(jSONObjectOptJSONObject.optString("unit"));
                        microVideoInfo.setVideoName(jSONObjectOptJSONObject.optString("videoName"));
                        microVideoInfo.setVideodxid(jSONObjectOptJSONObject.optString("videodxid"));
                        videoInfos.add(microVideoInfo);
                    }
                }
            }
            return c35200b;
        } catch (Exception e11) {
            e11.printStackTrace();
            return c35200b;
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: e */
    public /* bridge */ /* synthetic */ C35200b mo886e(String[] params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C35200b c35200bM891u = m891u(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM891u;
    }

    /* renamed from: u */
    public C35200b m891u(String... params) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ArrayList arrayList = new ArrayList();
        C35200b c35200bM884v = m884v(params[0], arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mo889q((MicroVideoInfo) it.next());
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c35200bM884v;
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void mo887o(C35200b result) {
        super.mo887o(result);
        InterfaceC26057a interfaceC26057a = this.f648h;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    @Override // com.fanzhou.task.MyAsyncTask
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo889q(MicroVideoInfo... values) {
        InterfaceC26057a interfaceC26057a;
        if (!m106460k() && (interfaceC26057a = this.f648h) != null) {
            interfaceC26057a.onUpdateProgress(values[0]);
        }
    }
}
