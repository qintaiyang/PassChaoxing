package com.umeng.socialize.net.dplus.cache1;

import android.text.TextUtils;
import com.umeng.socialize.utils.ContextUtil;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DplueCache {
    /* renamed from: a */
    private static JSONObject m127156a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        return (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("content")) == null) ? new JSONObject() : jSONObjectOptJSONObject.optJSONObject("share");
    }

    public static String getFileName() {
        return "dpluscache";
    }

    public static boolean deleteFile(File file) {
        return file.delete();
    }

    public static File getFilePath(String str) {
        if (ContextUtil.getContext() == null) {
            return null;
        }
        String packageName = ContextUtil.getContext().getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("data");
        sb2.append(str2);
        sb2.append("data");
        sb2.append(str2);
        sb2.append(packageName);
        sb2.append(str2);
        sb2.append("files");
        sb2.append(str2);
        sb2.append(str);
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        File file = new File(string);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readFile(File file) throws Throwable {
        Throwable th2;
        ?? r52;
        Exception e11;
        BufferedReader bufferedReader;
        if (!file.exists()) {
            return "";
        }
        try {
            try {
                StringBuilder sb2 = new StringBuilder();
                bufferedReader = new BufferedReader(new InputStreamReader(ContextUtil.getContext().openFileInput(file.getName())));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb2.append(line);
                        } else {
                            String string = sb2.toString();
                            try {
                                bufferedReader.close();
                                return string;
                            } catch (Exception e12) {
                                SLog.error(UmengText.CACHE.CACHEFILE, e12);
                                return string;
                            }
                        }
                    } catch (Exception e13) {
                        e11 = e13;
                        SLog.error(UmengText.CACHE.CACHEFILE, e11);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e14) {
                                SLog.error(UmengText.CACHE.CACHEFILE, e14);
                            }
                        }
                        return "";
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                r52 = file;
                if (r52 != 0) {
                    try {
                        r52.close();
                    } catch (Exception e15) {
                        SLog.error(UmengText.CACHE.CACHEFILE, e15);
                    }
                }
                throw th2;
            }
        } catch (Exception e16) {
            e11 = e16;
            bufferedReader = null;
        } catch (Throwable th4) {
            th2 = th4;
            r52 = 0;
            if (r52 != 0) {
            }
            throw th2;
        }
    }

    public static boolean save(JSONObject jSONObject, File file) throws Throwable {
        if (file.exists()) {
            return m127157a(readFile(file) + "," + jSONObject, file);
        }
        file.createNewFile();
        return m127157a(jSONObject.toString(), file);
    }

    /* renamed from: a */
    private static boolean m127157a(String str, File file) throws Throwable {
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(ContextUtil.getContext().openFileOutput(file.getName(), 0)));
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(str);
            try {
                bufferedWriter.close();
                return true;
            } catch (Exception e12) {
                SLog.error(UmengText.CACHE.CLOSE, e12);
                return true;
            }
        } catch (Exception e13) {
            e = e13;
            bufferedWriter2 = bufferedWriter;
            SLog.error(UmengText.CACHE.CACHEFILE, e);
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (Exception e14) {
                    SLog.error(UmengText.CACHE.CLOSE, e14);
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (Exception e15) {
                    SLog.error(UmengText.CACHE.CLOSE, e15);
                }
            }
            throw th;
        }
    }
}
