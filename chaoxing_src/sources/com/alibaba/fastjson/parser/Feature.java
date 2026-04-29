package com.alibaba.fastjson.parser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum Feature {
    AutoCloseSource,
    AllowComment,
    AllowUnQuotedFieldNames,
    AllowSingleQuotes,
    InternFieldNames,
    AllowISO8601DateFormat,
    AllowArbitraryCommas,
    UseBigDecimal,
    IgnoreNotMatch,
    SortFeidFastMatch,
    DisableASM,
    DisableCircularReferenceDetect,
    InitStringFieldAsEmpty,
    SupportArrayToBean,
    OrderedField,
    DisableSpecialKeyDetect,
    UseObjectArray,
    SupportNonPublicField,
    IgnoreAutoType,
    DisableFieldSmartMatch,
    SupportAutoType,
    NonStringKeyAsString,
    CustomMapDeserializer,
    ErrorOnEnumNotMatch,
    TrimStringFieldValue,
    SupportClassForName,
    ErrorOnNotSupportAutoType,
    UseNativeJavaObject;

    public final int mask = 1 << ordinal();

    /* renamed from: of */
    public static int m9835of(Feature[] featureArr) {
        if (featureArr == null) {
            return 0;
        }
        int i11 = 0;
        for (Feature feature : featureArr) {
            i11 |= feature.mask;
        }
        return i11;
    }

    public static int config(int i11, Feature feature, boolean z11) {
        return z11 ? i11 | feature.mask : i11 & (~feature.mask);
    }

    public static boolean isEnabled(int i11, Feature feature) {
        return (i11 & feature.mask) != 0;
    }

    public final int getMask() {
        return this.mask;
    }

    Feature() {
    }
}
