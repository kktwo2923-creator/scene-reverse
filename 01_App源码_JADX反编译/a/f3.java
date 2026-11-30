package a;

import android.database.Cursor;
import com.omarea.model.ActivityCacheInfo;

/* loaded from: classes.dex */
public final class f3 extends ActivityCacheInfo {
    public f3(Cursor cursor, int i) {
        if (i == 1) {
            this.name = cursor.getString(0);
            this.packageName = cursor.getString(1);
            this.exported = cursor.getInt(2) == 1;
            this.enabled = cursor.getInt(3) == 1;
            this.label = cursor.getString(4);
            return;
        }
        if (i == 2) {
            this.name = cursor.getString(0);
            this.packageName = cursor.getString(1);
            this.exported = cursor.getInt(2) == 1;
            this.enabled = cursor.getInt(3) == 1;
            return;
        }
        if (i == 3) {
            this.name = cursor.getString(0);
            this.packageName = cursor.getString(1);
            this.exported = cursor.getInt(2) == 1;
            this.enabled = cursor.getInt(3) == 1;
            return;
        }
        this.name = cursor.getString(0);
        this.packageName = cursor.getString(1);
        this.exported = cursor.getInt(2) == 1;
        this.enabled = cursor.getInt(3) == 1;
        this.label = cursor.getString(4);
    }
}
