package com.landicorp.android.band.openmobileapi.service.security.arf;

import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.Terminal;
import com.landicorp.android.band.openmobileapi.service.security.AccessControlEnforcer;
import com.landicorp.android.band.openmobileapi.service.security.AccessRuleCache;
import com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15.PKCS15Handler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ArfController {
    private AccessRuleCache mAccessRuleCache;
    private AccessControlEnforcer mMaster;
    private PKCS15Handler mPkcs15Handler = null;
    private SecureElement mSecureElement = null;
    private Terminal mTerminal;

    public synchronized boolean initialize(ISmartcardServiceCallback iSmartcardServiceCallback) {
        try {
            if (this.mSecureElement == null) {
                this.mSecureElement = new SecureElement(this, this.mTerminal);
            }
            if (this.mPkcs15Handler == null) {
                this.mPkcs15Handler = new PKCS15Handler(this.mSecureElement);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.mPkcs15Handler.loadAccessControlRules(this.mTerminal.getName());
    }

    public AccessRuleCache getAccessRuleCache() {
        return this.mAccessRuleCache;
    }

    public ArfController(AccessControlEnforcer accessControlEnforcer) {
        this.mAccessRuleCache = null;
        this.mTerminal = null;
        this.mMaster = accessControlEnforcer;
        this.mAccessRuleCache = accessControlEnforcer.getAccessRuleCache();
        this.mTerminal = this.mMaster.getTerminal();
    }
}
