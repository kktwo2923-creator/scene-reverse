package a;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.omarea.vtools.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class tm0 implements ComponentCallbacks, View.OnCreateContextMenuListener, ly0, nu1, bu0, eg1 {
    public static final Object V = new Object();
    public String A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean F;
    public ViewGroup G;
    public View H;
    public boolean I;
    public rm0 K;
    public boolean L;
    public float M;
    public LayoutInflater N;
    public boolean O;
    public androidx.lifecycle.a Q;
    public ar0 R;
    public dg1 T;
    public final ArrayList U;
    public Bundle d;
    public SparseArray e;
    public Bundle f;
    public Boolean g;
    public Bundle i;
    public tm0 j;
    public int l;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public oo0 u;
    public wm0 v;
    public tm0 x;
    public int y;
    public int z;
    public int c = -1;
    public String h = UUID.randomUUID().toString();
    public String k = null;
    public Boolean m = null;
    public po0 w = new po0();
    public boolean E = true;
    public boolean J = true;
    public ey0 P = ey0.g;
    public final androidx.lifecycle.b S = new androidx.lifecycle.b();

    public tm0() {
        new AtomicInteger();
        this.U = new ArrayList();
        this.Q = new androidx.lifecycle.a(this);
        this.T = new dg1(this);
    }

    public void A(Bundle bundle) {
    }

    public void B() {
        this.F = true;
    }

    public void C() {
        this.F = true;
    }

    public void D(View view, Bundle bundle) {
    }

    public void E(Bundle bundle) {
        this.F = true;
    }

    public void F(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.w.H();
        this.s = true;
        this.R = new ar0(getViewModelStore());
        View t = t(layoutInflater, viewGroup);
        this.H = t;
        if (t == null) {
            if (this.R.d != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.R = null;
            return;
        }
        this.R.b();
        View view = this.H;
        ar0 ar0Var = this.R;
        xk1.A(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, ar0Var);
        View view2 = this.H;
        ar0 ar0Var2 = this.R;
        xk1.A(view2, "<this>");
        view2.setTag(R.id.view_tree_view_model_store_owner, ar0Var2);
        View view3 = this.H;
        ar0 ar0Var3 = this.R;
        xk1.A(view3, "<this>");
        view3.setTag(R.id.view_tree_saved_state_registry_owner, ar0Var3);
        this.S.e(this.R);
    }

    public final void G() {
        this.w.p(1);
        if (this.H != null) {
            ar0 ar0Var = this.R;
            ar0Var.b();
            if (ar0Var.d.d.compareTo(ey0.e) >= 0) {
                this.R.a(dy0.ON_DESTROY);
            }
        }
        this.c = 1;
        this.F = false;
        v();
        if (!this.F) {
            throw new fm1(dl1.g("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        ql qlVar = new ql(getViewModelStore(), c01.e, 0);
        String canonicalName = c01.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        il1 il1Var = ((c01) qlVar.f(c01.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).d;
        if (il1Var.e <= 0) {
            this.s = false;
        } else {
            dl1.t(il1Var.d[0]);
            throw null;
        }
    }

    public final void H() {
        onLowMemory();
        for (tm0 tm0Var : this.w.c.f()) {
            if (tm0Var != null) {
                tm0Var.H();
            }
        }
    }

    public final void I(boolean z) {
        for (tm0 tm0Var : this.w.c.f()) {
            if (tm0Var != null) {
                tm0Var.I(z);
            }
        }
    }

    public final void J(boolean z) {
        for (tm0 tm0Var : this.w.c.f()) {
            if (tm0Var != null) {
                tm0Var.J(z);
            }
        }
    }

    public final boolean K() {
        if (this.B) {
            return false;
        }
        return this.w.o();
    }

    public final xm0 L() {
        xm0 d = d();
        if (d != null) {
            return d;
        }
        throw new IllegalStateException(dl1.g("Fragment ", this, " not attached to an activity."));
    }

    public final Context M() {
        Context f = f();
        if (f != null) {
            return f;
        }
        throw new IllegalStateException(dl1.g("Fragment ", this, " not attached to a context."));
    }

    public final View N() {
        View view = this.H;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(dl1.g("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public final void O(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.w.M(parcelable);
        po0 po0Var = this.w;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(1);
    }

    public final void P(int i, int i2, int i3, int i4) {
        if (this.K == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        c().d = i;
        c().e = i2;
        c().f = i3;
        c().g = i4;
    }

    public final void Q(Bundle bundle) {
        oo0 oo0Var = this.u;
        if (oo0Var != null && (oo0Var.B || oo0Var.C)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.i = bundle;
    }

    public final void R(boolean z) {
        oo0 oo0Var;
        boolean z2 = false;
        if (!this.J && z && this.c < 5 && (oo0Var = this.u) != null && this.v != null && this.n && this.O) {
            androidx.fragment.app.a f = oo0Var.f(this);
            tm0 tm0Var = f.c;
            if (tm0Var.I) {
                if (oo0Var.b) {
                    oo0Var.E = true;
                } else {
                    tm0Var.I = false;
                    f.k();
                }
            }
        }
        this.J = z;
        if (this.c < 5 && !z) {
            z2 = true;
        }
        this.I = z2;
        if (this.d != null) {
            this.g = Boolean.valueOf(z);
        }
    }

    public final void S(Intent intent) {
        wm0 wm0Var = this.v;
        if (wm0Var == null) {
            throw new IllegalStateException(dl1.g("Fragment ", this, " not attached to Activity"));
        }
        Object obj = gz.f201a;
        cz.b(wm0Var.W, intent, null);
    }

    public q30 a() {
        return new qm0(this);
    }

    public final void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.y));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.z));
        printWriter.print(" mTag=");
        printWriter.println(this.A);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.c);
        printWriter.print(" mWho=");
        printWriter.print(this.h);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.n);
        printWriter.print(" mRemoving=");
        printWriter.print(this.o);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.p);
        printWriter.print(" mInLayout=");
        printWriter.println(this.q);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.B);
        printWriter.print(" mDetached=");
        printWriter.print(this.C);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.E);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.D);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.J);
        if (this.u != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.u);
        }
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.v);
        }
        if (this.x != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.x);
        }
        if (this.i != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.i);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.d);
        }
        if (this.e != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.e);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f);
        }
        tm0 tm0Var = this.j;
        if (tm0Var == null) {
            oo0 oo0Var = this.u;
            tm0Var = (oo0Var == null || (str2 = this.k) == null) ? null : oo0Var.c.b(str2);
        }
        if (tm0Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(tm0Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.l);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        rm0 rm0Var = this.K;
        printWriter.println(rm0Var == null ? false : rm0Var.c);
        rm0 rm0Var2 = this.K;
        if (rm0Var2 != null && rm0Var2.d != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            rm0 rm0Var3 = this.K;
            printWriter.println(rm0Var3 == null ? 0 : rm0Var3.d);
        }
        rm0 rm0Var4 = this.K;
        if (rm0Var4 != null && rm0Var4.e != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            rm0 rm0Var5 = this.K;
            printWriter.println(rm0Var5 == null ? 0 : rm0Var5.e);
        }
        rm0 rm0Var6 = this.K;
        if (rm0Var6 != null && rm0Var6.f != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            rm0 rm0Var7 = this.K;
            printWriter.println(rm0Var7 == null ? 0 : rm0Var7.f);
        }
        rm0 rm0Var8 = this.K;
        if (rm0Var8 != null && rm0Var8.g != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            rm0 rm0Var9 = this.K;
            printWriter.println(rm0Var9 == null ? 0 : rm0Var9.g);
        }
        if (this.G != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.G);
        }
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.H);
        }
        rm0 rm0Var10 = this.K;
        if ((rm0Var10 == null ? null : rm0Var10.f513a) != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            rm0 rm0Var11 = this.K;
            printWriter.println(rm0Var11 == null ? null : rm0Var11.f513a);
        }
        if (f() != null) {
            ql qlVar = new ql(getViewModelStore(), c01.e, 0);
            String canonicalName = c01.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            il1 il1Var = ((c01) qlVar.f(c01.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).d;
            if (il1Var.e > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                if (il1Var.e > 0) {
                    dl1.t(il1Var.d[0]);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(il1Var.c[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("Child " + this.w + ":");
        this.w.r(wk1.e(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final rm0 c() {
        if (this.K == null) {
            rm0 rm0Var = new rm0();
            Object obj = V;
            rm0Var.k = obj;
            rm0Var.l = obj;
            rm0Var.m = obj;
            rm0Var.n = 1.0f;
            rm0Var.o = null;
            this.K = rm0Var;
        }
        return this.K;
    }

    public final xm0 d() {
        wm0 wm0Var = this.v;
        if (wm0Var == null) {
            return null;
        }
        return (xm0) wm0Var.V;
    }

    public final oo0 e() {
        if (this.v != null) {
            return this.w;
        }
        throw new IllegalStateException(dl1.g("Fragment ", this, " has not been attached yet."));
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final Context f() {
        wm0 wm0Var = this.v;
        if (wm0Var == null) {
            return null;
        }
        return wm0Var.W;
    }

    public final int g() {
        ey0 ey0Var = this.P;
        return (ey0Var == ey0.d || this.x == null) ? ey0Var.ordinal() : Math.min(ey0Var.ordinal(), this.x.g());
    }

    @Override // a.ly0
    public final fy0 getLifecycle() {
        return this.Q;
    }

    @Override // a.eg1
    public final cg1 getSavedStateRegistry() {
        return this.T.b;
    }

    @Override // a.nu1
    public final mu1 getViewModelStore() {
        if (this.u == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (g() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.u.I.f;
        mu1 mu1Var = (mu1) hashMap.get(this.h);
        if (mu1Var != null) {
            return mu1Var;
        }
        mu1 mu1Var2 = new mu1();
        hashMap.put(this.h, mu1Var2);
        return mu1Var2;
    }

    public final oo0 h() {
        oo0 oo0Var = this.u;
        if (oo0Var != null) {
            return oo0Var;
        }
        throw new IllegalStateException(dl1.g("Fragment ", this, " not associated with a fragment manager."));
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final Object i() {
        Object obj;
        rm0 rm0Var = this.K;
        if (rm0Var == null || (obj = rm0Var.l) == V) {
            return null;
        }
        return obj;
    }

    public final Resources j() {
        return M().getResources();
    }

    public final Object k() {
        Object obj;
        rm0 rm0Var = this.K;
        if (rm0Var == null || (obj = rm0Var.k) == V) {
            return null;
        }
        return obj;
    }

    public final Object l() {
        Object obj;
        rm0 rm0Var = this.K;
        if (rm0Var == null || (obj = rm0Var.m) == V) {
            return null;
        }
        return obj;
    }

    public final String m(int i) {
        return j().getString(i);
    }

    public final String n(int i, Object... objArr) {
        return j().getString(i, objArr);
    }

    public final boolean o() {
        tm0 tm0Var = this.x;
        return tm0Var != null && (tm0Var.o || tm0Var.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.F = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        L().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.F = true;
    }

    public void p() {
        this.F = true;
    }

    public final void q(int i, int i2, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void r(Context context) {
        this.F = true;
        wm0 wm0Var = this.v;
        if ((wm0Var == null ? null : wm0Var.V) != null) {
            this.F = true;
        }
    }

    public void s(Bundle bundle) {
        this.F = true;
        O(bundle);
        po0 po0Var = this.w;
        if (po0Var.p >= 1) {
            return;
        }
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(1);
    }

    public View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.h);
        if (this.y != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.y));
        }
        if (this.A != null) {
            sb.append(" tag=");
            sb.append(this.A);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.F = true;
    }

    public void v() {
        this.F = true;
    }

    public void w() {
        this.F = true;
    }

    public LayoutInflater x(Bundle bundle) {
        wm0 wm0Var = this.v;
        if (wm0Var == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        xm0 xm0Var = wm0Var.Z;
        LayoutInflater cloneInContext = xm0Var.getLayoutInflater().cloneInContext(xm0Var);
        cloneInContext.setFactory2(this.w.f);
        return cloneInContext;
    }

    public void y() {
        this.F = true;
    }

    public void z() {
        this.F = true;
    }
}
