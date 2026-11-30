// sub_32d2d0 at 0x32d2d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d2d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32d3dc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_32d31c:
    x2 = *(void*)(x0 + (x3 << 3));
    x6 = -1;
    __asm("lsl x1, x6, x1");
    x1 |= x2;
    *(void*)(x0 + (x3 << 3)) = x1;
    x1 = x3 + 1;
    while (true) {
        if (x1 < ((uint64_t)x4 >> 6) /* unsigned */) {
            *(void*)(x0 + (x1 << 3)) = x6;
            x1 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x1 = *(void*)(x0 + (x5 << 3));
    x2 = x4 & 0x3f;
    x2 += 1;
    x3 = 1;
    __asm("lsl x3, x3, x2");
    __asm("csel x2, x3, xzr, lo");
    x2 -= 1;
    x1 = x2 | x1;
    *(void*)(x0 + (x5 << 3)) = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    __asm("lsr x3, x1, #0x6");
    if (x3 >= 8 /* unsigned */) {
label_32d3d4:
        sub_36bea0();
        goto label_32d3dc;
    }
    if (x2 == 1) {
        x2 = *(void*)(x0 + (x3 << 3));
        x4 = 1;
        __asm("lsl x1, x4, x1");
        x1 |= x2;
        *(void*)(x0 + (x3 << 3)) = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = x2 + x1;
        x4 -= 1;
        __asm("lsr x5, x4, #0x6");
        if (x5 == ((uint64_t)x1 >> 6)) {
            x4 = *(void*)(x0 + (x3 << 3));
            x5 = 1;
            __asm("lsl x5, x5, x2");
            __asm("csel x2, x5, xzr, lo");
            x2 -= 1;
            __asm("lsl x1, x2, x1");
            x1 |= x4;
            *(void*)(x0 + (x3 << 3)) = x1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (x5 >= 8 /* unsigned */) {
                sub_36bea0();
                goto label_32d3d4;
            } else {
                goto label_32d31c;
            }
        }
    }
}

