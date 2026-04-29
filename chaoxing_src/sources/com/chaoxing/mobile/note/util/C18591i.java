package com.chaoxing.mobile.note.util;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18591i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.i$a */
    public class a implements GroupManager.InterfaceC13811j {

        /* renamed from: a */
        public final /* synthetic */ Context f67396a;

        /* renamed from: b */
        public final /* synthetic */ String[] f67397b;

        /* renamed from: c */
        public final /* synthetic */ String[] f67398c;

        /* renamed from: d */
        public final /* synthetic */ NoteBook f67399d;

        public a(final Context val$mContext, final String[] val$finalPersonGroupIds, final String[] val$finalCircleGroupIds, final NoteBook val$noteBook) {
            this.f67396a = val$mContext;
            this.f67397b = val$finalPersonGroupIds;
            this.f67398c = val$finalCircleGroupIds;
            this.f67399d = val$noteBook;
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        /* renamed from: a */
        public void mo53164a(boolean result, String message) {
            if (result) {
                C18591i.m73086a(this.f67396a, this.f67397b, this.f67398c, this.f67399d);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13811j
        public void onStart() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m73087b(final NoteBook noteBook, final Context mContext) {
        String[] strArrSplit;
        int length;
        if (noteBook == null || noteBook.getOpenedState() != 2) {
            return;
        }
        String introduce = noteBook.getIntroduce();
        C6335d.m22919d().mo22909i("NoteBookRangeUseUtil", "introduce==" + introduce);
        int length2 = !TextUtils.isEmpty(introduce) ? introduce.split(",").length : 0;
        String friendsGroupIds = noteBook.getFriendsGroupIds();
        String[] strArrSplit2 = null;
        if (TextUtils.isEmpty(friendsGroupIds)) {
            strArrSplit = null;
            length = 0;
        } else {
            if (friendsGroupIds.endsWith(",")) {
                friendsGroupIds = friendsGroupIds.substring(0, friendsGroupIds.length() - 1);
            }
            C6335d.m22919d().mo22909i("NoteBookRangeUseUtil", "gids==" + friendsGroupIds);
            if (!TextUtils.isEmpty(friendsGroupIds)) {
                strArrSplit = friendsGroupIds.split(",");
                length = strArrSplit.length;
            }
        }
        String circleGroupIds = noteBook.getCircleGroupIds();
        if (!TextUtils.isEmpty(circleGroupIds)) {
            if (circleGroupIds.endsWith(",")) {
                circleGroupIds = circleGroupIds.substring(0, circleGroupIds.length() - 1);
            }
            C6335d.m22919d().mo22909i("NoteBookRangeUseUtil", "circleIds==" + circleGroupIds);
            if (!TextUtils.isEmpty(circleGroupIds)) {
                strArrSplit2 = circleGroupIds.split(",");
                length += strArrSplit2.length;
            }
        }
        if (length2 == length) {
            return;
        }
        List<Group> listM53109C = GroupManager.m53092I(mContext).m53109C();
        if (strArrSplit2 == null || !listM53109C.isEmpty()) {
            m73086a(mContext, strArrSplit, strArrSplit2, noteBook);
        } else {
            GroupManager.m53092I(mContext).m53127X(mContext, new a(mContext, strArrSplit, strArrSplit2, noteBook));
        }
    }

    /* renamed from: a */
    public static String m73086a(Context mContext, String[] personGroupIds, String[] circleGroupIds, NoteBook noteBook) {
        Group groupM53156u;
        PersonGroup personGroupM98803T;
        C24207u c24207uM98746M = C24207u.m98746M(mContext);
        C17334f c17334fM67173u = C17334f.m67173u(mContext);
        StringBuilder sb2 = new StringBuilder();
        if (personGroupIds != null) {
            for (String str : personGroupIds) {
                if (!TextUtils.isEmpty(str) && (personGroupM98803T = c24207uM98746M.m98803T(str)) != null) {
                    sb2.append(personGroupM98803T.getName());
                    sb2.append(",");
                }
            }
        }
        if (circleGroupIds != null) {
            for (String str2 : circleGroupIds) {
                if (!TextUtils.isEmpty(str2) && (groupM53156u = GroupManager.m53092I(mContext).m53156u(str2)) != null) {
                    sb2.append(groupM53156u.getName());
                    sb2.append(",");
                }
            }
        }
        if (sb2.length() <= 0) {
            return "";
        }
        String strSubstring = sb2.substring(0, sb2.length() - 1);
        noteBook.setGroupInfos("");
        noteBook.setIntroduce(strSubstring);
        c17334fM67173u.m67189R(noteBook);
        C6335d.m22919d().mo22909i("NoteBookRangeUseUtil", "shareRange==" + strSubstring);
        return strSubstring;
    }
}
