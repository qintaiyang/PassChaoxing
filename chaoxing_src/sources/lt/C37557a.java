package lt;

import com.chaoxing.video.document.VideoSeriesInfo;
import ht.C33688c;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p724kt.C37264a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37557a {

    /* renamed from: i */
    public static final String f138526i = "ParserPageSeriesJson";

    /* renamed from: b */
    public String f138528b;

    /* renamed from: c */
    public ArrayList<VideoSeriesInfo> f138529c = new ArrayList<>();

    /* renamed from: d */
    public ArrayList<VideoSeriesInfo> f138530d = new ArrayList<>();

    /* renamed from: e */
    public ArrayList<VideoSeriesInfo> f138531e = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<VideoSeriesInfo> f138532f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<VideoSeriesInfo> f138533g = new ArrayList<>();

    /* renamed from: h */
    public ArrayList<VideoSeriesInfo> f138534h = new ArrayList<>();

    /* renamed from: a */
    public int f138527a = -1;

    /* renamed from: a */
    public final void m154435a() {
        try {
            JSONObject jSONObject = new JSONObject(new String(this.f138528b.getBytes(), "utf-8"));
            m154436b(jSONObject.getJSONArray("seriesitem_hot"), 0);
            m154436b(jSONObject.getJSONArray("seriesitem_master"), 1);
            m154436b(jSONObject.getJSONArray("seriesitem_philosophy"), 2);
            m154436b(jSONObject.getJSONArray("seriesitem_literature"), 3);
            m154436b(jSONObject.getJSONArray("seriesitem_economy"), 4);
            m154436b(jSONObject.getJSONArray("seriesitem_history"), 5);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public void m154437c(String surl) {
        C37264a c37264a = new C37264a();
        c37264a.m153226h(surl);
        c37264a.m153223e();
        if (c37264a.m153224f() != 200) {
            this.f138527a = 1;
            return;
        }
        this.f138528b = c37264a.m153225g();
        m154435a();
        this.f138527a = 0;
    }

    /* renamed from: d */
    public int m154438d() {
        return this.f138527a;
    }

    /* renamed from: e */
    public ArrayList<VideoSeriesInfo> m154439e(int idx) {
        return idx == 0 ? this.f138529c : idx == 1 ? this.f138530d : idx == 2 ? this.f138531e : idx == 3 ? this.f138532f : idx == 4 ? this.f138533g : this.f138534h;
    }

    /* renamed from: f */
    public void m154440f(String json) {
        this.f138528b = json;
    }

    /* renamed from: b */
    public void m154436b(JSONArray jsObj, int idx) throws JSONException {
        int length = jsObj.length();
        for (int i11 = 0; i11 < length; i11++) {
            VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
            JSONObject jSONObject = jsObj.getJSONObject(i11);
            try {
                videoSeriesInfo.setSerid(jSONObject.getString("id"));
                videoSeriesInfo.setTitle(jSONObject.getString("title"));
                videoSeriesInfo.setKeySpeaker(jSONObject.getString("owner"));
                videoSeriesInfo.setSubject(jSONObject.getString("catename"));
                videoSeriesInfo.setCover(jSONObject.getString("coverurl"));
                videoSeriesInfo.setScore(jSONObject.getString(C33688c.d.f128924q));
                videoSeriesInfo.setScoreCount(jSONObject.getString("scorecount"));
                videoSeriesInfo.setDate(jSONObject.getString("date"));
                videoSeriesInfo.setAbstracts(jSONObject.getString("ownerintro"));
                videoSeriesInfo.setPlaytimes(jSONObject.getString(C33688c.d.f128922o));
                videoSeriesInfo.setSpeakerPhoto(jSONObject.getString("ownerphoto"));
                if (idx != 0) {
                    if (idx != 1) {
                        if (idx != 2) {
                            if (idx != 3) {
                                if (idx != 4) {
                                    if (idx == 5) {
                                        this.f138534h.add(videoSeriesInfo);
                                    }
                                } else {
                                    this.f138533g.add(videoSeriesInfo);
                                }
                            } else {
                                this.f138532f.add(videoSeriesInfo);
                            }
                        } else {
                            this.f138531e.add(videoSeriesInfo);
                        }
                    } else {
                        this.f138530d.add(videoSeriesInfo);
                    }
                } else {
                    this.f138529c.add(videoSeriesInfo);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f138527a = 3;
                return;
            }
        }
    }
}
