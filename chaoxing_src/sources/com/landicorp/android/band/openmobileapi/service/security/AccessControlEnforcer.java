package com.landicorp.android.band.openmobileapi.service.security;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.landicorp.android.band.openmobileapi.service.Channel;
import com.landicorp.android.band.openmobileapi.service.ISmartcardServiceCallback;
import com.landicorp.android.band.openmobileapi.service.Terminal;
import com.landicorp.android.band.openmobileapi.service.security.ChannelAccess;
import com.landicorp.android.band.openmobileapi.service.security.ara.AraController;
import com.landicorp.android.band.openmobileapi.service.security.arf.ArfController;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.MissingResourceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AccessControlEnforcer {
    private AccessRuleCache mAccessRuleCache;
    private Terminal mTerminal;
    private PackageManager mPackageManager = null;
    private AraController mAraController = null;
    private boolean mUseAra = true;
    private ArfController mArfController = null;
    private boolean mUseArf = false;
    private boolean mRulesRead = false;
    private ChannelAccess mInitialChannelAccess = new ChannelAccess();
    private boolean mFullAccess = false;
    private boolean initialized = false;
    protected boolean[] mNfcEventFlags = null;
    private final String ACCESS_CONTROL_ENFORCER = "Access Control Enforcer: ";

    public static byte[] getAppCertHash(Certificate certificate) throws NoSuchAlgorithmException, CertificateEncodingException {
        MessageDigest messageDigest;
        int i11 = 0;
        while (true) {
            if (i11 >= 10) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA");
                break;
            } catch (Exception unused) {
                i11++;
            }
        }
        if (messageDigest != null) {
            return messageDigest.digest(certificate.getEncoded());
        }
        throw new SecurityException("Hash can not be computed");
    }

    private synchronized boolean[] internal_isNFCEventAllowed(byte[] bArr, String[] strArr) {
        Certificate[] aPPCerts;
        this.mNfcEventFlags = new boolean[strArr.length];
        int i11 = 0;
        for (String str : strArr) {
            try {
                aPPCerts = getAPPCerts(str);
            } catch (Exception e11) {
                Log.w("SmartcardService", " Access Rules for NFC: " + e11.getLocalizedMessage());
                this.mNfcEventFlags[i11] = false;
            }
            if (aPPCerts == null || aPPCerts.length == 0) {
                throw new SecurityException("Application certificates are invalid or do not exist.");
            }
            this.mNfcEventFlags[i11] = getAccessRule(bArr, aPPCerts).getNFCEventAccess() == ChannelAccess.ACCESS.ALLOWED;
            i11++;
        }
        return this.mNfcEventFlags;
    }

    @SuppressLint({"NewApi"})
    private synchronized ChannelAccess internal_setUpChannelAccess(byte[] bArr, String str) {
        Certificate[] aPPCerts;
        if (str != null) {
            if (!str.isEmpty()) {
                try {
                    aPPCerts = getAPPCerts(str);
                    if (aPPCerts == null || aPPCerts.length == 0) {
                        throw new SecurityException("Application certificates are invalid or do not exist.");
                    }
                } catch (Exception e11) {
                    throw new SecurityException(e11.getMessage());
                }
            }
        }
        throw new SecurityException("package names must be specified");
        return getAccessRule(bArr, aPPCerts);
    }

    private void readSecurityProfile() {
        this.mUseArf = false;
        this.mUseAra = false;
        this.mFullAccess = false;
        Log.i("SmartcardService", "Allowed ACE mode: ara=" + this.mUseAra + " arf=" + this.mUseArf + " fullaccess=" + this.mFullAccess);
    }

    public synchronized void checkCommand(Channel channel, byte[] bArr) {
        try {
            ChannelAccess channelAccess = channel.getChannelAccess();
            if (channelAccess == null) {
                throw new SecurityException("Access Control Enforcer: Channel access not set");
            }
            String reason = channelAccess.getReason();
            if (reason.length() == 0) {
                reason = "Command not allowed!";
            }
            ChannelAccess.ACCESS access = channelAccess.getAccess();
            ChannelAccess.ACCESS access2 = ChannelAccess.ACCESS.ALLOWED;
            if (access != access2) {
                throw new SecurityException("Access Control Enforcer: " + reason);
            }
            if (!channelAccess.isUseApduFilter()) {
                if (channelAccess.getApduAccess() != access2) {
                    throw new SecurityException("Access Control Enforcer: APDU access NOT allowed");
                }
                return;
            }
            ApduFilter[] apduFilter = channelAccess.getApduFilter();
            if (apduFilter == null || apduFilter.length == 0) {
                throw new SecurityException("Access Control Enforcer: Access Rule not available: " + reason);
            }
            for (ApduFilter apduFilter2 : apduFilter) {
                if (CommandApdu.compareHeaders(bArr, apduFilter2.getMask(), apduFilter2.getApdu())) {
                    return;
                }
            }
            throw new SecurityException("Access Control Enforcer: Access Rule does not match: " + reason);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean initialize(boolean z11, ISmartcardServiceCallback iSmartcardServiceCallback) {
        boolean z12;
        boolean z13;
        ArfController arfController;
        try {
            String localizedMessage = "";
            ChannelAccess channelAccess = this.mInitialChannelAccess;
            ChannelAccess.ACCESS access = ChannelAccess.ACCESS.ALLOWED;
            channelAccess.setApduAccess(access);
            this.mInitialChannelAccess.setNFCEventAccess(access);
            this.mInitialChannelAccess.setAccess(access, "");
            readSecurityProfile();
            if (!this.mTerminal.getName().startsWith("SIM")) {
                this.mFullAccess = true;
            }
            if (this.mUseAra && this.mAraController == null) {
                this.mAraController = new AraController(this);
            }
            z12 = false;
            if (this.mUseAra) {
                try {
                    this.mAraController.initialize(z11, iSmartcardServiceCallback);
                    Log.i("SmartcardService", "ARA applet is used for:" + this.mTerminal.getName());
                    this.mUseArf = false;
                    this.mFullAccess = false;
                } catch (Exception e11) {
                    this.mUseAra = false;
                    localizedMessage = e11.getLocalizedMessage();
                    if (e11 instanceof MissingResourceException) {
                        if (!this.mTerminal.getName().startsWith("SIM")) {
                            throw new MissingResourceException(e11.getMessage(), "", "");
                        }
                        Log.w("SmartcardService", "Got MissingResourceException: Does the UICC support logical channel?");
                        Log.w("SmartcardService", "Full message: " + e11.getMessage());
                    } else if (this.mAraController.isNoSuchElement()) {
                        Log.i("SmartcardService", "No ARA applet found in: " + this.mTerminal.getName());
                    } else {
                        Log.i("SmartcardService", "AccessControlEnforcer - Problem accessing ARA, Access DENIED. " + e11.getLocalizedMessage());
                        this.mUseArf = false;
                        this.mFullAccess = false;
                        z13 = false;
                    }
                }
                z13 = true;
            } else {
                z13 = true;
            }
            if (this.mUseArf && !this.mTerminal.getName().startsWith("SIM")) {
                Log.i("SmartcardService", "Disable ARF for terminal: " + this.mTerminal.getName() + " (ARF is only available for UICC)");
                this.mUseArf = false;
            }
            if (this.mUseArf && this.mArfController == null) {
                this.mArfController = new ArfController(this);
            }
            if (!this.mUseArf || (arfController = this.mArfController) == null) {
                z12 = z13;
            } else {
                try {
                    arfController.initialize(iSmartcardServiceCallback);
                    Log.i("SmartcardService", "ARF rules are used for:" + this.mTerminal.getName());
                    this.mFullAccess = false;
                    z12 = z13;
                } catch (Exception e12) {
                    this.mUseArf = false;
                    localizedMessage = e12.getLocalizedMessage();
                    Log.e("SmartcardService", e12.getMessage());
                }
            }
            if (this.mFullAccess) {
                ChannelAccess channelAccess2 = this.mInitialChannelAccess;
                ChannelAccess.ACCESS access2 = ChannelAccess.ACCESS.ALLOWED;
                channelAccess2.setApduAccess(access2);
                this.mInitialChannelAccess.setNFCEventAccess(access2);
                this.mInitialChannelAccess.setAccess(access2, "");
                Log.i("SmartcardService", "Full access granted for:" + this.mTerminal.getName());
            }
            if (!this.mUseArf && !this.mUseAra && !this.mFullAccess) {
                ChannelAccess channelAccess3 = this.mInitialChannelAccess;
                ChannelAccess.ACCESS access3 = ChannelAccess.ACCESS.DENIED;
                channelAccess3.setApduAccess(access3);
                this.mInitialChannelAccess.setNFCEventAccess(access3);
                this.mInitialChannelAccess.setAccess(access3, localizedMessage);
                Log.i("SmartcardService", "Deny any access to:" + this.mTerminal.getName());
            }
            this.mRulesRead = z12;
            this.initialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
        return z12;
    }

    public synchronized boolean[] isNFCEventAllowed(byte[] bArr, String[] strArr) {
        try {
            if (!this.mUseAra && !this.mUseArf) {
                int length = strArr.length;
                boolean[] zArr = new boolean[length];
                for (int i11 = 0; i11 < length; i11++) {
                    zArr[i11] = this.mFullAccess;
                }
                return zArr;
            }
            return internal_isNFCEventAllowed(bArr, strArr);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void reset() {
        Log.i("SmartcardService", "Reset the ACE for terminal:" + this.mTerminal.getName());
        this.mAraController = null;
        this.mArfController = null;
    }

    public static Certificate decodeCertificate(byte[] bArr) throws CertificateException {
        return CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(bArr));
    }

    public void dump(PrintWriter printWriter, String str) {
        printWriter.println(String.valueOf(str) + "SmartcardService" + Constants.COLON_SEPARATOR);
        StringBuilder sb2 = new StringBuilder(String.valueOf(str));
        sb2.append("  ");
        String string = sb2.toString();
        printWriter.println(String.valueOf(string) + "mUseArf: " + this.mUseArf);
        printWriter.println(String.valueOf(string) + "mUseAra: " + this.mUseAra);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string));
        sb3.append("mInitialChannelAccess:");
        printWriter.println(sb3.toString());
        printWriter.println(String.valueOf(string) + "  " + this.mInitialChannelAccess.toString());
        printWriter.println();
        AccessRuleCache accessRuleCache = this.mAccessRuleCache;
        if (accessRuleCache != null) {
            accessRuleCache.dump(printWriter, string);
        }
    }

    public Certificate[] getAPPCerts(String str) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException, SecurityException, CertificateException {
        if (str == null || str.length() == 0) {
            throw new SecurityException("Package Name not defined");
        }
        try {
            PackageInfo packageInfo = this.mPackageManager.getPackageInfo(str, 64);
            if (packageInfo == null) {
                throw new SecurityException("Package does not exist");
            }
            ArrayList arrayList = new ArrayList();
            for (Signature signature : packageInfo.signatures) {
                arrayList.add(decodeCertificate(signature.toByteArray()));
            }
            return (Certificate[]) arrayList.toArray(new Certificate[arrayList.size()]);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new SecurityException("Package does not exist");
        }
    }

    public ChannelAccess getAccessRule(byte[] bArr, Certificate[] certificateArr) throws SecurityException, CertificateEncodingException {
        ChannelAccess channelAccessFindAccessRule = this.mRulesRead ? this.mAccessRuleCache.findAccessRule(bArr, certificateArr) : null;
        if (channelAccessFindAccessRule != null) {
            return channelAccessFindAccessRule;
        }
        ChannelAccess channelAccess = new ChannelAccess();
        ChannelAccess.ACCESS access = ChannelAccess.ACCESS.DENIED;
        channelAccess.setAccess(access, "no access rule found!");
        channelAccess.setApduAccess(access);
        channelAccess.setNFCEventAccess(access);
        return channelAccess;
    }

    public AccessRuleCache getAccessRuleCache() {
        return this.mAccessRuleCache;
    }

    public PackageManager getPackageManager() {
        return this.mPackageManager;
    }

    public Terminal getTerminal() {
        return this.mTerminal;
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setPackageManager(PackageManager packageManager) {
        this.mPackageManager = packageManager;
    }

    public ChannelAccess setUpChannelAccess(byte[] bArr, String str) {
        ChannelAccess channelAccessInternal_setUpChannelAccess;
        if (this.mInitialChannelAccess.getAccess() == ChannelAccess.ACCESS.DENIED) {
            throw new SecurityException("Access Control Enforcer: access denied: " + this.mInitialChannelAccess.getReason());
        }
        if (this.mUseAra || this.mUseArf) {
            try {
                channelAccessInternal_setUpChannelAccess = internal_setUpChannelAccess(bArr, str);
            } catch (Exception e11) {
                if (e11 instanceof MissingResourceException) {
                    throw new MissingResourceException("Access Control Enforcer: " + e11.getMessage(), "", "");
                }
                throw new SecurityException("Access Control Enforcer: access denied: " + e11.getMessage());
            }
        } else {
            channelAccessInternal_setUpChannelAccess = null;
        }
        if (channelAccessInternal_setUpChannelAccess == null || (channelAccessInternal_setUpChannelAccess.getApduAccess() != ChannelAccess.ACCESS.ALLOWED && !channelAccessInternal_setUpChannelAccess.isUseApduFilter())) {
            if (!this.mFullAccess) {
                throw new SecurityException("Access Control Enforcer: no APDU access allowed!");
            }
            channelAccessInternal_setUpChannelAccess = this.mInitialChannelAccess;
        }
        channelAccessInternal_setUpChannelAccess.setPackageName(str);
        return channelAccessInternal_setUpChannelAccess.m170484clone();
    }

    public AccessControlEnforcer(Terminal terminal) {
        this.mAccessRuleCache = null;
        this.mTerminal = null;
        this.mTerminal = terminal;
        this.mAccessRuleCache = new AccessRuleCache();
    }

    public static byte[] getDefaultAccessControlAid() {
        return AraController.getAraMAid();
    }
}
