package a;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* loaded from: classes.dex */
public abstract class i10 extends BaseAdapter implements Filterable, j10 {
    public boolean c;
    public boolean d;
    public Cursor e;
    public int f;
    public h10 g;
    public rz0 h;
    public k10 i;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.e;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                h10 h10Var = this.g;
                if (h10Var != null) {
                    cursor2.unregisterContentObserver(h10Var);
                }
                rz0 rz0Var = this.h;
                if (rz0Var != null) {
                    cursor2.unregisterDataSetObserver(rz0Var);
                }
            }
            this.e = cursor;
            if (cursor != null) {
                h10 h10Var2 = this.g;
                if (h10Var2 != null) {
                    cursor.registerContentObserver(h10Var2);
                }
                rz0 rz0Var2 = this.h;
                if (rz0Var2 != null) {
                    cursor.registerDataSetObserver(rz0Var2);
                }
                this.f = cursor.getColumnIndexOrThrow("_id");
                this.c = true;
                notifyDataSetChanged();
            } else {
                this.f = -1;
                this.c = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.c || (cursor = this.e) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.c) {
            return null;
        }
        this.e.moveToPosition(i);
        if (view == null) {
            em1 em1Var = (em1) this;
            view = em1Var.l.inflate(em1Var.k, viewGroup, false);
        }
        a(view, this.e);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.i == null) {
            this.i = new k10(this);
        }
        return this.i;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.c || (cursor = this.e) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.c && (cursor = this.e) != null && cursor.moveToPosition(i)) {
            return this.e.getLong(this.f);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.c) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.e.moveToPosition(i)) {
            throw new IllegalStateException(wk1.d("couldn't move cursor to position ", i));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.e);
        return view;
    }
}
