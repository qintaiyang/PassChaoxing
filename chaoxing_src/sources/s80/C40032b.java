package s80;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C40032b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$a */
    public static final class a implements InterfaceC39540i<ResponseBody, Boolean> {

        /* renamed from: a */
        public static final a f145943a = new a();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean mo19124b(ResponseBody responseBody) throws IOException {
            return Boolean.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$b */
    public static final class b implements InterfaceC39540i<ResponseBody, Byte> {

        /* renamed from: a */
        public static final b f145944a = new b();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte mo19124b(ResponseBody responseBody) throws IOException {
            return Byte.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$c */
    public static final class c implements InterfaceC39540i<ResponseBody, Character> {

        /* renamed from: a */
        public static final c f145945a = new c();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character mo19124b(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            if (strString.length() == 1) {
                return Character.valueOf(strString.charAt(0));
            }
            throw new IOException("Expected body of length 1 for Character conversion but was " + strString.length());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$d */
    public static final class d implements InterfaceC39540i<ResponseBody, Double> {

        /* renamed from: a */
        public static final d f145946a = new d();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double mo19124b(ResponseBody responseBody) throws IOException {
            return Double.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$e */
    public static final class e implements InterfaceC39540i<ResponseBody, Float> {

        /* renamed from: a */
        public static final e f145947a = new e();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float mo19124b(ResponseBody responseBody) throws IOException {
            return Float.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$f */
    public static final class f implements InterfaceC39540i<ResponseBody, Integer> {

        /* renamed from: a */
        public static final f f145948a = new f();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer mo19124b(ResponseBody responseBody) throws IOException {
            return Integer.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$g */
    public static final class g implements InterfaceC39540i<ResponseBody, Long> {

        /* renamed from: a */
        public static final g f145949a = new g();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long mo19124b(ResponseBody responseBody) throws IOException {
            return Long.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$h */
    public static final class h implements InterfaceC39540i<ResponseBody, Short> {

        /* renamed from: a */
        public static final h f145950a = new h();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Short mo19124b(ResponseBody responseBody) throws IOException {
            return Short.valueOf(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: s80.b$i */
    public static final class i implements InterfaceC39540i<ResponseBody, String> {

        /* renamed from: a */
        public static final i f145951a = new i();

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String mo19124b(ResponseBody responseBody) throws IOException {
            return responseBody.string();
        }
    }
}
