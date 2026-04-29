package fk;

import androidx.lifecycle.LiveData;
import com.chaoxing.bookshelf.RenameBookActivity;
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import com.chaoxing.mobile.note.dao.C17342n;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC33096b {

    /* renamed from: a */
    public static final String f127316a = "https://bookyd.chaoxing.com/";

    @InterfaceC40242f("apis/note_notebook/getFixedNotebook")
    /* renamed from: a */
    LiveData<C32518b<TData<NoteBook>>> m134470a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("noteBookType") int noteBookType, @InterfaceC40256t("tag") String page);

    @InterfaceC40242f("apis/notebook/getBookNoteBook")
    /* renamed from: b */
    LiveData<C32518b<TData<String>>> m134471b(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(RenameBookActivity.f20441j) String bookId, @InterfaceC40256t("noteBookName") String noteBookName, @InterfaceC40256t("noteBookIntro") String noteBookIntro, @InterfaceC40256t("openState") int openState, @InterfaceC40256t("tag") String tag);

    @InterfaceC40251o("apis/note_notebook/uploadNotebook")
    @InterfaceC40241e
    /* renamed from: c */
    LiveData<C32518b<String>> m134472c(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("cid") String cid, @InterfaceC40239c("name") String name, @InterfaceC40239c("pcid") String pcid, @InterfaceC40239c("openedState") int openedState, @InterfaceC40239c("top") int top2, @InterfaceC40239c("sort") double sort, @InterfaceC40239c("delete") boolean delete, @InterfaceC40239c("friendsGroupIds") String friendsGroupIds, @InterfaceC40239c("circleGroupIds") String circleGroupIds, @InterfaceC40239c("version") int version, @InterfaceC40239c("introduce") String introduce, @InterfaceC40239c(C17342n.f61941v) String usersGroupId, @InterfaceC40239c(C17342n.f61942w) String deptIds, @InterfaceC40239c("tag") String tag);

    @InterfaceC40242f("apis/note_notebook/getDefaultNotebooks")
    /* renamed from: d */
    LiveData<C32518b<TDataList<NoteBook>>> m134473d(@InterfaceC40256t("puid") String puid);

    @InterfaceC40251o("apis/note_note/getOpenedNoteList")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<TShareNoteDataList>> m134474e(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fpuid") String fpuid, @InterfaceC40239c("notebookCid") String notebookCid, @InterfaceC40239c(EpubSharedNoteActivity.f26865a) String noteCids, @InterfaceC40239c("getDetail") int getDetail, @InterfaceC40239c("kw") String kw2, @InterfaceC40239c("contSize") int contSize, @InterfaceC40239c("maxW") int maxW, @InterfaceC40239c("page") int page, @InterfaceC40239c("pageSize") int pageSize);

    @InterfaceC40242f("apis/note_notebook/getNotebookList2")
    /* renamed from: f */
    LiveData<C32518b<String>> m134475f(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("lastUpdateTime") long lastUpdateTime, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/note_notebook/getOpenedNotebookList")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<TDataList<NoteBook>>> m134476g(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("fpuid") String fpuid, @InterfaceC40239c("notebookCid") String notebookCid, @InterfaceC40239c("lastValue") String lastValue, @InterfaceC40239c("pageSize") int pageSize);
}
