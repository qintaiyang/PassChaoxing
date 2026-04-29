package cn.com.chinatelecom.account.sdk.p041ui;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import xcrash.C7790k;

/* renamed from: cn.com.chinatelecom.account.sdk.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2771d {

    /* renamed from: a */
    private static final a f2874a = m2856b();

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.d$a */
    public enum a {
        MIUI,
        Flyme,
        EMUI,
        ColorOS,
        FuntouchOS,
        SmartisanOS,
        EUI,
        Sense,
        AmigoOS,
        _360OS,
        NubiaUI,
        H2OS,
        YunOS,
        YuLong,
        SamSung,
        Sony,
        Lenovo,
        LG,
        Google,
        Other;


        /* renamed from: u */
        private int f2896u = -1;

        /* renamed from: v */
        private String f2897v;

        /* renamed from: a */
        public void m2857a(int i9) {
            this.f2896u = i9;
        }

        /* renamed from: a */
        public void m2858a(String str) {
            this.f2897v = str;
        }

        a() {
        }
    }

    /* renamed from: a */
    public static a m2855a() {
        return f2874a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x03d9 -> B:232:0x03e8). Please report as a decompilation issue!!! */
    /* renamed from: b */
    private static a m2856b() throws Throwable {
        Properties properties;
        FileInputStream fileInputStream;
        int i9;
        a aVar;
        a aVar2 = a.Other;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    properties = new Properties();
                    fileInputStream = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } catch (IOException e11) {
                e = e11;
            }
            try {
                try {
                    properties.load(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e13) {
                e = e13;
                fileInputStream2 = fileInputStream;
                e.printStackTrace();
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                return aVar2;
            }
            if (!properties.containsKey(C7790k.b.f24155i) && !properties.containsKey("ro.miui.ui.version.code")) {
                try {
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
                if (!properties.containsKey(C7790k.b.f24156j) && !properties.containsKey("ro.build.hw_emui_api_level") && !properties.containsKey("ro.confg.hw_systemversion")) {
                    if (!properties.containsKey("ro.meizu.setupwizard.flyme") && !properties.containsKey("ro.flyme.published")) {
                        if (!properties.containsKey("ro.oppo.theme.version") && !properties.containsKey("ro.oppo.version") && !properties.containsKey("ro.rom.different.version")) {
                            if (!properties.containsKey("ro.vivo.os.name") && !properties.containsKey(C7790k.b.f24159m) && !properties.containsKey("ro.vivo.os.build.display.id")) {
                                if (!properties.containsKey("ro.letv.release.version") && !properties.containsKey("ro.product.letv_name") && !properties.containsKey("ro.product.letv_model")) {
                                    if (!properties.containsKey("ro.gn.gnromvernumber") && !properties.containsKey("ro.gn.amigo.systemui.support")) {
                                        if (!properties.containsKey("ro.sony.irremote.protocol_type") && !properties.containsKey("ro.sony.fota.encrypteddata")) {
                                            if (!properties.containsKey("ro.yulong.version.release") && !properties.containsKey("ro.yulong.version.tag")) {
                                                if (!properties.containsKey("htc.build.stage") && !properties.containsKey("ro.htc.bluetooth.sap")) {
                                                    if (!properties.containsKey("ro.lge.swversion") && !properties.containsKey("ro.lge.swversion_short") && !properties.containsKey("ro.lge.factoryversion")) {
                                                        if (!properties.containsKey("ro.lenovo.device") && !properties.containsKey("ro.lenovo.platform") && !properties.containsKey("ro.lenovo.adb")) {
                                                            if (!properties.containsKey("ro.build.display.id")) {
                                                                if (!properties.containsKey("ro.build.version.base_os")) {
                                                                    if (properties.containsKey("ro.com.google.clientidbase")) {
                                                                        String property = properties.getProperty("ro.com.google.clientidbase");
                                                                        switch (property.hashCode()) {
                                                                            case -1297558593:
                                                                                if (property.equals("android-gionee")) {
                                                                                    aVar = a.AmigoOS;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -1158135215:
                                                                                if (property.equals("android-lenovo")) {
                                                                                    aVar = a.Lenovo;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -1037975490:
                                                                                if (property.equals("android-oppo")) {
                                                                                    aVar = a.ColorOS;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -1037773494:
                                                                                if (property.equals("android-vivo")) {
                                                                                    aVar = a.FuntouchOS;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -811278887:
                                                                                if (property.equals("android-xiaomi")) {
                                                                                    aVar = a.MIUI;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -652932276:
                                                                                if (property.equals("android-coolpad")) {
                                                                                    aVar = a.YuLong;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -380192433:
                                                                                if (property.equals("android-htc-rev")) {
                                                                                    aVar = a.Sense;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case -64814069:
                                                                                if (property.equals("android-sonyericsson")) {
                                                                                    aVar = a.Sony;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                            case 259783324:
                                                                                if (property.equals("android-samsung")) {
                                                                                    aVar = a.SamSung;
                                                                                    fileInputStream.close();
                                                                                    return aVar;
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    String property2 = properties.getProperty("ro.build.version.base_os");
                                                                    if (!TextUtils.isEmpty(property2)) {
                                                                        if (property2.contains(C7790k.b.f24151e)) {
                                                                            aVar = a.ColorOS;
                                                                        } else if (property2.contains("samsung")) {
                                                                            aVar = a.SamSung;
                                                                        }
                                                                        fileInputStream.close();
                                                                        return aVar;
                                                                    }
                                                                }
                                                            } else {
                                                                String property3 = properties.getProperty("ro.build.display.id");
                                                                if (!TextUtils.isEmpty(property3)) {
                                                                    if (property3.contains("Flyme")) {
                                                                        aVar = a.Flyme;
                                                                    } else if (property3.contains("amigo")) {
                                                                        aVar = a.AmigoOS;
                                                                    }
                                                                    try {
                                                                        fileInputStream.close();
                                                                        return aVar;
                                                                    } catch (IOException e15) {
                                                                        e15.printStackTrace();
                                                                        return aVar;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            aVar2 = a.Lenovo;
                                                        }
                                                    } else {
                                                        aVar2 = a.LG;
                                                    }
                                                } else {
                                                    aVar2 = a.Sense;
                                                }
                                            } else {
                                                aVar2 = a.YuLong;
                                            }
                                        } else {
                                            aVar2 = a.Sony;
                                        }
                                    } else {
                                        aVar2 = a.AmigoOS;
                                        if (properties.containsKey("ro.build.display.id")) {
                                            String property4 = properties.getProperty("ro.build.display.id");
                                            Matcher matcher = Pattern.compile("amigo([\\d.]+)[a-zA-Z]*").matcher(property4);
                                            if (!TextUtils.isEmpty(property4) && matcher.find()) {
                                                String strGroup = matcher.group(1);
                                                aVar2.m2858a(strGroup);
                                                i9 = Integer.parseInt(strGroup.split("\\.")[0]);
                                                aVar2.m2857a(i9);
                                            }
                                        }
                                    }
                                } else {
                                    aVar2 = a.EUI;
                                    if (properties.containsKey("ro.letv.release.version")) {
                                        String property5 = properties.getProperty("ro.letv.release.version");
                                        Matcher matcher2 = Pattern.compile("([\\d.]+)[^\\d]*").matcher(property5);
                                        if (!TextUtils.isEmpty(property5) && matcher2.find()) {
                                            String strGroup2 = matcher2.group(1);
                                            aVar2.m2858a(strGroup2);
                                            i9 = Integer.parseInt(strGroup2.split("\\.")[0]);
                                            aVar2.m2857a(i9);
                                        }
                                    }
                                }
                            } else {
                                aVar2 = a.FuntouchOS;
                                if (properties.containsKey(C7790k.b.f24159m)) {
                                    String property6 = properties.getProperty(C7790k.b.f24159m);
                                    if (!TextUtils.isEmpty(property6) && property6.matches("[\\d.]+")) {
                                        aVar2.m2858a(property6);
                                        i9 = Integer.parseInt(property6.split("\\.")[0]);
                                        aVar2.m2857a(i9);
                                    }
                                }
                            }
                        } else {
                            aVar2 = a.ColorOS;
                            if (properties.containsKey("ro.rom.different.version")) {
                                String property7 = properties.getProperty("ro.rom.different.version");
                                Matcher matcher3 = Pattern.compile("ColorOS([\\d.]+)").matcher(property7);
                                if (!TextUtils.isEmpty(property7) && matcher3.find()) {
                                    String strGroup3 = matcher3.group(1);
                                    aVar2.m2858a(strGroup3);
                                    i9 = Integer.parseInt(strGroup3.split("\\.")[0]);
                                    aVar2.m2857a(i9);
                                }
                            }
                        }
                    } else {
                        aVar2 = a.Flyme;
                        if (properties.containsKey("ro.build.display.id")) {
                            String property8 = properties.getProperty("ro.build.display.id");
                            Matcher matcher4 = Pattern.compile("Flyme[^\\d]*([\\d.]+)[^\\d]*").matcher(property8);
                            if (!TextUtils.isEmpty(property8) && matcher4.find()) {
                                String strGroup4 = matcher4.group(1);
                                aVar2.m2858a(strGroup4);
                                i9 = Integer.parseInt(strGroup4.split("\\.")[0]);
                                aVar2.m2857a(i9);
                            }
                        }
                    }
                } else {
                    aVar2 = a.EMUI;
                    if (properties.containsKey(C7790k.b.f24156j)) {
                        String property9 = properties.getProperty(C7790k.b.f24156j);
                        Matcher matcher5 = Pattern.compile("EmotionUI_([\\d.]+)").matcher(property9);
                        if (!TextUtils.isEmpty(property9) && matcher5.find()) {
                            String strGroup5 = matcher5.group(1);
                            aVar2.m2858a(strGroup5);
                            i9 = Integer.parseInt(strGroup5.split("\\.")[0]);
                            aVar2.m2857a(i9);
                        }
                    }
                }
                return aVar2;
            }
            aVar2 = a.MIUI;
            if (properties.containsKey(C7790k.b.f24155i)) {
                String property10 = properties.getProperty(C7790k.b.f24155i);
                if (!TextUtils.isEmpty(property10) && property10.matches("[Vv]\\d+")) {
                    try {
                        aVar2.m2857a(Integer.parseInt(property10.split("[Vv]")[1]));
                    } catch (Exception e16) {
                        e16.printStackTrace();
                    }
                }
            }
            if (properties.containsKey("ro.build.version.incremental")) {
                String property11 = properties.getProperty("ro.build.version.incremental");
                if (!TextUtils.isEmpty(property11) && property11.matches("[\\d.]+")) {
                    aVar2.m2858a(property11);
                }
            }
            fileInputStream.close();
            return aVar2;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
