package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32066hi;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PushMessageHelper {
    public static final String ERROR_MESSAGE = "error_message";
    public static final String ERROR_TYPE = "error_type";
    public static final String ERROR_TYPE_NEED_PERMISSION = "error_lack_of_permission";
    public static final String KEY_COMMAND = "key_command";
    public static final String KEY_MESSAGE = "key_message";
    public static final int MESSAGE_COMMAND = 3;
    public static final int MESSAGE_ERROR = 5;
    public static final int MESSAGE_QUIT = 4;
    public static final int MESSAGE_RAW = 1;
    public static final int MESSAGE_SENDMESSAGE = 2;
    public static final String MESSAGE_TYPE = "message_type";
    public static final int PUSH_MODE_BROADCAST = 2;
    public static final int PUSH_MODE_CALLBACK = 1;
    private static int pushMode;

    public static MiPushMessage generateMessage(C32066hi c32066hi, C32049gs c32049gs, boolean z11) {
        MiPushMessage miPushMessage = new MiPushMessage();
        miPushMessage.setMessageId(c32066hi.m130320a());
        if (!TextUtils.isEmpty(c32066hi.m130329d())) {
            miPushMessage.setMessageType(1);
            miPushMessage.setAlias(c32066hi.m130329d());
        } else if (!TextUtils.isEmpty(c32066hi.m130327c())) {
            miPushMessage.setMessageType(2);
            miPushMessage.setTopic(c32066hi.m130327c());
        } else if (TextUtils.isEmpty(c32066hi.m130333f())) {
            miPushMessage.setMessageType(0);
        } else {
            miPushMessage.setMessageType(3);
            miPushMessage.setUserAccount(c32066hi.m130333f());
        }
        miPushMessage.setCategory(c32066hi.m130331e());
        if (c32066hi.m130319a() != null) {
            miPushMessage.setContent(c32066hi.m130319a().m129951c());
        }
        if (c32049gs != null) {
            if (TextUtils.isEmpty(miPushMessage.getMessageId())) {
                miPushMessage.setMessageId(c32049gs.m129977a());
            }
            if (TextUtils.isEmpty(miPushMessage.getTopic())) {
                miPushMessage.setTopic(c32049gs.m129987b());
            }
            miPushMessage.setDescription(c32049gs.m129999d());
            miPushMessage.setTitle(c32049gs.m129995c());
            miPushMessage.setNotifyType(c32049gs.m129970a());
            miPushMessage.setNotifyId(c32049gs.m129992c());
            miPushMessage.setPassThrough(c32049gs.m129984b());
            miPushMessage.setExtra(c32049gs.m129978a());
        }
        miPushMessage.setNotified(z11);
        return miPushMessage;
    }

    public static MiPushCommandMessage generateCommandMessage(String str, List<String> list, long j11, String str2, String str3, List<String> list2) {
        MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
        miPushCommandMessage.setCommand(str);
        miPushCommandMessage.setCommandArguments(list);
        miPushCommandMessage.setResultCode(j11);
        miPushCommandMessage.setReason(str2);
        miPushCommandMessage.setCategory(str3);
        miPushCommandMessage.setAutoMarkPkgs(list2);
        return miPushCommandMessage;
    }

    public static int getPushMode(Context context) {
        if (pushMode == 0) {
            if (isUseCallbackPushMode(context)) {
                setPushMode(1);
            } else {
                setPushMode(2);
            }
        }
        return pushMode;
    }

    public static boolean isUseCallbackPushMode(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setClassName(context.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return isIntentAvailable(context, intent);
    }

    public static void sendCommandMessageBroadcast(Context context, MiPushCommandMessage miPushCommandMessage) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra("message_type", 3);
        intent.putExtra(KEY_COMMAND, miPushCommandMessage);
        new PushServiceReceiver().onReceive(context, intent);
    }

    public static void sendQuitMessageBroadcast(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra("message_type", 4);
        new PushServiceReceiver().onReceive(context, intent);
    }

    private static void setPushMode(int i11) {
        pushMode = i11;
    }

    private static boolean isIntentAvailable(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                if (!listQueryBroadcastReceivers.isEmpty()) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static C32049gs generateMessage(MiPushMessage miPushMessage) {
        C32049gs c32049gs = new C32049gs();
        c32049gs.m129975a(miPushMessage.getMessageId());
        c32049gs.m129986b(miPushMessage.getTopic());
        c32049gs.m129998d(miPushMessage.getDescription());
        c32049gs.m129994c(miPushMessage.getTitle());
        c32049gs.m129993c(miPushMessage.getNotifyId());
        c32049gs.m129974a(miPushMessage.getNotifyType());
        c32049gs.m129985b(miPushMessage.getPassThrough());
        c32049gs.m129976a(miPushMessage.getExtra());
        return c32049gs;
    }
}
