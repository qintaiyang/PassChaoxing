package com.panoramagl.interpreters;

import com.panoramagl.enumerations.PLTokenType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLCommandTokenizer extends PLTokenizer {
    @Override // com.panoramagl.interpreters.PLTokenizer, com.panoramagl.PLObjectBase
    public void initializeValues() {
        super.initializeValues();
        addToken(PLTokenType.PLTokenTypeFunction, "load|BLEND|lookAtAndZoom|lookAt|zoom|fov|null");
        addToken(PLTokenType.PLTokenTypeString, "'[^\"'\n\r]*'");
        addToken(PLTokenType.PLTokenTypeOpenBracket, "\\(");
        addToken(PLTokenType.PLTokenTypeParameterSeparator, ",");
        addToken(PLTokenType.PLTokenTypeCloseBracket, "\\)");
        addToken(PLTokenType.PLTokenTypePlusOrMinus, "\\+|-");
        addToken(PLTokenType.PLTokenTypeMultOrDivide, "\\*|/");
        addToken(PLTokenType.PLTokenTypeBoolean, "true|false");
        addToken(PLTokenType.PLTokenTypeNumber, "[0-9]+(.[0-9]+)?");
        addToken(PLTokenType.PLTokenTypeConst, "[A-Z][A-Z0-9_]*");
        addToken(PLTokenType.PLTokenTypeVariable, "[a-zA-Z][a-zA-Z0-9_]*");
        addToken(PLTokenType.PLTokenTypeEOS, ";");
    }
}
