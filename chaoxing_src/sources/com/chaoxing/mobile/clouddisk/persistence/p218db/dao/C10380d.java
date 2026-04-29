package com.chaoxing.mobile.clouddisk.persistence.p218db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.FolderAuthority;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.downloadcenter.download.C12045c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C10380d implements InterfaceC10379c {

    /* renamed from: a */
    public final RoomDatabase f35059a;

    /* renamed from: b */
    public final EntityInsertionAdapter<CloudDiskFile1> f35060b;

    /* renamed from: c */
    public final SharedSQLiteStatement f35061c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.d$a */
    public class a extends EntityInsertionAdapter<CloudDiskFile1> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, CloudDiskFile1 cloudDiskFile1) {
            if (cloudDiskFile1.getPuid() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, cloudDiskFile1.getPuid());
            }
            if (cloudDiskFile1.getSize() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, cloudDiskFile1.getSize());
            }
            if (cloudDiskFile1.getUploadDate() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, cloudDiskFile1.getUploadDate());
            }
            if (cloudDiskFile1.getCrc() == null) {
                supportSQLiteStatement.bindNull(4);
            } else {
                supportSQLiteStatement.bindString(4, cloudDiskFile1.getCrc());
            }
            supportSQLiteStatement.bindLong(5, cloudDiskFile1.isIsfile() ? 1L : 0L);
            if (cloudDiskFile1.getName() == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, cloudDiskFile1.getName());
            }
            if (cloudDiskFile1.getResid() == null) {
                supportSQLiteStatement.bindNull(7);
            } else {
                supportSQLiteStatement.bindString(7, cloudDiskFile1.getResid());
            }
            if (cloudDiskFile1.getObjectId() == null) {
                supportSQLiteStatement.bindNull(8);
            } else {
                supportSQLiteStatement.bindString(8, cloudDiskFile1.getObjectId());
            }
            if (cloudDiskFile1.getDownUrl() == null) {
                supportSQLiteStatement.bindNull(9);
            } else {
                supportSQLiteStatement.bindString(9, cloudDiskFile1.getDownUrl());
            }
            if (cloudDiskFile1.getParentPath() == null) {
                supportSQLiteStatement.bindNull(10);
            } else {
                supportSQLiteStatement.bindString(10, cloudDiskFile1.getParentPath());
            }
            supportSQLiteStatement.bindLong(11, cloudDiskFile1.isIsempty() ? 1L : 0L);
            if (cloudDiskFile1.getSuffix() == null) {
                supportSQLiteStatement.bindNull(12);
            } else {
                supportSQLiteStatement.bindString(12, cloudDiskFile1.getSuffix());
            }
            if (cloudDiskFile1.getThumbnail() == null) {
                supportSQLiteStatement.bindNull(13);
            } else {
                supportSQLiteStatement.bindString(13, cloudDiskFile1.getThumbnail());
            }
            if (cloudDiskFile1.getLocal_path() == null) {
                supportSQLiteStatement.bindNull(14);
            } else {
                supportSQLiteStatement.bindString(14, cloudDiskFile1.getLocal_path());
            }
            if (cloudDiskFile1.getPreview() == null) {
                supportSQLiteStatement.bindNull(15);
            } else {
                supportSQLiteStatement.bindString(15, cloudDiskFile1.getPreview());
            }
            if (cloudDiskFile1.getRestype() == null) {
                supportSQLiteStatement.bindNull(16);
            } else {
                supportSQLiteStatement.bindString(16, cloudDiskFile1.getRestype());
            }
            if (cloudDiskFile1.getFiletype() == null) {
                supportSQLiteStatement.bindNull(17);
            } else {
                supportSQLiteStatement.bindString(17, cloudDiskFile1.getFiletype());
            }
            if (cloudDiskFile1.getFilepath() == null) {
                supportSQLiteStatement.bindNull(18);
            } else {
                supportSQLiteStatement.bindString(18, cloudDiskFile1.getFilepath());
            }
            if (cloudDiskFile1.getCfid() == null) {
                supportSQLiteStatement.bindNull(19);
            } else {
                supportSQLiteStatement.bindString(19, cloudDiskFile1.getCfid());
            }
            if (cloudDiskFile1.getCloudUserId() == null) {
                supportSQLiteStatement.bindNull(20);
            } else {
                supportSQLiteStatement.bindString(20, cloudDiskFile1.getCloudUserId());
            }
            supportSQLiteStatement.bindLong(21, cloudDiskFile1.getCloudType());
            supportSQLiteStatement.bindLong(22, cloudDiskFile1.getSort());
            supportSQLiteStatement.bindLong(23, cloudDiskFile1.getTopsort());
            if (cloudDiskFile1.getExtinfo() == null) {
                supportSQLiteStatement.bindNull(24);
            } else {
                supportSQLiteStatement.bindString(24, cloudDiskFile1.getExtinfo());
            }
            supportSQLiteStatement.bindLong(25, cloudDiskFile1.getDuration());
            if (cloudDiskFile1.getRestypevalue() == null) {
                supportSQLiteStatement.bindNull(26);
            } else {
                supportSQLiteStatement.bindString(26, cloudDiskFile1.getRestypevalue());
            }
            if (cloudDiskFile1.getCreator() == null) {
                supportSQLiteStatement.bindNull(27);
            } else {
                supportSQLiteStatement.bindString(27, cloudDiskFile1.getCreator());
            }
            if (cloudDiskFile1.getDeleteDate() == null) {
                supportSQLiteStatement.bindNull(28);
            } else {
                supportSQLiteStatement.bindString(28, cloudDiskFile1.getDeleteDate());
            }
            if (cloudDiskFile1.getExpireDate() == null) {
                supportSQLiteStatement.bindNull(29);
            } else {
                supportSQLiteStatement.bindString(29, cloudDiskFile1.getExpireDate());
            }
            FolderShare folderShare = cloudDiskFile1.shareInfo;
            if (folderShare != null) {
                if (folderShare.getOwner() == null) {
                    supportSQLiteStatement.bindNull(30);
                } else {
                    supportSQLiteStatement.bindString(30, folderShare.getOwner());
                }
                if (folderShare.getRestype() == null) {
                    supportSQLiteStatement.bindNull(31);
                } else {
                    supportSQLiteStatement.bindString(31, folderShare.getRestype());
                }
                if (folderShare.getFType() == null) {
                    supportSQLiteStatement.bindNull(32);
                } else {
                    supportSQLiteStatement.bindString(32, folderShare.getFType());
                }
                if (folderShare.getWeburl() == null) {
                    supportSQLiteStatement.bindNull(33);
                } else {
                    supportSQLiteStatement.bindString(33, folderShare.getWeburl());
                }
                if (folderShare.getName() == null) {
                    supportSQLiteStatement.bindNull(34);
                } else {
                    supportSQLiteStatement.bindString(34, folderShare.getName());
                }
                if (folderShare.getShareid() == null) {
                    supportSQLiteStatement.bindNull(35);
                } else {
                    supportSQLiteStatement.bindString(35, folderShare.getShareid());
                }
                if (folderShare.getEnd() == null) {
                    supportSQLiteStatement.bindNull(36);
                } else {
                    supportSQLiteStatement.bindString(36, folderShare.getEnd());
                }
                if (folderShare.getType() == null) {
                    supportSQLiteStatement.bindNull(37);
                } else {
                    supportSQLiteStatement.bindString(37, folderShare.getType());
                }
                supportSQLiteStatement.bindLong(38, folderShare.getBegin());
                FolderShare.C10330Rw rw2 = folderShare.getRw();
                if (rw2 != null) {
                    if (rw2.getJoinpage() == null) {
                        supportSQLiteStatement.bindNull(39);
                    } else {
                        supportSQLiteStatement.bindString(39, rw2.getJoinpage());
                    }
                    if (rw2.getInviteCode() == null) {
                        supportSQLiteStatement.bindNull(40);
                    } else {
                        supportSQLiteStatement.bindString(40, rw2.getInviteCode());
                    }
                    if (rw2.getShareid() == null) {
                        supportSQLiteStatement.bindNull(41);
                    } else {
                        supportSQLiteStatement.bindString(41, rw2.getShareid());
                    }
                    supportSQLiteStatement.bindLong(42, rw2.getStartTime());
                    supportSQLiteStatement.bindLong(43, rw2.getEndTime());
                    if (rw2.getResid() == null) {
                        supportSQLiteStatement.bindNull(44);
                    } else {
                        supportSQLiteStatement.bindString(44, rw2.getResid());
                    }
                    if (rw2.getEncryptedId() == null) {
                        supportSQLiteStatement.bindNull(45);
                    } else {
                        supportSQLiteStatement.bindString(45, rw2.getEncryptedId());
                    }
                } else {
                    supportSQLiteStatement.bindNull(39);
                    supportSQLiteStatement.bindNull(40);
                    supportSQLiteStatement.bindNull(41);
                    supportSQLiteStatement.bindNull(42);
                    supportSQLiteStatement.bindNull(43);
                    supportSQLiteStatement.bindNull(44);
                    supportSQLiteStatement.bindNull(45);
                }
            } else {
                supportSQLiteStatement.bindNull(30);
                supportSQLiteStatement.bindNull(31);
                supportSQLiteStatement.bindNull(32);
                supportSQLiteStatement.bindNull(33);
                supportSQLiteStatement.bindNull(34);
                supportSQLiteStatement.bindNull(35);
                supportSQLiteStatement.bindNull(36);
                supportSQLiteStatement.bindNull(37);
                supportSQLiteStatement.bindNull(38);
                supportSQLiteStatement.bindNull(39);
                supportSQLiteStatement.bindNull(40);
                supportSQLiteStatement.bindNull(41);
                supportSQLiteStatement.bindNull(42);
                supportSQLiteStatement.bindNull(43);
                supportSQLiteStatement.bindNull(44);
                supportSQLiteStatement.bindNull(45);
            }
            FolderAuthority folderAuthorization = cloudDiskFile1.getFolderAuthorization();
            if (folderAuthorization == null) {
                supportSQLiteStatement.bindNull(46);
                supportSQLiteStatement.bindNull(47);
                supportSQLiteStatement.bindNull(48);
                supportSQLiteStatement.bindNull(49);
                supportSQLiteStatement.bindNull(50);
                supportSQLiteStatement.bindNull(51);
                supportSQLiteStatement.bindNull(52);
                supportSQLiteStatement.bindNull(53);
                supportSQLiteStatement.bindNull(54);
                supportSQLiteStatement.bindNull(55);
                supportSQLiteStatement.bindNull(56);
                supportSQLiteStatement.bindNull(57);
                return;
            }
            supportSQLiteStatement.bindLong(46, folderAuthorization.getCreate());
            supportSQLiteStatement.bindLong(47, folderAuthorization.getDelete());
            supportSQLiteStatement.bindLong(48, folderAuthorization.getDownload());
            supportSQLiteStatement.bindLong(49, folderAuthorization.getEdit());
            supportSQLiteStatement.bindLong(50, folderAuthorization.getForward());
            supportSQLiteStatement.bindLong(51, folderAuthorization.getMove());
            supportSQLiteStatement.bindLong(52, folderAuthorization.getOpen());
            supportSQLiteStatement.bindLong(53, folderAuthorization.getRename());
            supportSQLiteStatement.bindLong(54, folderAuthorization.getRole());
            if (folderAuthorization.getRoleStr() == null) {
                supportSQLiteStatement.bindNull(55);
            } else {
                supportSQLiteStatement.bindString(55, folderAuthorization.getRoleStr());
            }
            supportSQLiteStatement.bindLong(56, folderAuthorization.getSave());
            supportSQLiteStatement.bindLong(57, folderAuthorization.getUpload());
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `cloud_disk` (`puid`,`size`,`uploadDate`,`crc`,`isfile`,`name`,`resid`,`objectId`,`downUrl`,`parentPath`,`isempty`,`suffix`,`thumbnail`,`local_path`,`preview`,`restype`,`filetype`,`filepath`,`cfid`,`cloudUserId`,`cloudType`,`sort`,`topsort`,`extinfo`,`duration`,`restypevalue`,`creator`,`deleteDate`,`expireDate`,`folder_share_owner`,`folder_share_restype`,`folder_share_fType`,`folder_share_weburl`,`folder_share_name`,`folder_share_shareid`,`folder_share_end`,`folder_share_type`,`folder_share_begin`,`folder_share_folder_share_rw_joinpage`,`folder_share_folder_share_rw_inviteCode`,`folder_share_folder_share_rw_shareid`,`folder_share_folder_share_rw_startTime`,`folder_share_folder_share_rw_endTime`,`folder_share_folder_share_rw_resid`,`folder_share_folder_share_rw_encryptedId`,`unit_folder_create`,`unit_folder_delete`,`unit_folder_download`,`unit_folder_edit`,`unit_folder_forward`,`unit_folder_move`,`unit_folder_open`,`unit_folder_rename`,`unit_folder_role`,`unit_folder_roleStr`,`unit_folder_save`,`unit_folder_upload`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.d$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM cloud_disk WHERE cloudUserId = ? AND cloudType = ? AND cfid = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.d$c */
    public class c implements Callable<List<CloudDiskFile1>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<CloudDiskFile1> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<CloudDiskFile1> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public c(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x037b  */
        /* JADX WARN: Removed duplicated region for block: B:102:0x037d A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x038a  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x038c A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0399  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x039b A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:113:0x03aa  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x03ae A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:118:0x03d1 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:154:0x04b4  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0509  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x050b A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:162:0x052f  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0533 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:166:0x0546  */
        /* JADX WARN: Removed duplicated region for block: B:167:0x054a A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:170:0x055d  */
        /* JADX WARN: Removed duplicated region for block: B:171:0x0561 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:174:0x0574  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0578 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:178:0x058d  */
        /* JADX WARN: Removed duplicated region for block: B:179:0x0591  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x059f  */
        /* JADX WARN: Removed duplicated region for block: B:183:0x05a3 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:186:0x05b6  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x05ba A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:190:0x05cd  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x05d1 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:194:0x05e4  */
        /* JADX WARN: Removed duplicated region for block: B:195:0x05e8 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:198:0x05fb  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x05ff A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:202:0x0612  */
        /* JADX WARN: Removed duplicated region for block: B:203:0x0616  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0624  */
        /* JADX WARN: Removed duplicated region for block: B:207:0x0628 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:210:0x063b  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x063f A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:214:0x0652  */
        /* JADX WARN: Removed duplicated region for block: B:215:0x0656 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:218:0x0669  */
        /* JADX WARN: Removed duplicated region for block: B:219:0x066d A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:222:0x0680  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x0684 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:226:0x0697  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x069b A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:230:0x06ae  */
        /* JADX WARN: Removed duplicated region for block: B:231:0x06b2 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:234:0x06c5  */
        /* JADX WARN: Removed duplicated region for block: B:235:0x06c9 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:238:0x06dc  */
        /* JADX WARN: Removed duplicated region for block: B:239:0x06e0 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:242:0x0714  */
        /* JADX WARN: Removed duplicated region for block: B:243:0x0718 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:246:0x0738  */
        /* JADX WARN: Removed duplicated region for block: B:247:0x073a A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:250:0x0749  */
        /* JADX WARN: Removed duplicated region for block: B:251:0x074d A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:254:0x0760  */
        /* JADX WARN: Removed duplicated region for block: B:255:0x0764 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:258:0x0777  */
        /* JADX WARN: Removed duplicated region for block: B:259:0x077b A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x029d A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x02c1  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x02d8  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x02dc A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x02ed  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x02ef A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:72:0x02fc  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x02fe A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x031c  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x031e A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x032b  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x032d A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x033f  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0341 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x034e  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0350 A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:93:0x035d  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x035f A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x036c  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x036e A[Catch: all -> 0x0287, TryCatch #0 {all -> 0x0287, blocks: (B:3:0x0013, B:4:0x0203, B:6:0x0209, B:8:0x020f, B:10:0x0215, B:12:0x021b, B:14:0x0221, B:16:0x0227, B:18:0x022d, B:20:0x0233, B:22:0x0239, B:24:0x023f, B:26:0x0245, B:28:0x024b, B:30:0x0251, B:32:0x0257, B:34:0x025f, B:36:0x0269, B:46:0x0297, B:48:0x029d, B:50:0x02a3, B:52:0x02a9, B:54:0x02af, B:56:0x02b5, B:58:0x02bb, B:83:0x0334, B:87:0x0345, B:91:0x0354, B:95:0x0363, B:99:0x0372, B:103:0x0381, B:107:0x0390, B:111:0x039f, B:115:0x03b6, B:116:0x03cb, B:118:0x03d1, B:120:0x03d9, B:122:0x03e1, B:124:0x03eb, B:126:0x03f5, B:128:0x03ff, B:130:0x0409, B:132:0x0413, B:134:0x041d, B:136:0x0427, B:138:0x0431, B:155:0x04bd, B:159:0x050f, B:160:0x0520, B:164:0x053b, B:168:0x0552, B:172:0x0569, B:176:0x0580, B:180:0x0594, B:184:0x05ab, B:188:0x05c2, B:192:0x05d9, B:196:0x05f0, B:200:0x0607, B:204:0x0619, B:208:0x0630, B:212:0x0647, B:216:0x065e, B:220:0x0675, B:224:0x068c, B:228:0x06a3, B:232:0x06ba, B:236:0x06d1, B:240:0x06e8, B:244:0x0720, B:248:0x073e, B:252:0x0755, B:256:0x076c, B:260:0x0783, B:259:0x077b, B:255:0x0764, B:251:0x074d, B:247:0x073a, B:243:0x0718, B:239:0x06e0, B:235:0x06c9, B:231:0x06b2, B:227:0x069b, B:223:0x0684, B:219:0x066d, B:215:0x0656, B:211:0x063f, B:207:0x0628, B:199:0x05ff, B:195:0x05e8, B:191:0x05d1, B:187:0x05ba, B:183:0x05a3, B:175:0x0578, B:171:0x0561, B:167:0x054a, B:163:0x0533, B:158:0x050b, B:114:0x03ae, B:110:0x039b, B:106:0x038c, B:102:0x037d, B:98:0x036e, B:94:0x035f, B:90:0x0350, B:86:0x0341, B:62:0x02cd, B:66:0x02e4, B:70:0x02f3, B:74:0x0302, B:78:0x0322, B:82:0x0331, B:81:0x032d, B:77:0x031e, B:73:0x02fe, B:69:0x02ef, B:65:0x02dc), top: B:266:0x0013 }] */
        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<CloudDiskFile1> call2() throws Exception {
            int i11;
            ArrayList arrayList;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            int i21;
            int i22;
            FolderShare folderShare;
            int i23;
            int i24;
            int i25;
            int i26;
            int i27;
            int i28;
            int i29;
            int i31;
            int i32;
            int i33;
            int i34;
            int i35;
            int i36;
            int i37;
            int i38;
            int i39;
            int i41;
            int i42;
            int i43;
            int i44;
            int i45;
            int i46;
            int i47;
            int i48;
            FolderAuthority folderAuthority;
            int i49;
            int i51;
            String string;
            int i52;
            int i53;
            String string2;
            int i54;
            int i55;
            String string3;
            int i56;
            int i57;
            String string4;
            int i58;
            boolean z11;
            int i59;
            int i61;
            String string5;
            int i62;
            int i63;
            String string6;
            int i64;
            int i65;
            String string7;
            int i66;
            int i67;
            String string8;
            int i68;
            int i69;
            String string9;
            int i71;
            boolean z12;
            int i72;
            int i73;
            String string10;
            int i74;
            int i75;
            String string11;
            int i76;
            int i77;
            String string12;
            int i78;
            int i79;
            String string13;
            int i81;
            String string14;
            int i82;
            String string15;
            int i83;
            String string16;
            int i84;
            String string17;
            int i85;
            String string18;
            int i86;
            int i87;
            String string19;
            int i88;
            int i89;
            String string20;
            int i91;
            String string21;
            int i92;
            String string22;
            int i93;
            FolderShare.C10330Rw c10330Rw;
            String string23;
            String string24;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C10380d.this.f35059a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "size");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uploadDate");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "crc");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isfile");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resid");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downUrl");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "parentPath");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isempty");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "suffix");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C12045c.f41447j);
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "local_path");
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "preview");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "restype");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filetype");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C12045c.f41444g);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cfid");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloudUserId");
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cloudType");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sort");
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topsort");
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extinfo");
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration");
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "restypevalue");
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "creator");
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "deleteDate");
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expireDate");
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_owner");
                int i94 = columnIndexOrThrow14;
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_restype");
                int i95 = columnIndexOrThrow13;
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_fType");
                int i96 = columnIndexOrThrow12;
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_weburl");
                int i97 = columnIndexOrThrow11;
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_name");
                int i98 = columnIndexOrThrow10;
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_shareid");
                int i99 = columnIndexOrThrow9;
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_end");
                int i100 = columnIndexOrThrow8;
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_type");
                int i101 = columnIndexOrThrow7;
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_begin");
                int i102 = columnIndexOrThrow6;
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_joinpage");
                int i103 = columnIndexOrThrow5;
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_inviteCode");
                int i104 = columnIndexOrThrow4;
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_shareid");
                int i105 = columnIndexOrThrow3;
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_startTime");
                int i106 = columnIndexOrThrow2;
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_endTime");
                int i107 = columnIndexOrThrow;
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_resid");
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "folder_share_folder_share_rw_encryptedId");
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_create");
                int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_delete");
                int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_download");
                int columnIndexOrThrow49 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_edit");
                int columnIndexOrThrow50 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_forward");
                int columnIndexOrThrow51 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_move");
                int columnIndexOrThrow52 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_open");
                int columnIndexOrThrow53 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_rename");
                int columnIndexOrThrow54 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_role");
                int columnIndexOrThrow55 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_roleStr");
                int columnIndexOrThrow56 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_save");
                int columnIndexOrThrow57 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unit_folder_upload");
                int i108 = columnIndexOrThrow43;
                ArrayList arrayList2 = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow30) && cursorQuery.isNull(columnIndexOrThrow31) && cursorQuery.isNull(columnIndexOrThrow32) && cursorQuery.isNull(columnIndexOrThrow33) && cursorQuery.isNull(columnIndexOrThrow34) && cursorQuery.isNull(columnIndexOrThrow35) && cursorQuery.isNull(columnIndexOrThrow36) && cursorQuery.isNull(columnIndexOrThrow37) && cursorQuery.isNull(columnIndexOrThrow38) && cursorQuery.isNull(columnIndexOrThrow39) && cursorQuery.isNull(columnIndexOrThrow40) && cursorQuery.isNull(columnIndexOrThrow41) && cursorQuery.isNull(columnIndexOrThrow42)) {
                        i11 = i108;
                        if (cursorQuery.isNull(i11)) {
                            arrayList = arrayList2;
                            i12 = columnIndexOrThrow44;
                            if (cursorQuery.isNull(i12)) {
                                i13 = columnIndexOrThrow38;
                                i14 = columnIndexOrThrow45;
                                if (cursorQuery.isNull(i14)) {
                                    i15 = i12;
                                    i18 = columnIndexOrThrow32;
                                    i17 = columnIndexOrThrow41;
                                    i16 = columnIndexOrThrow39;
                                    i23 = i13;
                                    folderShare = null;
                                    i19 = columnIndexOrThrow31;
                                    i21 = columnIndexOrThrow40;
                                    i22 = columnIndexOrThrow37;
                                    i24 = columnIndexOrThrow46;
                                    if (cursorQuery.isNull(i24)) {
                                        i25 = i23;
                                        i26 = columnIndexOrThrow47;
                                        i27 = columnIndexOrThrow48;
                                        i28 = columnIndexOrThrow49;
                                    } else {
                                        i26 = columnIndexOrThrow47;
                                        if (cursorQuery.isNull(i26)) {
                                            i27 = columnIndexOrThrow48;
                                            if (cursorQuery.isNull(i27)) {
                                                i25 = i23;
                                                i28 = columnIndexOrThrow49;
                                                if (cursorQuery.isNull(i28)) {
                                                    i29 = columnIndexOrThrow30;
                                                    i33 = columnIndexOrThrow50;
                                                    if (cursorQuery.isNull(i33)) {
                                                        i31 = i11;
                                                        i34 = columnIndexOrThrow51;
                                                        if (cursorQuery.isNull(i34)) {
                                                            i32 = columnIndexOrThrow42;
                                                            i35 = columnIndexOrThrow52;
                                                            if (cursorQuery.isNull(i35)) {
                                                                i36 = i22;
                                                                i39 = columnIndexOrThrow53;
                                                                if (cursorQuery.isNull(i39)) {
                                                                    i37 = i21;
                                                                    i41 = columnIndexOrThrow54;
                                                                    if (cursorQuery.isNull(i41)) {
                                                                        i38 = i14;
                                                                        i42 = columnIndexOrThrow55;
                                                                        if (cursorQuery.isNull(i42)) {
                                                                            i44 = columnIndexOrThrow36;
                                                                            i45 = columnIndexOrThrow56;
                                                                            if (cursorQuery.isNull(i45)) {
                                                                                i43 = columnIndexOrThrow35;
                                                                                i46 = columnIndexOrThrow57;
                                                                                if (cursorQuery.isNull(i46)) {
                                                                                    i48 = columnIndexOrThrow34;
                                                                                    i47 = columnIndexOrThrow33;
                                                                                    folderAuthority = null;
                                                                                } else {
                                                                                    i48 = columnIndexOrThrow34;
                                                                                    folderAuthority = new FolderAuthority();
                                                                                    i47 = columnIndexOrThrow33;
                                                                                    folderAuthority.setCreate(cursorQuery.getInt(i24));
                                                                                    folderAuthority.setDelete(cursorQuery.getInt(i26));
                                                                                    folderAuthority.setDownload(cursorQuery.getInt(i27));
                                                                                    folderAuthority.setEdit(cursorQuery.getInt(i28));
                                                                                    folderAuthority.setForward(cursorQuery.getInt(i33));
                                                                                    folderAuthority.setMove(cursorQuery.getInt(i34));
                                                                                    folderAuthority.setOpen(cursorQuery.getInt(i35));
                                                                                    folderAuthority.setRename(cursorQuery.getInt(i39));
                                                                                    folderAuthority.setRole(cursorQuery.getInt(i41));
                                                                                    folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                                                                    folderAuthority.setSave(cursorQuery.getInt(i45));
                                                                                    folderAuthority.setUpload(cursorQuery.getInt(i46));
                                                                                }
                                                                                CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
                                                                                int i109 = i28;
                                                                                i49 = i107;
                                                                                if (cursorQuery.isNull(i49)) {
                                                                                    i51 = i49;
                                                                                    string = cursorQuery.getString(i49);
                                                                                } else {
                                                                                    i51 = i49;
                                                                                    string = null;
                                                                                }
                                                                                cloudDiskFile1.setPuid(string);
                                                                                i52 = i106;
                                                                                if (cursorQuery.isNull(i52)) {
                                                                                    i53 = i52;
                                                                                    string2 = cursorQuery.getString(i52);
                                                                                } else {
                                                                                    i53 = i52;
                                                                                    string2 = null;
                                                                                }
                                                                                cloudDiskFile1.setSize(string2);
                                                                                i54 = i105;
                                                                                if (cursorQuery.isNull(i54)) {
                                                                                    i55 = i54;
                                                                                    string3 = cursorQuery.getString(i54);
                                                                                } else {
                                                                                    i55 = i54;
                                                                                    string3 = null;
                                                                                }
                                                                                cloudDiskFile1.setUploadDate(string3);
                                                                                i56 = i104;
                                                                                if (cursorQuery.isNull(i56)) {
                                                                                    i57 = i56;
                                                                                    string4 = cursorQuery.getString(i56);
                                                                                } else {
                                                                                    i57 = i56;
                                                                                    string4 = null;
                                                                                }
                                                                                cloudDiskFile1.setCrc(string4);
                                                                                i58 = i103;
                                                                                if (cursorQuery.getInt(i58) == 0) {
                                                                                    i103 = i58;
                                                                                    z11 = true;
                                                                                } else {
                                                                                    i103 = i58;
                                                                                    z11 = false;
                                                                                }
                                                                                cloudDiskFile1.setIsfile(z11);
                                                                                i59 = i102;
                                                                                if (cursorQuery.isNull(i59)) {
                                                                                    i61 = i59;
                                                                                    string5 = cursorQuery.getString(i59);
                                                                                } else {
                                                                                    i61 = i59;
                                                                                    string5 = null;
                                                                                }
                                                                                cloudDiskFile1.setName(string5);
                                                                                i62 = i101;
                                                                                if (cursorQuery.isNull(i62)) {
                                                                                    i63 = i62;
                                                                                    string6 = cursorQuery.getString(i62);
                                                                                } else {
                                                                                    i63 = i62;
                                                                                    string6 = null;
                                                                                }
                                                                                cloudDiskFile1.setResid(string6);
                                                                                i64 = i100;
                                                                                if (cursorQuery.isNull(i64)) {
                                                                                    i65 = i64;
                                                                                    string7 = cursorQuery.getString(i64);
                                                                                } else {
                                                                                    i65 = i64;
                                                                                    string7 = null;
                                                                                }
                                                                                cloudDiskFile1.setObjectId(string7);
                                                                                i66 = i99;
                                                                                if (cursorQuery.isNull(i66)) {
                                                                                    i67 = i66;
                                                                                    string8 = cursorQuery.getString(i66);
                                                                                } else {
                                                                                    i67 = i66;
                                                                                    string8 = null;
                                                                                }
                                                                                cloudDiskFile1.setDownUrl(string8);
                                                                                i68 = i98;
                                                                                if (cursorQuery.isNull(i68)) {
                                                                                    i69 = i68;
                                                                                    string9 = cursorQuery.getString(i68);
                                                                                } else {
                                                                                    i69 = i68;
                                                                                    string9 = null;
                                                                                }
                                                                                cloudDiskFile1.setParentPath(string9);
                                                                                i71 = i97;
                                                                                if (cursorQuery.getInt(i71) == 0) {
                                                                                    i97 = i71;
                                                                                    z12 = true;
                                                                                } else {
                                                                                    i97 = i71;
                                                                                    z12 = false;
                                                                                }
                                                                                cloudDiskFile1.setIsempty(z12);
                                                                                i72 = i96;
                                                                                if (cursorQuery.isNull(i72)) {
                                                                                    i73 = i72;
                                                                                    string10 = cursorQuery.getString(i72);
                                                                                } else {
                                                                                    i73 = i72;
                                                                                    string10 = null;
                                                                                }
                                                                                cloudDiskFile1.setSuffix(string10);
                                                                                i74 = i95;
                                                                                if (cursorQuery.isNull(i74)) {
                                                                                    i75 = i74;
                                                                                    string11 = cursorQuery.getString(i74);
                                                                                } else {
                                                                                    i75 = i74;
                                                                                    string11 = null;
                                                                                }
                                                                                cloudDiskFile1.setThumbnail(string11);
                                                                                i76 = i94;
                                                                                if (cursorQuery.isNull(i76)) {
                                                                                    i77 = i76;
                                                                                    string12 = cursorQuery.getString(i76);
                                                                                } else {
                                                                                    i77 = i76;
                                                                                    string12 = null;
                                                                                }
                                                                                cloudDiskFile1.setLocal_path(string12);
                                                                                i78 = columnIndexOrThrow15;
                                                                                if (cursorQuery.isNull(i78)) {
                                                                                    i79 = i78;
                                                                                    string13 = cursorQuery.getString(i78);
                                                                                } else {
                                                                                    i79 = i78;
                                                                                    string13 = null;
                                                                                }
                                                                                cloudDiskFile1.setPreview(string13);
                                                                                i81 = columnIndexOrThrow16;
                                                                                if (cursorQuery.isNull(i81)) {
                                                                                    columnIndexOrThrow16 = i81;
                                                                                    string14 = cursorQuery.getString(i81);
                                                                                } else {
                                                                                    columnIndexOrThrow16 = i81;
                                                                                    string14 = null;
                                                                                }
                                                                                cloudDiskFile1.setRestype(string14);
                                                                                i82 = columnIndexOrThrow17;
                                                                                if (cursorQuery.isNull(i82)) {
                                                                                    columnIndexOrThrow17 = i82;
                                                                                    string15 = cursorQuery.getString(i82);
                                                                                } else {
                                                                                    columnIndexOrThrow17 = i82;
                                                                                    string15 = null;
                                                                                }
                                                                                cloudDiskFile1.setFiletype(string15);
                                                                                i83 = columnIndexOrThrow18;
                                                                                if (cursorQuery.isNull(i83)) {
                                                                                    columnIndexOrThrow18 = i83;
                                                                                    string16 = cursorQuery.getString(i83);
                                                                                } else {
                                                                                    columnIndexOrThrow18 = i83;
                                                                                    string16 = null;
                                                                                }
                                                                                cloudDiskFile1.setFilepath(string16);
                                                                                i84 = columnIndexOrThrow19;
                                                                                if (cursorQuery.isNull(i84)) {
                                                                                    columnIndexOrThrow19 = i84;
                                                                                    string17 = cursorQuery.getString(i84);
                                                                                } else {
                                                                                    columnIndexOrThrow19 = i84;
                                                                                    string17 = null;
                                                                                }
                                                                                cloudDiskFile1.setCfid(string17);
                                                                                i85 = columnIndexOrThrow20;
                                                                                if (cursorQuery.isNull(i85)) {
                                                                                    columnIndexOrThrow20 = i85;
                                                                                    string18 = cursorQuery.getString(i85);
                                                                                } else {
                                                                                    columnIndexOrThrow20 = i85;
                                                                                    string18 = null;
                                                                                }
                                                                                cloudDiskFile1.setCloudUserId(string18);
                                                                                int i110 = i33;
                                                                                int i111 = columnIndexOrThrow21;
                                                                                cloudDiskFile1.setCloudType(cursorQuery.getInt(i111));
                                                                                int i112 = columnIndexOrThrow22;
                                                                                int i113 = i26;
                                                                                cloudDiskFile1.setSort(cursorQuery.getLong(i112));
                                                                                int i114 = columnIndexOrThrow23;
                                                                                cloudDiskFile1.setTopsort(cursorQuery.getInt(i114));
                                                                                i86 = columnIndexOrThrow24;
                                                                                if (cursorQuery.isNull(i86)) {
                                                                                    i87 = i111;
                                                                                    string19 = cursorQuery.getString(i86);
                                                                                } else {
                                                                                    i87 = i111;
                                                                                    string19 = null;
                                                                                }
                                                                                cloudDiskFile1.setExtinfo(string19);
                                                                                columnIndexOrThrow23 = i114;
                                                                                int i115 = columnIndexOrThrow25;
                                                                                cloudDiskFile1.setDuration(cursorQuery.getLong(i115));
                                                                                int i116 = columnIndexOrThrow26;
                                                                                cloudDiskFile1.setRestypevalue(!cursorQuery.isNull(i116) ? null : cursorQuery.getString(i116));
                                                                                i88 = columnIndexOrThrow27;
                                                                                if (cursorQuery.isNull(i88)) {
                                                                                    i89 = i115;
                                                                                    string20 = cursorQuery.getString(i88);
                                                                                } else {
                                                                                    i89 = i115;
                                                                                    string20 = null;
                                                                                }
                                                                                cloudDiskFile1.setCreator(string20);
                                                                                i91 = columnIndexOrThrow28;
                                                                                if (cursorQuery.isNull(i91)) {
                                                                                    columnIndexOrThrow28 = i91;
                                                                                    string21 = cursorQuery.getString(i91);
                                                                                } else {
                                                                                    columnIndexOrThrow28 = i91;
                                                                                    string21 = null;
                                                                                }
                                                                                cloudDiskFile1.setDeleteDate(string21);
                                                                                i92 = columnIndexOrThrow29;
                                                                                if (cursorQuery.isNull(i92)) {
                                                                                    columnIndexOrThrow29 = i92;
                                                                                    string22 = cursorQuery.getString(i92);
                                                                                } else {
                                                                                    columnIndexOrThrow29 = i92;
                                                                                    string22 = null;
                                                                                }
                                                                                cloudDiskFile1.setExpireDate(string22);
                                                                                cloudDiskFile1.shareInfo = folderShare;
                                                                                cloudDiskFile1.setFolderAuthorization(folderAuthority);
                                                                                arrayList2 = arrayList;
                                                                                arrayList2.add(cloudDiskFile1);
                                                                                columnIndexOrThrow22 = i112;
                                                                                columnIndexOrThrow30 = i29;
                                                                                columnIndexOrThrow47 = i113;
                                                                                columnIndexOrThrow26 = i116;
                                                                                i104 = i57;
                                                                                i105 = i55;
                                                                                i106 = i53;
                                                                                columnIndexOrThrow32 = i18;
                                                                                i108 = i31;
                                                                                columnIndexOrThrow45 = i38;
                                                                                columnIndexOrThrow34 = i48;
                                                                                columnIndexOrThrow33 = i47;
                                                                                columnIndexOrThrow41 = i17;
                                                                                i107 = i51;
                                                                                columnIndexOrThrow52 = i35;
                                                                                columnIndexOrThrow55 = i42;
                                                                                columnIndexOrThrow48 = i27;
                                                                                columnIndexOrThrow56 = i45;
                                                                                columnIndexOrThrow38 = i25;
                                                                                columnIndexOrThrow42 = i32;
                                                                                columnIndexOrThrow37 = i36;
                                                                                columnIndexOrThrow36 = i44;
                                                                                columnIndexOrThrow49 = i109;
                                                                                columnIndexOrThrow53 = i39;
                                                                                columnIndexOrThrow57 = i46;
                                                                                columnIndexOrThrow50 = i110;
                                                                                columnIndexOrThrow46 = i24;
                                                                                columnIndexOrThrow21 = i87;
                                                                                columnIndexOrThrow24 = i86;
                                                                                columnIndexOrThrow25 = i89;
                                                                                columnIndexOrThrow15 = i79;
                                                                                i94 = i77;
                                                                                i95 = i75;
                                                                                i96 = i73;
                                                                                i98 = i69;
                                                                                i99 = i67;
                                                                                i100 = i65;
                                                                                i101 = i63;
                                                                                columnIndexOrThrow40 = i37;
                                                                                columnIndexOrThrow35 = i43;
                                                                                i102 = i61;
                                                                                columnIndexOrThrow27 = i88;
                                                                                columnIndexOrThrow51 = i34;
                                                                                columnIndexOrThrow54 = i41;
                                                                                columnIndexOrThrow31 = i19;
                                                                                columnIndexOrThrow39 = i16;
                                                                                columnIndexOrThrow44 = i15;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                i43 = columnIndexOrThrow35;
                                                                i46 = columnIndexOrThrow57;
                                                                i48 = columnIndexOrThrow34;
                                                                folderAuthority = new FolderAuthority();
                                                                i47 = columnIndexOrThrow33;
                                                                folderAuthority.setCreate(cursorQuery.getInt(i24));
                                                                folderAuthority.setDelete(cursorQuery.getInt(i26));
                                                                folderAuthority.setDownload(cursorQuery.getInt(i27));
                                                                folderAuthority.setEdit(cursorQuery.getInt(i28));
                                                                folderAuthority.setForward(cursorQuery.getInt(i33));
                                                                folderAuthority.setMove(cursorQuery.getInt(i34));
                                                                folderAuthority.setOpen(cursorQuery.getInt(i35));
                                                                folderAuthority.setRename(cursorQuery.getInt(i39));
                                                                folderAuthority.setRole(cursorQuery.getInt(i41));
                                                                folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                                                folderAuthority.setSave(cursorQuery.getInt(i45));
                                                                folderAuthority.setUpload(cursorQuery.getInt(i46));
                                                                CloudDiskFile1 cloudDiskFile12 = new CloudDiskFile1();
                                                                int i1092 = i28;
                                                                i49 = i107;
                                                                if (cursorQuery.isNull(i49)) {
                                                                }
                                                                cloudDiskFile12.setPuid(string);
                                                                i52 = i106;
                                                                if (cursorQuery.isNull(i52)) {
                                                                }
                                                                cloudDiskFile12.setSize(string2);
                                                                i54 = i105;
                                                                if (cursorQuery.isNull(i54)) {
                                                                }
                                                                cloudDiskFile12.setUploadDate(string3);
                                                                i56 = i104;
                                                                if (cursorQuery.isNull(i56)) {
                                                                }
                                                                cloudDiskFile12.setCrc(string4);
                                                                i58 = i103;
                                                                if (cursorQuery.getInt(i58) == 0) {
                                                                }
                                                                cloudDiskFile12.setIsfile(z11);
                                                                i59 = i102;
                                                                if (cursorQuery.isNull(i59)) {
                                                                }
                                                                cloudDiskFile12.setName(string5);
                                                                i62 = i101;
                                                                if (cursorQuery.isNull(i62)) {
                                                                }
                                                                cloudDiskFile12.setResid(string6);
                                                                i64 = i100;
                                                                if (cursorQuery.isNull(i64)) {
                                                                }
                                                                cloudDiskFile12.setObjectId(string7);
                                                                i66 = i99;
                                                                if (cursorQuery.isNull(i66)) {
                                                                }
                                                                cloudDiskFile12.setDownUrl(string8);
                                                                i68 = i98;
                                                                if (cursorQuery.isNull(i68)) {
                                                                }
                                                                cloudDiskFile12.setParentPath(string9);
                                                                i71 = i97;
                                                                if (cursorQuery.getInt(i71) == 0) {
                                                                }
                                                                cloudDiskFile12.setIsempty(z12);
                                                                i72 = i96;
                                                                if (cursorQuery.isNull(i72)) {
                                                                }
                                                                cloudDiskFile12.setSuffix(string10);
                                                                i74 = i95;
                                                                if (cursorQuery.isNull(i74)) {
                                                                }
                                                                cloudDiskFile12.setThumbnail(string11);
                                                                i76 = i94;
                                                                if (cursorQuery.isNull(i76)) {
                                                                }
                                                                cloudDiskFile12.setLocal_path(string12);
                                                                i78 = columnIndexOrThrow15;
                                                                if (cursorQuery.isNull(i78)) {
                                                                }
                                                                cloudDiskFile12.setPreview(string13);
                                                                i81 = columnIndexOrThrow16;
                                                                if (cursorQuery.isNull(i81)) {
                                                                }
                                                                cloudDiskFile12.setRestype(string14);
                                                                i82 = columnIndexOrThrow17;
                                                                if (cursorQuery.isNull(i82)) {
                                                                }
                                                                cloudDiskFile12.setFiletype(string15);
                                                                i83 = columnIndexOrThrow18;
                                                                if (cursorQuery.isNull(i83)) {
                                                                }
                                                                cloudDiskFile12.setFilepath(string16);
                                                                i84 = columnIndexOrThrow19;
                                                                if (cursorQuery.isNull(i84)) {
                                                                }
                                                                cloudDiskFile12.setCfid(string17);
                                                                i85 = columnIndexOrThrow20;
                                                                if (cursorQuery.isNull(i85)) {
                                                                }
                                                                cloudDiskFile12.setCloudUserId(string18);
                                                                int i1102 = i33;
                                                                int i1112 = columnIndexOrThrow21;
                                                                cloudDiskFile12.setCloudType(cursorQuery.getInt(i1112));
                                                                int i1122 = columnIndexOrThrow22;
                                                                int i1132 = i26;
                                                                cloudDiskFile12.setSort(cursorQuery.getLong(i1122));
                                                                int i1142 = columnIndexOrThrow23;
                                                                cloudDiskFile12.setTopsort(cursorQuery.getInt(i1142));
                                                                i86 = columnIndexOrThrow24;
                                                                if (cursorQuery.isNull(i86)) {
                                                                }
                                                                cloudDiskFile12.setExtinfo(string19);
                                                                columnIndexOrThrow23 = i1142;
                                                                int i1152 = columnIndexOrThrow25;
                                                                cloudDiskFile12.setDuration(cursorQuery.getLong(i1152));
                                                                int i1162 = columnIndexOrThrow26;
                                                                cloudDiskFile12.setRestypevalue(!cursorQuery.isNull(i1162) ? null : cursorQuery.getString(i1162));
                                                                i88 = columnIndexOrThrow27;
                                                                if (cursorQuery.isNull(i88)) {
                                                                }
                                                                cloudDiskFile12.setCreator(string20);
                                                                i91 = columnIndexOrThrow28;
                                                                if (cursorQuery.isNull(i91)) {
                                                                }
                                                                cloudDiskFile12.setDeleteDate(string21);
                                                                i92 = columnIndexOrThrow29;
                                                                if (cursorQuery.isNull(i92)) {
                                                                }
                                                                cloudDiskFile12.setExpireDate(string22);
                                                                cloudDiskFile12.shareInfo = folderShare;
                                                                cloudDiskFile12.setFolderAuthorization(folderAuthority);
                                                                arrayList2 = arrayList;
                                                                arrayList2.add(cloudDiskFile12);
                                                                columnIndexOrThrow22 = i1122;
                                                                columnIndexOrThrow30 = i29;
                                                                columnIndexOrThrow47 = i1132;
                                                                columnIndexOrThrow26 = i1162;
                                                                i104 = i57;
                                                                i105 = i55;
                                                                i106 = i53;
                                                                columnIndexOrThrow32 = i18;
                                                                i108 = i31;
                                                                columnIndexOrThrow45 = i38;
                                                                columnIndexOrThrow34 = i48;
                                                                columnIndexOrThrow33 = i47;
                                                                columnIndexOrThrow41 = i17;
                                                                i107 = i51;
                                                                columnIndexOrThrow52 = i35;
                                                                columnIndexOrThrow55 = i42;
                                                                columnIndexOrThrow48 = i27;
                                                                columnIndexOrThrow56 = i45;
                                                                columnIndexOrThrow38 = i25;
                                                                columnIndexOrThrow42 = i32;
                                                                columnIndexOrThrow37 = i36;
                                                                columnIndexOrThrow36 = i44;
                                                                columnIndexOrThrow49 = i1092;
                                                                columnIndexOrThrow53 = i39;
                                                                columnIndexOrThrow57 = i46;
                                                                columnIndexOrThrow50 = i1102;
                                                                columnIndexOrThrow46 = i24;
                                                                columnIndexOrThrow21 = i87;
                                                                columnIndexOrThrow24 = i86;
                                                                columnIndexOrThrow25 = i89;
                                                                columnIndexOrThrow15 = i79;
                                                                i94 = i77;
                                                                i95 = i75;
                                                                i96 = i73;
                                                                i98 = i69;
                                                                i99 = i67;
                                                                i100 = i65;
                                                                i101 = i63;
                                                                columnIndexOrThrow40 = i37;
                                                                columnIndexOrThrow35 = i43;
                                                                i102 = i61;
                                                                columnIndexOrThrow27 = i88;
                                                                columnIndexOrThrow51 = i34;
                                                                columnIndexOrThrow54 = i41;
                                                                columnIndexOrThrow31 = i19;
                                                                columnIndexOrThrow39 = i16;
                                                                columnIndexOrThrow44 = i15;
                                                            }
                                                            i44 = columnIndexOrThrow36;
                                                            i43 = columnIndexOrThrow35;
                                                            i45 = columnIndexOrThrow56;
                                                            i46 = columnIndexOrThrow57;
                                                            i48 = columnIndexOrThrow34;
                                                            folderAuthority = new FolderAuthority();
                                                            i47 = columnIndexOrThrow33;
                                                            folderAuthority.setCreate(cursorQuery.getInt(i24));
                                                            folderAuthority.setDelete(cursorQuery.getInt(i26));
                                                            folderAuthority.setDownload(cursorQuery.getInt(i27));
                                                            folderAuthority.setEdit(cursorQuery.getInt(i28));
                                                            folderAuthority.setForward(cursorQuery.getInt(i33));
                                                            folderAuthority.setMove(cursorQuery.getInt(i34));
                                                            folderAuthority.setOpen(cursorQuery.getInt(i35));
                                                            folderAuthority.setRename(cursorQuery.getInt(i39));
                                                            folderAuthority.setRole(cursorQuery.getInt(i41));
                                                            folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                                            folderAuthority.setSave(cursorQuery.getInt(i45));
                                                            folderAuthority.setUpload(cursorQuery.getInt(i46));
                                                            CloudDiskFile1 cloudDiskFile122 = new CloudDiskFile1();
                                                            int i10922 = i28;
                                                            i49 = i107;
                                                            if (cursorQuery.isNull(i49)) {
                                                            }
                                                            cloudDiskFile122.setPuid(string);
                                                            i52 = i106;
                                                            if (cursorQuery.isNull(i52)) {
                                                            }
                                                            cloudDiskFile122.setSize(string2);
                                                            i54 = i105;
                                                            if (cursorQuery.isNull(i54)) {
                                                            }
                                                            cloudDiskFile122.setUploadDate(string3);
                                                            i56 = i104;
                                                            if (cursorQuery.isNull(i56)) {
                                                            }
                                                            cloudDiskFile122.setCrc(string4);
                                                            i58 = i103;
                                                            if (cursorQuery.getInt(i58) == 0) {
                                                            }
                                                            cloudDiskFile122.setIsfile(z11);
                                                            i59 = i102;
                                                            if (cursorQuery.isNull(i59)) {
                                                            }
                                                            cloudDiskFile122.setName(string5);
                                                            i62 = i101;
                                                            if (cursorQuery.isNull(i62)) {
                                                            }
                                                            cloudDiskFile122.setResid(string6);
                                                            i64 = i100;
                                                            if (cursorQuery.isNull(i64)) {
                                                            }
                                                            cloudDiskFile122.setObjectId(string7);
                                                            i66 = i99;
                                                            if (cursorQuery.isNull(i66)) {
                                                            }
                                                            cloudDiskFile122.setDownUrl(string8);
                                                            i68 = i98;
                                                            if (cursorQuery.isNull(i68)) {
                                                            }
                                                            cloudDiskFile122.setParentPath(string9);
                                                            i71 = i97;
                                                            if (cursorQuery.getInt(i71) == 0) {
                                                            }
                                                            cloudDiskFile122.setIsempty(z12);
                                                            i72 = i96;
                                                            if (cursorQuery.isNull(i72)) {
                                                            }
                                                            cloudDiskFile122.setSuffix(string10);
                                                            i74 = i95;
                                                            if (cursorQuery.isNull(i74)) {
                                                            }
                                                            cloudDiskFile122.setThumbnail(string11);
                                                            i76 = i94;
                                                            if (cursorQuery.isNull(i76)) {
                                                            }
                                                            cloudDiskFile122.setLocal_path(string12);
                                                            i78 = columnIndexOrThrow15;
                                                            if (cursorQuery.isNull(i78)) {
                                                            }
                                                            cloudDiskFile122.setPreview(string13);
                                                            i81 = columnIndexOrThrow16;
                                                            if (cursorQuery.isNull(i81)) {
                                                            }
                                                            cloudDiskFile122.setRestype(string14);
                                                            i82 = columnIndexOrThrow17;
                                                            if (cursorQuery.isNull(i82)) {
                                                            }
                                                            cloudDiskFile122.setFiletype(string15);
                                                            i83 = columnIndexOrThrow18;
                                                            if (cursorQuery.isNull(i83)) {
                                                            }
                                                            cloudDiskFile122.setFilepath(string16);
                                                            i84 = columnIndexOrThrow19;
                                                            if (cursorQuery.isNull(i84)) {
                                                            }
                                                            cloudDiskFile122.setCfid(string17);
                                                            i85 = columnIndexOrThrow20;
                                                            if (cursorQuery.isNull(i85)) {
                                                            }
                                                            cloudDiskFile122.setCloudUserId(string18);
                                                            int i11022 = i33;
                                                            int i11122 = columnIndexOrThrow21;
                                                            cloudDiskFile122.setCloudType(cursorQuery.getInt(i11122));
                                                            int i11222 = columnIndexOrThrow22;
                                                            int i11322 = i26;
                                                            cloudDiskFile122.setSort(cursorQuery.getLong(i11222));
                                                            int i11422 = columnIndexOrThrow23;
                                                            cloudDiskFile122.setTopsort(cursorQuery.getInt(i11422));
                                                            i86 = columnIndexOrThrow24;
                                                            if (cursorQuery.isNull(i86)) {
                                                            }
                                                            cloudDiskFile122.setExtinfo(string19);
                                                            columnIndexOrThrow23 = i11422;
                                                            int i11522 = columnIndexOrThrow25;
                                                            cloudDiskFile122.setDuration(cursorQuery.getLong(i11522));
                                                            int i11622 = columnIndexOrThrow26;
                                                            cloudDiskFile122.setRestypevalue(!cursorQuery.isNull(i11622) ? null : cursorQuery.getString(i11622));
                                                            i88 = columnIndexOrThrow27;
                                                            if (cursorQuery.isNull(i88)) {
                                                            }
                                                            cloudDiskFile122.setCreator(string20);
                                                            i91 = columnIndexOrThrow28;
                                                            if (cursorQuery.isNull(i91)) {
                                                            }
                                                            cloudDiskFile122.setDeleteDate(string21);
                                                            i92 = columnIndexOrThrow29;
                                                            if (cursorQuery.isNull(i92)) {
                                                            }
                                                            cloudDiskFile122.setExpireDate(string22);
                                                            cloudDiskFile122.shareInfo = folderShare;
                                                            cloudDiskFile122.setFolderAuthorization(folderAuthority);
                                                            arrayList2 = arrayList;
                                                            arrayList2.add(cloudDiskFile122);
                                                            columnIndexOrThrow22 = i11222;
                                                            columnIndexOrThrow30 = i29;
                                                            columnIndexOrThrow47 = i11322;
                                                            columnIndexOrThrow26 = i11622;
                                                            i104 = i57;
                                                            i105 = i55;
                                                            i106 = i53;
                                                            columnIndexOrThrow32 = i18;
                                                            i108 = i31;
                                                            columnIndexOrThrow45 = i38;
                                                            columnIndexOrThrow34 = i48;
                                                            columnIndexOrThrow33 = i47;
                                                            columnIndexOrThrow41 = i17;
                                                            i107 = i51;
                                                            columnIndexOrThrow52 = i35;
                                                            columnIndexOrThrow55 = i42;
                                                            columnIndexOrThrow48 = i27;
                                                            columnIndexOrThrow56 = i45;
                                                            columnIndexOrThrow38 = i25;
                                                            columnIndexOrThrow42 = i32;
                                                            columnIndexOrThrow37 = i36;
                                                            columnIndexOrThrow36 = i44;
                                                            columnIndexOrThrow49 = i10922;
                                                            columnIndexOrThrow53 = i39;
                                                            columnIndexOrThrow57 = i46;
                                                            columnIndexOrThrow50 = i11022;
                                                            columnIndexOrThrow46 = i24;
                                                            columnIndexOrThrow21 = i87;
                                                            columnIndexOrThrow24 = i86;
                                                            columnIndexOrThrow25 = i89;
                                                            columnIndexOrThrow15 = i79;
                                                            i94 = i77;
                                                            i95 = i75;
                                                            i96 = i73;
                                                            i98 = i69;
                                                            i99 = i67;
                                                            i100 = i65;
                                                            i101 = i63;
                                                            columnIndexOrThrow40 = i37;
                                                            columnIndexOrThrow35 = i43;
                                                            i102 = i61;
                                                            columnIndexOrThrow27 = i88;
                                                            columnIndexOrThrow51 = i34;
                                                            columnIndexOrThrow54 = i41;
                                                            columnIndexOrThrow31 = i19;
                                                            columnIndexOrThrow39 = i16;
                                                            columnIndexOrThrow44 = i15;
                                                        }
                                                        i38 = i14;
                                                        i44 = columnIndexOrThrow36;
                                                        i43 = columnIndexOrThrow35;
                                                        i42 = columnIndexOrThrow55;
                                                        i45 = columnIndexOrThrow56;
                                                        i46 = columnIndexOrThrow57;
                                                        i48 = columnIndexOrThrow34;
                                                        folderAuthority = new FolderAuthority();
                                                        i47 = columnIndexOrThrow33;
                                                        folderAuthority.setCreate(cursorQuery.getInt(i24));
                                                        folderAuthority.setDelete(cursorQuery.getInt(i26));
                                                        folderAuthority.setDownload(cursorQuery.getInt(i27));
                                                        folderAuthority.setEdit(cursorQuery.getInt(i28));
                                                        folderAuthority.setForward(cursorQuery.getInt(i33));
                                                        folderAuthority.setMove(cursorQuery.getInt(i34));
                                                        folderAuthority.setOpen(cursorQuery.getInt(i35));
                                                        folderAuthority.setRename(cursorQuery.getInt(i39));
                                                        folderAuthority.setRole(cursorQuery.getInt(i41));
                                                        folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                                        folderAuthority.setSave(cursorQuery.getInt(i45));
                                                        folderAuthority.setUpload(cursorQuery.getInt(i46));
                                                        CloudDiskFile1 cloudDiskFile1222 = new CloudDiskFile1();
                                                        int i109222 = i28;
                                                        i49 = i107;
                                                        if (cursorQuery.isNull(i49)) {
                                                        }
                                                        cloudDiskFile1222.setPuid(string);
                                                        i52 = i106;
                                                        if (cursorQuery.isNull(i52)) {
                                                        }
                                                        cloudDiskFile1222.setSize(string2);
                                                        i54 = i105;
                                                        if (cursorQuery.isNull(i54)) {
                                                        }
                                                        cloudDiskFile1222.setUploadDate(string3);
                                                        i56 = i104;
                                                        if (cursorQuery.isNull(i56)) {
                                                        }
                                                        cloudDiskFile1222.setCrc(string4);
                                                        i58 = i103;
                                                        if (cursorQuery.getInt(i58) == 0) {
                                                        }
                                                        cloudDiskFile1222.setIsfile(z11);
                                                        i59 = i102;
                                                        if (cursorQuery.isNull(i59)) {
                                                        }
                                                        cloudDiskFile1222.setName(string5);
                                                        i62 = i101;
                                                        if (cursorQuery.isNull(i62)) {
                                                        }
                                                        cloudDiskFile1222.setResid(string6);
                                                        i64 = i100;
                                                        if (cursorQuery.isNull(i64)) {
                                                        }
                                                        cloudDiskFile1222.setObjectId(string7);
                                                        i66 = i99;
                                                        if (cursorQuery.isNull(i66)) {
                                                        }
                                                        cloudDiskFile1222.setDownUrl(string8);
                                                        i68 = i98;
                                                        if (cursorQuery.isNull(i68)) {
                                                        }
                                                        cloudDiskFile1222.setParentPath(string9);
                                                        i71 = i97;
                                                        if (cursorQuery.getInt(i71) == 0) {
                                                        }
                                                        cloudDiskFile1222.setIsempty(z12);
                                                        i72 = i96;
                                                        if (cursorQuery.isNull(i72)) {
                                                        }
                                                        cloudDiskFile1222.setSuffix(string10);
                                                        i74 = i95;
                                                        if (cursorQuery.isNull(i74)) {
                                                        }
                                                        cloudDiskFile1222.setThumbnail(string11);
                                                        i76 = i94;
                                                        if (cursorQuery.isNull(i76)) {
                                                        }
                                                        cloudDiskFile1222.setLocal_path(string12);
                                                        i78 = columnIndexOrThrow15;
                                                        if (cursorQuery.isNull(i78)) {
                                                        }
                                                        cloudDiskFile1222.setPreview(string13);
                                                        i81 = columnIndexOrThrow16;
                                                        if (cursorQuery.isNull(i81)) {
                                                        }
                                                        cloudDiskFile1222.setRestype(string14);
                                                        i82 = columnIndexOrThrow17;
                                                        if (cursorQuery.isNull(i82)) {
                                                        }
                                                        cloudDiskFile1222.setFiletype(string15);
                                                        i83 = columnIndexOrThrow18;
                                                        if (cursorQuery.isNull(i83)) {
                                                        }
                                                        cloudDiskFile1222.setFilepath(string16);
                                                        i84 = columnIndexOrThrow19;
                                                        if (cursorQuery.isNull(i84)) {
                                                        }
                                                        cloudDiskFile1222.setCfid(string17);
                                                        i85 = columnIndexOrThrow20;
                                                        if (cursorQuery.isNull(i85)) {
                                                        }
                                                        cloudDiskFile1222.setCloudUserId(string18);
                                                        int i110222 = i33;
                                                        int i111222 = columnIndexOrThrow21;
                                                        cloudDiskFile1222.setCloudType(cursorQuery.getInt(i111222));
                                                        int i112222 = columnIndexOrThrow22;
                                                        int i113222 = i26;
                                                        cloudDiskFile1222.setSort(cursorQuery.getLong(i112222));
                                                        int i114222 = columnIndexOrThrow23;
                                                        cloudDiskFile1222.setTopsort(cursorQuery.getInt(i114222));
                                                        i86 = columnIndexOrThrow24;
                                                        if (cursorQuery.isNull(i86)) {
                                                        }
                                                        cloudDiskFile1222.setExtinfo(string19);
                                                        columnIndexOrThrow23 = i114222;
                                                        int i115222 = columnIndexOrThrow25;
                                                        cloudDiskFile1222.setDuration(cursorQuery.getLong(i115222));
                                                        int i116222 = columnIndexOrThrow26;
                                                        cloudDiskFile1222.setRestypevalue(!cursorQuery.isNull(i116222) ? null : cursorQuery.getString(i116222));
                                                        i88 = columnIndexOrThrow27;
                                                        if (cursorQuery.isNull(i88)) {
                                                        }
                                                        cloudDiskFile1222.setCreator(string20);
                                                        i91 = columnIndexOrThrow28;
                                                        if (cursorQuery.isNull(i91)) {
                                                        }
                                                        cloudDiskFile1222.setDeleteDate(string21);
                                                        i92 = columnIndexOrThrow29;
                                                        if (cursorQuery.isNull(i92)) {
                                                        }
                                                        cloudDiskFile1222.setExpireDate(string22);
                                                        cloudDiskFile1222.shareInfo = folderShare;
                                                        cloudDiskFile1222.setFolderAuthorization(folderAuthority);
                                                        arrayList2 = arrayList;
                                                        arrayList2.add(cloudDiskFile1222);
                                                        columnIndexOrThrow22 = i112222;
                                                        columnIndexOrThrow30 = i29;
                                                        columnIndexOrThrow47 = i113222;
                                                        columnIndexOrThrow26 = i116222;
                                                        i104 = i57;
                                                        i105 = i55;
                                                        i106 = i53;
                                                        columnIndexOrThrow32 = i18;
                                                        i108 = i31;
                                                        columnIndexOrThrow45 = i38;
                                                        columnIndexOrThrow34 = i48;
                                                        columnIndexOrThrow33 = i47;
                                                        columnIndexOrThrow41 = i17;
                                                        i107 = i51;
                                                        columnIndexOrThrow52 = i35;
                                                        columnIndexOrThrow55 = i42;
                                                        columnIndexOrThrow48 = i27;
                                                        columnIndexOrThrow56 = i45;
                                                        columnIndexOrThrow38 = i25;
                                                        columnIndexOrThrow42 = i32;
                                                        columnIndexOrThrow37 = i36;
                                                        columnIndexOrThrow36 = i44;
                                                        columnIndexOrThrow49 = i109222;
                                                        columnIndexOrThrow53 = i39;
                                                        columnIndexOrThrow57 = i46;
                                                        columnIndexOrThrow50 = i110222;
                                                        columnIndexOrThrow46 = i24;
                                                        columnIndexOrThrow21 = i87;
                                                        columnIndexOrThrow24 = i86;
                                                        columnIndexOrThrow25 = i89;
                                                        columnIndexOrThrow15 = i79;
                                                        i94 = i77;
                                                        i95 = i75;
                                                        i96 = i73;
                                                        i98 = i69;
                                                        i99 = i67;
                                                        i100 = i65;
                                                        i101 = i63;
                                                        columnIndexOrThrow40 = i37;
                                                        columnIndexOrThrow35 = i43;
                                                        i102 = i61;
                                                        columnIndexOrThrow27 = i88;
                                                        columnIndexOrThrow51 = i34;
                                                        columnIndexOrThrow54 = i41;
                                                        columnIndexOrThrow31 = i19;
                                                        columnIndexOrThrow39 = i16;
                                                        columnIndexOrThrow44 = i15;
                                                    }
                                                    i37 = i21;
                                                    i38 = i14;
                                                    i44 = columnIndexOrThrow36;
                                                    i41 = columnIndexOrThrow54;
                                                    i42 = columnIndexOrThrow55;
                                                    i45 = columnIndexOrThrow56;
                                                    i43 = columnIndexOrThrow35;
                                                    i46 = columnIndexOrThrow57;
                                                    i48 = columnIndexOrThrow34;
                                                    folderAuthority = new FolderAuthority();
                                                    i47 = columnIndexOrThrow33;
                                                    folderAuthority.setCreate(cursorQuery.getInt(i24));
                                                    folderAuthority.setDelete(cursorQuery.getInt(i26));
                                                    folderAuthority.setDownload(cursorQuery.getInt(i27));
                                                    folderAuthority.setEdit(cursorQuery.getInt(i28));
                                                    folderAuthority.setForward(cursorQuery.getInt(i33));
                                                    folderAuthority.setMove(cursorQuery.getInt(i34));
                                                    folderAuthority.setOpen(cursorQuery.getInt(i35));
                                                    folderAuthority.setRename(cursorQuery.getInt(i39));
                                                    folderAuthority.setRole(cursorQuery.getInt(i41));
                                                    folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                                    folderAuthority.setSave(cursorQuery.getInt(i45));
                                                    folderAuthority.setUpload(cursorQuery.getInt(i46));
                                                    CloudDiskFile1 cloudDiskFile12222 = new CloudDiskFile1();
                                                    int i1092222 = i28;
                                                    i49 = i107;
                                                    if (cursorQuery.isNull(i49)) {
                                                    }
                                                    cloudDiskFile12222.setPuid(string);
                                                    i52 = i106;
                                                    if (cursorQuery.isNull(i52)) {
                                                    }
                                                    cloudDiskFile12222.setSize(string2);
                                                    i54 = i105;
                                                    if (cursorQuery.isNull(i54)) {
                                                    }
                                                    cloudDiskFile12222.setUploadDate(string3);
                                                    i56 = i104;
                                                    if (cursorQuery.isNull(i56)) {
                                                    }
                                                    cloudDiskFile12222.setCrc(string4);
                                                    i58 = i103;
                                                    if (cursorQuery.getInt(i58) == 0) {
                                                    }
                                                    cloudDiskFile12222.setIsfile(z11);
                                                    i59 = i102;
                                                    if (cursorQuery.isNull(i59)) {
                                                    }
                                                    cloudDiskFile12222.setName(string5);
                                                    i62 = i101;
                                                    if (cursorQuery.isNull(i62)) {
                                                    }
                                                    cloudDiskFile12222.setResid(string6);
                                                    i64 = i100;
                                                    if (cursorQuery.isNull(i64)) {
                                                    }
                                                    cloudDiskFile12222.setObjectId(string7);
                                                    i66 = i99;
                                                    if (cursorQuery.isNull(i66)) {
                                                    }
                                                    cloudDiskFile12222.setDownUrl(string8);
                                                    i68 = i98;
                                                    if (cursorQuery.isNull(i68)) {
                                                    }
                                                    cloudDiskFile12222.setParentPath(string9);
                                                    i71 = i97;
                                                    if (cursorQuery.getInt(i71) == 0) {
                                                    }
                                                    cloudDiskFile12222.setIsempty(z12);
                                                    i72 = i96;
                                                    if (cursorQuery.isNull(i72)) {
                                                    }
                                                    cloudDiskFile12222.setSuffix(string10);
                                                    i74 = i95;
                                                    if (cursorQuery.isNull(i74)) {
                                                    }
                                                    cloudDiskFile12222.setThumbnail(string11);
                                                    i76 = i94;
                                                    if (cursorQuery.isNull(i76)) {
                                                    }
                                                    cloudDiskFile12222.setLocal_path(string12);
                                                    i78 = columnIndexOrThrow15;
                                                    if (cursorQuery.isNull(i78)) {
                                                    }
                                                    cloudDiskFile12222.setPreview(string13);
                                                    i81 = columnIndexOrThrow16;
                                                    if (cursorQuery.isNull(i81)) {
                                                    }
                                                    cloudDiskFile12222.setRestype(string14);
                                                    i82 = columnIndexOrThrow17;
                                                    if (cursorQuery.isNull(i82)) {
                                                    }
                                                    cloudDiskFile12222.setFiletype(string15);
                                                    i83 = columnIndexOrThrow18;
                                                    if (cursorQuery.isNull(i83)) {
                                                    }
                                                    cloudDiskFile12222.setFilepath(string16);
                                                    i84 = columnIndexOrThrow19;
                                                    if (cursorQuery.isNull(i84)) {
                                                    }
                                                    cloudDiskFile12222.setCfid(string17);
                                                    i85 = columnIndexOrThrow20;
                                                    if (cursorQuery.isNull(i85)) {
                                                    }
                                                    cloudDiskFile12222.setCloudUserId(string18);
                                                    int i1102222 = i33;
                                                    int i1112222 = columnIndexOrThrow21;
                                                    cloudDiskFile12222.setCloudType(cursorQuery.getInt(i1112222));
                                                    int i1122222 = columnIndexOrThrow22;
                                                    int i1132222 = i26;
                                                    cloudDiskFile12222.setSort(cursorQuery.getLong(i1122222));
                                                    int i1142222 = columnIndexOrThrow23;
                                                    cloudDiskFile12222.setTopsort(cursorQuery.getInt(i1142222));
                                                    i86 = columnIndexOrThrow24;
                                                    if (cursorQuery.isNull(i86)) {
                                                    }
                                                    cloudDiskFile12222.setExtinfo(string19);
                                                    columnIndexOrThrow23 = i1142222;
                                                    int i1152222 = columnIndexOrThrow25;
                                                    cloudDiskFile12222.setDuration(cursorQuery.getLong(i1152222));
                                                    int i1162222 = columnIndexOrThrow26;
                                                    cloudDiskFile12222.setRestypevalue(!cursorQuery.isNull(i1162222) ? null : cursorQuery.getString(i1162222));
                                                    i88 = columnIndexOrThrow27;
                                                    if (cursorQuery.isNull(i88)) {
                                                    }
                                                    cloudDiskFile12222.setCreator(string20);
                                                    i91 = columnIndexOrThrow28;
                                                    if (cursorQuery.isNull(i91)) {
                                                    }
                                                    cloudDiskFile12222.setDeleteDate(string21);
                                                    i92 = columnIndexOrThrow29;
                                                    if (cursorQuery.isNull(i92)) {
                                                    }
                                                    cloudDiskFile12222.setExpireDate(string22);
                                                    cloudDiskFile12222.shareInfo = folderShare;
                                                    cloudDiskFile12222.setFolderAuthorization(folderAuthority);
                                                    arrayList2 = arrayList;
                                                    arrayList2.add(cloudDiskFile12222);
                                                    columnIndexOrThrow22 = i1122222;
                                                    columnIndexOrThrow30 = i29;
                                                    columnIndexOrThrow47 = i1132222;
                                                    columnIndexOrThrow26 = i1162222;
                                                    i104 = i57;
                                                    i105 = i55;
                                                    i106 = i53;
                                                    columnIndexOrThrow32 = i18;
                                                    i108 = i31;
                                                    columnIndexOrThrow45 = i38;
                                                    columnIndexOrThrow34 = i48;
                                                    columnIndexOrThrow33 = i47;
                                                    columnIndexOrThrow41 = i17;
                                                    i107 = i51;
                                                    columnIndexOrThrow52 = i35;
                                                    columnIndexOrThrow55 = i42;
                                                    columnIndexOrThrow48 = i27;
                                                    columnIndexOrThrow56 = i45;
                                                    columnIndexOrThrow38 = i25;
                                                    columnIndexOrThrow42 = i32;
                                                    columnIndexOrThrow37 = i36;
                                                    columnIndexOrThrow36 = i44;
                                                    columnIndexOrThrow49 = i1092222;
                                                    columnIndexOrThrow53 = i39;
                                                    columnIndexOrThrow57 = i46;
                                                    columnIndexOrThrow50 = i1102222;
                                                    columnIndexOrThrow46 = i24;
                                                    columnIndexOrThrow21 = i87;
                                                    columnIndexOrThrow24 = i86;
                                                    columnIndexOrThrow25 = i89;
                                                    columnIndexOrThrow15 = i79;
                                                    i94 = i77;
                                                    i95 = i75;
                                                    i96 = i73;
                                                    i98 = i69;
                                                    i99 = i67;
                                                    i100 = i65;
                                                    i101 = i63;
                                                    columnIndexOrThrow40 = i37;
                                                    columnIndexOrThrow35 = i43;
                                                    i102 = i61;
                                                    columnIndexOrThrow27 = i88;
                                                    columnIndexOrThrow51 = i34;
                                                    columnIndexOrThrow54 = i41;
                                                    columnIndexOrThrow31 = i19;
                                                    columnIndexOrThrow39 = i16;
                                                    columnIndexOrThrow44 = i15;
                                                }
                                                i36 = i22;
                                                i37 = i21;
                                                i38 = i14;
                                                i39 = columnIndexOrThrow53;
                                                i41 = columnIndexOrThrow54;
                                                i42 = columnIndexOrThrow55;
                                                i44 = columnIndexOrThrow36;
                                                i43 = columnIndexOrThrow35;
                                                i45 = columnIndexOrThrow56;
                                                i46 = columnIndexOrThrow57;
                                                i48 = columnIndexOrThrow34;
                                                folderAuthority = new FolderAuthority();
                                                i47 = columnIndexOrThrow33;
                                                folderAuthority.setCreate(cursorQuery.getInt(i24));
                                                folderAuthority.setDelete(cursorQuery.getInt(i26));
                                                folderAuthority.setDownload(cursorQuery.getInt(i27));
                                                folderAuthority.setEdit(cursorQuery.getInt(i28));
                                                folderAuthority.setForward(cursorQuery.getInt(i33));
                                                folderAuthority.setMove(cursorQuery.getInt(i34));
                                                folderAuthority.setOpen(cursorQuery.getInt(i35));
                                                folderAuthority.setRename(cursorQuery.getInt(i39));
                                                folderAuthority.setRole(cursorQuery.getInt(i41));
                                                folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                                folderAuthority.setSave(cursorQuery.getInt(i45));
                                                folderAuthority.setUpload(cursorQuery.getInt(i46));
                                                CloudDiskFile1 cloudDiskFile122222 = new CloudDiskFile1();
                                                int i10922222 = i28;
                                                i49 = i107;
                                                if (cursorQuery.isNull(i49)) {
                                                }
                                                cloudDiskFile122222.setPuid(string);
                                                i52 = i106;
                                                if (cursorQuery.isNull(i52)) {
                                                }
                                                cloudDiskFile122222.setSize(string2);
                                                i54 = i105;
                                                if (cursorQuery.isNull(i54)) {
                                                }
                                                cloudDiskFile122222.setUploadDate(string3);
                                                i56 = i104;
                                                if (cursorQuery.isNull(i56)) {
                                                }
                                                cloudDiskFile122222.setCrc(string4);
                                                i58 = i103;
                                                if (cursorQuery.getInt(i58) == 0) {
                                                }
                                                cloudDiskFile122222.setIsfile(z11);
                                                i59 = i102;
                                                if (cursorQuery.isNull(i59)) {
                                                }
                                                cloudDiskFile122222.setName(string5);
                                                i62 = i101;
                                                if (cursorQuery.isNull(i62)) {
                                                }
                                                cloudDiskFile122222.setResid(string6);
                                                i64 = i100;
                                                if (cursorQuery.isNull(i64)) {
                                                }
                                                cloudDiskFile122222.setObjectId(string7);
                                                i66 = i99;
                                                if (cursorQuery.isNull(i66)) {
                                                }
                                                cloudDiskFile122222.setDownUrl(string8);
                                                i68 = i98;
                                                if (cursorQuery.isNull(i68)) {
                                                }
                                                cloudDiskFile122222.setParentPath(string9);
                                                i71 = i97;
                                                if (cursorQuery.getInt(i71) == 0) {
                                                }
                                                cloudDiskFile122222.setIsempty(z12);
                                                i72 = i96;
                                                if (cursorQuery.isNull(i72)) {
                                                }
                                                cloudDiskFile122222.setSuffix(string10);
                                                i74 = i95;
                                                if (cursorQuery.isNull(i74)) {
                                                }
                                                cloudDiskFile122222.setThumbnail(string11);
                                                i76 = i94;
                                                if (cursorQuery.isNull(i76)) {
                                                }
                                                cloudDiskFile122222.setLocal_path(string12);
                                                i78 = columnIndexOrThrow15;
                                                if (cursorQuery.isNull(i78)) {
                                                }
                                                cloudDiskFile122222.setPreview(string13);
                                                i81 = columnIndexOrThrow16;
                                                if (cursorQuery.isNull(i81)) {
                                                }
                                                cloudDiskFile122222.setRestype(string14);
                                                i82 = columnIndexOrThrow17;
                                                if (cursorQuery.isNull(i82)) {
                                                }
                                                cloudDiskFile122222.setFiletype(string15);
                                                i83 = columnIndexOrThrow18;
                                                if (cursorQuery.isNull(i83)) {
                                                }
                                                cloudDiskFile122222.setFilepath(string16);
                                                i84 = columnIndexOrThrow19;
                                                if (cursorQuery.isNull(i84)) {
                                                }
                                                cloudDiskFile122222.setCfid(string17);
                                                i85 = columnIndexOrThrow20;
                                                if (cursorQuery.isNull(i85)) {
                                                }
                                                cloudDiskFile122222.setCloudUserId(string18);
                                                int i11022222 = i33;
                                                int i11122222 = columnIndexOrThrow21;
                                                cloudDiskFile122222.setCloudType(cursorQuery.getInt(i11122222));
                                                int i11222222 = columnIndexOrThrow22;
                                                int i11322222 = i26;
                                                cloudDiskFile122222.setSort(cursorQuery.getLong(i11222222));
                                                int i11422222 = columnIndexOrThrow23;
                                                cloudDiskFile122222.setTopsort(cursorQuery.getInt(i11422222));
                                                i86 = columnIndexOrThrow24;
                                                if (cursorQuery.isNull(i86)) {
                                                }
                                                cloudDiskFile122222.setExtinfo(string19);
                                                columnIndexOrThrow23 = i11422222;
                                                int i11522222 = columnIndexOrThrow25;
                                                cloudDiskFile122222.setDuration(cursorQuery.getLong(i11522222));
                                                int i11622222 = columnIndexOrThrow26;
                                                cloudDiskFile122222.setRestypevalue(!cursorQuery.isNull(i11622222) ? null : cursorQuery.getString(i11622222));
                                                i88 = columnIndexOrThrow27;
                                                if (cursorQuery.isNull(i88)) {
                                                }
                                                cloudDiskFile122222.setCreator(string20);
                                                i91 = columnIndexOrThrow28;
                                                if (cursorQuery.isNull(i91)) {
                                                }
                                                cloudDiskFile122222.setDeleteDate(string21);
                                                i92 = columnIndexOrThrow29;
                                                if (cursorQuery.isNull(i92)) {
                                                }
                                                cloudDiskFile122222.setExpireDate(string22);
                                                cloudDiskFile122222.shareInfo = folderShare;
                                                cloudDiskFile122222.setFolderAuthorization(folderAuthority);
                                                arrayList2 = arrayList;
                                                arrayList2.add(cloudDiskFile122222);
                                                columnIndexOrThrow22 = i11222222;
                                                columnIndexOrThrow30 = i29;
                                                columnIndexOrThrow47 = i11322222;
                                                columnIndexOrThrow26 = i11622222;
                                                i104 = i57;
                                                i105 = i55;
                                                i106 = i53;
                                                columnIndexOrThrow32 = i18;
                                                i108 = i31;
                                                columnIndexOrThrow45 = i38;
                                                columnIndexOrThrow34 = i48;
                                                columnIndexOrThrow33 = i47;
                                                columnIndexOrThrow41 = i17;
                                                i107 = i51;
                                                columnIndexOrThrow52 = i35;
                                                columnIndexOrThrow55 = i42;
                                                columnIndexOrThrow48 = i27;
                                                columnIndexOrThrow56 = i45;
                                                columnIndexOrThrow38 = i25;
                                                columnIndexOrThrow42 = i32;
                                                columnIndexOrThrow37 = i36;
                                                columnIndexOrThrow36 = i44;
                                                columnIndexOrThrow49 = i10922222;
                                                columnIndexOrThrow53 = i39;
                                                columnIndexOrThrow57 = i46;
                                                columnIndexOrThrow50 = i11022222;
                                                columnIndexOrThrow46 = i24;
                                                columnIndexOrThrow21 = i87;
                                                columnIndexOrThrow24 = i86;
                                                columnIndexOrThrow25 = i89;
                                                columnIndexOrThrow15 = i79;
                                                i94 = i77;
                                                i95 = i75;
                                                i96 = i73;
                                                i98 = i69;
                                                i99 = i67;
                                                i100 = i65;
                                                i101 = i63;
                                                columnIndexOrThrow40 = i37;
                                                columnIndexOrThrow35 = i43;
                                                i102 = i61;
                                                columnIndexOrThrow27 = i88;
                                                columnIndexOrThrow51 = i34;
                                                columnIndexOrThrow54 = i41;
                                                columnIndexOrThrow31 = i19;
                                                columnIndexOrThrow39 = i16;
                                                columnIndexOrThrow44 = i15;
                                            } else {
                                                i25 = i23;
                                                i29 = columnIndexOrThrow30;
                                                i31 = i11;
                                                i28 = columnIndexOrThrow49;
                                                i33 = columnIndexOrThrow50;
                                                i34 = columnIndexOrThrow51;
                                            }
                                            i32 = columnIndexOrThrow42;
                                            i36 = i22;
                                            i37 = i21;
                                            i35 = columnIndexOrThrow52;
                                            i39 = columnIndexOrThrow53;
                                            i41 = columnIndexOrThrow54;
                                            i38 = i14;
                                            i44 = columnIndexOrThrow36;
                                            i43 = columnIndexOrThrow35;
                                            i42 = columnIndexOrThrow55;
                                            i45 = columnIndexOrThrow56;
                                            i46 = columnIndexOrThrow57;
                                            i48 = columnIndexOrThrow34;
                                            folderAuthority = new FolderAuthority();
                                            i47 = columnIndexOrThrow33;
                                            folderAuthority.setCreate(cursorQuery.getInt(i24));
                                            folderAuthority.setDelete(cursorQuery.getInt(i26));
                                            folderAuthority.setDownload(cursorQuery.getInt(i27));
                                            folderAuthority.setEdit(cursorQuery.getInt(i28));
                                            folderAuthority.setForward(cursorQuery.getInt(i33));
                                            folderAuthority.setMove(cursorQuery.getInt(i34));
                                            folderAuthority.setOpen(cursorQuery.getInt(i35));
                                            folderAuthority.setRename(cursorQuery.getInt(i39));
                                            folderAuthority.setRole(cursorQuery.getInt(i41));
                                            folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                            folderAuthority.setSave(cursorQuery.getInt(i45));
                                            folderAuthority.setUpload(cursorQuery.getInt(i46));
                                            CloudDiskFile1 cloudDiskFile1222222 = new CloudDiskFile1();
                                            int i109222222 = i28;
                                            i49 = i107;
                                            if (cursorQuery.isNull(i49)) {
                                            }
                                            cloudDiskFile1222222.setPuid(string);
                                            i52 = i106;
                                            if (cursorQuery.isNull(i52)) {
                                            }
                                            cloudDiskFile1222222.setSize(string2);
                                            i54 = i105;
                                            if (cursorQuery.isNull(i54)) {
                                            }
                                            cloudDiskFile1222222.setUploadDate(string3);
                                            i56 = i104;
                                            if (cursorQuery.isNull(i56)) {
                                            }
                                            cloudDiskFile1222222.setCrc(string4);
                                            i58 = i103;
                                            if (cursorQuery.getInt(i58) == 0) {
                                            }
                                            cloudDiskFile1222222.setIsfile(z11);
                                            i59 = i102;
                                            if (cursorQuery.isNull(i59)) {
                                            }
                                            cloudDiskFile1222222.setName(string5);
                                            i62 = i101;
                                            if (cursorQuery.isNull(i62)) {
                                            }
                                            cloudDiskFile1222222.setResid(string6);
                                            i64 = i100;
                                            if (cursorQuery.isNull(i64)) {
                                            }
                                            cloudDiskFile1222222.setObjectId(string7);
                                            i66 = i99;
                                            if (cursorQuery.isNull(i66)) {
                                            }
                                            cloudDiskFile1222222.setDownUrl(string8);
                                            i68 = i98;
                                            if (cursorQuery.isNull(i68)) {
                                            }
                                            cloudDiskFile1222222.setParentPath(string9);
                                            i71 = i97;
                                            if (cursorQuery.getInt(i71) == 0) {
                                            }
                                            cloudDiskFile1222222.setIsempty(z12);
                                            i72 = i96;
                                            if (cursorQuery.isNull(i72)) {
                                            }
                                            cloudDiskFile1222222.setSuffix(string10);
                                            i74 = i95;
                                            if (cursorQuery.isNull(i74)) {
                                            }
                                            cloudDiskFile1222222.setThumbnail(string11);
                                            i76 = i94;
                                            if (cursorQuery.isNull(i76)) {
                                            }
                                            cloudDiskFile1222222.setLocal_path(string12);
                                            i78 = columnIndexOrThrow15;
                                            if (cursorQuery.isNull(i78)) {
                                            }
                                            cloudDiskFile1222222.setPreview(string13);
                                            i81 = columnIndexOrThrow16;
                                            if (cursorQuery.isNull(i81)) {
                                            }
                                            cloudDiskFile1222222.setRestype(string14);
                                            i82 = columnIndexOrThrow17;
                                            if (cursorQuery.isNull(i82)) {
                                            }
                                            cloudDiskFile1222222.setFiletype(string15);
                                            i83 = columnIndexOrThrow18;
                                            if (cursorQuery.isNull(i83)) {
                                            }
                                            cloudDiskFile1222222.setFilepath(string16);
                                            i84 = columnIndexOrThrow19;
                                            if (cursorQuery.isNull(i84)) {
                                            }
                                            cloudDiskFile1222222.setCfid(string17);
                                            i85 = columnIndexOrThrow20;
                                            if (cursorQuery.isNull(i85)) {
                                            }
                                            cloudDiskFile1222222.setCloudUserId(string18);
                                            int i110222222 = i33;
                                            int i111222222 = columnIndexOrThrow21;
                                            cloudDiskFile1222222.setCloudType(cursorQuery.getInt(i111222222));
                                            int i112222222 = columnIndexOrThrow22;
                                            int i113222222 = i26;
                                            cloudDiskFile1222222.setSort(cursorQuery.getLong(i112222222));
                                            int i114222222 = columnIndexOrThrow23;
                                            cloudDiskFile1222222.setTopsort(cursorQuery.getInt(i114222222));
                                            i86 = columnIndexOrThrow24;
                                            if (cursorQuery.isNull(i86)) {
                                            }
                                            cloudDiskFile1222222.setExtinfo(string19);
                                            columnIndexOrThrow23 = i114222222;
                                            int i115222222 = columnIndexOrThrow25;
                                            cloudDiskFile1222222.setDuration(cursorQuery.getLong(i115222222));
                                            int i116222222 = columnIndexOrThrow26;
                                            cloudDiskFile1222222.setRestypevalue(!cursorQuery.isNull(i116222222) ? null : cursorQuery.getString(i116222222));
                                            i88 = columnIndexOrThrow27;
                                            if (cursorQuery.isNull(i88)) {
                                            }
                                            cloudDiskFile1222222.setCreator(string20);
                                            i91 = columnIndexOrThrow28;
                                            if (cursorQuery.isNull(i91)) {
                                            }
                                            cloudDiskFile1222222.setDeleteDate(string21);
                                            i92 = columnIndexOrThrow29;
                                            if (cursorQuery.isNull(i92)) {
                                            }
                                            cloudDiskFile1222222.setExpireDate(string22);
                                            cloudDiskFile1222222.shareInfo = folderShare;
                                            cloudDiskFile1222222.setFolderAuthorization(folderAuthority);
                                            arrayList2 = arrayList;
                                            arrayList2.add(cloudDiskFile1222222);
                                            columnIndexOrThrow22 = i112222222;
                                            columnIndexOrThrow30 = i29;
                                            columnIndexOrThrow47 = i113222222;
                                            columnIndexOrThrow26 = i116222222;
                                            i104 = i57;
                                            i105 = i55;
                                            i106 = i53;
                                            columnIndexOrThrow32 = i18;
                                            i108 = i31;
                                            columnIndexOrThrow45 = i38;
                                            columnIndexOrThrow34 = i48;
                                            columnIndexOrThrow33 = i47;
                                            columnIndexOrThrow41 = i17;
                                            i107 = i51;
                                            columnIndexOrThrow52 = i35;
                                            columnIndexOrThrow55 = i42;
                                            columnIndexOrThrow48 = i27;
                                            columnIndexOrThrow56 = i45;
                                            columnIndexOrThrow38 = i25;
                                            columnIndexOrThrow42 = i32;
                                            columnIndexOrThrow37 = i36;
                                            columnIndexOrThrow36 = i44;
                                            columnIndexOrThrow49 = i109222222;
                                            columnIndexOrThrow53 = i39;
                                            columnIndexOrThrow57 = i46;
                                            columnIndexOrThrow50 = i110222222;
                                            columnIndexOrThrow46 = i24;
                                            columnIndexOrThrow21 = i87;
                                            columnIndexOrThrow24 = i86;
                                            columnIndexOrThrow25 = i89;
                                            columnIndexOrThrow15 = i79;
                                            i94 = i77;
                                            i95 = i75;
                                            i96 = i73;
                                            i98 = i69;
                                            i99 = i67;
                                            i100 = i65;
                                            i101 = i63;
                                            columnIndexOrThrow40 = i37;
                                            columnIndexOrThrow35 = i43;
                                            i102 = i61;
                                            columnIndexOrThrow27 = i88;
                                            columnIndexOrThrow51 = i34;
                                            columnIndexOrThrow54 = i41;
                                            columnIndexOrThrow31 = i19;
                                            columnIndexOrThrow39 = i16;
                                            columnIndexOrThrow44 = i15;
                                        } else {
                                            i25 = i23;
                                            i29 = columnIndexOrThrow30;
                                            i27 = columnIndexOrThrow48;
                                            i28 = columnIndexOrThrow49;
                                            i33 = columnIndexOrThrow50;
                                        }
                                        i31 = i11;
                                        i32 = columnIndexOrThrow42;
                                        i36 = i22;
                                        i34 = columnIndexOrThrow51;
                                        i35 = columnIndexOrThrow52;
                                        i39 = columnIndexOrThrow53;
                                        i37 = i21;
                                        i38 = i14;
                                        i44 = columnIndexOrThrow36;
                                        i41 = columnIndexOrThrow54;
                                        i42 = columnIndexOrThrow55;
                                        i45 = columnIndexOrThrow56;
                                        i43 = columnIndexOrThrow35;
                                        i46 = columnIndexOrThrow57;
                                        i48 = columnIndexOrThrow34;
                                        folderAuthority = new FolderAuthority();
                                        i47 = columnIndexOrThrow33;
                                        folderAuthority.setCreate(cursorQuery.getInt(i24));
                                        folderAuthority.setDelete(cursorQuery.getInt(i26));
                                        folderAuthority.setDownload(cursorQuery.getInt(i27));
                                        folderAuthority.setEdit(cursorQuery.getInt(i28));
                                        folderAuthority.setForward(cursorQuery.getInt(i33));
                                        folderAuthority.setMove(cursorQuery.getInt(i34));
                                        folderAuthority.setOpen(cursorQuery.getInt(i35));
                                        folderAuthority.setRename(cursorQuery.getInt(i39));
                                        folderAuthority.setRole(cursorQuery.getInt(i41));
                                        folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                        folderAuthority.setSave(cursorQuery.getInt(i45));
                                        folderAuthority.setUpload(cursorQuery.getInt(i46));
                                        CloudDiskFile1 cloudDiskFile12222222 = new CloudDiskFile1();
                                        int i1092222222 = i28;
                                        i49 = i107;
                                        if (cursorQuery.isNull(i49)) {
                                        }
                                        cloudDiskFile12222222.setPuid(string);
                                        i52 = i106;
                                        if (cursorQuery.isNull(i52)) {
                                        }
                                        cloudDiskFile12222222.setSize(string2);
                                        i54 = i105;
                                        if (cursorQuery.isNull(i54)) {
                                        }
                                        cloudDiskFile12222222.setUploadDate(string3);
                                        i56 = i104;
                                        if (cursorQuery.isNull(i56)) {
                                        }
                                        cloudDiskFile12222222.setCrc(string4);
                                        i58 = i103;
                                        if (cursorQuery.getInt(i58) == 0) {
                                        }
                                        cloudDiskFile12222222.setIsfile(z11);
                                        i59 = i102;
                                        if (cursorQuery.isNull(i59)) {
                                        }
                                        cloudDiskFile12222222.setName(string5);
                                        i62 = i101;
                                        if (cursorQuery.isNull(i62)) {
                                        }
                                        cloudDiskFile12222222.setResid(string6);
                                        i64 = i100;
                                        if (cursorQuery.isNull(i64)) {
                                        }
                                        cloudDiskFile12222222.setObjectId(string7);
                                        i66 = i99;
                                        if (cursorQuery.isNull(i66)) {
                                        }
                                        cloudDiskFile12222222.setDownUrl(string8);
                                        i68 = i98;
                                        if (cursorQuery.isNull(i68)) {
                                        }
                                        cloudDiskFile12222222.setParentPath(string9);
                                        i71 = i97;
                                        if (cursorQuery.getInt(i71) == 0) {
                                        }
                                        cloudDiskFile12222222.setIsempty(z12);
                                        i72 = i96;
                                        if (cursorQuery.isNull(i72)) {
                                        }
                                        cloudDiskFile12222222.setSuffix(string10);
                                        i74 = i95;
                                        if (cursorQuery.isNull(i74)) {
                                        }
                                        cloudDiskFile12222222.setThumbnail(string11);
                                        i76 = i94;
                                        if (cursorQuery.isNull(i76)) {
                                        }
                                        cloudDiskFile12222222.setLocal_path(string12);
                                        i78 = columnIndexOrThrow15;
                                        if (cursorQuery.isNull(i78)) {
                                        }
                                        cloudDiskFile12222222.setPreview(string13);
                                        i81 = columnIndexOrThrow16;
                                        if (cursorQuery.isNull(i81)) {
                                        }
                                        cloudDiskFile12222222.setRestype(string14);
                                        i82 = columnIndexOrThrow17;
                                        if (cursorQuery.isNull(i82)) {
                                        }
                                        cloudDiskFile12222222.setFiletype(string15);
                                        i83 = columnIndexOrThrow18;
                                        if (cursorQuery.isNull(i83)) {
                                        }
                                        cloudDiskFile12222222.setFilepath(string16);
                                        i84 = columnIndexOrThrow19;
                                        if (cursorQuery.isNull(i84)) {
                                        }
                                        cloudDiskFile12222222.setCfid(string17);
                                        i85 = columnIndexOrThrow20;
                                        if (cursorQuery.isNull(i85)) {
                                        }
                                        cloudDiskFile12222222.setCloudUserId(string18);
                                        int i1102222222 = i33;
                                        int i1112222222 = columnIndexOrThrow21;
                                        cloudDiskFile12222222.setCloudType(cursorQuery.getInt(i1112222222));
                                        int i1122222222 = columnIndexOrThrow22;
                                        int i1132222222 = i26;
                                        cloudDiskFile12222222.setSort(cursorQuery.getLong(i1122222222));
                                        int i1142222222 = columnIndexOrThrow23;
                                        cloudDiskFile12222222.setTopsort(cursorQuery.getInt(i1142222222));
                                        i86 = columnIndexOrThrow24;
                                        if (cursorQuery.isNull(i86)) {
                                        }
                                        cloudDiskFile12222222.setExtinfo(string19);
                                        columnIndexOrThrow23 = i1142222222;
                                        int i1152222222 = columnIndexOrThrow25;
                                        cloudDiskFile12222222.setDuration(cursorQuery.getLong(i1152222222));
                                        int i1162222222 = columnIndexOrThrow26;
                                        cloudDiskFile12222222.setRestypevalue(!cursorQuery.isNull(i1162222222) ? null : cursorQuery.getString(i1162222222));
                                        i88 = columnIndexOrThrow27;
                                        if (cursorQuery.isNull(i88)) {
                                        }
                                        cloudDiskFile12222222.setCreator(string20);
                                        i91 = columnIndexOrThrow28;
                                        if (cursorQuery.isNull(i91)) {
                                        }
                                        cloudDiskFile12222222.setDeleteDate(string21);
                                        i92 = columnIndexOrThrow29;
                                        if (cursorQuery.isNull(i92)) {
                                        }
                                        cloudDiskFile12222222.setExpireDate(string22);
                                        cloudDiskFile12222222.shareInfo = folderShare;
                                        cloudDiskFile12222222.setFolderAuthorization(folderAuthority);
                                        arrayList2 = arrayList;
                                        arrayList2.add(cloudDiskFile12222222);
                                        columnIndexOrThrow22 = i1122222222;
                                        columnIndexOrThrow30 = i29;
                                        columnIndexOrThrow47 = i1132222222;
                                        columnIndexOrThrow26 = i1162222222;
                                        i104 = i57;
                                        i105 = i55;
                                        i106 = i53;
                                        columnIndexOrThrow32 = i18;
                                        i108 = i31;
                                        columnIndexOrThrow45 = i38;
                                        columnIndexOrThrow34 = i48;
                                        columnIndexOrThrow33 = i47;
                                        columnIndexOrThrow41 = i17;
                                        i107 = i51;
                                        columnIndexOrThrow52 = i35;
                                        columnIndexOrThrow55 = i42;
                                        columnIndexOrThrow48 = i27;
                                        columnIndexOrThrow56 = i45;
                                        columnIndexOrThrow38 = i25;
                                        columnIndexOrThrow42 = i32;
                                        columnIndexOrThrow37 = i36;
                                        columnIndexOrThrow36 = i44;
                                        columnIndexOrThrow49 = i1092222222;
                                        columnIndexOrThrow53 = i39;
                                        columnIndexOrThrow57 = i46;
                                        columnIndexOrThrow50 = i1102222222;
                                        columnIndexOrThrow46 = i24;
                                        columnIndexOrThrow21 = i87;
                                        columnIndexOrThrow24 = i86;
                                        columnIndexOrThrow25 = i89;
                                        columnIndexOrThrow15 = i79;
                                        i94 = i77;
                                        i95 = i75;
                                        i96 = i73;
                                        i98 = i69;
                                        i99 = i67;
                                        i100 = i65;
                                        i101 = i63;
                                        columnIndexOrThrow40 = i37;
                                        columnIndexOrThrow35 = i43;
                                        i102 = i61;
                                        columnIndexOrThrow27 = i88;
                                        columnIndexOrThrow51 = i34;
                                        columnIndexOrThrow54 = i41;
                                        columnIndexOrThrow31 = i19;
                                        columnIndexOrThrow39 = i16;
                                        columnIndexOrThrow44 = i15;
                                    }
                                    i29 = columnIndexOrThrow30;
                                    i31 = i11;
                                    i32 = columnIndexOrThrow42;
                                    i33 = columnIndexOrThrow50;
                                    i34 = columnIndexOrThrow51;
                                    i35 = columnIndexOrThrow52;
                                    i36 = i22;
                                    i37 = i21;
                                    i38 = i14;
                                    i39 = columnIndexOrThrow53;
                                    i41 = columnIndexOrThrow54;
                                    i42 = columnIndexOrThrow55;
                                    i44 = columnIndexOrThrow36;
                                    i43 = columnIndexOrThrow35;
                                    i45 = columnIndexOrThrow56;
                                    i46 = columnIndexOrThrow57;
                                    i48 = columnIndexOrThrow34;
                                    folderAuthority = new FolderAuthority();
                                    i47 = columnIndexOrThrow33;
                                    folderAuthority.setCreate(cursorQuery.getInt(i24));
                                    folderAuthority.setDelete(cursorQuery.getInt(i26));
                                    folderAuthority.setDownload(cursorQuery.getInt(i27));
                                    folderAuthority.setEdit(cursorQuery.getInt(i28));
                                    folderAuthority.setForward(cursorQuery.getInt(i33));
                                    folderAuthority.setMove(cursorQuery.getInt(i34));
                                    folderAuthority.setOpen(cursorQuery.getInt(i35));
                                    folderAuthority.setRename(cursorQuery.getInt(i39));
                                    folderAuthority.setRole(cursorQuery.getInt(i41));
                                    folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                                    folderAuthority.setSave(cursorQuery.getInt(i45));
                                    folderAuthority.setUpload(cursorQuery.getInt(i46));
                                    CloudDiskFile1 cloudDiskFile122222222 = new CloudDiskFile1();
                                    int i10922222222 = i28;
                                    i49 = i107;
                                    if (cursorQuery.isNull(i49)) {
                                    }
                                    cloudDiskFile122222222.setPuid(string);
                                    i52 = i106;
                                    if (cursorQuery.isNull(i52)) {
                                    }
                                    cloudDiskFile122222222.setSize(string2);
                                    i54 = i105;
                                    if (cursorQuery.isNull(i54)) {
                                    }
                                    cloudDiskFile122222222.setUploadDate(string3);
                                    i56 = i104;
                                    if (cursorQuery.isNull(i56)) {
                                    }
                                    cloudDiskFile122222222.setCrc(string4);
                                    i58 = i103;
                                    if (cursorQuery.getInt(i58) == 0) {
                                    }
                                    cloudDiskFile122222222.setIsfile(z11);
                                    i59 = i102;
                                    if (cursorQuery.isNull(i59)) {
                                    }
                                    cloudDiskFile122222222.setName(string5);
                                    i62 = i101;
                                    if (cursorQuery.isNull(i62)) {
                                    }
                                    cloudDiskFile122222222.setResid(string6);
                                    i64 = i100;
                                    if (cursorQuery.isNull(i64)) {
                                    }
                                    cloudDiskFile122222222.setObjectId(string7);
                                    i66 = i99;
                                    if (cursorQuery.isNull(i66)) {
                                    }
                                    cloudDiskFile122222222.setDownUrl(string8);
                                    i68 = i98;
                                    if (cursorQuery.isNull(i68)) {
                                    }
                                    cloudDiskFile122222222.setParentPath(string9);
                                    i71 = i97;
                                    if (cursorQuery.getInt(i71) == 0) {
                                    }
                                    cloudDiskFile122222222.setIsempty(z12);
                                    i72 = i96;
                                    if (cursorQuery.isNull(i72)) {
                                    }
                                    cloudDiskFile122222222.setSuffix(string10);
                                    i74 = i95;
                                    if (cursorQuery.isNull(i74)) {
                                    }
                                    cloudDiskFile122222222.setThumbnail(string11);
                                    i76 = i94;
                                    if (cursorQuery.isNull(i76)) {
                                    }
                                    cloudDiskFile122222222.setLocal_path(string12);
                                    i78 = columnIndexOrThrow15;
                                    if (cursorQuery.isNull(i78)) {
                                    }
                                    cloudDiskFile122222222.setPreview(string13);
                                    i81 = columnIndexOrThrow16;
                                    if (cursorQuery.isNull(i81)) {
                                    }
                                    cloudDiskFile122222222.setRestype(string14);
                                    i82 = columnIndexOrThrow17;
                                    if (cursorQuery.isNull(i82)) {
                                    }
                                    cloudDiskFile122222222.setFiletype(string15);
                                    i83 = columnIndexOrThrow18;
                                    if (cursorQuery.isNull(i83)) {
                                    }
                                    cloudDiskFile122222222.setFilepath(string16);
                                    i84 = columnIndexOrThrow19;
                                    if (cursorQuery.isNull(i84)) {
                                    }
                                    cloudDiskFile122222222.setCfid(string17);
                                    i85 = columnIndexOrThrow20;
                                    if (cursorQuery.isNull(i85)) {
                                    }
                                    cloudDiskFile122222222.setCloudUserId(string18);
                                    int i11022222222 = i33;
                                    int i11122222222 = columnIndexOrThrow21;
                                    cloudDiskFile122222222.setCloudType(cursorQuery.getInt(i11122222222));
                                    int i11222222222 = columnIndexOrThrow22;
                                    int i11322222222 = i26;
                                    cloudDiskFile122222222.setSort(cursorQuery.getLong(i11222222222));
                                    int i11422222222 = columnIndexOrThrow23;
                                    cloudDiskFile122222222.setTopsort(cursorQuery.getInt(i11422222222));
                                    i86 = columnIndexOrThrow24;
                                    if (cursorQuery.isNull(i86)) {
                                    }
                                    cloudDiskFile122222222.setExtinfo(string19);
                                    columnIndexOrThrow23 = i11422222222;
                                    int i11522222222 = columnIndexOrThrow25;
                                    cloudDiskFile122222222.setDuration(cursorQuery.getLong(i11522222222));
                                    int i11622222222 = columnIndexOrThrow26;
                                    cloudDiskFile122222222.setRestypevalue(!cursorQuery.isNull(i11622222222) ? null : cursorQuery.getString(i11622222222));
                                    i88 = columnIndexOrThrow27;
                                    if (cursorQuery.isNull(i88)) {
                                    }
                                    cloudDiskFile122222222.setCreator(string20);
                                    i91 = columnIndexOrThrow28;
                                    if (cursorQuery.isNull(i91)) {
                                    }
                                    cloudDiskFile122222222.setDeleteDate(string21);
                                    i92 = columnIndexOrThrow29;
                                    if (cursorQuery.isNull(i92)) {
                                    }
                                    cloudDiskFile122222222.setExpireDate(string22);
                                    cloudDiskFile122222222.shareInfo = folderShare;
                                    cloudDiskFile122222222.setFolderAuthorization(folderAuthority);
                                    arrayList2 = arrayList;
                                    arrayList2.add(cloudDiskFile122222222);
                                    columnIndexOrThrow22 = i11222222222;
                                    columnIndexOrThrow30 = i29;
                                    columnIndexOrThrow47 = i11322222222;
                                    columnIndexOrThrow26 = i11622222222;
                                    i104 = i57;
                                    i105 = i55;
                                    i106 = i53;
                                    columnIndexOrThrow32 = i18;
                                    i108 = i31;
                                    columnIndexOrThrow45 = i38;
                                    columnIndexOrThrow34 = i48;
                                    columnIndexOrThrow33 = i47;
                                    columnIndexOrThrow41 = i17;
                                    i107 = i51;
                                    columnIndexOrThrow52 = i35;
                                    columnIndexOrThrow55 = i42;
                                    columnIndexOrThrow48 = i27;
                                    columnIndexOrThrow56 = i45;
                                    columnIndexOrThrow38 = i25;
                                    columnIndexOrThrow42 = i32;
                                    columnIndexOrThrow37 = i36;
                                    columnIndexOrThrow36 = i44;
                                    columnIndexOrThrow49 = i10922222222;
                                    columnIndexOrThrow53 = i39;
                                    columnIndexOrThrow57 = i46;
                                    columnIndexOrThrow50 = i11022222222;
                                    columnIndexOrThrow46 = i24;
                                    columnIndexOrThrow21 = i87;
                                    columnIndexOrThrow24 = i86;
                                    columnIndexOrThrow25 = i89;
                                    columnIndexOrThrow15 = i79;
                                    i94 = i77;
                                    i95 = i75;
                                    i96 = i73;
                                    i98 = i69;
                                    i99 = i67;
                                    i100 = i65;
                                    i101 = i63;
                                    columnIndexOrThrow40 = i37;
                                    columnIndexOrThrow35 = i43;
                                    i102 = i61;
                                    columnIndexOrThrow27 = i88;
                                    columnIndexOrThrow51 = i34;
                                    columnIndexOrThrow54 = i41;
                                    columnIndexOrThrow31 = i19;
                                    columnIndexOrThrow39 = i16;
                                    columnIndexOrThrow44 = i15;
                                }
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow39) && cursorQuery.isNull(columnIndexOrThrow40) && cursorQuery.isNull(columnIndexOrThrow41) && cursorQuery.isNull(columnIndexOrThrow42) && cursorQuery.isNull(i11) && cursorQuery.isNull(i12) && cursorQuery.isNull(i14)) {
                                i17 = columnIndexOrThrow41;
                                i16 = columnIndexOrThrow39;
                                i93 = columnIndexOrThrow37;
                                c10330Rw = null;
                                i21 = columnIndexOrThrow40;
                            } else {
                                i93 = columnIndexOrThrow37;
                                c10330Rw = new FolderShare.C10330Rw();
                                if (cursorQuery.isNull(columnIndexOrThrow39)) {
                                    i16 = columnIndexOrThrow39;
                                    string23 = cursorQuery.getString(columnIndexOrThrow39);
                                } else {
                                    i16 = columnIndexOrThrow39;
                                    string23 = null;
                                }
                                c10330Rw.setJoinpage(string23);
                                c10330Rw.setInviteCode(!cursorQuery.isNull(columnIndexOrThrow40) ? null : cursorQuery.getString(columnIndexOrThrow40));
                                c10330Rw.setShareid(!cursorQuery.isNull(columnIndexOrThrow41) ? null : cursorQuery.getString(columnIndexOrThrow41));
                                i17 = columnIndexOrThrow41;
                                i21 = columnIndexOrThrow40;
                                c10330Rw.setStartTime(cursorQuery.getLong(columnIndexOrThrow42));
                                c10330Rw.setEndTime(cursorQuery.getLong(i11));
                                c10330Rw.setResid(!cursorQuery.isNull(i12) ? null : cursorQuery.getString(i12));
                                c10330Rw.setEncryptedId(!cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                            }
                            folderShare = new FolderShare();
                            folderShare.setOwner(!cursorQuery.isNull(columnIndexOrThrow30) ? null : cursorQuery.getString(columnIndexOrThrow30));
                            folderShare.setRestype(!cursorQuery.isNull(columnIndexOrThrow31) ? null : cursorQuery.getString(columnIndexOrThrow31));
                            folderShare.setFType(!cursorQuery.isNull(columnIndexOrThrow32) ? null : cursorQuery.getString(columnIndexOrThrow32));
                            folderShare.setWeburl(!cursorQuery.isNull(columnIndexOrThrow33) ? null : cursorQuery.getString(columnIndexOrThrow33));
                            folderShare.setName(!cursorQuery.isNull(columnIndexOrThrow34) ? null : cursorQuery.getString(columnIndexOrThrow34));
                            folderShare.setShareid(!cursorQuery.isNull(columnIndexOrThrow35) ? null : cursorQuery.getString(columnIndexOrThrow35));
                            folderShare.setEnd(!cursorQuery.isNull(columnIndexOrThrow36) ? null : cursorQuery.getString(columnIndexOrThrow36));
                            i22 = i93;
                            if (cursorQuery.isNull(i22)) {
                                i15 = i12;
                                string24 = cursorQuery.getString(i22);
                            } else {
                                i15 = i12;
                                string24 = null;
                            }
                            folderShare.setType(string24);
                            i18 = columnIndexOrThrow32;
                            i23 = i13;
                            i19 = columnIndexOrThrow31;
                            folderShare.setBegin(cursorQuery.getLong(i23));
                            folderShare.setRw(c10330Rw);
                            i24 = columnIndexOrThrow46;
                            if (cursorQuery.isNull(i24)) {
                            }
                            i29 = columnIndexOrThrow30;
                            i31 = i11;
                            i32 = columnIndexOrThrow42;
                            i33 = columnIndexOrThrow50;
                            i34 = columnIndexOrThrow51;
                            i35 = columnIndexOrThrow52;
                            i36 = i22;
                            i37 = i21;
                            i38 = i14;
                            i39 = columnIndexOrThrow53;
                            i41 = columnIndexOrThrow54;
                            i42 = columnIndexOrThrow55;
                            i44 = columnIndexOrThrow36;
                            i43 = columnIndexOrThrow35;
                            i45 = columnIndexOrThrow56;
                            i46 = columnIndexOrThrow57;
                            i48 = columnIndexOrThrow34;
                            folderAuthority = new FolderAuthority();
                            i47 = columnIndexOrThrow33;
                            folderAuthority.setCreate(cursorQuery.getInt(i24));
                            folderAuthority.setDelete(cursorQuery.getInt(i26));
                            folderAuthority.setDownload(cursorQuery.getInt(i27));
                            folderAuthority.setEdit(cursorQuery.getInt(i28));
                            folderAuthority.setForward(cursorQuery.getInt(i33));
                            folderAuthority.setMove(cursorQuery.getInt(i34));
                            folderAuthority.setOpen(cursorQuery.getInt(i35));
                            folderAuthority.setRename(cursorQuery.getInt(i39));
                            folderAuthority.setRole(cursorQuery.getInt(i41));
                            folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                            folderAuthority.setSave(cursorQuery.getInt(i45));
                            folderAuthority.setUpload(cursorQuery.getInt(i46));
                            CloudDiskFile1 cloudDiskFile1222222222 = new CloudDiskFile1();
                            int i109222222222 = i28;
                            i49 = i107;
                            if (cursorQuery.isNull(i49)) {
                            }
                            cloudDiskFile1222222222.setPuid(string);
                            i52 = i106;
                            if (cursorQuery.isNull(i52)) {
                            }
                            cloudDiskFile1222222222.setSize(string2);
                            i54 = i105;
                            if (cursorQuery.isNull(i54)) {
                            }
                            cloudDiskFile1222222222.setUploadDate(string3);
                            i56 = i104;
                            if (cursorQuery.isNull(i56)) {
                            }
                            cloudDiskFile1222222222.setCrc(string4);
                            i58 = i103;
                            if (cursorQuery.getInt(i58) == 0) {
                            }
                            cloudDiskFile1222222222.setIsfile(z11);
                            i59 = i102;
                            if (cursorQuery.isNull(i59)) {
                            }
                            cloudDiskFile1222222222.setName(string5);
                            i62 = i101;
                            if (cursorQuery.isNull(i62)) {
                            }
                            cloudDiskFile1222222222.setResid(string6);
                            i64 = i100;
                            if (cursorQuery.isNull(i64)) {
                            }
                            cloudDiskFile1222222222.setObjectId(string7);
                            i66 = i99;
                            if (cursorQuery.isNull(i66)) {
                            }
                            cloudDiskFile1222222222.setDownUrl(string8);
                            i68 = i98;
                            if (cursorQuery.isNull(i68)) {
                            }
                            cloudDiskFile1222222222.setParentPath(string9);
                            i71 = i97;
                            if (cursorQuery.getInt(i71) == 0) {
                            }
                            cloudDiskFile1222222222.setIsempty(z12);
                            i72 = i96;
                            if (cursorQuery.isNull(i72)) {
                            }
                            cloudDiskFile1222222222.setSuffix(string10);
                            i74 = i95;
                            if (cursorQuery.isNull(i74)) {
                            }
                            cloudDiskFile1222222222.setThumbnail(string11);
                            i76 = i94;
                            if (cursorQuery.isNull(i76)) {
                            }
                            cloudDiskFile1222222222.setLocal_path(string12);
                            i78 = columnIndexOrThrow15;
                            if (cursorQuery.isNull(i78)) {
                            }
                            cloudDiskFile1222222222.setPreview(string13);
                            i81 = columnIndexOrThrow16;
                            if (cursorQuery.isNull(i81)) {
                            }
                            cloudDiskFile1222222222.setRestype(string14);
                            i82 = columnIndexOrThrow17;
                            if (cursorQuery.isNull(i82)) {
                            }
                            cloudDiskFile1222222222.setFiletype(string15);
                            i83 = columnIndexOrThrow18;
                            if (cursorQuery.isNull(i83)) {
                            }
                            cloudDiskFile1222222222.setFilepath(string16);
                            i84 = columnIndexOrThrow19;
                            if (cursorQuery.isNull(i84)) {
                            }
                            cloudDiskFile1222222222.setCfid(string17);
                            i85 = columnIndexOrThrow20;
                            if (cursorQuery.isNull(i85)) {
                            }
                            cloudDiskFile1222222222.setCloudUserId(string18);
                            int i110222222222 = i33;
                            int i111222222222 = columnIndexOrThrow21;
                            cloudDiskFile1222222222.setCloudType(cursorQuery.getInt(i111222222222));
                            int i112222222222 = columnIndexOrThrow22;
                            int i113222222222 = i26;
                            cloudDiskFile1222222222.setSort(cursorQuery.getLong(i112222222222));
                            int i114222222222 = columnIndexOrThrow23;
                            cloudDiskFile1222222222.setTopsort(cursorQuery.getInt(i114222222222));
                            i86 = columnIndexOrThrow24;
                            if (cursorQuery.isNull(i86)) {
                            }
                            cloudDiskFile1222222222.setExtinfo(string19);
                            columnIndexOrThrow23 = i114222222222;
                            int i115222222222 = columnIndexOrThrow25;
                            cloudDiskFile1222222222.setDuration(cursorQuery.getLong(i115222222222));
                            int i116222222222 = columnIndexOrThrow26;
                            cloudDiskFile1222222222.setRestypevalue(!cursorQuery.isNull(i116222222222) ? null : cursorQuery.getString(i116222222222));
                            i88 = columnIndexOrThrow27;
                            if (cursorQuery.isNull(i88)) {
                            }
                            cloudDiskFile1222222222.setCreator(string20);
                            i91 = columnIndexOrThrow28;
                            if (cursorQuery.isNull(i91)) {
                            }
                            cloudDiskFile1222222222.setDeleteDate(string21);
                            i92 = columnIndexOrThrow29;
                            if (cursorQuery.isNull(i92)) {
                            }
                            cloudDiskFile1222222222.setExpireDate(string22);
                            cloudDiskFile1222222222.shareInfo = folderShare;
                            cloudDiskFile1222222222.setFolderAuthorization(folderAuthority);
                            arrayList2 = arrayList;
                            arrayList2.add(cloudDiskFile1222222222);
                            columnIndexOrThrow22 = i112222222222;
                            columnIndexOrThrow30 = i29;
                            columnIndexOrThrow47 = i113222222222;
                            columnIndexOrThrow26 = i116222222222;
                            i104 = i57;
                            i105 = i55;
                            i106 = i53;
                            columnIndexOrThrow32 = i18;
                            i108 = i31;
                            columnIndexOrThrow45 = i38;
                            columnIndexOrThrow34 = i48;
                            columnIndexOrThrow33 = i47;
                            columnIndexOrThrow41 = i17;
                            i107 = i51;
                            columnIndexOrThrow52 = i35;
                            columnIndexOrThrow55 = i42;
                            columnIndexOrThrow48 = i27;
                            columnIndexOrThrow56 = i45;
                            columnIndexOrThrow38 = i25;
                            columnIndexOrThrow42 = i32;
                            columnIndexOrThrow37 = i36;
                            columnIndexOrThrow36 = i44;
                            columnIndexOrThrow49 = i109222222222;
                            columnIndexOrThrow53 = i39;
                            columnIndexOrThrow57 = i46;
                            columnIndexOrThrow50 = i110222222222;
                            columnIndexOrThrow46 = i24;
                            columnIndexOrThrow21 = i87;
                            columnIndexOrThrow24 = i86;
                            columnIndexOrThrow25 = i89;
                            columnIndexOrThrow15 = i79;
                            i94 = i77;
                            i95 = i75;
                            i96 = i73;
                            i98 = i69;
                            i99 = i67;
                            i100 = i65;
                            i101 = i63;
                            columnIndexOrThrow40 = i37;
                            columnIndexOrThrow35 = i43;
                            i102 = i61;
                            columnIndexOrThrow27 = i88;
                            columnIndexOrThrow51 = i34;
                            columnIndexOrThrow54 = i41;
                            columnIndexOrThrow31 = i19;
                            columnIndexOrThrow39 = i16;
                            columnIndexOrThrow44 = i15;
                        }
                        i13 = columnIndexOrThrow38;
                        i14 = columnIndexOrThrow45;
                        if (cursorQuery.isNull(columnIndexOrThrow39)) {
                            i93 = columnIndexOrThrow37;
                            c10330Rw = new FolderShare.C10330Rw();
                            if (cursorQuery.isNull(columnIndexOrThrow39)) {
                            }
                            c10330Rw.setJoinpage(string23);
                            c10330Rw.setInviteCode(!cursorQuery.isNull(columnIndexOrThrow40) ? null : cursorQuery.getString(columnIndexOrThrow40));
                            c10330Rw.setShareid(!cursorQuery.isNull(columnIndexOrThrow41) ? null : cursorQuery.getString(columnIndexOrThrow41));
                            i17 = columnIndexOrThrow41;
                            i21 = columnIndexOrThrow40;
                            c10330Rw.setStartTime(cursorQuery.getLong(columnIndexOrThrow42));
                            c10330Rw.setEndTime(cursorQuery.getLong(i11));
                            c10330Rw.setResid(!cursorQuery.isNull(i12) ? null : cursorQuery.getString(i12));
                            c10330Rw.setEncryptedId(!cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                            folderShare = new FolderShare();
                            folderShare.setOwner(!cursorQuery.isNull(columnIndexOrThrow30) ? null : cursorQuery.getString(columnIndexOrThrow30));
                            folderShare.setRestype(!cursorQuery.isNull(columnIndexOrThrow31) ? null : cursorQuery.getString(columnIndexOrThrow31));
                            folderShare.setFType(!cursorQuery.isNull(columnIndexOrThrow32) ? null : cursorQuery.getString(columnIndexOrThrow32));
                            folderShare.setWeburl(!cursorQuery.isNull(columnIndexOrThrow33) ? null : cursorQuery.getString(columnIndexOrThrow33));
                            folderShare.setName(!cursorQuery.isNull(columnIndexOrThrow34) ? null : cursorQuery.getString(columnIndexOrThrow34));
                            folderShare.setShareid(!cursorQuery.isNull(columnIndexOrThrow35) ? null : cursorQuery.getString(columnIndexOrThrow35));
                            folderShare.setEnd(!cursorQuery.isNull(columnIndexOrThrow36) ? null : cursorQuery.getString(columnIndexOrThrow36));
                            i22 = i93;
                            if (cursorQuery.isNull(i22)) {
                            }
                            folderShare.setType(string24);
                            i18 = columnIndexOrThrow32;
                            i23 = i13;
                            i19 = columnIndexOrThrow31;
                            folderShare.setBegin(cursorQuery.getLong(i23));
                            folderShare.setRw(c10330Rw);
                        }
                        i24 = columnIndexOrThrow46;
                        if (cursorQuery.isNull(i24)) {
                        }
                        i29 = columnIndexOrThrow30;
                        i31 = i11;
                        i32 = columnIndexOrThrow42;
                        i33 = columnIndexOrThrow50;
                        i34 = columnIndexOrThrow51;
                        i35 = columnIndexOrThrow52;
                        i36 = i22;
                        i37 = i21;
                        i38 = i14;
                        i39 = columnIndexOrThrow53;
                        i41 = columnIndexOrThrow54;
                        i42 = columnIndexOrThrow55;
                        i44 = columnIndexOrThrow36;
                        i43 = columnIndexOrThrow35;
                        i45 = columnIndexOrThrow56;
                        i46 = columnIndexOrThrow57;
                        i48 = columnIndexOrThrow34;
                        folderAuthority = new FolderAuthority();
                        i47 = columnIndexOrThrow33;
                        folderAuthority.setCreate(cursorQuery.getInt(i24));
                        folderAuthority.setDelete(cursorQuery.getInt(i26));
                        folderAuthority.setDownload(cursorQuery.getInt(i27));
                        folderAuthority.setEdit(cursorQuery.getInt(i28));
                        folderAuthority.setForward(cursorQuery.getInt(i33));
                        folderAuthority.setMove(cursorQuery.getInt(i34));
                        folderAuthority.setOpen(cursorQuery.getInt(i35));
                        folderAuthority.setRename(cursorQuery.getInt(i39));
                        folderAuthority.setRole(cursorQuery.getInt(i41));
                        folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                        folderAuthority.setSave(cursorQuery.getInt(i45));
                        folderAuthority.setUpload(cursorQuery.getInt(i46));
                        CloudDiskFile1 cloudDiskFile12222222222 = new CloudDiskFile1();
                        int i1092222222222 = i28;
                        i49 = i107;
                        if (cursorQuery.isNull(i49)) {
                        }
                        cloudDiskFile12222222222.setPuid(string);
                        i52 = i106;
                        if (cursorQuery.isNull(i52)) {
                        }
                        cloudDiskFile12222222222.setSize(string2);
                        i54 = i105;
                        if (cursorQuery.isNull(i54)) {
                        }
                        cloudDiskFile12222222222.setUploadDate(string3);
                        i56 = i104;
                        if (cursorQuery.isNull(i56)) {
                        }
                        cloudDiskFile12222222222.setCrc(string4);
                        i58 = i103;
                        if (cursorQuery.getInt(i58) == 0) {
                        }
                        cloudDiskFile12222222222.setIsfile(z11);
                        i59 = i102;
                        if (cursorQuery.isNull(i59)) {
                        }
                        cloudDiskFile12222222222.setName(string5);
                        i62 = i101;
                        if (cursorQuery.isNull(i62)) {
                        }
                        cloudDiskFile12222222222.setResid(string6);
                        i64 = i100;
                        if (cursorQuery.isNull(i64)) {
                        }
                        cloudDiskFile12222222222.setObjectId(string7);
                        i66 = i99;
                        if (cursorQuery.isNull(i66)) {
                        }
                        cloudDiskFile12222222222.setDownUrl(string8);
                        i68 = i98;
                        if (cursorQuery.isNull(i68)) {
                        }
                        cloudDiskFile12222222222.setParentPath(string9);
                        i71 = i97;
                        if (cursorQuery.getInt(i71) == 0) {
                        }
                        cloudDiskFile12222222222.setIsempty(z12);
                        i72 = i96;
                        if (cursorQuery.isNull(i72)) {
                        }
                        cloudDiskFile12222222222.setSuffix(string10);
                        i74 = i95;
                        if (cursorQuery.isNull(i74)) {
                        }
                        cloudDiskFile12222222222.setThumbnail(string11);
                        i76 = i94;
                        if (cursorQuery.isNull(i76)) {
                        }
                        cloudDiskFile12222222222.setLocal_path(string12);
                        i78 = columnIndexOrThrow15;
                        if (cursorQuery.isNull(i78)) {
                        }
                        cloudDiskFile12222222222.setPreview(string13);
                        i81 = columnIndexOrThrow16;
                        if (cursorQuery.isNull(i81)) {
                        }
                        cloudDiskFile12222222222.setRestype(string14);
                        i82 = columnIndexOrThrow17;
                        if (cursorQuery.isNull(i82)) {
                        }
                        cloudDiskFile12222222222.setFiletype(string15);
                        i83 = columnIndexOrThrow18;
                        if (cursorQuery.isNull(i83)) {
                        }
                        cloudDiskFile12222222222.setFilepath(string16);
                        i84 = columnIndexOrThrow19;
                        if (cursorQuery.isNull(i84)) {
                        }
                        cloudDiskFile12222222222.setCfid(string17);
                        i85 = columnIndexOrThrow20;
                        if (cursorQuery.isNull(i85)) {
                        }
                        cloudDiskFile12222222222.setCloudUserId(string18);
                        int i1102222222222 = i33;
                        int i1112222222222 = columnIndexOrThrow21;
                        cloudDiskFile12222222222.setCloudType(cursorQuery.getInt(i1112222222222));
                        int i1122222222222 = columnIndexOrThrow22;
                        int i1132222222222 = i26;
                        cloudDiskFile12222222222.setSort(cursorQuery.getLong(i1122222222222));
                        int i1142222222222 = columnIndexOrThrow23;
                        cloudDiskFile12222222222.setTopsort(cursorQuery.getInt(i1142222222222));
                        i86 = columnIndexOrThrow24;
                        if (cursorQuery.isNull(i86)) {
                        }
                        cloudDiskFile12222222222.setExtinfo(string19);
                        columnIndexOrThrow23 = i1142222222222;
                        int i1152222222222 = columnIndexOrThrow25;
                        cloudDiskFile12222222222.setDuration(cursorQuery.getLong(i1152222222222));
                        int i1162222222222 = columnIndexOrThrow26;
                        cloudDiskFile12222222222.setRestypevalue(!cursorQuery.isNull(i1162222222222) ? null : cursorQuery.getString(i1162222222222));
                        i88 = columnIndexOrThrow27;
                        if (cursorQuery.isNull(i88)) {
                        }
                        cloudDiskFile12222222222.setCreator(string20);
                        i91 = columnIndexOrThrow28;
                        if (cursorQuery.isNull(i91)) {
                        }
                        cloudDiskFile12222222222.setDeleteDate(string21);
                        i92 = columnIndexOrThrow29;
                        if (cursorQuery.isNull(i92)) {
                        }
                        cloudDiskFile12222222222.setExpireDate(string22);
                        cloudDiskFile12222222222.shareInfo = folderShare;
                        cloudDiskFile12222222222.setFolderAuthorization(folderAuthority);
                        arrayList2 = arrayList;
                        arrayList2.add(cloudDiskFile12222222222);
                        columnIndexOrThrow22 = i1122222222222;
                        columnIndexOrThrow30 = i29;
                        columnIndexOrThrow47 = i1132222222222;
                        columnIndexOrThrow26 = i1162222222222;
                        i104 = i57;
                        i105 = i55;
                        i106 = i53;
                        columnIndexOrThrow32 = i18;
                        i108 = i31;
                        columnIndexOrThrow45 = i38;
                        columnIndexOrThrow34 = i48;
                        columnIndexOrThrow33 = i47;
                        columnIndexOrThrow41 = i17;
                        i107 = i51;
                        columnIndexOrThrow52 = i35;
                        columnIndexOrThrow55 = i42;
                        columnIndexOrThrow48 = i27;
                        columnIndexOrThrow56 = i45;
                        columnIndexOrThrow38 = i25;
                        columnIndexOrThrow42 = i32;
                        columnIndexOrThrow37 = i36;
                        columnIndexOrThrow36 = i44;
                        columnIndexOrThrow49 = i1092222222222;
                        columnIndexOrThrow53 = i39;
                        columnIndexOrThrow57 = i46;
                        columnIndexOrThrow50 = i1102222222222;
                        columnIndexOrThrow46 = i24;
                        columnIndexOrThrow21 = i87;
                        columnIndexOrThrow24 = i86;
                        columnIndexOrThrow25 = i89;
                        columnIndexOrThrow15 = i79;
                        i94 = i77;
                        i95 = i75;
                        i96 = i73;
                        i98 = i69;
                        i99 = i67;
                        i100 = i65;
                        i101 = i63;
                        columnIndexOrThrow40 = i37;
                        columnIndexOrThrow35 = i43;
                        i102 = i61;
                        columnIndexOrThrow27 = i88;
                        columnIndexOrThrow51 = i34;
                        columnIndexOrThrow54 = i41;
                        columnIndexOrThrow31 = i19;
                        columnIndexOrThrow39 = i16;
                        columnIndexOrThrow44 = i15;
                    } else {
                        i11 = i108;
                    }
                    arrayList = arrayList2;
                    i12 = columnIndexOrThrow44;
                    i13 = columnIndexOrThrow38;
                    i14 = columnIndexOrThrow45;
                    if (cursorQuery.isNull(columnIndexOrThrow39)) {
                    }
                    i24 = columnIndexOrThrow46;
                    if (cursorQuery.isNull(i24)) {
                    }
                    i29 = columnIndexOrThrow30;
                    i31 = i11;
                    i32 = columnIndexOrThrow42;
                    i33 = columnIndexOrThrow50;
                    i34 = columnIndexOrThrow51;
                    i35 = columnIndexOrThrow52;
                    i36 = i22;
                    i37 = i21;
                    i38 = i14;
                    i39 = columnIndexOrThrow53;
                    i41 = columnIndexOrThrow54;
                    i42 = columnIndexOrThrow55;
                    i44 = columnIndexOrThrow36;
                    i43 = columnIndexOrThrow35;
                    i45 = columnIndexOrThrow56;
                    i46 = columnIndexOrThrow57;
                    i48 = columnIndexOrThrow34;
                    folderAuthority = new FolderAuthority();
                    i47 = columnIndexOrThrow33;
                    folderAuthority.setCreate(cursorQuery.getInt(i24));
                    folderAuthority.setDelete(cursorQuery.getInt(i26));
                    folderAuthority.setDownload(cursorQuery.getInt(i27));
                    folderAuthority.setEdit(cursorQuery.getInt(i28));
                    folderAuthority.setForward(cursorQuery.getInt(i33));
                    folderAuthority.setMove(cursorQuery.getInt(i34));
                    folderAuthority.setOpen(cursorQuery.getInt(i35));
                    folderAuthority.setRename(cursorQuery.getInt(i39));
                    folderAuthority.setRole(cursorQuery.getInt(i41));
                    folderAuthority.setRoleStr(!cursorQuery.isNull(i42) ? null : cursorQuery.getString(i42));
                    folderAuthority.setSave(cursorQuery.getInt(i45));
                    folderAuthority.setUpload(cursorQuery.getInt(i46));
                    CloudDiskFile1 cloudDiskFile122222222222 = new CloudDiskFile1();
                    int i10922222222222 = i28;
                    i49 = i107;
                    if (cursorQuery.isNull(i49)) {
                    }
                    cloudDiskFile122222222222.setPuid(string);
                    i52 = i106;
                    if (cursorQuery.isNull(i52)) {
                    }
                    cloudDiskFile122222222222.setSize(string2);
                    i54 = i105;
                    if (cursorQuery.isNull(i54)) {
                    }
                    cloudDiskFile122222222222.setUploadDate(string3);
                    i56 = i104;
                    if (cursorQuery.isNull(i56)) {
                    }
                    cloudDiskFile122222222222.setCrc(string4);
                    i58 = i103;
                    if (cursorQuery.getInt(i58) == 0) {
                    }
                    cloudDiskFile122222222222.setIsfile(z11);
                    i59 = i102;
                    if (cursorQuery.isNull(i59)) {
                    }
                    cloudDiskFile122222222222.setName(string5);
                    i62 = i101;
                    if (cursorQuery.isNull(i62)) {
                    }
                    cloudDiskFile122222222222.setResid(string6);
                    i64 = i100;
                    if (cursorQuery.isNull(i64)) {
                    }
                    cloudDiskFile122222222222.setObjectId(string7);
                    i66 = i99;
                    if (cursorQuery.isNull(i66)) {
                    }
                    cloudDiskFile122222222222.setDownUrl(string8);
                    i68 = i98;
                    if (cursorQuery.isNull(i68)) {
                    }
                    cloudDiskFile122222222222.setParentPath(string9);
                    i71 = i97;
                    if (cursorQuery.getInt(i71) == 0) {
                    }
                    cloudDiskFile122222222222.setIsempty(z12);
                    i72 = i96;
                    if (cursorQuery.isNull(i72)) {
                    }
                    cloudDiskFile122222222222.setSuffix(string10);
                    i74 = i95;
                    if (cursorQuery.isNull(i74)) {
                    }
                    cloudDiskFile122222222222.setThumbnail(string11);
                    i76 = i94;
                    if (cursorQuery.isNull(i76)) {
                    }
                    cloudDiskFile122222222222.setLocal_path(string12);
                    i78 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i78)) {
                    }
                    cloudDiskFile122222222222.setPreview(string13);
                    i81 = columnIndexOrThrow16;
                    if (cursorQuery.isNull(i81)) {
                    }
                    cloudDiskFile122222222222.setRestype(string14);
                    i82 = columnIndexOrThrow17;
                    if (cursorQuery.isNull(i82)) {
                    }
                    cloudDiskFile122222222222.setFiletype(string15);
                    i83 = columnIndexOrThrow18;
                    if (cursorQuery.isNull(i83)) {
                    }
                    cloudDiskFile122222222222.setFilepath(string16);
                    i84 = columnIndexOrThrow19;
                    if (cursorQuery.isNull(i84)) {
                    }
                    cloudDiskFile122222222222.setCfid(string17);
                    i85 = columnIndexOrThrow20;
                    if (cursorQuery.isNull(i85)) {
                    }
                    cloudDiskFile122222222222.setCloudUserId(string18);
                    int i11022222222222 = i33;
                    int i11122222222222 = columnIndexOrThrow21;
                    cloudDiskFile122222222222.setCloudType(cursorQuery.getInt(i11122222222222));
                    int i11222222222222 = columnIndexOrThrow22;
                    int i11322222222222 = i26;
                    cloudDiskFile122222222222.setSort(cursorQuery.getLong(i11222222222222));
                    int i11422222222222 = columnIndexOrThrow23;
                    cloudDiskFile122222222222.setTopsort(cursorQuery.getInt(i11422222222222));
                    i86 = columnIndexOrThrow24;
                    if (cursorQuery.isNull(i86)) {
                    }
                    cloudDiskFile122222222222.setExtinfo(string19);
                    columnIndexOrThrow23 = i11422222222222;
                    int i11522222222222 = columnIndexOrThrow25;
                    cloudDiskFile122222222222.setDuration(cursorQuery.getLong(i11522222222222));
                    int i11622222222222 = columnIndexOrThrow26;
                    cloudDiskFile122222222222.setRestypevalue(!cursorQuery.isNull(i11622222222222) ? null : cursorQuery.getString(i11622222222222));
                    i88 = columnIndexOrThrow27;
                    if (cursorQuery.isNull(i88)) {
                    }
                    cloudDiskFile122222222222.setCreator(string20);
                    i91 = columnIndexOrThrow28;
                    if (cursorQuery.isNull(i91)) {
                    }
                    cloudDiskFile122222222222.setDeleteDate(string21);
                    i92 = columnIndexOrThrow29;
                    if (cursorQuery.isNull(i92)) {
                    }
                    cloudDiskFile122222222222.setExpireDate(string22);
                    cloudDiskFile122222222222.shareInfo = folderShare;
                    cloudDiskFile122222222222.setFolderAuthorization(folderAuthority);
                    arrayList2 = arrayList;
                    arrayList2.add(cloudDiskFile122222222222);
                    columnIndexOrThrow22 = i11222222222222;
                    columnIndexOrThrow30 = i29;
                    columnIndexOrThrow47 = i11322222222222;
                    columnIndexOrThrow26 = i11622222222222;
                    i104 = i57;
                    i105 = i55;
                    i106 = i53;
                    columnIndexOrThrow32 = i18;
                    i108 = i31;
                    columnIndexOrThrow45 = i38;
                    columnIndexOrThrow34 = i48;
                    columnIndexOrThrow33 = i47;
                    columnIndexOrThrow41 = i17;
                    i107 = i51;
                    columnIndexOrThrow52 = i35;
                    columnIndexOrThrow55 = i42;
                    columnIndexOrThrow48 = i27;
                    columnIndexOrThrow56 = i45;
                    columnIndexOrThrow38 = i25;
                    columnIndexOrThrow42 = i32;
                    columnIndexOrThrow37 = i36;
                    columnIndexOrThrow36 = i44;
                    columnIndexOrThrow49 = i10922222222222;
                    columnIndexOrThrow53 = i39;
                    columnIndexOrThrow57 = i46;
                    columnIndexOrThrow50 = i11022222222222;
                    columnIndexOrThrow46 = i24;
                    columnIndexOrThrow21 = i87;
                    columnIndexOrThrow24 = i86;
                    columnIndexOrThrow25 = i89;
                    columnIndexOrThrow15 = i79;
                    i94 = i77;
                    i95 = i75;
                    i96 = i73;
                    i98 = i69;
                    i99 = i67;
                    i100 = i65;
                    i101 = i63;
                    columnIndexOrThrow40 = i37;
                    columnIndexOrThrow35 = i43;
                    i102 = i61;
                    columnIndexOrThrow27 = i88;
                    columnIndexOrThrow51 = i34;
                    columnIndexOrThrow54 = i41;
                    columnIndexOrThrow31 = i19;
                    columnIndexOrThrow39 = i16;
                    columnIndexOrThrow44 = i15;
                }
                cursorQuery.close();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList2;
            } catch (Throwable th2) {
                cursorQuery.close();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }

        public void finalize() {
            this.val$_statement.release();
        }
    }

    @NonNull
    /* renamed from: e */
    public static List<Class<?>> m39583e() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10379c
    /* renamed from: a */
    public void mo39579a(final List<CloudDiskFile1> entities) {
        this.f35059a.assertNotSuspendingTransaction();
        this.f35059a.beginTransaction();
        try {
            this.f35060b.insert(entities);
            this.f35059a.setTransactionSuccessful();
        } finally {
            this.f35059a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10379c
    /* renamed from: b */
    public LiveData<List<CloudDiskFile1>> mo39580b(final String userId, final int cloudType, final String cfid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloud_disk WHERE cloudUserId = ? AND cloudType = ? AND cfid = ?", 3);
        if (userId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, userId);
        }
        roomSQLiteQueryAcquire.bindLong(2, cloudType);
        if (cfid == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, cfid);
        }
        return this.f35059a.getInvalidationTracker().createLiveData(new String[]{"cloud_disk"}, false, (Callable) new c(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10379c
    /* renamed from: c */
    public int mo39581c(final String userId, final int cloudType, final String cfid) {
        this.f35059a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f35061c.acquire();
        if (userId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, userId);
        }
        supportSQLiteStatementAcquire.bindLong(2, cloudType);
        if (cfid == null) {
            supportSQLiteStatementAcquire.bindNull(3);
        } else {
            supportSQLiteStatementAcquire.bindString(3, cfid);
        }
        try {
            this.f35059a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f35059a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f35059a.endTransaction();
            }
        } finally {
            this.f35061c.release(supportSQLiteStatementAcquire);
        }
    }

    public C10380d(@NonNull final RoomDatabase __db) {
        this.f35059a = __db;
        this.f35060b = new a(__db);
        this.f35061c = new b(__db);
    }
}
