package a;

import android.database.Cursor;
import com.omarea.model.PowerStatRecord;

/* loaded from: classes.dex */
public final class b91 extends PowerStatRecord {
    public b91(Cursor cursor) {
        boolean z = false;
        long j = cursor.getLong(0);
        this.startTime = j;
        this.endTime = j;
        this.capacity = cursor.getInt(1);
        this.screenOn = cursor.getInt(2) == 1;
        int i = cursor.getInt(3);
        if (i != 3 && i != 4) {
            z = true;
        }
        this.charging = z;
        this.packageName = cursor.getString(4);
    }
}
