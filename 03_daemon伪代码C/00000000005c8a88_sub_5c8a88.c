// sub_5c8a88 at 0x5c8a88, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c8a88()
{
    stack_20[0] = x26; stack_20[1] = x25;
    stack_30[0] = x24; stack_30[1] = x23;
    stack_40[0] = x22; stack_40[1] = x21;
    stack_50[0] = x20; stack_50[1] = x19;
    w9 = *(uint64_t*)0x6e4cb0;
    if (w9 == 0) {
        x0 = sub_5cb230(0x60);
        w8 = 16;
        __asm("csel w8, w0, w8, lt");
        __asm("csinc w9, w8, wzr, gt");
        *(void*)(x19 + 0xcb0) = w9;
label_5c8af4:
        x19 = xzr;
        x21 = xzr;
        w8 = wzr;
        w20 = w9;
        w22 = 0x3e8;
        x23 = 0x431bde82d7b634db;
        w24 = 0x1388;
        x25 += 0x208;
        x26 += 0x248;
        while (true) {
label_5c8b5c:
            w9 = *(void*)(x25 + (x19 << 2));
            if (w9 == 0) {
                if (w8 == 0) {
                    sub_5cb280(1, sp);
                    x9 = stack_0[0]; x8 = stack_0[1];
                    x9 *= x22;
                    __asm("umulh x8, x8, x23");
                    x21 = x9 + ((uint64_t)x8 >> 18);
                }
                x8 = *(void*)(x26 + (x19 << 3));
                if (x21 >= x8 /* unsigned */) {
                    sub_5c5098(w19);
                    w8 = *(void*)(x25 + (x19 << 2));
                    x9 = x21 + x24;
                    w8 = 1;
                    __asm("csel x9, x9, xzr, eq");
                    *(void*)(x26 + (x19 << 3)) = x9;
                } else {
                    w8 = 1;
                }
            }
        }
    } else {
        if (w9 >= 1) {
            goto label_5c8af4;
        }
    }
label_5c8ab8:
    x20 = stack_50[0]; x19 = stack_50[1];
    x22 = stack_40[0]; x21 = stack_40[1];
    x24 = stack_30[0]; x23 = stack_30[1];
    x26 = stack_20[0]; x25 = stack_20[1];
    return x0;
    x19 += 1;
    if (x20 != x19) {
        goto label_5c8b5c;
    }
    goto label_5c8ab8;
}

