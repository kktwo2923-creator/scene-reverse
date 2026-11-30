package a;

import android.database.Cursor;
import com.omarea.model.PowerStatSession;

/* loaded from: classes.dex */
public final class c91 extends PowerStatSession {
    public c91(int i, Cursor cursor) {
        if (i != 1) {
            this.session = cursor.getInt(0);
            this.beginTime = cursor.getLong(1);
            this.endTime = cursor.getLong(2);
            this.avgPower = cursor.getDouble(3);
            this.used = cursor.getInt(4);
            return;
        }
        this.session = cursor.getInt(0);
        this.beginTime = cursor.getLong(1);
        this.endTime = cursor.getLong(2);
        this.avgPower = cursor.getDouble(3);
        this.used = cursor.getInt(4);
    }
}
