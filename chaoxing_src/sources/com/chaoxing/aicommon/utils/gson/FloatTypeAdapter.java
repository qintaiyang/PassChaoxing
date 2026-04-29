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
public class FloatTypeAdapter extends TypeAdapter<Float> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Float mo18837e(C3031a in2) throws IOException {
        Float fValueOf = Float.valueOf(0.0f);
        try {
            JsonToken jsonTokenMo4741y0 = in2.mo4741y0();
            if (jsonTokenMo4741y0 == JsonToken.NULL) {
                in2.mo4736u0();
                return null;
            }
            if (jsonTokenMo4741y0 != JsonToken.NUMBER && jsonTokenMo4741y0 != JsonToken.STRING) {
                in2.mo4717I0();
                return fValueOf;
            }
            try {
                String strMo4739w0 = in2.mo4739w0();
                if (strMo4739w0 != null) {
                    strMo4739w0 = strMo4739w0.trim();
                }
                if (strMo4739w0 != null && strMo4739w0.length() > 0) {
                    return Float.valueOf(new BigDecimal(strMo4739w0).floatValue());
                }
            } catch (Exception unused) {
            }
            return fValueOf;
        } catch (EOFException unused2) {
            in2.mo4717I0();
            return fValueOf;
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c out, Float value) throws IOException {
        out.mo4747C0(value);
    }
}
