package p545eh;

import ae.C0133a;
import com.chaoxing.mobile.downloadspecial.bean.SubjectChapterItem;
import com.chaoxing.mobile.resource.Resource;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: eh.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32815a {
    /* renamed from: a */
    public final void m133487a(List<SubjectChapterItem> chapterList, JSONObject joNode) throws JSONException {
        JSONArray jSONArrayOptJSONArray = joNode.optJSONArray("children");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i11);
            Resource resource = (Resource) C0133a.m637b(jSONObject.toString(), Resource.class);
            SubjectChapterItem subjectChapterItem = new SubjectChapterItem();
            subjectChapterItem.setLayer(2);
            subjectChapterItem.setResource(resource);
            chapterList.add(subjectChapterItem);
            m133487a(chapterList, jSONObject);
        }
    }

    /* renamed from: b */
    public List<SubjectChapterItem> m133488b(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137129e(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                if (jSONObject.optInt("result") == 1) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("data").optJSONArray("list");
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i11);
                        Resource resource = (Resource) C0133a.m637b(jSONObject2.toString(), Resource.class);
                        SubjectChapterItem subjectChapterItem = new SubjectChapterItem();
                        subjectChapterItem.setLayer(1);
                        subjectChapterItem.setResource(resource);
                        arrayList.add(subjectChapterItem);
                        m133487a(arrayList, jSONObject2);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }
}
