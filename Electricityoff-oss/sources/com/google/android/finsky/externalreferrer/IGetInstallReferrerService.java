package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.p006a.BinderC1174b;
import com.google.android.p006a.C1173a;
import com.google.android.p006a.C1175c;

/* loaded from: classes2.dex */
public interface IGetInstallReferrerService extends IInterface {

    public static abstract class Stub extends BinderC1174b implements IGetInstallReferrerService {

        public static class Proxy extends C1173a implements IGetInstallReferrerService {
            Proxy(IBinder iBinder) {
                super(iBinder);
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            /* renamed from: c */
            public final Bundle mo243c(Bundle bundle) throws RemoteException {
                Parcel parcelM203a = m203a();
                C1175c.m207b(parcelM203a, bundle);
                Parcel parcelM204b = m204b(parcelM203a);
                Bundle bundle2 = (Bundle) C1175c.m206a(parcelM204b, Bundle.CREATOR);
                parcelM204b.recycle();
                return bundle2;
            }
        }

        /* renamed from: b */
        public static IGetInstallReferrerService m244b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof IGetInstallReferrerService ? (IGetInstallReferrerService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.p006a.BinderC1174b
        /* renamed from: a */
        protected final boolean mo205a(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            Bundle bundleC = mo243c((Bundle) C1175c.m206a(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            C1175c.m208c(parcel2, bundleC);
            return true;
        }
    }

    /* renamed from: c */
    Bundle mo243c(Bundle bundle) throws RemoteException;
}
