package cn.fly.tools.network;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StringPart extends HTTPPart {

    /* renamed from: sb */
    private StringBuilder f5833sb = new StringBuilder();

    public StringPart append(String str) {
        this.f5833sb.append(str);
        return this;
    }

    @Override // cn.fly.tools.network.HTTPPart
    public InputStream getInputStream() throws Throwable {
        return new ByteArrayInputStream(this.f5833sb.toString().getBytes("utf-8"));
    }

    @Override // cn.fly.tools.network.HTTPPart
    public long length() throws Throwable {
        return this.f5833sb.toString().getBytes("utf-8").length;
    }

    public String toString() {
        return this.f5833sb.toString();
    }
}
