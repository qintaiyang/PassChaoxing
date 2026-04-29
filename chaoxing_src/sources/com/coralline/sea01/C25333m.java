package com.coralline.sea01;

import android.content.res.AssetManager;
import java.io.InputStream;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25333m implements InterfaceC25336n {

    /* renamed from: a */
    public final AssetManager f96425a;

    /* renamed from: b */
    public final List<String> f96426b;

    /* renamed from: c */
    public final String f96427c;

    /* renamed from: d */
    public final String f96428d;

    /* renamed from: e */
    public String f96429e;

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: a */
    public String mo103563a() {
        return this.f96429e;
    }

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: b */
    public boolean mo103565b() throws Throwable {
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpen = this.f96425a.open(this.f96428d);
                try {
                    inputStreamOpen.close();
                    for (String str : this.f96426b) {
                        if (str.endsWith(".so")) {
                            str = this.f96427c + "/" + str;
                        }
                        InputStream inputStreamOpen2 = this.f96425a.open(str);
                        try {
                            inputStreamOpen2.close();
                        } catch (Exception e11) {
                            e = e11;
                            inputStream = inputStreamOpen2;
                            this.f96429e = "assets extension is invalid : " + e.getLocalizedMessage();
                            if (inputStream == null) {
                                return false;
                            }
                            try {
                                inputStream.close();
                                return false;
                            } catch (Exception e12) {
                                StringBuilder sbM103473a = C25291a.m103473a("assets extension is invalid : ");
                                sbM103473a.append(e12.getLocalizedMessage());
                                this.f96429e = sbM103473a.toString();
                                return false;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStreamOpen2;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e13) {
                                    StringBuilder sbM103473a2 = C25291a.m103473a("assets extension is invalid : ");
                                    sbM103473a2.append(e13.getLocalizedMessage());
                                    this.f96429e = sbM103473a2.toString();
                                }
                            }
                            throw th;
                        }
                    }
                    return true;
                } catch (Exception e14) {
                    e = e14;
                    inputStream = inputStreamOpen;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = inputStreamOpen;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e15) {
            e = e15;
        }
    }

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: a */
    public byte[] mo103564a(String str) {
        if (!this.f96426b.contains(str)) {
            this.f96429e = "unexpected file " + str;
        }
        if (str.endsWith(".so")) {
            str = this.f96427c + "/" + str;
        }
        C25291a.m103473a("readFile abi = ").append(this.f96427c);
        return m103566b(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] m103566b(String str) throws Throwable {
        InputStream inputStreamOpen;
        Throwable th2;
        StringBuilder sb2;
        int iAvailable;
        byte[] bArr;
        try {
            inputStreamOpen = this.f96425a.open(str);
            try {
                try {
                    iAvailable = inputStreamOpen.available();
                    bArr = new byte[iAvailable];
                } catch (Exception e11) {
                    e = e11;
                    this.f96429e = "open assest file " + str + " error : " + e.getMessage();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Exception e12) {
                            e = e12;
                            sb2 = new StringBuilder();
                            sb2.append("open assest file ");
                            sb2.append(str);
                            sb2.append(" error : ");
                            sb2.append(e.getMessage());
                            this.f96429e = sb2.toString();
                            return null;
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Exception e13) {
                        this.f96429e = "open assest file " + str + " error : " + e13.getMessage();
                    }
                }
                throw th2;
            }
        } catch (Exception e14) {
            e = e14;
            inputStreamOpen = null;
        } catch (Throwable th4) {
            inputStreamOpen = null;
            th2 = th4;
            if (inputStreamOpen != null) {
            }
            throw th2;
        }
        if (iAvailable == inputStreamOpen.read(bArr)) {
            try {
                inputStreamOpen.close();
                return bArr;
            } catch (Exception e15) {
                this.f96429e = "open assest file " + str + " error : " + e15.getMessage();
                return bArr;
            }
        }
        try {
            inputStreamOpen.close();
        } catch (Exception e16) {
            e = e16;
            sb2 = new StringBuilder();
            sb2.append("open assest file ");
            sb2.append(str);
            sb2.append(" error : ");
            sb2.append(e.getMessage());
            this.f96429e = sb2.toString();
            return null;
        }
        return null;
    }

    @Override // com.coralline.sea01.InterfaceC25336n
    /* renamed from: c */
    public String mo103567c() throws Throwable {
        byte[] bArrM103566b = m103566b(this.f96428d);
        if (bArrM103566b != null) {
            return new String(bArrM103566b);
        }
        return null;
    }

    public C25333m(AssetManager assetManager, String str, String str2, List<String> list) {
        this.f96425a = assetManager;
        this.f96427c = str2;
        this.f96428d = str;
        this.f96426b = list;
    }
}
