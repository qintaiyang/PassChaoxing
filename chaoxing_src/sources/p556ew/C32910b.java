package p556ew;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.document.BookInfo;
import com.fanzhou.scholarship.document.BookReview;
import com.fanzhou.scholarship.document.C25893a;
import com.fanzhou.scholarship.document.C25896d;
import com.fanzhou.scholarship.document.CateInfo;
import com.fanzhou.scholarship.document.JourCatalogInfo;
import com.fanzhou.scholarship.document.JourCategoryInfo;
import com.fanzhou.scholarship.document.JourContent;
import com.fanzhou.scholarship.document.JourInfo;
import com.fanzhou.scholarship.document.JournalDetailInfo;
import com.fanzhou.scholarship.document.NPAreaInfo;
import com.fanzhou.scholarship.document.NPCatalogInfo;
import com.fanzhou.scholarship.document.NPCategoryInfo;
import com.fanzhou.scholarship.document.NPChannelInfo;
import com.fanzhou.scholarship.document.NewsSearchResult;
import com.fanzhou.util.C26100f;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.google.gson.internal.bind.TypeAdapters;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.pro.C30836f;
import cw.C32308d;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1100xv.C41488a;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ew.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32910b {
    /* renamed from: C */
    public static int m133786C(String url, List<NPCatalogInfo> list) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("resultcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("result");
                while (i11 < jSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        NPCatalogInfo nPCatalogInfo = new NPCatalogInfo();
                        nPCatalogInfo.setDate(jSONObjectOptJSONObject.optString("date"));
                        nPCatalogInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        list.add(nPCatalogInfo);
                    }
                    i11++;
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: D */
    public static int m133787D(String url, List<CateInfo> list) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("resultcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("result");
                while (i11 < jSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        NPCategoryInfo nPCategoryInfo = new NPCategoryInfo();
                        nPCategoryInfo.setcId(jSONObjectOptJSONObject.optString("npid"));
                        nPCategoryInfo.setName(jSONObjectOptJSONObject.optString("npname"));
                        nPCategoryInfo.setPeriod(jSONObjectOptJSONObject.optString("period"));
                        nPCategoryInfo.setIssn(jSONObjectOptJSONObject.optString("issn"));
                        nPCategoryInfo.setImgLink(jSONObjectOptJSONObject.optString("imgLink"));
                        list.add(nPCategoryInfo);
                    }
                    i11++;
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: I */
    public static int m133792I(String url, List<Map<String, Object>> searchResultList) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("count");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("hits");
                while (i11 < jSONArray.length()) {
                    Map<String, Object> map = new HashMap<>();
                    NewsSearchResult newsSearchResult = new NewsSearchResult();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        newsSearchResult.setContent(C26100f.m106619b(jSONObjectOptJSONObject.optString("content")));
                        newsSearchResult.setTitle(C26100f.m106619b(jSONObjectOptJSONObject.optString("title")));
                        newsSearchResult.setPublishdate(jSONObjectOptJSONObject.optString("publishdate"));
                        newsSearchResult.setUrl(jSONObjectOptJSONObject.optString("url"));
                        map.put("resultInfo", newsSearchResult);
                        searchResultList.add(map);
                    }
                    i11++;
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: L */
    public static int m133795L(String url, List<Map<String, Object>> searchResultList) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (C33960f.m137127c(strM106675h)) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h.trim());
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("results");
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    Map<String, Object> map = new HashMap<>();
                    SearchResultInfo searchResultInfo = new SearchResultInfo();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
                    if (jSONObjectOptJSONObject != null) {
                        searchResultInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        searchResultInfo.setCoverUrl(jSONObjectOptJSONObject.optString("coverurl"));
                        searchResultInfo.setPdfUrl(jSONObjectOptJSONObject.optString("pdfurl"));
                        searchResultInfo.setTitle(jSONObjectOptJSONObject.optString("title"));
                        searchResultInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        searchResultInfo.setYear(jSONObjectOptJSONObject.optString("year"));
                        searchResultInfo.setReadUrl(jSONObjectOptJSONObject.optString("readurl"));
                        searchResultInfo.setContent(jSONObjectOptJSONObject.optString("content"));
                        searchResultInfo.setPagenum(jSONObjectOptJSONObject.optString("pageNum"));
                        searchResultInfo.setKname(jSONObjectOptJSONObject.optString("knam"));
                        searchResultInfo.setQiHao(jSONObjectOptJSONObject.optString("qihao"));
                        searchResultInfo.setIsbn(jSONObjectOptJSONObject.optString("isbn"));
                        searchResultInfo.setIntroduce(jSONObjectOptJSONObject.optString("introduce"));
                        searchResultInfo.setFirsturl(jSONObjectOptJSONObject.optString("firsturl"));
                        searchResultInfo.setReaderUrl(jSONObjectOptJSONObject.optString("readerurl"));
                        searchResultInfo.setPages(jSONObjectOptJSONObject.optString(C30836f.f118393t));
                        searchResultInfo.setKeyword(jSONObjectOptJSONObject.optString("keyword"));
                        searchResultInfo.setSsnum(jSONObjectOptJSONObject.optString(C41948a.c.f152351e));
                        searchResultInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        searchResultInfo.setDetailUrl(jSONObjectOptJSONObject.optString("interfdetailurl"));
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            StringBuffer stringBuffer = new StringBuffer();
                            for (int i13 = 0; i13 < jSONArrayOptJSONArray.length(); i13++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i13);
                                if (jSONObjectOptJSONObject2 != null) {
                                    stringBuffer.append(jSONObjectOptJSONObject2.optString("name"));
                                    if (i13 < jSONArrayOptJSONArray.length() - 1) {
                                        stringBuffer.append("，");
                                    }
                                }
                            }
                            searchResultInfo.setFrom(stringBuffer.toString());
                        }
                        map.put("resultInfo", searchResultInfo);
                        searchResultList.add(map);
                    }
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: O */
    public static int m133798O(String url, List<C25896d> videos) {
        try {
            JSONObject jSONObject = new JSONObject(C26107m.m106675h(url));
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("results");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        C25896d c25896d = new C25896d();
                        c25896d.m105781j(jSONObject2.optString("catedoc"));
                        c25896d.m105782k(jSONObject2.optString(C41948a.c.f152355i));
                        c25896d.m105783l(jSONObject2.optString("introduction"));
                        c25896d.m105784m(jSONObject2.optString("keyword"));
                        c25896d.m105785n(jSONObject2.optString("other"));
                        c25896d.m105786o(jSONObject2.optString(SocialConstants.PARAM_APP_ICON));
                        c25896d.m105787p(jSONObject2.optString("subtitles"));
                        c25896d.m105788q(jSONObject2.optString("videolink"));
                        c25896d.m105789r(jSONObject2.optString("videotitle"));
                        videos.add(c25896d);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                return iOptInt;
            } catch (JSONException e12) {
                e12.printStackTrace();
                return 0;
            }
        } catch (JSONException e13) {
            e13.printStackTrace();
            return 0;
        }
    }

    /* renamed from: g */
    public static ArrayList<Map<String, Object>> m133807g(String urlPath) throws Exception {
        ArrayList<Map<String, Object>> arrayList = null;
        try {
            String strM106675h = C26107m.m106675h(urlPath);
            if (strM106675h == null) {
                return null;
            }
            ArrayList<Map<String, Object>> arrayList2 = new ArrayList<>();
            try {
                JSONArray jSONArray = new JSONObject(strM106675h).getJSONArray("items");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i11);
                    BookInfo bookInfo = new BookInfo();
                    HashMap map = new HashMap();
                    bookInfo.setHref(jSONObject.optString("href") + "&type=epubExtension");
                    bookInfo.setImgLink(jSONObject.optString("imgLink"));
                    bookInfo.setTitle(jSONObject.optString("title"));
                    bookInfo.setAuthor(jSONObject.optString("author"));
                    bookInfo.setNpid(jSONObject.optString("npid"));
                    bookInfo.setMagid(jSONObject.optString("magid"));
                    bookInfo.setDxid(jSONObject.optString(C41948a.c.f152355i));
                    bookInfo.setSsnum(jSONObject.optString(C41948a.c.f152351e));
                    bookInfo.setIsbn(jSONObject.optString("isbn"));
                    bookInfo.setIssn(jSONObject.optString("issn"));
                    bookInfo.setPeriod(jSONObject.optString("period"));
                    bookInfo.setSeriesName(jSONObject.optString("seriesName"));
                    map.put("hotBook", bookInfo);
                    arrayList2.add(map);
                }
                return arrayList2;
            } catch (Exception e11) {
                e = e11;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: i */
    public static int m133809i(String url, ArrayList<JourContent> list) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("results");
                while (i11 < jSONArray.length()) {
                    JourContent jourContent = new JourContent();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        jourContent.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        jourContent.setCoverUrl(jSONObjectOptJSONObject.optString("coverurl"));
                        jourContent.setPdfUrl(jSONObjectOptJSONObject.optString("pdfurl"));
                        jourContent.setTitle(jSONObjectOptJSONObject.optString("title"));
                        jourContent.setUrl(jSONObjectOptJSONObject.optString("url"));
                        jourContent.setYear(jSONObjectOptJSONObject.optString("year"));
                        jourContent.setId(jSONObjectOptJSONObject.optString("id"));
                        jourContent.setQihao(jSONObjectOptJSONObject.optString("qihao"));
                        jourContent.setKname(jSONObjectOptJSONObject.optString("knam"));
                        list.add(jourContent);
                    }
                    i11++;
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: j */
    public static int m133810j(String url, List<JourContent> searchResultList) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("results");
                while (i11 < jSONArray.length()) {
                    JourContent jourContent = new JourContent();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        jourContent.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        jourContent.setCoverUrl(jSONObjectOptJSONObject.optString("coverurl"));
                        jourContent.setFrom(jSONObjectOptJSONObject.optString("from"));
                        jourContent.setId(jSONObjectOptJSONObject.optString("id"));
                        jourContent.setPdfUrl(jSONObjectOptJSONObject.optString("pdfurl"));
                        jourContent.setTitle(jSONObjectOptJSONObject.optString("title"));
                        jourContent.setUrl(jSONObjectOptJSONObject.optString("url"));
                        jourContent.setYear(jSONObjectOptJSONObject.optString("year"));
                        searchResultList.add(jourContent);
                    }
                    i11++;
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: k */
    public static int m133811k(String url) {
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            return new JSONObject(strM106675h).optInt("hitcount");
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: l */
    public static String m133812l(String url) {
        return m133813m(url, false);
    }

    /* renamed from: p */
    public static int m133816p(String url, List<Map<String, Object>> jourMagidNumList) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONArray jSONArray = new JSONArray(strM106675h);
            C6335d.m22919d().mo22905d("JSON", "JSON大小为：" + jSONArray.length());
            int length = jSONArray.length();
            while (i11 < jSONArray.length()) {
                try {
                    Map<String, Object> map = new HashMap<>();
                    JourCatalogInfo jourCatalogInfo = new JourCatalogInfo();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        jourCatalogInfo.setName(jSONObjectOptJSONObject.optString("name"));
                        jourCatalogInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        map.put("jourCatalogInfo", jourCatalogInfo);
                        jourMagidNumList.add(map);
                    }
                    i11++;
                } catch (JSONException e11) {
                    e = e11;
                    i11 = length;
                    e.printStackTrace();
                    return i11;
                }
            }
            return length;
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: q */
    public static int m133817q(String url, List<Map<String, Object>> jourMagidYearList) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONArray jSONArray = new JSONArray(strM106675h);
            C6335d.m22919d().mo22905d("JSON", "JSON大小为：" + jSONArray.length());
            int length = jSONArray.length();
            while (i11 < jSONArray.length()) {
                try {
                    Map<String, Object> map = new HashMap<>();
                    JourCatalogInfo jourCatalogInfo = new JourCatalogInfo();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        jourCatalogInfo.setName(jSONObjectOptJSONObject.optString("name") + "年");
                        jourCatalogInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        map.put("jourCatalogInfo", jourCatalogInfo);
                        jourMagidYearList.add(map);
                    }
                    i11++;
                } catch (JSONException e11) {
                    e = e11;
                    i11 = length;
                    e.printStackTrace();
                    return i11;
                }
            }
            return length;
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: t */
    public static int m133820t(String url, List<Map<String, Object>> categoryList) {
        int i11 = 0;
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("results");
                while (i11 < jSONArray.length()) {
                    Map<String, Object> map = new HashMap<>();
                    JourCategoryInfo jourCategoryInfo = new JourCategoryInfo();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        jourCategoryInfo.setMagid(jSONObjectOptJSONObject.optString("magid"));
                        jourCategoryInfo.setMagname(jSONObjectOptJSONObject.optString("kname"));
                        jourCategoryInfo.setKunit(jSONObjectOptJSONObject.optString("kunit"));
                        jourCategoryInfo.setLanguage(jSONObjectOptJSONObject.optString("language"));
                        jourCategoryInfo.setIssn(jSONObjectOptJSONObject.optString("issn"));
                        jourCategoryInfo.setPeriod(jSONObjectOptJSONObject.optString("period"));
                        jourCategoryInfo.setImgLink(jSONObjectOptJSONObject.optString("imgLink"));
                        map.put("categoryInfo", jourCategoryInfo);
                        categoryList.add(map);
                    }
                    i11++;
                }
                C6335d.m22919d().mo22909i("wsg", "期刊解析size():" + categoryList.size());
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: A */
    public static List<Map<String, Object>> m133784A(String urlPath) throws Exception {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        try {
            String strM106675h = C26107m.m106675h(urlPath);
            if (strM106675h == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result") == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("msg")) != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        BookInfo bookInfo = new BookInfo();
                        HashMap map = new HashMap();
                        bookInfo.setHref(jSONObjectOptJSONObject.optString("channelLink"));
                        bookInfo.setImgLink(jSONObjectOptJSONObject.optString("upImgLink"));
                        bookInfo.setTitle(jSONObjectOptJSONObject.optString("title"));
                        bookInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        bookInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        bookInfo.setIsbn(jSONObjectOptJSONObject.optString("uuid"));
                        map.put("hotBook", bookInfo);
                        arrayList.add(map);
                    }
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: K */
    public static SearchResultInfo m133794K(String jsonString) {
        if (jsonString == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            SearchResultInfo searchResultInfo = new SearchResultInfo();
            searchResultInfo.setAuthor(jSONObject.optString("author"));
            searchResultInfo.setTitle(jSONObject.optString("title"));
            searchResultInfo.setUrl(jSONObject.optString("url"));
            searchResultInfo.setReadUrl(jSONObject.optString("readurl"));
            searchResultInfo.setContent(jSONObject.optString("content"));
            searchResultInfo.setFirsturl(jSONObject.optString("firsturl"));
            searchResultInfo.setReaderUrl(jSONObject.optString("readerurl"));
            searchResultInfo.setYear(jSONObject.optString("date"));
            searchResultInfo.setKeyword(jSONObject.optString("keyword"));
            searchResultInfo.setDetailUrl(jSONObject.optString("interfdetailurl"));
            return searchResultInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: M */
    public static int m133796M(String url, List<Map<String, Object>> searchResultList) {
        int i11 = 0;
        try {
            C6335d.m22919d().mo22909i("wsg", "开始时间 ： " + new Date().getTime());
            String strM106675h = C26107m.m106675h(url);
            C6335d.m22919d().mo22909i("wsg", "结束时间 ： " + new Date().getTime());
            C6335d.m22919d().mo22909i("JsonParser", "url = " + url + "; jsonstr = " + strM106675h);
            if (strM106675h == null) {
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strM106675h.trim());
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("results");
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    Map<String, Object> map = new HashMap<>();
                    SearchResultInfo searchResultInfo = new SearchResultInfo();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
                    if (jSONObjectOptJSONObject != null) {
                        searchResultInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        searchResultInfo.setCoverUrl(jSONObjectOptJSONObject.optString("coverurl"));
                        searchResultInfo.setPdfUrl(jSONObjectOptJSONObject.optString("pdfurl"));
                        searchResultInfo.setTitle(jSONObjectOptJSONObject.optString("title"));
                        searchResultInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        searchResultInfo.setYear(jSONObjectOptJSONObject.optString("year"));
                        searchResultInfo.setReadUrl(jSONObjectOptJSONObject.optString("readurl"));
                        searchResultInfo.setContent(jSONObjectOptJSONObject.optString("content"));
                        searchResultInfo.setPagenum(jSONObjectOptJSONObject.optString("pageNum"));
                        searchResultInfo.setKname(jSONObjectOptJSONObject.optString("knam"));
                        searchResultInfo.setQiHao(jSONObjectOptJSONObject.optString("qihao"));
                        searchResultInfo.setIsbn(jSONObjectOptJSONObject.optString("isbn"));
                        searchResultInfo.setIntroduce(jSONObjectOptJSONObject.optString("introduce"));
                        searchResultInfo.setFirsturl(jSONObjectOptJSONObject.optString("firsturl"));
                        searchResultInfo.setReaderUrl(jSONObjectOptJSONObject.optString("readerurl"));
                        searchResultInfo.setPages(jSONObjectOptJSONObject.optString(C30836f.f118393t));
                        searchResultInfo.setKeyword(jSONObjectOptJSONObject.optString("keyword"));
                        searchResultInfo.setSsnum(jSONObjectOptJSONObject.optString(C41948a.c.f152351e));
                        searchResultInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        searchResultInfo.setDetailUrl(jSONObjectOptJSONObject.optString("interfdetailurl"));
                        searchResultInfo.setFrom(jSONObjectOptJSONObject.optString("from"));
                        searchResultInfo.setHasFirst(jSONObjectOptJSONObject.optBoolean("hasfirst"));
                        try {
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                StringBuffer stringBuffer = new StringBuffer();
                                for (int i13 = 0; i13 < jSONArrayOptJSONArray.length(); i13++) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i13);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        stringBuffer.append(jSONObjectOptJSONObject2.optString("name"));
                                        if (i13 < jSONArrayOptJSONArray.length() - 1) {
                                            stringBuffer.append("，");
                                        }
                                    }
                                }
                                searchResultInfo.setFrom(stringBuffer.toString());
                            }
                        } catch (Exception unused) {
                        }
                        map.put("resultInfo", searchResultInfo);
                        searchResultList.add(map);
                    }
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: P */
    public static SearchResultInfo m133799P(String url) {
        SearchResultInfo searchResultInfo = new SearchResultInfo();
        try {
            JSONObject jSONObject = new JSONObject(C26107m.m106675h(url));
            try {
                searchResultInfo.setContent(jSONObject.get("content").toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            try {
                searchResultInfo.setUrl(jSONObject.get("pageurl").toString());
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            return searchResultInfo;
        } catch (Exception e13) {
            e13.printStackTrace();
            return searchResultInfo;
        }
    }

    /* renamed from: c */
    public static void m133803c(String bookInfo, SearchResultInfo searchResultInfo) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONArray(bookInfo).optJSONObject(0);
            if (jSONObjectOptJSONObject != null) {
                searchResultInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                searchResultInfo.setCoverUrl(jSONObjectOptJSONObject.optString("coverurl"));
                searchResultInfo.setIntroduce(jSONObjectOptJSONObject.optString("introduce"));
                searchResultInfo.setPdfUrl(jSONObjectOptJSONObject.optString("pdfurl"));
                searchResultInfo.setReadUrl(jSONObjectOptJSONObject.optString("readurl"));
                searchResultInfo.setTitle(jSONObjectOptJSONObject.optString("title"));
                searchResultInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                searchResultInfo.setYear(jSONObjectOptJSONObject.optString("year"));
                searchResultInfo.setPublisher(jSONObjectOptJSONObject.optString("publisher"));
                searchResultInfo.setIsbn(jSONObjectOptJSONObject.optString("isbn"));
                searchResultInfo.setSsnum(jSONObjectOptJSONObject.optString(C41948a.c.f152351e));
                searchResultInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                searchResultInfo.setPages(jSONObjectOptJSONObject.optString(C30836f.f118393t));
                searchResultInfo.setHasFirst(jSONObjectOptJSONObject.optBoolean("hasfirst"));
                if (C6782k.m24737l(searchResultInfo.getYear())) {
                    searchResultInfo.setYear(jSONObjectOptJSONObject.optString("publishdate"));
                }
                searchResultInfo.setDetailUrl(jSONObjectOptJSONObject.optString("interfdetailurl"));
                searchResultInfo.setD(C26117w.m106865q(searchResultInfo.getDetailUrl()) ? "" : C41488a.m167905e(searchResultInfo.getDetailUrl(), "d", ""));
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: d */
    public static void m133804d(String url, List<BookDetailUrlInfo> list) {
        BookDetailUrlInfo bookDetailUrlInfo = new BookDetailUrlInfo();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return;
        }
        try {
            JSONObject jSONObject = strM106675h.contains("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->") ? new JSONObject(strM106675h.replace("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->", "")) : new JSONObject(strM106675h);
            bookDetailUrlInfo.setGcurl(jSONObject.optString("gcurl"));
            bookDetailUrlInfo.setReadurl(jSONObject.optString("readurl"));
            bookDetailUrlInfo.setDownurl(jSONObject.optString("downurl"));
            bookDetailUrlInfo.setEpuburl(jSONObject.optString("epuburl"));
            bookDetailUrlInfo.setFirsturl(jSONObject.optString("firsturl"));
            bookDetailUrlInfo.setOthergcurl(jSONObject.optString("othergcurl"));
            bookDetailUrlInfo.setWenzhaiurl(jSONObject.optString("wenzhaiurl"));
            bookDetailUrlInfo.setCommenturl(jSONObject.optString(Cookie2.COMMENTURL));
            bookDetailUrlInfo.setRecommendBuyUrl(jSONObject.optString("recommendbuy"));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        list.add(bookDetailUrlInfo);
    }

    /* renamed from: f */
    public static List<CateInfo> m133806f(String url) {
        ArrayList arrayList = new ArrayList();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONObject(strM106675h).getJSONArray("cate");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        CateInfo cateInfo = new CateInfo();
                        cateInfo.setcId(jSONObjectOptJSONObject.optString("cid"));
                        cateInfo.setName(jSONObjectOptJSONObject.optString("name"));
                        arrayList.add(cateInfo);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: h */
    public static List<Map<String, Object>> m133808h(String url) {
        String strM106675h;
        ArrayList arrayList = new ArrayList();
        try {
            strM106675h = C26107m.m106675h(url);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (strM106675h == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(strM106675h.trim());
        if (jSONObject.optInt("result") == 1) {
            JSONArray jSONArray = jSONObject.getJSONArray("msg");
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                HashMap map = new HashMap();
                SearchResultInfo searchResultInfo = new SearchResultInfo();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    searchResultInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                    searchResultInfo.setCoverUrl(jSONObjectOptJSONObject.optString("coverurl"));
                    searchResultInfo.setPdfUrl(jSONObjectOptJSONObject.optString("pdfurl"));
                    searchResultInfo.setTitle(jSONObjectOptJSONObject.optString("title"));
                    searchResultInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                    searchResultInfo.setYear(jSONObjectOptJSONObject.optString("year"));
                    searchResultInfo.setReadUrl(jSONObjectOptJSONObject.optString("readurl"));
                    searchResultInfo.setContent(jSONObjectOptJSONObject.optString("content"));
                    searchResultInfo.setPagenum(jSONObjectOptJSONObject.optString("pageNum"));
                    searchResultInfo.setKname(jSONObjectOptJSONObject.optString("knam"));
                    searchResultInfo.setQiHao(jSONObjectOptJSONObject.optString("qihao"));
                    searchResultInfo.setIsbn(jSONObjectOptJSONObject.optString("isbn"));
                    searchResultInfo.setIntroduce(jSONObjectOptJSONObject.optString("introduce"));
                    searchResultInfo.setFirsturl(jSONObjectOptJSONObject.optString("firsturl"));
                    searchResultInfo.setReaderUrl(jSONObjectOptJSONObject.optString("readerurl"));
                    searchResultInfo.setPages(jSONObjectOptJSONObject.optString(C30836f.f118393t));
                    searchResultInfo.setKeyword(jSONObjectOptJSONObject.optString("keyword"));
                    searchResultInfo.setSsnum(jSONObjectOptJSONObject.optString(C41948a.c.f152351e));
                    searchResultInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                    searchResultInfo.setDetailUrl(jSONObjectOptJSONObject.optString("interfdetailurl"));
                    searchResultInfo.setFrom(jSONObjectOptJSONObject.optString("from"));
                    searchResultInfo.setHasFirst(jSONObjectOptJSONObject.optBoolean("hasfirst"));
                    try {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            StringBuffer stringBuffer = new StringBuffer();
                            for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i12);
                                if (jSONObjectOptJSONObject2 != null) {
                                    stringBuffer.append(jSONObjectOptJSONObject2.optString("name"));
                                    if (i12 < jSONArrayOptJSONArray.length() - 1) {
                                        stringBuffer.append("，");
                                    }
                                }
                            }
                            searchResultInfo.setFrom(stringBuffer.toString());
                        }
                    } catch (Exception unused) {
                    }
                    map.put("resultInfo", searchResultInfo);
                    arrayList.add(map);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static ArrayList<Map<String, Object>> m133814n(String urlPath) throws Exception {
        ArrayList<Map<String, Object>> arrayList = null;
        try {
            C6335d.m22919d().mo22909i("wsg", "开始时间 ： " + new Date().getTime());
            String strM106675h = C26107m.m106675h(urlPath);
            C6335d.m22919d().mo22909i("wsg", "结束时间 ： " + new Date().getTime());
            if (strM106675h == null) {
                return null;
            }
            ArrayList<Map<String, Object>> arrayList2 = new ArrayList<>();
            try {
                JSONArray jSONArray = new JSONObject(strM106675h).getJSONArray("items");
                int length = 16;
                if (jSONArray.length() < 16) {
                    length = jSONArray.length();
                }
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i11);
                    BookInfo bookInfo = new BookInfo();
                    HashMap map = new HashMap();
                    bookInfo.setHref(jSONObject.optString("href") + "&type=epubExtension");
                    bookInfo.setImgLink(jSONObject.optString("imgLink"));
                    bookInfo.setTitle(jSONObject.optString("title"));
                    bookInfo.setAuthor(jSONObject.optString("author"));
                    bookInfo.setNpid(jSONObject.optString("npid"));
                    bookInfo.setMagid(jSONObject.optString("magid"));
                    bookInfo.setDxid(jSONObject.optString(C41948a.c.f152355i));
                    bookInfo.setSsnum(jSONObject.optString(C41948a.c.f152351e));
                    bookInfo.setIsbn(jSONObject.optString("isbn"));
                    bookInfo.setIssn(jSONObject.optString("issn"));
                    bookInfo.setPeriod(jSONObject.optString("period"));
                    bookInfo.setSeriesName(jSONObject.optString("seriesName"));
                    map.put("hotBook", bookInfo);
                    arrayList2.add(map);
                }
                return arrayList2;
            } catch (Exception e11) {
                e = e11;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: o */
    public static String m133815o(String url, List<BookDetailUrlInfo> list, SearchResultInfo searchResultInfo) {
        String strM106675h = C26107m.m106675h(url.replace("\\", ""));
        if (C26117w.m106865q(strM106675h)) {
            return "";
        }
        String strTrim = strM106675h.trim();
        BookDetailUrlInfo bookDetailUrlInfo = new BookDetailUrlInfo();
        try {
            JSONObject jSONObject = strTrim.contains("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->") ? new JSONObject(strTrim.replace("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->", "")) : new JSONObject(strTrim);
            bookDetailUrlInfo.setJson(jSONObject.toString());
            bookDetailUrlInfo.setGcurl(jSONObject.optString("gcurl"));
            bookDetailUrlInfo.setReadurl(jSONObject.optString("readurl"));
            bookDetailUrlInfo.setDownurl(jSONObject.optString("downurl"));
            bookDetailUrlInfo.setEpuburl(jSONObject.optString("epuburl"));
            bookDetailUrlInfo.setFirsturl(jSONObject.optString("firsturl"));
            bookDetailUrlInfo.setOthergcurl(jSONObject.optString("othergcurl"));
            bookDetailUrlInfo.setWenzhaiurl(jSONObject.optString("wenzhaiurl"));
            bookDetailUrlInfo.setCommenturl(jSONObject.optString(Cookie2.COMMENTURL));
            bookDetailUrlInfo.setRecommendBuyUrl(jSONObject.optString("recommendbuy"));
            try {
                bookDetailUrlInfo.setErrorurl(jSONObject.optString("errorurl"));
            } catch (Exception unused) {
            }
            m133803c(jSONObject.optString("bookinfo"), searchResultInfo);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        list.add(bookDetailUrlInfo);
        return strTrim;
    }

    /* renamed from: r */
    public static ArrayList<JourCatalogInfo> m133818r(String url) {
        ArrayList<JourCatalogInfo> arrayList = new ArrayList<>();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONArray(strM106675h);
                C6335d.m22919d().mo22905d("JSON", "JSON大小为：" + jSONArray.length());
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JourCatalogInfo jourCatalogInfo = new JourCatalogInfo();
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        jourCatalogInfo.setName(jSONObjectOptJSONObject.optString("name"));
                        jourCatalogInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        arrayList.add(jourCatalogInfo);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: s */
    public static List<CateInfo> m133819s(String url) {
        ArrayList arrayList = new ArrayList();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONArray(strM106675h);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        CateInfo cateInfo = new CateInfo();
                        cateInfo.setcId(jSONObjectOptJSONObject.optString("cid"));
                        cateInfo.setName(jSONObjectOptJSONObject.optString("name"));
                        arrayList.add(cateInfo);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: u */
    public static JournalDetailInfo m133821u(String url) {
        JournalDetailInfo journalDetailInfo = new JournalDetailInfo();
        try {
            JSONObject jSONObject = new JSONObject(C26107m.m106675h(url));
            journalDetailInfo.setKname(jSONObject.optString("kname"));
            journalDetailInfo.setAuthor(jSONObject.optString("author"));
            journalDetailInfo.setPublishDate(jSONObject.optString("publishDate"));
            journalDetailInfo.setQihao(jSONObject.optString("qihao"));
            journalDetailInfo.setAuthorUnit(jSONObject.optString("authorUnit"));
            journalDetailInfo.setFrom(jSONObject.optString("from"));
            journalDetailInfo.setKeyWord(jSONObject.optString("keyWord"));
            journalDetailInfo.setPage(jSONObject.optString("page"));
            journalDetailInfo.setSsnum(jSONObject.optString(C41948a.c.f152351e));
            return journalDetailInfo;
        } catch (Exception e11) {
            e11.printStackTrace();
            return journalDetailInfo;
        }
    }

    /* renamed from: v */
    public static BookDetailUrlInfo m133822v(String url, SearchResultInfo searchResultInfo, boolean isGetInfo, boolean isChinese) {
        BookDetailUrlInfo bookDetailUrlInfo = new BookDetailUrlInfo();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (isChinese) {
                if (!C6782k.m24737l(jSONObject.optString("pictureurl"))) {
                    bookDetailUrlInfo.setReadurl(jSONObject.optString("pictureurl"));
                } else if (C6782k.m24737l(jSONObject.optString("pdfurl"))) {
                    bookDetailUrlInfo.setReadurl(jSONObject.optString("txturl"));
                } else {
                    bookDetailUrlInfo.setReadurl(jSONObject.optString("pdfurl"));
                }
            } else if (!C6782k.m24737l(jSONObject.optString("pdfurl"))) {
                bookDetailUrlInfo.setReadurl(jSONObject.optString("pdfurl"));
            } else if (C6782k.m24737l(jSONObject.optString("pictureurl"))) {
                bookDetailUrlInfo.setReadurl(jSONObject.optString("txturl"));
            } else {
                bookDetailUrlInfo.setReadurl(jSONObject.optString("pictureurl"));
            }
            bookDetailUrlInfo.setFirsturl(jSONObject.optString("firsturl"));
            if (isGetInfo) {
                m133825y(jSONObject.optString("maginfo"), searchResultInfo);
            }
            return bookDetailUrlInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return bookDetailUrlInfo;
        }
    }

    /* renamed from: w */
    public static JourInfo m133823w(String url) {
        JourInfo jourInfo = new JourInfo();
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM106675h);
            jourInfo.setTitle(jSONObject.optString("title"));
            jourInfo.setLanguage(jSONObject.optString("language"));
            jourInfo.setIssn(jSONObject.optString("issn"));
            jourInfo.setClassfiy(jSONObject.optString("classfiy"));
            jourInfo.setImgurl(jSONObject.optString("imgurl"));
            return jourInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jourInfo;
        }
    }

    /* renamed from: y */
    public static void m133825y(String json, SearchResultInfo searchResultInfo) {
        try {
            JSONArray jSONArray = new JSONArray(json);
            if (jSONArray.length() > 0) {
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                searchResultInfo.setAuthor(jSONObject.optString("author"));
                searchResultInfo.setCoverUrl(jSONObject.getString("coverurl"));
                searchResultInfo.setDxid(jSONObject.optString(C41948a.c.f152355i));
                searchResultInfo.setIntroduce(jSONObject.optString("introduce"));
                searchResultInfo.setKeyword(jSONObject.optString("keyword"));
                searchResultInfo.setKname(jSONObject.optString("knam"));
                searchResultInfo.setPages(jSONObject.optString(C30836f.f118393t));
                searchResultInfo.setQiHao(jSONObject.optString("qihao"));
                searchResultInfo.setSsnum(jSONObject.optString(C41948a.c.f152351e));
                searchResultInfo.setTitle(jSONObject.optString("title"));
                searchResultInfo.setUrl(jSONObject.optString("url"));
                searchResultInfo.setYear(jSONObject.optString("year"));
                searchResultInfo.setHasFirst(jSONObject.optBoolean("hasfirst"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        stringBuffer.append(jSONObjectOptJSONObject.optString("name"));
                        if (i11 < jSONArrayOptJSONArray.length() - 1) {
                            stringBuffer.append("，");
                        }
                    }
                }
                if (stringBuffer.length() > 0) {
                    searchResultInfo.setFrom(stringBuffer.toString());
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B */
    public static int m133785B(String url, List<NPAreaInfo> areaList) {
        String strM106675h = C26107m.m106675h(url);
        int i11 = 0;
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM106675h);
            int i12 = 0;
            while (i11 < jSONArray.length()) {
                try {
                    i12++;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        NPAreaInfo nPAreaInfo = new NPAreaInfo();
                        nPAreaInfo.setAreaId(jSONObjectOptJSONObject.optInt("areaid"));
                        nPAreaInfo.setAreaName(jSONObjectOptJSONObject.optString("areaname"));
                        areaList.add(nPAreaInfo);
                    }
                    i11++;
                } catch (JSONException e11) {
                    e = e11;
                    i11 = i12;
                    e.printStackTrace();
                    return i11;
                }
            }
            return i12;
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: E */
    public static int m133788E(String url, List<NPChannelInfo> channelList) {
        String strM106675h = C26107m.m106675h(url);
        int i11 = 0;
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM106675h);
            int i12 = 0;
            while (i11 < jSONArray.length()) {
                try {
                    i12++;
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        NPChannelInfo nPChannelInfo = new NPChannelInfo();
                        nPChannelInfo.setCover(jSONObjectOptJSONObject.optString("cover"));
                        nPChannelInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        nPChannelInfo.setInsertTime(jSONObjectOptJSONObject.optString("inserttime"));
                        nPChannelInfo.setNpName(jSONObjectOptJSONObject.optString("npName"));
                        nPChannelInfo.setPubDate(jSONObjectOptJSONObject.optString("pubDate"));
                        nPChannelInfo.setSorder(jSONObjectOptJSONObject.optInt("sorder"));
                        nPChannelInfo.setUrl(jSONObjectOptJSONObject.optString("url"));
                        channelList.add(nPChannelInfo);
                    }
                    i11++;
                } catch (JSONException e11) {
                    e = e11;
                    i11 = i12;
                    e.printStackTrace();
                    return i11;
                }
            }
            return i12;
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: F */
    public static void m133789F(String url, List<Integer> dayList) {
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONArray(strM106675h);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        dayList.add(Integer.valueOf(jSONObjectOptJSONObject.optInt("day")));
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: G */
    public static void m133790G(String url, List<Integer> monthList) {
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONArray(strM106675h);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    if (jSONArray.optJSONObject(i11) != null) {
                        monthList.add(Integer.valueOf(r1.optInt(TypeAdapters.C2690526.f101421b) - 1));
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public static void m133791H(String url, List<Integer> yearList) {
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONArray(strM106675h);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        yearList.add(Integer.valueOf(jSONObjectOptJSONObject.optInt("year")));
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J */
    public static void m133793J(ArrayList<String> group, ArrayList<List<String>> child, String url) {
        try {
            String strM106675h = C26107m.m106675h(url);
            if (strM106675h != null) {
                JSONArray jSONArray = new JSONArray(strM106675h);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        group.add(jSONObjectOptJSONObject.optString("province"));
                        JSONArray jSONArray2 = new JSONArray(jSONObjectOptJSONObject.optString("include"));
                        ArrayList arrayList = new ArrayList();
                        for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                            arrayList.add(jSONArray2.optString(i12));
                        }
                        child.add(arrayList);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public static String m133797N(String url) {
        int iIndexOf;
        if (!C6782k.m24737l(url) && (iIndexOf = url.indexOf("fbf.bookname=")) > 0) {
            return C32308d.f124824o0 + url.substring(iIndexOf);
        }
        return "";
    }

    /* renamed from: Q */
    public static int m133800Q(String url) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                return new JSONObject(strM106675h).optInt("result");
            } catch (JSONException e11) {
                e11.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m133801a(String url, String msg) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            jSONObject.optString("msg");
            return jSONObject.optInt("result");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: b */
    public static C25893a m133802b(String url) {
        String strM106675h = C26107m.m106675h(url);
        C25893a c25893a = new C25893a();
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                c25893a.m105748c(jSONObject.optInt("state"));
                c25893a.m105749d(jSONObject.optString("msg"));
                return c25893a;
            } catch (JSONException e11) {
                e11.printStackTrace();
                c25893a.m105748c(1);
                c25893a.m105749d("咨询提交失败！");
                return c25893a;
            }
        }
        c25893a.m105748c(1);
        c25893a.m105749d("未知网络异常！");
        return c25893a;
    }

    /* renamed from: e */
    public static int m133805e(String url, List<BookReview> list) {
        String strM106675h = C26107m.m106675h(url);
        int i11 = 0;
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("hitcount");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("result");
                while (i11 < jSONArray.length()) {
                    BookReview bookReview = new BookReview();
                    JSONObject jSONObject2 = (JSONObject) jSONArray.opt(i11);
                    if (jSONObject2 != null) {
                        bookReview.setDetail(jSONObject2.optString("detail"));
                        bookReview.setDxid(jSONObject2.optString(C41948a.c.f152355i));
                        bookReview.setId(jSONObject2.optInt("id"));
                        bookReview.setInserttime(jSONObject2.optString("inserttime"));
                        bookReview.setTitle(jSONObject2.optString("title"));
                        bookReview.setUserId(jSONObject2.optInt("userid"));
                        bookReview.setUsername(jSONObject2.optString("username"));
                        list.add(bookReview);
                    }
                    i11++;
                }
                return iOptInt;
            } catch (JSONException e11) {
                e = e11;
                i11 = iOptInt;
                e.printStackTrace();
                return i11;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: m */
    public static String m133813m(String url, boolean isThesis) {
        JSONArray jSONArray;
        if (C6782k.m24737l(url)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(C26107m.m106675h(url));
            if (isThesis && (jSONArray = jSONObject.getJSONArray("results")) != null && jSONArray.length() > 0) {
                jSONObject = (JSONObject) jSONArray.opt(0);
            }
            return jSONObject.optString("firsturl");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: x */
    public static void m133824x(String jsonString, SearchResultInfo searchResultInfo) {
        if (C6782k.m24737l(jsonString)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            searchResultInfo.setAuthor(jSONObject.optString("author"));
            searchResultInfo.setCoverUrl(jSONObject.optString("coverurl"));
            searchResultInfo.setPdfUrl(jSONObject.optString("pdfurl"));
            searchResultInfo.setTitle(jSONObject.optString("title"));
            searchResultInfo.setUrl(jSONObject.optString("url"));
            searchResultInfo.setYear(jSONObject.optString("year"));
            searchResultInfo.setReadUrl(jSONObject.optString("readurl"));
            searchResultInfo.setContent(jSONObject.optString("content"));
            searchResultInfo.setPagenum(jSONObject.optString("pageNum"));
            searchResultInfo.setFrom(jSONObject.optString("from"));
            searchResultInfo.setKname(jSONObject.optString("knam"));
            searchResultInfo.setQiHao(jSONObject.optString("qihao"));
            searchResultInfo.setIsbn(jSONObject.optString("isbn"));
            searchResultInfo.setIntroduce(jSONObject.optString("introduce"));
            searchResultInfo.setFirsturl(jSONObject.optString("firsturl"));
            searchResultInfo.setReaderUrl(jSONObject.optString("readerurl"));
            searchResultInfo.setPages(jSONObject.optString(C30836f.f118393t));
            searchResultInfo.setKeyword(jSONObject.optString("keyword"));
            searchResultInfo.setSsnum(jSONObject.optString(C41948a.c.f152351e));
            searchResultInfo.setDxid(jSONObject.optString(C41948a.c.f152355i));
            searchResultInfo.setDetailUrl(jSONObject.optString(C41948a.a.f152335q));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z */
    public static BookDetailUrlInfo m133826z(String jsonString, SearchResultInfo searchResultInfo, boolean isGetUrl) {
        BookDetailUrlInfo bookDetailUrlInfo = null;
        if (C6782k.m24737l(jsonString)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            if (isGetUrl) {
                BookDetailUrlInfo bookDetailUrlInfo2 = new BookDetailUrlInfo();
                try {
                    bookDetailUrlInfo2.setGcurl(jSONObject.optString("gcurl"));
                    bookDetailUrlInfo2.setReadurl(jSONObject.optString("readurl"));
                    bookDetailUrlInfo2.setDownurl(jSONObject.optString("downurl"));
                    bookDetailUrlInfo2.setEpuburl(jSONObject.optString("epuburl"));
                    bookDetailUrlInfo2.setFirsturl(jSONObject.optString("firsturl"));
                    bookDetailUrlInfo2.setOthergcurl(jSONObject.optString("othergcurl"));
                    bookDetailUrlInfo2.setWenzhaiurl(jSONObject.optString("wenzhaiurl"));
                    bookDetailUrlInfo2.setCommenturl(jSONObject.optString(Cookie2.COMMENTURL));
                    bookDetailUrlInfo2.setRecommendBuyUrl(jSONObject.optString("recommendbuy"));
                    bookDetailUrlInfo2.setErrorurl(jSONObject.optString("errorurl"));
                    bookDetailUrlInfo = bookDetailUrlInfo2;
                } catch (JSONException e11) {
                    e = e11;
                    bookDetailUrlInfo = bookDetailUrlInfo2;
                    e.printStackTrace();
                    return bookDetailUrlInfo;
                }
            }
            m133803c(jSONObject.optString("bookinfo"), searchResultInfo);
            return bookDetailUrlInfo;
        } catch (JSONException e12) {
            e = e12;
        }
    }
}
