package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.vivo.push.model.InsideNotificationItem;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31793l implements BaseNotifyDataAdapter {

    /* renamed from: e */
    private static int f121662e;

    /* renamed from: f */
    private static int f121663f;

    /* renamed from: a */
    private Resources f121664a;

    /* renamed from: b */
    private String f121665b;

    /* renamed from: c */
    private String f121666c;

    /* renamed from: d */
    private String f121667d;

    /* renamed from: a */
    private static boolean m128105a(int i11) {
        return (i11 == -1 || i11 == 0) ? false : true;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getNotifyMode(InsideNotificationItem insideNotificationItem) {
        return 2;
    }

    /* renamed from: a */
    private static boolean m128106a(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        C31802u.m128151d("DefaultNotifyDataAdapter", "systemVersion is not suit ");
        return false;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultNotifyIcon() {
        if (m128105a(f121662e)) {
            return f121662e;
        }
        String str = this.f121667d;
        int iM128104a = !m128106a(str) ? -1 : m128104a(str, "_notifyicon");
        f121662e = iM128104a;
        if (m128105a(iM128104a)) {
            return f121662e;
        }
        for (String strSubstring = this.f121666c; !TextUtils.isEmpty(strSubstring); strSubstring = strSubstring.substring(0, strSubstring.length() - 1)) {
            int identifier = this.f121664a.getIdentifier("vivo_push_rom" + strSubstring + "_notifyicon", "drawable", this.f121665b);
            if (identifier > 0) {
                return identifier;
            }
        }
        return this.f121664a.getIdentifier("vivo_push_notifyicon", "drawable", this.f121665b);
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultSmallIconId() {
        if (m128105a(f121663f)) {
            return f121663f;
        }
        String str = this.f121667d;
        int iM128104a = !m128106a(str) ? -1 : m128104a(str, "_icon");
        f121663f = iM128104a;
        if (m128105a(iM128104a)) {
            return f121663f;
        }
        for (String strSubstring = this.f121666c; !TextUtils.isEmpty(strSubstring); strSubstring = strSubstring.substring(0, strSubstring.length() - 1)) {
            int identifier = this.f121664a.getIdentifier("vivo_push_rom" + strSubstring + "_icon", "drawable", this.f121665b);
            if (identifier > 0) {
                return identifier;
            }
        }
        return this.f121664a.getIdentifier("vivo_push_icon", "drawable", this.f121665b);
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final void init(Context context) {
        this.f121665b = context.getPackageName();
        this.f121664a = context.getResources();
        this.f121666c = C31795n.m128107a();
        this.f121667d = Build.VERSION.RELEASE;
    }

    /* renamed from: a */
    private int m128104a(String str, String str2) throws NumberFormatException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length > 0) {
                str = strArrSplit[0];
            }
            try {
                for (int i11 = Integer.parseInt(str); i11 > 0; i11--) {
                    String str3 = "vivo_push_ard" + i11 + str2;
                    C31802u.m128148c("DefaultNotifyDataAdapter", "get notify icon : ".concat(String.valueOf(str3)));
                    int identifier = this.f121664a.getIdentifier(str3, "drawable", this.f121665b);
                    if (identifier > 0) {
                        C31802u.m128148c("DefaultNotifyDataAdapter", "find notify icon : ".concat(String.valueOf(str3)));
                        return identifier;
                    }
                }
            } catch (Exception e11) {
                C31802u.m128136a("DefaultNotifyDataAdapter", e11);
            }
        }
        return -1;
    }
}
