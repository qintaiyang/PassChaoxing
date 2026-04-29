package com.chaoxing.mobile.chat.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.util.C22802x;
import com.fanzhou.util.C26104j;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import java.io.File;
import java.io.FileOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10013f {
    /* renamed from: a */
    public static String m38217a(EMConversation conversation, String url) {
        try {
            return new File(new File(conversation.getMessageAttachmentPath()), "img_o_" + C26104j.m106658d(url)).toString();
        } catch (Exception unused) {
            return C3030c.m4700i(url);
        }
    }

    /* renamed from: b */
    public static String m38218b(EMConversation conversation, String remoteUrl) {
        try {
            File file = new File(conversation.getMessageAttachmentPath());
            String strSubstring = remoteUrl.substring(remoteUrl.lastIndexOf(47) + 1);
            if (!TextUtils.isEmpty(strSubstring) && (strSubstring.contains(C3734b.f7400h) || strSubstring.contains("=") || strSubstring.contains("?") || strSubstring.contains("&"))) {
                strSubstring = C26104j.m106658d(strSubstring);
            }
            if (remoteUrl.contains("/star")) {
                strSubstring = C26104j.m106658d(remoteUrl);
            }
            return new File(file, strSubstring).toString();
        } catch (Exception unused) {
            return C3030c.m4700i(remoteUrl);
        }
    }

    /* renamed from: c */
    public static String m38219c(EMConversation conversation, String remoteUrl) {
        try {
            File file = new File(conversation.getMessageAttachmentPath());
            String strSubstring = remoteUrl.substring(remoteUrl.lastIndexOf(47) + 1);
            if (!TextUtils.isEmpty(strSubstring) && (strSubstring.contains(C3734b.f7400h) || strSubstring.contains("=") || strSubstring.contains("?") || strSubstring.contains("&"))) {
                strSubstring = C26104j.m106658d(strSubstring);
            }
            if (remoteUrl.contains("/star")) {
                strSubstring = C26104j.m106658d(remoteUrl);
            }
            return new File(file, "thumb_" + strSubstring).toString();
        } catch (Exception unused) {
            return C3030c.m4700i(remoteUrl);
        }
    }

    /* renamed from: d */
    public static String m38220d(EMConversation conversation, String path) {
        Bitmap bitmapM91553r;
        Bitmap bitmapM91540e = C22802x.m91540e(path);
        if (bitmapM91540e != null && (bitmapM91553r = C22802x.m91553r(bitmapM91540e, C22802x.m91545j(path))) != null && bitmapM91540e != bitmapM91553r) {
            String strM38217a = m38217a(conversation, path);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(strM38217a);
                bitmapM91553r.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return strM38217a;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return path;
    }

    /* renamed from: e */
    public static void m38221e(Context context, String uid, String message) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        if (!TextUtils.isEmpty(message)) {
            EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage(message, uid);
            eMMessageCreateTxtSendMessage.setChatType(EMMessage.ChatType.Chat);
            ChatRecordManager.m32615r1(context, eMMessageCreateTxtSendMessage);
        }
        Intent intent = new Intent(context, (Class<?>) ChattingActivity.class);
        intent.putExtra("imUsername", uid);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
