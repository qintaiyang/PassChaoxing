package com.chaoxing.bookshelf;

import ae.C0133a;
import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.bookshelf.dao.BookSync;
import com.chaoxing.bookshelf.dao.C6612b;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p1000uv.C40581i;
import p1100xv.C41488a;
import p1161zl.C41948a;
import p899qv.C39328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6661n {

    /* renamed from: d */
    public static C6661n f20702d;

    /* renamed from: a */
    public InterfaceC6834g f20703a;

    /* renamed from: b */
    public boolean f20704b;

    /* renamed from: c */
    public boolean f20705c;

    /* renamed from: d */
    public static int m24290d(String md5) {
        if (md5 == null) {
            return 0;
        }
        String strReplaceAll = md5.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        if (strReplaceAll.length() == 0) {
            return 0;
        }
        if (strReplaceAll.length() >= 8) {
            strReplaceAll = strReplaceAll.substring(strReplaceAll.length() - 7);
        }
        return (int) Long.parseLong(strReplaceAll, 16);
    }

    /* renamed from: c */
    public static final C6661n m24289c() {
        if (f20702d == null) {
            synchronized (C6661n.class) {
                try {
                    if (f20702d == null) {
                        f20702d = new C6661n();
                    }
                } finally {
                }
            }
        }
        return f20702d;
    }

    /* renamed from: b */
    public String m24291b(String downUrl) throws UnsupportedEncodingException {
        String strEncode;
        int iLastIndexOf = downUrl.lastIndexOf("coverurl=");
        if (iLastIndexOf == -1) {
            return downUrl;
        }
        int length = downUrl.length();
        int i11 = iLastIndexOf + 9;
        String strSubstring = downUrl.substring(0, i11);
        String strSubstring2 = downUrl.substring(i11, length);
        StringBuffer stringBuffer = new StringBuffer(strSubstring);
        try {
            strEncode = URLEncoder.encode(strSubstring2, "gb2312");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        stringBuffer.append(strEncode);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00fc  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Book m24293f(Context context, int src, String ssid, String json) {
        Book book;
        String strM24291b;
        String str;
        if (context == null || C26117w.m106865q(json)) {
            return null;
        }
        Book book2 = new Book();
        try {
            JSONObject jSONObject = new JSONObject(json.replace("<!-- 为IPhone提供的辨别图书详细信息页的一些功能，存在则显示相应的链接 -->", ""));
            String strOptString = jSONObject.optString("downurl");
            String strOptString2 = jSONObject.optString("epuburl");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONArray("bookinfo").optJSONObject(0);
            String strOptString3 = jSONObjectOptJSONObject.optString("title");
            String strOptString4 = jSONObjectOptJSONObject.optString("author");
            String strOptString5 = jSONObjectOptJSONObject.optString(C41948a.c.f152355i);
            String strOptString6 = jSONObjectOptJSONObject.optString(C41948a.c.f152351e);
            String strOptString7 = jSONObjectOptJSONObject.optString("publisher");
            String strOptString8 = jSONObjectOptJSONObject.optString("year");
            if (C26117w.m106865q(strOptString8)) {
                strOptString8 = jSONObjectOptJSONObject.optString("publishdate");
            }
            book = null;
            try {
                int iOptInt = jSONObjectOptJSONObject.optInt(C30836f.f118393t);
                String strOptString9 = jSONObjectOptJSONObject.optString("coverurl");
                String strOptString10 = jSONObjectOptJSONObject.optString("introduce");
                String strOptString11 = jSONObjectOptJSONObject.optString("interfdetailurl");
                if (C26117w.m106865q(strOptString2)) {
                    if (!C26117w.m106865q(strOptString) && strOptString.startsWith(C39328b.f143049a)) {
                        strM24291b = m24291b(new String(strOptString.replace(C39328b.f143049a, "")));
                    }
                } else if (strOptString2.startsWith(C39328b.f143050b)) {
                    if (!strOptString2.contains("&coverurl=") && !C26117w.m106865q(strOptString9)) {
                        strOptString2 = strOptString2 + "&coverurl=" + strOptString9;
                    }
                    strM24291b = m24291b(new String(strOptString2.replace(C39328b.f143050b, "")));
                } else {
                    strM24291b = null;
                }
                book2.setTitle(strOptString3);
                book2.setAuthor(strOptString4);
                book2.setSsid(strOptString6);
                book2.setPublisher(strOptString7);
                book2.setPublishdate(strOptString8);
                book2.setPageNum(iOptInt);
                book2.setSubject(strOptString10);
                book2.setBookType(0);
                book2.setBookProtocol(strM24291b);
                book2.setBook_source(src);
                book2.setCover(strOptString9);
                if (C26117w.m106865q(strOptString11)) {
                    str = "d";
                } else {
                    Map<String, String> mapM167906f = C41488a.m167906f(strOptString11);
                    str = mapM167906f.containsKey("d") ? mapM167906f.get("d") : "";
                }
                if (C26117w.m106865q(ssid)) {
                    C6660m.m24253m().m24281t(context, C6660m.m24253m().m24276o(context), strOptString5, strOptString6, str);
                    return book2;
                }
                C6660m.m24253m().m24281t(context, C6660m.m24253m().m24276o(context), strOptString5, ssid, str);
                return book2;
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                return book;
            }
        } catch (Exception e12) {
            e = e12;
            book = null;
        }
    }

    /* renamed from: g */
    public final Book m24294g(int src, String dxid, String json) {
        if (C26117w.m106865q(json)) {
            return null;
        }
        Book book = new Book();
        book.setBook_source(src);
        try {
            JSONObject jSONObject = new JSONObject(json);
            book.setBookProtocol(jSONObject.optString("downloadUrl"));
            book.setSsid(dxid);
            book.setAuthor(jSONObject.optString("author"));
            book.setCover(jSONObject.optString("bookCover"));
            book.setBookType(jSONObject.optInt("bookType"));
            book.setPublishdate(jSONObject.optString(C40581i.f148042z));
            if (jSONObject.optInt("source") == 1 && !C26117w.m106865q(jSONObject.optString("owner"))) {
                book.setPublisher(jSONObject.optString("owner"));
            }
            book.setDescription(jSONObject.optString("summary"));
            book.setTitle(jSONObject.optString("title"));
            book.setBookType(Book.getBookType(jSONObject.optString("fileType")));
            if (book.getBookType() == -1) {
                book.setBookType(5);
            }
            book.setShuchengId(C26104j.m106658d(book.getBookProtocol()));
            return book;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public void m24296i(Context context) throws Throwable {
        if (context == null) {
            return;
        }
        if (this.f20703a == null) {
            this.f20703a = new C6619i(context);
        }
        if (this.f20705c) {
            return;
        }
        this.f20705c = true;
        this.f20704b = false;
        m24298k(context);
        m24299l(context, this.f20703a);
        this.f20705c = false;
        if (this.f20704b) {
            m24296i(context);
        }
    }

    /* renamed from: j */
    public void m24297j(Context context, List<BookSync> bookList) throws Throwable {
        if (context == null || bookList == null || bookList.isEmpty()) {
            return;
        }
        if (this.f20703a == null) {
            this.f20703a = new C6619i(context);
        }
        C6612b c6612b = new C6612b(context);
        for (int i11 = 0; i11 < bookList.size(); i11++) {
            BookSync bookSync = bookList.get(i11);
            if (bookSync != null) {
                BookSync bookSyncM24024e = c6612b.m24024e(bookSync.getUid(), bookSync.getSource(), bookSync.getKey());
                if (bookSyncM24024e == null) {
                    c6612b.m24025f(bookSync);
                } else if (bookSyncM24024e.getOperate() != bookSync.getOperate()) {
                    c6612b.m24026g(bookSync);
                }
            }
        }
        this.f20704b = true;
    }

    /* renamed from: k */
    public final void m24298k(Context context) throws Throwable {
        if (context == null) {
            return;
        }
        try {
            C6612b c6612b = new C6612b(context);
            List<BookSync> listM24022c = c6612b.m24022c();
            if (listM24022c != null && !listM24022c.isEmpty()) {
                for (int i11 = 0; i11 < (listM24022c.size() + 9) / 10; i11++) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    for (int i12 = 0; i12 < 10; i12++) {
                        int i13 = (i11 * 10) + i12;
                        if (i13 >= listM24022c.size()) {
                            break;
                        }
                        BookSync bookSync = listM24022c.get(i13);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("uid", bookSync.getUid());
                        jSONObject.put(MapBundleKey.MapObjKey.OBJ_SRC, bookSync.getSource());
                        jSONObject.put("op", bookSync.getOperate());
                        jSONObject.put("key", bookSync.getKey());
                        jSONObject.put("content", bookSync.getContent());
                        jSONArray.put(jSONObject);
                        arrayList.add(bookSync);
                    }
                    String str = "https://apps.chaoxing.com/apis/app/recordUserBooks.jspx?" + C26119y.m106907X();
                    HashMap map = new HashMap();
                    map.put("data", jSONArray.toString());
                    String strM106678k = C26107m.m106678k(str, map);
                    if (!C26117w.m106865q(strM106678k)) {
                        JSONObject jSONObject2 = new JSONObject(strM106678k);
                        if (jSONObject2.optInt("result") == 1) {
                            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                                c6612b.m24020a((BookSync) arrayList.get(i14));
                            }
                        } else {
                            jSONObject2.optString("errorMsg");
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("msg");
                            ArrayList arrayList2 = new ArrayList();
                            for (int i15 = 0; jSONArrayOptJSONArray != null && i15 < jSONArrayOptJSONArray.length(); i15++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i15);
                                BookSync bookSync2 = new BookSync();
                                bookSync2.setUid(jSONObjectOptJSONObject.optString("uid"));
                                bookSync2.setOperate(jSONObjectOptJSONObject.optInt("op"));
                                bookSync2.setSource(jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_SRC));
                                bookSync2.setKey(jSONObjectOptJSONObject.optString("key"));
                                bookSync2.setContent(jSONObjectOptJSONObject.optString("content"));
                                arrayList2.add(bookSync2);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                                BookSync bookSync3 = (BookSync) arrayList.get(i16);
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= arrayList2.size()) {
                                        arrayList3.add(bookSync3);
                                        break;
                                    }
                                    BookSync bookSync4 = (BookSync) arrayList2.get(i17);
                                    if (bookSync3.getSource() == bookSync4.getSource()) {
                                        if ((bookSync3.getKey() + "").equals(bookSync4.getKey())) {
                                            break;
                                        }
                                    }
                                    i17++;
                                }
                            }
                            for (int i18 = 0; i18 < arrayList3.size(); i18++) {
                                BookSync bookSync5 = (BookSync) arrayList3.get(i18);
                                BookSync bookSyncM24024e = c6612b.m24024e(bookSync5.getUid(), bookSync5.getSource(), bookSync5.getKey());
                                if (bookSyncM24024e == null || bookSync5.getOperate() == bookSyncM24024e.getOperate()) {
                                    c6612b.m24020a((BookSync) arrayList3.get(i18));
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public final void m24299l(Context context, InterfaceC6834g shelfDao) throws NumberFormatException {
        int i11;
        Book bookM24292e;
        if (context == null || shelfDao == null || !C6660m.m24253m().m24282u(context)) {
            return;
        }
        ArrayList<Book> arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            i13++;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https://apps.chaoxing.com/apis/app/getUserBooks.jspx?");
                sb2.append(C26119y.m106906W(new String[]{"uid", "page", "pageSize"}, new String[]{C6660m.m24253m().m24277p(context), i14 + "", "20"}));
                String strM106677j = C26107m.m106677j(sb2.toString());
                if (C26117w.m106865q(strM106677j)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strM106677j);
                if (jSONObject.optInt("result") != 1) {
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("msg");
                int i15 = 0;
                while (jSONArrayOptJSONArray != null && i15 < jSONArrayOptJSONArray.length()) {
                    i13++;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i15);
                    String strOptString = jSONObjectOptJSONObject.optString("key");
                    int iIndexOf = (strOptString + "").indexOf("_");
                    int i16 = Integer.parseInt(strOptString.substring(i12, iIndexOf));
                    String strSubstring = strOptString.substring(iIndexOf + 1);
                    if (i16 == 2) {
                        Book bookM24293f = m24293f(context, i16, strSubstring, jSONObjectOptJSONObject.optString("content"));
                        if (bookM24293f != null) {
                            arrayList.add(bookM24293f);
                        }
                    } else if (i16 == 14) {
                        Book bookM24295h = m24295h(i16, jSONObjectOptJSONObject.optString("content"));
                        if (bookM24295h != null) {
                            arrayList.add(bookM24295h);
                        }
                    } else if (i16 == 6 || i16 == 7 || i16 == 8 || i16 == 10) {
                        Book bookM24294g = m24294g(i16, strSubstring, jSONObjectOptJSONObject.optString("content"));
                        if (bookM24294g != null) {
                            arrayList.add(bookM24294g);
                        }
                    } else if (i16 == 11 && (bookM24292e = m24292e(i16, strSubstring, jSONObjectOptJSONObject.optString("content"))) != null) {
                        arrayList.add(bookM24292e);
                    }
                    i15++;
                    i12 = 0;
                }
                int iOptInt = jSONObject.optInt("totalCount");
                if (arrayList.size() >= iOptInt || i13 >= iOptInt) {
                    break;
                }
                int i17 = (i13 + 19) / 20;
                i14 = i17 == 0 ? 1 : i17;
                i12 = 0;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        List<Book> allshelfbooks = shelfDao.getAllshelfbooks();
        ArrayList arrayList2 = new ArrayList();
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            Book book = (Book) arrayList.get(i18);
            while (allshelfbooks != null && i11 < allshelfbooks.size()) {
                String str = allshelfbooks.get(i11).getSsid() + "";
                i11 = (str.equals(book.getSsid()) || str.equals(book.getShuchengId())) ? 0 : i11 + 1;
                arrayList2.add(book);
                break;
            }
        }
        for (int i19 = 0; i19 < arrayList2.size(); i19++) {
            Book book2 = (Book) arrayList2.get(i19);
            int i21 = 0;
            while (true) {
                if (i21 < arrayList.size()) {
                    if ((book2.getSsid() + "").equals(((Book) arrayList.get(i21)).getSsid())) {
                        arrayList.remove(i21);
                        break;
                    }
                    i21++;
                }
            }
        }
        if (C6660m.m24253m().m24282u(context)) {
            ArrayList arrayList3 = new ArrayList();
            List<BookSync> listM24023d = new C6612b(context).m24023d(C6660m.m24253m().m24277p(context));
            for (Book book3 : arrayList) {
                Iterator<BookSync> it = listM24023d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        BookSync next = it.next();
                        if ((book3.getSsid() + "").equals(next.getKey()) && next.getOperate() == 0) {
                            arrayList3.add(book3);
                            break;
                        }
                    }
                }
            }
            for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                Book book4 = (Book) arrayList3.get(i22);
                int i23 = 0;
                while (true) {
                    if (i23 < arrayList.size()) {
                        if ((book4.getSsid() + "").equals(((Book) arrayList.get(i23)).getSsid())) {
                            arrayList.remove(i23);
                            break;
                        }
                        i23++;
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                shelfDao.insert((Book) it2.next());
            }
        }
    }

    /* renamed from: a */
    public static int m24288a(String url) {
        return Math.abs(m24290d(C26104j.m106658d(url)));
    }

    /* renamed from: e */
    public final Book m24292e(int source, String dxid, String content) {
        if (C26117w.m106865q(content)) {
            return null;
        }
        Book book = new Book();
        book.setBook_source(source);
        book.setSsid(dxid);
        try {
            JSONObject jSONObject = new JSONObject(content);
            book.setTitle(jSONObject.optString("title"));
            book.setCover(jSONObject.optString("bookCover"));
            book.setBookProtocol(jSONObject.optString("downloadUrl"));
            book.setBookType(jSONObject.optInt("fileType"));
            book.setDescription(jSONObject.optString("summary"));
            return book;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: h */
    public final Book m24295h(int source, String content) {
        String objectId;
        if (C26117w.m106865q(content)) {
            return null;
        }
        Book book = new Book();
        book.setBook_source(source);
        try {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(content, CloudDiskFile1.class);
            book.setTitle(cloudDiskFile1.getName());
            if (C33960f.m137137m(cloudDiskFile1.getResid())) {
                objectId = cloudDiskFile1.getResid();
            } else {
                objectId = cloudDiskFile1.getObjectId();
            }
            book.setSsid(objectId);
            book.setCover("");
            book.setBook_source(14);
            book.setExtras(C0133a.m642g(cloudDiskFile1));
            book.setBookType(1);
            book.setBook_source(14);
            return book;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
