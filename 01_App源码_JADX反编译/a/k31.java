package a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes.dex */
public final class k31 extends yb0 {
    public final int o;
    public final int p;
    public v21 q;
    public w21 r;

    public k31(Context context, boolean z) {
        super(context, z);
        if (1 == j31.a(context.getResources().getConfiguration())) {
            this.o = 21;
            this.p = 22;
        } else {
            this.o = 22;
            this.p = 21;
        }
    }

    @Override // a.yb0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        l21 l21Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.q != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                l21Var = (l21) headerViewListAdapter.getWrappedAdapter();
            } else {
                l21Var = (l21) adapter;
                i = 0;
            }
            w21 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= l21Var.getCount()) ? null : l21Var.getItem(i2);
            w21 w21Var = this.r;
            if (w21Var != item) {
                o21 o21Var = l21Var.c;
                if (w21Var != null) {
                    this.q.q(o21Var, w21Var);
                }
                this.r = item;
                if (item != null) {
                    this.q.h(o21Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.o) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.p) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (l21) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (l21) adapter).c.c(false);
        return true;
    }

    public void setHoverListener(v21 v21Var) {
        this.q = v21Var;
    }

    @Override // a.yb0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
