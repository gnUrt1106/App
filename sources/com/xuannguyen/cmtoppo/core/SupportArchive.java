package com.xuannguyen.cmtoppo.core;

import java.util.LinkedHashSet;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd68f3de17494783e19a7fc02ad20e5be58a6c781d4227cdb9555de6a539f13a */
/* JADX INFO: loaded from: classes.dex */
public final class SupportArchive {
    public static final SupportArchive INSTANCE = new SupportArchive();
    public static final Regex PRELOADER_EVIDENCE_BIN = new Regex("^preloader\\.evidence_[ab]\\.bin$");
    public static final LinkedHashSet EXCLUDED_EXACT = SetsKt.plus(ArraysKt.toSet(new String[]{".app.lock", "license.wire", "license.sig", "service.json", "recovery.secret", "snapshot.cleanup.token", "session.plan", "resolved-session.json", "report.json", "_export_warnings.txt", "vivo_nv_backup.wire", "vivo_nv_backup.sig", "vivo.reserved256.orig", "vivo.local_prop.orig", "vivo-backup-dump.json"}), VivoNvBackup.FORBIDDEN_REPORT_FILES);
}
