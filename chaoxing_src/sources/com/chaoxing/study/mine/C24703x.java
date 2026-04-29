package com.chaoxing.study.mine;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.PariseListActivity;
import com.chaoxing.mobile.group.p230ui.UserAvatarViewerActivity;
import com.chaoxing.mobile.login.personalInfo.PersonDescriptionEditActivity;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.MyFollowToFollowMeActivity;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.mine.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24703x {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.x$a */
    public class a implements C7685b.f {

        /* renamed from: a */
        public final /* synthetic */ Fragment f93974a;

        /* renamed from: b */
        public final /* synthetic */ NoteBook f93975b;

        public a(final Fragment val$fragment, final NoteBook val$noteBook) {
            this.f93974a = val$fragment;
            this.f93975b = val$noteBook;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
        /* renamed from: a */
        public void mo29145a() {
            Intent intent = new Intent(this.f93974a.getContext(), (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", this.f93975b);
            intent.putExtra("useNewEditor", true);
            if (C18586d.m73064c(this.f93974a.getContext()) || C0112b.m563d()) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            intent.putExtra("isSaveDraft", true);
            intent.putExtra(C10883e.f36843a, C10883e.f36814A);
            this.f93974a.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.x$c */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f93976a;

        public c(final String val$phoneNumber) {
            this.f93976a = val$phoneNumber;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24703x.m101059c(this.f93976a);
        }
    }

    /* renamed from: b */
    public static void m101058b(Context context, String phoneNumber) {
        if (context == null || C33960f.m137127c(phoneNumber)) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24858C(String.format(context.getString(C8207R.string.cx_permission_prompt_whether_to_call_phone), phoneNumber));
        customerDialog.m24867L(C8207R.string.cx_permission_prompt_call, new c(phoneNumber)).m24862G(C8207R.string.cx_permission_prompt_cancel, new b());
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: d */
    public static void m101060d(Fragment fragment) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) PersonDescriptionEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, AccountManager.m97946E().m97969F());
        intent.putExtra("args", bundle);
        fragment.startActivity(intent);
    }

    /* renamed from: e */
    public static void m101061e(Fragment fragment) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) MyFollowToFollowMeActivity.class);
        intent.putExtra("isCurrentUser", true);
        intent.putExtra("user", AccountManager.m97946E().m97969F());
        intent.putExtra("displayChild", 0);
        fragment.startActivity(intent);
    }

    /* renamed from: f */
    public static void m101062f(Fragment fragment) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) MyFollowToFollowMeActivity.class);
        intent.putExtra("isCurrentUser", true);
        intent.putExtra("user", AccountManager.m97946E().m97969F());
        intent.putExtra("displayChild", 1);
        fragment.startActivity(intent);
    }

    /* renamed from: g */
    public static void m101063g(Fragment fragment) {
        fragment.startActivity(new Intent(fragment.getContext(), (Class<?>) PariseListActivity.class));
    }

    /* renamed from: h */
    public static void m101064h(Fragment fragment, String avatarUrl) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) UserAvatarViewerActivity.class);
        Bundle bundle = new Bundle();
        intent.putExtra("args", bundle);
        bundle.putString("imageUrl", avatarUrl);
        fragment.startActivity(intent);
    }

    /* renamed from: c */
    public static void m101059c(String phoneNumber) {
        if (!C33960f.m137127c(phoneNumber)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse("tel:" + phoneNumber));
                intent.addFlags(268435456);
                if (intent.resolveActivity(C8104e.m30969l().m30979m().getPackageManager()) != null) {
                    C8104e.m30969l().m30980n().startActivity(intent);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: i */
    public static void m101065i(Fragment fragment, NoteBook noteBook) {
        C7685b.m29117f(fragment.getContext()).m29130d(fragment.getActivity(), new a(fragment, noteBook));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.x$b */
    public class b implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }
}
