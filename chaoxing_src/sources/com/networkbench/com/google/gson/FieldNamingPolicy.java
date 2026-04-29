package com.networkbench.com.google.gson;

import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum FieldNamingPolicy implements FieldNamingStrategy {
    IDENTITY { // from class: com.networkbench.com.google.gson.FieldNamingPolicy.1
        @Override // com.networkbench.com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE { // from class: com.networkbench.com.google.gson.FieldNamingPolicy.2
        @Override // com.networkbench.com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.upperCaseFirstLetter(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES { // from class: com.networkbench.com.google.gson.FieldNamingPolicy.3
        @Override // com.networkbench.com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.upperCaseFirstLetter(FieldNamingPolicy.separateCamelCase(field.getName(), " "));
        }
    },
    LOWER_CASE_WITH_UNDERSCORES { // from class: com.networkbench.com.google.gson.FieldNamingPolicy.4
        @Override // com.networkbench.com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), "_").toLowerCase();
        }
    },
    LOWER_CASE_WITH_DASHES { // from class: com.networkbench.com.google.gson.FieldNamingPolicy.5
        @Override // com.networkbench.com.google.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), Constants.ACCEPT_TIME_SEPARATOR_SERVER).toLowerCase();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static String separateCamelCase(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(str2);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String upperCaseFirstLetter(String str) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        char cCharAt = str.charAt(0);
        while (i11 < str.length() - 1 && !Character.isLetter(cCharAt)) {
            sb2.append(cCharAt);
            i11++;
            cCharAt = str.charAt(i11);
        }
        if (i11 == str.length()) {
            return sb2.toString();
        }
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        sb2.append(modifyString(Character.toUpperCase(cCharAt), str, i11 + 1));
        return sb2.toString();
    }

    private static String modifyString(char c11, String str, int i11) {
        if (i11 < str.length()) {
            return c11 + str.substring(i11);
        }
        return String.valueOf(c11);
    }
}
