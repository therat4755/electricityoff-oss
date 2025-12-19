package com.google.android.p006a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: BaseProxy.java */
/* renamed from: com.google.android.a.a */
/* loaded from: classes2.dex */
public class C1173a implements IInterface {

    /* renamed from: a */
    private final IBinder f317a;

    /* renamed from: b */
    private final String f318b = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    protected C1173a(IBinder iBinder) {
        this.f317a = iBinder;
    }

    /* renamed from: a */
    protected final Parcel m203a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f318b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f317a;
    }

    /* renamed from: b */
    protected final Parcel m204b(Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f317a.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }
}
