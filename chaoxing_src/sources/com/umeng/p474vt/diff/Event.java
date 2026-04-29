package com.umeng.p474vt.diff;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.p474vt.diff.util.ClassLoadUtil;
import com.umeng.tunnel.UMChannelAgent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Event {
    private static final int MAX_PROPERTY_LENGTH = 128;

    public static void commit(Context context, View view, String str, Map<String, Object> map, Boolean bool) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!bool.booleanValue()) {
            if (view != null) {
                String strTextPropertyFromView = textPropertyFromView(view);
                if (!TextUtils.isEmpty(strTextPropertyFromView)) {
                    map.put(C31522V.VISUAL_TRACK_TEXT, strTextPropertyFromView);
                }
                map.put(C31522V.VISUAL_TRACK_PG, view.getContext().getClass().getName());
            } else {
                map.put(C31522V.VISUAL_TRACK_PG, context.getClass().getName());
            }
            map.put(C31522V.VISUAL_TRACK_STYLE, 1);
            map.put(C31522V.VISUAL_TRACK_UAPP_PG, getPageName());
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "release:事件名: " + str);
            if (map.containsKey(C31522V.VISUAL_TRACK_TEXT)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "release:事件名: " + str + "; 参数：" + ((String) map.get(C31522V.VISUAL_TRACK_TEXT)));
            }
            if (map.containsKey(C31522V.VISUAL_TRACK_PG)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "release:事件名: " + str + "; 页面：" + ((String) map.get(C31522V.VISUAL_TRACK_PG)));
            }
            if (map.containsKey(C31522V.VISUAL_TRACK_UAPP_PG)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "release:事件名: " + str + "; UApp页面路径：" + ((String) map.get(C31522V.VISUAL_TRACK_UAPP_PG)));
            }
            MobclickAgent.onEventObject(context, str, map);
            return;
        }
        if (UMChannelAgent.init()) {
            if (view != null) {
                String strTextPropertyFromView2 = textPropertyFromView(view);
                if (!TextUtils.isEmpty(strTextPropertyFromView2)) {
                    map.put(C31522V.VISUAL_TRACK_TEXT, strTextPropertyFromView2);
                }
                map.put(C31522V.VISUAL_TRACK_PG, view.getContext().getClass().getName());
            } else {
                map.put(C31522V.VISUAL_TRACK_PG, context.getClass().getName());
            }
            map.put(C31522V.VISUAL_TRACK_STYLE, 1);
            map.put(C31522V.VISUAL_TRACK_UAPP_PG, getPageName());
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "config:事件名: " + str);
            if (map.containsKey(C31522V.VISUAL_TRACK_TEXT)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "config:事件名: " + str + "; 参数：" + ((String) map.get(C31522V.VISUAL_TRACK_TEXT)));
            }
            if (map.containsKey(C31522V.VISUAL_TRACK_PG)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "config:事件名: " + str + "; 页面：" + ((String) map.get(C31522V.VISUAL_TRACK_PG)));
            }
            if (map.containsKey(C31522V.VISUAL_TRACK_UAPP_PG)) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "config:事件名: " + str + "; UApp页面路径：" + ((String) map.get(C31522V.VISUAL_TRACK_UAPP_PG)));
            }
            UMChannelAgent.onDebugEvent(context, str, map);
        }
    }

    public static String getPageName(View view) {
        String pageName = getPageName();
        if (pageName != null && !pageName.equals("") && !pageName.equals("VT")) {
            return pageName;
        }
        String activityName = getActivityName(view);
        return (activityName == null || activityName.equals("")) ? "VT" : activityName;
    }

    public static String getActivityName(View view) {
        Context context;
        if (view == null || (context = view.getContext()) == null) {
            return null;
        }
        if (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return context.getClass().getCanonicalName();
        }
        return null;
    }

    private static void reflectTrack(Context context, String str, Map<String, Object> map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method;
        try {
            Class<?> clsFindClass = ClassLoadUtil.findClass("com.umeng.analytics.MobclickAgent");
            if (clsFindClass == null || (method = clsFindClass.getMethod("onEvent", Context.class, String.class, Map.class)) == null) {
                return;
            }
            method.invoke(null, context, str, map);
        } catch (Exception unused) {
        }
    }

    private static String textPropertyFromView(View view) {
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            if (text != null) {
                return text.toString();
            }
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        boolean z11 = false;
        for (int i11 = 0; i11 < childCount && sb2.length() < 128; i11++) {
            String strTextPropertyFromView = textPropertyFromView(viewGroup.getChildAt(i11));
            if (strTextPropertyFromView != null && strTextPropertyFromView.length() > 0) {
                if (z11) {
                    sb2.append(", ");
                }
                sb2.append(strTextPropertyFromView);
                z11 = true;
            }
        }
        if (sb2.length() > 128) {
            return sb2.substring(0, 128);
        }
        if (z11) {
            return sb2.toString();
        }
        return null;
    }

    public static String getPageName() {
        String currenPageName = PageNameMonitor.getInstance().getCurrenPageName();
        return TextUtils.isEmpty(currenPageName) ? "" : currenPageName;
    }

    public static void openDebug(String str) {
    }

    public static void init(Context context, String str, String str2, int i11, String str3) {
    }
}
