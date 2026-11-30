// sub_31de10 at 0x31de10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31de10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31debc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    sub_31dcb0(x4, *(void*)(x0 + 0x62), 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0 + 0x32);
    x4 = *(void*)(x0 + 0x18);
    x5 = 0x1f80;
    x4 += x5;
    x27 = *(void*)(x4);
    x5 = x4 + 0x40;
    x3 += 7;
    x2 = xzr;
    while (true) {
        if (x2 >= ((uint64_t)x3 >> 3) /* unsigned */) {
            break;
        } else {
            __asm("lsr x6, x2, #0x3");
            if (x6 < 16 /* unsigned */) {
                x27 = *(void*)(x1);
                x7 = *(void*)(x5 + (x6 << 3));
                x8 = x7 & 0xffffffffffffff;
                x9 = *(void*)(x1 + x2);
                x10 = x2 + 8;
                __asm("csel x6, x8, x7, eq");
                x6 = x9 | x6;
                *(void*)(x1 + x2) = x6;
                x2 = x10;
                continue;
            } else {
                goto label_31de94;
            }
        }
        break;
    }
    sub_31dcb0(x4, *(void*)(x0 + 0x62), 1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    sub_36bea0();
    goto label_31debc;
}

