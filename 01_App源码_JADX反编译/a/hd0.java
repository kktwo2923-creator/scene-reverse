package a;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class hd0 implements KeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final KeyListener f210a;
    public final fc0 b;

    public hd0(KeyListener keyListener) {
        fc0 fc0Var = new fc0(15, (Object) null);
        this.f210a = keyListener;
        this.b = fc0Var;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.f210a.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f210a.getInputType();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // android.text.method.KeyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean c;
        this.b.getClass();
        Object obj = xc0.i;
        if (i != 67) {
            if (i == 112) {
                c = kd0.c(editable, keyEvent, true);
            }
            return !this.f210a.onKeyDown(view, editable, i, keyEvent);
        }
        c = kd0.c(editable, keyEvent, false);
        if (c) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            return true;
        }
        if (!this.f210a.onKeyDown(view, editable, i, keyEvent)) {
        }
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f210a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.f210a.onKeyUp(view, editable, i, keyEvent);
    }
}
