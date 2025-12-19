package com.facebook.common.logging;

/* loaded from: classes.dex */
public interface LoggingDelegate {
    /* renamed from: d */
    void mo142d(String str, String str2);

    /* renamed from: d */
    void mo143d(String str, String str2, Throwable th);

    /* renamed from: e */
    void mo144e(String str, String str2);

    /* renamed from: e */
    void mo145e(String str, String str2, Throwable th);

    int getMinimumLoggingLevel();

    /* renamed from: i */
    void mo146i(String str, String str2);

    /* renamed from: i */
    void mo147i(String str, String str2, Throwable th);

    boolean isLoggable(int i);

    void log(int i, String str, String str2);

    void setMinimumLoggingLevel(int i);

    /* renamed from: v */
    void mo148v(String str, String str2);

    /* renamed from: v */
    void mo149v(String str, String str2, Throwable th);

    /* renamed from: w */
    void mo150w(String str, String str2);

    /* renamed from: w */
    void mo151w(String str, String str2, Throwable th);

    void wtf(String str, String str2);

    void wtf(String str, String str2, Throwable th);
}
