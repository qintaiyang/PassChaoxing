package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.ExtractNativeUtils;
import com.huawei.hms.common.util.Logger;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AssetLoadManager {

    /* renamed from: a */
    public static final String f102894a = "AssetLoadManager";

    /* renamed from: b */
    public static final String f102895b = "dynamic_modules";

    /* renamed from: c */
    public static final String f102896c = ".apk";

    /* renamed from: d */
    public static final String f102897d = "com.huawei.hms.feature.dynamic.descriptors.";

    /* renamed from: e */
    public static final String f102898e = ".AssetModuleDescriptor";

    /* renamed from: a */
    public static int m109790a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m109752e(f102894a, "Invalid context or moduleName.");
            return 0;
        }
        try {
            return context.getClassLoader().loadClass(f102897d + str + f102898e).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.m109759w(f102894a, "Cannot get the class of module descriptor for " + str);
            return 0;
        } catch (Exception e11) {
            Logger.m109760w(f102894a, "Get local asset module info failed.", e11);
            return 0;
        }
    }

    /* renamed from: a */
    public static Bundle m109791a(Context context, File file, String str) throws IOException {
        String[] list = file.list();
        if (list == null || list.length == 0) {
            Logger.m109759w(f102894a, "No version in module path.");
            return new Bundle();
        }
        int iMax = 0;
        for (String str2 : list) {
            iMax = Math.max(Integer.parseInt(str2), iMax);
        }
        if (iMax == 0) {
            Logger.m109759w(f102894a, "Cannot get module version path.");
            return new Bundle();
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            ModuleCopy.clearLowVersionModule(iMax, canonicalPath, list, f102894a);
            if (m109790a(context, str) > iMax) {
                Logger.m109755i(f102894a, "There is a higher loader version in assets.");
                return new Bundle();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(canonicalPath);
            String str3 = File.separator;
            sb2.append(str3);
            sb2.append(iMax);
            sb2.append(str3);
            sb2.append(str);
            sb2.append(".apk");
            String string = sb2.toString();
            if (!new File(string).exists()) {
                Logger.m109759w(f102894a, "Cannot find module apk in asset decompressed path.");
                return new Bundle();
            }
            Bundle bundle = new Bundle();
            bundle.putString(InterfaceC27329b.f102988j, str);
            bundle.putString(InterfaceC27329b.f102992n, string);
            bundle.putInt(InterfaceC27329b.f102991m, iMax);
            Logger.m109755i(f102894a, "Get module info from decompressed asset path success: ModuleName:" + str + ", ModuleVersion:" + iMax + ", ModulePath:" + string);
            return bundle;
        } catch (IOException e11) {
            Logger.m109759w(f102894a, "request modulePath error: " + e11.getMessage());
            return new Bundle();
        }
    }

    /* renamed from: b */
    public static Bundle m109793b(Context context, String str) throws Throwable {
        try {
            String[] list = context.getAssets().list("dynamic_modules" + File.separator + str);
            if (list != null && list.length != 0) {
                String str2 = list[0];
                int iM109790a = m109790a(context, str);
                String strM109792a = m109792a(context, str, iM109790a, str2);
                if (!TextUtils.isEmpty(strM109792a) && new File(strM109792a).exists()) {
                    if (ExtractNativeUtils.m109741a(context, strM109792a) && ExtractNativeUtils.m109738a(new File(strM109792a), ModuleCopy.trimLastSection(strM109792a)) != 0) {
                        Logger.m109759w(f102894a, "Extract native to current dir failed.");
                        return new Bundle();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString(InterfaceC27329b.f102988j, str);
                    bundle.putString(InterfaceC27329b.f102992n, strM109792a);
                    bundle.putInt(InterfaceC27329b.f102991m, iM109790a);
                    Logger.m109755i(f102894a, "Get dynamic module info from asset success: ModuleName:" + str + ", ModuleVersion:" + iM109790a + ", ModulePath:" + strM109792a);
                    return bundle;
                }
                Logger.m109759w(f102894a, "Decompress module from assets failed.");
                return new Bundle();
            }
            Logger.m109759w(f102894a, "No module apk in asset path.");
            return new Bundle();
        } catch (Exception e11) {
            Logger.m109756i(f102894a, "getModuleFromAsset failed.", e11);
            return new Bundle();
        }
    }

    public static Bundle getAssetModuleInfo(Context context, String str) throws Throwable {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m109759w(f102894a, "The context or moduleName is null.");
            return new Bundle();
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ModuleCopy.getProtectedPath(context));
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("dynamic_modules");
            sb2.append(str2);
            sb2.append(str);
            File file = new File(sb2.toString());
            if (file.exists()) {
                Bundle bundleM109791a = m109791a(context, file, str);
                if (bundleM109791a.getInt(InterfaceC27329b.f102991m) > 0) {
                    Logger.m109755i(f102894a, "Successfully get module info from decompressed asset path.");
                    return bundleM109791a;
                }
            }
            Bundle bundleM109793b = m109793b(context, str);
            if (bundleM109793b.getInt(InterfaceC27329b.f102991m) > 0) {
                Logger.m109755i(f102894a, "Successfully get module info from asset.");
                return bundleM109793b;
            }
        } catch (Exception e11) {
            Logger.m109756i(f102894a, "getDataModuleInfo failed.", e11);
        }
        return new Bundle();
    }

    /* renamed from: a */
    public static String m109792a(Context context, String str, int i11, String str2) throws Throwable {
        InputStream inputStreamOpen;
        BufferedInputStream bufferedInputStream;
        FileOutputStream fileOutputStream;
        String str3;
        String str4;
        FileOutputStream fileOutputStream2 = null;
        try {
            AssetManager assets = context.getAssets();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("dynamic_modules");
            str3 = File.separator;
            sb2.append(str3);
            sb2.append(str);
            sb2.append(str3);
            sb2.append(str2);
            inputStreamOpen = assets.open(sb2.toString());
            try {
                bufferedInputStream = new BufferedInputStream(inputStreamOpen);
            } catch (Exception e11) {
                e = e11;
                fileOutputStream = null;
                bufferedInputStream = null;
                Logger.m109760w(f102894a, "Cannot find module:" + str + " in assets.", e);
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(fileOutputStream);
                ModuleCopy.closeQuietly(inputStreamOpen);
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(fileOutputStream2);
                ModuleCopy.closeQuietly(inputStreamOpen);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpen = null;
        }
        try {
            str4 = ModuleCopy.getProtectedPath(context) + str3 + "dynamic_modules" + str3 + str + str3 + i11;
        } catch (Exception e13) {
            e = e13;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            ModuleCopy.closeQuietly(bufferedInputStream);
            ModuleCopy.closeQuietly(fileOutputStream2);
            ModuleCopy.closeQuietly(inputStreamOpen);
            throw th;
        }
        if (!new File(str4).exists() && !new File(str4).mkdirs()) {
            Logger.m109759w(f102894a, "mkdirs local loaderPath failed.");
            ModuleCopy.closeQuietly(bufferedInputStream);
            ModuleCopy.closeQuietly(null);
            ModuleCopy.closeQuietly(inputStreamOpen);
            return null;
        }
        String str5 = str4 + str3 + str + ".apk";
        fileOutputStream = new FileOutputStream(str5);
        try {
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i12 = bufferedInputStream.read(bArr, 0, 4096);
                    if (i12 == -1) {
                        Logger.m109755i(f102894a, "Decompress module:" + str + " from assets success.");
                        ModuleCopy.closeQuietly(bufferedInputStream);
                        ModuleCopy.closeQuietly(fileOutputStream);
                        ModuleCopy.closeQuietly(inputStreamOpen);
                        return str5;
                    }
                    fileOutputStream.write(bArr, 0, i12);
                }
            } catch (Exception e14) {
                e = e14;
                Logger.m109760w(f102894a, "Cannot find module:" + str + " in assets.", e);
                ModuleCopy.closeQuietly(bufferedInputStream);
                ModuleCopy.closeQuietly(fileOutputStream);
                ModuleCopy.closeQuietly(inputStreamOpen);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = fileOutputStream;
            ModuleCopy.closeQuietly(bufferedInputStream);
            ModuleCopy.closeQuietly(fileOutputStream2);
            ModuleCopy.closeQuietly(inputStreamOpen);
            throw th;
        }
    }
}
