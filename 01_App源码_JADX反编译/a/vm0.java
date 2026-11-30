package a;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class vm0 implements g61 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xm0 f651a;

    public vm0(xm0 xm0Var) {
        this.f651a = xm0Var;
    }

    @Override // a.g61
    public final void a(Context context) {
        xm0 xm0Var = this.f651a;
        wm0 wm0Var = xm0Var.mFragments.f285a;
        wm0Var.Y.b(wm0Var, wm0Var, null);
        Bundle a2 = xm0Var.getSavedStateRegistry().a("android:support:fragments");
        if (a2 != null) {
            Parcelable parcelable = a2.getParcelable("android:support:fragments");
            wm0 wm0Var2 = xm0Var.mFragments.f285a;
            if (!(wm0Var2 instanceof nu1)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            wm0Var2.Y.M(parcelable);
        }
    }
}
