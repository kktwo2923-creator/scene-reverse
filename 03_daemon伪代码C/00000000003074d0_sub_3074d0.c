// sub_3074d0 at 0x3074d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3074d0(int64_t x1, int64_t x2)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_48 = x2;
    stack_40 = x1;
    while (true) {
label_3074f4:
        w3 = *(uint64_t*)0x6e65b0;
        if (((w3 >> 0) & 1) == 0) {
            x3 = 1;
            x4 += 0x850;
            while (true) {
                __asm("ldaxr w27, [x4]");
                if (w27 != wzr) {
                    break;
                } else {
                    __asm("stlxr w27, w3, [x4]");
                    if (x27 == 0) break;
                    continue;
                }
                break;
            }
            __asm("cset x5, eq");
        } else {
            x3 = 1;
            x4 += 0x850;
            w27 = wzr;
            __asm("casal w27, w3, [x4]");
            __asm("cset x5, eq");
        }
    }
label_307548:
    x3 = *(uint64_t*)0x6c1fb8;
    x5 = x3 + x2;
    x5 += 1;
    if (x5 >= 0x3e8) {
        x0 = *(uint64_t*)0x6c1fc0;
        x0 += 1;
        *(uint64_t*)0x6c1fc0 = x0;
        *(void*)(x4) = wzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x3 >= 0x3e8 /* unsigned */) {
            sub_36bea0(0x3e8);
            __halt(); /* stops here */
        } else {
            x5 = x2 + 1;
            x6 += 0x78;
            *(void*)(x6 + (x3 << 3)) = x5;
            x5 = x3 - 0x3e7;
            x7 = 0x3e7;
            x7 -= x3;
            x3 += 1;
            x3 &= ((int64_t)x5 >> 63);
            x0 = x6 + (x3 << 3);
            __asm("csel x3, x2, x7, lt");
            if (x1 != x0) {
                __asm("lsl x2, x3, #0x3");
                sub_36c0b0();
                x2 = stack_48;
                x4 += 0x850;
            }
            x0 = *(uint64_t*)0x6c1fb8;
            x0 += x2;
            x0 += 1;
            *(uint64_t*)0x6c1fb8 = x0;
            *(void*)(x4) = wzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_3074e8:
    sub_36ccf0();
    x1 = stack_40;
    x2 = stack_48;
    goto label_3074f4;
    if (((w5 >> 0) & 1) == 0) {
        goto label_3074e8;
    }
    goto label_307548;
}

