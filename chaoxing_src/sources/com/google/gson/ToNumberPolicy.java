package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;
import p052bx.C3031a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum ToNumberPolicy implements InterfaceC26947q {
    DOUBLE { // from class: com.google.gson.ToNumberPolicy.1
        @Override // com.google.gson.InterfaceC26947q
        public Double readNumber(C3031a c3031a) throws IOException {
            return Double.valueOf(c3031a.mo4730p0());
        }
    },
    LAZILY_PARSED_NUMBER { // from class: com.google.gson.ToNumberPolicy.2
        @Override // com.google.gson.InterfaceC26947q
        public Number readNumber(C3031a c3031a) throws IOException {
            return new LazilyParsedNumber(c3031a.mo4739w0());
        }
    },
    LONG_OR_DOUBLE { // from class: com.google.gson.ToNumberPolicy.3
        @Override // com.google.gson.InterfaceC26947q
        public Number readNumber(C3031a c3031a) throws JsonParseException, IOException, NumberFormatException {
            String strMo4739w0 = c3031a.mo4739w0();
            try {
                try {
                    return Long.valueOf(Long.parseLong(strMo4739w0));
                } catch (NumberFormatException e11) {
                    throw new JsonParseException("Cannot parse " + strMo4739w0 + "; at path " + c3031a.mo4719f0(), e11);
                }
            } catch (NumberFormatException unused) {
                Double dValueOf = Double.valueOf(strMo4739w0);
                if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                    if (!c3031a.m4725l0()) {
                        throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c3031a.mo4719f0());
                    }
                }
                return dValueOf;
            }
        }
    },
    BIG_DECIMAL { // from class: com.google.gson.ToNumberPolicy.4
        @Override // com.google.gson.InterfaceC26947q
        public BigDecimal readNumber(C3031a c3031a) throws IOException {
            String strMo4739w0 = c3031a.mo4739w0();
            try {
                return new BigDecimal(strMo4739w0);
            } catch (NumberFormatException e11) {
                throw new JsonParseException("Cannot parse " + strMo4739w0 + "; at path " + c3031a.mo4719f0(), e11);
            }
        }
    }
}
