package com.facebook.common.logging;

/* loaded from: classes.dex */
public class FLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static LoggingDelegate sHandler = FLogDefaultLoggingDelegate.getInstance();

    public static void setLoggingDelegate(LoggingDelegate loggingDelegate) {
        if (loggingDelegate == null) {
            throw new IllegalArgumentException();
        }
        sHandler = loggingDelegate;
    }

    public static boolean isLoggable(int i) {
        return sHandler.isLoggable(i);
    }

    public static void setMinimumLoggingLevel(int i) {
        sHandler.setMinimumLoggingLevel(i);
    }

    public static int getMinimumLoggingLevel() {
        return sHandler.getMinimumLoggingLevel();
    }

    /* renamed from: v */
    public static void m126v(String str, String str2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(str, str2);
        }
    }

    /* renamed from: v */
    public static void m127v(String str, String str2, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(str, formatString(str2, obj));
        }
    }

    /* renamed from: v */
    public static void m128v(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m129v(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m130v(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m118v(Class<?> cls, String str) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(getTag(cls), str);
        }
    }

    /* renamed from: v */
    public static void m119v(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: v */
    public static void m120v(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: v */
    public static void m121v(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (isLoggable(2)) {
            m118v(cls, formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: v */
    public static void m122v(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: v */
    public static void m132v(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(str, formatString(str2, objArr));
        }
    }

    /* renamed from: v */
    public static void m133v(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo149v(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: v */
    public static void m124v(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo148v(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: v */
    public static void m125v(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo149v(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: v */
    public static void m131v(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo149v(str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m123v(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo149v(getTag(cls), str, th);
        }
    }

    /* renamed from: d */
    public static void m86d(String str, String str2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(str, str2);
        }
    }

    /* renamed from: d */
    public static void m87d(String str, String str2, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(str, formatString(str2, obj));
        }
    }

    /* renamed from: d */
    public static void m88d(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: d */
    public static void m89d(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: d */
    public static void m90d(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: d */
    public static void m78d(Class<?> cls, String str) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(getTag(cls), str);
        }
    }

    /* renamed from: d */
    public static void m79d(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: d */
    public static void m80d(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: d */
    public static void m81d(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(getTag(cls), formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: d */
    public static void m82d(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: d */
    public static void m92d(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            m86d(str, formatString(str2, objArr));
        }
    }

    /* renamed from: d */
    public static void m93d(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            m91d(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: d */
    public static void m84d(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo142d(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m85d(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo143d(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: d */
    public static void m91d(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo143d(str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m83d(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo143d(getTag(cls), str, th);
        }
    }

    /* renamed from: i */
    public static void m110i(String str, String str2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(str, str2);
        }
    }

    /* renamed from: i */
    public static void m111i(String str, String str2, Object obj) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(str, formatString(str2, obj));
        }
    }

    /* renamed from: i */
    public static void m112i(String str, String str2, Object obj, Object obj2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(str, formatString(str2, obj, obj2));
        }
    }

    /* renamed from: i */
    public static void m113i(String str, String str2, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(str, formatString(str2, obj, obj2, obj3));
        }
    }

    /* renamed from: i */
    public static void m114i(String str, String str2, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(str, formatString(str2, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: i */
    public static void m102i(Class<?> cls, String str) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(getTag(cls), str);
        }
    }

    /* renamed from: i */
    public static void m103i(Class<?> cls, String str, Object obj) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(getTag(cls), formatString(str, obj));
        }
    }

    /* renamed from: i */
    public static void m104i(Class<?> cls, String str, Object obj, Object obj2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(getTag(cls), formatString(str, obj, obj2));
        }
    }

    /* renamed from: i */
    public static void m105i(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(getTag(cls), formatString(str, obj, obj2, obj3));
        }
    }

    /* renamed from: i */
    public static void m106i(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(getTag(cls), formatString(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: i */
    public static void m116i(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(str, formatString(str2, objArr));
        }
    }

    /* renamed from: i */
    public static void m117i(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo147i(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: i */
    public static void m108i(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo146i(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: i */
    public static void m109i(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(4)) {
            sHandler.mo147i(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: i */
    public static void m115i(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo147i(str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m107i(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo147i(getTag(cls), str, th);
        }
    }

    /* renamed from: w */
    public static void m138w(String str, String str2) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo150w(str, str2);
        }
    }

    /* renamed from: w */
    public static void m134w(Class<?> cls, String str) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo150w(getTag(cls), str);
        }
    }

    /* renamed from: w */
    public static void m140w(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo150w(str, formatString(str2, objArr));
        }
    }

    /* renamed from: w */
    public static void m141w(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo151w(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m136w(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo150w(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: w */
    public static void m137w(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (isLoggable(5)) {
            m135w(cls, formatString(str, objArr), th);
        }
    }

    /* renamed from: w */
    public static void m139w(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo151w(str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m135w(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo151w(getTag(cls), str, th);
        }
    }

    /* renamed from: e */
    public static void m98e(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo144e(str, str2);
        }
    }

    /* renamed from: e */
    public static void m94e(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo144e(getTag(cls), str);
        }
    }

    /* renamed from: e */
    public static void m100e(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo144e(str, formatString(str2, objArr));
        }
    }

    /* renamed from: e */
    public static void m101e(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo145e(str, formatString(str2, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m96e(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo144e(getTag(cls), formatString(str, objArr));
        }
    }

    /* renamed from: e */
    public static void m97e(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo145e(getTag(cls), formatString(str, objArr), th);
        }
    }

    /* renamed from: e */
    public static void m99e(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo145e(str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m95e(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo145e(getTag(cls), str, th);
        }
    }

    public static void wtf(String str, String str2) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, str2);
        }
    }

    public static void wtf(Class<?> cls, String str) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), str);
        }
    }

    public static void wtf(String str, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr));
        }
    }

    public static void wtf(String str, Throwable th, String str2, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, formatString(str2, objArr), th);
        }
    }

    public static void wtf(Class<?> cls, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(str, objArr));
        }
    }

    public static void wtf(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(str, objArr), th);
        }
    }

    public static void wtf(String str, String str2, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(str, str2, th);
        }
    }

    public static void wtf(Class<?> cls, String str, Throwable th) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), str, th);
        }
    }

    private static String formatString(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }

    private static String getTag(Class<?> cls) {
        return cls.getSimpleName();
    }
}
