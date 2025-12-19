package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* loaded from: classes2.dex */
public final class zzaw {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085 A[Catch: SQLiteException -> 0x00ed, TryCatch #3 {SQLiteException -> 0x00ed, blocks: (B:23:0x0046, B:25:0x0076, B:27:0x0085, B:29:0x008d, B:30:0x0090, B:31:0x00b9, B:33:0x00bc, B:35:0x00bf, B:37:0x00c7, B:38:0x00ce, B:39:0x00d1, B:41:0x00d7, B:44:0x00e8, B:45:0x00ec, B:24:0x006f), top: B:59:0x0046, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[Catch: SQLiteException -> 0x00ed, LOOP:1: B:33:0x00bc->B:38:0x00ce, LOOP_START, PHI: r3
  0x00bc: PHI (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:32:0x00ba, B:38:0x00ce] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {SQLiteException -> 0x00ed, blocks: (B:23:0x0046, B:25:0x0076, B:27:0x0085, B:29:0x008d, B:30:0x0090, B:31:0x00b9, B:33:0x00bc, B:35:0x00bf, B:37:0x00c7, B:38:0x00ce, B:39:0x00d1, B:41:0x00d7, B:44:0x00e8, B:45:0x00ec, B:24:0x006f), top: B:59:0x0046, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7 A[Catch: SQLiteException -> 0x00ed, TryCatch #3 {SQLiteException -> 0x00ed, blocks: (B:23:0x0046, B:25:0x0076, B:27:0x0085, B:29:0x008d, B:30:0x0090, B:31:0x00b9, B:33:0x00bc, B:35:0x00bf, B:37:0x00c7, B:38:0x00ce, B:39:0x00d1, B:41:0x00d7, B:44:0x00e8, B:45:0x00ec, B:24:0x006f), top: B:59:0x0046, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void zza(com.google.android.gms.measurement.internal.zzgu r12, android.database.sqlite.SQLiteDatabase r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String[] r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzaw.zza(com.google.android.gms.measurement.internal.zzgu, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    static void zzb(zzgu zzguVar, SQLiteDatabase sQLiteDatabase) {
        if (zzguVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        com.google.android.gms.internal.measurement.zzbv.zza();
        String path = sQLiteDatabase.getPath();
        int i = com.google.android.gms.internal.measurement.zzca.zzb;
        File file = new File(path);
        if (!file.setReadable(false, false)) {
            zzguVar.zze().zza("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            zzguVar.zze().zza("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            zzguVar.zze().zza("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        zzguVar.zze().zza("Failed to turn on database write permission for owner");
    }
}
