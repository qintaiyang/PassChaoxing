package com.chaoxing.aicommon.utils.gson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DoubleTypeAdapter extends TypeAdapter<Double> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Double mo18837e(C3031a in2) throws IOException {
        Double dValueOf = Double.valueOf(0.0d);
        try {
            JsonToken jsonTokenMo4741y0 = in2.mo4741y0();
            if (jsonTokenMo4741y0 == JsonToken.NULL) {
                in2.mo4736u0();
                return null;
            }
            if (jsonTokenMo4741y0 != JsonToken.NUMBER && jsonTokenMo4741y0 != JsonToken.STRING) {
                in2.mo4717I0();
                return dValueOf;
            }
            try {
                String strMo4739w0 = in2.mo4739w0();
                if (strMo4739w0 != null) {
                    strMo4739w0 = strMo4739w0.trim();
                }
                if (strMo4739w0 != null && strMo4739w0.length() > 0) {
                    return Double.valueOf(new BigDecimal(strMo4739w0).doubleValue());
                }
            } catch (Exception unused) {
            }
            return dValueOf;
        } catch (EOFException unused2) {
            in2.mo4717I0();
            return dValueOf;
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c out, Double value) throws IOException {
        out.mo4747C0(value);
    }
}
