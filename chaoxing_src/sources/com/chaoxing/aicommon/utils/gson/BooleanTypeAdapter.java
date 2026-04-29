package com.chaoxing.aicommon.utils.gson;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.EOFException;
import java.io.IOException;
import p052bx.C3031a;
import p052bx.C3033c;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BooleanTypeAdapter extends TypeAdapter<Boolean> {
    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Boolean mo18837e(C3031a in2) throws IOException {
        boolean z11;
        try {
            JsonToken jsonTokenMo4741y0 = in2.mo4741y0();
            if (jsonTokenMo4741y0 == JsonToken.NULL) {
                in2.mo4736u0();
                return Boolean.FALSE;
            }
            if (jsonTokenMo4741y0 == JsonToken.BOOLEAN) {
                return Boolean.valueOf(in2.mo4728o0());
            }
            if (jsonTokenMo4741y0 == JsonToken.STRING) {
                try {
                    String strMo4739w0 = in2.mo4739w0();
                    if (strMo4739w0 != null) {
                        strMo4739w0 = strMo4739w0.trim();
                    }
                    if (strMo4739w0 != null && strMo4739w0.length() > 0) {
                        if (!strMo4739w0.equalsIgnoreCase(C40111a.f146200j) && !strMo4739w0.equals("1")) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        return Boolean.valueOf(z11);
                    }
                    return Boolean.FALSE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            }
            in2.mo4717I0();
            return Boolean.FALSE;
        } catch (EOFException unused2) {
            in2.mo4717I0();
            return Boolean.FALSE;
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c out, Boolean value) throws IOException {
        out.mo4746B0(value);
    }
}
