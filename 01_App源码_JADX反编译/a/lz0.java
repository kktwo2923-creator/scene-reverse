package a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class lz0 extends BaseAdapter {
    public int c = -1;
    public final /* synthetic */ mz0 d;

    public lz0(mz0 mz0Var) {
        this.d = mz0Var;
        a();
    }

    public final void a() {
        o21 o21Var = this.d.e;
        w21 w21Var = o21Var.v;
        if (w21Var != null) {
            o21Var.i();
            ArrayList arrayList = o21Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((w21) arrayList.get(i)) == w21Var) {
                    this.c = i;
                    return;
                }
            }
        }
        this.c = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final w21 getItem(int i) {
        mz0 mz0Var = this.d;
        o21 o21Var = mz0Var.e;
        o21Var.i();
        ArrayList arrayList = o21Var.j;
        mz0Var.getClass();
        int i2 = this.c;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (w21) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        mz0 mz0Var = this.d;
        o21 o21Var = mz0Var.e;
        o21Var.i();
        int size = o21Var.j.size();
        mz0Var.getClass();
        return this.c < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.d.d.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((p31) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
