package com.facebook.soloader;

import android.os.Build;
import android.util.Log;

/* loaded from: classes2.dex */
public class LogUtil {
    private LogUtil() {
    }

    /* renamed from: e */
    public static void m196e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    /* renamed from: e */
    public static void m195e(String str, String str2) {
        Log.e(str, str2);
    }

    /* renamed from: w */
    public static void m202w(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }

    /* renamed from: w */
    public static void m201w(String str, String str2) {
        Log.w(str, str2);
    }

    /* renamed from: i */
    public static void m198i(String str, String str2, Throwable th) {
        if (isLoggable(str, 4)) {
            Log.i(str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m197i(String str, String str2) {
        if (isLoggable(str, 4)) {
            Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m194d(String str, String str2, Throwable th) {
        if (isLoggable(str, 3)) {
            Log.d(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m193d(String str, String str2) {
        if (isLoggable(str, 3)) {
            Log.d(str, str2);
        }
    }

    /* renamed from: v */
    public static void m200v(String str, String str2, Throwable th) {
        if (isLoggable(str, 2)) {
            Log.v(str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m199v(String str, String str2) {
        if (isLoggable(str, 2)) {
            Log.v(str, str2);
        }
    }

    private static boolean isLoggable(String str, int i) {
        if (Build.VERSION.SDK_INT <= 25 && str.length() > 23) {
            return Log.isLoggable(str.substring(0, 23), i);
        }
        return Log.isLoggable(str, i);
    }
}
