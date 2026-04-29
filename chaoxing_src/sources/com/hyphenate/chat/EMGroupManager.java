package com.hyphenate.chat;

import com.hyphenate.EMCallBack;
import com.hyphenate.EMGroupChangeListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.adapter.EMACallback;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAGroup;
import com.hyphenate.chat.adapter.EMAGroupManager;
import com.hyphenate.chat.adapter.EMAGroupManagerListener;
import com.hyphenate.chat.adapter.EMAGroupSetting;
import com.hyphenate.chat.adapter.EMAMucShareFile;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMGroupManager {
    private static String TAG = "group";
    EMAGroupManager emaObject;
    EMClient mClient;
    EMAGroupManagerListener listenerImpl = new EMAGroupManagerListener() { // from class: com.hyphenate.chat.EMGroupManager.1
        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onAddAdminFromGroup(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onAdminAdded(eMAGroup.groupId(), str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onAddMutesFromGroup(EMAGroup eMAGroup, List<String> list, long j11) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onMuteListAdded(eMAGroup.groupId(), list, j11);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onAllMemberMuteStateChanged(EMAGroup eMAGroup, boolean z11) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onAllMemberMuteStateChanged(eMAGroup.groupId(), z11);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onAnnouncementChanged(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onAnnouncementChanged(eMAGroup.groupId(), str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onAssignOwnerFromGroup(EMAGroup eMAGroup, String str, String str2) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onOwnerChanged(eMAGroup.groupId(), str, str2);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onAutoAcceptInvitationFromGroup(EMAGroup eMAGroup, String str, String str2) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onAutoAcceptInvitationFromGroup(eMAGroup.groupId(), str, str2);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onDeleteShareFileFromGroup(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onSharedFileDeleted(eMAGroup.groupId(), str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[Catch: all -> 0x0025, DONT_GENERATE, TryCatch #0 {, blocks: (B:5:0x0007, B:7:0x000d, B:8:0x0015, B:10:0x001b, B:11:0x0021, B:16:0x0028, B:17:0x002c), top: B:21:0x0007, inners: #1 }] */
        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onGroupMemberAttributeChanged(String str, String str2, Map<String, String> map, String str3) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                if (map != null) {
                    if (map.size() > 0) {
                        Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().onGroupMemberAttributeChanged(str, str2, map, str3);
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onMemberExited(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onMemberExited(eMAGroup.groupId(), str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onMemberJoined(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onMemberJoined(eMAGroup.groupId(), str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onReceiveAcceptionFromGroup(EMAGroup eMAGroup) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onRequestToJoinAccepted(eMAGroup.groupId(), eMAGroup.groupSubject(), eMAGroup.getOwner());
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onReceiveInviteAcceptionFromGroup(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInvitationAccepted(eMAGroup.groupId(), str, "");
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onReceiveInviteDeclineFromGroup(EMAGroup eMAGroup, String str, String str2) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInvitationDeclined(eMAGroup.groupId(), str, "");
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onReceiveInviteFromGroup(String str, String str2, String str3, String str4) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInvitationReceived(str, str2, str3, str4);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onReceiveJoinGroupApplication(EMAGroup eMAGroup, String str, String str2) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onRequestToJoinReceived(eMAGroup.groupId(), eMAGroup.groupSubject(), str, str2);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onReceiveRejectionFromGroup(String str, String str2, String str3, String str4) {
            EMGroup group = EMGroupManager.this.getGroup(str);
            String strGroupSubject = group == null ? "" : group.groupSubject();
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    for (EMGroupChangeListener eMGroupChangeListener : EMGroupManager.this.groupChangeListeners) {
                        eMGroupChangeListener.onRequestToJoinDeclined(str, strGroupSubject, str3, str2);
                        String str5 = str;
                        String str6 = str2;
                        String str7 = str3;
                        String str8 = str4;
                        eMGroupChangeListener.onRequestToJoinDeclined(str5, strGroupSubject, str7, str6, str8);
                        str = str5;
                        str3 = str7;
                        str2 = str6;
                        str4 = str8;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onRemoveAdminFromGroup(EMAGroup eMAGroup, String str) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onAdminRemoved(eMAGroup.groupId(), str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onRemoveMutesFromGroup(EMAGroup eMAGroup, List<String> list) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onMuteListRemoved(eMAGroup.groupId(), list);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onStateChangedFromGroup(EMAGroup eMAGroup, boolean z11) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onStateChanged(new EMGroup(eMAGroup), z11);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onUpdateSpecificationFromGroup(EMAGroup eMAGroup) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                for (EMGroupChangeListener eMGroupChangeListener : EMGroupManager.this.groupChangeListeners) {
                    if (eMAGroup != null) {
                        try {
                            eMGroupChangeListener.onSpecificationChanged(new EMGroup(eMAGroup));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onUploadShareFileFromGroup(EMAGroup eMAGroup, EMAMucShareFile eMAMucShareFile) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onSharedFileAdded(eMAGroup.groupId(), new EMMucSharedFile(eMAMucShareFile));
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onWhiteListAdded(EMAGroup eMAGroup, List<String> list) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onWhiteListAdded(eMAGroup.groupId(), list);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onWhiteListRemoved(EMAGroup eMAGroup, List<String> list) {
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    Iterator<EMGroupChangeListener> it = EMGroupManager.this.groupChangeListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onWhiteListRemoved(eMAGroup.groupId(), list);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onLeaveGroup(EMAGroup eMAGroup, int i11) {
            EMClient.getInstance().chatManager().caches.remove(eMAGroup.groupId());
            synchronized (EMGroupManager.this.groupChangeListeners) {
                try {
                    try {
                        for (EMGroupChangeListener eMGroupChangeListener : EMGroupManager.this.groupChangeListeners) {
                            if (i11 == EMAGroup.EMGroupLeaveReason.BE_KICKED.ordinal()) {
                                eMGroupChangeListener.onUserRemoved(eMAGroup.groupId(), eMAGroup.groupSubject());
                            } else {
                                eMGroupChangeListener.onGroupDestroyed(eMAGroup.groupId(), eMAGroup.groupSubject());
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAGroupManagerListener, com.hyphenate.chat.adapter.EMAGroupManagerListenerInterface
        public void onUpdateMyGroupList(List<EMAGroup> list) {
        }
    };
    List<EMGroupChangeListener> groupChangeListeners = Collections.synchronizedList(new ArrayList());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMGroupStyle {
        EMGroupStylePrivateOnlyOwnerInvite,
        EMGroupStylePrivateMemberCanInvite,
        EMGroupStylePublicJoinNeedApproval,
        EMGroupStylePublicOpenJoin
    }

    public void addUsersToGroup(String str, String[] strArr) throws HyphenateException {
        addUsersToGroup(str, strArr, "welcome");
    }

    public void asyncGetBlockedUsers(String str, EMValueCallBack<List<String>> eMValueCallBack) {
        asyncGetBlockedUsers(str, 0, 200, eMValueCallBack);
    }

    @Deprecated
    public void asyncGetJoinedGroupsFromServer(final EMValueCallBack<List<EMGroup>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getJoinedGroupsFromServer());
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public void asyncUploadGroupSharedFile(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.48
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.uploadGroupSharedFile(str, str2, eMCallBack);
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EMGroup createGroup(String str, String str2, String[] strArr, String str3, EMGroupOptions eMGroupOptions) throws HyphenateException {
        int i11;
        int i12 = C2806553.$SwitchMap$com$hyphenate$chat$EMGroupManager$EMGroupStyle[eMGroupOptions.style.ordinal()];
        if (i12 == 1) {
            i11 = 0;
        } else if (i12 == 2) {
            i11 = 1;
        } else if (i12 == 3) {
            i11 = 2;
        } else if (i12 == 4) {
            i11 = 3;
        }
        return createGroup(i11, str, str2, strArr, eMGroupOptions.maxUsers, str3, eMGroupOptions.inviteNeedConfirm, eMGroupOptions.extField);
    }

    public List<String> getBlockedUsers(String str) throws HyphenateException {
        return getBlockedUsers(str, 0, 200);
    }

    public EMGroup getGroupFromServer(String str) throws HyphenateException {
        if (str == null || str.isEmpty()) {
            throw new HyphenateException(600, "group id is null or empty");
        }
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupFetchGroupSpecification = this.emaObject.fetchGroupSpecification(str, eMAError, false);
        handleError(eMAError);
        return new EMGroup(eMAGroupFetchGroupSpecification);
    }

    public synchronized List<EMGroup> getGroupsFromServer() throws HyphenateException {
        ArrayList arrayList;
        EMAError eMAError = new EMAError();
        List<EMAGroup> listFetchAllMyGroups = this.emaObject.fetchAllMyGroups(eMAError);
        handleError(eMAError);
        arrayList = new ArrayList();
        Iterator<EMAGroup> it = listFetchAllMyGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMGroup(it.next()));
        }
        return arrayList;
    }

    @Deprecated
    public synchronized List<EMGroup> getJoinedGroupsFromServer() throws HyphenateException {
        return getGroupsFromServer();
    }

    public synchronized void loadAllGroups() {
        this.emaObject.loadAllMyGroupsFromDB();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.chat.EMGroupManager$53 */
    public static /* synthetic */ class C2806553 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMGroupManager$EMGroupStyle;

        static {
            int[] iArr = new int[EMGroupStyle.values().length];
            $SwitchMap$com$hyphenate$chat$EMGroupManager$EMGroupStyle = iArr;
            try {
                iArr[EMGroupStyle.EMGroupStylePrivateOnlyOwnerInvite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMGroupManager$EMGroupStyle[EMGroupStyle.EMGroupStylePrivateMemberCanInvite.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMGroupManager$EMGroupStyle[EMGroupStyle.EMGroupStylePublicJoinNeedApproval.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMGroupManager$EMGroupStyle[EMGroupStyle.EMGroupStylePublicOpenJoin.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void acceptApplication(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.acceptJoinGroupApplication(str2, str, eMAError);
        handleError(eMAError);
    }

    public EMGroup acceptInvitation(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroupManager eMAGroupManager = this.emaObject;
        if (str2 == null) {
            str2 = "";
        }
        EMAGroup eMAGroupAcceptInvitationFromGroup = eMAGroupManager.acceptInvitationFromGroup(str, str2, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupAcceptInvitationFromGroup);
    }

    public EMGroup addGroupAdmin(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupAddGroupAdmin = this.emaObject.addGroupAdmin(str, str2, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupAddGroupAdmin);
    }

    public void addGroupChangeListener(EMGroupChangeListener eMGroupChangeListener) {
        EMLog.m113210d(TAG, "add group change listener:" + eMGroupChangeListener.getClass().getName());
        if (this.groupChangeListeners.contains(eMGroupChangeListener)) {
            return;
        }
        this.groupChangeListeners.add(eMGroupChangeListener);
    }

    public void addUsersToGroup(String str, String[] strArr, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, strArr);
        this.emaObject.addGroupMembers(str, arrayList, str2, eMAError);
        handleError(eMAError);
    }

    public void applyJoinToGroup(String str, String str2) throws HyphenateException {
        String currentUser = this.mClient.getCurrentUser();
        EMAError eMAError = new EMAError();
        this.emaObject.applyJoinPublicGroup(str, currentUser, str2, eMAError);
        handleError(eMAError);
    }

    public void asyncGetBlockedUsers(final String str, final int i11, final int i12, final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.30
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getBlockedUsers(str, i11, i12));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public void asyncGetJoinedGroupsFromServer(final int i11, final int i12, final EMValueCallBack<List<EMGroup>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getJoinedGroupsFromServer(i11, i12));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncUploadGroupSharedFile(final String str, final String str2, final EMValueCallBack<EMMucSharedFile> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.49
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMMucSharedFile eMMucSharedFileUploadGroupSharedFile = EMGroupManager.this.uploadGroupSharedFile(str, str2, new EMCallBack() { // from class: com.hyphenate.chat.EMGroupManager.49.1
                        @Override // com.hyphenate.EMCallBack
                        public void onProgress(int i11, String str3) {
                            eMValueCallBack.onProgress(i11, str3);
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onSuccess() {
                        }

                        @Override // com.hyphenate.EMCallBack
                        public void onError(int i11, String str3) {
                        }
                    });
                    if (eMMucSharedFileUploadGroupSharedFile != null) {
                        eMValueCallBack.onSuccess(eMMucSharedFileUploadGroupSharedFile);
                    }
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void blockGroupMessage(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.blockGroupMessage(str, eMAError);
        handleError(eMAError);
    }

    public void blockUser(String str, String str2) throws HyphenateException {
        EMLog.m113210d(TAG, "block user for groupid:" + str + " username:" + str2);
        EMAError eMAError = new EMAError();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        this.emaObject.blockGroupMembers(str, arrayList, eMAError, "");
        handleError(eMAError);
    }

    public void blockUsers(String str, List<String> list) throws HyphenateException {
        String str2 = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("block user for groupid:");
        sb2.append(str);
        sb2.append(" members:");
        sb2.append(list);
        EMLog.m113210d(str2, sb2.toString() == null ? "" : list.toString());
        EMAError eMAError = new EMAError();
        this.emaObject.blockGroupMembers(str, list, eMAError, "");
        handleError(eMAError);
    }

    public void changeGroupDescription(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.changeGroupDescription(str, str2, eMAError);
        handleError(eMAError);
    }

    public void changeGroupName(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.changeGroupSubject(str, str2, eMAError);
        handleError(eMAError);
    }

    public EMGroup changeOwner(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupTransferGroupOwner = this.emaObject.transferGroupOwner(str, str2, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupTransferGroupOwner);
    }

    public void cleanAllGroupsFromLocal() {
        this.emaObject.cleanAllGroupsFromLocal();
    }

    public void declineApplication(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.declineJoinGroupApplication(str2, str, str3, eMAError);
        handleError(eMAError);
    }

    public void declineInvitation(String str, String str2, String str3) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroupManager eMAGroupManager = this.emaObject;
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        eMAGroupManager.declineInvitationFromGroup(str, str2, str3, eMAError);
        handleError(eMAError);
    }

    public void deleteGroupSharedFile(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.deleteGroupShareFile(str, str2, eMAError);
        handleError(eMAError);
    }

    public void destroyGroup(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.destroyGroup(str, eMAError);
        EMClient.getInstance().chatManager().caches.remove(str);
        handleError(eMAError);
    }

    public void downloadGroupSharedFile(String str, String str2, String str3, EMCallBack eMCallBack) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.downloadGroupShareFile(str, str2, str3, new EMACallback(eMCallBack), eMAError);
        handleError(eMAError);
        eMCallBack.onSuccess();
    }

    public String fetchGroupAnnouncement(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        String strFetchGroupAnnouncement = this.emaObject.fetchGroupAnnouncement(str, eMAError);
        handleError(eMAError);
        return strFetchGroupAnnouncement;
    }

    public List<String> fetchGroupBlackList(String str, int i11, int i12) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<String> listFetchGroupBlackList = this.emaObject.fetchGroupBlackList(str, i11, i12, eMAError);
        handleError(eMAError);
        return listFetchGroupBlackList;
    }

    public EMCursorResult<String> fetchGroupMembers(String str, String str2, int i11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<String> eMCursorResultFetchGroupMembers = this.emaObject.fetchGroupMembers(str, str2, i11, eMAError);
        handleError(eMAError);
        return eMCursorResultFetchGroupMembers;
    }

    public Map<String, Long> fetchGroupMuteList(String str, int i11, int i12) throws HyphenateException {
        EMAError eMAError = new EMAError();
        Map<String, Long> mapFetchGroupMutes = this.emaObject.fetchGroupMutes(str, i11, i12, eMAError);
        handleError(eMAError);
        return mapFetchGroupMutes;
    }

    public List<EMMucSharedFile> fetchGroupSharedFileList(String str, int i11, int i12) throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<EMAMucShareFile> listFetchGroupShareFiles = this.emaObject.fetchGroupShareFiles(str, i11, i12, eMAError);
        handleError(eMAError);
        ArrayList arrayList = new ArrayList();
        Iterator<EMAMucShareFile> it = listFetchGroupShareFiles.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMMucSharedFile(it.next()));
        }
        return arrayList;
    }

    public Map<String, Map<String, String>> fetchMemberAllAttributes(String str, List<String> list) throws HyphenateException {
        EMAError eMAError = new EMAError();
        Map<String, Map<String, String>> mapFetchMemberAllAttributes = this.emaObject.fetchMemberAllAttributes(str, list, eMAError);
        handleError(eMAError);
        return mapFetchMemberAllAttributes;
    }

    public Map<String, Map<String, String>> fetchMembersAttributes(String str, List<String> list, List<String> list2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        Map<String, Map<String, String>> mapFetchMembersAttributes = this.emaObject.fetchMembersAttributes(str, list, list2, eMAError);
        handleError(eMAError);
        return mapFetchMembersAttributes;
    }

    public List<EMGroup> getAllGroups() {
        List<EMAGroup> listAllMyGroups = this.emaObject.allMyGroups(new EMAError());
        ArrayList arrayList = new ArrayList();
        Iterator<EMAGroup> it = listAllMyGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMGroup(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public List<String> getBlockedUsers(String str, int i11, int i12) throws HyphenateException {
        EMLog.m113210d(TAG, "get blocked users of the group: " + str);
        EMAError eMAError = new EMAError();
        List<String> listFetchGroupBlackList = this.emaObject.fetchGroupBlackList(str, i11, i12, eMAError);
        handleError(eMAError);
        return listFetchGroupBlackList;
    }

    public EMGroup getGroup(String str) {
        for (EMAGroup eMAGroup : this.emaObject.allMyGroups(new EMAError())) {
            if (eMAGroup.groupId().equals(str)) {
                return new EMGroup(eMAGroup);
            }
        }
        return null;
    }

    public int getJoinedGroupsCount() throws HyphenateException {
        EMAError eMAError = new EMAError();
        int joinedGroupsCount = this.emaObject.getJoinedGroupsCount(eMAError);
        handleError(eMAError);
        return joinedGroupsCount;
    }

    @Deprecated
    public synchronized List<EMGroup> getJoinedGroupsFromServer(int i11, int i12) throws HyphenateException {
        return getGroupsFromServer(i11, i12);
    }

    public EMCursorResult<EMGroupInfo> getPublicGroupsFromServer(int i11, String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMCursorResult<EMGroupInfo> eMCursorResultFetchPublicGroupsWithCursor = this.emaObject.fetchPublicGroupsWithCursor(str, i11, eMAError);
        handleError(eMAError);
        return eMCursorResultFetchPublicGroupsWithCursor;
    }

    public void inviteUser(String str, String[] strArr, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, strArr);
        this.emaObject.addGroupMembers(str, arrayList, str2, eMAError);
        handleError(eMAError);
    }

    public void joinGroup(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupFetchGroupSpecification = this.emaObject.fetchGroupSpecification(str, eMAError, false);
        handleError(eMAError);
        if (eMAGroupFetchGroupSpecification.groupSetting() == null) {
            throw new HyphenateException();
        }
        if (eMAGroupFetchGroupSpecification.groupSetting().style() == 3) {
            this.emaObject.joinPublicGroup(str, eMAError);
            handleError(eMAError);
        } else if (eMAGroupFetchGroupSpecification.groupSetting().style() == 2) {
            this.emaObject.applyJoinPublicGroup(str, this.mClient.getCurrentUser(), "hello", eMAError);
            handleError(eMAError);
        }
    }

    public void leaveGroup(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.leaveGroup(str, eMAError);
        EMClient.getInstance().chatManager().caches.remove(str);
        handleError(eMAError);
    }

    public EMGroup muteGroupMembers(String str, List<String> list, long j11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupMuteGroupMembers = this.emaObject.muteGroupMembers(str, list, j11, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupMuteGroupMembers);
    }

    public EMGroup removeGroupAdmin(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupRemoveGroupAdmin = this.emaObject.removeGroupAdmin(str, str2, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupRemoveGroupAdmin);
    }

    public void removeGroupChangeListener(EMGroupChangeListener eMGroupChangeListener) {
        if (eMGroupChangeListener != null) {
            EMLog.m113210d(TAG, "remove group change listener:" + eMGroupChangeListener.getClass().getName());
            this.groupChangeListeners.remove(eMGroupChangeListener);
        }
    }

    public void removeUserFromGroup(String str, String str2) throws HyphenateException {
        ArrayList arrayList = new ArrayList();
        EMAError eMAError = new EMAError();
        arrayList.add(str2);
        this.emaObject.removeGroupMembers(str, arrayList, eMAError);
        handleError(eMAError);
        this.emaObject.fetchGroupSpecification(str, eMAError, true);
        handleError(eMAError);
    }

    public void removeUsersFromGroup(String str, List<String> list) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.removeGroupMembers(str, list, eMAError);
        handleError(eMAError);
        this.emaObject.fetchGroupSpecification(str, eMAError, true);
        handleError(eMAError);
    }

    public void setMemberAttributes(String str, String str2, Map<String, String> map) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.setMemberAttributes(str, str2, map, eMAError);
        handleError(eMAError);
    }

    public EMGroup unMuteGroupMembers(String str, List<String> list) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupUnMuteGroupMembers = this.emaObject.unMuteGroupMembers(str, list, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupUnMuteGroupMembers);
    }

    public void unblockGroupMessage(String str) throws HyphenateException {
        EMLog.m113210d(TAG, "try to unblock group msg:" + str);
        EMAError eMAError = new EMAError();
        this.emaObject.unblockGroupMessage(str, eMAError);
        handleError(eMAError);
    }

    public void unblockUser(String str, String str2) throws HyphenateException {
        EMLog.m113210d(TAG, "unblock user groupid:" + str + " username:" + str2);
        EMAError eMAError = new EMAError();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        this.emaObject.unblockGroupMembers(str, arrayList, eMAError);
        handleError(eMAError);
    }

    public void unblockUsers(String str, List<String> list) throws HyphenateException {
        String str2 = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("unblock user groupid:");
        sb2.append(str);
        sb2.append(" members:");
        sb2.append(list);
        EMLog.m113210d(str2, sb2.toString() == null ? "" : list.toString());
        EMAError eMAError = new EMAError();
        this.emaObject.unblockGroupMembers(str, list, eMAError);
        handleError(eMAError);
    }

    public void updateGroupAnnouncement(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.updateGroupAnnouncement(str, str2, eMAError);
        handleError(eMAError);
    }

    public EMGroup updateGroupExtension(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupUpdateGroupExtension = this.emaObject.updateGroupExtension(str, str2, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupUpdateGroupExtension);
    }

    public EMMucSharedFile uploadGroupSharedFile(String str, String str2, EMCallBack eMCallBack) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAMucShareFile eMAMucShareFileUploadGroupShareFile = this.emaObject.uploadGroupShareFile(str, str2, new EMACallback(eMCallBack), eMAError);
        handleError(eMAError);
        eMCallBack.onSuccess();
        return new EMMucSharedFile(eMAMucShareFileUploadGroupShareFile);
    }

    public EMGroupManager(EMClient eMClient, EMAGroupManager eMAGroupManager) {
        this.emaObject = eMAGroupManager;
        this.mClient = eMClient;
        this.emaObject.addListener(this.listenerImpl);
        EMClient.getInstance().chatManager();
    }

    /* renamed from: a */
    public static /* synthetic */ void m112930a(EMGroupManager eMGroupManager, EMValueCallBack eMValueCallBack, String str, List list, List list2) {
        eMGroupManager.getClass();
        try {
            eMValueCallBack.onSuccess(eMGroupManager.fetchMembersAttributes(str, list, list2));
        } catch (HyphenateException e11) {
            eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m112931b(EMGroupManager eMGroupManager, String str, EMValueCallBack eMValueCallBack, String str2) {
        eMGroupManager.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            eMValueCallBack.onSuccess(eMGroupManager.fetchMemberAllAttributes(str2, arrayList));
        } catch (HyphenateException e11) {
            eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m112932c(EMGroupManager eMGroupManager, String str, String str2, Map map, EMCallBack eMCallBack) {
        eMGroupManager.getClass();
        try {
            eMGroupManager.setMemberAttributes(str, str2, map);
            eMCallBack.onSuccess();
        } catch (HyphenateException e11) {
            eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
        }
    }

    private EMGroup createGroup(int i11, String str, String str2, String[] strArr, int i12, String str3, boolean z11, String str4) throws HyphenateException {
        EMAGroupSetting eMAGroupSetting = new EMAGroupSetting(i11, i12, z11, str4);
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, strArr);
        EMAError eMAError = new EMAError();
        EMAGroup eMAGroupCreateGroup = this.emaObject.createGroup(str, str2, str3, eMAGroupSetting, arrayList, z11, eMAError);
        handleError(eMAError);
        return new EMGroup(eMAGroupCreateGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() == 0) {
        } else {
            throw new HyphenateException(eMAError);
        }
    }

    public void addToGroupWhiteList(final String str, final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.40
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMGroupManager.this.emaObject.addToWhiteList(str, list, eMAError);
                    EMGroupManager.this.handleError(eMAError);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncAcceptApplication(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.20
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.acceptApplication(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncAcceptInvitation(final String str, final String str2, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.18
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.acceptInvitation(str, str2));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncAddGroupAdmin(final String str, final String str2, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.33
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.addGroupAdmin(str, str2));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncAddUsersToGroup(final String str, final String[] strArr, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.addUsersToGroup(str, strArr);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncApplyJoinToGroup(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.23
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.applyJoinToGroup(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncBlockGroupMessage(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.24
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.blockGroupMessage(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncBlockUser(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.26
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.blockUser(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncBlockUsers(final String str, final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.27
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.blockUsers(str, list);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncChangeGroupDescription(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.17
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.changeGroupDescription(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncChangeGroupName(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.16
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.changeGroupName(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncChangeOwner(final String str, final String str2, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.32
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.changeOwner(str, str2));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncCheckIfInMuteList(final String str, final EMValueCallBack<Boolean> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.38
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    Boolean boolValueOf = Boolean.valueOf(EMGroupManager.this.emaObject.checkIfBeMuted(str, eMAError));
                    EMGroupManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(boolValueOf);
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncCreateGroup(final String str, final String str2, final String[] strArr, final String str3, final EMGroupOptions eMGroupOptions, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.createGroup(str, str2, strArr, str3, eMGroupOptions));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDeclineApplication(final String str, final String str2, final String str3, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.21
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.declineApplication(str, str2, str3);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDeclineInvitation(final String str, final String str2, final String str3, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.19
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.declineInvitation(str, str2, str3);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDeleteGroupSharedFile(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.51
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.deleteGroupSharedFile(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDestroyGroup(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.destroyGroup(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDownloadGroupSharedFile(final String str, final String str2, final String str3, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.52
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.downloadGroupSharedFile(str, str2, str3, eMCallBack);
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchGroupAnnouncement(final String str, final EMValueCallBack<String> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.47
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.fetchGroupAnnouncement(str));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchGroupBlackList(final String str, final int i11, final int i12, final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.39
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.fetchGroupBlackList(str, i11, i12));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchGroupMemberAllAttributes(final String str, final String str2, final EMValueCallBack<Map<String, Map<String, String>>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.a0
            @Override // java.lang.Runnable
            public final void run() {
                EMGroupManager.m112931b(this.f105504a, str2, eMValueCallBack, str);
            }
        });
    }

    public void asyncFetchGroupMembers(final String str, final String str2, final int i11, final EMValueCallBack<EMCursorResult<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.31
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.fetchGroupMembers(str, str2, i11));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchGroupMembersAttributes(final String str, final List<String> list, final List<String> list2, final EMValueCallBack<Map<String, Map<String, String>>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.z
            @Override // java.lang.Runnable
            public final void run() {
                EMGroupManager.m112930a(this.f105640a, eMValueCallBack, str, list, list2);
            }
        });
    }

    public void asyncFetchGroupMuteList(final String str, final int i11, final int i12, final EMValueCallBack<Map<String, Long>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.37
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.fetchGroupMuteList(str, i11, i12));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchGroupSharedFileList(final String str, final int i11, final int i12, final EMValueCallBack<List<EMMucSharedFile>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.50
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.fetchGroupSharedFileList(str, i11, i12));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetGroupFromServer(final String str, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getGroupFromServer(str));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetGroupsFromServer(final EMValueCallBack<List<EMGroup>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getGroupsFromServer());
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetJoinedGroupsCountFromServer(final EMValueCallBack<Integer> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(Integer.valueOf(EMGroupManager.this.getJoinedGroupsCount()));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetJoinedGroupsFromServer(final int i11, final int i12, final boolean z11, final boolean z12, final EMValueCallBack<List<EMGroup>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getJoinedGroupsFromServer(i11, i12, z11, z12));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetPublicGroupsFromServer(final int i11, final String str, final EMValueCallBack<EMCursorResult<EMGroupInfo>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.14
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.getPublicGroupsFromServer(i11, str));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncInviteUser(final String str, final String[] strArr, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.22
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.inviteUser(str, strArr, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncJoinGroup(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.15
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.joinGroup(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncLeaveGroup(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.leaveGroup(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncMuteGroupMembers(final String str, final List<String> list, final long j11, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.35
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.muteGroupMembers(str, list, j11));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncRemoveGroupAdmin(final String str, final String str2, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.34
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.removeGroupAdmin(str, str2));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncRemoveUserFromGroup(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.removeUserFromGroup(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncRemoveUsersFromGroup(final String str, final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.removeUsersFromGroup(str, list);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncSetGroupMemberAttributes(final String str, final String str2, final Map<String, String> map, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.y
            @Override // java.lang.Runnable
            public final void run() {
                EMGroupManager.m112932c(this.f105635a, str, str2, map, eMCallBack);
            }
        });
    }

    public void asyncUnMuteGroupMembers(final String str, final List<String> list, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.36
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMGroupManager.this.unMuteGroupMembers(str, list));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncUnblockGroupMessage(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.25
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.unblockGroupMessage(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncUnblockUser(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.28
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.unblockUser(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncUnblockUsers(final String str, final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.29
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.unblockUsers(str, list);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncUpdateGroupAnnouncement(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.46
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMGroupManager.this.updateGroupAnnouncement(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void checkIfInGroupWhiteList(final String str, final EMValueCallBack<Boolean> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.42
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    Boolean boolValueOf = Boolean.valueOf(EMGroupManager.this.emaObject.checkIfInWhiteList(str, eMAError));
                    EMGroupManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(boolValueOf);
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void fetchGroupWhiteList(final String str, final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.43
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    List<String> listFetchGroupWhiteList = EMGroupManager.this.emaObject.fetchGroupWhiteList(str, eMAError);
                    EMGroupManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(listFetchGroupWhiteList);
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public synchronized List<EMGroup> getJoinedGroupsFromServer(int i11, int i12, boolean z11, boolean z12) throws HyphenateException {
        return getGroupsFromServer(i11, i12, z11, z12);
    }

    public void muteAllMembers(final String str, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.44
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMAGroup eMAGroupMuteAllMembers = EMGroupManager.this.emaObject.muteAllMembers(str, eMAError);
                    EMGroupManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMGroup(eMAGroupMuteAllMembers));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void removeFromGroupWhiteList(final String str, final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.41
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMGroupManager.this.emaObject.removeFromWhiteList(str, list, eMAError);
                    EMGroupManager.this.handleError(eMAError);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void unmuteAllMembers(final String str, final EMValueCallBack<EMGroup> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMGroupManager.45
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMAGroup eMAGroupUnmuteAllMembers = EMGroupManager.this.emaObject.unmuteAllMembers(str, eMAError);
                    EMGroupManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMGroup(eMAGroupUnmuteAllMembers));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public EMGroup getGroupFromServer(String str, boolean z11) throws HyphenateException {
        if (str != null && !str.isEmpty()) {
            EMAError eMAError = new EMAError();
            EMAGroup eMAGroupFetchGroupSpecification = this.emaObject.fetchGroupSpecification(str, eMAError, z11);
            handleError(eMAError);
            return new EMGroup(eMAGroupFetchGroupSpecification);
        }
        throw new HyphenateException(600, "group id is null or empty");
    }

    public synchronized List<EMGroup> getGroupsFromServer(int i11, int i12) throws HyphenateException {
        ArrayList arrayList;
        EMAError eMAError = new EMAError();
        List<EMAGroup> listFetchAllMyGroupsWithPage = this.emaObject.fetchAllMyGroupsWithPage(i11, i12, eMAError);
        handleError(eMAError);
        arrayList = new ArrayList();
        Iterator<EMAGroup> it = listFetchAllMyGroupsWithPage.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMGroup(it.next()));
        }
        return arrayList;
    }

    public synchronized List<EMGroup> getGroupsFromServer(int i11, int i12, boolean z11, boolean z12) throws HyphenateException {
        ArrayList arrayList;
        EMAError eMAError = new EMAError();
        List<EMAGroup> listFetchAllMyGroupsWithPage = this.emaObject.fetchAllMyGroupsWithPage(i11, i12, z11, z12, eMAError);
        handleError(eMAError);
        arrayList = new ArrayList();
        Iterator<EMAGroup> it = listFetchAllMyGroupsWithPage.iterator();
        while (it.hasNext()) {
            arrayList.add(new EMGroup(it.next()));
        }
        return arrayList;
    }

    public void onLogout() {
    }
}
