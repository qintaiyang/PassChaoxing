package com.landicorp.android.band.openmobileapi.service.security.arf.PKCS15;

import android.util.Log;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.Channel;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElement;
import com.landicorp.android.band.openmobileapi.service.security.arf.SecureElementException;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.security.AccessControlException;
import java.util.MissingResourceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PKCS15Handler {
    public static final byte[][] CONTAINER_AIDS;
    public static final byte[] GPAC_ARF_AID;
    public static final byte[] PKCS15_AID;
    public static final String TAG = "SmartcardServiceACEARF";
    private SecureElement mSEHandle;
    private boolean mSimAllianceAllowed;
    private boolean mSimIoAllowed;
    private String mSELabel = null;
    private Channel mArfChannel = null;
    private EFACMain mACMainObject = null;
    private EFACRules mACRulesObject = null;
    private byte[] mPkcs15Path = null;
    private byte[] mACMainPath = null;

    private void readAllowedSimMode() {
        this.mSimIoAllowed = true;
        this.mSimAllianceAllowed = true;
        Log.i("SmartcardServiceACEARF", "Allowed SIM mode: SimIo=" + this.mSimIoAllowed + " SimAlliance=" + this.mSimAllianceAllowed);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean selectACRulesContainer(byte[] bArr) throws PKCS15Exception, SecureElementException {
        byte[] bArrLookupAID;
        boolean z11 = false;
        if (bArr != null) {
            if (!this.mSimAllianceAllowed) {
                return false;
            }
            this.mSEHandle.setSeInterface((short) 0);
            Channel channelOpenLogicalArfChannel = this.mSEHandle.openLogicalArfChannel(bArr);
            this.mArfChannel = channelOpenLogicalArfChannel;
            if (channelOpenLogicalArfChannel == null) {
                Log.w("SmartcardServiceACEARF", "GPAC/PKCS#15 ADF not found!!");
                return false;
            }
            if (this.mPkcs15Path != null) {
                this.mACMainPath = null;
            }
            this.mPkcs15Path = null;
            return true;
        }
        this.mArfChannel = null;
        if (this.mSimAllianceAllowed) {
            this.mArfChannel = this.mSEHandle.openLogicalArfChannel(new byte[0]);
        }
        if (this.mArfChannel != null) {
            Log.i("SmartcardServiceACEARF", "Logical channels are used to access to PKC15");
            this.mSEHandle.setSeInterface((short) 0);
        } else {
            if (!this.mSimIoAllowed) {
                Log.i("SmartcardServiceACEARF", "SIM IO is not allowed: cannot access to ARF");
                if (z11 && this.mPkcs15Path == null) {
                    this.mACMainPath = null;
                    bArrLookupAID = new EFDIR(this.mSEHandle).lookupAID(PKCS15_AID);
                    this.mPkcs15Path = bArrLookupAID;
                    if (bArrLookupAID == null) {
                        Log.i("SmartcardServiceACEARF", "Cannot use ARF: cannot select PKCS#15 directory via EF Dir");
                        throw new PKCS15Exception("Cannot select PKCS#15 directory via EF Dir");
                    }
                }
                return z11;
            }
            Log.i("SmartcardServiceACEARF", "Fall back into ARF with SIM_IO");
            this.mSEHandle.setSeInterface((short) 1);
        }
        z11 = true;
        if (z11) {
            this.mACMainPath = null;
            bArrLookupAID = new EFDIR(this.mSEHandle).lookupAID(PKCS15_AID);
            this.mPkcs15Path = bArrLookupAID;
            if (bArrLookupAID == null) {
            }
        }
        return z11;
    }

    public synchronized boolean loadAccessControlRules(String str) {
        this.mSELabel = str;
        Log.v("SmartcardServiceACEARF", "- Loading " + this.mSELabel + " rules...");
        try {
            try {
                initACEntryPoint();
            } catch (Exception e11) {
                if (e11 instanceof MissingResourceException) {
                    throw ((MissingResourceException) e11);
                }
                Log.e("SmartcardServiceACEARF", String.valueOf(this.mSELabel) + " rules not correctly initialized! " + e11.getLocalizedMessage());
                throw new AccessControlException(e11.getLocalizedMessage());
            }
        } finally {
            if (this.mArfChannel != null) {
                this.mSEHandle.closeArfChannel();
            }
        }
        return updateACRules();
    }

    static {
        byte[] bArr = {ISO7816.INS_SEARCH_BINARY_A0, 0, 0, 0, 24, InterfaceC3877j.a.f7836i0, 80, 65, 67, 45, 49, 53};
        GPAC_ARF_AID = bArr;
        byte[] bArr2 = {ISO7816.INS_SEARCH_BINARY_A0, 0, 0, 0, ISO7816.SW1_63, 80, 75, 67, 83, 45, 49, 53};
        PKCS15_AID = bArr2;
        byte[][] bArr3 = new byte[3][];
        bArr3[0] = bArr2;
        bArr3[1] = bArr;
        CONTAINER_AIDS = bArr3;
    }

    private boolean updateACRules() throws Exception {
        try {
            byte[] bArrAnalyseFile = this.mACMainObject.analyseFile();
            if (bArrAnalyseFile == null) {
                Log.d("SmartcardServiceACEARF", "Refresh Tag has not been changed...");
                return false;
            }
            Log.d("SmartcardServiceACEARF", "Access Rules needs to be updated...");
            if (this.mACRulesObject == null) {
                this.mACRulesObject = new EFACRules(this.mSEHandle);
            }
            this.mSEHandle.clearAccessRuleCache();
            this.mACRulesObject.analyseFile(bArrAnalyseFile);
            return true;
        } catch (Exception e11) {
            this.mACMainObject = null;
            this.mSEHandle.resetAccessRules();
            throw e11;
        }
    }

    public PKCS15Handler(SecureElement secureElement) {
        this.mSEHandle = secureElement;
    }

    private void initACEntryPoint() throws PKCS15Exception, SecureElementException {
        readAllowedSimMode();
        int i11 = 0;
        while (true) {
            byte[][] bArr = CONTAINER_AIDS;
            if (i11 >= bArr.length) {
                return;
            }
            if (selectACRulesContainer(bArr[i11])) {
                byte[] bArrAnalyseFile = this.mACMainPath;
                if (bArrAnalyseFile == null) {
                    bArrAnalyseFile = new EFDODF(this.mSEHandle).analyseFile(new EFODF(this.mSEHandle).analyseFile(this.mPkcs15Path));
                    this.mACMainPath = bArrAnalyseFile;
                } else {
                    byte[] bArr2 = this.mPkcs15Path;
                    if (bArr2 != null) {
                        bArrAnalyseFile = new byte[bArr2.length + bArrAnalyseFile.length];
                        System.arraycopy(bArr2, 0, bArrAnalyseFile, 0, bArr2.length);
                        byte[] bArr3 = this.mACMainPath;
                        System.arraycopy(bArr3, 0, bArrAnalyseFile, this.mPkcs15Path.length, bArr3.length);
                    }
                }
                this.mACMainObject = new EFACMain(this.mSEHandle, bArrAnalyseFile);
                return;
            }
            i11++;
        }
    }
}
