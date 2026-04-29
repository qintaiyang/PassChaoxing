package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.filter.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30729d {

    /* renamed from: b */
    private static final String f117697b = "Ă";

    /* renamed from: c */
    private MessageDigest f117699c;

    /* renamed from: e */
    private boolean f117701e;

    /* renamed from: a */
    private final String f117698a = "MD5";

    /* renamed from: d */
    private Set<Object> f117700d = new HashSet();

    /* renamed from: a */
    public boolean m125075a(String str) {
        return this.f117701e ? this.f117700d.contains(m125073c(str)) : this.f117700d.contains(str);
    }

    /* renamed from: c */
    private Integer m125073c(String str) {
        try {
            this.f117699c.update(str.getBytes());
            byte[] bArrDigest = this.f117699c.digest();
            return Integer.valueOf(((bArrDigest[0] & 255) << 24) + ((bArrDigest[1] & 255) << 16) + ((bArrDigest[2] & 255) << 8) + (bArrDigest[3] & 255));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public void m125076b(String str) {
        if (this.f117701e) {
            this.f117700d.add(m125073c(str));
        } else {
            this.f117700d.add(str);
        }
    }

    public String toString() {
        if (!this.f117701e) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : this.f117700d) {
                if (sb2.length() > 0) {
                    sb2.append(f117697b);
                }
                sb2.append(obj.toString());
            }
            return sb2.toString();
        }
        byte[] bArr = new byte[this.f117700d.size() * 4];
        Iterator<Object> it = this.f117700d.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            bArr[i11] = (byte) (((-16777216) & iIntValue) >> 24);
            bArr[i11 + 1] = (byte) ((16711680 & iIntValue) >> 16);
            int i12 = i11 + 3;
            bArr[i11 + 2] = (byte) ((65280 & iIntValue) >> 8);
            i11 += 4;
            bArr[i12] = (byte) (iIntValue & 255);
        }
        return new String(Base64.encode(bArr, 0));
    }

    public C30729d(boolean z11, String str) {
        this.f117701e = z11;
        try {
            this.f117699c = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        if (str != null) {
            int i11 = 0;
            if (z11) {
                try {
                    byte[] bArrDecode = Base64.decode(str.getBytes(), 0);
                    while (i11 < bArrDecode.length / 4) {
                        int i12 = i11 * 4;
                        this.f117700d.add(Integer.valueOf(((bArrDecode[i12] & 255) << 24) + ((bArrDecode[i12 + 1] & 255) << 16) + ((bArrDecode[i12 + 2] & 255) << 8) + (bArrDecode[i12 + 3] & 255)));
                        i11++;
                    }
                    return;
                } catch (IllegalArgumentException e12) {
                    e12.printStackTrace();
                    return;
                }
            }
            String[] strArrSplit = str.split(f117697b);
            int length = strArrSplit.length;
            while (i11 < length) {
                this.f117700d.add(strArrSplit[i11]);
                i11++;
            }
        }
    }

    /* renamed from: a */
    public void m125074a() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Object> it = this.f117700d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (sb2.length() > 0) {
                sb2.append(",");
            }
        }
        System.out.println(sb2.toString());
    }
}
