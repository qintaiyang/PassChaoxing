package org.scilab.forge.jlatexmath;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class InvalidDelimiterException extends JMathTeXException {
    private static final long serialVersionUID = 212553180078002724L;

    public InvalidDelimiterException(String str) {
        super("The symbol with the name '" + str + "' is not defined as a delimiter (del='true') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }

    public InvalidDelimiterException(char c11, String str) {
        super("The character '" + c11 + "' is mapped to a symbol with the name '" + str + "', but that symbol is not defined as a delimiter (del='true') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }
}
