// sub_31d8b0 at 0x31d8b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31d8b0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31d9c0:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
label_31d940:
    x0 = *(void*)(x0 + 0x68);
    w1 = *(void*)(x1);
    __asm("ubfx x1, x1, #0x0, #0x8");
    if (w1 == 2) {
        if (x0 == 0) {
            x0 = x3 + 8;
        }
    }
    x1 = xzr;
    while (true) {
        if (x0 <= x1 /* unsigned */) {
            break;
        } else {
            if (x1 < 0x400 /* unsigned */) {
label_31d9a0:
                x4 = x1 + x2;
                x27 = *(void*)(x4);
            } else {
                x4 = x3 - 0x80;
                if (x1 > x4 /* unsigned */) {
                    x4 = x3 + 0x80;
                    if (x1 < x4 /* unsigned */) {
                        goto label_31d9a0;
                    }
                }
            }
            x1 += 8;
            continue;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    __asm("lsr x0, x2, #0x1a");
    if (x0 < 0x400000 /* unsigned */) {
        x1 = *(uint64_t*)0x6d8f78;
        x27 = *(void*)(x1);
        x0 = *(void*)(x1 + (x0 << 3));
        if (x0 == 0) {
            x0 = xzr;
        } else {
            __asm("lsr x1, x2, #0xa");
            x1 &= 0xfff8;
            x0 = *(void*)(x0 + x1);
        }
    } else {
        x0 = xzr;
    }
    if (x0 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = x0 + 0x63;
        w4 = *(void*)(x1);
        __asm("ubfx x4, x4, #0x0, #0x8");
        x5 = *(uint64_t*)0x6a7908;
        if (x4 >= x5) {
            goto label_31d940;
        } else {
            x27 += 0x900;
            x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
            if (x4 >= x6 /* unsigned */) {
                sub_36bea0();
                goto label_31d9c0;
            } else {
                goto label_31d940;
            }
        }
    }
}

