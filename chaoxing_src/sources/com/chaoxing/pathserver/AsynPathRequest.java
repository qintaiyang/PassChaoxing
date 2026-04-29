package com.chaoxing.pathserver;

import android.net.Uri;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.InterfaceC6758b;
import com.chaoxing.util.Security;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.pro.C30761bd;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.ExecutionException;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import p584ft.AbstractC33148h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AsynPathRequest {
    public static final int DOWNLOAD_TYPE_PAGES = 0;
    public static final int DOWNLOAD_TYPE_SINGLE = 1;
    public static final String TAG = "AsynPathRequest";
    private InterfaceC6758b client;
    private InterfaceC23479c creator;
    private String uniqueId;
    private String userName;
    public static final String REQUEST_TYPE_OPEN = "Open";
    public static final String REQUEST_TYPE_DOWNLOAD = "DownLoad";
    public static final String[] REQUEST_TYPES = {"", REQUEST_TYPE_OPEN, REQUEST_TYPE_DOWNLOAD};
    private static final AsynPathRequest INSTANCE = new AsynPathRequest();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pathserver.AsynPathRequest$a */
    public class C23477a implements InterfaceC6758b.a {

        /* renamed from: a */
        public InterfaceC23478b f86929a;

        /* renamed from: b */
        public String f86930b;

        public C23477a(String bookProtocol, InterfaceC23478b callback) {
            C6335d.m22919d().mo22910v(AsynPathRequest.TAG, "HttpCallback");
            this.f86930b = bookProtocol;
            this.f86929a = callback;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
        @Override // com.chaoxing.core.InterfaceC6758b.a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo24569a(Response response, Object attachment, IOException e11) throws IOException, NumberFormatException {
            long jContentLength;
            PathResponse pathResponseXmlToObject;
            int i11;
            C6335d.m22919d().mo22910v(AsynPathRequest.TAG, "callback PathRequestCallback callback.callback");
            PathResponse pathResponse = null;
            if (e11 != null) {
                this.f86929a.callback(this.f86930b, null, AsynPathRequest.this, e11);
                return;
            }
            if (response.body() != null) {
                jContentLength = response.body().contentLength();
            } else {
                jContentLength = -1;
            }
            if (this.f86930b.indexOf("ssid=") > 0) {
                if (jContentLength < 0) {
                    this.f86929a.callback(this.f86930b, null, AsynPathRequest.this, new IOException("The server is unservicable!"));
                    return;
                }
                byte[] bArrBytes = response.body().bytes();
                int length = bArrBytes.length;
                if (response.code() != 200) {
                    try {
                        pathResponse = AsynPathRequest.this.xmlToObject(new InputStreamReader(new ByteArrayInputStream(bArrBytes), "utf-8"));
                    } catch (ParserConfigurationException e12) {
                        C6335d.m22919d().mo22908e(AsynPathRequest.TAG, (String) null, e12);
                    } catch (SAXException e13) {
                        C6335d.m22919d().mo22908e(AsynPathRequest.TAG, (String) null, e13);
                    }
                } else {
                    byte[] bArrDecodeData = new Security().DecodeData(bArrBytes, length);
                    if (bArrDecodeData != null && length == jContentLength) {
                        try {
                            pathResponseXmlToObject = AsynPathRequest.this.xmlToObject(new InputStreamReader(new ByteArrayInputStream(bArrDecodeData), AsynPathRequest.this.creator.charset()));
                        } catch (ParserConfigurationException e14) {
                            e = e14;
                            pathResponseXmlToObject = null;
                        } catch (SAXException e15) {
                            e = e15;
                            pathResponseXmlToObject = null;
                        }
                        try {
                            pathResponseXmlToObject.setServerAuth(AsynPathRequest.this.getHeader(PathResponse.HTTP_HREAD_SERVERAUTH, response));
                            pathResponseXmlToObject.setSSRand(AsynPathRequest.this.getHeader("ssrand", response));
                            String header = AsynPathRequest.this.getHeader("uact", response);
                            if (header != null && header.length() > 0) {
                                i11 = Integer.parseInt(header);
                            } else {
                                i11 = 0;
                            }
                            pathResponseXmlToObject.setUserAccount(i11);
                            pathResponseXmlToObject.setSSCT(AsynPathRequest.this.getHeader(PathResponse.HTTP_HREAD_SSCT, response));
                        } catch (ParserConfigurationException e16) {
                            e = e16;
                            C6335d.m22919d().mo22908e(AsynPathRequest.TAG, (String) null, e);
                            pathResponse = pathResponseXmlToObject;
                            if (response.code() != 200) {
                            }
                            this.f86929a.callback(this.f86930b, pathResponse, AsynPathRequest.this, e11);
                        } catch (SAXException e17) {
                            e = e17;
                            C6335d.m22919d().mo22908e(AsynPathRequest.TAG, (String) null, e);
                            pathResponse = pathResponseXmlToObject;
                            if (response.code() != 200) {
                            }
                            this.f86929a.callback(this.f86930b, pathResponse, AsynPathRequest.this, e11);
                        }
                        pathResponse = pathResponseXmlToObject;
                    } else {
                        this.f86929a.callback(this.f86930b, null, AsynPathRequest.this, new IOException("Parses xml data error.(Server:" + jContentLength + ",Client:" + length + ")"));
                        return;
                    }
                }
                if (response.code() != 200) {
                    this.f86929a.callback(this.f86930b, pathResponse, AsynPathRequest.this, new IOException("(" + response.code() + ")The server is unservicable!"));
                    return;
                }
            } else {
                pathResponse = new PathResponse();
                pathResponse.setBookUrl(this.f86930b);
                pathResponse.setSSId(Math.abs(this.f86930b.hashCode()) + "");
            }
            this.f86929a.callback(this.f86930b, pathResponse, AsynPathRequest.this, e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pathserver.AsynPathRequest$b */
    public interface InterfaceC23478b {
        void callback(String bookProtocol, PathResponse response, AsynPathRequest asynPathRequest, IOException httpException);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pathserver.AsynPathRequest$c */
    public interface InterfaceC23479c {
        /* renamed from: a */
        URI mo94252a(String bookProtocol);

        String charset();
    }

    private AsynPathRequest() {
        this.creator = new C23486c();
    }

    public static AsynPathRequest instance() {
        return INSTANCE;
    }

    public AsynPathRequest setClient(InterfaceC6758b client) {
        this.client = client;
        return this;
    }

    public void setUniqueId(String did) {
        this.uniqueId = did;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public AsynPathRequest(InterfaceC23479c creator) {
        new C23486c();
        this.creator = creator;
    }

    private String genPostData(String userName, String ssid, int nType, String HddKey, String ua2, int dlType, String dun, String reqBookType) {
        C6335d.m22919d().mo22910v(TAG, "--------genPostData");
        return "<?xml version=\"1.0\" encoding=\"GB2312\"?><Request><SSID>" + ssid + "</SSID><UserInfo Account=\"2\" name=\"" + userName + "\" HddKey=\"" + HddKey + "\"/><Operation>" + REQUEST_TYPES[nType] + "</Operation><ResVer>0</ResVer><ServerKey></ServerKey><AppVer>" + AbstractC33148h.f127434e + "</AppVer><UrlAuth></UrlAuth><url-params><p name=\"ssid\" value=\"" + ssid + "\"/><p name=\"bed\" value=\"2010-12-18\"/><p name=\"ua\" value=\"" + ua2 + "\"/><p name=\"dun\" value=\"" + dun + "\"/><p name=\"username\" value=\"" + userName + "\"/><p name=\"ipad_req_type\" value=\"" + nType + "\"/><p name=\"req_book_type\" value=\"" + reqBookType + "\"/></url-params><ulib-info membertype=\"\" expdate=\"\" authcode=\"\"/></Request>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getHeader(String headerFiled, Response response) {
        C6335d.m22919d().mo22910v(TAG, "--------getHeader");
        return response.header(headerFiled, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PathResponse xmlToObject(Reader istream) throws ParserConfigurationException, SAXException, IOException {
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            C23487d c23487d = new C23487d();
            xMLReader.setContentHandler(c23487d);
            xMLReader.parse(new InputSource(istream));
            return c23487d.m94270b();
        } finally {
            if (istream != null) {
                istream.close();
            }
        }
    }

    public void blockRequest(String bookProtocol, InterfaceC23478b callback) throws ExecutionException, InterruptedException, NumberFormatException {
        IOException iOException;
        Response response;
        C6335d.m22919d().mo22910v(TAG, "blockRequest");
        C23477a c23477a = new C23477a(bookProtocol, callback);
        try {
            try {
                try {
                    response = this.client.mo24567b(makeupHttpRequest(bookProtocol, this.creator)).get();
                    iOException = null;
                } catch (InterruptedException e11) {
                    C6335d.m22919d().mo22908e(TAG, (String) null, e11);
                    response = null;
                    iOException = null;
                    c23477a.mo24569a(response, null, iOException);
                }
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause instanceof IOException) {
                    iOException = (IOException) cause;
                } else {
                    C6335d.m22919d().mo22908e(TAG, (String) null, e12);
                    iOException = null;
                }
                response = null;
                c23477a.mo24569a(response, null, iOException);
            } catch (Exception e13) {
                C6335d.m22919d().mo22908e(TAG, (String) null, e13);
                response = null;
                iOException = null;
                c23477a.mo24569a(response, null, iOException);
            }
        } catch (Exception e14) {
            e14.printStackTrace();
            iOException = new IOException(e14);
        }
        try {
            c23477a.mo24569a(response, null, iOException);
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Request makeupHttpRequest(String bookProtocol, InterfaceC23479c creator) throws IllegalArgumentException {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String str;
        int i11;
        URI uri;
        Uri uri2;
        C6335d.m22919d().mo22910v(TAG, "--------makeupHttpRequest");
        String queryParameter4 = "";
        StringEntity stringEntity = null;
        int i12 = 2;
        try {
            uri2 = Uri.parse(bookProtocol);
            queryParameter3 = uri2.getQueryParameter("ssid");
            try {
                i12 = Integer.parseInt(uri2.getQueryParameter("usestyle"));
                queryParameter = uri2.getQueryParameter(C30761bd.f117865d);
                try {
                    queryParameter2 = uri2.getQueryParameter("dun");
                } catch (Exception e11) {
                    e = e11;
                    queryParameter2 = "";
                }
            } catch (Exception e12) {
                e = e12;
                queryParameter = "";
                queryParameter2 = queryParameter;
            }
        } catch (Exception e13) {
            e = e13;
            queryParameter = "";
            queryParameter2 = queryParameter;
            queryParameter3 = null;
        }
        try {
            queryParameter4 = uri2.getQueryParameter("req_book_type");
        } catch (Exception e14) {
            e = e14;
            e.printStackTrace();
            str = queryParameter3;
            int i13 = i12;
            String str2 = queryParameter4;
            String str3 = queryParameter2;
            String str4 = queryParameter;
            if (str == null) {
            }
        }
        str = queryParameter3;
        int i132 = i12;
        String str22 = queryParameter4;
        String str32 = queryParameter2;
        String str42 = queryParameter;
        if (str == null) {
            String str5 = this.uniqueId;
            if (i132 == 1) {
                i11 = 0;
            } else {
                i11 = 1;
            }
            String strGenPostData = genPostData(this.userName, str, i132, str5, str42, i11, str32, str22);
            URI uriCreate = URI.create(creator.mo94252a(bookProtocol).toString());
            String string = uriCreate.toString();
            try {
                uri = new URI(string);
                try {
                    C6335d.m22919d().mo22905d("bookurlpath", string);
                } catch (URISyntaxException e15) {
                    e = e15;
                    uriCreate = uri;
                    e.printStackTrace();
                    uri = uriCreate;
                    HttpPost httpPost = new HttpPost(uri);
                    stringEntity = new StringEntity(strGenPostData, creator.charset());
                    stringEntity.setContentType("text/xml");
                    stringEntity.setContentEncoding(creator.charset());
                    httpPost.setEntity(stringEntity);
                    return new Request.Builder().url(string).header("user-agent", AbstractC33148h.f127434e).header("content-type", "text/xml").post(RequestBody.create(strGenPostData, MediaType.parse(creator.charset()))).build();
                }
            } catch (URISyntaxException e16) {
                e = e16;
            }
            HttpPost httpPost2 = new HttpPost(uri);
            try {
                stringEntity = new StringEntity(strGenPostData, creator.charset());
            } catch (UnsupportedEncodingException e17) {
                e17.printStackTrace();
            }
            stringEntity.setContentType("text/xml");
            stringEntity.setContentEncoding(creator.charset());
            httpPost2.setEntity(stringEntity);
            return new Request.Builder().url(string).header("user-agent", AbstractC33148h.f127434e).header("content-type", "text/xml").post(RequestBody.create(strGenPostData, MediaType.parse(creator.charset()))).build();
        }
        throw new IllegalArgumentException();
    }

    public void request(String bookProtocol, InterfaceC23478b callback) {
        C6335d.m22919d().mo22910v(TAG, SocialConstants.TYPE_REQUEST);
        if (!this.client.isReady()) {
            callback.callback(bookProtocol, null, this, new IOException("Can't connect HttpAsyncService!"));
            return;
        }
        try {
            this.client.mo24566a(makeupHttpRequest(bookProtocol, this.creator), new C23477a(bookProtocol, callback));
        } catch (Exception e11) {
            callback.callback(bookProtocol, null, this, new IOException(e11));
        }
    }
}
