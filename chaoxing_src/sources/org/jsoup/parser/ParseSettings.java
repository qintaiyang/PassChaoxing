package org.jsoup.parser;

import javax.annotation.Nullable;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ParseSettings {
    public static final ParseSettings htmlDefault = new ParseSettings(false, false);
    public static final ParseSettings preserveCase = new ParseSettings(true, true);
    private final boolean preserveAttributeCase;
    private final boolean preserveTagCase;

    public ParseSettings(boolean z11, boolean z12) {
        this.preserveTagCase = z11;
        this.preserveAttributeCase = z12;
    }

    @Nullable
    public Attributes normalizeAttributes(@Nullable Attributes attributes) {
        if (attributes != null && !this.preserveAttributeCase) {
            attributes.normalize();
        }
        return attributes;
    }

    public boolean preserveAttributeCase() {
        return this.preserveAttributeCase;
    }

    public boolean preserveTagCase() {
        return this.preserveTagCase;
    }

    public static String normalName(String str) {
        return Normalizer.lowerCase(str.trim());
    }

    public String normalizeAttribute(String str) {
        String strTrim = str.trim();
        if (!this.preserveAttributeCase) {
            return Normalizer.lowerCase(strTrim);
        }
        return strTrim;
    }

    public String normalizeTag(String str) {
        String strTrim = str.trim();
        if (!this.preserveTagCase) {
            return Normalizer.lowerCase(strTrim);
        }
        return strTrim;
    }

    public ParseSettings(ParseSettings parseSettings) {
        this(parseSettings.preserveTagCase, parseSettings.preserveAttributeCase);
    }
}
