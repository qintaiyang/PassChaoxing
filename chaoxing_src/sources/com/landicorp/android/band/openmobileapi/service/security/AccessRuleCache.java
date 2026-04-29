package com.landicorp.android.band.openmobileapi.service.security;

import android.util.Log;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AID_REF_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AR_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.Hash_REF_DO;
import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.REF_DO;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.security.AccessControlException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AccessRuleCache {
    private byte[] mRefreshTag = null;
    private Map<REF_DO, ChannelAccess> mRuleCache = new HashMap();

    private REF_DO searchForRulesWithSpecificAidButOtherHash(AID_REF_DO aid_ref_do) {
        if (aid_ref_do == null) {
            return null;
        }
        if (aid_ref_do.getTag() == 79 && (aid_ref_do.getAid() == null || aid_ref_do.getAid().length == 0)) {
            return null;
        }
        for (REF_DO ref_do : this.mRuleCache.keySet()) {
            if (aid_ref_do.equals(ref_do.getAidDo()) && ref_do.getHashDo() != null && ref_do.getHashDo().getHash() != null && ref_do.getHashDo().getHash().length > 0) {
                return ref_do;
            }
        }
        return null;
    }

    public void putWithMerge(REF_DO ref_do, AR_DO ar_do) {
        putWithMerge(ref_do, mapArDo2ChannelAccess(ar_do));
    }

    public void reset() {
        this.mRefreshTag = null;
        this.mRuleCache.clear();
    }

    public static REF_DO buildHashMapKey(byte[] bArr, byte[] bArr2) {
        return new REF_DO(getAidRefDo(bArr), new Hash_REF_DO(bArr2));
    }

    public static AID_REF_DO getAidRefDo(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? new AID_REF_DO(192) : new AID_REF_DO(79, bArr);
    }

    public static ChannelAccess mapArDo2ChannelAccess(AR_DO ar_do) {
        ChannelAccess channelAccess = new ChannelAccess();
        if (ar_do.getApduArDo() != null) {
            ChannelAccess.ACCESS access = ChannelAccess.ACCESS.ALLOWED;
            channelAccess.setAccess(access, "");
            channelAccess.setUseApduFilter(false);
            if (ar_do.getApduArDo().isApduAllowed()) {
                ArrayList<byte[]> apduHeaderList = ar_do.getApduArDo().getApduHeaderList();
                ArrayList<byte[]> filterMaskList = ar_do.getApduArDo().getFilterMaskList();
                if (apduHeaderList == null || filterMaskList == null || apduHeaderList.size() <= 0 || apduHeaderList.size() != filterMaskList.size()) {
                    channelAccess.setApduAccess(access);
                } else {
                    ApduFilter[] apduFilterArr = new ApduFilter[apduHeaderList.size()];
                    for (int i11 = 0; i11 < apduHeaderList.size(); i11++) {
                        apduFilterArr[i11] = new ApduFilter(apduHeaderList.get(i11), filterMaskList.get(i11));
                    }
                    channelAccess.setUseApduFilter(true);
                    channelAccess.setApduFilter(apduFilterArr);
                }
            } else {
                channelAccess.setApduAccess(ChannelAccess.ACCESS.DENIED);
            }
        } else {
            channelAccess.setAccess(ChannelAccess.ACCESS.DENIED, "No APDU access rule available.!");
        }
        if (ar_do.getNfcArDo() != null) {
            channelAccess.setNFCEventAccess(ar_do.getNfcArDo().isNfcAllowed() ? ChannelAccess.ACCESS.ALLOWED : ChannelAccess.ACCESS.DENIED);
            return channelAccess;
        }
        channelAccess.setNFCEventAccess(channelAccess.getApduAccess());
        return channelAccess;
    }

    private Object searchForRulesWithAllAidButOtherHash() {
        AID_REF_DO aid_ref_do = new AID_REF_DO(79);
        for (REF_DO ref_do : this.mRuleCache.keySet()) {
            if (aid_ref_do.equals(ref_do.getAidDo()) && ref_do.getHashDo() != null && ref_do.getHashDo().getHash() != null && ref_do.getHashDo().getHash().length > 0) {
                return ref_do;
            }
        }
        return null;
    }

    public void clearCache() {
        this.mRuleCache.clear();
    }

    public void dump(PrintWriter printWriter, String str) {
        printWriter.println(String.valueOf(str) + "SmartcardService" + Constants.COLON_SEPARATOR);
        StringBuilder sb2 = new StringBuilder(String.valueOf(str));
        sb2.append("  ");
        String string = sb2.toString();
        printWriter.print(String.valueOf(string) + "Current refresh tag is: ");
        byte[] bArr = this.mRefreshTag;
        int i11 = 0;
        if (bArr == null) {
            printWriter.print("<null>");
        } else {
            for (byte b11 : bArr) {
                printWriter.printf("%02X:", Byte.valueOf(b11));
            }
        }
        printWriter.println();
        printWriter.println(String.valueOf(string) + "rules dump:");
        String str2 = String.valueOf(string) + "  ";
        for (Map.Entry<REF_DO, ChannelAccess> entry : this.mRuleCache.entrySet()) {
            i11++;
            printWriter.print(String.valueOf(str2) + "rule " + i11 + ": ");
            printWriter.println(entry.getKey().toString());
            StringBuilder sb3 = new StringBuilder(String.valueOf(str2));
            sb3.append("  ->");
            printWriter.print(sb3.toString());
            printWriter.println(entry.getValue().toString());
        }
        printWriter.println();
    }

    public byte[] getRefreshTag() {
        return this.mRefreshTag;
    }

    public boolean isRefreshTagEqual(byte[] bArr) {
        byte[] bArr2;
        return (bArr == null || (bArr2 = this.mRefreshTag) == null || !Arrays.equals(bArr, bArr2)) ? false : true;
    }

    public void setRefreshTag(byte[] bArr) {
        this.mRefreshTag = bArr;
    }

    public ChannelAccess findAccessRule(byte[] bArr, Certificate[] certificateArr) throws AccessControlException {
        AID_REF_DO aidRefDo = getAidRefDo(bArr);
        for (Certificate certificate : certificateArr) {
            try {
                REF_DO ref_do = new REF_DO(aidRefDo, new Hash_REF_DO(AccessControlEnforcer.getAppCertHash(certificate)));
                if (this.mRuleCache.containsKey(ref_do)) {
                    return this.mRuleCache.get(ref_do);
                }
            } catch (CertificateEncodingException unused) {
                throw new AccessControlException("Problem with Application Certificate.");
            }
        }
        if (searchForRulesWithSpecificAidButOtherHash(aidRefDo) != null) {
            Log.v("SmartcardService", "Conflict Resolution Case A returning access rule 'NEVER'.");
            ChannelAccess channelAccess = new ChannelAccess();
            ChannelAccess.ACCESS access = ChannelAccess.ACCESS.DENIED;
            channelAccess.setApduAccess(access);
            channelAccess.setAccess(access, "AID has a specific access rule with a different hash. (Case A)");
            channelAccess.setNFCEventAccess(access);
            return channelAccess;
        }
        REF_DO ref_do2 = new REF_DO(getAidRefDo(bArr), new Hash_REF_DO());
        if (this.mRuleCache.containsKey(ref_do2)) {
            return this.mRuleCache.get(ref_do2);
        }
        AID_REF_DO aid_ref_do = new AID_REF_DO(79);
        for (Certificate certificate2 : certificateArr) {
            try {
                REF_DO ref_do3 = new REF_DO(aid_ref_do, new Hash_REF_DO(AccessControlEnforcer.getAppCertHash(certificate2)));
                if (this.mRuleCache.containsKey(ref_do3)) {
                    return this.mRuleCache.get(ref_do3);
                }
            } catch (CertificateEncodingException unused2) {
                throw new AccessControlException("Problem with Application Certificate.");
            }
        }
        if (searchForRulesWithAllAidButOtherHash() != null) {
            Log.v("SmartcardService", "Conflict Resolution Case C returning access rule 'NEVER'.");
            ChannelAccess channelAccess2 = new ChannelAccess();
            ChannelAccess.ACCESS access2 = ChannelAccess.ACCESS.DENIED;
            channelAccess2.setApduAccess(access2);
            channelAccess2.setAccess(access2, "An access rule with a different hash and all AIDs was found. (Case C)");
            channelAccess2.setNFCEventAccess(access2);
            return channelAccess2;
        }
        REF_DO ref_do4 = new REF_DO(new AID_REF_DO(79), new Hash_REF_DO());
        if (this.mRuleCache.containsKey(ref_do4)) {
            return this.mRuleCache.get(ref_do4);
        }
        return null;
    }

    public ChannelAccess put(REF_DO ref_do, AR_DO ar_do) {
        ChannelAccess channelAccessMapArDo2ChannelAccess = mapArDo2ChannelAccess(ar_do);
        this.mRuleCache.put(ref_do, channelAccessMapArDo2ChannelAccess);
        return channelAccessMapArDo2ChannelAccess;
    }

    public void putWithMerge(REF_DO ref_do, ChannelAccess channelAccess) {
        if (this.mRuleCache.containsKey(ref_do)) {
            ChannelAccess channelAccess2 = this.mRuleCache.get(ref_do);
            Log.v("SmartcardService", "Access Rule with " + ref_do.toString() + " already exists.");
            ChannelAccess.ACCESS nFCEventAccess = channelAccess.getNFCEventAccess();
            ChannelAccess.ACCESS access = ChannelAccess.ACCESS.DENIED;
            if (nFCEventAccess == access || channelAccess2.getNFCEventAccess() == ChannelAccess.ACCESS.UNDEFINED) {
                channelAccess2.setNFCEventAccess(channelAccess.getNFCEventAccess());
            }
            if (channelAccess.getApduAccess() == access || channelAccess2.getApduAccess() == ChannelAccess.ACCESS.UNDEFINED) {
                channelAccess2.setApduAccess(channelAccess.getApduAccess());
            }
            int i11 = 0;
            if (channelAccess2.getApduAccess() == ChannelAccess.ACCESS.ALLOWED) {
                if (channelAccess.isUseApduFilter()) {
                    channelAccess2.setUseApduFilter(true);
                    ApduFilter[] apduFilter = channelAccess2.getApduFilter();
                    ApduFilter[] apduFilter2 = channelAccess.getApduFilter();
                    if (apduFilter != null && apduFilter.length != 0) {
                        if (apduFilter2 != null && apduFilter2.length != 0) {
                            ApduFilter[] apduFilterArr = new ApduFilter[apduFilter.length + apduFilter2.length];
                            int length = apduFilter.length;
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < length) {
                                apduFilterArr[i13] = apduFilter[i12];
                                i12++;
                                i13++;
                            }
                            int length2 = apduFilter2.length;
                            while (i11 < length2) {
                                apduFilterArr[i13] = apduFilter2[i11];
                                i11++;
                                i13++;
                            }
                            channelAccess2.setApduFilter(apduFilterArr);
                        } else {
                            channelAccess2.setApduFilter(apduFilter);
                        }
                    } else {
                        channelAccess2.setApduFilter(apduFilter2);
                    }
                }
            } else {
                channelAccess2.setUseApduFilter(false);
                channelAccess2.setApduFilter(null);
            }
            Log.v("SmartcardService", "Merged Access Rule: " + channelAccess2.toString());
            return;
        }
        this.mRuleCache.put(ref_do, channelAccess);
    }
}
