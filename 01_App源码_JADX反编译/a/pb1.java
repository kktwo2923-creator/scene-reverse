package a;

import android.view.KeyEvent;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class pb1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f457a = new ArrayList();
    public wr0 b = ak.g;

    public pb1(Iterator it) {
        e(it);
    }

    public pb1(View... viewArr) {
        e(xk1.C0(viewArr));
    }

    public final void a(View view) {
        for (KeyEvent.Callback callback : this.f457a) {
            if (!xk1.g(callback, view)) {
                ((Checkable) callback).setChecked(false);
            }
        }
    }

    public final View b() {
        Object obj;
        Iterator it = this.f457a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Checkable) ((View) obj)).isChecked()) {
                break;
            }
        }
        return (View) obj;
    }

    public final int c() {
        View b = b();
        if (b == null) {
            return -1;
        }
        return this.f457a.indexOf(b);
    }

    public final void d(int i) {
        ArrayList arrayList = this.f457a;
        Object obj = arrayList.get(i);
        xk1.z(obj, "radios[value]");
        View view = (View) obj;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            KeyEvent.Callback callback = (View) it.next();
            ((Checkable) callback).setChecked(xk1.g(callback, view));
        }
    }

    public final void e(Iterator it) {
        ArrayList arrayList;
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f457a;
            int i = 1;
            if (!hasNext) {
                break;
            }
            View view = (View) it.next();
            arrayList.add(view);
            view.setOnClickListener(new mw(10, this));
            if (view instanceof CompoundButton) {
                ((CompoundButton) view).setOnCheckedChangeListener(new aw(i, this));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Checkable) ((View) next)).isChecked()) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            View view2 = (View) ww.D2(arrayList2);
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                KeyEvent.Callback callback = (View) it3.next();
                if (!xk1.g(callback, view2)) {
                    ((Checkable) callback).setChecked(false);
                }
            }
        }
    }
}
