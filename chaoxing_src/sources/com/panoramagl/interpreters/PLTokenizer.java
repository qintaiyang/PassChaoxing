package com.panoramagl.interpreters;

import com.panoramagl.PLObjectBase;
import com.panoramagl.enumerations.PLTokenType;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLTokenizer extends PLObjectBase implements PLITokenizer {
    private List<PLIToken> mTokens;
    private List<PLTokenData> mTokensData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PLTokenData {
        public Pattern regex;
        public PLTokenType type;

        public void finalize() throws Throwable {
            this.type = null;
            this.regex = null;
            super.finalize();
        }

        public static PLTokenData PLTokenDataMake(PLTokenType pLTokenType, Pattern pattern) {
            return new PLTokenData(pLTokenType, pattern);
        }

        public PLTokenData(PLTokenType pLTokenType, Pattern pattern) {
            this.type = pLTokenType;
            this.regex = pattern;
        }
    }

    @Override // com.panoramagl.interpreters.PLITokenizer
    public void addToken(PLTokenType pLTokenType, String str) {
        this.mTokensData.add(PLTokenData.PLTokenDataMake(pLTokenType, Pattern.compile("^(" + str + ")")));
    }

    public void finalize() throws Throwable {
        this.mTokens.clear();
        this.mTokens = null;
        this.mTokensData.clear();
        this.mTokensData = null;
        super.finalize();
    }

    @Override // com.panoramagl.interpreters.PLITokenizer
    public List<PLIToken> getTokens() {
        return this.mTokens;
    }

    public List<PLTokenData> getTokensData() {
        return this.mTokensData;
    }

    @Override // com.panoramagl.PLObjectBase
    public void initializeValues() {
        this.mTokens = new ArrayList();
        this.mTokensData = new ArrayList();
    }

    @Override // com.panoramagl.interpreters.PLITokenizer
    public void tokenize(String str) {
        String strTrim = str.trim();
        this.mTokens.clear();
        while (!strTrim.equals("")) {
            int size = this.mTokensData.size();
            boolean z11 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                PLTokenData pLTokenData = this.mTokensData.get(i11);
                Matcher matcher = pLTokenData.regex.matcher(strTrim);
                if (matcher.find()) {
                    String strTrim2 = matcher.group().trim();
                    String strTrim3 = matcher.replaceFirst("").trim();
                    this.mTokens.add(new PLToken(pLTokenData.type, strTrim2));
                    z11 = true;
                    strTrim = strTrim3;
                    break;
                }
                i11++;
            }
            if (!z11) {
                throw new RuntimeException("Unexpected character in input: " + strTrim);
            }
        }
    }
}
