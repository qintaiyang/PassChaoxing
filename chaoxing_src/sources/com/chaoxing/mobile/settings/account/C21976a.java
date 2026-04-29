package com.chaoxing.mobile.settings.account;

import ae.C0133a;
import android.content.Context;
import ax.C2815a;
import com.chaoxing.study.account.model.Account;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.account.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C21976a {

    /* renamed from: a */
    public static final String f81193a = "local_account";

    /* renamed from: b */
    public static final String f81194b = "account_list";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.account.a$a */
    public class a extends C2815a<List<LocalAccount>> {
    }

    /* renamed from: g */
    public static int m87741g(Context context, String[] puids) {
        if (puids == null || puids.length == 0) {
            return 0;
        }
        List<LocalAccount> listM87739e = m87739e(context);
        Iterator<LocalAccount> it = listM87739e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            LocalAccount next = it.next();
            int length = puids.length;
            int i12 = 0;
            while (true) {
                if (i12 < length) {
                    if (Objects.equals(next.getPuid(), puids[i12])) {
                        it.remove();
                        i11++;
                        break;
                    }
                    i12++;
                }
            }
        }
        if (i11 > 0) {
            m87743i(context, listM87739e);
        }
        return i11;
    }

    /* renamed from: b */
    public static LocalAccount m87736b(Account account, String switchInfo) {
        LocalAccount localAccount = new LocalAccount();
        localAccount.setPuid(account.getPuid());
        localAccount.setFid(account.getFid());
        String phone = account.getPhone();
        if (C33960f.m137127c(phone)) {
            phone = account.getStudentcode();
        }
        if (C33960f.m137127c(phone)) {
            phone = account.getUname();
        }
        localAccount.setAccount(phone);
        localAccount.setSwitchInfo(switchInfo);
        localAccount.setSchoolName(account.getSchoolname());
        String name = account.getName();
        if (C33960f.m137127c(name)) {
            name = account.getNick();
        }
        localAccount.setName(name);
        localAccount.setAvatar(account.getPic());
        return localAccount;
    }

    /* renamed from: e */
    public static List<LocalAccount> m87739e(Context context) {
        String string = SharedPreferencesC32779b.m133260k(context, f81193a).m133264h().getString(f81194b, null);
        if (string == null) {
            string = SharedPreferencesC32779b.m133260k(context, f81193a).getString(f81194b, null);
        }
        List<LocalAccount> list = C33960f.m137127c(string) ? null : (List) C0133a.m638c(string, new a().m2969g());
        return list == null ? new ArrayList() : list;
    }

    /* renamed from: f */
    public static void m87740f(Context context) {
        SharedPreferencesC32779b.m133260k(context, f81193a).m133264h().edit().remove(f81194b).apply();
        SharedPreferencesC32779b.m133260k(context, f81193a).edit().remove(f81194b).apply();
    }

    /* renamed from: i */
    public static void m87743i(Context context, List<LocalAccount> accountList) {
        SharedPreferencesC32779b.m133260k(context, f81193a).m133264h().edit().putString(f81194b, accountList != null ? C0133a.m642g(accountList) : null).apply();
        SharedPreferencesC32779b.m133260k(context, f81193a).edit().remove(f81194b).apply();
    }

    /* renamed from: a */
    public static void m87735a(Context context, LocalAccount newAccount) {
        List<LocalAccount> listM87739e = m87739e(context);
        int i11 = 0;
        while (true) {
            if (i11 < listM87739e.size()) {
                if (Objects.equals(listM87739e.get(i11).getPuid(), newAccount.getPuid())) {
                    listM87739e.set(i11, newAccount);
                    break;
                }
                i11++;
            } else {
                listM87739e.add(newAccount);
                break;
            }
        }
        newAccount.setTimestamp(System.currentTimeMillis());
        m87743i(context, listM87739e);
    }

    /* renamed from: c */
    public static int m87737c(Context context, LocalAccount account) {
        int i11;
        List<LocalAccount> listM87739e = m87739e(context);
        Iterator<LocalAccount> it = listM87739e.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Objects.equals(it.next().getPuid(), account.getPuid())) {
                    it.remove();
                    i11 = 1;
                    break;
                }
            } else {
                i11 = 0;
                break;
            }
        }
        m87743i(context, listM87739e);
        return i11;
    }

    /* renamed from: d */
    public static LocalAccount m87738d(Context context, String puid) {
        for (LocalAccount localAccount : m87739e(context)) {
            if (Objects.equals(localAccount.getPuid(), puid)) {
                return localAccount;
            }
        }
        return null;
    }

    /* renamed from: h */
    public static void m87742h(Context context, LocalAccount delAccount) {
        List<LocalAccount> listM87739e = m87739e(context);
        Iterator<LocalAccount> it = listM87739e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (Objects.equals(it.next().getPuid(), delAccount.getPuid())) {
                it.remove();
                break;
            }
        }
        m87743i(context, listM87739e);
    }
}
