package p1000uv;

import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.document.C25733b;
import com.fanzhou.bookstore.document.RssCataInfo;
import com.fanzhou.bookstore.document.SeriesBookInfo;
import com.fanzhou.document.C25820b;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40576d {
    /* renamed from: a */
    public static List<RssCataInfo> m165102a(String url) {
        ArrayList arrayList = new ArrayList();
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h != null) {
            try {
                JSONObject jSONObject = new JSONObject(strM106675h);
                if (jSONObject.optInt("result") != 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("msg").optJSONArray("list");
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        RssCataInfo rssCataInfo = new RssCataInfo();
                        rssCataInfo.setCataName(jSONArrayOptJSONArray.getString(i11));
                        rssCataInfo.setCataId(jSONArrayOptJSONArray.getString(i11));
                        rssCataInfo.setSorder(i11);
                        arrayList.add(rssCataInfo);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m165103b(String url, List<C25733b> hotBookInfos) {
        JSONObject jSONObjectOptJSONObject;
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result") == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("msg")) != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                    C25733b c25733b = new C25733b();
                    c25733b.f98433a = jSONObjectOptJSONObject2.optString("description");
                    c25733b.f98434b = jSONObjectOptJSONObject2.optString("name");
                    c25733b.f98435c = jSONObjectOptJSONObject2.optInt("cataId");
                    c25733b.f98437e = jSONObjectOptJSONObject2.optString("image");
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("list");
                    ArrayList arrayList = new ArrayList();
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        BookInfo bookInfo = new BookInfo();
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i12);
                        bookInfo.setAuthor(jSONObjectOptJSONObject3.optString("author"));
                        bookInfo.setBookPath(jSONObjectOptJSONObject3.optString("downloadUrl"));
                        bookInfo.setBookCover(jSONObjectOptJSONObject3.optString("bookCover"));
                        bookInfo.setIssued(jSONObjectOptJSONObject3.optString(C40581i.f148042z));
                        bookInfo.setDxid(jSONObjectOptJSONObject3.optString(C41948a.c.f152355i));
                        bookInfo.setSummary(jSONObjectOptJSONObject3.optString("summary"));
                        bookInfo.setTitle(jSONObjectOptJSONObject3.optString("title"));
                        bookInfo.setBookCls(jSONObjectOptJSONObject3.optString("bookType"));
                        bookInfo.setFileType(jSONObjectOptJSONObject3.optString("fileType"));
                        bookInfo.setSsnum(C26104j.m106658d(bookInfo.getBookPath()));
                        bookInfo.setJson(jSONObjectOptJSONObject3.toString());
                        arrayList.add(bookInfo);
                    }
                    c25733b.f98436d = arrayList;
                    hotBookInfos.add(c25733b);
                }
                return true;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m165104c(String url, C25733b hotInfo) {
        String strM106675h = C26107m.m106675h(url);
        if (strM106675h == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if (jSONObject.optInt("result") == 0) {
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
            hotInfo.f98434b = jSONObjectOptJSONObject.optString("name");
            hotInfo.f98437e = jSONObjectOptJSONObject.optString("image");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject2.getInt("type") == 1) {
                    BookInfo bookInfo = new BookInfo();
                    bookInfo.setType(1);
                    bookInfo.setAuthor(jSONObjectOptJSONObject2.optString("author"));
                    bookInfo.setBookPath(jSONObjectOptJSONObject2.optString("downloadUrl"));
                    bookInfo.setBookCover(jSONObjectOptJSONObject2.optString("bookCover"));
                    bookInfo.setIssued(jSONObjectOptJSONObject2.optString(C40581i.f148042z));
                    bookInfo.setDxid(jSONObjectOptJSONObject2.optString(C41948a.c.f152355i));
                    bookInfo.setSsnum(C26104j.m106658d(bookInfo.getBookPath()));
                    bookInfo.setSummary(jSONObjectOptJSONObject2.optString("summary"));
                    bookInfo.setTitle(jSONObjectOptJSONObject2.optString("title"));
                    bookInfo.setBookCls(jSONObjectOptJSONObject2.optString("bookType"));
                    bookInfo.setFileType(jSONObjectOptJSONObject2.optString("fileType"));
                    bookInfo.setJson(jSONObjectOptJSONObject2.toString());
                    arrayList.add(bookInfo);
                } else {
                    SeriesBookInfo seriesBookInfo = new SeriesBookInfo();
                    seriesBookInfo.setType(2);
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("series");
                    seriesBookInfo.setBookCover(jSONObjectOptJSONObject3.optString("image2"));
                    seriesBookInfo.description = jSONObjectOptJSONObject3.optString("description");
                    seriesBookInfo.setTitle(jSONObjectOptJSONObject3.optString("name"));
                    seriesBookInfo.f98432id = jSONObjectOptJSONObject3.optInt("id");
                    arrayList.add(seriesBookInfo);
                }
            }
            hotInfo.f98436d = arrayList;
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    public static C25820b m165105d(String cataUrl, List<BookInfo> bookList) {
        String strM106675h = C26107m.m106675h(cataUrl);
        C25820b c25820b = null;
        if (strM106675h == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            int iOptInt = jSONObject.optInt("result");
            C25820b c25820b2 = new C25820b();
            if (iOptInt == 0) {
                return null;
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    BookInfo bookInfo = new BookInfo();
                    bookInfo.setAuthor(jSONObject2.optString("author"));
                    bookInfo.setBookPath(jSONObject2.optString("downloadUrl"));
                    bookInfo.setBookCover(jSONObject2.optString("bookCover"));
                    bookInfo.setIssued(jSONObject2.optString(C40581i.f148042z));
                    bookInfo.setDxid(jSONObject2.optString(C41948a.c.f152355i));
                    bookInfo.setSsnum(C26104j.m106658d(bookInfo.getBookPath()));
                    bookInfo.setSummary(jSONObject2.optString("summary"));
                    bookInfo.setTitle(jSONObject2.optString("title"));
                    bookInfo.setCategory(jSONObject2.optString("category"));
                    bookInfo.setBookCls(jSONObject2.optString("bookType"));
                    bookInfo.setFileType(jSONObject2.optString("fileType"));
                    bookInfo.setJson(jSONObject2.toString());
                    bookList.add(bookInfo);
                }
                c25820b2.m105402g(jSONObjectOptJSONObject.optInt("allCount"));
                c25820b2.m105403h(jSONObjectOptJSONObject.optInt("pageCount"));
                c25820b2.m105400e(jSONObjectOptJSONObject.optInt("page"));
                c25820b2.m105401f(jSONObjectOptJSONObject.optInt("pageSize"));
                return c25820b2;
            } catch (JSONException e11) {
                e = e11;
                c25820b = c25820b2;
                e.printStackTrace();
                return c25820b;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }
}
