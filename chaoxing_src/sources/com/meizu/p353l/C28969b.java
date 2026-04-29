package com.meizu.p353l;

import com.meizu.cloud.pushinternal.DebugLogger;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import p064cb.C3173d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.l.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28969b {

    /* renamed from: a */
    private final File f108990a;

    /* renamed from: a */
    private void m115886a(File file, ZipOutputStream zipOutputStream, String str) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str.trim().length() == 0 ? "" : File.separator);
        sb2.append(file.getName());
        String string = sb2.toString();
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            for (File file2 : fileArrListFiles) {
                m115886a(file2, zipOutputStream, string);
            }
            return;
        }
        DebugLogger.m115485i("ZipTask", "current file " + string + "/" + file.getName() + " size is " + (file.length() / 1024) + NBSSpanMetricUnit.Kilobytes);
        if (file.length() >= C3173d.f3844a) {
            return;
        }
        byte[] bArr = new byte[1048576];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 1048576);
        zipOutputStream.putNextEntry(new ZipEntry(string));
        while (true) {
            int i11 = bufferedInputStream.read(bArr);
            if (i11 == -1) {
                bufferedInputStream.close();
                zipOutputStream.flush();
                zipOutputStream.closeEntry();
                return;
            }
            zipOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: a */
    public void m115888a(String str, List<String> list) throws Exception {
        if (!this.f108990a.exists()) {
            this.f108990a.getParentFile().mkdirs();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(str + "/" + it.next());
            if (file.exists()) {
                arrayList.add(file);
            }
        }
        m115887a(arrayList, this.f108990a);
    }

    public C28969b(String str) {
        this.f108990a = new File(str);
    }

    /* renamed from: a */
    private void m115887a(Collection<File> collection, File file) throws Exception {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file), 1048576));
        Iterator<File> it = collection.iterator();
        while (it.hasNext()) {
            m115886a(it.next(), zipOutputStream, "");
        }
        zipOutputStream.close();
    }
}
