package a;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class um0 implements bg1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xm0 f622a;

    public um0(xm0 xm0Var) {
        this.f622a = xm0Var;
    }

    @Override // a.bg1
    public final Bundle a() {
        Bundle bundle = new Bundle();
        xm0 xm0Var = this.f622a;
        xm0Var.markFragmentsCreated();
        xm0Var.mFragmentLifecycleRegistry.e(dy0.ON_STOP);
        qo0 N = xm0Var.mFragments.f285a.Y.N();
        if (N != null) {
            bundle.putParcelable("android:support:fragments", N);
        }
        return bundle;
    }
}
