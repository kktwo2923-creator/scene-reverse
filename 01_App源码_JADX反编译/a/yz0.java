package a;

import android.widget.ListView;

/* loaded from: classes.dex */
public abstract class yz0 {
    public static boolean a(ListView listView, int i) {
        return listView.canScrollList(i);
    }

    public static void b(ListView listView, int i) {
        listView.scrollListBy(i);
    }
}
