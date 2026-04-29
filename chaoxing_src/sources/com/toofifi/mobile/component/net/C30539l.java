package com.toofifi.mobile.component.net;

import android.util.Log;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.toofifi.mobile.component.net.C30533f;
import com.toofifi.mobile.utils.C30685a;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.net.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30539l {

    /* renamed from: a */
    public C30532e f116331a;

    /* renamed from: b */
    public C30533f f116332b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.net.l$b */
    public interface b {

        /* renamed from: a */
        public static final C30539l f116333a = new C30539l();
    }

    public C30539l() {
    }

    /* renamed from: a */
    public static C30539l m123859a() {
        return b.f116333a;
    }

    /* renamed from: b */
    public void m123860b() {
        C30533f c30533f = this.f116332b;
        if (c30533f == null || !c30533f.m134356q()) {
            return;
        }
        C30685a.m124434d("-------关闭SNAP-HTTP服务--------");
        this.f116332b.m134358t();
        this.f116332b = null;
    }

    /* renamed from: c */
    public void m123861c(String str) {
        C30532e c30532e = this.f116331a;
        if (c30532e == null || !c30532e.m134356q()) {
            return;
        }
        Log.e(NotifyType.LIGHTS, "WebServerManger.stopServer(), who=" + str);
        this.f116331a.m134358t();
        this.f116331a = null;
    }

    /* renamed from: d */
    public boolean m123862d(C30533f.a aVar) {
        C30533f c30533f = this.f116332b;
        if (c30533f != null && c30533f.m134356q()) {
            return true;
        }
        C30533f c30533f2 = new C30533f();
        this.f116332b = c30533f2;
        c30533f2.f116325n = aVar;
        try {
            c30533f2.m134353l();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    public boolean m123863e(String str) {
        Log.e(NotifyType.LIGHTS, "WebServerManger.startServer() enter, path=" + str);
        int iLastIndexOf = str.lastIndexOf("/");
        String strSubstring = iLastIndexOf != -1 ? str.substring(0, iLastIndexOf) : null;
        C30685a.m124434d("fileDir=" + strSubstring);
        File file = new File(strSubstring);
        C30532e c30532e = this.f116331a;
        if (c30532e != null && c30532e.m134356q()) {
            this.f116331a.f116323m = file;
            return true;
        }
        C30532e c30532e2 = new C30532e(file);
        this.f116331a = c30532e2;
        try {
            c30532e2.m134353l();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
