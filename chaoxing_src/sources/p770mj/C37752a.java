package p770mj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import hk.C33665n;
import ie.C33960f;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37752a {
    /* renamed from: c */
    public static void m155286c(Context context, UserProfile userProfile) {
        Intent intent = new Intent();
        intent.putExtra("imUsername", userProfile.getUid());
        intent.putExtra("showUsername", userProfile.getNick());
        intent.putExtra(C40304w.f146837q, userProfile.getPic());
        C6335d.m22919d().m23008u().mo22909i("AccountInfoUtil", "openChatActivity = " + userProfile.getUid() + " " + userProfile.getNick());
        ChattingActivity.m35047Zb(context, intent);
    }

    /* renamed from: d */
    public static void m155287d(Activity activity, String type, long sourceId, String extraInfo) {
        Intent intent = new Intent(activity, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        if (!C33960f.m137127c(extraInfo)) {
            bundle.putString("sourceContent", extraInfo);
        }
        intent.putExtra("args", bundle);
        activity.startActivity(intent);
    }

    /* renamed from: e */
    public static void m155288e(Fragment fragment, SelPersonInfo selPersonInfo) {
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("canChangeReceiver", true);
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        intent.putExtras(bundle);
        fragment.startActivity(intent);
    }

    /* renamed from: a */
    public static void m155284a(Activity activity, UserProfile user, boolean add, int requestCode) {
        ValidateFriendActivity.m100024t5(activity, requestCode, user.getUid(), user.getPuid(), !add);
    }

    /* renamed from: b */
    public static void m155285b(Fragment fragment, UserProfile user, boolean add, int requestCode) {
        ValidateFriendActivity.m100025u5(fragment, requestCode, user.getUid(), user.getPuid(), !add);
    }
}
