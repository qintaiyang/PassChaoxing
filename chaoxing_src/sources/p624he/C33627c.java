package p624he;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.library.network.ServerException;
import de.C32535s;
import ee.C32807b;
import ge.InterfaceC33338a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.InterfaceC38226m;
import p878q9.C39260c;
import p878q9.C39262e;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: he.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33627c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: he.c$a */
    public class a extends RequestBody {

        /* renamed from: a */
        public final /* synthetic */ String f128459a;

        /* renamed from: b */
        public final /* synthetic */ Context f128460b;

        /* renamed from: c */
        public final /* synthetic */ Uri f128461c;

        public a(final String val$mimeType, final Context val$context, final Uri val$fileUri) {
            this.f128459a = val$mimeType;
            this.f128460b = val$context;
            this.f128461c = val$fileUri;
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return MediaType.parse(this.f128459a);
        }

        @Override // okhttp3.RequestBody
        public void writeTo(InterfaceC38226m sink) throws IOException {
            InputStream inputStreamOpenInputStream = this.f128460b.getContentResolver().openInputStream(this.f128461c);
            byte[] bArr = new byte[1048576];
            while (true) {
                int i11 = inputStreamOpenInputStream.read(bArr);
                if (i11 == 0) {
                    try {
                        inputStreamOpenInputStream.close();
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                sink.write(bArr, 0, i11);
            }
        }
    }

    /* renamed from: d */
    public static byte[] m135956d(@NonNull String url) throws Exception {
        return m135957e(url, null);
    }

    /* renamed from: g */
    public static String m135959g(@NonNull String url) throws Exception {
        return m135962j(url, null);
    }

    /* renamed from: h */
    public static String m135960h(@NonNull String url, @NonNull Map<String, String> queries) throws Exception {
        return m135961i(url, queries, null);
    }

    @Deprecated
    /* renamed from: k */
    public static String m135963k(@NonNull String url, @NonNull Map<String, String> fields, @NonNull Map<String, File> files) throws Exception {
        return m135964l(url, fields, files, null);
    }

    /* renamed from: m */
    public static String m135965m(@NonNull Context context, @NonNull String url, @NonNull Map<String, String> fields, @NonNull Map<String, Uri> files) throws Exception {
        return m135966n(context, url, fields, files, null);
    }

    /* renamed from: a */
    public static void m135953a(Map<String, String> fields) {
        if (fields == null || fields.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> it = fields.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (next.getKey() == null || next.getValue() == null) {
                it.remove();
            } else {
                linkedHashMap.put(next.getKey().trim(), next.getValue());
            }
        }
        fields.clear();
        fields.putAll(linkedHashMap);
    }

    /* renamed from: b */
    public static C39533e0<ResponseBody> m135954b(@NonNull String url) throws Exception {
        return ((InterfaceC33338a) C32535s.m132431c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).get(url).execute();
    }

    /* renamed from: c */
    public static C39533e0<ResponseBody> m135955c(@NonNull String url, @Nullable Interceptor... interceptors) throws Exception {
        return (interceptors == null || interceptors.length == 0) ? ((InterfaceC33338a) C32535s.m132431c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).get(url).execute() : ((InterfaceC33338a) C32535s.m132429a().m135166a(interceptors).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).get(url).execute();
    }

    /* renamed from: i */
    public static String m135961i(@NonNull String url, @NonNull Map<String, String> queries, Interceptor interceptor) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (queries != null) {
            linkedHashMap.putAll(queries);
            m135953a(linkedHashMap);
        }
        C39533e0<ResponseBody> c39533e0Execute = interceptor == null ? ((InterfaceC33338a) C32535s.m132431c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).m135149b(url, linkedHashMap).execute() : ((InterfaceC33338a) C32535s.m132429a().m135166a(interceptor).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).m135149b(url, linkedHashMap).execute();
        if (!c39533e0Execute.m160417g()) {
            throw new ServerException(c39533e0Execute.m160414b());
        }
        ResponseBody responseBodyM160413a = c39533e0Execute.m160413a();
        if (responseBodyM160413a != null) {
            return responseBodyM160413a.string();
        }
        return null;
    }

    /* renamed from: j */
    public static String m135962j(@NonNull String url, @Nullable Interceptor interceptor) throws Exception {
        C39533e0<ResponseBody> c39533e0Execute = interceptor == null ? ((InterfaceC33338a) C32535s.m132431c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).get(url).execute() : ((InterfaceC33338a) C32535s.m132429a().m135166a(interceptor).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).get(url).execute();
        if (!c39533e0Execute.m160417g()) {
            throw new ServerException(c39533e0Execute.m160414b());
        }
        ResponseBody responseBodyM160413a = c39533e0Execute.m160413a();
        if (responseBodyM160413a != null) {
            return responseBodyM160413a.string();
        }
        return null;
    }

    @Deprecated
    /* renamed from: l */
    public static String m135964l(@NonNull String url, @NonNull Map<String, String> fields, @NonNull Map<String, File> files, @Nullable Interceptor... interceptors) throws Exception {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);
        if (fields != null) {
            for (Map.Entry<String, String> entry : fields.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    builder.addFormDataPart(entry.getKey().trim(), entry.getValue());
                }
            }
        }
        if (files != null) {
            for (Map.Entry<String, File> entry2 : files.entrySet()) {
                if (entry2.getKey() != null && entry2.getValue() != null) {
                    builder.addFormDataPart(entry2.getKey().trim(), entry2.getValue().getName(), RequestBody.create(MediaType.parse(m135958f(entry2.getValue())), entry2.getValue()));
                }
            }
        }
        C39533e0<ResponseBody> c39533e0Execute = ((InterfaceC33338a) C32535s.m132429a().m135166a(interceptors).m135180o(C32807b.f126445i).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).m135148a(url, builder.build()).execute();
        if (!c39533e0Execute.m160417g()) {
            throw new ServerException(c39533e0Execute.m160414b());
        }
        ResponseBody responseBodyM160413a = c39533e0Execute.m160413a();
        if (responseBodyM160413a != null) {
            return responseBodyM160413a.string();
        }
        return null;
    }

    /* renamed from: n */
    public static String m135966n(@NonNull Context context, @NonNull String url, @NonNull Map<String, String> fields, @NonNull Map<String, Uri> files, @Nullable Interceptor... interceptors) throws Exception {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                builder.addFormDataPart(entry.getKey().trim(), entry.getValue());
            }
        }
        for (Map.Entry<String, Uri> entry2 : files.entrySet()) {
            if (entry2.getKey() != null && entry2.getValue() != null) {
                String key = entry2.getKey();
                builder.addFormDataPart(key, key, new a(C39262e.m159743e(C39260c.m159710c(key)) != null ? C39262e.m159743e(C39260c.m159710c(key)) : "application/octet-stream", context, entry2.getValue()));
            }
        }
        C39533e0<ResponseBody> c39533e0Execute = ((InterfaceC33338a) C32535s.m132429a().m135166a(interceptors).m135180o(C32807b.f126445i).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).m135148a(url, builder.build()).execute();
        if (!c39533e0Execute.m160417g()) {
            throw new ServerException(c39533e0Execute.m160414b());
        }
        ResponseBody responseBodyM160413a = c39533e0Execute.m160413a();
        if (responseBodyM160413a != null) {
            return responseBodyM160413a.string();
        }
        return null;
    }

    /* renamed from: e */
    public static byte[] m135957e(@NonNull String url, @Nullable Interceptor... interceptors) throws Exception {
        C39533e0<ResponseBody> c39533e0M135955c = m135955c(url, interceptors);
        if (c39533e0M135955c.m160417g()) {
            ResponseBody responseBodyM160413a = c39533e0M135955c.m160413a();
            if (responseBodyM160413a != null) {
                return responseBodyM160413a.bytes();
            }
            return null;
        }
        throw new ServerException(c39533e0M135955c.m160414b());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m135958f(File file) {
        String lowerCase;
        String name = file.getName();
        int iIndexOf = name.indexOf(46);
        char c11 = 1;
        if (iIndexOf != -1) {
            lowerCase = name.substring(iIndexOf + 1).trim().toLowerCase();
        } else {
            lowerCase = "";
        }
        if (lowerCase.length() > 0) {
            switch (lowerCase.hashCode()) {
                case 97669:
                    if (!lowerCase.equals("bmp")) {
                        c11 = 65535;
                        break;
                    } else {
                        c11 = 0;
                        break;
                    }
                case 102340:
                    if (!lowerCase.equals("gif")) {
                    }
                    break;
                case 105441:
                    if (lowerCase.equals("jpg")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case 111145:
                    if (lowerCase.equals("png")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case 3268712:
                    if (lowerCase.equals("jpeg")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case 3645340:
                    if (lowerCase.equals("webp")) {
                        c11 = 5;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    return "image/bmp";
                case 1:
                    return "image/gif";
                case 2:
                case 4:
                    return "image/jpeg";
                case 3:
                    return "image/png";
                case 5:
                    return "image/webp";
                default:
                    return "application/octet-stream";
            }
        }
        return "application/octet-stream";
    }
}
