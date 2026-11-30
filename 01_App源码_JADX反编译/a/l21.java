package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l21 extends BaseAdapter {
    public final o21 c;
    public int d = -1;
    public boolean e;
    public final boolean f;
    public final LayoutInflater g;
    public final int h;

    public l21(o21 o21Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.f = z;
        this.g = layoutInflater;
        this.c = o21Var;
        this.h = i;
        a();
    }

    public final void a() {
        o21 o21Var = this.c;
        w21 w21Var = o21Var.v;
        if (w21Var != null) {
            o21Var.i();
            ArrayList arrayList = o21Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((w21) arrayList.get(i)) == w21Var) {
                    this.d = i;
                    return;
                }
            }
        }
        this.d = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final w21 getItem(int i) {
        ArrayList l;
        boolean z = this.f;
        o21 o21Var = this.c;
        if (z) {
            o21Var.i();
            l = o21Var.j;
        } else {
            l = o21Var.l();
        }
        int i2 = this.d;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (w21) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.f;
        o21 o21Var = this.c;
        if (z) {
            o21Var.i();
            l = o21Var.j;
        } else {
            l = o21Var.l();
        }
        return this.d < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.g.inflate(this.h, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.c.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        p31 p31Var = (p31) view;
        if (this.e) {
            listMenuItemView.setForceShowIcon(true);
        }
        p31Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
