// sub_3478a0 at 0x3478a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3478a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3479d8:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x0 = xzr;
    while (true) {
        x3 = *(uint64_t*)0x6b8b70;
        x4 = *(uint64_t*)0x6e562c;
        x4 = x0 + x4;
        x4 += 1;
        __asm("sxtw x4, w4");
        x3 = *(void*)(x3 + (x4 << 3));
        if (x3 != 0) {
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_28 = w0;
    __asm("sxtw x2, w0");
    stack_30 = x2;
    x0 += 0x60;
    sub_366de0(x0, x2);
    x3 = stack_30;
    x27 += 0x658;
    *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x3;
    w3 = *(uint64_t*)0x6e5aa0;
    if (w3 != 0) {
        x0 = sub_36bbd0(x0, *(uint64_t*)0x6b9650);
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
    }
    *(uint64_t*)0x6b9650 = x0;
    x0 = xzr;
    while (true) {
        x1 = stack_28;
        if (w0 >= w1) {
            break;
        } else {
            stack_2c = w0;
            __asm("sxtw x1, w0");
            stack_30 = x1;
            x1 = *(uint64_t*)0x6b8b70;
            x2 = *(uint64_t*)0x6e562c;
            x2 = x0 + x2;
            x2 += 1;
            __asm("sxtw x2, w2");
            sub_367680(*(void*)(x1 + (x2 << 3)));
            x27 += 0x650;
            x2 = *(void*)(x27)[0]; x3 = *(void*)(x27)[1];
            x4 = stack_30;
            if (x4 >= x3 /* unsigned */) {
                goto label_3479d0;
            } else {
                x2 += (x4 << 4);
                *(void*)(x2 + 8) = x1;
                w1 = *(uint64_t*)0x6e5aa0;
                if (w1 != 0) {
                    x0 = sub_36bbd0(x0, *(void*)(x2));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x1;
                }
                *(void*)(x2) = x0;
                x1 = stack_2c;
                x0 = x1 + 1;
                continue;
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3479d0:
    sub_36bea0();
    goto label_3479d8;
}

