package a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class xm0 extends ComponentActivity implements j6, k6 {
    static final String FRAGMENTS_TAG = "android:support:fragments";
    boolean mCreated;
    boolean mResumed;
    final jn0 mFragments = new jn0(new wm0(this));
    final androidx.lifecycle.a mFragmentLifecycleRegistry = new androidx.lifecycle.a(this);
    boolean mStopped = true;

    public xm0() {
        getSavedStateRegistry().c(FRAGMENTS_TAG, new um0(this));
        addOnContextAvailableListener(new vm0(this));
    }

    public static boolean f(oo0 oo0Var) {
        boolean z = false;
        for (tm0 tm0Var : oo0Var.c.f()) {
            if (tm0Var != null) {
                wm0 wm0Var = tm0Var.v;
                if ((wm0Var == null ? null : wm0Var.Z) != null) {
                    z |= f(tm0Var.e());
                }
                ar0 ar0Var = tm0Var.R;
                ey0 ey0Var = ey0.f;
                if (ar0Var != null) {
                    ar0Var.b();
                    if (ar0Var.d.d.compareTo(ey0Var) >= 0) {
                        tm0Var.R.d.g();
                        z = true;
                    }
                }
                if (tm0Var.Q.d.compareTo(ey0Var) >= 0) {
                    tm0Var.Q.g();
                    z = true;
                }
            }
        }
        return z;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f285a.Y.f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            ql qlVar = new ql(getViewModelStore(), c01.e, 0);
            String canonicalName = c01.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            il1 il1Var = ((c01) qlVar.f(c01.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).d;
            if (il1Var.e > 0) {
                printWriter.print(str2);
                printWriter.println("Loaders:");
                if (il1Var.e > 0) {
                    dl1.t(il1Var.d[0]);
                    printWriter.print(str2);
                    printWriter.print("  #");
                    printWriter.print(il1Var.c[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        this.mFragments.f285a.Y.r(str, fileDescriptor, printWriter, strArr);
    }

    public oo0 getSupportFragmentManager() {
        return this.mFragments.f285a.Y;
    }

    @Deprecated
    public b01 getSupportLoaderManager() {
        return new d01(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        while (f(getSupportFragmentManager())) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i, i2, intent);
    }

    @Deprecated
    public void onAttachFragment(tm0 tm0Var) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mFragments.a();
        super.onConfigurationChanged(configuration);
        this.mFragments.f285a.Y.h(configuration);
    }

    @Override // androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(dy0.ON_CREATE);
        po0 po0Var = this.mFragments.f285a.Y;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            super.onCreatePanelMenu(i, menu);
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        jn0 jn0Var = this.mFragments;
        getMenuInflater();
        return jn0Var.f285a.Y.j() | true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f285a.Y.k();
        this.mFragmentLifecycleRegistry.e(dy0.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        for (tm0 tm0Var : this.mFragments.f285a.Y.c.f()) {
            if (tm0Var != null) {
                tm0Var.H();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.mFragments.f285a.Y.l();
        }
        if (i != 6) {
            return false;
        }
        return this.mFragments.f285a.Y.i();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        for (tm0 tm0Var : this.mFragments.f285a.Y.c.f()) {
            if (tm0Var != null) {
                tm0Var.I(z);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.mFragments.a();
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.mFragments.f285a.Y.m();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f285a.Y.p(5);
        this.mFragmentLifecycleRegistry.e(dy0.ON_PAUSE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        for (tm0 tm0Var : this.mFragments.f285a.Y.c.f()) {
            if (tm0Var != null) {
                tm0Var.J(z);
            }
        }
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        super.onPreparePanel(0, view, menu);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            return onPrepareOptionsPanel(view, menu) | this.mFragments.f285a.Y.o();
        }
        super.onPreparePanel(i, view, menu);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, a.j6
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f285a.Y.u(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(dy0.ON_RESUME);
        po0 po0Var = this.mFragments.f285a.Y;
        po0Var.B = false;
        po0Var.C = false;
        po0Var.I.i = false;
        po0Var.p(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            po0 po0Var = this.mFragments.f285a.Y;
            po0Var.B = false;
            po0Var.C = false;
            po0Var.I.i = false;
            po0Var.p(4);
        }
        this.mFragments.f285a.Y.u(true);
        this.mFragmentLifecycleRegistry.e(dy0.ON_START);
        po0 po0Var2 = this.mFragments.f285a.Y;
        po0Var2.B = false;
        po0Var2.C = false;
        po0Var2.I.i = false;
        po0Var2.p(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        po0 po0Var = this.mFragments.f285a.Y;
        po0Var.C = true;
        po0Var.I.i = true;
        po0Var.p(4);
        this.mFragmentLifecycleRegistry.e(dy0.ON_STOP);
    }

    public void setEnterSharedElementCallback(jk1 jk1Var) {
        int i = m6.b;
        h6.c(this, null);
    }

    public void setExitSharedElementCallback(jk1 jk1Var) {
        int i = m6.b;
        h6.d(this, null);
    }

    public void startActivityFromFragment(tm0 tm0Var, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        startActivityFromFragment(tm0Var, intent, i, (Bundle) null);
    }

    public void startActivityFromFragment(tm0 tm0Var, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            int i2 = m6.b;
            g6.b(this, intent, -1, bundle);
            return;
        }
        if (tm0Var.v == null) {
            throw new IllegalStateException(dl1.g("Fragment ", tm0Var, " not attached to Activity"));
        }
        oo0 h = tm0Var.h();
        if (h.w != null) {
            h.z.addLast(new lo0(tm0Var.h, i));
            if (intent != null && bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            h.w.a(intent);
            return;
        }
        wm0 wm0Var = h.q;
        wm0Var.getClass();
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        Object obj = gz.f201a;
        cz.b(wm0Var.W, intent, bundle);
    }

    @Deprecated
    public void startIntentSenderFromFragment(tm0 tm0Var, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        Intent intent2 = intent;
        if (i == -1) {
            int i5 = m6.b;
            g6.c(this, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (tm0Var.v == null) {
            throw new IllegalStateException(dl1.g("Fragment ", tm0Var, " not attached to Activity"));
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + tm0Var + " received the following in startIntentSenderForResult() requestCode: " + i + " IntentSender: " + intentSender + " fillInIntent: " + intent2 + " options: " + bundle);
        }
        oo0 h = tm0Var.h();
        if (h.x == null) {
            wm0 wm0Var = h.q;
            if (i != -1) {
                wm0Var.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            Activity activity = wm0Var.V;
            int i6 = m6.b;
            g6.c(activity, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        if (bundle != null) {
            if (intent2 == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + tm0Var);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        sv0 sv0Var = new sv0(intentSender, intent2, i2, i3);
        h.z.addLast(new lo0(tm0Var.h, i));
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + tm0Var + "is launching an IntentSender for result ");
        }
        h.x.a(sv0Var);
    }

    public void supportFinishAfterTransition() {
        int i = m6.b;
        h6.a(this);
    }

    public void supportPostponeEnterTransition() {
        int i = m6.b;
        h6.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        int i = m6.b;
        h6.e(this);
    }

    @Override // a.k6
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }
}
