package a;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class xd1 extends Fragment {
    public static final /* synthetic */ int d = 0;
    public aa1 c;

    public final void a(dy0 dy0Var) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            xk1.z(activity, "activity");
            fc0.e(activity, dy0Var);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(dy0.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(dy0.ON_DESTROY);
        this.c = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(dy0.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        aa1 aa1Var = this.c;
        if (aa1Var != null) {
            aa1Var.f19a.a();
        }
        a(dy0.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        aa1 aa1Var = this.c;
        if (aa1Var != null) {
            ba1 ba1Var = aa1Var.f19a;
            int i = ba1Var.c + 1;
            ba1Var.c = i;
            if (i == 1 && ba1Var.f) {
                ba1Var.h.e(dy0.ON_START);
                ba1Var.f = false;
            }
        }
        a(dy0.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(dy0.ON_STOP);
    }
}
