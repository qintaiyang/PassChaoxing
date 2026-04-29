package com.fanzhou.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26118x {

    /* renamed from: d */
    public static final int f100242d = 0;

    /* renamed from: e */
    public static final int f100243e = 1;

    /* renamed from: f */
    public static final String f100244f = "appSkin";

    /* renamed from: i */
    public static final String f100247i = "_n";

    /* renamed from: a */
    public View f100249a = null;

    /* renamed from: b */
    public WindowManager f100250b;

    /* renamed from: c */
    public Activity f100251c;

    /* renamed from: g */
    public static List<a> f100245g = new LinkedList();

    /* renamed from: h */
    public static HashMap<String, HashMap<String, Integer>> f100246h = new HashMap<>();

    /* renamed from: j */
    public static int f100248j = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.util.x$a */
    public interface a {
        /* renamed from: O1 */
        void m106883O1();
    }

    /* renamed from: c */
    public static int m106877c() {
        return f100248j;
    }

    /* renamed from: e */
    public static int m106879e(Context context, int resIds, int mode) throws Resources.NotFoundException {
        if (mode == 0) {
            return resIds;
        }
        String resourceEntryName = context.getResources().getResourceEntryName(resIds);
        String resourceTypeName = context.getResources().getResourceTypeName(resIds);
        HashMap<String, Integer> map = f100246h.get(resourceTypeName);
        if (map == null) {
            map = new HashMap<>();
        }
        Integer num = map.get(resourceEntryName + "_n");
        if (num != null && num.intValue() != 0) {
            return num.intValue();
        }
        try {
            int identifier = context.getResources().getIdentifier(resourceEntryName + "_n", resourceTypeName, context.getPackageName());
            map.put(resourceEntryName + "_n", Integer.valueOf(identifier));
            f100246h.put(resourceTypeName, map);
            return identifier;
        } catch (Resources.NotFoundException e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    /* renamed from: f */
    public static void m106880f(a listener) {
        if (f100245g.contains(listener)) {
            return;
        }
        f100245g.add(listener);
    }

    /* renamed from: g */
    public static void m106881g(int status) {
        if (f100248j != status) {
            f100248j = status;
            if (f100245g.size() > 0) {
                Iterator<a> it = f100245g.iterator();
                while (it.hasNext()) {
                    it.next().m106883O1();
                }
            }
        }
    }

    /* renamed from: h */
    public static void m106882h(a listener) {
        if (f100245g.contains(listener)) {
            f100245g.remove(listener);
        }
    }

    /* renamed from: a */
    public static int m106875a(Context context, int resId) {
        return context.getResources().getColor(m106878d(context, resId));
    }

    /* renamed from: b */
    public static int m106876b(Context context, int resId, int mode) {
        return context.getResources().getColor(m106879e(context, resId, mode));
    }

    /* renamed from: d */
    public static int m106878d(Context context, int dayResId) throws Resources.NotFoundException {
        if (m106877c() == 0) {
            return dayResId;
        }
        String resourceEntryName = context.getResources().getResourceEntryName(dayResId);
        String resourceTypeName = context.getResources().getResourceTypeName(dayResId);
        HashMap<String, Integer> map = f100246h.get(resourceTypeName);
        if (map == null) {
            map = new HashMap<>();
        }
        Integer num = map.get(resourceEntryName + "_n");
        if (num != null && num.intValue() != 0) {
            return num.intValue();
        }
        try {
            int identifier = context.getResources().getIdentifier(resourceEntryName + "_n", resourceTypeName, context.getPackageName());
            map.put(resourceEntryName + "_n", Integer.valueOf(identifier));
            f100246h.put(resourceTypeName, map);
            return identifier;
        } catch (Resources.NotFoundException e11) {
            e11.printStackTrace();
            return 0;
        }
    }
}
