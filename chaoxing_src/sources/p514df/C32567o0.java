package p514df;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: df.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32567o0 {

    /* renamed from: a */
    public List<ConversationFolderManager.FolderCache> f125924a = new ArrayList();

    /* renamed from: b */
    public ConversationFolderManager.FolderCache m132469b(ConversationFolderManager.FolderCache folderCache, String folderId) {
        ConversationFolderManager.FolderCache folderCacheM132469b;
        if (folderCache != null && !TextUtils.isEmpty(folderId)) {
            if (folderId.equals(folderCache.folder.getId())) {
                return folderCache;
            }
            ArrayList<ConversationInfo> arrayList = folderCache.conversionInfoList;
            if (arrayList != null) {
                Iterator<ConversationInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    ConversationInfo next = it.next();
                    if (next.getType() == 21 && (folderCacheM132469b = m132469b((ConversationFolderManager.FolderCache) next.getTagObj(), folderId)) != null) {
                        return folderCacheM132469b;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m132468a(ConversationFolderManager.FolderCache folderCache) {
        this.f125924a.add(folderCache);
    }

    /* renamed from: c */
    public ConversationFolderManager.FolderCache m132470c(String folderId) {
        if (TextUtils.isEmpty(folderId)) {
            return null;
        }
        for (int i11 = 0; i11 < this.f125924a.size(); i11++) {
            ConversationFolderManager.FolderCache folderCacheM132469b = m132469b(this.f125924a.get(i11), folderId);
            if (folderCacheM132469b != null) {
                return folderCacheM132469b;
            }
        }
        return null;
    }
}
