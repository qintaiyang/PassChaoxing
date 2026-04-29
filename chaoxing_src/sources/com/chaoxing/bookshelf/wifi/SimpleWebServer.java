package com.chaoxing.bookshelf.wifi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.baidu.platform.comapi.UIMsg;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.imports.C6653k;
import com.chaoxing.bookshelf.wifi.NanoHTTPD;
import com.chaoxing.bookshelf.wifi.util.CommonUtil;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.dao.SqliteShelfDao;
import com.chaoxing.document.Book;
import com.chaoxing.reader.epub.C23710x0;
import com.chaoxing.reader.epub.nativeapi.EpubInfo;
import com.chaoxing.util.EpubParser;
import com.chaoxing.util.PdgParserEx;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import org.apache.http.HttpHeaders;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1133ys.C41761b;
import p584ft.C33161u;
import p878q9.C39258a;
import sa.C40036a;
import sa.C40040e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SimpleWebServer extends NanoHTTPD {

    /* renamed from: q */
    public static final String f20817q = "application/octet-stream";

    /* renamed from: r */
    public static String f20818r = "wifiTransfer";

    /* renamed from: s */
    public static final Map<String, String> f20819s = new HashMap<String, String>() { // from class: com.chaoxing.bookshelf.wifi.SimpleWebServer.1
        {
            put("css", "text/css");
            put("htm", "text/html");
            put("html", "text/html");
            put("xml", "text/xml");
            put("java", "text/x-java-source, text/java");
            put("md", "text/plain");
            put("txt", "text/plain");
            put("asc", "text/plain");
            put("gif", "image/gif");
            put("jpg", "image/jpeg");
            put("jpeg", "image/jpeg");
            put("png", "image/png");
            put("mp3", "audio/mpeg");
            put("m3u", "audio/mpeg-url");
            put("mp4", "video/mp4");
            put("ogv", "video/ogg");
            put("flv", "video/x-flv");
            put("mov", "video/quicktime");
            put("swf", "application/x-shockwave-flash");
            put("js", "application/javascript");
            put("pdf", "application/pdf");
            put("doc", "application/msword");
            put("ogg", "application/x-ogg");
            put("zip", "application/octet-stream");
            put("exe", "application/octet-stream");
            put("class", "application/octet-stream");
        }
    };

    /* renamed from: m */
    public InterfaceC6834g f20820m;

    /* renamed from: n */
    public InterfaceC6831d f20821n;

    /* renamed from: o */
    public Context f20822o;

    /* renamed from: p */
    public String f20823p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CanceException extends IOException {
        private static final long serialVersionUID = 1;
        String curFileName;

        public CanceException(String fileName) {
            this.curFileName = fileName;
        }

        public String getCurFileName() {
            return this.curFileName;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.SimpleWebServer$a */
    public class C6681a extends FileInputStream {

        /* renamed from: a */
        public final /* synthetic */ long f20824a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6681a(File file, final long val$dataLen) throws FileNotFoundException {
            super(file);
            this.f20824a = val$dataLen;
        }

        @Override // java.io.FileInputStream, java.io.InputStream
        public int available() throws IOException {
            return (int) this.f20824a;
        }
    }

    /* renamed from: B */
    public final int m24408B(byte[] buffer) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < 4) {
            int i13 = i12 + 1;
            if (buffer[i12] == 10) {
                i11++;
            }
            i12 = i13;
        }
        return i12;
    }

    /* renamed from: G */
    public final void m24413G(byte[] buf, Map<String, String> parms) {
        int i11 = 0;
        while (buf[i11] != 10) {
            i11++;
        }
        int i12 = i11 + 1;
        int i13 = i12;
        while (buf[i13] != 10) {
            i13++;
        }
        int i14 = i13 + 1;
        StringTokenizer stringTokenizer = new StringTokenizer(new String(buf, i12, i14 - i12).trim(), ";");
        while (stringTokenizer.hasMoreTokens()) {
            String strTrim = stringTokenizer.nextToken().trim();
            int iIndexOf = strTrim.indexOf(61);
            if (iIndexOf != -1) {
                parms.put(strTrim.substring(0, iIndexOf).trim().toLowerCase(Locale.US), strTrim.substring(iIndexOf + 1).trim());
            }
        }
        int i15 = i14;
        while (buf[i15] != 10) {
            i15++;
        }
        String[] strArrSplit = new String(buf, i14, (i15 + 1) - i14).trim().split(Constants.COLON_SEPARATOR);
        parms.put(strArrSplit[0].toLowerCase().trim(), strArrSplit[0].toLowerCase().trim());
    }

    /* renamed from: H */
    public void m24414H() {
        this.f20787f = null;
    }

    public SimpleWebServer(String host, InterfaceC6834g bookShlefDao, InterfaceC6831d bookDao, InterfaceC6683a serverListener, String uniqueId, Context context) {
        super(host, UIMsg.MsgDefine.MSG_BASE_VOICESEARCH_STATE, serverListener);
        this.f20787f = serverListener;
        this.f20822o = context;
        this.f20820m = bookShlefDao;
        this.f20821n = bookDao;
        this.f20823p = uniqueId;
    }

    /* renamed from: A */
    public final String m24407A(String content) {
        int iIndexOf = content.indexOf("filename=\"") + 10;
        return content.substring(iIndexOf, content.indexOf(34, iIndexOf));
    }

    /* renamed from: C */
    public final void m24409C(String range, long startFrom, long endAt) throws NumberFormatException {
        String strSubstring;
        int iIndexOf;
        if (range == null || !range.startsWith("bytes=") || (iIndexOf = (strSubstring = range.substring(6)).indexOf(45)) <= 0) {
            return;
        }
        try {
            Long.parseLong(strSubstring.substring(0, iIndexOf));
            Long.parseLong(strSubstring.substring(iIndexOf + 1));
        } catch (NumberFormatException unused) {
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: D */
    public final String m24410D(String uri) {
        int iLastIndexOf = uri.lastIndexOf(46);
        String str = iLastIndexOf >= 0 ? f20819s.get(uri.substring(iLastIndexOf + 1).toLowerCase()) : null;
        return str == null ? "application/octet-stream" : str;
    }

    /* renamed from: E */
    public final NanoHTTPD.Response m24411E(long startFrom, long endAt, String etag, String mime, File file) throws IOException {
        long length = file.length();
        if (startFrom >= length) {
            NanoHTTPD.Response responseM24426w = m24426w(NanoHTTPD.Response.Status.RANGE_NOT_SATISFIABLE, "text/plain", "");
            responseM24426w.m24378b("Content-Range", "bytes 0-0/" + length);
            responseM24426w.m24378b(HttpHeaders.ETAG, etag);
            return responseM24426w;
        }
        long j11 = endAt < 0 ? length - 1 : endAt;
        long j12 = (j11 - startFrom) + 1;
        long j13 = j12 >= 0 ? j12 : 0L;
        C6681a c6681a = new C6681a(file, j13);
        c6681a.skip(startFrom);
        NanoHTTPD.Response responseM24425v = m24425v(NanoHTTPD.Response.Status.PARTIAL_CONTENT, mime, c6681a);
        responseM24425v.m24378b("Content-Length", "" + j13);
        responseM24425v.m24378b("Content-Range", "bytes " + startFrom + Constants.ACCEPT_TIME_SEPARATOR_SERVER + j11 + "/" + length);
        responseM24425v.m24378b(HttpHeaders.ETAG, etag);
        return responseM24425v;
    }

    /* renamed from: F */
    public final InputStream m24412F(String path) throws IOException {
        return this.f20822o.getAssets().open(path);
    }

    /* renamed from: I */
    public final NanoHTTPD.Response m24415I(NanoHTTPD.InterfaceC6679g session, Map<String, String> header, Map<String, String> parms) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        String string = null;
        try {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e11) {
                e = e11;
            }
            try {
                Book bookM24419M = m24419M(session.getInputStream(), header, parms);
                if (bookM24419M != null) {
                    File file = new File(bookM24419M.bookPath);
                    if (file.exists()) {
                        jSONObject.put("fileSize", CommonUtil.m24458a(file.length()));
                    }
                    jSONObject.put("ssid", String.valueOf(bookM24419M.ssid));
                } else {
                    jSONObject.put("ssid", "0");
                }
                jSONObject.put("result", "1");
                jSONObject.put("errorMsg", "");
                string = jSONObject.toString();
            } catch (Exception e12) {
                e = e12;
                jSONObject2 = jSONObject;
                if (e instanceof CanceException) {
                    try {
                        InterfaceC6683a interfaceC6683a = this.f20787f;
                        if (interfaceC6683a != null) {
                            interfaceC6683a.mo24448M4(e, ((CanceException) e).curFileName);
                        }
                        jSONObject2.put("result", "0");
                        jSONObject2.put("ssid", String.valueOf(0));
                        jSONObject2.put("errorMsg", e.getMessage());
                        string = jSONObject2.toString();
                    } catch (JSONException e13) {
                        e13.printStackTrace();
                    }
                    e.printStackTrace();
                }
                e.printStackTrace();
                return m24426w(NanoHTTPD.Response.Status.OK, "text/plain", string);
            }
        } catch (JSONException e14) {
            e14.printStackTrace();
        }
        return m24426w(NanoHTTPD.Response.Status.OK, "text/plain", string);
    }

    /* renamed from: J */
    public NanoHTTPD.Response m24416J(String uri, Map<String, String> header, File file, String mime) throws NumberFormatException {
        try {
            String hexString = Integer.toHexString((file.getAbsolutePath() + file.lastModified() + "" + file.length()).hashCode());
            String str = header.get("range");
            m24409C(str, 0L, -1L);
            long length = file.length();
            if (str != null) {
                return m24411E(0L, -1L, hexString, mime, file);
            }
            if (hexString.equals(header.get("if-none-match"))) {
                return m24426w(NanoHTTPD.Response.Status.NOT_MODIFIED, mime, "");
            }
            NanoHTTPD.Response responseM24425v = m24425v(NanoHTTPD.Response.Status.OK, mime, new FileInputStream(file));
            String str2 = header.get("user-agent");
            responseM24425v.m24378b("Content-Length", "" + length);
            responseM24425v.m24378b(HttpHeaders.ETAG, hexString);
            String name = file.getName();
            if (uri.contains("book_down")) {
                m24423Q(responseM24425v, str2, name);
            }
            return responseM24425v;
        } catch (IOException unused) {
            return m24426w(NanoHTTPD.Response.Status.FORBIDDEN, "text/plain", "FORBIDDEN: Reading file failed.");
        }
    }

    /* renamed from: L */
    public final NanoHTTPD.Response m24418L() {
        InterfaceC6834g interfaceC6834g = this.f20820m;
        String string = "";
        if (interfaceC6834g != null && this.f20821n != null) {
            List<Book> allshelfbooks = interfaceC6834g.getAllshelfbooks();
            ArrayList arrayList = new ArrayList();
            for (Book book : allshelfbooks) {
                String str = book.ssid;
                if (str != BookShelfFragment.f20179q && book.completed == 1) {
                    Book book2 = this.f20821n.get(str, SqliteBookDao.BOOK_INFO_MAPPER);
                    String str2 = book2.bookPath;
                    if (str2 == null || str2.equals("")) {
                        book.bookPath = C33161u.m134739t(this.f20822o, book).getAbsolutePath();
                    } else {
                        book.bookPath = book2.bookPath;
                    }
                    File file = new File(book.bookPath);
                    if (book.getTitle() != null && file.exists()) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            String strSubstring = book.bookPath;
                            int iLastIndexOf = strSubstring.lastIndexOf(47);
                            if (iLastIndexOf > -1) {
                                strSubstring = strSubstring.substring(iLastIndexOf + 1, strSubstring.length());
                            }
                            jSONObject.put("bookName", strSubstring);
                            if (book.getAuthor() != null) {
                                jSONObject.put("author", book.getAuthor());
                            }
                            jSONObject.put("ssid", book.getSsid());
                            jSONObject.put("fileSize", CommonUtil.m24458a(file.length()));
                            arrayList.add(jSONObject);
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
            string = new JSONArray((Collection) arrayList).toString();
        }
        return m24426w(NanoHTTPD.Response.Status.OK, "text/plain", string);
    }

    /* renamed from: M */
    public final Book m24419M(InputStream inputStream, Map<String, String> header, Map<String, String> parms) throws Exception {
        Book bookM24185b;
        int length = m24429z(header).getBytes().length + 8;
        int i11 = header.containsKey(C41761b.f151462j) ? Integer.parseInt(header.get(C41761b.f151462j)) : 0;
        byte[] bArr = new byte[512];
        int i12 = inputStream.read(bArr, 0, Math.min(i11, 512));
        int iM24408B = m24408B(bArr);
        int i13 = (i11 - iM24408B) - length;
        String str = new String(bArr, 0, iM24408B);
        long j11 = i13;
        this.f20787f.mo24457w5(j11);
        File file = new File(C39258a.m159704f(this.f20822o).getDirectory(), "WifiUpload.temp");
        if (file.exists()) {
            file.delete();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        int i14 = 8192;
        byte[] bArr2 = new byte[8192];
        int i15 = i12 - iM24408B;
        if (i12 >= i11 || i15 >= i13) {
            randomAccessFile.write(bArr, iM24408B, i13);
            this.f20787f.mo24453c4(j11, j11);
            i15 = i13;
        } else {
            if (i12 > iM24408B) {
                randomAccessFile.write(bArr, iM24408B, i15);
            }
            int i16 = 0;
            while (i16 >= 0 && i15 < i13) {
                i16 = inputStream.read(bArr2, 0, Math.min(i13 - i15, i14));
                if (i16 > 0) {
                    i15 += i16;
                    randomAccessFile.write(bArr2, 0, i16);
                }
                this.f20787f.mo24453c4(i15, j11);
                bArr2 = bArr2;
                i14 = 8192;
            }
        }
        m24413G(bArr, parms);
        String strM24407A = m24407A(str);
        if (i15 != i13) {
            throw new CanceException(strM24407A);
        }
        File file2 = new File(C6606a.m24016a(this.f20822o).getDirectory(), strM24407A);
        file.renameTo(file2);
        String strM106657c = C26104j.m106657c(file2.getAbsolutePath());
        Book book = new Book();
        book.bookPath = file2.getAbsolutePath();
        book.ssid = strM106657c;
        book.completed = 1;
        book.bookType = m24428y(file2);
        String name = file2.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > -1) {
            name = name.substring(0, iLastIndexOf);
        }
        book.title = name;
        int i17 = book.bookType;
        if (i17 == 1) {
            book.ssid = C40040e.m162760n(file2);
            EpubInfo epubInfoM95803a = C23710x0.m95803a(this.f20822o, file2, book.getSsid());
            if (epubInfoM95803a != null) {
                m24422P(book, epubInfoM95803a);
                try {
                    byte[] bArr3 = epubInfoM95803a.coverData;
                    Bitmap bitmapDecodeByteArray = (bArr3 == null || bArr3.length == 0) ? null : NBSBitmapFactoryInstrumentation.decodeByteArray(bArr3, 0, bArr3.length);
                    if (bitmapDecodeByteArray != null) {
                        C40036a.m162737c(C33161u.m134735p(this.f20822o, book), "Cover.jpg", bitmapDecodeByteArray);
                        bitmapDecodeByteArray.recycle();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        } else if (i17 == 5) {
            Book bookM24185b2 = new C6653k().m24185b(file2.getAbsolutePath());
            if (bookM24185b2 != null && bookM24185b2.ssid != null) {
                bookM24185b2.bookPath = file2.getAbsolutePath();
                bookM24185b2.completed = 1;
                bookM24185b2.bookType = 5;
                book = bookM24185b2;
            }
            String strM162763q = C40040e.m162763q(this.f20822o, new PdgParserEx(), file2.getAbsolutePath(), this.f20823p);
            if (strM162763q != null) {
                Context context = this.f20822o;
                C40040e.m162761o(context, strM162763q, EpubParser.getInstance(context), bookM24185b2.ssid);
            }
        } else if (i17 == 2) {
            C40040e.m162762p(file2, book.ssid, this.f20822o);
        } else if (i17 == 0 && (bookM24185b = new C6653k().m24185b(file2.getAbsolutePath())) != null) {
            bookM24185b.setBookType(0);
            bookM24185b.setBookPath(file2.getAbsolutePath());
            bookM24185b.setCompleted(1);
            book = bookM24185b;
        }
        if (!this.f20820m.isExist(book.ssid)) {
            book.downloadTime = System.currentTimeMillis();
            this.f20820m.insert(book);
        }
        this.f20787f.mo24456q2(file2.getName());
        return book;
    }

    /* renamed from: O */
    public final void m24421O(Book book, Book epubBook) {
        book.setTitle(epubBook.title);
        book.setAuthor(epubBook.author);
        book.setSubject(epubBook.subject);
        book.setPublisher(epubBook.publisher);
        book.setPublishdate(epubBook.publishdate);
    }

    /* renamed from: P */
    public final void m24422P(Book book, EpubInfo epubInfo) {
        book.setTitle(epubInfo.title);
        book.setAuthor(epubInfo.creator);
        book.setSubject(epubInfo.subject);
        book.setPublisher(epubInfo.publisher);
    }

    /* renamed from: v */
    public final NanoHTTPD.Response m24425v(NanoHTTPD.Response.Status status, String mimeType, InputStream message) {
        NanoHTTPD.Response response = new NanoHTTPD.Response(status, mimeType, message);
        response.m24378b("Accept-Ranges", "bytes");
        return response;
    }

    /* renamed from: w */
    public final NanoHTTPD.Response m24426w(NanoHTTPD.Response.Status status, String mimeType, String message) {
        NanoHTTPD.Response response = new NanoHTTPD.Response(status, mimeType, message);
        response.m24378b("Accept-Ranges", "bytes");
        return response;
    }

    /* renamed from: x */
    public final boolean m24427x(String ssid) {
        Book book = this.f20820m.get(ssid, SqliteShelfDao.BOOK_INFO_MAPPER);
        if (book == null) {
            return false;
        }
        File file = new File(book.bookPath);
        if (file.exists()) {
            file.delete();
        }
        return this.f20820m.delete(ssid);
    }

    /* renamed from: z */
    public String m24429z(Map<String, String> header) {
        String str = header.get("content-type");
        String strSubstring = str.substring(str.indexOf("boundary=") + 9, str.length());
        return (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) ? strSubstring.substring(1, strSubstring.length() - 1) : strSubstring;
    }

    /* renamed from: K */
    public final NanoHTTPD.Response m24417K(String uri, Map<String, String> header, Book book) {
        String bookPath = book.getBookPath();
        if (book.bookPath == null && (bookPath = this.f20821n.get(book.ssid, SqliteBookDao.BOOK_INFO_MAPPER).bookPath) == null) {
            bookPath = C33161u.m134739t(this.f20822o, book).getAbsolutePath();
        }
        File file = new File(bookPath);
        if (!file.exists()) {
            return m24426w(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", "Error 404, file not found.");
        }
        return m24416J(uri, header, file, "application/octet-stream");
    }

    /* renamed from: N */
    public final NanoHTTPD.Response m24420N(String uri) {
        try {
            InputStream inputStreamM24412F = m24412F(uri);
            return m24425v(NanoHTTPD.Response.Status.OK, m24410D(uri), inputStreamM24412F);
        } catch (IOException e11) {
            e11.printStackTrace();
            return m24426w(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", "Error 404, file not found.");
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: Q */
    public final void m24423Q(NanoHTTPD.Response res, String usagent, String fileName) throws UnsupportedEncodingException {
        if (!usagent.toLowerCase().contains("firefox")) {
            fileName = URLEncoder.encode(fileName, "UTF-8");
        }
        res.m24378b("Location", fileName);
        res.m24378b("Content-Disposition", "attachment; filename=" + fileName);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: R */
    public void m24424R() throws Exception {
        m24373r();
    }

    @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD
    @SuppressLint({"NewApi"})
    /* renamed from: o */
    public NanoHTTPD.Response mo24370o(NanoHTTPD.InterfaceC6679g session) {
        Map<String, String> mapMo24399a = session.mo24399a();
        Map<String, String> mapMo24400b = session.mo24400b();
        NanoHTTPD.Method method = session.getMethod();
        String uri = session.getUri();
        if (uri.equals("/")) {
            uri = uri + "index.html";
        }
        String str = f20818r + uri.trim();
        if (str.contains("book_list")) {
            return m24418L();
        }
        String string = "";
        if (str.contains("client_name")) {
            try {
                String str2 = Build.MODEL;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", "1");
                jSONObject.put("clientName", str2);
                string = jSONObject.toString();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            return m24426w(NanoHTTPD.Response.Status.OK, "text/plain", string);
        }
        if (method.equals(NanoHTTPD.Method.GET) && str.contains("book_down")) {
            return m24417K(str, mapMo24399a, this.f20820m.get(mapMo24400b.get("ssid"), SqliteShelfDao.BOOK_INFO_MAPPER));
        }
        NanoHTTPD.Method method2 = NanoHTTPD.Method.POST;
        if (method.equals(method2) && str.contains("book_upload")) {
            return m24415I(session, mapMo24399a, mapMo24400b);
        }
        if (method2.equals(method) && str.contains("delete")) {
            try {
                String str3 = mapMo24400b.get("ssid");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", "1");
                jSONObject2.put("ssid", str3);
                jSONObject2.put("errorMsg", "");
                if (m24427x(str3)) {
                    jSONObject2.put("result", "0");
                }
                string = jSONObject2.toString();
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            return m24426w(NanoHTTPD.Response.Status.OK, "text/plain", string);
        }
        return m24420N(str);
    }

    /* renamed from: y */
    public final int m24428y(File file) {
        String name;
        int iLastIndexOf;
        if (!file.isFile() || (iLastIndexOf = (name = file.getName()).lastIndexOf(46)) <= -1) {
            return -1;
        }
        return Book.getBookType(name.substring(iLastIndexOf));
    }
}
