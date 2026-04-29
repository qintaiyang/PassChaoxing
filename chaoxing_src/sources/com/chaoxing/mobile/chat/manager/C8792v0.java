package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import bw.C3029b;
import com.chaoxing.mobile.common.C10880b;
import com.hyphenate.util.PathUtil;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8792v0 extends C10880b {
    /* renamed from: a */
    public final long m34170a(File fileDir) {
        long length = 0;
        if (fileDir == null) {
            return 0L;
        }
        File[] fileArrListFiles = fileDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                length += file.length();
            }
        }
        return length;
    }

    public C8792v0(Context mContext) {
        super(mContext);
    }

    /* renamed from: b */
    public final void m34171b(File fileDir) {
        File[] fileArrListFiles = fileDir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    m34171b(file);
                } else {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: c */
    public void m34172c() {
        m34171b(PathUtil.getInstance().getImagePath());
    }

    /* renamed from: d */
    public void m34173d() {
        m34171b(PathUtil.getInstance().getVoicePath());
    }

    /* renamed from: e */
    public void m34174e() {
        m34171b(C3029b.m4691j().m4686e(C3029b.f3314i));
    }

    /* renamed from: f */
    public void m34175f() {
        m34171b(C3029b.m4691j().m4686e("voice"));
    }

    /* renamed from: g */
    public long m34176g() {
        return m34170a(PathUtil.getInstance().getImagePath());
    }

    /* renamed from: h */
    public long m34177h() {
        return m34170a(PathUtil.getInstance().getVoicePath());
    }

    /* renamed from: i */
    public long m34178i() {
        return m34170a(C3029b.m4691j().m4686e(C3029b.f3314i));
    }

    /* renamed from: j */
    public long m34179j() {
        return m34170a(C3029b.m4691j().m4686e("voice"));
    }
}
