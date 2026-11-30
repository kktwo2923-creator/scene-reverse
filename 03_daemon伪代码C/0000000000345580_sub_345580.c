// sub_345580 at 0x345580, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_345580()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x3c0;
        if (x17 <= x16 /* unsigned */) {
label_345748:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = w2; stack_18[1] = w3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18[0]; w3 = stack_18[1];
            continue;
        }
    }
label_3455d4:
    x3 = xzr;
    while (true) {
        if (w3 < 0x80 /* unsigned */) {
            x27 = *(void*)(x0);
            w4 = w3;
            x5 = x0 + 0x198;
            x6 = x3 + x2;
            x6 &= 0xff;
            x5 = *(void*)(x5 + (x6 << 3));
            x6 = sp + 0x30;
            *(void*)(x6 + (x4 << 3)) = x5;
            x3 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x27 = *(void*)(x0);
    x3 = x0 + 0x190;
    x4 = x2 + 0x80;
    w5 = *(uint64_t*)0x6e65b0;
    if (((w5 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr w27, [x3]");
            if (w27 != w2) {
                break;
            } else {
                __asm("stlxr w27, w4, [x3]");
                if (x27 == 0) break;
                continue;
            }
            break;
        }
        __asm("cset x5, eq");
    } else {
        __asm("sxtw x27, w2");
        __asm("casal w27, w4, [x3]");
        __asm("cset x5, eq");
    }
    if (((w5 >> 0) & 1) == 0) {
        x0 = xzr;
        return x0;
    } else {
        stack_430 = x1;
        x0 = xzr;
        while (true) {
            if (w0 < 0x80 /* unsigned */) {
                w1 = w0;
                x2 = sp + 0x30;
                x1 = *(void*)(x2 + (x1 << 3));
                x0 += 1;
                w3 = w0;
                x3 = *(void*)(x2 + (x3 << 3));
                *(void*)(x1 + 0xa0) = x3;
                continue;
            } else {
                break;
            }
            break;
        }
        x1 = stack_30;
        x2 = stack_430;
        stack_18[0] = x1; stack_18[1] = x2;
        x1 = 0x81;
        x0 += 0x5a0;
        sub_30b8d0(x0, w1);
        x1 = stack_28;
        x2 = stack_18[0]; x3 = stack_18[1];
        if (x3 != 0) {
            x4 = x3;
            *(void*)(x3 + 0xa0) = xzr;
            x3 = *(uint64_t*)0x6bd608;
            if (x3 == 0) {
                *(uint64_t*)0x6bd600 = x2;
            } else {
                *(void*)(x3 + 0xa0) = x2;
            }
            *(uint64_t*)0x6bd608 = x4;
            x2 = *(uint64_t*)0x6bd610;
            x1 = x2 + x1;
            *(uint64_t*)0x6bd610 = w1;
        }
        stack_18[0] = xzr; stack_18[1] = xzr;
        stack_28 = wzr;
        x0 += 0x5a0;
        sub_30bda0();
        x0 = 1;
        return x0;
    }
    x20 = sp - 0x440;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x4 = sp + 0x30;
    x5 = 16;
    while (true) {
        *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
        *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
        *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
        *(void*)(x4)[0] = xzr; *(void*)(x4)[1] = xzr;
        x5 -= 1;
        if (x5 == 0) break;
    }
    *(void*)(x4) = xzr;
    x3 -= x2;
    __asm("ubfx x3, x3, #0x1, #0x1f");
    if (w3 != 0x80) {
        sub_365130("", 0x1e);
        goto label_345748;
    }
    goto label_3455d4;
}

