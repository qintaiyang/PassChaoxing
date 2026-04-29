package com.fanzhou.document;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26114t;
import com.fanzhou.util.C26115u;
import java.util.HashMap;
import org.apache.commons.httpclient.cookie.Cookie2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookDetailUrlInfo implements Parcelable {
    public static final Parcelable.Creator<BookDetailUrlInfo> CREATOR = new C25812a();
    private String commenturl;
    private String downurl;
    private String epuburl;
    private String errorurl;
    private String firsturl;
    private String gcurl;
    private String json;
    private String othergcurl;
    private String readurl;
    private String recommendBuyUrl;
    private String wenzhaiurl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.document.BookDetailUrlInfo$a */
    public class C25812a implements Parcelable.Creator<BookDetailUrlInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BookDetailUrlInfo createFromParcel(Parcel source) {
            return new BookDetailUrlInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BookDetailUrlInfo[] newArray(int size) {
            return new BookDetailUrlInfo[size];
        }
    }

    public BookDetailUrlInfo(Parcel source) {
        this.gcurl = source.readString();
        this.readurl = source.readString();
        this.downurl = source.readString();
        this.epuburl = source.readString();
        this.wenzhaiurl = source.readString();
        this.othergcurl = source.readString();
        this.firsturl = source.readString();
        this.errorurl = source.readString();
        this.commenturl = source.readString();
        this.recommendBuyUrl = source.readString();
        this.json = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCommenturl() {
        return this.commenturl;
    }

    public String getDownurl() {
        return this.downurl;
    }

    public String getEpuburl() {
        return this.epuburl;
    }

    public String getErrorurl() {
        return this.errorurl;
    }

    public String getFirsturl() {
        return this.firsturl;
    }

    public String getGcurl() {
        return this.gcurl;
    }

    public String getJson() {
        return this.json;
    }

    public String getOthergcurl() {
        return this.othergcurl;
    }

    public String getReadurl() {
        return this.readurl;
    }

    public String getRecommendBuyUrl() {
        return this.recommendBuyUrl;
    }

    public String getWenzhaiurl() {
        return this.wenzhaiurl;
    }

    public void setCommenturl(String commenturl) {
        this.commenturl = commenturl;
    }

    public void setDownurl(String downurl) {
        this.downurl = downurl;
    }

    public void setEpuburl(String epuburl) {
        this.epuburl = epuburl;
    }

    public void setErrorurl(String errorurl) {
        this.errorurl = errorurl;
    }

    public void setFirsturl(String firsturl) {
        this.firsturl = firsturl;
    }

    public void setGcurl(String gcurl) {
        this.gcurl = gcurl;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public void setOthergcurl(String othergcurl) {
        this.othergcurl = othergcurl;
    }

    public void setReadurl(String readurl) {
        this.readurl = readurl;
    }

    public void setRecommendBuyUrl(String recommendBuyUrl) {
        this.recommendBuyUrl = recommendBuyUrl;
    }

    public void setWenzhaiurl(String wenzhaiurl) {
        this.wenzhaiurl = wenzhaiurl;
    }

    public String toString() {
        return "BookDetailUrlInfo [gcurl__" + this.gcurl + ", readurl__" + this.readurl + ", downurl__" + this.downurl + ", epuburl__" + this.epuburl + ", wenzhaiurl__" + this.wenzhaiurl + ", othergcurl__" + this.othergcurl + ", firsturl__" + this.firsturl + ", errorurl__" + this.errorurl + ", commenturl__" + this.commenturl + ", recommendBuyUrl__" + this.recommendBuyUrl + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.gcurl);
        dest.writeString(this.readurl);
        dest.writeString(this.downurl);
        dest.writeString(this.epuburl);
        dest.writeString(this.wenzhaiurl);
        dest.writeString(this.othergcurl);
        dest.writeString(this.firsturl);
        dest.writeString(this.errorurl);
        dest.writeString(this.commenturl);
        dest.writeString(this.recommendBuyUrl);
        dest.writeString(this.json);
    }

    public static BookDetailUrlInfo getObject(String str) {
        if (!C26115u.m106829l(str)) {
            String strM106800c = C26114t.m106800c(str);
            if (!C26115u.m106829l(strM106800c)) {
                BookDetailUrlInfo bookDetailUrlInfo = new BookDetailUrlInfo();
                bookDetailUrlInfo.setJson(str);
                HashMap mapM106799b = C26114t.m106799b(strM106800c, ", ", "__");
                String str2 = (String) mapM106799b.get("gcurl");
                String str3 = (String) mapM106799b.get("gcurl");
                String str4 = (String) mapM106799b.get("downurl");
                String str5 = (String) mapM106799b.get("epuburl");
                String str6 = (String) mapM106799b.get("wenzhaiurl");
                String str7 = (String) mapM106799b.get("othergcurl");
                String str8 = (String) mapM106799b.get("firsturl");
                String str9 = (String) mapM106799b.get("errorurl");
                String str10 = (String) mapM106799b.get(Cookie2.COMMENTURL);
                String str11 = (String) mapM106799b.get("recommendBuyUrl");
                if (!isEmpty(str2)) {
                    bookDetailUrlInfo.setGcurl(str2);
                }
                if (!isEmpty(str3)) {
                    bookDetailUrlInfo.setReadurl(str3);
                }
                if (!isEmpty(str4)) {
                    bookDetailUrlInfo.setDownurl(str4);
                }
                if (!isEmpty(str5)) {
                    bookDetailUrlInfo.setEpuburl(str5);
                }
                if (!isEmpty(str6)) {
                    bookDetailUrlInfo.setWenzhaiurl(str6);
                }
                if (!isEmpty(str7)) {
                    bookDetailUrlInfo.setOthergcurl(str7);
                }
                if (!isEmpty(str8)) {
                    bookDetailUrlInfo.setFirsturl(str8);
                }
                if (!isEmpty(str9)) {
                    bookDetailUrlInfo.setErrorurl(str9);
                }
                if (!isEmpty(str10)) {
                    bookDetailUrlInfo.setCommenturl(str10);
                }
                if (!isEmpty(str11)) {
                    bookDetailUrlInfo.setRecommendBuyUrl(str11);
                }
                return bookDetailUrlInfo;
            }
            return null;
        }
        return null;
    }

    private static boolean isEmpty(String str) {
        if (!C26115u.m106829l(str) && !"null".equals(str)) {
            return false;
        }
        return true;
    }

    public BookDetailUrlInfo() {
    }
}
