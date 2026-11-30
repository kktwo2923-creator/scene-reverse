package a;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public final class bd0 extends fc0 {
    public final EditText e;
    public final od0 f;

    public bd0(EditText editText) {
        super(13, (Object) null);
        this.e = editText;
        od0 od0Var = new od0(editText);
        this.f = od0Var;
        editText.addTextChangedListener(od0Var);
        if (dd0.b == null) {
            synchronized (dd0.f104a) {
                try {
                    if (dd0.b == null) {
                        dd0 dd0Var = new dd0();
                        try {
                            dd0.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, dd0.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        dd0.b = dd0Var;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(dd0.b);
    }

    public final InputConnection A(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection instanceof ed0 ? inputConnection : new ed0(this.e, inputConnection, editorInfo);
    }

    @Override // a.fc0
    public final void w(boolean z) {
        od0 od0Var = this.f;
        if (od0Var.f != z) {
            if (od0Var.e != null) {
                xc0 a2 = xc0.a();
                nd0 nd0Var = od0Var.e;
                a2.getClass();
                q30.o(nd0Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a2.f707a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a2.b.remove(nd0Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            od0Var.f = z;
            if (z) {
                od0.a(od0Var.c, xc0.a().b());
            }
        }
    }

    public final KeyListener z(KeyListener keyListener) {
        if (keyListener instanceof hd0) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new hd0(keyListener);
    }
}
