package com.ksyun.media.streamer.util;

import android.util.Log;
import com.ksyun.media.streamer.framework.CredtpModel;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.NoSuchPaddingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CredtpWrapper {

    /* renamed from: a */
    private static String f108054a = "CredtpWrapper";

    /* renamed from: b */
    private static CredtpWrapper f108055b;

    /* renamed from: c */
    private List<CredtpModel> f108056c = getContentList();

    /* renamed from: d */
    private Map<Integer, CredtpModel> f108057d = new HashMap();

    /* renamed from: e */
    private Map<Integer, String> f108058e = new HashMap();

    /* renamed from: a */
    public static CredtpWrapper m114499a() {
        if (f108055b == null) {
            synchronized (CredtpWrapper.class) {
                try {
                    if (f108055b == null) {
                        f108055b = new CredtpWrapper();
                    }
                } finally {
                }
            }
        }
        return f108055b;
    }

    private native List<CredtpModel> getContentList();

    static {
        LibraryLoader.load();
    }

    private CredtpWrapper() {
        int size = this.f108056c.size();
        if (this.f108056c != null) {
            for (int i11 = 0; i11 < size; i11++) {
                CredtpModel credtpModel = this.f108056c.get(i11);
                this.f108057d.put(Integer.valueOf(credtpModel.getType()), credtpModel);
            }
        }
    }

    /* renamed from: a */
    public String m114501a(int i11) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrM114523a = new byte[0];
        if (this.f108058e.containsKey(Integer.valueOf(i11))) {
            return this.f108058e.get(Integer.valueOf(i11));
        }
        if (this.f108057d.containsKey(Integer.valueOf(i11))) {
            CredtpModel credtpModel = this.f108057d.get(Integer.valueOf(i11));
            try {
                bArrM114523a = C28424b.m114523a(C28426d.m114527a(credtpModel.getBody().toCharArray()), credtpModel.getKey().getBytes("ISO-8859-1"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            String str = new String(bArrM114523a);
            m114500a(i11, str);
            return str;
        }
        Log.w(f108054a, "do not have the filter shader:" + String.valueOf(i11));
        return null;
    }

    /* renamed from: a */
    private void m114500a(int i11, String str) {
        this.f108058e.put(Integer.valueOf(i11), str);
    }
}
