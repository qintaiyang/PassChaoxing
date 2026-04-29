package cn.fly.tools.network;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpConnectionImpl23 implements HttpConnection {

    /* renamed from: a */
    private HttpURLConnection f5803a;

    @Override // cn.fly.tools.network.HttpConnection
    public InputStream getErrorStream() throws IOException {
        return this.f5803a.getErrorStream();
    }

    @Override // cn.fly.tools.network.HttpConnection
    public Map<String, List<String>> getHeaderFields() throws IOException {
        return this.f5803a.getHeaderFields();
    }

    @Override // cn.fly.tools.network.HttpConnection
    public InputStream getInputStream() throws IOException {
        return this.f5803a.getInputStream();
    }

    @Override // cn.fly.tools.network.HttpConnection
    public int getResponseCode() throws IOException {
        return this.f5803a.getResponseCode();
    }

    public HttpConnectionImpl23(HttpURLConnection httpURLConnection) {
        this.f5803a = httpURLConnection;
    }
}
