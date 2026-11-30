package a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public class k80 extends tm0 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler W;
    public boolean f0;
    public Dialog h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final ym0 X = new ym0(2, this);
    public final h80 Y = new h80(this);
    public final i80 Z = new i80(this);
    public int a0 = 0;
    public int b0 = 0;
    public boolean c0 = true;
    public boolean d0 = true;
    public int e0 = -1;
    public final y1 g0 = new y1(0, this);
    public boolean l0 = false;

    @Override // a.tm0
    public void A(Bundle bundle) {
        Dialog dialog = this.h0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.a0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.b0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.c0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.d0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.e0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // a.tm0
    public void B() {
        this.F = true;
        Dialog dialog = this.h0;
        if (dialog != null) {
            this.i0 = false;
            dialog.show();
            View decorView = this.h0.getWindow().getDecorView();
            xk1.A(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // a.tm0
    public void C() {
        this.F = true;
        Dialog dialog = this.h0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // a.tm0
    public final void E(Bundle bundle) {
        Bundle bundle2;
        this.F = true;
        if (this.h0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.h0.onRestoreInstanceState(bundle2);
    }

    @Override // a.tm0
    public final void F(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.F(layoutInflater, viewGroup, bundle);
        if (this.H != null || this.h0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.h0.onRestoreInstanceState(bundle2);
    }

    public final void T(boolean z, boolean z2) {
        if (this.j0) {
            return;
        }
        this.j0 = true;
        this.k0 = false;
        Dialog dialog = this.h0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.h0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.W.getLooper()) {
                    onDismiss(this.h0);
                } else {
                    this.W.post(this.X);
                }
            }
        }
        this.i0 = true;
        if (this.e0 >= 0) {
            oo0 h = h();
            int i = this.e0;
            if (i < 0) {
                throw new IllegalArgumentException(wk1.d("Bad id: ", i));
            }
            h.s(new no0(h, i, 1), false);
            this.e0 = -1;
            return;
        }
        gr grVar = new gr(h());
        oo0 oo0Var = this.u;
        if (oo0Var != null && oo0Var != grVar.p) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        grVar.b(new sp0(3, this));
        if (z) {
            grVar.d(true);
        } else {
            grVar.d(false);
        }
    }

    public Dialog U() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(M(), this.b0);
    }

    public final void V(boolean z) {
        this.c0 = z;
        Dialog dialog = this.h0;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public final void W(oo0 oo0Var, String str) {
        this.j0 = false;
        this.k0 = true;
        oo0Var.getClass();
        gr grVar = new gr(oo0Var);
        grVar.e(0, this, str, 1);
        grVar.d(false);
    }

    @Override // a.tm0
    public final q30 a() {
        return new j80(this, new qm0(this));
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.i0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        T(true, true);
    }

    @Override // a.tm0
    public final void r(Context context) {
        super.r(context);
        this.S.d(this.g0);
        if (this.k0) {
            return;
        }
        this.j0 = false;
    }

    @Override // a.tm0
    public void s(Bundle bundle) {
        super.s(bundle);
        this.W = new Handler();
        this.d0 = this.z == 0;
        if (bundle != null) {
            this.a0 = bundle.getInt("android:style", 0);
            this.b0 = bundle.getInt("android:theme", 0);
            this.c0 = bundle.getBoolean("android:cancelable", true);
            this.d0 = bundle.getBoolean("android:showsDialog", this.d0);
            this.e0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // a.tm0
    public final void v() {
        this.F = true;
        Dialog dialog = this.h0;
        if (dialog != null) {
            this.i0 = true;
            dialog.setOnDismissListener(null);
            this.h0.dismiss();
            if (!this.j0) {
                onDismiss(this.h0);
            }
            this.h0 = null;
            this.l0 = false;
        }
    }

    @Override // a.tm0
    public final void w() {
        this.F = true;
        if (!this.k0 && !this.j0) {
            this.j0 = true;
        }
        y1 y1Var = this.g0;
        androidx.lifecycle.b bVar = this.S;
        bVar.getClass();
        androidx.lifecycle.b.a("removeObserver");
        a01 a01Var = (a01) bVar.b.b(y1Var);
        if (a01Var == null) {
            return;
        }
        a01Var.d();
        a01Var.b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:10:0x001a, B:12:0x0026, B:18:0x003e, B:20:0x0046, B:21:0x0050, B:23:0x0030, B:25:0x0036, B:26:0x003b, B:27:0x0068), top: B:9:0x001a }] */
    @Override // a.tm0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LayoutInflater x(Bundle bundle) {
        Context f;
        LayoutInflater x = super.x(bundle);
        boolean z = this.d0;
        if (!z || this.f0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (this.d0) {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                } else {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                }
            }
            return x;
        }
        if (z && !this.l0) {
            try {
                this.f0 = true;
                Dialog U = U();
                this.h0 = U;
                if (this.d0) {
                    int i = this.a0;
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            Window window = U.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                        } else {
                            f = f();
                            if (f instanceof Activity) {
                                this.h0.setOwnerActivity((Activity) f);
                            }
                            this.h0.setCancelable(this.c0);
                            this.h0.setOnCancelListener(this.Y);
                            this.h0.setOnDismissListener(this.Z);
                            this.l0 = true;
                        }
                    }
                    U.requestWindowFeature(1);
                    f = f();
                    if (f instanceof Activity) {
                    }
                    this.h0.setCancelable(this.c0);
                    this.h0.setOnCancelListener(this.Y);
                    this.h0.setOnDismissListener(this.Z);
                    this.l0 = true;
                } else {
                    this.h0 = null;
                }
                this.f0 = false;
            } catch (Throwable th) {
                this.f0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.h0;
        return dialog != null ? x.cloneInContext(dialog.getContext()) : x;
    }
}
