package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* loaded from: classes.dex */
public class r31 extends or implements Menu {
    public final jm1 e;

    public r31(Context context, jm1 jm1Var) {
        super(context);
        if (jm1Var == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.e = jm1Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m(((o21) this.e).add(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m(((o21) this.e).add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m(((o21) this.e).a(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m(((o21) this.e).a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = ((o21) this.e).addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m(menuItemArr2[i5]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return ((o21) this.e).addSubMenu(i);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return ((o21) this.e).addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return ((o21) this.e).addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return ((o21) this.e).addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        sk1 sk1Var = (sk1) this.c;
        if (sk1Var != null) {
            sk1Var.clear();
        }
        sk1 sk1Var2 = (sk1) this.d;
        if (sk1Var2 != null) {
            sk1Var2.clear();
        }
        ((o21) this.e).clear();
    }

    @Override // android.view.Menu
    public final void close() {
        ((o21) this.e).c(true);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return m(((o21) this.e).findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return m(((o21) this.e).getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return ((o21) this.e).hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ((o21) this.e).isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return ((o21) this.e).performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return ((o21) this.e).performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((sk1) this.c) != null) {
            int i2 = 0;
            while (true) {
                sk1 sk1Var = (sk1) this.c;
                if (i2 >= sk1Var.e) {
                    break;
                }
                if (((nm1) sk1Var.h(i2)).getGroupId() == i) {
                    ((sk1) this.c).i(i2);
                    i2--;
                }
                i2++;
            }
        }
        ((o21) this.e).removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((sk1) this.c) != null) {
            int i2 = 0;
            while (true) {
                sk1 sk1Var = (sk1) this.c;
                if (i2 >= sk1Var.e) {
                    break;
                }
                if (((nm1) sk1Var.h(i2)).getItemId() == i) {
                    ((sk1) this.c).i(i2);
                    break;
                }
                i2++;
            }
        }
        ((o21) this.e).removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ((o21) this.e).setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ((o21) this.e).setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ((o21) this.e).setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.e.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return ((o21) this.e).f.size();
    }
}
