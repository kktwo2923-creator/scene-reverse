package a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.omarea.vtools.activities.ActivityAppXposedDetails;

/* loaded from: classes.dex */
public final class x4 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityAppXposedDetails f701a;

    public x4(ActivityAppXposedDetails activityAppXposedDetails) {
        this.f701a = activityAppXposedDetails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [a.qu0] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ou0 ou0Var;
        int i = pu0.f473a;
        if (iBinder == null) {
            ou0Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.omarea.vaddin.IAppConfigAidlInterface");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof qu0)) {
                ou0 ou0Var2 = new ou0();
                ou0Var2.f447a = iBinder;
                ou0Var = ou0Var2;
            } else {
                ou0Var = (qu0) queryLocalInterface;
            }
        }
        ActivityAppXposedDetails activityAppXposedDetails = this.f701a;
        activityAppXposedDetails.q = ou0Var;
        activityAppXposedDetails.u();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f701a.q = null;
    }
}
