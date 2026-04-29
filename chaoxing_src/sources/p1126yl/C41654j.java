package p1126yl;

import android.text.TextUtils;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.libhtmleditor.dao.C7682d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.messagecenter.C17164c;
import com.chaoxing.mobile.rss.NPAreaInfo;
import com.chaoxing.mobile.rss.NPChannelInfo;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssCloudSubscriptionInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.mobile.rss.RssNewsDetailInfo;
import com.chaoxing.video.document.AudioChannelInfo;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.C25821c;
import com.fanzhou.document.RssFavoriteInfo;
import com.fanzhou.scholarship.document.NPCatalogInfo;
import com.fanzhou.util.C26100f;
import com.fanzhou.util.C26107m;
import com.umeng.analytics.pro.C30836f;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41948a;
import p654ig.C33972c;
import p740le.C37439d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yl.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41654j {
    /* renamed from: B */
    public static void m168695B(List<RssCataInfo> cataList, JSONArray jarray) {
        for (int i11 = 0; i11 < jarray.length(); i11++) {
            try {
                JSONObject jSONObject = jarray.getJSONObject(i11);
                RssCataInfo rssCataInfo = new RssCataInfo();
                rssCataInfo.setCataId(jSONObject.optString("cataid"));
                rssCataInfo.setCataName(jSONObject.optString("cataName"));
                rssCataInfo.setInsertTime(jSONObject.optInt("inserttime"));
                rssCataInfo.setSorder(jSONObject.optInt("sorder"));
                rssCataInfo.setIntro(jSONObject.optString("intro"));
                rssCataInfo.setChildUrl(jSONObject.optString("childUrl"));
                rssCataInfo.setResourceType(C25821c.m105404a(jSONObject.optString("resourceType")));
                rssCataInfo.setCover(jSONObject.optString("cover"));
                cataList.add(rssCataInfo);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: A */
    public static IResourceInfo m168694A(JSONObject jchannel, int typeId) {
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        rssChannelInfo.setResourceType(typeId);
        rssChannelInfo.setCataName(jchannel.optString("cataName"));
        rssChannelInfo.setChannel(jchannel.optString("channel"));
        rssChannelInfo.setLogoUrl(jchannel.optString("imgUrl"));
        rssChannelInfo.setSorder(jchannel.optInt("sorder"));
        rssChannelInfo.setUuid(jchannel.optString("uuid"));
        rssChannelInfo.setImgUrl(jchannel.optString("url"));
        rssChannelInfo.setCataId(jchannel.optString("cataId"));
        rssChannelInfo.setJsonStr(jchannel.toString());
        return rssChannelInfo;
    }

    /* renamed from: a */
    public static int m168697a(NPCatalogInfo info) {
        info.setDate("网络连接失败，请稍后重试");
        String strM106675h = C26107m.m106675h(info.getUrl());
        int iOptInt = -1;
        if (C6782k.m24737l(strM106675h)) {
            return -1;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            iOptInt = jSONObject.optInt("result", -1);
            if (iOptInt >= 1) {
                return iOptInt;
            }
            info.setDate(jSONObject.optString("errorMsg"));
            return iOptInt;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return iOptInt;
        }
    }

    /* renamed from: c */
    public static C41663s m168699c(String url, List<AudioChannelInfo> channelList) {
        C41663s c41663s = new C41663s();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                JSONObject jSONObject2 = jSONObject.getJSONObject("pageInfo");
                c41663s.m168785f(jSONObject2.optInt("count"));
                c41663s.m168786g(jSONObject2.optInt("cpage"));
                c41663s.m168789j(jSONObject2.optInt(C30836f.f118393t));
                JSONArray jSONArray = jSONObject.getJSONArray("audioList");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        AudioChannelInfo audioChannelInfo = new AudioChannelInfo();
                        audioChannelInfo.setAuthor(jSONObjectOptJSONObject.optString("author"));
                        audioChannelInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        audioChannelInfo.setInserttime(jSONObjectOptJSONObject.optString("inserttime"));
                        audioChannelInfo.setName(jSONObjectOptJSONObject.optString("audioName"));
                        audioChannelInfo.setItemCount(jSONObjectOptJSONObject.optInt("itemCount"));
                        audioChannelInfo.setCataid(jSONObjectOptJSONObject.optString("cataid"));
                        audioChannelInfo.setDescribe(jSONObjectOptJSONObject.optString(C7682d.f24890h));
                        audioChannelInfo.setJsonStr(jSONObjectOptJSONObject.toString());
                        channelList.add(audioChannelInfo);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return c41663s;
            }
        }
        return c41663s;
    }

    /* renamed from: d */
    public static String m168700d(String url, List<BookDetailUrlInfo> list) {
        String strM106675h;
        JSONObject jSONObject;
        BookDetailUrlInfo bookDetailUrlInfo = new BookDetailUrlInfo();
        try {
            strM106675h = C26107m.m106675h(url);
        } catch (Exception e11) {
            e11.printStackTrace();
            strM106675h = null;
        }
        if (strM106675h == null) {
            return null;
        }
        try {
            jSONObject = strM106675h.contains("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->") ? new JSONObject(strM106675h.replace("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->", "")) : new JSONObject(strM106675h);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        if (jSONObject.optInt("flag", -1) == 0) {
            return jSONObject.optString("error");
        }
        bookDetailUrlInfo.setGcurl(jSONObject.optString("gcurl"));
        bookDetailUrlInfo.setReadurl(jSONObject.optString("readurl"));
        bookDetailUrlInfo.setDownurl(jSONObject.optString("downurl"));
        bookDetailUrlInfo.setEpuburl(jSONObject.optString("epuburl"));
        bookDetailUrlInfo.setFirsturl(jSONObject.optString("firsturl"));
        bookDetailUrlInfo.setOthergcurl(jSONObject.optString("othergcurl"));
        bookDetailUrlInfo.setWenzhaiurl(jSONObject.optString("wenzhaiurl"));
        bookDetailUrlInfo.setCommenturl(jSONObject.optString(Cookie2.COMMENTURL));
        bookDetailUrlInfo.setRecommendBuyUrl(jSONObject.optString("recommendbuy"));
        if (C33960f.m137127c(bookDetailUrlInfo.getDownurl())) {
            return "该图书已下架，下载失败!";
        }
        list.add(bookDetailUrlInfo);
        return null;
    }

    /* renamed from: h */
    public static C41663s m168704h(String url, List<RssChannelItemInfo> channelItems) {
        C41663s c41663s = new C41663s();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                if (jSONObject.optInt("result") != 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    c41663s.m168785f(jSONObjectOptJSONObject.optInt("allCount"));
                    c41663s.m168786g(jSONObjectOptJSONObject.optInt("page"));
                    c41663s.m168789j(jSONObjectOptJSONObject.optInt("pageCount"));
                    c41663s.m168788i(jSONObjectOptJSONObject.optString("pubDate"));
                    JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("list");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject2 != null) {
                            RssChannelItemInfo rssChannelItemInfo = new RssChannelItemInfo();
                            rssChannelItemInfo.setResourceType(2);
                            rssChannelItemInfo.setAdrCover(jSONObjectOptJSONObject2.optString("adrcover"));
                            rssChannelItemInfo.setAuthor(jSONObjectOptJSONObject2.optString("author"));
                            rssChannelItemInfo.setChnlUuid(jSONObjectOptJSONObject2.optString("newsid"));
                            rssChannelItemInfo.setSource(jSONObjectOptJSONObject2.optString("source"));
                            rssChannelItemInfo.setSourceUrl(jSONObjectOptJSONObject2.optString("sourceUrl"));
                            String strOptString = jSONObjectOptJSONObject2.optString("description");
                            if (strOptString != null) {
                                rssChannelItemInfo.setDescription(C26100f.m106619b(strOptString).replaceFirst("[\\s]*", ""));
                            }
                            rssChannelItemInfo.setId(jSONObjectOptJSONObject2.optString("id"));
                            rssChannelItemInfo.setInsertTime(jSONObjectOptJSONObject2.optInt("inserttime"));
                            rssChannelItemInfo.setIphCover(jSONObjectOptJSONObject2.optString("iphcover"));
                            rssChannelItemInfo.setLink(jSONObjectOptJSONObject2.optString("infoUrl"));
                            rssChannelItemInfo.setPubDate(jSONObjectOptJSONObject2.optString("pubDate"));
                            rssChannelItemInfo.setReVersion(jSONObjectOptJSONObject2.optString("revision"));
                            String strOptString2 = jSONObjectOptJSONObject2.optString("title");
                            if (strOptString2 != null) {
                                rssChannelItemInfo.setTitle(C26100f.m106619b(strOptString2).replaceFirst("[\\s]*", ""));
                            }
                            channelItems.add(rssChannelItemInfo);
                        }
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return c41663s;
            }
        }
        return c41663s;
    }

    /* renamed from: k */
    public static RssNewsDetailInfo m168707k(String url) {
        String strM106675h = C26107m.m106675h(url);
        RssNewsDetailInfo rssNewsDetailInfo = null;
        if (strM106675h == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            RssNewsDetailInfo rssNewsDetailInfo2 = new RssNewsDetailInfo();
            try {
                rssNewsDetailInfo2.setLink(jSONObject.optString("link"));
                rssNewsDetailInfo2.setArticle(jSONObject.optString("article"));
                String strOptString = jSONObject.optString("description");
                if (strOptString != null) {
                    rssNewsDetailInfo2.setDescription(C26100f.m106619b(strOptString).replaceFirst("[\\s]*", ""));
                }
                rssNewsDetailInfo2.setId(jSONObject.optString("id"));
                rssNewsDetailInfo2.setLink(jSONObject.optString("link"));
                rssNewsDetailInfo2.setPubDate(jSONObject.optString("pubDate"));
                rssNewsDetailInfo2.setSource(jSONObject.optString("source"));
                rssNewsDetailInfo2.setSourceUrl(jSONObject.optString("sourceUrl"));
                String strOptString2 = jSONObject.optString("title");
                if (strOptString2 != null) {
                    rssNewsDetailInfo2.setTitle(C26100f.m106619b(strOptString2).replaceFirst("[\\s]*", ""));
                }
                return rssNewsDetailInfo2;
            } catch (JSONException e11) {
                e = e11;
                rssNewsDetailInfo = rssNewsDetailInfo2;
                e.printStackTrace();
                return rssNewsDetailInfo;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: l */
    public static RssNewsDetailInfo m168708l(RssChannelItemInfo itemInfo, String url) {
        RssNewsDetailInfo rssNewsDetailInfo = new RssNewsDetailInfo();
        if (url == null) {
            return null;
        }
        rssNewsDetailInfo.setArticle(C26107m.m106675h(C26107m.m106672e(url)));
        rssNewsDetailInfo.setVersion(1);
        rssNewsDetailInfo.setId(itemInfo.getId());
        rssNewsDetailInfo.setLink(itemInfo.getLink());
        rssNewsDetailInfo.setDescription(itemInfo.getDescription());
        rssNewsDetailInfo.setTitle(itemInfo.getTitle());
        rssNewsDetailInfo.setPubDate(itemInfo.getPubDate());
        rssNewsDetailInfo.setAdrCover(itemInfo.getAdrCover());
        rssNewsDetailInfo.setAuthor(itemInfo.getAuthor());
        rssNewsDetailInfo.setResourceType(itemInfo.getResourceType());
        rssNewsDetailInfo.setIphCover(itemInfo.getIphCover());
        rssNewsDetailInfo.setChnlUuid(itemInfo.getChnlUuid());
        rssNewsDetailInfo.setCataId(itemInfo.getCataId());
        rssNewsDetailInfo.setSource(itemInfo.getSource());
        return rssNewsDetailInfo;
    }

    /* renamed from: m */
    public static List<RssCollectionsInfo> m168709m(String url) {
        ArrayList arrayList = new ArrayList();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                if (jSONObject.optInt("result") != 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("msg");
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                        RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
                        rssCollectionsInfo.setSiteId(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        rssCollectionsInfo.setSiteName(jSONObjectOptJSONObject.optString("audioName"));
                        rssCollectionsInfo.setAudioEpisode(jSONObjectOptJSONObject.optInt("itemCount"));
                        rssCollectionsInfo.setCover(jSONObjectOptJSONObject.optString("cover"));
                        rssCollectionsInfo.setOwner(jSONObjectOptJSONObject.optString("author"));
                        rssCollectionsInfo.setAbstracts(jSONObjectOptJSONObject.optString(C7682d.f24890h));
                        rssCollectionsInfo.setResourceType(4);
                        arrayList.add(rssCollectionsInfo);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static List<RssCollectionsInfo> m168710n(String url) {
        ArrayList arrayList = new ArrayList();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                if (jSONObject.optInt("result") != 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("msg").optJSONArray("list");
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                        RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
                        rssCollectionsInfo.setSiteId(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        rssCollectionsInfo.setSiteName(jSONObjectOptJSONObject.optString("npName"));
                        rssCollectionsInfo.setCover(jSONObjectOptJSONObject.optString("cover"));
                        rssCollectionsInfo.setResourceType(2);
                        arrayList.add(rssCollectionsInfo);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: s */
    public static C41663s m168715s(String url, List<RssChannelItemInfo> channelItems) {
        C41663s c41663s = new C41663s();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                if (jSONObject.optInt("result") != 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    c41663s.m168785f(jSONObjectOptJSONObject.optInt("allCount"));
                    c41663s.m168786g(jSONObjectOptJSONObject.optInt("page"));
                    c41663s.m168789j(jSONObjectOptJSONObject.optInt("pageCount"));
                    JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("list");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject2 != null) {
                            RssChannelItemInfo rssChannelItemInfo = new RssChannelItemInfo();
                            rssChannelItemInfo.setResourceType(5);
                            rssChannelItemInfo.setAdrCover(jSONObjectOptJSONObject2.optString("adrCover"));
                            rssChannelItemInfo.setAuthor(jSONObjectOptJSONObject2.optString("author"));
                            String strOptString = jSONObjectOptJSONObject2.optString("description");
                            if (strOptString != null) {
                                rssChannelItemInfo.setDescription(C26100f.m106619b(strOptString).replaceFirst("[\\s]*", ""));
                            }
                            rssChannelItemInfo.setId(jSONObjectOptJSONObject2.optString("id"));
                            rssChannelItemInfo.setInsertTime(jSONObjectOptJSONObject2.optInt("inserttime"));
                            rssChannelItemInfo.setIphCover(jSONObjectOptJSONObject2.optString("iphcover"));
                            rssChannelItemInfo.setLink(jSONObjectOptJSONObject2.optString("infoUrl"));
                            rssChannelItemInfo.setPubDate(jSONObjectOptJSONObject2.optString("pubDate"));
                            rssChannelItemInfo.setChnlUuid(jSONObjectOptJSONObject2.optString("chnlUuid"));
                            String strOptString2 = jSONObjectOptJSONObject2.optString("title");
                            if (strOptString2 != null) {
                                rssChannelItemInfo.setTitle(C26100f.m106619b(strOptString2).replaceFirst("[\\s]*", ""));
                            }
                            channelItems.add(rssChannelItemInfo);
                        }
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return c41663s;
            }
        }
        return c41663s;
    }

    /* renamed from: w */
    public static C41663s m168719w(String url, List<C33972c> channelList) {
        C41663s c41663s = new C41663s();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                JSONObject jSONObject2 = jSONObject.getJSONObject("pageInfo");
                c41663s.m168785f(jSONObject2.optInt("count"));
                c41663s.m168786g(jSONObject2.optInt("cpage"));
                c41663s.m168789j(jSONObject2.optInt(C30836f.f118393t));
                JSONArray jSONArray = jSONObject.getJSONArray("videoList");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        C33972c c33972c = new C33972c();
                        c33972c.m137239i(jSONObjectOptJSONObject.optString("author"));
                        c33972c.m137240j(jSONObjectOptJSONObject.optString("cover"));
                        c33972c.m137241k(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        c33972c.m137242l(jSONObjectOptJSONObject.optString("inserttime"));
                        c33972c.m137244n(jSONObjectOptJSONObject.optString("keyword"));
                        c33972c.m137245o(jSONObjectOptJSONObject.optString("seriesId"));
                        c33972c.m137246p(jSONObjectOptJSONObject.optString("videoName"));
                        c33972c.m137243m(jSONObjectOptJSONObject.toString());
                        channelList.add(c33972c);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return c41663s;
            }
        }
        return c41663s;
    }

    /* renamed from: x */
    public static boolean m168720x(RssChannelItemInfo itemInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject(C26107m.m106675h(String.format(C8510b0.f27887O0, itemInfo.getChnlUuid(), itemInfo.getId()))).getJSONObject("msg");
        itemInfo.setLink(jSONObject.optString("infoUrl"));
        itemInfo.setIphCover(jSONObject.optString("iphcover"));
        itemInfo.setTitle(jSONObject.optString("title"));
        itemInfo.setDescription(jSONObject.optString("description"));
        itemInfo.setPubDate(jSONObject.optString("pubDate"));
        itemInfo.setSiteName(jSONObject.optString("newsname"));
        itemInfo.setResourceType(itemInfo.getResourceType());
        return true;
    }

    /* renamed from: y */
    public static boolean m168721y(RssChannelItemInfo itemInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject(C26107m.m106675h(String.format(C8510b0.f27885N0, itemInfo.getChnlUuid(), itemInfo.getId()))).getJSONObject("msg");
        itemInfo.setLink(jSONObject.optString("infoUrl"));
        itemInfo.setTitle(jSONObject.optString("title"));
        itemInfo.setDescription(jSONObject.optString("description"));
        itemInfo.setPubDate(jSONObject.optString("pubDate"));
        itemInfo.setSiteName(jSONObject.optString("channel"));
        itemInfo.setResourceType(itemInfo.getResourceType());
        return true;
    }

    /* renamed from: z */
    public static IResourceInfo m168722z(JSONObject jcata, int resType) {
        RssCataInfo rssCataInfo = new RssCataInfo();
        rssCataInfo.setCataId(jcata.optString("cataid"));
        rssCataInfo.setCataName(jcata.optString("cataName"));
        rssCataInfo.setInsertTime(jcata.optInt("inserttime"));
        rssCataInfo.setSorder(jcata.optInt("sorder"));
        rssCataInfo.setIntro(jcata.optString("intro"));
        if (jcata.has("resType")) {
            resType = C25821c.m105404a(jcata.optString("resType"));
        }
        rssCataInfo.setResourceType(resType);
        rssCataInfo.setCover(jcata.optString("cover"));
        rssCataInfo.setChildUrl(jcata.optString("childUrl"));
        if (TextUtils.isEmpty(rssCataInfo.getChildUrl()) && resType == 5) {
            rssCataInfo.setChildUrl(C21883s.m86782M7(rssCataInfo.getCataId(), rssCataInfo.getResourceType()));
        }
        return rssCataInfo;
    }

    /* renamed from: C */
    public static int m168696C(String url) {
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

    /* renamed from: b */
    public static void m168698b(String url, List<RssCataInfo> cataList) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return;
        }
        try {
            m168695B(cataList, new JSONArray(strM106675h));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public static C41659o m168701e(String url) {
        JSONException e11;
        C41659o c41659o;
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            c41659o = new C41659o();
            try {
                c41659o.m168754d(jSONObject.optString("adrcover"));
                c41659o.m168755e(jSONObject.optString("chnlUuid"));
                c41659o.m168756f(jSONObject.optString("iphcover"));
                return c41659o;
            } catch (JSONException e12) {
                e11 = e12;
                e11.printStackTrace();
                return c41659o;
            }
        } catch (JSONException e13) {
            e11 = e13;
            c41659o = null;
        }
    }

    /* renamed from: f */
    public static int m168702f(String url, List<RssFavoriteInfo> rssCloudFavorites) {
        String strM106675h = C26107m.m106675h(url);
        int iOptInt = 2;
        if (strM106675h == null) {
            return 2;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            iOptInt = jSONObject.optInt("result");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scribeList");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    if (jSONArrayOptJSONArray.optJSONObject(i11) != null) {
                        rssCloudFavorites.add(new RssFavoriteInfo());
                    }
                }
            }
            return iOptInt;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return iOptInt;
        }
    }

    /* renamed from: g */
    public static int m168703g(String url, List<NPAreaInfo> areaList) {
        String strM106675h = C26107m.m106675h(url);
        int i11 = 0;
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result") == 0) {
                return 0;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("msg").optJSONArray("list");
            int i12 = 0;
            while (i11 < jSONArrayOptJSONArray.length()) {
                try {
                    i12++;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        NPAreaInfo nPAreaInfo = new NPAreaInfo();
                        nPAreaInfo.setAreaId(jSONObjectOptJSONObject.optInt("areaid"));
                        nPAreaInfo.setAreaName(jSONObjectOptJSONObject.optString("areaname"));
                        nPAreaInfo.setPaperSize(jSONObjectOptJSONObject.optInt("paperSize"));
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

    /* renamed from: i */
    public static int m168705i(String url, List<NPChannelInfo> channelList) {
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
                        nPChannelInfo.setJsonStr(jSONObjectOptJSONObject.toString());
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

    /* renamed from: j */
    public static C41663s m168706j(String url, List<NPChannelInfo> channelList) {
        String strM106675h = C26107m.m106675h(url);
        C41663s c41663s = new C41663s();
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                if (jSONObject.optInt("result") != 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject2 != null) {
                            NPChannelInfo nPChannelInfo = new NPChannelInfo();
                            nPChannelInfo.setCover(jSONObjectOptJSONObject2.optString("cover"));
                            nPChannelInfo.setDxid(jSONObjectOptJSONObject2.optString(C41948a.c.f152355i));
                            nPChannelInfo.setInsertTime(jSONObjectOptJSONObject2.optString("inserttime"));
                            nPChannelInfo.setNpName(jSONObjectOptJSONObject2.optString("npName"));
                            nPChannelInfo.setPubDate(jSONObjectOptJSONObject2.optString("pubDate"));
                            nPChannelInfo.setSorder(jSONObjectOptJSONObject2.optInt("sorder"));
                            nPChannelInfo.setUrl(jSONObjectOptJSONObject2.optString(C41948a.c.f152356j));
                            nPChannelInfo.setJsonStr(jSONObjectOptJSONObject2.toString());
                            channelList.add(nPChannelInfo);
                        }
                    }
                    c41663s.m168785f(jSONObjectOptJSONObject.optInt("allCount"));
                    c41663s.m168786g(jSONObjectOptJSONObject.optInt("page"));
                    c41663s.m168789j(jSONObjectOptJSONObject.optInt("pageCount"));
                    c41663s.m168787h(24);
                    return c41663s;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return c41663s;
            }
        }
        return c41663s;
    }

    /* renamed from: o */
    public static void m168711o(ArrayList<String> group, ArrayList<List<String>> child, String url) {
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

    /* renamed from: p */
    public static boolean m168712p(String url, List<RssChannelInfo> npChannelInfoList) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result") == 0) {
                return false;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("msg").optJSONArray("list");
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                RssChannelInfo rssChannelInfo = new RssChannelInfo();
                rssChannelInfo.setUuid(jSONObject2.optString(C41948a.c.f152355i));
                rssChannelInfo.setImgUrl(jSONObject2.optString(C41948a.c.f152356j));
                rssChannelInfo.setChannel(jSONObject2.optString("npName"));
                rssChannelInfo.setJsonStr(jSONObject2.toString());
                npChannelInfoList.add(rssChannelInfo);
            }
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: q */
    public static int m168713q(String url, List<IResourceInfo> resourceList, int resType, int isCata) {
        JSONArray jSONArrayOptJSONArray;
        int iOptInt;
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return -1;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
            if (jSONObjectOptJSONObject != null) {
                jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("channelList");
                iOptInt = jSONObjectOptJSONObject.optInt("totalPage");
            } else {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("msg");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("channelList");
                }
                iOptInt = jSONObject.optInt("totalPage");
            }
            if (jSONArrayOptJSONArray == null) {
                return 0;
            }
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    IResourceInfo iResourceInfoM168722z = null;
                    if (isCata == 0) {
                        String strOptString = jSONObject2.optString("resType");
                        if (!TextUtils.isEmpty(strOptString)) {
                            resType = C25821c.m105404a(strOptString);
                        }
                        if (resType == 15) {
                            iResourceInfoM168722z = C37439d.m153781b(jSONObject2);
                        } else if (resType == 5 || resType == 17 || resType == 16) {
                            iResourceInfoM168722z = m168694A(jSONObject2, resType);
                        }
                    } else if (isCata == 1) {
                        iResourceInfoM168722z = m168722z(jSONObject2, resType);
                    }
                    if (iResourceInfoM168722z != null) {
                        resourceList.add(iResourceInfoM168722z);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            return iOptInt;
        } catch (JSONException e12) {
            e12.printStackTrace();
            return 0;
        }
    }

    /* renamed from: r */
    public static void m168714r(String url, List<RssCataInfo> cataList) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return;
        }
        try {
            m168695B(cataList, new JSONArray(strM106675h));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    public static int m168716t(String url, List<RssChannelInfo> channelList) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return 0;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("totalPage");
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("channelList");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        RssChannelInfo rssChannelInfo = new RssChannelInfo();
                        rssChannelInfo.setResourceType(5);
                        rssChannelInfo.setCataName(jSONObject2.optString("cataName"));
                        rssChannelInfo.setChannel(jSONObject2.optString("channel"));
                        rssChannelInfo.setLogoUrl(jSONObject2.optString("imgUrl"));
                        rssChannelInfo.setSorder(jSONObject2.optInt("sorder"));
                        rssChannelInfo.setUuid(jSONObject2.optString("uuid"));
                        rssChannelInfo.setJsonStr(jSONObject2.toString());
                        channelList.add(rssChannelInfo);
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

    /* renamed from: u */
    public static int m168717u(String url, List<RssCloudSubscriptionInfo> rssCloudSubscriptions) {
        String strM106675h = C26107m.m106675h(url);
        int iOptInt = 2;
        if (strM106675h == null) {
            return 2;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            iOptInt = jSONObject.optInt("result");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scribeList");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        RssCloudSubscriptionInfo rssCloudSubscriptionInfo = new RssCloudSubscriptionInfo();
                        rssCloudSubscriptionInfo.setCataId(jSONObjectOptJSONObject.optString("cataid"));
                        rssCloudSubscriptionInfo.setCover(jSONObjectOptJSONObject.optString("cover"));
                        rssCloudSubscriptionInfo.setId(jSONObjectOptJSONObject.optString("id"));
                        rssCloudSubscriptionInfo.setInsertTime(jSONObjectOptJSONObject.optLong("inserttime"));
                        rssCloudSubscriptionInfo.setName(jSONObjectOptJSONObject.optString("name"));
                        rssCloudSubscriptionInfo.setPubDate(jSONObjectOptJSONObject.optString("pubdate"));
                        rssCloudSubscriptionInfo.setScribeType(jSONObjectOptJSONObject.optInt("scribeType"));
                        rssCloudSubscriptionInfo.setUnread(jSONObjectOptJSONObject.optInt(C17164c.c.f61356q));
                        rssCloudSubscriptionInfo.setUserId(jSONObjectOptJSONObject.optString("userid"));
                        rssCloudSubscriptionInfo.setUuid(jSONObjectOptJSONObject.optString("uuid"));
                        rssCloudSubscriptionInfo.setDxid(jSONObjectOptJSONObject.optString(C41948a.c.f152355i));
                        rssCloudSubscriptionInfo.setItemCount(jSONObjectOptJSONObject.optInt("itemCount"));
                        rssCloudSubscriptionInfo.setLinkUrl(jSONObjectOptJSONObject.optString("linkurl"));
                        rssCloudSubscriptions.add(rssCloudSubscriptionInfo);
                    }
                }
            }
            return iOptInt;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return iOptInt;
        }
    }

    /* renamed from: v */
    public static RssNewsDetailInfo m168718v(String url) {
        JSONException e11;
        RssNewsDetailInfo rssNewsDetailInfo;
        JSONObject jSONObject;
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return null;
        }
        try {
            jSONObject = new JSONObject(strM106675h);
            rssNewsDetailInfo = new RssNewsDetailInfo();
        } catch (JSONException e12) {
            e11 = e12;
            rssNewsDetailInfo = null;
        }
        try {
            rssNewsDetailInfo.setAdrCover(jSONObject.optString("adrcover"));
            rssNewsDetailInfo.setArticle(jSONObject.optString("article"));
            rssNewsDetailInfo.setChnlUuid(jSONObject.optString("chnlUuid"));
            String strOptString = jSONObject.optString("description");
            if (strOptString != null) {
                rssNewsDetailInfo.setDescription(C26100f.m106619b(strOptString).replaceFirst("[\\s]*", ""));
            }
            rssNewsDetailInfo.setId(jSONObject.optString("id"));
            rssNewsDetailInfo.setInsertTime(jSONObject.optInt("inserttime"));
            rssNewsDetailInfo.setIphCover(jSONObject.optString("iphcover"));
            rssNewsDetailInfo.setLink(jSONObject.optString("link"));
            rssNewsDetailInfo.setPubDate(jSONObject.optString("pubDate"));
            rssNewsDetailInfo.setSource(jSONObject.optString("source"));
            rssNewsDetailInfo.setSourceUrl(jSONObject.optString("sourceUrl"));
            String strOptString2 = jSONObject.optString("title");
            if (strOptString2 != null) {
                rssNewsDetailInfo.setTitle(C26100f.m106619b(strOptString2).replaceFirst("[\\s]*", ""));
            }
            return rssNewsDetailInfo;
        } catch (JSONException e13) {
            e11 = e13;
            e11.printStackTrace();
            return rssNewsDetailInfo;
        }
    }
}
