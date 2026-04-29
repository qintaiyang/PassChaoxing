package p584ft;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.chaoxing.document.CloudResult;
import com.chaoxing.util.Security;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import okhttp3.MultipartBody;
import okhttp3.Response;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import p637hx.C33715o;
import p678j9.C35095f;
import p678j9.C35096g;
import p878q9.C39260c;
import p878q9.C39262e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ft.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33144d {

    /* renamed from: a */
    public static final String f127401a = "d";

    /* renamed from: b */
    public static final String f127402b = "GET";

    /* renamed from: c */
    public static final String f127403c = "POST";

    /* renamed from: d */
    public static final int f127404d = 50000;

    /* renamed from: e */
    public static final String f127405e = "multipart/form-data";

    /* renamed from: f */
    public static final String f127406f = "UTF-8";

    /* renamed from: g */
    public static final String f127407g = "*****";

    /* renamed from: h */
    public static final String f127408h = "\r\n";

    /* renamed from: i */
    public static final String f127409i = "--";

    /* renamed from: a */
    public byte[] m134570a(InputStream is2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i11 = is2.read();
            if (i11 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
            byteArrayOutputStream.write(i11);
        }
    }

    /* renamed from: b */
    public CloudResult m134571b(String downloadUrl, String filePath) {
        int i11;
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(downloadUrl).m139278o().m139185B(2147483647L, TimeUnit.MILLISECONDS).m139209v().execute();
            try {
                if (responseExecute.isSuccessful() && (i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"))) == 1) {
                    cloudResult.sendBroadcast = 1;
                    cloudResult.result = 0;
                    cloudResult.resultCode = i11;
                    if (responseExecute.body() != null) {
                        File file = new File(filePath);
                        if (file.exists()) {
                            file.delete();
                        }
                        C38239s0.m157769d(C38239s0.m157779n(file)).mo157239X(C38239s0.m157786u(responseExecute.body().byteStream()));
                    }
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: c */
    public String m134572c(SQLiteDatabase db2, String ssid) {
        if (db2 == null) {
            return "";
        }
        Cursor cursorQuery = NBSSQLiteInstrumentation.query(db2, "bookMark", null, "ssid='" + ssid + "'", null, null, null, null);
        int count = cursorQuery.getCount();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        cursorQuery.moveToFirst();
        int i11 = 0;
        while (!cursorQuery.isAfterLast()) {
            sb2.append("{");
            sb2.append("\"ssid\":\"" + ssid + "\",");
            sb2.append("\"title\":\"" + cursorQuery.getString(cursorQuery.getColumnIndex("title")) + "\",");
            sb2.append("\"page_type\":\"" + cursorQuery.getInt(cursorQuery.getColumnIndex("pageType")) + "\",");
            sb2.append("\"page_no\":\"" + cursorQuery.getInt(cursorQuery.getColumnIndex("pageNo")) + "\",");
            sb2.append("\"remark\":\"" + cursorQuery.getString(cursorQuery.getColumnIndex("remark")) + "\",");
            sb2.append("\"bmtype\":\"" + cursorQuery.getInt(cursorQuery.getColumnIndex("bmType")) + "\",");
            sb2.append("\"font_type\":\"" + cursorQuery.getString(cursorQuery.getColumnIndex("fontType")) + "\",");
            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("fontNo"));
            if (i11 == count - 1) {
                sb2.append("\"font_no\":\"" + i12 + "\"}");
            } else {
                sb2.append("\"font_no\":\"" + i12 + "\"},");
            }
            i11++;
            cursorQuery.moveToNext();
        }
        sb2.append("]");
        cursorQuery.close();
        return sb2.toString();
    }

    /* renamed from: d */
    public String m134573d(String filePath) throws IOException {
        String str;
        FileInputStream fileInputStream;
        String str2 = "";
        try {
            fileInputStream = new FileInputStream(filePath);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            str = new String(bArr, C33715o.f129071g);
        } catch (Exception e11) {
            e = e11;
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            str2 = str;
            e.printStackTrace();
            str = str2;
            return m134574e(str);
        }
        return m134574e(str);
    }

    /* renamed from: e */
    public String m134574e(String content) {
        return new Security().MakeAuthCodeV1(content);
    }

    /* renamed from: g */
    public int m134576g(String url, String content) {
        return m134575f(url + "&file_md5=" + new Security().MakeAuthCodeV1(content));
    }

    /* renamed from: i */
    public CloudResult m134578i(String queryUrl) {
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(queryUrl).m139277n().execute();
            try {
                if (responseExecute.isSuccessful()) {
                    int i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"));
                    cloudResult.result = 0;
                    cloudResult.resultCode = i11;
                    cloudResult.sendBroadcast = 1;
                    if (i11 == 1 && responseExecute.body() != null) {
                        cloudResult.content = C38239s0.m157770e(responseExecute.body().source()).mo157137F(StandardCharsets.UTF_8);
                    }
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: j */
    public CloudResult m134579j(String queryUrl) {
        int i11;
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(queryUrl).m139277n().execute();
            try {
                if (responseExecute.isSuccessful() && (i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"))) == 1) {
                    cloudResult.result = 0;
                    cloudResult.resultCode = i11;
                    cloudResult.share_status = Integer.parseInt(responseExecute.header("share_status", "0"));
                    cloudResult.sendBroadcast = 1;
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: k */
    public CloudResult m134580k(String queryUrl) {
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(queryUrl).m139277n().execute();
            try {
                if (responseExecute.isSuccessful()) {
                    int i11 = Integer.parseInt(responseExecute.header("Result-Code", "-1"));
                    cloudResult.result = 0;
                    cloudResult.resultCode = i11;
                    cloudResult.sendBroadcast = 1;
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: l */
    public CloudResult m134581l(String downloadUrl) {
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(downloadUrl).m139277n().execute();
            try {
                if (responseExecute.isSuccessful()) {
                    int i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"));
                    cloudResult.result = 0;
                    cloudResult.sendBroadcast = 1;
                    if (i11 == 1 && responseExecute.body() != null) {
                        cloudResult.resultCode = i11;
                        cloudResult.content = responseExecute.body().string();
                        cloudResult.newRevision = Integer.parseInt(responseExecute.header("Svr-Revision", "1"));
                    }
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: m */
    public CloudResult m134582m(String downloadUrl, String filePath) {
        int i11;
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(downloadUrl).m139277n().execute();
            try {
                if (responseExecute.isSuccessful() && (i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"))) == 1) {
                    cloudResult.result = 0;
                    cloudResult.resultCode = i11;
                    cloudResult.sendBroadcast = 1;
                    cloudResult.newRevision = Integer.parseInt(responseExecute.header("Svr-Revision", "1"));
                    if (responseExecute.body() != null) {
                        File file = new File(filePath);
                        if (file.exists()) {
                            file.delete();
                        }
                        InterfaceC38192e1 interfaceC38192e1M157779n = C38239s0.m157779n(file);
                        try {
                            C38239s0.m157769d(interfaceC38192e1M157779n).mo157239X(responseExecute.body().source());
                            if (interfaceC38192e1M157779n != null) {
                                interfaceC38192e1M157779n.close();
                            }
                        } finally {
                        }
                    }
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: n */
    public CloudResult m134583n(String uploadUrl, String content, String tempFileName) {
        CloudResult cloudResult = new CloudResult();
        try {
            Response responseExecute = C35095f.m139230l(uploadUrl).m139280q(new MultipartBody.Builder(f127407g).setType(MultipartBody.FORM).addFormDataPart("uploadedfile", tempFileName, new C35096g(content.getBytes(StandardCharsets.UTF_8), C39262e.m159743e(C39260c.m159710c(tempFileName)))).build()).m139278o().m139189F(2147483647L, TimeUnit.MILLISECONDS).m139209v().execute();
            try {
                if (responseExecute.isSuccessful()) {
                    int i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"));
                    int i12 = Integer.parseInt(responseExecute.header("New-Revision", "0"));
                    if (i11 == 1 && i12 > 0) {
                        cloudResult.result = 0;
                        cloudResult.resultCode = i11;
                        cloudResult.newRevision = i12;
                    }
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: o */
    public CloudResult m134584o(String uploadUrl, String filePath) {
        CloudResult cloudResult = new CloudResult();
        try {
            File file = new File(filePath);
            Response responseExecute = C35095f.m139230l(uploadUrl).m139280q(new MultipartBody.Builder(f127407g).setType(MultipartBody.FORM).addFormDataPart("uploadedfile", file.getName(), new C35096g(file, C39262e.m159743e(C39260c.m159709b(file)))).build()).m139277n().execute();
            try {
                if (responseExecute.isSuccessful()) {
                    int i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"));
                    int i12 = Integer.parseInt(responseExecute.header("New-Revision", "0"));
                    if (i11 == 1 && i12 > 0) {
                        cloudResult.result = 0;
                        cloudResult.resultCode = i11;
                        cloudResult.newRevision = i12;
                    }
                }
                responseExecute.close();
                return cloudResult;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return cloudResult;
        }
    }

    /* renamed from: f */
    public int m134575f(String queryUrl) {
        try {
            Response responseExecute = C35095f.m139230l(queryUrl).m139277n().execute();
            try {
                if (responseExecute.isSuccessful()) {
                    int i11 = Integer.parseInt(responseExecute.header("Result-Code", "0"));
                    responseExecute.close();
                    return i11;
                }
                responseExecute.close();
                return 0;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: h */
    public int m134577h(String url, String filePath) throws IOException {
        return m134575f(url + "&file_md5=" + m134573d(filePath));
    }
}
