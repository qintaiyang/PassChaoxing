package com.umeng.message.proguard;

import android.app.Application;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.PushAgent;
import com.umeng.message.api.UPushMessageHandler;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.z3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31311z3 implements Runnable {

    /* renamed from: a */
    public final UMessage f120393a;

    /* renamed from: b */
    public final ArrayList f120394b;

    /* renamed from: c */
    public final int f120395c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31311z3(UMessage uMessage) {
        this.f120393a = uMessage;
        ArrayList arrayList = new ArrayList();
        this.f120394b = arrayList;
        if (uMessage.isLargeIconFromInternet()) {
            arrayList.add(uMessage.getLargeIconUrl());
        }
        if (uMessage.isSoundFromInternet()) {
            arrayList.add(uMessage.getSoundUri());
        }
        if (!TextUtils.isEmpty(uMessage.getBarImageUrl())) {
            arrayList.add(uMessage.getBarImageUrl());
        }
        if (uMessage.hasBackgroundImage()) {
            arrayList.add(uMessage.getBackgroundImageUrl());
        }
        if (!TextUtils.isEmpty(uMessage.getBigImage())) {
            arrayList.add(uMessage.getBigImage());
        }
        this.f120395c = 3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            File fileM126862a = AbstractC31273v9.m126862a(AbstractC31313z5.m126914a());
            try {
                if (fileM126862a.exists() && AbstractC31177n1.m126789a(fileM126862a) > 1048576) {
                    AbstractC31177n1.m126790a(fileM126862a.getPath(), new C31310z2());
                }
            } catch (Throwable th2) {
                UPLog.m126625e("DownloadResource", th2);
            }
            int i11 = 0;
            boolean z11 = true;
            do {
                i11++;
                ArrayList arrayList = this.f120394b;
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    String str = (String) obj;
                    boolean zM126912a = m126912a(str);
                    if (!zM126912a) {
                        UPLog.m126627i("DownloadResource", "download fail:", str);
                    }
                    z11 &= zM126912a;
                }
                if (z11) {
                    break;
                }
            } while (i11 < this.f120395c);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        C31312z4.f120396b.f120397a.remove(this.f120393a.getMsgId());
        Application applicationM126914a = AbstractC31313z5.m126914a();
        UPushMessageHandler messageHandler = PushAgent.getInstance(applicationM126914a).getMessageHandler();
        if (messageHandler != null) {
            messageHandler.handleMessage(applicationM126914a, this.f120393a);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* renamed from: a */
    public static boolean m126912a(String str) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        FileOutputStream fileOutputStream2;
        Throwable th2;
        FileOutputStream fileOutputStream3;
        Exception e11;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        FileOutputStream fileOutputStream4 = null;
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            File file = new File(AbstractC31273v9.m126862a(applicationM126914a), UMUtils.MD5(str));
            File file2 = new File(AbstractC31273v9.m126862a(applicationM126914a), UMUtils.MD5(str) + ".tmp");
            if (file.exists()) {
                return true;
            }
            if (file2.exists()) {
                file2.delete();
            }
            ?? OpenStream = new URL(new URI(str).toASCIIString()).openStream();
            try {
                try {
                    fileOutputStream2 = new FileOutputStream(file2);
                } catch (Exception e12) {
                    inputStream = OpenStream;
                    e = e12;
                    InputStream inputStream2 = inputStream;
                    e11 = e;
                    OpenStream = inputStream2;
                    UPLog.m126625e("DownloadResource", e11);
                    AbstractC31273v9.m126865a((Closeable) OpenStream);
                    AbstractC31273v9.m126865a(fileOutputStream4);
                    return false;
                }
            } catch (Throwable th3) {
                FileOutputStream fileOutputStream5 = fileOutputStream4;
                fileOutputStream4 = OpenStream;
                th = th3;
                fileOutputStream = fileOutputStream5;
                fileOutputStream2 = fileOutputStream;
                th2 = th;
                fileOutputStream3 = fileOutputStream4;
                AbstractC31273v9.m126865a(fileOutputStream3);
                AbstractC31273v9.m126865a(fileOutputStream2);
                throw th2;
            }
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = OpenStream.read(bArr);
                    if (i11 > 0) {
                        fileOutputStream2.write(bArr, 0, i11);
                    } else {
                        file2.renameTo(file);
                        AbstractC31273v9.m126865a((Closeable) OpenStream);
                        AbstractC31273v9.m126865a(fileOutputStream2);
                        return true;
                    }
                }
            } catch (Exception e13) {
                e11 = e13;
                fileOutputStream4 = fileOutputStream2;
                OpenStream = OpenStream;
                UPLog.m126625e("DownloadResource", e11);
                AbstractC31273v9.m126865a((Closeable) OpenStream);
                AbstractC31273v9.m126865a(fileOutputStream4);
                return false;
            } catch (Throwable th4) {
                th2 = th4;
                fileOutputStream3 = OpenStream;
                AbstractC31273v9.m126865a(fileOutputStream3);
                AbstractC31273v9.m126865a(fileOutputStream2);
                throw th2;
            }
        } catch (Exception e14) {
            e = e14;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            fileOutputStream2 = fileOutputStream;
            th2 = th;
            fileOutputStream3 = fileOutputStream4;
            AbstractC31273v9.m126865a(fileOutputStream3);
            AbstractC31273v9.m126865a(fileOutputStream2);
            throw th2;
        }
    }
}
