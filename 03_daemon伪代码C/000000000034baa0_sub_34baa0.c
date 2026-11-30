// sub_34baa0 at 0x34baa0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34baa0()
{
    stack_30 = x30;
    stack_8 = x29;
    x4 += 0x854;
    w4 = *(uint64_t*)0x6e5854;
    if (w4 == 0) {
label_34baf0:
        x0 += 0x640;
        *(uint64_t*)0x6e5640 = wzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = *(void*)(x1 + 8);
        if (w4 == 0x80) {
label_34bad8:
            __asm("cset x4, eq");
        } else {
            wzr = w4 + 2;
            if (wzr != 0) {
                x4 = 1;
            } else {
                goto label_34bad8;
            }
        }
        if (((w4 >> 0) & 1) == 0) {
            goto label_34baf0;
        } else {
            x0 = xzr;
            while (true) {
                if (x0 >= 0x20) {
                    goto label_34bb28;
                } else {
                    x1 += 0x140;
                    x4 = *(void*)(x1 + (x0 << 3));
                    if (x4 != 0) {
                        x0 += 1;
                        continue;
                    } else {
                        goto label_34bb24;
                    }
                    break;
                }
                break;
            }
label_34bb30:
            if (/* Above */ flags) {
                sub_36bea0(x0, 0x20);
                __halt(); /* stops here */
            } else {
                x0 += 0x60;
                sub_3074d0(x0, x1, x0, 0x20);
                goto label_34baf0;
            }
        }
    }
label_34bb24:
    goto label_34bb30;
label_34bb28:
    x1 += 0x140;
    goto label_34bb30;
}

