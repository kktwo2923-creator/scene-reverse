package a;

import android.content.Context;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class hn implements Window.Callback {
    public final Window.Callback c;
    public cq1 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ nn h;

    public hn(nn nnVar, Window.Callback callback) {
        this.h = nnVar;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.c = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.e = true;
            callback.onContentChanged();
        } finally {
            this.e = false;
        }
    }

    @Override // android.view.Window.Callback
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onActionModeFinished(ActionMode actionMode) {
        this.c.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onActionModeStarted(ActionMode actionMode) {
        this.c.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onAttachedToWindow() {
        this.c.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.c.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f;
        Window.Callback callback = this.c;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.h.x(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (this.c.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        nn nnVar = this.h;
        nnVar.D();
        f1 f1Var = nnVar.q;
        if (f1Var != null && f1Var.i(keyCode, keyEvent)) {
            return true;
        }
        mn mnVar = nnVar.O;
        if (mnVar != null && nnVar.I(mnVar, keyEvent.getKeyCode(), keyEvent)) {
            mn mnVar2 = nnVar.O;
            if (mnVar2 == null) {
                return true;
            }
            mnVar2.l = true;
            return true;
        }
        if (nnVar.O == null) {
            mn C = nnVar.C(0);
            nnVar.J(C, keyEvent);
            boolean I = nnVar.I(C, keyEvent.getKeyCode(), keyEvent);
            C.k = false;
            if (I) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.c.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.c.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.c.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void onDetachedFromWindow() {
        this.c.onDetachedFromWindow();
    }

    public final boolean f(int i, Menu menu) {
        return this.c.onMenuOpened(i, menu);
    }

    public final void g(int i, Menu menu) {
        this.c.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void onPointerCaptureChanged(boolean z) {
        hw1.a(this.c, z);
    }

    public final void i(List list, Menu menu, int i) {
        gw1.a(this.c, list, menu, i);
    }

    @Override // android.view.Window.Callback
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.c.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void onWindowFocusChanged(boolean z) {
        this.c.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.e) {
            this.c.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof o21)) {
            return this.c.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        cq1 cq1Var = this.d;
        if (cq1Var != null) {
            View view = i == 0 ? new View(cq1Var.c.f136a.f160a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.c.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.c.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        f(i, menu);
        nn nnVar = this.h;
        if (i == 108) {
            nnVar.D();
            f1 f1Var = nnVar.q;
            if (f1Var != null) {
                f1Var.c(true);
            }
        } else {
            nnVar.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.g) {
            this.c.onPanelClosed(i, menu);
            return;
        }
        g(i, menu);
        nn nnVar = this.h;
        if (i == 108) {
            nnVar.D();
            f1 f1Var = nnVar.q;
            if (f1Var != null) {
                f1Var.c(false);
                return;
            }
            return;
        }
        if (i != 0) {
            nnVar.getClass();
            return;
        }
        mn C = nnVar.C(i);
        if (C.m) {
            nnVar.v(C, false);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        o21 o21Var = menu instanceof o21 ? (o21) menu : null;
        if (i == 0 && o21Var == null) {
            return false;
        }
        if (o21Var != null) {
            o21Var.x = true;
        }
        cq1 cq1Var = this.d;
        if (cq1Var != null && i == 0) {
            eq1 eq1Var = cq1Var.c;
            if (!eq1Var.d) {
                eq1Var.f136a.l = true;
                eq1Var.d = true;
            }
        }
        boolean onPreparePanel = this.c.onPreparePanel(i, view, menu);
        if (o21Var != null) {
            o21Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        o21 o21Var = this.h.C(0).h;
        if (o21Var != null) {
            i(list, o21Var, i);
        } else {
            i(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.c.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return fw1.a(this.c, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        nn nnVar = this.h;
        nnVar.getClass();
        if (i != 0) {
            return fw1.b(this.c, callback, i);
        }
        Context context = nnVar.m;
        hm1 hm1Var = new hm1();
        hm1Var.d = context;
        hm1Var.c = callback;
        hm1Var.e = new ArrayList();
        hm1Var.f = new sk1();
        q2 o = nnVar.o(hm1Var);
        if (o != null) {
            return hm1Var.o(o);
        }
        return null;
    }
}
