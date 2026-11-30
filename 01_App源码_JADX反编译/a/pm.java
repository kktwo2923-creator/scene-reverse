package a;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class pm extends xm0 implements tm, qn1 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private an mDelegate;
    private Resources mResources;

    public pm() {
        getSavedStateRegistry().c(DELEGATE_TAG, new nm(this));
        addOnContextAvailableListener(new om(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g();
        nn nnVar = (nn) getDelegate();
        nnVar.z();
        ((ViewGroup) nnVar.C.findViewById(R.id.content)).addView(view, layoutParams);
        nnVar.o.a(nnVar.n.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        nn nnVar = (nn) getDelegate();
        nnVar.Q = true;
        int i = nnVar.U;
        if (i == -100) {
            i = an.d;
        }
        int F = nnVar.F(context, i);
        int i2 = 0;
        if (an.c(context) && an.c(context)) {
            if (!kt.a()) {
                synchronized (an.k) {
                    try {
                        g01 g01Var = an.e;
                        if (g01Var == null) {
                            if (an.f == null) {
                                an.f = g01.a(q30.i1(context));
                            }
                            if (!((i01) an.f.f168a).f232a.isEmpty()) {
                                an.e = an.f;
                            }
                        } else if (!g01Var.equals(an.f)) {
                            g01 g01Var2 = an.e;
                            an.f = g01Var2;
                            q30.a1(context, ((i01) g01Var2.f168a).f232a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!an.h) {
                an.c.execute(new xm(context, i2));
            }
        }
        g01 s = nn.s(context);
        if (nn.m0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(nn.w(context, F, s, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof jz) {
            try {
                ((jz) context).a(nn.w(context, F, s, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (nn.l0) {
            int i3 = Build.VERSION.SDK_INT;
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f = configuration3.fontScale;
                    float f2 = configuration4.fontScale;
                    if (f != f2) {
                        configuration.fontScale = f2;
                    }
                    int i4 = configuration3.mcc;
                    int i5 = configuration4.mcc;
                    if (i4 != i5) {
                        configuration.mcc = i5;
                    }
                    int i6 = configuration3.mnc;
                    int i7 = configuration4.mnc;
                    if (i6 != i7) {
                        configuration.mnc = i7;
                    }
                    fn.a(configuration3, configuration4, configuration);
                    int i8 = configuration3.touchscreen;
                    int i9 = configuration4.touchscreen;
                    if (i8 != i9) {
                        configuration.touchscreen = i9;
                    }
                    int i10 = configuration3.keyboard;
                    int i11 = configuration4.keyboard;
                    if (i10 != i11) {
                        configuration.keyboard = i11;
                    }
                    int i12 = configuration3.keyboardHidden;
                    int i13 = configuration4.keyboardHidden;
                    if (i12 != i13) {
                        configuration.keyboardHidden = i13;
                    }
                    int i14 = configuration3.navigation;
                    int i15 = configuration4.navigation;
                    if (i14 != i15) {
                        configuration.navigation = i15;
                    }
                    int i16 = configuration3.navigationHidden;
                    int i17 = configuration4.navigationHidden;
                    if (i16 != i17) {
                        configuration.navigationHidden = i17;
                    }
                    int i18 = configuration3.orientation;
                    int i19 = configuration4.orientation;
                    if (i18 != i19) {
                        configuration.orientation = i19;
                    }
                    int i20 = configuration3.screenLayout & 15;
                    int i21 = configuration4.screenLayout & 15;
                    if (i20 != i21) {
                        configuration.screenLayout |= i21;
                    }
                    int i22 = configuration3.screenLayout & 192;
                    int i23 = configuration4.screenLayout & 192;
                    if (i22 != i23) {
                        configuration.screenLayout |= i23;
                    }
                    int i24 = configuration3.screenLayout & 48;
                    int i25 = configuration4.screenLayout & 48;
                    if (i24 != i25) {
                        configuration.screenLayout |= i25;
                    }
                    int i26 = configuration3.screenLayout & 768;
                    int i27 = configuration4.screenLayout & 768;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    int i28 = configuration3.colorMode & 3;
                    int i29 = configuration4.colorMode & 3;
                    if (i28 != i29) {
                        configuration.colorMode |= i29;
                    }
                    int i30 = configuration3.colorMode & 12;
                    int i31 = configuration4.colorMode & 12;
                    if (i30 != i31) {
                        configuration.colorMode |= i31;
                    }
                    int i32 = configuration3.uiMode & 15;
                    int i33 = configuration4.uiMode & 15;
                    if (i32 != i33) {
                        configuration.uiMode |= i33;
                    }
                    int i34 = configuration3.uiMode & 48;
                    int i35 = configuration4.uiMode & 48;
                    if (i34 != i35) {
                        configuration.uiMode |= i35;
                    }
                    int i36 = configuration3.screenWidthDp;
                    int i37 = configuration4.screenWidthDp;
                    if (i36 != i37) {
                        configuration.screenWidthDp = i37;
                    }
                    int i38 = configuration3.screenHeightDp;
                    int i39 = configuration4.screenHeightDp;
                    if (i38 != i39) {
                        configuration.screenHeightDp = i39;
                    }
                    int i40 = configuration3.smallestScreenWidthDp;
                    int i41 = configuration4.smallestScreenWidthDp;
                    if (i40 != i41) {
                        configuration.smallestScreenWidthDp = i41;
                    }
                    int i42 = configuration3.densityDpi;
                    int i43 = configuration4.densityDpi;
                    if (i42 != i43) {
                        configuration.densityDpi = i43;
                    }
                }
            }
            Configuration w = nn.w(context, F, s, configuration, true);
            jz jzVar = new jz(context, com.omarea.vtools.R.style.Theme_AppCompat_Empty);
            jzVar.a(w);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = jzVar.getTheme();
                    if (i3 >= 29) {
                        ne1.a(theme);
                    } else {
                        synchronized (me1.f374a) {
                            if (!me1.c) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                                    me1.b = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                }
                                me1.c = true;
                            }
                            Method method = me1.b;
                            if (method != null) {
                                try {
                                    method.invoke(theme, new Object[0]);
                                } catch (IllegalAccessException | InvocationTargetException e2) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                    me1.b = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = jzVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        f1 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // a.tx, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        f1 supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i) {
        nn nnVar = (nn) getDelegate();
        nnVar.z();
        return (T) nnVar.n.findViewById(i);
    }

    public final void g() {
        View decorView = getWindow().getDecorView();
        xk1.A(decorView, "<this>");
        decorView.setTag(com.omarea.vtools.R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        xk1.A(decorView2, "<this>");
        decorView2.setTag(com.omarea.vtools.R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        xk1.A(decorView3, "<this>");
        decorView3.setTag(com.omarea.vtools.R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        xk1.A(decorView4, "<this>");
        decorView4.setTag(com.omarea.vtools.R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    public an getDelegate() {
        if (this.mDelegate == null) {
            wp wpVar = an.c;
            this.mDelegate = new nn(this, null, this, this);
        }
        return this.mDelegate;
    }

    public i1 getDrawerToggleDelegate() {
        nn nnVar = (nn) getDelegate();
        nnVar.getClass();
        return new cn(nnVar, 3);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() {
        nn nnVar = (nn) getDelegate();
        if (nnVar.r == null) {
            nnVar.D();
            f1 f1Var = nnVar.q;
            nnVar.r = new mm1(f1Var != null ? f1Var.e() : nnVar.m);
        }
        return nnVar.r;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i = ks1.f327a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public f1 getSupportActionBar() {
        nn nnVar = (nn) getDelegate();
        nnVar.D();
        return nnVar.q;
    }

    @Override // a.qn1
    public Intent getSupportParentActivityIntent() {
        return q30.e0(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().b();
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        nn nnVar = (nn) getDelegate();
        if (nnVar.H && nnVar.B) {
            nnVar.D();
            f1 f1Var = nnVar.q;
            if (f1Var != null) {
                f1Var.g();
            }
        }
        qn a2 = qn.a();
        Context context = nnVar.m;
        synchronized (a2) {
            de1 de1Var = a2.f495a;
            synchronized (de1Var) {
                r01 r01Var = (r01) de1Var.b.get(context);
                if (r01Var != null) {
                    r01Var.a();
                }
            }
        }
        nnVar.T = new Configuration(nnVar.m.getResources().getConfiguration());
        nnVar.p(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(rn1 rn1Var) {
        rn1Var.getClass();
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = q30.e0(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            Context context = rn1Var.d;
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(context.getPackageManager());
            }
            ArrayList arrayList = rn1Var.c;
            int size = arrayList.size();
            try {
                for (Intent f0 = q30.f0(context, component); f0 != null; f0 = q30.f0(context, f0.getComponent())) {
                    arrayList.add(size, f0);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
    }

    @Override // a.xm0, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onLocalesChanged(g01 g01Var) {
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        f1 supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    public void onNightModeChanged(int i) {
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((nn) getDelegate()).z();
    }

    @Override // a.xm0, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        getDelegate().f();
    }

    public void onPrepareSupportNavigateUpTaskStack(rn1 rn1Var) {
    }

    @Override // a.xm0, android.app.Activity
    public void onStart() {
        super.onStart();
        ((nn) getDelegate()).p(true, false);
    }

    @Override // a.xm0, android.app.Activity
    public void onStop() {
        super.onStop();
        nn nnVar = (nn) getDelegate();
        nnVar.D();
        f1 f1Var = nnVar.q;
        if (f1Var != null) {
            f1Var.o(false);
        }
    }

    @Override // a.tm
    public void onSupportActionModeFinished(q2 q2Var) {
    }

    @Override // a.tm
    public void onSupportActionModeStarted(q2 q2Var) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        rn1 rn1Var = new rn1(this);
        onCreateSupportNavigateUpTaskStack(rn1Var);
        onPrepareSupportNavigateUpTaskStack(rn1Var);
        ArrayList arrayList = rn1Var.c;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        Object obj = gz.f201a;
        cz.a(rn1Var.d, intentArr, null);
        try {
            int i = m6.b;
            g6.a(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        getDelegate().n(charSequence);
    }

    @Override // a.tm
    public q2 onWindowStartingSupportActionMode(p2 p2Var) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        f1 supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        g();
        getDelegate().j(i);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        g();
        getDelegate().k(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g();
        getDelegate().l(view, layoutParams);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        nn nnVar = (nn) getDelegate();
        if (nnVar.l instanceof Activity) {
            nnVar.D();
            f1 f1Var = nnVar.q;
            if (f1Var instanceof mw1) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            nnVar.r = null;
            if (f1Var != null) {
                f1Var.h();
            }
            nnVar.q = null;
            if (toolbar != null) {
                Object obj = nnVar.l;
                eq1 eq1Var = new eq1(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : nnVar.s, nnVar.o);
                nnVar.q = eq1Var;
                nnVar.o.d = eq1Var.c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                nnVar.o.d = null;
            }
            nnVar.b();
        }
    }

    @Deprecated
    public void setSupportProgress(int i) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(i);
        ((nn) getDelegate()).V = i;
    }

    public q2 startSupportActionMode(p2 p2Var) {
        return getDelegate().o(p2Var);
    }

    @Override // a.tx
    public void supportInvalidateOptionsMenu() {
        getDelegate().b();
    }

    public void supportNavigateUpTo(Intent intent) {
        t41.b(this, intent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().i(i);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return t41.c(this, intent);
    }
}
