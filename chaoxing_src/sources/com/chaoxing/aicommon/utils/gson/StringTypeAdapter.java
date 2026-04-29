package com.chaoxing.aicommon.utils.gson;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StringTypeAdapter extends TypeAdapter<String> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public String mo18837e(C3031a in2) throws IOException {
        try {
            JsonToken jsonTokenMo4741y0 = in2.mo4741y0();
            if (jsonTokenMo4741y0 == JsonToken.NULL) {
                in2.mo4736u0();
                return null;
            }
            if (jsonTokenMo4741y0 == JsonToken.STRING || jsonTokenMo4741y0 == JsonToken.NUMBER) {
                return in2.mo4739w0();
            }
            if (jsonTokenMo4741y0 == JsonToken.BOOLEAN) {
                return String.valueOf(in2.mo4728o0());
            }
            if (jsonTokenMo4741y0 == JsonToken.BEGIN_OBJECT) {
                return m18851l(in2).toString();
            }
            if (jsonTokenMo4741y0 == JsonToken.BEGIN_ARRAY) {
                return m18850k(in2).toString();
            }
            in2.mo4717I0();
            return null;
        } catch (EOFException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public final boolean m18849j(String str) {
        return str != null && Pattern.compile("^-?\\d+$").matcher(str).matches();
    }

    /* renamed from: k */
    public final JSONArray m18850k(C3031a in2) {
        JSONArray jSONArray = new JSONArray();
        try {
            in2.mo4720g();
            while (in2.mo4723i0()) {
                try {
                    JsonToken jsonTokenMo4741y0 = in2.mo4741y0();
                    if (jsonTokenMo4741y0 == JsonToken.BEGIN_OBJECT) {
                        jSONArray.put(m18851l(in2));
                    } else if (jsonTokenMo4741y0 == JsonToken.BEGIN_ARRAY) {
                        jSONArray.put(m18850k(in2));
                    } else if (jsonTokenMo4741y0 == JsonToken.NULL) {
                        in2.mo4736u0();
                        jSONArray.put((Object) null);
                    } else if (jsonTokenMo4741y0 == JsonToken.NUMBER) {
                        try {
                            BigDecimal bigDecimal = new BigDecimal(in2.mo4739w0());
                            if (m18849j(bigDecimal.toPlainString())) {
                                jSONArray.put(bigDecimal.longValue());
                            } else {
                                jSONArray.put(bigDecimal.doubleValue());
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    } else if (jsonTokenMo4741y0 == JsonToken.STRING) {
                        jSONArray.put(in2.mo4739w0());
                    } else if (jsonTokenMo4741y0 == JsonToken.BOOLEAN) {
                        jSONArray.put(in2.mo4728o0());
                    } else {
                        in2.mo4717I0();
                    }
                } catch (EOFException unused) {
                    in2.mo4717I0();
                }
            }
            in2.mo4731q();
            return jSONArray;
        } catch (Exception e12) {
            e12.printStackTrace();
            throw new JsonParseException(e12);
        }
    }

    /* renamed from: l */
    public final JSONObject m18851l(C3031a in2) {
        JSONObject jSONObject = new JSONObject();
        try {
            in2.mo4721h();
            while (in2.mo4723i0()) {
                String strMo4734s0 = in2.mo4734s0();
                try {
                    JsonToken jsonTokenMo4741y0 = in2.mo4741y0();
                    if (jsonTokenMo4741y0 == JsonToken.NULL) {
                        in2.mo4736u0();
                        jSONObject.put(strMo4734s0, (Object) null);
                    } else if (jsonTokenMo4741y0 == JsonToken.NUMBER) {
                        try {
                            BigDecimal bigDecimal = new BigDecimal(in2.mo4739w0());
                            if (m18849j(bigDecimal.toPlainString())) {
                                jSONObject.put(strMo4734s0, bigDecimal.longValue());
                            } else {
                                jSONObject.put(strMo4734s0, bigDecimal.doubleValue());
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    } else if (jsonTokenMo4741y0 == JsonToken.STRING) {
                        jSONObject.put(strMo4734s0, in2.mo4739w0());
                    } else if (jsonTokenMo4741y0 == JsonToken.BOOLEAN) {
                        jSONObject.put(strMo4734s0, in2.mo4728o0());
                    } else if (jsonTokenMo4741y0 == JsonToken.BEGIN_OBJECT) {
                        jSONObject.put(strMo4734s0, m18851l(in2));
                    } else if (jsonTokenMo4741y0 == JsonToken.BEGIN_ARRAY) {
                        jSONObject.put(strMo4734s0, m18850k(in2));
                    } else {
                        in2.mo4717I0();
                    }
                } catch (EOFException unused) {
                    in2.mo4717I0();
                }
            }
            in2.mo4737v();
            return jSONObject;
        } catch (Exception e12) {
            e12.printStackTrace();
            throw new JsonParseException(e12);
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c out, String value) throws IOException {
        out.mo4749D0(value);
    }
}
