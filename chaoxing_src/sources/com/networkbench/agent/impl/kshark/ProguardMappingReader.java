package com.networkbench.agent.impl.kshark;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import kotlin.C35487h2;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35493b;
import kotlin.text.C36665e;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ProguardMappingReader {
    private static final String ARROW_SYMBOL = "->";
    private static final String COLON_SYMBOL = ":";

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String HASH_SYMBOL = "#";
    private static final String OPENING_PAREN_SYMBOL = "(";
    private static final String SPACE_SYMBOL = " ";
    private final InputStream proguardMappingInputStream;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void parseClassField(String str, String str2, ProguardMapping proguardMapping) {
        int i11;
        int iM150107J3;
        int iM150107J32 = C36680l0.m150107J3(str, " ", 0, false, 6, null);
        if (iM150107J32 == -1 || (iM150107J3 = C36680l0.m150107J3(str, ARROW_SYMBOL, (i11 = iM150107J32 + 1), false, 4, null)) == -1) {
            return;
        }
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(i11, iM150107J3);
        C35645f0.m144268h(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string = C36680l0.m150164b6(strSubstring).toString();
        String strSubstring2 = str.substring(iM150107J3 + 2);
        C35645f0.m144268h(strSubstring2, "(this as java.lang.String).substring(startIndex)");
        if (strSubstring2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        proguardMapping.addMapping(str2 + '.' + C36680l0.m150164b6(strSubstring2).toString(), string);
    }

    private final String parseClassMapping(String str, ProguardMapping proguardMapping) {
        int i11;
        int iM150107J3;
        int iM150107J32 = C36680l0.m150107J3(str, ARROW_SYMBOL, 0, false, 6, null);
        if (iM150107J32 == -1 || (iM150107J3 = C36680l0.m150107J3(str, ":", (i11 = iM150107J32 + 2), false, 4, null)) == -1) {
            return null;
        }
        if (str == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(0, iM150107J32);
        C35645f0.m144268h(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string = C36680l0.m150164b6(strSubstring).toString();
        String strSubstring2 = str.substring(i11, iM150107J3);
        C35645f0.m144268h(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string2 = C36680l0.m150164b6(strSubstring2).toString();
        proguardMapping.addMapping(string2, string);
        return string2;
    }

    public ProguardMappingReader(@NotNull InputStream proguardMappingInputStream) {
        C35645f0.m144277q(proguardMappingInputStream, "proguardMappingInputStream");
        this.proguardMappingInputStream = proguardMappingInputStream;
    }

    @NotNull
    public final ProguardMapping readProguardMapping() throws IOException, ParseException {
        String string;
        ProguardMapping proguardMapping = new ProguardMapping();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.proguardMappingInputStream, C36665e.f136435b), 8192);
        String classMapping = null;
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null || (string = C36680l0.m150164b6(line).toString()) == null) {
                    break;
                }
                if (string.length() != 0 && !C36670g0.m149884J2(string, "#", false, 2, null)) {
                    if (C36670g0.m149919b2(string, ":", false, 2, null)) {
                        classMapping = parseClassMapping(string, proguardMapping);
                    } else if (classMapping != null && !C36680l0.m150209n3(string, OPENING_PAREN_SYMBOL, false, 2, null)) {
                        parseClassField(string, classMapping, proguardMapping);
                    }
                }
            } finally {
            }
        }
        C35487h2 c35487h2 = C35487h2.f133515a;
        C35493b.m143717a(bufferedReader, null);
        return proguardMapping;
    }
}
