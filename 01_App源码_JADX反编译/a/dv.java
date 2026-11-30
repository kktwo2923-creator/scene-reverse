package a;

import android.database.Cursor;
import com.omarea.model.ChargeStatRecord;

/* loaded from: classes.dex */
public final class dv extends ChargeStatRecord {
    public dv(Cursor cursor) {
        this.capacity = cursor.getInt(0);
        this.current = cursor.getLong(1);
        this.power = cursor.getDouble(2);
        this.temperature = cursor.getFloat(3);
        this.voltage = cursor.getDouble(4);
        this.time = cursor.getLong(5);
    }
}
