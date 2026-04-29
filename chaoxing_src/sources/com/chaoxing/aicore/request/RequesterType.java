package com.chaoxing.aicore.request;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.chaoxing.aicore.request.RequesterType, still in use, count: 1, list:
  (r0v0 com.chaoxing.aicore.request.RequesterType) from 0x00be: FILLED_NEW_ARRAY 
  (r0v0 com.chaoxing.aicore.request.RequesterType)
  (r1v1 com.chaoxing.aicore.request.RequesterType)
  (r3v1 com.chaoxing.aicore.request.RequesterType)
  (r5v1 com.chaoxing.aicore.request.RequesterType)
 A[WRAPPED] (LINE:176) elemType: com.chaoxing.aicore.request.RequesterType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class RequesterType {
    analysis,
    local,
    recognition,
    robot,
    searchText,
    coze,
    coze_bridge,
    coze_relation_qa,
    coze_rel_question,
    coze_summery,
    agent_text_to_img,
    agent_ppt_cn,
    agent_huoshan,
    deepseek,
    book_search,
    learning;

    private static final RequesterType[] sSequenceRequests = {new RequesterType(), new RequesterType(), new RequesterType(), new RequesterType()};

    public static int sequenceIndex(RequesterType type) {
        int i11 = 0;
        while (true) {
            RequesterType[] requesterTypeArr = sSequenceRequests;
            if (i11 >= requesterTypeArr.length) {
                return -1;
            }
            if (type == requesterTypeArr[i11]) {
                return i11;
            }
            i11++;
        }
    }

    static {
    }

    public static RequesterType valueOf(String name) {
        return (RequesterType) Enum.valueOf(RequesterType.class, name);
    }

    public static RequesterType[] values() {
        return (RequesterType[]) $VALUES.clone();
    }

    private RequesterType() {
    }

    public RequesterType sequenceNext() {
        int iSequenceIndex = sequenceIndex(this);
        if (iSequenceIndex != -1 && iSequenceIndex >= 0) {
            int i11 = iSequenceIndex + 1;
            RequesterType[] requesterTypeArr = sSequenceRequests;
            if (i11 < requesterTypeArr.length) {
                return requesterTypeArr[i11];
            }
        }
        return null;
    }
}
