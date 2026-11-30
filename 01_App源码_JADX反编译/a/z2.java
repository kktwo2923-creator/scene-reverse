package a;

import android.content.pm.ShortcutInfo;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z2 extends ArrayList {
    public final /* synthetic */ int c;

    public z2(int i) {
        this.c = i;
        if (i == 3) {
            add("ps");
            add("top");
            add("com.omarea.vtools");
        } else if (i == 4) {
            add("MI 9");
            add("MI CC9 Pro");
        } else {
            add("ps");
            add("top");
            add("com.omarea.vtools");
        }
    }

    public z2(ShortcutInfo shortcutInfo, int i) {
        this.c = i;
        if (i != 1) {
            add(shortcutInfo);
        } else {
            add(shortcutInfo);
        }
    }

    public final /* bridge */ int a() {
        switch (this.c) {
        }
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        boolean contains;
        boolean contains2;
        boolean contains3;
        boolean contains4;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof ShortcutInfo)) {
                    return false;
                }
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        contains = super.contains(shortcutInfo);
                        break;
                    default:
                        contains = super.contains(shortcutInfo);
                        break;
                }
                return contains;
            case 1:
                if (!(obj instanceof ShortcutInfo)) {
                    return false;
                }
                ShortcutInfo shortcutInfo2 = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        contains2 = super.contains(shortcutInfo2);
                        break;
                    default:
                        contains2 = super.contains(shortcutInfo2);
                        break;
                }
                return contains2;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        contains3 = super.contains(str);
                        break;
                    default:
                        contains3 = super.contains(str);
                        break;
                }
                return contains3;
            case 3:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str2 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        contains4 = super.contains(str2);
                        break;
                    default:
                        contains4 = super.contains(str2);
                        break;
                }
                return contains4;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        int indexOf;
        int indexOf2;
        int indexOf3;
        int indexOf4;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof ShortcutInfo)) {
                    return -1;
                }
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        indexOf = super.indexOf(shortcutInfo);
                        break;
                    default:
                        indexOf = super.indexOf(shortcutInfo);
                        break;
                }
                return indexOf;
            case 1:
                if (!(obj instanceof ShortcutInfo)) {
                    return -1;
                }
                ShortcutInfo shortcutInfo2 = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        indexOf2 = super.indexOf(shortcutInfo2);
                        break;
                    default:
                        indexOf2 = super.indexOf(shortcutInfo2);
                        break;
                }
                return indexOf2;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                if (!(obj instanceof String)) {
                    return -1;
                }
                String str = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        indexOf3 = super.indexOf(str);
                        break;
                    default:
                        indexOf3 = super.indexOf(str);
                        break;
                }
                return indexOf3;
            case 3:
                if (!(obj instanceof String)) {
                    return -1;
                }
                String str2 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        indexOf4 = super.indexOf(str2);
                        break;
                    default:
                        indexOf4 = super.indexOf(str2);
                        break;
                }
                return indexOf4;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        int lastIndexOf;
        int lastIndexOf2;
        int lastIndexOf3;
        int lastIndexOf4;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof ShortcutInfo)) {
                    return -1;
                }
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        lastIndexOf = super.lastIndexOf(shortcutInfo);
                        break;
                    default:
                        lastIndexOf = super.lastIndexOf(shortcutInfo);
                        break;
                }
                return lastIndexOf;
            case 1:
                if (!(obj instanceof ShortcutInfo)) {
                    return -1;
                }
                ShortcutInfo shortcutInfo2 = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        lastIndexOf2 = super.lastIndexOf(shortcutInfo2);
                        break;
                    default:
                        lastIndexOf2 = super.lastIndexOf(shortcutInfo2);
                        break;
                }
                return lastIndexOf2;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                if (!(obj instanceof String)) {
                    return -1;
                }
                String str = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        lastIndexOf3 = super.lastIndexOf(str);
                        break;
                    default:
                        lastIndexOf3 = super.lastIndexOf(str);
                        break;
                }
                return lastIndexOf3;
            case 3:
                if (!(obj instanceof String)) {
                    return -1;
                }
                String str2 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        lastIndexOf4 = super.lastIndexOf(str2);
                        break;
                    default:
                        lastIndexOf4 = super.lastIndexOf(str2);
                        break;
                }
                return lastIndexOf4;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        boolean remove;
        boolean remove2;
        boolean remove3;
        boolean remove4;
        int i = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!(obj instanceof ShortcutInfo)) {
                    return false;
                }
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        remove = super.remove(shortcutInfo);
                        break;
                    default:
                        remove = super.remove(shortcutInfo);
                        break;
                }
                return remove;
            case 1:
                if (!(obj instanceof ShortcutInfo)) {
                    return false;
                }
                ShortcutInfo shortcutInfo2 = (ShortcutInfo) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        remove2 = super.remove(shortcutInfo2);
                        break;
                    default:
                        remove2 = super.remove(shortcutInfo2);
                        break;
                }
                return remove2;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        remove3 = super.remove(str);
                        break;
                    default:
                        remove3 = super.remove(str);
                        break;
                }
                return remove3;
            case 3:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str2 = (String) obj;
                switch (i) {
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        remove4 = super.remove(str2);
                        break;
                    default:
                        remove4 = super.remove(str2);
                        break;
                }
                return remove4;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a();
            case 1:
                return a();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return a();
            case 3:
                return a();
            default:
                return super.size();
        }
    }
}
