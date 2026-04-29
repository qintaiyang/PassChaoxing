package com.chaoxing.mobile.voice;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.voice.cloud.C22812a;
import com.chaoxing.reader.CReader;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.router.reader.bean.CBook;
import java.io.File;
import p1145z4.C41869a;
import p584ft.C33161u;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p878q9.C39258a;
import p941s4.C39979a;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22810c {
    /* renamed from: c */
    public static File m91577c(Context context) {
        File directory = C39258a.m159707i(context, "ai_document", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        return directory;
    }

    /* renamed from: g */
    public static void m91581g(Context context, String path) {
        Book book = new Book();
        book.setBookPath(path);
        CBook cBookM134732m = C33161u.m134732m(context, book);
        if (cBookM134732m != null) {
            Intent openBookIntent = CReader.getOpenBookIntent(context, cBookM134732m);
            if (!(context instanceof Activity)) {
                openBookIntent.addFlags(268435456);
            }
            context.startActivity(openBookIntent);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ String m91575a(Context context, Uri uri, File file, File file2) throws Exception {
        C39979a.m162578b(context, uri, file);
        file.renameTo(file2);
        return file2.getAbsolutePath();
    }

    /* renamed from: b */
    public static /* synthetic */ void m91576b(Context context, AiCallData aiCallData) {
        if (aiCallData.isSuccess() && !TextUtils.isEmpty((CharSequence) aiCallData.getData())) {
            m91581g(context, (String) aiCallData.getData());
        }
    }

    /* renamed from: d */
    public static void m91578d(Context context, AiAgentFile agentFile) {
        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) agentFile.getExtra();
        File file = new File(C22812a.m91593o(cloudDiskFile1), cloudDiskFile1.getName());
        if (file.exists()) {
            m91581g(context, file.getAbsolutePath());
            return;
        }
        CloudParams cloudParams = new CloudParams();
        cloudParams.setCloudDiskFile(cloudDiskFile1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(context, cloudParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static void m91579e(final Context context, AiAgentFile agentFile) {
        String mimeType = agentFile.getMimeType();
        if (!TextUtils.equals(mimeType, C39983e.f145868x) && !TextUtils.equals(mimeType, "text/plain") && !TextUtils.equals(mimeType, "application/pdf")) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        final Uri uri = Uri.parse(agentFile.getLocalUri());
        String str = C5668m.m18904c(agentFile.getLocalUri()) + '.' + C39983e.m162611d(mimeType);
        final File file = new File(m91577c(applicationContext), str);
        if (file.exists()) {
            m91581g(context, file.getAbsolutePath());
            return;
        }
        final File file2 = new File(m91577c(applicationContext), str + ".temp");
        if (file2.exists()) {
            file2.delete();
        }
        C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.mobile.voice.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C22810c.m91575a(applicationContext, uri, file2, file);
            }
        }).execute().observe((LifecycleOwner) context, new Observer() { // from class: com.chaoxing.mobile.voice.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C22810c.m91576b(context, (AiCallData) obj);
            }
        });
    }

    /* renamed from: f */
    public static void m91580f(Context context, AiAgentFile agentFile) {
        if (!TextUtils.isEmpty(agentFile.getLocalUri())) {
            if (agentFile.getExtra() instanceof CloudDiskFile1) {
                m91578d(context, agentFile);
            } else {
                if (!TextUtils.isEmpty(agentFile.getExtraJson())) {
                    try {
                        agentFile.setExtra((CloudDiskFile1) C41869a.m169301a(agentFile.getExtraJson(), CloudDiskFile1.class));
                        m91578d(context, agentFile);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                m91579e(context, agentFile);
            }
        }
    }
}
