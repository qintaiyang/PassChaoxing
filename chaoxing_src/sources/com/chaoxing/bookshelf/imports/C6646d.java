package com.chaoxing.bookshelf.imports;

import android.content.Context;
import com.baidu.speech.asr.SpeechConstant;
import com.fanzhou.C25727R;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6646d {

    /* renamed from: a */
    public Set<String> f20624a = new HashSet();

    /* renamed from: b */
    public Context f20625b;

    /* renamed from: a */
    public boolean m24107a(String dev) {
        return this.f20624a.contains(dev);
    }

    /* renamed from: b */
    public void m24108b(List<Map<String, Object>> devList) {
        File directory = C39258a.m159706h(this.f20625b).getDirectory();
        File parentFile = directory.getParentFile();
        this.f20624a.clear();
        HashMap map = new HashMap();
        map.put("path", "/");
        map.put(SpeechConstant.DEV, this.f20625b.getString(C25727R.string.dev_manager_dev));
        map.put("discript", this.f20625b.getString(C25727R.string.dev_manager_dev_discript));
        devList.add(map);
        this.f20624a.add("/");
        if (directory.canRead()) {
            HashMap map2 = new HashMap();
            map2.put("path", directory.getAbsolutePath());
            map2.put(SpeechConstant.DEV, this.f20625b.getString(C25727R.string.dev_manager_sdcard));
            map2.put("discript", this.f20625b.getString(C25727R.string.dev_manager_sdcard_discript));
            devList.add(map2);
            this.f20624a.add("sdcard");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(parentFile.getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("sdcard2");
        File file = new File(sb2.toString());
        if (file.canRead()) {
            HashMap map3 = new HashMap();
            map3.put("path", file.getAbsolutePath());
            map3.put(SpeechConstant.DEV, this.f20625b.getString(C25727R.string.dev_manager_sdcard2));
            map3.put("discript", this.f20625b.getString(C25727R.string.dev_manager_sdcard_discript));
            devList.add(map3);
            this.f20624a.add("sdcard2");
        }
        File file2 = new File(parentFile.getAbsolutePath() + str + "usbdisk");
        if (file2.canRead()) {
            HashMap map4 = new HashMap();
            map4.put("path", file2.getAbsolutePath());
            map4.put(SpeechConstant.DEV, this.f20625b.getString(C25727R.string.dev_manager_usb));
            map4.put("discript", this.f20625b.getString(C25727R.string.dev_manager_usb_discript));
            devList.add(map4);
            this.f20624a.add("usbdisk");
        }
    }

    /* renamed from: c */
    public boolean m24109c() throws IOException {
        File file = new File("/proc/mounts");
        boolean z11 = false;
        if (file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.indexOf("/mnt/usbdisk") > -1) {
                                z11 = true;
                                break;
                            }
                        } catch (IOException e11) {
                            e = e11;
                            bufferedReader = bufferedReader2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            return z11;
                        }
                    }
                    bufferedReader2.close();
                    return z11;
                } catch (FileNotFoundException e13) {
                    e13.printStackTrace();
                }
            } catch (IOException e14) {
                e = e14;
            }
        }
        return z11;
    }

    public C6646d(Context context) {
        this.f20625b = context;
    }
}
