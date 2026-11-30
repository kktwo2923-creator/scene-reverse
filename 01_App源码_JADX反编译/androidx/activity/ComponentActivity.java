package androidx.activity;

import a.bu0;
import a.bz;
import a.cg1;
import a.dg1;
import a.dl1;
import a.dy0;
import a.eg1;
import a.ey0;
import a.f10;
import a.f61;
import a.fc0;
import a.fg1;
import a.fy0;
import a.g10;
import a.g61;
import a.jy0;
import a.kt;
import a.ku1;
import a.lx;
import a.ly0;
import a.mu1;
import a.mz;
import a.nf;
import a.nu1;
import a.nx;
import a.o31;
import a.pf;
import a.px;
import a.q30;
import a.q41;
import a.qx;
import a.s21;
import a.sf;
import a.sx;
import a.sy;
import a.t21;
import a.tf1;
import a.tx;
import a.wf;
import a.xd1;
import a.xf1;
import a.xk1;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.SavedStateHandleAttacher;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ComponentActivity extends tx implements nu1, bu0, eg1, f61, wf {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final androidx.activity.result.a mActivityResultRegistry;
    private int mContentLayoutId;
    private ku1 mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    private final t21 mMenuHostHelper;
    private final AtomicInteger mNextLocalRequestCode;
    private final a mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<sy> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<sy> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<sy> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<sy> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<sy> mOnTrimMemoryListeners;
    final dg1 mSavedStateRegistryController;
    private mu1 mViewModelStore;
    final bz mContextAwareHelper = new bz();
    private final androidx.lifecycle.a mLifecycleRegistry = new androidx.lifecycle.a(this);

    public ComponentActivity() {
        int i = 0;
        this.mMenuHostHelper = new t21(new lx(i, this));
        dg1 dg1Var = new dg1(this);
        this.mSavedStateRegistryController = dg1Var;
        this.mOnBackPressedDispatcher = new a(new nx(i, this));
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new px(this);
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().a(new jy0() { // from class: androidx.activity.ComponentActivity.3
            @Override // a.jy0
            public final void c(ly0 ly0Var, dy0 dy0Var) {
                if (dy0Var == dy0.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        peekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        getLifecycle().a(new jy0() { // from class: androidx.activity.ComponentActivity.4
            @Override // a.jy0
            public final void c(ly0 ly0Var, dy0 dy0Var) {
                if (dy0Var == dy0.ON_DESTROY) {
                    ComponentActivity.this.mContextAwareHelper.b = null;
                    if (ComponentActivity.this.isChangingConfigurations()) {
                        return;
                    }
                    ComponentActivity.this.getViewModelStore().a();
                }
            }
        });
        getLifecycle().a(new jy0() { // from class: androidx.activity.ComponentActivity.5
            @Override // a.jy0
            public final void c(ly0 ly0Var, dy0 dy0Var) {
                ComponentActivity componentActivity = ComponentActivity.this;
                componentActivity.ensureViewModelStore();
                componentActivity.getLifecycle().b(this);
            }
        });
        dg1Var.a();
        ey0 ey0Var = ((androidx.lifecycle.a) getLifecycle()).d;
        if (ey0Var != ey0.d && ey0Var != ey0.e) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getSavedStateRegistry().b() == null) {
            xf1 xf1Var = new xf1(getSavedStateRegistry(), this);
            getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", xf1Var);
            getLifecycle().a(new SavedStateHandleAttacher(xf1Var));
        }
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new tf1(2, this));
        addOnContextAvailableListener(new g61() { // from class: a.mx
            @Override // a.g61
            public final void a(Context context) {
                ComponentActivity.c(ComponentActivity.this);
            }
        });
    }

    public static void c(ComponentActivity componentActivity) {
        Bundle a2 = componentActivity.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (a2 != null) {
            androidx.activity.result.a aVar = componentActivity.mActivityResultRegistry;
            aVar.getClass();
            ArrayList<Integer> integerArrayList = a2.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = a2.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            aVar.e = a2.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            aVar.f786a = (Random) a2.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            Bundle bundle = a2.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = aVar.h;
            bundle2.putAll(bundle);
            for (int i = 0; i < stringArrayList.size(); i++) {
                String str = stringArrayList.get(i);
                HashMap hashMap = aVar.c;
                boolean containsKey = hashMap.containsKey(str);
                HashMap hashMap2 = aVar.b;
                if (containsKey) {
                    Integer num = (Integer) hashMap.remove(str);
                    if (!bundle2.containsKey(str)) {
                        hashMap2.remove(num);
                    }
                }
                int intValue = integerArrayList.get(i).intValue();
                String str2 = stringArrayList.get(i);
                hashMap2.put(Integer.valueOf(intValue), str2);
                hashMap.put(str2, Integer.valueOf(intValue));
            }
        }
    }

    public static Bundle d(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        androidx.activity.result.a aVar = componentActivity.mActivityResultRegistry;
        aVar.getClass();
        HashMap hashMap = aVar.c;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(aVar.e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) aVar.h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", aVar.f786a);
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(o31 o31Var) {
        t21 t21Var = this.mMenuHostHelper;
        t21Var.b.add(null);
        t21Var.f572a.run();
    }

    public void addMenuProvider(o31 o31Var, ly0 ly0Var) {
        final t21 t21Var = this.mMenuHostHelper;
        t21Var.b.add(null);
        t21Var.f572a.run();
        fy0 lifecycle = ly0Var.getLifecycle();
        HashMap hashMap = t21Var.c;
        s21 s21Var = (s21) hashMap.remove(o31Var);
        if (s21Var != null) {
            s21Var.f534a.b(s21Var.b);
            s21Var.b = null;
        }
        hashMap.put(o31Var, new s21(lifecycle, new jy0() { // from class: a.q21
            @Override // a.jy0
            public final void c(ly0 ly0Var2, dy0 dy0Var) {
                dy0 dy0Var2 = dy0.ON_DESTROY;
                t21 t21Var2 = t21.this;
                if (dy0Var == dy0Var2) {
                    t21Var2.a();
                } else {
                    t21Var2.getClass();
                }
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(o31 o31Var, ly0 ly0Var, final ey0 ey0Var) {
        final t21 t21Var = this.mMenuHostHelper;
        t21Var.getClass();
        fy0 lifecycle = ly0Var.getLifecycle();
        HashMap hashMap = t21Var.c;
        s21 s21Var = (s21) hashMap.remove(o31Var);
        if (s21Var != null) {
            s21Var.f534a.b(s21Var.b);
            s21Var.b = null;
        }
        hashMap.put(o31Var, new s21(lifecycle, new jy0() { // from class: a.r21
            @Override // a.jy0
            public final void c(ly0 ly0Var2, dy0 dy0Var) {
                t21 t21Var2 = t21.this;
                t21Var2.getClass();
                dy0.Companion.getClass();
                ey0 ey0Var2 = ey0Var;
                dy0 c = by0.c(ey0Var2);
                Runnable runnable = t21Var2.f572a;
                CopyOnWriteArrayList copyOnWriteArrayList = t21Var2.b;
                if (dy0Var == c) {
                    copyOnWriteArrayList.add(null);
                    runnable.run();
                } else if (dy0Var == dy0.ON_DESTROY) {
                    t21Var2.a();
                } else if (dy0Var == by0.a(ey0Var2)) {
                    copyOnWriteArrayList.remove((Object) null);
                    runnable.run();
                }
            }
        }));
    }

    public final void addOnConfigurationChangedListener(sy syVar) {
        this.mOnConfigurationChangedListeners.add(syVar);
    }

    public final void addOnContextAvailableListener(g61 g61Var) {
        bz bzVar = this.mContextAwareHelper;
        if (bzVar.b != null) {
            g61Var.a(bzVar.b);
        }
        bzVar.f63a.add(g61Var);
    }

    public final void addOnMultiWindowModeChangedListener(sy syVar) {
        this.mOnMultiWindowModeChangedListeners.add(syVar);
    }

    public final void addOnNewIntentListener(sy syVar) {
        this.mOnNewIntentListeners.add(syVar);
    }

    public final void addOnPictureInPictureModeChangedListener(sy syVar) {
        this.mOnPictureInPictureModeChangedListeners.add(syVar);
    }

    public final void addOnTrimMemoryListener(sy syVar) {
        this.mOnTrimMemoryListeners.add(syVar);
    }

    public final void e() {
        View decorView = getWindow().getDecorView();
        xk1.A(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        xk1.A(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        xk1.A(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        xk1.A(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            sx sxVar = (sx) getLastNonConfigurationInstance();
            if (sxVar != null) {
                this.mViewModelStore = sxVar.b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new mu1();
            }
        }
    }

    public final androidx.activity.result.a getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // a.bu0
    public g10 getDefaultViewModelCreationExtras() {
        q41 q41Var = new q41(f10.b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = q41Var.f170a;
        if (application != null) {
            linkedHashMap.put(mz.j, getApplication());
        }
        linkedHashMap.put(xk1.u, this);
        linkedHashMap.put(xk1.v, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(xk1.w, getIntent().getExtras());
        }
        return q41Var;
    }

    public ku1 getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new fg1(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        sx sxVar = (sx) getLastNonConfigurationInstance();
        if (sxVar != null) {
            return sxVar.f562a;
        }
        return null;
    }

    @Override // a.tx, a.ly0
    public fy0 getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final a getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    @Override // a.eg1
    public final cg1 getSavedStateRegistry() {
        return this.mSavedStateRegistryController.b;
    }

    @Override // a.nu1
    public mu1 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.mActivityResultRegistry.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.mOnBackPressedDispatcher.b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<sy> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().a(configuration);
        }
    }

    @Override // a.tx, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.b(bundle);
        bz bzVar = this.mContextAwareHelper;
        bzVar.b = this;
        Iterator it = bzVar.f63a.iterator();
        while (it.hasNext()) {
            ((g61) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = xd1.d;
        fc0.p(this);
        if (kt.a()) {
            a aVar = this.mOnBackPressedDispatcher;
            aVar.e = qx.a(this);
            aVar.c();
        }
        int i2 = this.mContentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        t21 t21Var = this.mMenuHostHelper;
        getMenuInflater();
        Iterator it = t21Var.b.iterator();
        if (!it.hasNext()) {
            return true;
        }
        dl1.t(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = this.mMenuHostHelper.b.iterator();
        if (!it.hasNext()) {
            return false;
        }
        dl1.t(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<sy> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().a(new mz());
        }
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<sy> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().a(new mz());
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator<sy> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = this.mMenuHostHelper.b.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<sy> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().a(new mz());
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<sy> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().a(new mz());
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.mMenuHostHelper.b.iterator();
        if (!it.hasNext()) {
            return true;
        }
        dl1.t(it.next());
        throw null;
    }

    @Override // android.app.Activity, a.j6
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        sx sxVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        mu1 mu1Var = this.mViewModelStore;
        if (mu1Var == null && (sxVar = (sx) getLastNonConfigurationInstance()) != null) {
            mu1Var = sxVar.b;
        }
        if (mu1Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        sx sxVar2 = new sx();
        sxVar2.f562a = onRetainCustomNonConfigurationInstance;
        sxVar2.b = mu1Var;
        return sxVar2;
    }

    @Override // a.tx, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        fy0 lifecycle = getLifecycle();
        if (lifecycle instanceof androidx.lifecycle.a) {
            ((androidx.lifecycle.a) lifecycle).g();
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<sy> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().a(Integer.valueOf(i));
        }
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.b;
    }

    public final <I, O> sf registerForActivityResult(pf pfVar, nf nfVar) {
        return registerForActivityResult(pfVar, this.mActivityResultRegistry, nfVar);
    }

    public final <I, O> sf registerForActivityResult(pf pfVar, androidx.activity.result.a aVar, nf nfVar) {
        return aVar.d("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, pfVar, nfVar);
    }

    public void removeMenuProvider(o31 o31Var) {
        this.mMenuHostHelper.a();
    }

    public final void removeOnConfigurationChangedListener(sy syVar) {
        this.mOnConfigurationChangedListeners.remove(syVar);
    }

    public final void removeOnContextAvailableListener(g61 g61Var) {
        this.mContextAwareHelper.f63a.remove(g61Var);
    }

    public final void removeOnMultiWindowModeChangedListener(sy syVar) {
        this.mOnMultiWindowModeChangedListeners.remove(syVar);
    }

    public final void removeOnNewIntentListener(sy syVar) {
        this.mOnNewIntentListeners.remove(syVar);
    }

    public final void removeOnPictureInPictureModeChangedListener(sy syVar) {
        this.mOnPictureInPictureModeChangedListeners.remove(syVar);
    }

    public final void removeOnTrimMemoryListener(sy syVar) {
        this.mOnTrimMemoryListeners.remove(syVar);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (q30.D0()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        e();
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
