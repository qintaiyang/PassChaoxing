package org.apache.commons.httpclient.auth;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AuthSchemeBase implements AuthScheme {
    private String challenge;

    public boolean equals(Object obj) {
        return obj instanceof AuthSchemeBase ? this.challenge.equals(((AuthSchemeBase) obj).challenge) : super.equals(obj);
    }

    public int hashCode() {
        return this.challenge.hashCode();
    }

    public String toString() {
        return this.challenge;
    }

    public AuthSchemeBase(String str) throws MalformedChallengeException {
        this.challenge = null;
        if (str != null) {
            this.challenge = str;
            return;
        }
        throw new IllegalArgumentException("Challenge may not be null");
    }
}
