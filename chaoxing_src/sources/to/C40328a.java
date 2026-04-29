package to;

import android.text.TextUtils;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.unit.CityInfo;
import com.fanzhou.util.C26107m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: to.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40328a {
    /* renamed from: b */
    public final List<CityInfo> m163736b(String jsonString) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(jsonString)) {
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                jSONObject.optInt("cityNums");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("citys");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject != null) {
                            CityInfo cityInfo = new CityInfo();
                            cityInfo.setId(jSONObjectOptJSONObject.optString("id"));
                            cityInfo.setName(jSONObjectOptJSONObject.optString("name"));
                            arrayList.add(cityInfo);
                        }
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public List<CityInfo> m163735a() {
        return m163736b(C26107m.m106675h(C21883s.m86718I2()));
    }
}
