package com.danikula.videocache;

import com.danikula.videocache.file.InterfaceC25456a;
import com.danikula.videocache.file.InterfaceC25458c;
import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import p840ov.InterfaceC38838b;
import p865pv.InterfaceC39138c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25454e {

    /* renamed from: a */
    public final File f97002a;

    /* renamed from: b */
    public final InterfaceC25458c f97003b;

    /* renamed from: c */
    public final InterfaceC25456a f97004c;

    /* renamed from: d */
    public final InterfaceC39138c f97005d;

    /* renamed from: e */
    public final InterfaceC38838b f97006e;

    /* renamed from: f */
    public final HostnameVerifier f97007f;

    /* renamed from: g */
    public final TrustManager[] f97008g;

    /* renamed from: a */
    public File m104110a(String str) {
        return new File(this.f97002a, this.f97003b.generate(str));
    }

    public C25454e(File file, InterfaceC25458c interfaceC25458c, InterfaceC25456a interfaceC25456a, InterfaceC39138c interfaceC39138c, InterfaceC38838b interfaceC38838b, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f97002a = file;
        this.f97003b = interfaceC25458c;
        this.f97004c = interfaceC25456a;
        this.f97005d = interfaceC39138c;
        this.f97006e = interfaceC38838b;
        this.f97007f = hostnameVerifier;
        this.f97008g = trustManagerArr;
    }
}
